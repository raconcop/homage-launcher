"""Translate `dexdump -d` output (plus the original classes.dex) into readable Java-like pseudo-code.
usage: python -I undex.py classes.dex dis.txt outdir"""
import re, sys, struct, os, json
from collections import defaultdict
dex=open(sys.argv[1],'rb').read(); lines=open(sys.argv[2],encoding='utf-8',errors='replace').read().split('\n'); out=sys.argv[3]
# --- string table
nstr,offstr=struct.unpack_from('<II',dex,0x38); STR=[]
for i in range(nstr):
    o=struct.unpack_from('<I',dex,offstr+4*i)[0]
    while dex[o]&0x80:o+=1
    o+=1; e=dex.index(b'\0',o)
    s=dex[o:e].replace(b'\xc0\x80',b'\0').decode('utf-8','surrogatepass')
    STR.append(s.encode('utf-16','surrogatepass').decode('utf-16','replace'))
def q(s): return json.dumps(s,ensure_ascii=False)
PRIM=dict(V='void',Z='boolean',B='byte',S='short',C='char',I='int',J='long',F='float',D='double')
def ty(t):
    n=0
    while t.startswith('['): t=t[1:];n+=1
    r=PRIM.get(t) or t.strip('L;').split('/')[-1].replace('MainActivity$$ExternalSynthetic','')
    return r.replace('$','.')+'[]'*n
def split(sig):
    return re.findall(r'\[*(?:L[^;]+;|[VZBSCIJFD])',sig)
# --- parse dexdump
classes=[];cur=None;m=None;sec=None;f=None
for ln in lines:
    x=re.match(r"  Class descriptor  : '(.*)'",ln)
    if x: cur=dict(name=x[1],fields=[],methods=[],ifs=[],sup='',acc='');classes.append(cur);m=None;f=None;continue
    if cur is None: continue
    if ln.startswith('  Superclass'): cur['sup']=ln.split("'")[1];continue
    if ln.startswith('  Access flags'): cur['acc']=ln;continue
    x=re.match(r"  (Interfaces|Static fields|Instance fields|Direct methods|Virtual methods)",ln)
    if x: sec=x[1];m=f=None;continue
    if sec=='Interfaces':
        x=re.match(r"    #\d+ +: '(.*)'",ln)
        if x: cur['ifs'].append(x[1])
        continue
    if re.match(r"    #\d+ +: \(in",ln):
        d=dict(name='',type='',access='',value=None)
        if 'fields' in sec: f=d;m=None;cur['fields'].append(d)
        else: m=d;f=None;m.update(ins=[],catches=[],lines={},regs=0,nin=0);cur['methods'].append(m);mode=''
        continue
    x=re.match(r"      (name|type|access|value|registers|ins) +: (.*)",ln)
    if x:
        t=m if m is not None else f
        if t is None: continue
        v=x[2].strip()
        if x[1]=='registers':m['regs']=int(v)
        elif x[1]=='ins':m['nin']=int(v)
        else:t[x[1]]=v.strip("'") if x[1] in('name','type') else v
        continue
    if m is None: continue
    if re.match(r"      catches ",ln):mode='c';continue
    if re.match(r"      positions ",ln):mode='p';continue
    if re.match(r"      locals ",ln):mode='l';continue
    x=re.match(r"([0-9a-f]{6}): .*?\|([0-9a-f]{4}): (.*)",ln)
    if x: m['ins'].append((int(x[2],16),int(x[1],16),x[3]));continue
    if mode=='c':
        x=re.match(r"        0x(\w+) - 0x(\w+)",ln)
        if x: rng=(int(x[1],16),int(x[2],16));continue
        x=re.match(r"          (\S+) -> 0x(\w+)",ln)
        if x: m['catches'].append((rng,x[1],int(x[2],16)))
    if mode=='p':
        x=re.match(r"        0x(\w+) line=(\d+)",ln)
        if x: m['lines'][int(x[1],16)]=int(x[2])
