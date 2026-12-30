# every string constant and every called method in app code must show up in the pseudo-code
import re,sys,glob,json
dis=open(sys.argv[1],encoding='utf-8',errors='replace').read();src=''.join(open(f,encoding='utf-8').read() for f in glob.glob(sys.argv[2]+'/*.java'))
calls=0;miss={}
cls='';skip=False
for ln in dis.split('\n'):
    m=re.search(r'\|\[[0-9a-f]+\] (\S+?):\(',ln)
    if m: cls=m[1];skip='ExternalSynthetic' in cls or 'r8$lambda' in cls or '$$Nest' in cls
    if skip: continue
    m=re.search(r'invoke-\S+ \{.*?\}, (\S+?);\.([^:]+):',ln)
    if m:
        calls+=1;n=m[2]
        if n in('<init>','append','toString') : continue
        g=re.match(r'-\$\$Nest\$(?:sfget|fget|fput|sm|m)(.+)',n);n=g[1] if g else n
        n=re.sub(r'\$r8\$lambda.*','',n)
        if n and n not in src: miss[n]=miss.get(n,0)+1
strs=set(re.findall(r'const-string(?:/jumbo)? v\d+, "([^"\\]{4,})" // string',dis))
print('calls',calls,'missing',miss);print('strings',len(strs),'missing',[s for s in strs if s not in src and s.isascii()][:20])