C={c['name']:c for c in classes}
FT={(c['name'],f['name']):f['type'] for c in classes for f in c['fields']}
# lambda class -> target method
LAM={}
for c in classes:
    if 'ExternalSyntheticLambda' in c['name']:
        for me in c['methods']:
            if me['name']=='<init>':continue
            for a,o,t in me['ins']:
                x=re.search(r'(Lcom/homage\S+?;)\.([^:]+):\(',t)
                if t.startswith('invoke') and x and '<init>' not in t: LAM[c['name']]=x[2].replace('$r8$lambda$','') if 'r8$lambda' not in x[2] else (x[1],x[2]);
R8={}
for c in classes:
    for me in c['methods']:
        if 'r8$lambda' in me['name']:
            for a,o,t in me['ins']:
                x=re.search(r'\.(lambda\$[^:]+):',t)
                if x:R8[(c['name'],me['name'])]=x[1]
for k,v in list(LAM.items()):
    if isinstance(v,tuple): LAM[k]=R8.get(v,v[1])
class E:  # expression
    __slots__=('s','regs','pure','kind','v','prec')
    def __init__(s,t,regs=(),pure=False,kind='',v=None,prec=0): s.s=t;s.regs=set(regs);s.pure=pure;s.kind=kind;s.v=v;s.prec=prec
def lit(v,t):
    b=v&0xffffffff
    if t=='F':
        r=struct.unpack('<f',struct.pack('<I',b))[0];return '%.6gf'%r
    if t=='D':return repr(struct.unpack('<d',struct.pack('<Q',v&(2**64-1)))[0])
    if t=='J':return str(v)+'L'
    if t=='Z':return 'true' if v else 'false'
    if t=='C':return q(chr(v)) if 0<v<65536 else str(v)
    if t and t[0] in'L[':return 'null' if v==0 else str(v)
    if t=='?f' and (0x30000000<b<0x4d000000 or 0xb0000000<b<0xcd000000):return lit(v,'F')
    if t in(None,'?f') and abs(v)>2**52:return repr(struct.unpack('<d',struct.pack('<Q',v&(2**64-1)))[0])
    return str(v) if -100000<v<1000000 else hex(b)
IFOP=dict(eq='==',ne='!=',lt='<',ge='>=',gt='>',le='<=');NEG={'==':'!=','!=':'==','<':'>=','>=':'<','>':'<=','<=':'>'}
AR=dict(add='+',sub='-',mul='*',div='/',rem='%',shl='<<',shr='>>',ushr='>>>')
AR.update({'and':'&','or':'|','xor':'^'})
def rr(s): return ['v'+n for n in re.findall(r'\bv(\d+)',s)]
def decode(m):
    I=[];pay={a:(o,t) for a,o,t in m['ins'] if '-data' in t and not t.startswith('fill') and 'switch-data' in t or t.startswith('array-data')}
    for a,o,t in m['ins']:
        op=t.split(' ')[0]
        if a in pay or op=='nop': continue
        rest=t[len(op):].strip();d=dict(a=a,op=op,t=rest,defs=None,uses=[],succ=[],args=[]);com=''
        x=re.search(r' // (string|type|method|field|call_site|proto)@([0-9a-f]+)',rest)
        base=op.split('/')[0]
        if base.startswith('const-string'): r=rr(rest.split(',')[0]);d.update(defs=r[0],val=STR[int(x[2],16)])
        elif base.startswith('invoke') or base=='filled-new-array':
            g=re.match(r'\{(.*?)\}, (.*?) //',rest);r=g[1]
            if ' .. ' in r: lo,hi=[int(z) for z in re.findall(r'v(\d+)',r)];regs=['v%d'%i for i in range(lo,hi+1)]
            else: regs=rr(r)
            if base=='filled-new-array': d['at']=g[2];d['uses']=regs;d['types']=[g[2][1:]]*len(regs)
            else:
                h=re.match(r'(\S+?;|\[+\S+?)\.([^:]+):\((.*)\)(\S+)$',g[2]);d['cls'],d['mn'],sig,d['ret']=h[1],h[2],h[3],h[4]
                tl=([] if 'static' in base else [d['cls']])+split(sig);u=[];k=0
                for z in tl:u.append(regs[k]);k+=2 if z in'JD' else 1
                d['uses']=u;d['types']=tl
        elif base in('goto',): d['tgt']=int(re.match(r'(\w+)',rest)[1],16)
        elif base.startswith('if-'): d['uses']=rr(rest.split('//')[0]);d['tgt']=int(re.search(r', ([0-9a-f]{4,8}) //',rest)[1],16)
        elif base.endswith('-switch'):
            d['uses']=rr(rest)[:1];p=int(re.search(r', ([0-9a-f]{8}) //',rest)[1],16);fo=pay[p][0];n=struct.unpack_from('<H',dex,fo+2)[0]
            if base[0]=='p':
                k0=struct.unpack_from('<i',dex,fo+4)[0];ks=range(k0,k0+n);ts=struct.unpack_from('<%di'%n,dex,fo+8)
            else: ks=struct.unpack_from('<%di'%n,dex,fo+4);ts=struct.unpack_from('<%di'%n,dex,fo+4+4*n)
            d['cases']=[(k,a+z) for k,z in zip(ks,ts)]
        elif base=='fill-array-data':
            d['uses']=rr(rest)[:1];p=int(re.search(r', ([0-9a-f]{8}) //',rest)[1],16);fo=pay[p][0];w,n=struct.unpack_from('<HI',dex,fo+2);d['raw']=(w,n,fo+8)
        elif base.startswith('return') or base in('throw','monitor-enter','monitor-exit'): d['uses']=rr(rest.split('//')[0])
        elif base.startswith('const'):
            r=rr(rest.split(',')[0]);d['defs']=r[0]
            if base=='const-class': d['cl']=re.search(r', (\S+) //',rest)[1]
            else:
                g=re.search(r'#(int|long|double|float) (\S+) // #([0-9a-f]+)',rest)
                if g[1] in('int','long'):d['num']=int(g[2])
                else:
                    w='wide' in op;n=int(g[3],16);bits=64 if op=='const-wide' else 32
                    d['num']=n-(1<<bits) if n>>(bits-1) else n
        elif base.startswith(('aput','iput','sput')): d['uses']=rr(rest.split(', L')[0] if base[0]!='a' else rest)
        elif base.startswith('move-result') or base in('move-exception','new-instance') or base.startswith('sget'): d['defs']=rr(rest.split(',')[0])[0]
        else:
            r=rr(rest.split(' //')[0].split(', L')[0].split(', [')[0]);d['defs']=r[0];d['uses']=r[1:]
            if op.endswith('/2addr') or base=='check-cast': d['uses']=r
            g=re.search(r'#int (-?\d+)',rest)
            if g:d['num']=int(g[1])
        if x and x[1]=='field':
            g=re.search(r'(L\S+?;)\.([^:]+):(\S+) //',rest);d['fld']=(g[1],g[2],g[3])
        if x and x[1]=='type':
            g=re.search(r'(\[*(?:L[^; ]+;|[A-Z])) //',rest);d['cl']=g[1] if g else ''
        d['base']=base;I.append(d)
    return I
def gen(c,m):
    I=decode(m);N=len(I)
    if not N:return ['    ;']
    ix={d['a']:i for i,d in enumerate(I)}
    def at(a):
        while a not in ix:a+=1
        return ix[a]
    static='STATIC' in m['access'];pt=split(m['type'][1:m['type'].index(')')]);ret=m['type'][m['type'].index(')')+1:]
    nm={};r=m['regs']-m['nin'];
    THIS=None
    if not static:THIS='v%d'%r;r+=1
    for i,z in enumerate(pt):nm['v%d'%r]='p%d'%(i+1);r+=2 if z in 'JD' else 1
    params=dict(nm)
    leaders={0}
    for i,d in enumerate(I):
        b=d['base'];s=[]
        if not(b.startswith('return') or b in('goto','throw')) and i+1<N:s.append(i+1)
        if 'tgt' in d:s.append(at(d['tgt']));leaders|={s[-1],i+1}
        for k,z in d.get('cases',()):s.append(at(z));leaders|={s[-1],i+1}
        d['succ']=s
    ex=defaultdict(set);catchat=defaultdict(set);tries=defaultdict(list);trye=defaultdict(list)
    for (lo,hi),t,h in m['catches']:
        leaders|={at(h)};catchat[at(h)].add(ty(t) if t!='<any>' else 'finally');tries[at(lo)].append((t,at(h)));
        for i,d in enumerate(I):
            if lo<=d['a']<hi:ex[i].add(at(h))
    preds=defaultdict(list)
    for i,d in enumerate(I):
        for s in d['succ']:preds[s].append((i,0))
        for s in ex[i]:preds[s].append((i,1))
    # constant propagation
    TOP=None;inn=[None]*N;inn[0]={THIS:('t','this')} if THIS else {};work=[0]
    def outst(i,exc):
        st=inn[i]
        if exc:return st
        d=I[i]
        if d['defs']:
            st=dict(st)
            if 'num' in d and d['base'].startswith('const'):st[d['defs']]=('n',d['num'])
            elif 'val' in d and len(d['val'])<60:st[d['defs']]=('s',d['val'])
            elif d['base'].startswith('move') and d['uses'] and d['uses'][0] in st:st[d['defs']]=st[d['uses'][0]]
            else:st.pop(d['defs'],None)
        return st
    while work:
        i=work.pop()
        for s,e in [(s,0) for s in I[i]['succ']]+[(s,1) for s in ex[i]]:
            o=outst(i,e)
            if inn[s] is None:inn[s]=dict(o);work.append(s)
            else:
                n={k:v for k,v in inn[s].items() if o.get(k)==v}
                if n!=inn[s]:inn[s]=n;work.append(s)
    def usesof(i):
        r=I[i]['defs'];seen=set();w=[(s,0) for s in I[i]['succ']];res=[]
        while w:
            j,_=w.pop()
            if j in seen:continue
            seen.add(j)
            for u in I[j]['uses']:
                if u==r:res.append(j)
            for s in ex[j]:w.append((s,1))
            if I[j]['defs']!=r:
                for s in I[j]['succ']:w.append((s,0))
        return res
    srt=sorted(leaders);blk={}
    b=-1
    for i in range(N):
        if i in leaders:b+=1
        blk[i]=b
    pend={};order=[];stm=defaultdict(list)
    names=lambda r:nm.get(r,r)
    def flush(i,which=None,):
        for r in list(order):
            if r in pend and (which is None or which(r,pend[r])):
                e=pend.pop(r);order.remove(r)
                stm[i].append('%s = %s;'%(names(r),show(e)))
    def show(e,t=None):
        if e.kind=='n':return lit(e.v,t)
        if e.kind=='s':return q(e.v)
        if e.kind=='sb':return 'new StringBuilder()'+''.join('.append(%s)'%p for p in e.v)
        return e.s
    def use(i,r,t=None,wrap=False):
        if r in pend and not(inn[i] and r in inn[i]):
            e=pend.pop(r);order.remove(r);s=show(e,t);used.append(e)
            return '('+s+')' if wrap and e.prec else s
        k=(inn[i] or {}).get(r)
        if k:return 'this' if k[0]=='t' else lit(k[1],t) if k[0]=='n' else q(k[1])
        used.append(E('',{r}));return names(r)
    def setp(i,r,e):
        if r in pend:order.remove(r);pend.pop(r)
        pend[r]=e;order.append(r)
    def define(i,r,e,di=None):
        """di: index of insn whose def this is"""
        flush(i,lambda q_,x:r in x.regs and q_!=r)
        us=usesof(di if di is not None else i)
        if not us:
            pend.pop(r,None) and order.remove(r)
            if not e.pure:stm[i].append(show(e)+';')
            return
        if len(us)==1 and blk[us[0]]==blk[i] and us[0]>i:setp(i,r,e);return
        if r in pend:pend.pop(r);order.remove(r)
        stm[i].append('%s = %s;'%(names(r),show(e)))
    cond={};arrt={}
    for i,d in enumerate(I):
        used=[];b=d['base'];r=d['defs'];u=d['uses']
        if inn[i] is None:continue
        if i in leaders:flush(i-1 if i and not I[i-1]['base'] in('goto',) else i)
        def E_(s,pure=False,prec=0,kind='',v=None):
            g=set();
            for e in used:g|=e.regs;pure=pure and (e.pure or not e.s)
            return E(s,g,pure,kind,v,prec)
        def stmt(s):
            flush(i,lambda r_,x:not x.pure and x.kind not in('new','sb'));stm[i].append(s)
        if b.startswith('const'):
            if 'num' in d or('val' in d and len(d['val'])<60):
                if any(r not in (inn[j] if inn[j] is not None else {r:0}) for j in usesof(i)):
                    flush(i,lambda q_,x:r in x.regs)
                    t='?f' if 'num' in d else None
                    stm[i].append('%s = %s;'%(names(r),lit(d['num'],t) if 'num' in d else q(d['val'])))
            elif 'val' in d:define(i,r,E(q(d['val']),pure=True))
            else:define(i,r,E(ty(d['cl'])+'.class',pure=True))
        elif b.startswith('move-result'):
            p=I[i-1]
            e=p['res']
            if p.get('sbr') :
                if p['sbr']!=r and p['sbr'] in pend:
                    x=pend.pop(p['sbr']);order.remove(p['sbr']);setp(i,r,x)
                continue
            define(i,r,e)
        elif b=='move-exception':stm[i].append('%s = <caught>;'%names(r))
        elif b.startswith('move'):
            if (inn[i] or {}).get(u[0]):
                if any(r not in (inn[j] if inn[j] is not None else {r:0}) for j in usesof(i)):
                    s=use(i,u[0],'?f');flush(i,lambda q_,x:r in x.regs);stm[i].append('%s = %s;'%(names(r),s))
            else:
                s=use(i,u[0]);e=E_(s,True);
                if used and used[0].kind=='sb':setp(i,r,used[0])
                else:
                    e.pure=True if s==names(u[0]) else e.pure;define(i,r,e)
        elif b.startswith('invoke'):
            mn,cl=d['mn'],d['cls'];res=i+1<N and I[i+1]['base'].startswith('move-result')
            if cl=='Ljava/lang/StringBuilder;' and u[0] in pend and pend[u[0]].kind in('new','sb'):
                sb=pend[u[0]];T=d['types']
                if mn=='<init>':
                    a=[use(i,z,t) for z,t in zip(u[1:],T[1:])]
                    a=[] if T[1:]==['I'] else a
                    pend[u[0]]=E('',set().union(*[e.regs for e in used]) if used else (),True,'sb',a);continue
                if mn=='append' and len(u)==2 and sb.kind=='sb':
                    a=use(i,u[1],T[1],True)
                    for e in used:sb.regs|=e.regs
                    sb.v.append(a);d['sbr']=u[0];continue
                if mn=='toString':
                    pend.pop(u[0]);order.remove(u[0]);ps=sb.v or ['""']
                    if not any(p.startswith('"') for p in ps[:2]):ps=['""']+ps
                    d['res']=E(' + '.join(ps),sb.regs,True,'',None,1);continue
            if mn=='<init>' and u[0] in pend and pend[u[0]].kind=='new':
                n=pend.pop(u[0]);order.remove(u[0]);a=[use(i,z,t) for z,t in zip(u[1:],d['types'][1:])]
                s='new %s(%s)'%(ty(cl),', '.join(a))
                if cl in LAM:s='λ %s(%s)'%(LAM[cl],', '.join(a))
                elif 'IA;' in cl:s='null'
                define(i,u[0],E_(s),n.v);continue
            a=[use(i,z,t,k==0 and 'static' not in b) for k,(z,t) in enumerate(zip(u,d['types']))]
            if 'static' in b:s='%s%s(%s)'%('' if cl==c['name'] else ty(cl)+'.',mn,', '.join(a))
            elif mn=='<init>':s='%s(%s)'%('super' if cl!=c['name'] else 'this',', '.join(a[1:]))
            else:
                o='super' if 'super' in b else a[0]
                s='%s%s(%s)'%('' if o=='this' else o+'.',mn,', '.join(a[1:]))
            g=re.match(r'-\$\$Nest\$f(get|put)(\w+)',mn)
            if g:s='%s.%s'%(a[0],g[2])+(' = '+a[1] if g[1]=='put' else '')
            g=re.match(r'-\$\$Nest\$sfget(\w+)',mn)
            if g:s=ty(cl)+'.'+g[1]
            g=re.match(r'-\$\$Nest\$sm(\w+)',mn)
            if g:s=ty(cl)+'.'+g[1]+'('+', '.join(a)+')'
            g=re.match(r'-\$\$Nest\$m(\w+)',mn)
            if g:s='%s.%s(%s)'%(a[0],g[1],', '.join(a[1:])) if a else g[1]+'()'
            e=E_(s)
            if res:d['res']=e;flush(i,lambda r_,x:not x.pure and x.kind not in('new','sb'))
            else:stmt(s+';')
        elif b=='filled-new-array':d['res']=E_('{%s}'%', '.join(use(i,z,d['at'][1:]) for z in u))
        elif b=='new-instance':setp(i,r,E('new '+ty(d['cl']),(),True,'new',i))
        elif b=='goto':flush(i)
        elif b.startswith('if-'):
            o=IFOP[b[3:5]];e0=pend.get(u[0])
            if len(u)==1 and e0 and e0.kind=='cmp':
                use(i,u[0]);cond[i]=(e0.v[0],o,e0.v[1])
            else:
                x=use(i,u[0],None,True);y=use(i,u[1]) if len(u)>1 else ('false' if d.get('zb') else '0')
                cond[i]=(x,o,y)
            flush(i)
        elif b.endswith('-switch'):s=use(i,u[0]);flush(i);cond[i]=s
        elif b.startswith('return'):
            s=use(i,u[0],ret) if u else '';stmt(('return '+s).strip()+';')
        elif b=='throw':stmt('throw %s;'%use(i,u[0]))
        elif b.startswith('monitor'):stmt('%s(%s);'%(b,use(i,u[0])))
        elif b=='fill-array-data':
            w,n,fo=d['raw'];at_=pend.get(u[0]);t=''
            if at_:t=at_.s
            t=t or arrt.get(u[0],'')
            f={1:'b',2:'H',4:'i',8:'q'}[w]
            if 'float' in t:f='f'
            if 'double' in t:f='d'
            vals=struct.unpack_from('<%d%s'%(n,f),dex,fo);s=', '.join('%.6g'%v if f in'fd' else (str(v) if abs(v)<65536 else hex(v&0xffffffff)) for v in vals)
            if at_ and at_.kind=='na':at_.s=t.split('[')[0]+'[] {'+s+'}';at_.kind=''
            else:stmt('%s = {%s};'%(use(i,u[0]),s))
        elif b.startswith('cmp'):
            t={'l':'J','f':'F','d':'D'}[b.split('-')[1][0]];x=use(i,u[0],t,True);y=use(i,u[1],t,True)
            e=E_('cmp(%s, %s)'%(x,y),True,0,'cmp',(x,y));define(i,r,e)
        elif b.startswith('iget'):o=use(i,u[0],None,True);e=E_(('' if o=='this' else o+'.')+d['fld'][1]);define(i,r,e)
        elif b.startswith('sget'):cl,n,_=d['fld'];define(i,r,E(n if cl==c['name'] else ty(cl)+'.'+n))
        elif b.startswith('iput'):
            v=use(i,u[0],d['fld'][2]);o=use(i,u[1],None,True);stmt('%s%s = %s;'%('' if o=='this' else o+'.',d['fld'][1],v))
        elif b.startswith('sput'):cl,n,t=d['fld'];v=use(i,u[0],t);stmt('%s = %s;'%(n if cl==c['name'] else ty(cl)+'.'+n,v))
        elif b.startswith('aget'):o=use(i,u[0],None,True);k=use(i,u[1]);define(i,r,E_('%s[%s]'%(o,k)))
        elif b.startswith('aput'):v=use(i,u[0],'?f');o=use(i,u[1],None,True);k=use(i,u[2]);stmt('%s[%s] = %s;'%(o,k,v))
        elif b=='array-length':define(i,r,E_(use(i,u[0],None,True)+'.length',True))
        elif b=='new-array':
            arrt[r]=ty(d['cl'][1:]);n=use(i,u[0]);e=E_('new %s[%s]'%(ty(d['cl'][1:]),n),False,0,'na');define(i,r,e)
        elif b=='check-cast':
            s=use(i,u[0]);e=used[0] if used else E('null');define(i,r,E('(%s) %s'%(ty(d['cl']),s),e.regs,e.pure,'',None,1)) if s!=names(r) or r in params else None
        elif b=='instance-of':define(i,r,E_('%s instanceof %s'%(use(i,u[0]),ty(d['cl'])),True,1))
        else:
            p=b.split('-');t={'float':'F','double':'D','long':'J','int':'I'}.get(p[-1]) or {'float':'F','double':'D','long':'J','int':'I'}.get(p[1] if len(p)>1 else '')
            if len(p)==3 and p[1]=='to':define(i,r,E_('(%s) %s'%(p[2],use(i,u[0],{'float':'F','double':'D','long':'J','int':'I'}[p[0]],True)),True,1))
            elif p[0]in('neg','not'):define(i,r,E_({'neg':'-','not':'~'}[p[0]]+use(i,u[0],t,True),True,1))
            elif p[0]in AR or p[0]=='rsub':
                x=use(i,u[0],t,True);y=str(d['num']) if 'num' in d else use(i,u[1],t,True)
                if 'num' in d and p[0]=='and':y=hex(d['num']) if d['num']>9 else y
                s='%s - %s'%(y,x) if p[0]=='rsub' else '%s %s %s'%(x,AR[p[0]],y)
                s=s.replace('+ -','- ');define(i,r,E_(s,True,1))
            else:raise Exception('op '+d['op'])
    flush(N-1)
    # --- structured printing
    L=[];need=set();body=[]
    def lab(i):need.add(i);return 'L%d'%i
    def emit(lo,hi,ind,brk,hard=False):
        i=lo
        while i<hi:
            d=I[i];pre='    '*ind
            if i in catchat:body.append((None,pre+'// catch (%s):'%' | '.join(sorted(catchat[i]))))
            body.append((i,pre))
            if i in tries:body.append((None,pre+'// try, on '+', '.join('%s -> %s'%(ty(t) if t!='<any>' else 'any',lab(h)) for t,h in tries[i])))
            if inn[i] is None:i+=1;continue
            for s in stm[i]:body.append((None,pre+s))
            if d['base']=='goto':
                t=at(d['tgt'])
                if t!=i+1 and not(i==hi-1 and t==brk):body.append((None,pre+('continue ' if t<=i else 'goto ')+lab(t)+';'))
            elif d['base'].startswith('if-'):
                t=at(d['tgt']);x,o,y=cond[i]
                if i<t<=hi and t>i+1 and not(hard and t==hi):
                    e=I[t-1];els=None
                    if e['base']=='goto' and t-1>i:
                        g=at(e['tgt'])
                        if t<g<=hi and not(hard and g==hi):els=g
                    body.append((None,pre+'if (%s) {'%cx(x,NEG[o],y)))
                    emit(i+1,t,ind+1,els if els else (brk if t==hi else t),bool(els))
                    if els:
                        body.append((None,pre+'} else {'));emit(t,els,ind+1,brk if els==hi else els);body.append((None,pre+'}'));i=els;continue
                    body.append((None,pre+'}'));i=t;continue
                body.append((None,pre+'if (%s) %s;'%(cx(x,o,y),('continue ' if t<=i else 'goto ')+lab(t))))
            elif d['base'].endswith('-switch'):
                g=defaultdict(list)
                for k,z in d['cases']:g[at(z)].append(str(k))
                body.append((None,pre+'switch (%s) { %s }'%(cond[i],' '.join('case %s: goto %s;'%(','.join(k),lab(z)) for z,k in g.items() if z!=i+1))))
            i+=1
    def cx(x,o,y):
        if y=='0' and re.search(r'(^|\.)(is|has|equals|contains|startsWith|endsWith|matches|can|find\(|add\(|exists|put|start|remove|allow|request)\w*[^ ]*\)$',x) :return ('!' if o=='==' else '')+x
        if ' instanceof ' in x and y=='0':return ('!' if o=='==' else '')+x
        return '%s %s %s'%(x,o,y)
    sys.setrecursionlimit(9000);emit(0,N,2,None)
    lastln=None
    for i,s in body:
        if i is None:L.append(s)
        elif i in need:L.append(s[:-4]+'  L%d:'%i)
    return L
os.makedirs(out,exist_ok=True);files=defaultdict(list);bad=0
for c in classes:
    if 'ExternalSynthetic' in c['name'] or c['name'].split('/')[-1].startswith(('R$','R;')) or '-IA' in c['name']:continue
    top=c['name'].split('/')[-1].rstrip(';').split('$')[0];L=files[top]
    L.append('class %s extends %s%s {'%(ty(c['name']),ty(c['sup']),' implements '+', '.join(map(ty,c['ifs'])) if c['ifs'] else ''))
    for f in c['fields']:
        a=re.findall(r'\((.*)\)',f['access']);a=a[0].lower().replace('synthetic','').strip() if a else ''
        v=f['value'];L.append('    %s %s %s%s;'%(a,ty(f['type']),f['name'],' = '+v if v not in(None,'null') and 'final' in a else ''))
    for m in c['methods']:
        if '$$Nest$' in m['name'] or 'r8$lambda' in m['name']:continue
        pt=split(m['type'][1:m['type'].index(')')]);a=re.findall(r'\((.*)\)',m['access']);a=a[0].lower().replace('synthetic','').replace('constructor','').strip() if a else ''
        ln=min(m['lines'].values()) if m['lines'] else 0
        L.append('');L.append('    %s %s %s(%s) {  // source line ~%d'%(a,ty(m['type'].split(')')[1]),m['name'],', '.join('%s p%d'%(ty(t),i+1) for i,t in enumerate(pt)),ln))
        try:L+=gen(c,m)
        except Exception as e:
            bad+=1;L.append('        /* could not translate: %r */'%e);L+=['        '+t for _,_,t in m['ins']]
        L.append('    }')
    L.append('}');L.append('')
for k,L in files.items():
    t='\n'.join(re.sub(r'^(    +) +(\S)',r'\1\2',s) if False else s for s in L);open(os.path.join(out,k+'.java'),'w',encoding='utf-8',newline='\n').write(t)
    print(k,len(L),len(t))
print('failed methods:',bad)
