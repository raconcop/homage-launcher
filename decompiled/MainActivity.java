class MainActivity.10 extends BroadcastReceiver {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~2069
        this$0 = p1;
        super();
        return;
    }

    public void onReceive(Context p1, Intent p2) {  // source line ~2072
        // try, on RuntimeException -> L100
        v2 = p2.getIntExtra("id", -1);
        v3 = this$0.termuxPending;
        v2 = (String) v3.remove(Integer.valueOf(v2));
        p2 = Termux.parse(p2);
        if (p2.err > 0) {
            if (p2.errmsg != 0) {
                if (!p2.errmsg.isEmpty()) {
                    p1 = this$0;
                    p1.print("termux error: " + p2.errmsg.trim(), Config.RED);
                    if (p2.errmsg.contains("allow-external-apps")) {
                        this$0.print("in Termux run: echo 'allow-external-apps = true' >> ~/.termux/termux.properties", Config.DIM);
                    }
                    return;
                }
            }
        }
        if (v2 != 0) {
            v1 = "$ " + v2;
            this$0.print(v1, Config.GREEN);
        }
        if (!p2.stdout.isEmpty()) {
            v0 = this$0;
            v0.print(MainActivity.limitLines(p2.stdout), Config.FG);
        }
        if (!p2.stderr.isEmpty()) {
            v0 = this$0;
            v0.print(MainActivity.limitLines(p2.stderr), Config.RED);
        }
        if (p2.exitCode != 0) {
            p1 = "exit " + p2.exitCode;
            this$0.print(p1, Config.DIM);
        } else {
            if (p2.stdout.isEmpty()) {
                if (p2.stderr.isEmpty()) {
                    this$0.print("(no output)", Config.DIM);
                    goto L104;
                    // catch (RuntimeException):
                  L100:
                    p1 = <caught>;
                    this$0.printError("termux", p1);
                }
            }
        }
      L104:
        return;
    }
}

class MainActivity.11 extends Object implements Runnable {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~2176
        this$0 = p1;
        super();
        return;
    }

    public void run() {  // source line ~2178
        v0 = this$0.donutSpan;
        if (v0 == 0) {
            return;
        }
        if (this$0.log.getSpanStart(v0) >= 0) {
            v1 = System.currentTimeMillis();
            if (v1 > this$0.donutUntil) {
            } else {
                v0.a = v0.a + 0.07f;
                v0.b = v0.b + 0.03f;
                v1 = v0.d;
                v2 = v0.a;
                v1.frame(v2, v0.b);
                this$0.output.invalidate();
                this$0.ui.postDelayed(this, 50L);
                return;
            }
        }
        this$0.donutSpan = null;
        return;
    }
}

class MainActivity.12 extends Object implements Runnable {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~2196
        this$0 = p1;
        super();
        return;
    }

    public void run() {  // source line ~2198
        v0 = this$0.weatherSpan;
        if (v0 == 0) {
            return;
        }
        if (this$0.log.getSpanStart(v0) < 0) {
            this$0.weatherSpan = null;
            return;
        }
        v1 = System.currentTimeMillis();
        if (v1 > this$0.weatherAnimUntil) {
            return;
        }
        v1 = v1 - v0.t0;
        v0.art.frame(((float) v1) / 1000f);
        if (v1 < 500L) {
            v5 = 1;
        } else {
            v5 = 0;
        }
        if (v5 != 0) {
            v1 = Math.min(v0.art.H, ((int) ((((long) v0.art.H) * v1) / 500L)) + 1);
        } else {
            v1 = v0.art.H;
        }
        v0.rowsShown = v1;
        this$0.output.invalidate();
        v0 = this$0.ui;
        if (v5 != 0) {
            v1 = 33;
        } else {
            v1 = 125;
        }
        v0.postDelayed(this, v1);
        return;
    }
}

class MainActivity.14 extends Object implements Runnable {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~2411
        this$0 = p1;
        super();
        return;
    }

    public void run() {  // source line ~2413
        if (this$0.pomoOn() == 0) {
            return;
        }
        v0 = System.currentTimeMillis();
        v3 = 0;
      L9:
        if (v0 >= this$0.pomoPhaseEnd) {
            if (this$0.pomoBreak != 0) {
                this$0.pomoBreak = false;
                v3 = this$0;
                v3.pomoRound = v3.pomoRound + 1;
                v3 = this$0;
                v3.pomoPhaseStart = v3.pomoPhaseEnd;
                v3 = this$0;
                v7 = v3.pomoPhaseEnd;
                v3.pomoPhaseEnd = v7 + (((long) this$0.pomoWorkMin) * 60000L);
            } else {
                this$0.pomoBreak = true;
                v3 = this$0;
                v3.pomoDone = v3.pomoDone + 1;
                v3 = this$0;
                v3.pomoPhaseStart = v3.pomoPhaseEnd;
                v3 = this$0;
                v7 = v3.pomoPhaseEnd;
                v3.pomoPhaseEnd = v7 + (((long) this$0.pomoBreakMin()) * 60000L);
            }
            v3 = 1;
            continue L9;
        }
        if (v3 != 0) {
            this$0.pomoSave();
            if ((v0 - this$0.pomoPhaseStart) < 5000L) {
                this$0.buzz();
            }
        }
        this$0.renderPomodoro();
        this$0.ui.postDelayed(this, 500L - (v0 % 500L));
        return;
    }
}

class MainActivity.16 extends Object implements Runnable {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~2893
        this$0 = p1;
        super();
        return;
    }

    public void run() {  // source line ~2895
        v0 = this$0.typeHide[0];
        if (v0 == 0) {
            return;
        }
        v2 = this$0.log.getSpanStart(v0);
        v0 = this$0.log.getSpanEnd(v0);
        if (v2 >= 0) {
            if (v0 <= v2) {
            } else {
                v4 = this$0;
                v4.setTypeHide(Math.min(v0, v2 + Math.max(4, (v0 - v2) / 7)), v0);
                v0 = this$0.output;
                v0.setText(this$0.log);
                if (this$0.typeHide[0] != 0) {
                    this$0.ui.postDelayed(this, 16L);
                }
                return;
            }
        }
        this$0.typeHide[0] = 0;
        v0 = this$0.output;
        v0.setText(this$0.log);
        return;
    }
}

class MainActivity.1 extends Object implements Runnable {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~156
        this$0 = p1;
        super();
        return;
    }

    public void run() {  // source line ~158
        v0 = System.currentTimeMillis();
        if ((v0 - this$0.lastStatsAt) >= 30000L) {
            this$0.refreshHeader();
            this$0.maybeMorningWeather();
            this$0.lastStatsAt = v0;
        } else {
            if (this$0.charging != 0) {
                if (this$0.animOn() != 0) {
                    this$0.refreshHeader();
                }
            }
        }
        this$0.refreshClock();
        this$0.refreshTimer();
        v0 = this$0.ui;
        v0.postDelayed(this, 1000L - (System.currentTimeMillis() % 1000L));
        return;
    }
}

class MainActivity.2 extends BroadcastReceiver {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~167
        this$0 = p1;
        super();
        return;
    }

    public void onReceive(Context p1, Intent p2) {  // source line ~168
        this$0.appsDirty = true;
        return;
    }
}

class MainActivity.3 extends GestureDetector.SimpleOnGestureListener {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~392
        this$0 = p1;
        super();
        return;
    }

    static void lambda$onFling$0(MainActivity p1) {  // source line ~406
        p1.appListMacro();
        return;
    }

    static void lambda$onFling$1(MainActivity p1) {  // source line ~406
        p1.showKeyboard();
        return;
    }

    static void lambda$onFling$2(MainActivity p1) {  // source line ~411
        p1.openNote();
        return;
    }

    static void lambda$onFling$3(MainActivity p1) {  // source line ~411
        p1.openCamera();
        return;
    }

    public boolean onDown(MotionEvent p1) {  // source line ~394
        v1 = this$0;
        v1.atBottomOnDown = v1.scroll.canScrollVertically(1) ^ 1;
        return false;
    }

    public boolean onFling(MotionEvent p1, MotionEvent p2, float p3, float p4) {  // source line ~399
        v0 = 0;
        if (p1 != 0) {
            if (p2 == 0) {
            } else {
                v1 = p1.getY();
                v1 = v1 - p2.getY();
                v2 = p2.getX();
                v2 = Math.abs(v2 - p1.getX());
                if (this$0.atBottomOnDown != 0) {
                    if (v1 > ((float) this$0.dp(60))) {
                        if (v1 > (v2 * 1.5f)) {
                            if (p4 < ((float) (-this$0.dp(250)))) {
                                p2 = this$0.getWindow().getDecorView().getHeight();
                                if (p2 > 0) {
                                    if (p1.getRawY() >= (((float) p2) / 2f)) goto L56;
                                }
                                v0 = 1;
                              L56:
                                p1 = this$0.ui;
                                v8 = this$0;
                                if (v0 != 0) {
                                    p2 = λ lambda$onFling$0(v8);
                                } else {
                                    p2 = λ lambda$onFling$1(v8);
                                }
                                p1.post(p2);
                                return true;
                            }
                        }
                    }
                }
                p2 = p2.getX();
                p2 = p2 - p1.getX();
                p1 = Math.abs(p2);
                if (p1 > ((float) this$0.dp(90))) {
                    p1 = Math.abs(p2);
                    if (p1 > (Math.abs(v1) * 1.5f)) {
                        p1 = Math.abs(p3);
                        if (p1 > ((float) this$0.dp(250))) {
                            p1 = this$0.ui;
                            v8 = this$0;
                            if (p2 > 0f) {
                                p2 = λ lambda$onFling$2(v8);
                            } else {
                                p2 = λ lambda$onFling$3(v8);
                            }
                            p1.post(p2);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}

class MainActivity.4 extends Object implements TextWatcher {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~472
        this$0 = p1;
        super();
        return;
    }

    public void afterTextChanged(Editable p1) {  // source line ~476
        if (this$0.suppressWatcher == 0) {
            v1 = this$0;
            v1.onTyped(p1.toString());
        }
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4) {  // source line ~0
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4) {  // source line ~0
        return;
    }
}

class MainActivity.5 extends Object implements Runnable {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~611
        this$0 = p1;
        super();
        return;
    }

    public void run() {  // source line ~613
        if (this$0.cursorView == 0) {
            return;
        }
        v0 = this$0;
        v0.blinkOn = v0.blinkOn ^ 1;
        this$0.cursorView.setVisibility(0);
        v1 = 1f;
        if (this$0.animOn() != 0) {
            v0 = this$0.cursorView.animate();
            if (this$0.blinkOn != 0) {
            } else {
                v1 = 0;
            }
            v0.alpha(v1).setDuration(180L).start();
        } else {
            v0 = this$0.cursorView;
            if (this$0.blinkOn != 0) {
            } else {
                v1 = 0;
            }
            v0.setAlpha(v1);
        }
        this$0.ui.postDelayed(this, 600L);
        return;
    }
}

class MainActivity.6 extends ClickableSpan {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~1263
        this$0 = p1;
        super();
        return;
    }

    public void onClick(View p1) {  // source line ~1264
        this$0.answer(true);
        return;
    }

    public void updateDrawState(TextPaint p1) {  // source line ~1265
        p1.setUnderlineText(false);
        return;
    }
}

class MainActivity.7 extends ClickableSpan {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~1270
        this$0 = p1;
        super();
        return;
    }

    public void onClick(View p1) {  // source line ~1271
        this$0.answer(false);
        return;
    }

    public void updateDrawState(TextPaint p1) {  // source line ~1272
        p1.setUnderlineText(false);
        return;
    }
}

class MainActivity.8 extends CameraManager.TorchCallback {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~1372
        this$0 = p1;
        super();
        return;
    }

    public void onTorchModeChanged(String p1, boolean p2) {  // source line ~1373
        this$0.torchOn = p2;
        return;
    }
}

class MainActivity.9 extends ClickableSpan {
    final MainActivity this$0;
    final int val$idx;

     void <init>(MainActivity p1, int p2) {  // source line ~1525
        this$0 = p1;
        val$idx = p2;
        super();
        return;
    }

    public void onClick(View p1) {  // source line ~1527
        p1 = this$0.noteLines();
        v0 = val$idx;
        if (v0 < p1.size()) {
            if (((String) p1.get(val$idx)).startsWith("- ") != 0) {
                v0 = val$idx;
                p1.set(v0, "x " + ((String) p1.get(v0)).substring(2));
                this$0.writeNote(p1);
                v0 = this$0;
                v5 = "done: " + ((String) p1.get(val$idx)).substring(2);
                v0.print(v5, Config.GREEN);
            }
        }
        return;
    }

    public void updateDrawState(TextPaint p1) {  // source line ~1534
        p1.setUnderlineText(false);
        return;
    }
}

class MainActivity.AppSpan extends ClickableSpan {
    private final Apps.App app;
    final MainActivity this$0;

     void <init>(MainActivity p1, Apps.App p2) {  // source line ~1018
        this$0 = p1;
        super();
        app = p2;
        return;
    }

    public void onClick(View p1) {  // source line ~1020
        // try, on RuntimeException -> L4
        this$0.launch(app);
        goto L8;
        // catch (RuntimeException):
      L4:
        p1 = <caught>;
        this$0.printError("open", p1);
      L8:
        return;
    }

    public void updateDrawState(TextPaint p1) {  // source line ~1023
        p1.setColor(Config.YELLOW);
        p1.setUnderlineText(false);
        return;
    }
}

class MainActivity.Calc extends Object {
    private int i;
    private final String s;

     void <init>(String p1) {  // source line ~1454
        super();
        i = 0;
        s = p1.replace(" ", "").replace("x", "*").replace("×", "*").replace("÷", "/").replace(",", "");
        return;
    }

    private double atom() {  // source line ~1472
        v0 = i;
        if (v0 < s.length()) {
            if (s.charAt(i) == 40) {
                i = i + 1;
                v0 = sum();
                v2 = i;
                if (v2 < s.length()) {
                    if (s.charAt(i) == 41) {
                        i = i + 1;
                        return v0;
                    }
                }
                v4 = new IllegalArgumentException("missing )");
                throw v4;
            }
        }
        v0 = i;
      L36:
        v1 = i;
        if (v1 < s.length()) {
            if (!Character.isDigit(s.charAt(i))) {
                if (s.charAt(i) != 46) goto L58;
            }
            i = i + 1;
            continue L36;
        }
      L58:
        v1 = i;
        if (v0 == v1) {
            v1 = i;
            v0 = new IllegalArgumentException;
            if (v1 < s.length()) {
                v4 = "unexpected '" + s.charAt(i) + "'";
            } else {
                v4 = "incomplete";
            }
            super(v4);
            throw v0;
        }
        return Double.parseDouble(s.substring(v0, v1));
    }

    private double pow() {  // source line ~1469
        v0 = unary();
        v2 = i;
        if (v2 < s.length()) {
            if (s.charAt(i) == 94) {
                i = i + 1;
                v0 = Math.pow(v0, pow());
            }
        }
        return v0;
    }

    private double prod() {  // source line ~1459
        v0 = pow();
      L2:
        v2 = i;
        if (v2 < s.length()) {
            v2 = s.charAt(i);
            if (v2 == 42) {
                i = i + 1;
                v0 = v0 * pow();
                continue L2;
            }
            if (v2 == 47) {
                i = i + 1;
                v2 = pow();
                if (v2 != 0.0) {
                    v0 = v0 / v2;
                    continue L2;
                }
                v6 = new IllegalArgumentException("divide by zero");
                throw v6;
            }
            if (v2 == 37) {
                i = i + 1;
                v0 = v0 % pow();
                continue L2;
            }
        }
        return v0;
    }

    private double sum() {  // source line ~1457
        v0 = prod();
      L2:
        v2 = i;
        if (v2 < s.length()) {
            v2 = s.charAt(i);
            if (v2 == 43) {
                i = i + 1;
                v0 = v0 + prod();
                continue L2;
            }
            if (v2 == 45) {
                i = i + 1;
                v0 = v0 - prod();
                continue L2;
            }
        }
        return v0;
    }

    private double unary() {  // source line ~1470
        v0 = i;
        if (v0 < s.length()) {
            if (s.charAt(i) == 45) {
                i = i + 1;
                return -unary();
            }
        }
        v0 = i;
        if (v0 < s.length()) {
            if (s.charAt(i) == 43) {
                i = i + 1;
                return unary();
            }
        }
        return atom();
    }

     double parse() {  // source line ~1456
        v0 = sum();
        v2 = i;
        if (v2 == s.length()) {
            return v0;
        }
        v0 = new IllegalArgumentException("unexpected '" + s.charAt(i) + "'");
        throw v0;
    }
}

class MainActivity.DonutSpan extends ReplacementSpan {
     float a;
     float b;
    final Donut d;
    private final Paint pen;
    final float scale;

     void <init>(Donut p1, float p2) {  // source line ~2111
        super();
        a = 1f;
        b = 1f;
        v0 = new Paint(1);
        pen = v0;
        d = p1;
        scale = p2;
        return;
    }

    private float cw() {  // source line ~2115
        return pen.measureText("M");
    }

    private float lh() {  // source line ~2116
        return cw() * 2f;
    }

    private void setup(Paint p1) {  // source line ~2114
        pen.set(p1);
        v0 = pen;
        v0.setTextSize(p1.getTextSize() * scale);
        return;
    }

    public void draw(Canvas p1, CharSequence p2, int p3, int p4, float p5, int p6, int p7, int p8, Paint p9) {  // source line ~2129
        setup(p9);
        v1 = cw();
        v2 = lh();
        v3 = pen.getFontMetrics();
        v4 = ((float) p7) - (((float) d.H) * v2);
        v5 = {Config.DIM, Config.DIM, Config.GREEN, Config.GREEN, Config.GREEN, Config.CYAN, Config.CYAN, Config.YELLOW, Config.YELLOW, Config.ORANGE, Config.ORANGE, Config.FG};
        v7 = 0;
      L33:
        if (v7 < d.H) {
            v8 = (((((float) v7) * v2) + v4) + ((v2 - (v3.descent - v3.ascent)) / 2f)) - v3.ascent;
            v9 = 0;
          L49:
            if (v9 < d.W) {
                v10 = d.lum[v7][v9];
                if (v10 < 0) {
                } else {
                    pen.setColor(v5[v10]);
                    v11 = new char[1];
                    v11[0] = d.chars[v7][v9];
                    p1.drawText(v11, 0, 1, p5 + (((float) v9) * v1), v8, pen);
                }
                v9 = v9 + 1;
                continue L49;
            }
            v7 = v7 + 1;
            continue L33;
        }
        return;
    }

    public int getSize(Paint p1, CharSequence p2, int p3, int p4, Paint.FontMetricsInt p5) {  // source line ~2118
        setup(p1);
        p2 = Math.round(lh() * ((float) d.H));
        if (p5 != 0) {
            p1 = p1.getFontMetricsInt();
            p3 = p1.descent;
            p5.bottom = p3;
            p5.descent = p3;
            p1 = p1.descent - p2;
            p5.top = p1;
            p5.ascent = p1;
            p5.leading = 0;
        }
        return Math.round(cw() * ((float) d.W));
    }
}

class MainActivity.Progress extends Object implements Runnable {
    private final List doneMs;
    private final List doneSteps;
    private boolean finished;
    private int frame;
    private final Object mark;
    private String step;
    private long stepAt;
    private float target;
    final MainActivity this$0;
    private final String title;
    private float value;

     void <init>(MainActivity p1, String p2) {  // source line ~2936
        this$0 = p1;
        super();
        v0 = new ArrayList();
        doneSteps = v0;
        v0 = new ArrayList();
        doneMs = v0;
        step = "";
        stepAt = System.currentTimeMillis();
        value = 0f;
        target = 0.04f;
        frame = 0;
        finished = false;
        v0 = new Object();
        mark = v0;
        title = p2;
        p1.finishTyping();
        if (p1.log.length() > 0) {
            p1.log.append("\n");
        }
        v1 = p1.log.length();
        MainActivity.add(p1.log, p2, Config.FG);
        p2 = p1.log;
        p2.setSpan(v0, v1, p1.log.length(), 33);
        p2 = p1.output;
        p2.setText(p1.log);
        p1.ui.post(this);
        return;
    }

     void done() {  // source line ~2966
        finished = true;
        this$0.ui.removeCallbacks(this);
        v0 = this$0.log.getSpanStart(mark);
        v1 = this$0.log.getSpanEnd(mark);
        this$0.log.removeSpan(mark);
        if (v0 >= 0) {
            if (v1 >= v0) {
                if (v0 > 0) {
                    v3 = v0 - 1;
                    if (this$0.log.charAt(v3) == 10) {
                        v0 = v3;
                    }
                }
                this$0.log.delete(v0, v1);
                v0 = this$0.output;
                v0.setText(this$0.log);
            }
        }
        return;
    }

    public void run() {  // source line ~2978
        v0 = this$0.log.getSpanStart(mark);
        v1 = this$0.log.getSpanEnd(mark);
        if (finished == 0) {
            if (v0 < 0) {
            } else {
                frame = frame + 1;
                v2 = value;
                value = v2 + ((target - v2) * 0.08f);
                v2 = Math.min(0.99f, value + Math.min(0.08f, ((float) (System.currentTimeMillis() - stepAt)) / 120000f));
                v4 = new SpannableStringBuilder();
                MainActivity.add(v4, title, Config.FG);
                v6 = 0;
              L48:
                if (v6 < doneSteps.size()) {
                    v4.append("\n");
                    MainActivity.add(v4, "  ✓ ", Config.GREEN);
                    MainActivity.add(v4, (String) doneSteps.get(v6), Config.DIM);
                    v7 = Locale.US;
                    MainActivity.add(v4, String.format(v7, "  %.1fs", {Float.valueOf(((float) ((Long) doneMs.get(v6)).longValue()) / 1000f)}), Config.DIM);
                    v6 = v6 + 1;
                    continue L48;
                }
                if (!step.isEmpty()) {
                    v4.append("\n");
                    v6 = MainActivity.SPIN;
                    v11 = frame / 2;
                    v6 = "  " + v6[v11 % MainActivity.SPIN.length] + " ";
                    MainActivity.add(v4, v6, Config.YELLOW);
                    MainActivity.add(v4, step, Config.FG);
                    v6 = Locale.US;
                    MainActivity.add(v4, String.format(v6, "  %.1fs", {Float.valueOf(((float) (System.currentTimeMillis() - stepAt)) / 1000f)}), Config.ORANGE);
                }
                v4.append("\n");
                MainActivity.add(v4, "  ", Config.DIM);
                v7 = Math.round(((float) 24) * v2);
                v8 = frame % 30;
                v9 = 0;
              L137:
                if (v9 < 24) {
                    if (v9 < v7) {
                        v10 = 1;
                    } else {
                        v10 = 0;
                    }
                    if (v10 != 0) {
                        v11 = 9473;
                    } else {
                        if (v9 == v7) {
                            v11 = 9594;
                        } else {
                            v11 = 9472;
                        }
                    }
                    if (v10 != 0) {
                        if (v9 != v8) {
                            if (v9 == v8 - 1) {
                            } else {
                                v10 = Config.GREEN;
                                goto L159;
                            }
                        }
                        v10 = Config.FG;
                    } else {
                        v10 = Config.DIM;
                    }
                  L159:
                    MainActivity.add(v4, String.valueOf(v11), v10);
                    v9 = v9 + 1;
                    continue L137;
                }
                v3 = Locale.US;
                v2 = String.format(v3, " %3d%%", {Integer.valueOf(Math.round(v2 * 100f))});
                MainActivity.add(v4, v2, Config.ORANGE);
                this$0.log.replace(v0, v1, v4);
                v1 = this$0.log;
                v2 = mark;
                v1.setSpan(v2, v0, v4.length() + v0, 33);
                v0 = this$0.output;
                v0.setText(this$0.log);
                this$0.scrollToBottom();
                this$0.ui.postDelayed(this, 60L);
            }
        }
        return;
    }

     void step(String p1, float p2) {  // source line ~2958
        v0 = System.currentTimeMillis();
        if (!step.isEmpty()) {
            doneSteps.add(step);
            v2 = doneMs;
            v2.add(Long.valueOf(v0 - stepAt));
        }
        step = p1;
        stepAt = v0;
        target = Math.max(target, p2);
        return;
    }
}

class MainActivity.Table.1 extends ClickableSpan {
    final MainActivity.Table this$1;
    final Runnable val$tap;

     void <init>(MainActivity.Table p1, Runnable p2) {  // source line ~1833
        this$1 = p1;
        val$tap = p2;
        super();
        return;
    }

    public void onClick(View p1) {  // source line ~1834
        val$tap.run();
        return;
    }

    public void updateDrawState(TextPaint p1) {  // source line ~1835
        p1.setUnderlineText(false);
        return;
    }
}

class MainActivity.Table extends Object {
    private final int[] cap;
    private final List colors;
    private final String[] head;
    private final boolean[] right;
    private final List rows;
    private final List taps;
    final MainActivity this$0;

    varargs void <init>(MainActivity p1, String[] p2) {  // source line ~1776
        this$0 = p1;
        super();
        p1 = new ArrayList();
        rows = p1;
        p1 = new ArrayList();
        colors = p1;
        p1 = new ArrayList();
        taps = p1;
        head = p2;
        right = new boolean[p2.length];
        p1 = new int[p2.length];
        cap = p1;
        Arrays.fill(p1, 24);
        return;
    }

    private String cell(String[] p1, int p2) {  // source line ~1841
        if (p2 < p1.length) {
            v0 = p1[p2];
            if (v0 == 0) goto L5;
        } else {
          L5:
            v0 = "";
        }
        return v0;
    }

     MainActivity.Table cap(int p1, int p2) {  // source line ~1787
        cap[p1] = p2;
        return this;
    }

     void print() {  // source line ~1794
        v0 = head.length;
        v1 = new int[v0];
        v3 = 0;
      L5:
        if (v3 < v0) {
            v1[v3] = head[v3].length();
            v3 = v3 + 1;
            continue L5;
        }
        v3 = rows.iterator();
      L16:
        if (v3.hasNext()) {
            v4 = (String[]) v3.next();
            v5 = 0;
          L23:
            if (v5 >= v0 - 1) continue L16;
            v6 = v1[v5];
            v7 = cap[v5];
            v1[v5] = Math.max(v6, Math.min(v7, cell(v4, v5).length()));
            v5 = v5 + 1;
            continue L23;
        }
        v3 = this$0.screenCols();
        v5 = 0;
        v4 = new StringBuilder();
      L45:
        if (v5 < v0) {
            v6 = head[v5].toUpperCase(Locale.ROOT);
            if (v5 < v0 - 1) {
                v6 = MainActivity.fit(v6, v1[v5], right[v5]) + "  ";
            }
            v4.append(v6);
            v5 = v5 + 1;
            continue L45;
        }
      L68:
        if (v4.length() < v3) {
            v4.append(" ");
            continue L68;
        }
        v5 = new SpannableStringBuilder;
        if (v4.length() > v3) {
            v3 = v4.substring(0, v3);
        } else {
            v3 = v4.toString();
        }
        super(v3);
        v3 = new ForegroundColorSpan(0xff000000);
        v5.setSpan(v3, 0, v5.length(), 33);
        v3 = new BackgroundColorSpan(Config.GREEN);
        v5.setSpan(v3, 0, v5.length(), 33);
        this$0.append(v5, false);
        v3 = 0;
      L100:
        if (v3 < rows.size()) {
            v4 = (String[]) rows.get(v3);
            v5 = (int[]) colors.get(v3);
            v7 = new SpannableStringBuilder();
            v8 = 0;
            v9 = 0;
            v10 = 0;
          L117:
            if (v8 < v0) {
                v11 = cell(v4, v8);
                if (v5 != 0) {
                    if (v8 >= v5.length) goto L125;
                    v12 = v5[v8];
                } else {
                  L125:
                    v12 = Config.FG;
                }
                if (v9 < v10) {
                    v7.append(MainActivity.spaces(v10 - v9));
                    v9 = v10;
                }
                if (v8 == v0 - 1) {
                    MainActivity.add(v7, v11, v12);
                } else {
                    v14 = v1[v8];
                    if (v11.length() > v14) {
                        if (right[v8] != 0) goto L148;
                        MainActivity.add(v7, v11, v12);
                        v7.append("\n");
                        v9 = 0;
                    } else {
                      L148:
                        v11 = MainActivity.fit(v11, v14, right[v8]);
                        MainActivity.add(v7, v11, v12);
                        v9 = v9 + v11.length();
                    }
                    v10 = v10 + (v1[v8] + 2);
                    v8 = v8 + 1;
                    continue L117;
                }
            }
            v4 = (Runnable) taps.get(v3);
            if (v4 != 0) {
                v5 = new MainActivity.Table.1(this, v4);
                v7.setSpan(v5, 0, v7.length(), 33);
            }
            this$0.append(v7, false);
            v3 = v3 + 1;
            continue L100;
        }
        return;
    }

    varargs MainActivity.Table right(int[] p1) {  // source line ~1786
        v0 = p1.length;
        v1 = 0;
      L2:
        if (v1 < v0) {
            right[p1[v1]] = 1;
            v1 = v1 + 1;
            continue L2;
        }
        return this;
    }

    varargs MainActivity.Table row(int[] p1, Runnable p2, String[] p3) {  // source line ~1789
        rows.add(p3);
        colors.add(p1);
        taps.add(p2);
        return this;
    }

    varargs MainActivity.Table row(int[] p1, String[] p2) {  // source line ~1791
        return row(p1, null, p2);
    }
}

class MainActivity.WeatherSpan extends ReplacementSpan {
    final WeatherArt art;
    private final Paint pen;
     int rowsShown;
    private final char[] run;
    final float scale;
    final long t0;

     void <init>(WeatherArt p1, float p2, boolean p3) {  // source line ~1989
        super();
        t0 = System.currentTimeMillis();
        v0 = new Paint(1);
        pen = v0;
        art = p1;
        scale = p2;
        if (p3 != 0) {
            p2 = 0;
        } else {
            p2 = p1.H;
        }
        rowsShown = p2;
        run = new char[p1.W];
        return;
    }

    private float charW() {  // source line ~2005
        return pen.measureText("M");
    }

    private float lineH() {  // source line ~2006
        return charW() / 0.6f;
    }

    private void setup(Paint p1) {  // source line ~2001
        pen.set(p1);
        v0 = pen;
        v0.setTextSize(p1.getTextSize() * scale);
        return;
    }

    public void draw(Canvas p1, CharSequence p2, int p3, int p4, float p5, int p6, int p7, int p8, Paint p9) {  // source line ~2021
        setup(p9);
        v1 = charW();
        v2 = lineH();
        v3 = pen.getFontMetrics();
        v4 = ((float) p7) - (((float) art.H) * v2);
        v6 = 0;
      L19:
        if (v6 < Math.min(rowsShown, art.H)) {
            v7 = (((((float) v6) * v2) + v4) + ((v2 - (v3.descent - v3.ascent)) / 2f)) - v3.ascent;
            v8 = 0;
          L38:
            if (v8 < art.W) {
                if (Config.MONO != 0) {
                    v9 = Config.grey(art.rgb[v6][v8]);
                } else {
                    v9 = art.rgb[v6][v8];
                }
                v12 = 0;
                v15 = v8;
              L56:
                if (v15 < art.W) {
                    if (Config.MONO != 0) {
                        v10 = Config.grey(art.rgb[v6][v15]);
                    } else {
                        v10 = art.rgb[v6][v15];
                    }
                    if (v10 == v9) {
                        run[v12] = art.ch[v6][v15];
                        v12 = v12 + 1;
                        v15 = v15 + 1;
                        continue L56;
                    }
                }
                pen.setColor(v9);
                v13 = p5 + (((float) v8) * v1);
                v16 = v15;
                p1.drawText(run, 0, v12, v13, v7, pen);
                v8 = v16;
                continue L38;
            }
            v6 = v6 + 1;
            continue L19;
        }
        return;
    }

    public int getSize(Paint p1, CharSequence p2, int p3, int p4, Paint.FontMetricsInt p5) {  // source line ~2009
        setup(p1);
        p2 = Math.round(lineH() * ((float) art.H));
        if (p5 != 0) {
            p1 = p1.getFontMetricsInt();
            p3 = p1.descent;
            p5.bottom = p3;
            p5.descent = p3;
            p1 = p1.descent - p2;
            p5.top = p1;
            p5.ascent = p1;
            p5.leading = 0;
        }
        return Math.round(charW() * ((float) art.W));
    }
}

class MainActivity.13 extends Object implements Car.DeviceListener {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~2267
        this$0 = p1;
        super();
        return;
    }

     void lambda$onConnected$0$com-homage-term-MainActivity$13(String p1, BluetoothDevice p2) {  // source line ~2272
        if (!this$0.btConnected.contains(p1)) {
            return;
        }
        p1 = this$0.btLevel(p2);
        v0 = new SpannableStringBuilder();
        MainActivity.add(v0, "bluetooth ", Config.DIM);
        MainActivity.add(v0, "connected  ", Config.GREEN);
        MainActivity.add(v0, MainActivity.btName(p2), Config.YELLOW);
        v1 = Car.kind(p2);
        if (!v1.isEmpty()) {
            MainActivity.add(v0, "  " + v1, Config.DIM);
        }
        if (p1 >= 0) {
            MainActivity.add(v0, "  battery " + p1 + "%", MainActivity.btColor(p1));
        }
        this$0.append(v0);
        v5 = this$0;
        p2 = MainActivity.btName(p2);
        if (p1 >= 0) {
            p1 = "  battery " + p1 + "%";
        } else {
            p1 = "";
        }
        v5.logEvent("bluetooth connected " + p2 + p1);
        return;
    }

    public void onBattery(BluetoothDevice p1, int p2) {  // source line ~2300
        v0 = this$0.btBattery;
        v1 = p1.getAddress();
        v0 = (Integer) v0.put(v1, Integer.valueOf(p2));
        if (v0 != 0) {
            if (v0.intValue() > 20) {
                if (p2 <= 20) {
                    v0 = new SpannableStringBuilder();
                    MainActivity.add(v0, "bluetooth ", Config.DIM);
                    MainActivity.add(v0, MainActivity.btName(p1), Config.YELLOW);
                    p1 = "  battery low " + p2 + "%";
                    MainActivity.add(v0, p1, Config.RED);
                    this$0.append(v0);
                }
            }
        }
        return;
    }

    public void onConnected(BluetoothDevice p1) {  // source line ~2269
        v0 = p1.getAddress();
        if (this$0.btConnected.add(v0)) {
            v1 = this$0;
            if (v1.btRepeat("+" + MainActivity.btName(p1)) != 0) {
            } else {
                v2 = λ lambda$onConnected$0$com-homage-term-MainActivity$13(this, v0, p1);
                this$0.ui.postDelayed(v2, 2500L);
            }
        }
        return;
    }

    public void onDisconnected(BluetoothDevice p1) {  // source line ~2288
        v0 = this$0.btConnected;
        v0.remove(p1.getAddress());
        v0 = this$0.btBattery;
        v0.remove(p1.getAddress());
        v0 = this$0;
        if (v0.btRepeat("-" + MainActivity.btName(p1)) != 0) {
            return;
        }
        v0 = this$0;
        v0.logEvent("bluetooth disconnected " + MainActivity.btName(p1));
        v0 = new SpannableStringBuilder();
        MainActivity.add(v0, "bluetooth ", Config.DIM);
        MainActivity.add(v0, "disconnected  ", Config.ORANGE);
        MainActivity.add(v0, MainActivity.btName(p1), Config.FG);
        this$0.append(v0);
        return;
    }
}

class MainActivity.15 extends Object implements Net.Listener {
    final MainActivity this$0;

     void <init>(MainActivity p1) {  // source line ~2522
        this$0 = p1;
        super();
        return;
    }

    public void onWifiConnected(Net.Wifi p1) {  // source line ~2524
        v0 = new SpannableStringBuilder();
        MainActivity.add(v0, "wifi ", Config.DIM);
        MainActivity.add(v0, "connected  ", Config.GREEN);
        MainActivity.add(v0, p1.name, Config.YELLOW);
        if (p1.signIn != 0) {
            MainActivity.add(v0, "  needs sign-in", Config.ORANGE);
        } else {
            if (p1.internet != 0) {
                v1 = "  internet ok";
            } else {
                v1 = "  no internet yet";
            }
            if (p1.internet != 0) {
                v2 = Config.GREEN;
            } else {
                v2 = Config.ORANGE;
            }
            MainActivity.add(v0, v1, v2);
        }
        v0.append("\n");
        v3 = p1.band;
        v4 = p1.standard;
        v12 = "";
        v1 = new StringBuilder().append("  ");
        if (p1.rssi == 0x80000000) {
            v5 = "";
        } else {
            v5 = p1.rssi;
            v5 = v5 + " dBm " + Net.signal(p1.rssi);
        }
        if (p1.mbps > 0) {
            v6 = p1.mbps + " Mbps";
        } else {
            v6 = "";
        }
        v7 = p1.security;
        if (p1.ip.isEmpty()) {
            v8 = "";
        } else {
            v8 = "ip " + p1.ip;
        }
        if (p1.gateway.isEmpty()) {
            v9 = "";
        } else {
            v9 = "gw " + p1.gateway;
        }
        if (p1.metered != 0) {
            v10 = "metered";
        } else {
            v10 = "";
        }
        v3 = {v3, v4, v5, v6, v7, v8, v9, v10};
        v4 = 0;
      L100:
        if (v4 < 8) {
            v5 = v3[v4];
            if (!v5.isEmpty()) {
                v1.append(v5);
                v1.append("  ");
            }
            v4 = v4 + 1;
            continue L100;
        }
        MainActivity.add(v0, v1.toString().replaceAll("\\s+$", ""), Config.DIM);
        this$0.append(v0);
        v14 = this$0;
        v0 = p1.name;
        if (p1.internet != 0) {
            v1 = "";
        } else {
            if (p1.signIn != 0) {
                v1 = "  (sign-in)";
            } else {
                v1 = "  (no internet)";
            }
        }
        if (p1.band.isEmpty()) {
            v3 = "";
        } else {
            v3 = "  " + p1.band;
        }
        if (p1.rssi == 0x80000000) {
        } else {
            v12 = "  " + p1.rssi + " dBm";
        }
        v14.logEvent("wifi connected " + v0 + v1 + v3 + v12);
        return;
    }

    public void onWifiDisconnected(Net.Wifi p1, String p2) {  // source line ~2546
        v0 = new SpannableStringBuilder();
        MainActivity.add(v0, "wifi ", Config.DIM);
        MainActivity.add(v0, "disconnected  ", Config.ORANGE);
        MainActivity.add(v0, p1.name, Config.FG);
        MainActivity.add(v0, "  after " + MainActivity.duration(System.currentTimeMillis() - p1.since), Config.DIM);
        v1 = "  now on " + p2;
        if ("offline".equals(p2)) {
            v3 = Config.RED;
        } else {
            v3 = Config.DIM;
        }
        MainActivity.add(v0, v1, v3);
        this$0.append(v0);
        this$0.logEvent("wifi disconnected " + p1.name + "  now on " + p2);
        return;
    }
}

class MainActivity extends Activity implements Music.View {
    private static final String[] COMMANDS;
    private static final long DONUT_FRAME_MS = 50;
    private static final long DONUT_MS = 30000;
    private static final String[] DOT_NEEDS_ARGS;
    private static final String[] SPIN;
    private static final int TERMUX_MAX_LINES = 300;
    private static final long WEATHER_ANIM_MS = 60000;
    private static final int WEATHER_ART_COLS = 80;
    private static final long WEATHER_FRAME_MS = 125;
    private static final long WEATHER_REVEAL_MS = 500;
    private final Map aliases;
    private final Apps apps;
    private boolean appsDirty;
    private boolean atBottomOnDown;
    private final Runnable blink;
    private boolean blinkOn;
    private final Car.DeviceListener bluetoothNotices;
    private final Map btBattery;
    private final Set btConnected;
    private final Map btLast;
    private Car car;
    private Boolean carForced;
    private boolean carOn;
    private LinearLayout carRow;
    private boolean charging;
    private View cursorView;
    private MainActivity.DonutSpan donutSpan;
    private final Runnable donutTick;
    private long donutUntil;
    private View headerGap;
    private TextView headerLeft;
    private TextView headerRight;
    private LinearLayout headerRow;
    private final Runnable headerTick;
    private final List history;
    private int historyCursor;
    private EditText input;
    private long lastStatsAt;
    private boolean launchedThisLine;
    private final SpannableStringBuilder log;
    private Music music;
    private TextView musicBars;
    private LinearLayout musicBox;
    private TextView musicTitle;
    private TextView navLine;
    private Net net;
    private TextView output;
    private final BroadcastReceiver packageReceiver;
    private Runnable pendingYes;
    private boolean pomoBreak;
    private int pomoDone;
    private boolean pomoLoaded;
    private long pomoNudge;
    private long pomoPhaseEnd;
    private long pomoPhaseStart;
    private int pomoRound;
    private long pomoStarted;
    private final Runnable pomoTick;
    private int pomoWorkMin;
    private SharedPreferences prefs;
    private final List recent;
    private LinearLayout rootView;
    private ScrollView scroll;
    private LinearLayout suggestions;
    private boolean suppressWatcher;
    private GestureDetector swipe;
    private boolean swipeTracking;
    private int termuxNextId;
    private final Map termuxPending;
    private final BroadcastReceiver termuxReceiver;
    private TextView timerLine;
    private boolean torchOn;
    private boolean torchWatching;
    private final ForegroundColorSpan[] typeHide;
    private final Runnable typeTick;
    private final Handler ui;
    private long weatherAnimUntil;
    private long weatherAt;
    private boolean weatherBusy;
    private TextView weatherLine;
    private boolean weatherReporting;
    private MainActivity.WeatherSpan weatherSpan;
    private String weatherText;
    private final Runnable weatherTick;
    private final Net.Listener wifiNotices;

    static void <clinit>() {  // source line ~81
        COMMANDS = {".help", ".command", ".ls", ".open", ".search", ".settings", ".info", ".uninstall", ".home", ".alias", ".unalias", ".history", ".clear", ".neofetch", ".reload", ".echo", ".date", ".crashlog", ".music", ".note", ".camera", ".car", ".battery", ".weather", ".wallpaper", ".rename", ".cache", ".running", ".screentime", ".theme", ".font", ".flash", ".dnd", ".timer", ".calc", ".n", ".todo", ".yt", ".maps", ".ip", ".netlog", ".pomodoro", ".launcher", ".donut", ".termux"};
        DOT_NEEDS_ARGS = {".open", ".search", ".settings", ".info", ".uninstall", ".alias", ".unalias", ".echo", ".car", ".theme", ".font", ".rename", ".timer", ".calc", ".n", ".yt", ".maps", ".pomodoro", ".termux"};
        SPIN = {"⠋", "⠙", "⠹", "⠸", "⠼", "⠴", "⠦", "⠧", "⠇", "⠏"};
        return;
    }

    public void <init>() {  // source line ~77
        super();
        v0 = new Apps();
        apps = v0;
        v0 = new Handler(Looper.getMainLooper());
        ui = v0;
        v0 = new SpannableStringBuilder();
        log = v0;
        v0 = new LinkedHashMap();
        aliases = v0;
        v0 = new ArrayList();
        history = v0;
        v0 = new ArrayList();
        recent = v0;
        launchedThisLine = false;
        blinkOn = true;
        carOn = false;
        carForced = null;
        weatherText = null;
        weatherAt = 0L;
        weatherBusy = false;
        appsDirty = true;
        suppressWatcher = false;
        historyCursor = -1;
        lastStatsAt = 0L;
        atBottomOnDown = true;
        swipeTracking = false;
        v5 = new MainActivity.1(this);
        headerTick = v5;
        v5 = new MainActivity.2(this);
        packageReceiver = v5;
        v5 = new MainActivity.5(this);
        blink = v5;
        pendingYes = null;
        torchOn = false;
        torchWatching = false;
        weatherReporting = false;
        termuxNextId = 1;
        v5 = new HashMap();
        termuxPending = v5;
        v5 = new MainActivity.10(this);
        termuxReceiver = v5;
        v5 = new MainActivity.11(this);
        donutTick = v5;
        v5 = new MainActivity.12(this);
        weatherTick = v5;
        v5 = new HashMap();
        btBattery = v5;
        v5 = new HashSet();
        btConnected = v5;
        v5 = new MainActivity.13(this);
        bluetoothNotices = v5;
        v5 = new HashMap();
        btLast = v5;
        pomoPhaseEnd = 0L;
        pomoPhaseStart = 0L;
        pomoBreak = false;
        pomoRound = 1;
        pomoWorkMin = 25;
        pomoDone = 0;
        pomoStarted = 0L;
        pomoNudge = 0L;
        pomoLoaded = false;
        v1 = new MainActivity.14(this);
        pomoTick = v1;
        v1 = new MainActivity.15(this);
        wifiNotices = v1;
        charging = false;
        typeHide = {null};
        v0 = new MainActivity.16(this);
        typeTick = v0;
        return;
    }

    private static void add(SpannableStringBuilder p1, String p2, int p3) {  // source line ~3044
        v0 = p1.length();
        p1.append(p2);
        p2 = new ForegroundColorSpan(p3);
        p1.setSpan(p2, v0, p1.length(), 33);
        return;
    }

    private void addRecent(String p1) {  // source line ~0
        return;
    }

    private void addSuggestion(String p1, boolean p2, int p3, Runnable p4) {  // source line ~775
        v0 = text(20f, p3);
        v1 = new SpannableStringBuilder();
        if (p2 != 0) {
            v2 = "> ";
        } else {
            v2 = "$ ";
        }
        if (p2 != 0) {
            p2 = Config.YELLOW_DIM;
        } else {
            p2 = Config.VIOLET_DIM;
        }
        add(v1, v2, p2);
        add(v1, p1, p3);
        v0.setText(v1);
        p2 = dp(3);
        v0.setPadding(0, p2, 0, dp(3));
        p1 = λ lambda$addSuggestion$29$com-homage-term-MainActivity(this, p4);
        v0.setOnClickListener(p1);
        p1 = suggestions.getChildCount();
        suggestions.addView(v0, 0);
        if (animOn() != 0) {
            v0.setAlpha(0f);
            v0.setTranslationY((float) dp(5));
            v3 = v0.animate().alpha(1f).translationY(0f);
            v3 = v3.setStartDelay(((long) Math.min(p1, 6)) * 35L).setDuration(170L);
            p1 = new DecelerateInterpolator();
            v3.setInterpolator(p1).start();
        }
        return;
    }

    private static String ago(long p1) {  // source line ~1879
        v0 = (System.currentTimeMillis() - p1) / 60000L;
        if (v0 < 1L) {
            return "just now";
        }
        if (v0 < 60L) {
            return v0 + "m ago";
        }
        v4 = v0 / 60L;
        return v4 + "h " + (v0 % 60L) + "m ago";
    }

    private void alias(String p1) {  // source line ~1086
        if (p1.isEmpty()) {
            if (aliases.isEmpty()) {
                print("no aliases. example: alias m=open maps", Config.DIM);
            }
            p1 = aliases.entrySet().iterator();
          L16:
            if (p1.hasNext()) {
                v0 = (Map.Entry) p1.next();
                v2 = new SpannableStringBuilder();
                add(v2, "" + ((String) v0.getKey()), Config.VIOLET);
                add(v2, " = " + ((String) v0.getValue()), Config.FG);
                append(v2);
                continue L16;
            }
            return;
        }
        v0 = p1.indexOf(61);
        if (v0 > 0) {
            if (v0 == p1.length() - 1) {
            } else {
                v3 = p1.substring(0, v0).trim().toLowerCase(Locale.ROOT);
                p1 = p1.substring(v0 + 1).trim();
                if (v3.contains(" ") == 0) {
                    if (v3.equals(p1.split("\\s+")[0].toLowerCase(Locale.ROOT))) {
                    } else {
                        aliases.put(v3, p1);
                        savePrefs();
                        print("alias " + v3 + " = " + p1, Config.GREEN);
                        return;
                    }
                }
                print("bad alias name", Config.RED);
                return;
            }
        }
        print("usage: .alias name=command", Config.ORANGE);
        return;
    }

    private boolean animOn() {  // source line ~2867
        v0 = 1;
        // try, on RuntimeException -> L12
        if (Settings.Global.getFloat(getContentResolver(), "animator_duration_scale", 1f) > 0f) {
        } else {
            v0 = 0;
        }
        // catch (RuntimeException):
      L12:
        return v0;
    }

    private void answer(boolean p1) {  // source line ~1279
        v0 = pendingYes;
        pendingYes = null;
        setInput("");
        if (v0 == 0) {
            return;
        }
        if (p1 != 0) {
            v1 = "y";
        } else {
            v1 = "n";
        }
        echo(v1);
        if (p1 != 0) {
            v0.run();
        } else {
            print("cancelled", Config.DIM);
        }
        showRecent();
        return;
    }

    private void appInfo(String p1) {  // source line ~1072
        v0 = apps.find(p1);
        if (v0 == 0) {
            print("no app matches: " + p1, Config.RED);
            return;
        }
        p1 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + v0.pkg));
        start(p1, v0.label);
        return;
    }

    private void appListMacro() {  // source line ~969
        // try, on RuntimeException -> L6
        resetInputOnly();
        echo(".ls");
        listApps();
        hideKeyboard();
        goto L9;
        // catch (RuntimeException):
      L6:
        v0 = <caught>;
        printError("ls", v0);
      L9:
        return;
    }

    private void append(CharSequence p1) {  // source line ~3020
        append(p1, true);
        return;
    }

    private void append(CharSequence p1, boolean p2) {  // source line ~3023
        if (pomoOn() != 0) {
            return;
        }
        if (log.length() > 0) {
            log.append("\n");
        }
        v0 = log.length();
        log.append(p1);
        if (p2 != 0) {
            if (animOn() != 0) {
                typeIn(v0, log.length());
            }
        }
        if (log.length() > 12000) {
            p1 = log.length() - 6000;
            p2 = p1;
          L34:
            if (p2 < log.length()) {
                if (log.charAt(p2) == 10) {
                    goto L46;
                }
                p2 = p2 + 1;
                continue L34;
            }
            p2 = -1;
          L46:
            v0 = log;
            if (p2 < 0) {
            } else {
                p1 = p2 + 1;
            }
            v0.delete(0, p1);
        }
        output.setText(log);
        scrollToBottom();
        return;
    }

    private void appendBattery(SpannableStringBuilder p1) {  // source line ~2738
        v0 = batteryIntent();
        v1 = batteryPercent();
        if (v1 < 0) {
            add(p1, "bat ?", Config.DIM);
            return;
        }
        v0 = chargeSpeed(v0);
        if (v0 > 0) {
            v3 = 1;
        } else {
            v3 = 0;
        }
        charging = v3;
        if (v0 > 0) {
            v3 = Config.GREEN;
        } else {
            if (v1 <= 20) {
                v3 = Config.RED;
            } else {
                if (v1 <= 40) {
                    v3 = Config.ORANGE;
                } else {
                    if (v1 <= 60) {
                        v3 = Config.YELLOW;
                    } else {
                        v3 = Config.GREEN;
                    }
                }
            }
        }
        if (v0 == 1) {
            add(p1, "chg ", Config.GREEN);
        } else {
            if (v0 == 2) {
                add(p1, "fast ", Config.YELLOW);
            } else {
                if (v0 == 3) {
                    add(p1, "fast+ ", Config.ORANGE);
                }
            }
        }
        if (v0 > 0) {
            if (animOn() != 0) {
                v8 = "▁▂▃▄▅▆▇█".charAt((int) (((System.currentTimeMillis() / 1000L) * ((long) v0)) % ((long) 8))) + " ";
                add(p1, v8, Config.DIM);
            }
        }
        add(p1, v1 + "%", v3);
        return;
    }

    private void applyCar() {  // source line ~2596
        v0 = carForced;
        v2 = 0;
        if (v0 != 0) {
            v0 = v0.booleanValue();
        } else {
            v0 = car;
            if (v0 != 0) {
                if (v0.inCar() == 0) goto L14;
                v0 = 1;
            } else {
              L14:
                v0 = 0;
            }
        }
        if (v0 != carOn) {
            v3 = 1;
        } else {
            v3 = 0;
        }
        carOn = v0;
        v4 = navLine;
        if (v4 == 0) {
            return;
        }
        v5 = 20f;
        if (v0 != 0) {
            v6 = 29f;
        } else {
            v6 = 20f;
        }
        v4.setTextSize(2, v6);
        v4 = navLine;
        if (v0 != 0) {
            v8 = 5;
        } else {
            v8 = 3;
        }
        v4.setMaxLines(v8);
        v4 = musicTitle;
        if (v0 != 0) {
            v5 = 24f;
        }
        v4.setTextSize(2, v5);
        if (v0 != 0) {
            getWindow().addFlags(128);
        } else {
            getWindow().clearFlags(128);
        }
        carRow.removeAllViews();
        if (v0 != 0) {
            v4 = Config.CAR_APPS;
            v5 = v4.length;
            v7 = 0;
          L57:
            if (v7 < v5) {
                v8 = apps.find(v4[v7]);
                if (v8 == 0) {
                } else {
                    v9 = text(23f, Config.YELLOW);
                    v9.setText(v8.label.toLowerCase(Locale.US));
                    v9.setGravity(17);
                    v9.setSingleLine(true);
                    v9.setEllipsize(TextUtils.TruncateAt.END);
                    v11 = dp(4);
                    v13 = dp(16);
                    v10 = dp(4);
                    v9.setPadding(v11, v13, v10, dp(16));
                    v10 = new GradientDrawable();
                    v10.setStroke(dp(1), Config.DIM);
                    v10.setCornerRadius((float) dp(6));
                    v9.setBackground(v10);
                    v10 = λ lambda$applyCar$35$com-homage-term-MainActivity(this, v8);
                    v9.setOnClickListener(v10);
                    v8 = new LinearLayout.LayoutParams(0, -2, 1f);
                    v10 = dp(3);
                    v8.setMargins(v10, 0, dp(3), 0);
                    carRow.addView(v9, v8);
                }
                v7 = v7 + 1;
                continue L57;
            }
        }
        v1 = carRow;
        if (v0 != 0) {
            if (v1.getChildCount() <= 0) goto L123;
        } else {
          L123:
            v2 = 8;
        }
        v1.setVisibility(v2);
        refreshNav();
        refreshTimer();
        refreshHeader();
        if (v3 != 0) {
            v0 = input;
            if (v0 != 0) {
                if (v0.length() == 0) {
                    showRecent();
                }
            }
        }
        return;
    }

    private static void applyFont(View p1, Typeface p2) {  // source line ~1358
        if ((p1 instanceof TextView)) {
            ((TextView) p1).setTypeface(p2);
        }
        if ((p1 instanceof ViewGroup)) {
            p1 = (ViewGroup) p1;
            v0 = 0;
          L9:
            if (v0 < p1.getChildCount()) {
                applyFont(p1.getChildAt(v0), p2);
                v0 = v0 + 1;
                continue L9;
            }
        }
        return;
    }

    private void applySystemBars() {  // source line ~236
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        // try, on RuntimeException -> L15
        v2 = getWindow().getInsetsController();
        if (v2 == 0) {
            return;
        }
        v2.setSystemBarsBehavior(2);
        v2.hide(WindowInsets.Type.statusBars());
        // catch (RuntimeException):
      L15:
        return;
    }

    private void ask(String p1, Runnable p2) {  // source line ~1258
        pendingYes = p2;
        p2 = new SpannableStringBuilder();
        add(p2, p1 + " ", Config.ORANGE);
        p1 = p2.length();
        add(p2, "[y]", Config.GREEN);
        v0 = new MainActivity.6(this);
        p2.setSpan(v0, p1, p2.length(), 33);
        add(p2, " / ", Config.DIM);
        p1 = p2.length();
        add(p2, "[n]", Config.RED);
        v0 = new MainActivity.7(this);
        p2.setSpan(v0, p1, p2.length(), 33);
        append(p2);
        suggestions.removeAllViews();
        return;
    }

    private void batteryCmd() {  // source line ~2781
        v1 = batteryIntent();
        if (v1 == 0) {
            print("battery: unavailable", Config.RED);
            return;
        }
        v2 = {"not charging", "charging", "fast charging", "super fast charging"};
        v3 = v1.getIntExtra("plugged", 0);
        if (v3 == 1) {
            v3 = "charger";
        } else {
            if (v3 == 2) {
                v3 = "usb";
            } else {
                if (v3 == 4) {
                    v3 = "wireless";
                } else {
                    if (v3 == 0) {
                        v3 = "unplugged";
                    } else {
                        v3 = "plugged " + v3;
                    }
                }
            }
        }
        v5 = (long) v1.getIntExtra("max_charging_current", 0);
        v7 = (long) v1.getIntExtra("max_charging_voltage", 0);
        v12 = {"level", batteryPercent() + "%", String.valueOf(Config.GREEN)};
        v13 = {"state", v2[chargeSpeed(v1)]};
        v14 = {"source", v3};
        v2 = Locale.US;
        v15 = {"charger max", String.format(v2, "%.1f W", {Double.valueOf((((double) v5) * ((double) v7)) / 1000000000000.0)})};
        v16 = {"hv charger", String.valueOf(v1.getBooleanExtra("hv_charger", false))};
        keyValues({v12, v13, v14, v15, v16, {"temperature", (((float) v1.getIntExtra("temperature", 0)) / 10f) + " C"}});
        return;
    }

    private Intent batteryIntent() {  // source line ~2799
        // try, on RuntimeException -> L7
        v1 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        return registerReceiver(null, v1);
        // catch (RuntimeException):
      L7:
        return null;
    }

    private int batteryPercent() {  // source line ~2804
        v4 = batteryIntent();
        v0 = -1;
        if (v4 == 0) {
            return -1;
        }
        v1 = v4.getIntExtra("level", -1);
        v4 = v4.getIntExtra("scale", 100);
        if (v1 >= 0) {
            if (v4 <= 0) {
            } else {
                v0 = Math.round((((float) v1) * 100f) / ((float) v4));
            }
        }
        return v0;
    }

    private String batteryText() {  // source line ~2812
        v0 = batteryPercent();
        if (v0 < 0) {
            return "?";
        }
        v3 = batteryIntent();
        v1 = -1;
        if (v3 == 0) {
        } else {
            v1 = v3.getIntExtra("status", -1);
        }
        if (v1 != 2) {
            if (v1 == 5) {
                goto L20;
            }
            v3 = "";
        } else {
          L20:
            v3 = "+";
        }
        return v0 + "%" + v3;
    }

    private static int btColor(int p1) {  // source line ~2338
        if (p1 <= 20) {
            p1 = Config.RED;
        } else {
            if (p1 <= 40) {
                p1 = Config.ORANGE;
            } else {
                p1 = Config.GREEN;
            }
        }
        return p1;
    }

    private int btLevel(BluetoothDevice p1) {  // source line ~2322
        v0 = btBattery;
        v0 = (Integer) v0.get(p1.getAddress());
        if (v0 != 0) {
            return v0.intValue();
        }
        v0 = Car.battery(p1);
        if (v0 >= 0) {
            v2 = btBattery;
            p1 = p1.getAddress();
            v2.put(p1, Integer.valueOf(v0));
        }
        return v0;
    }

    private static String btName(BluetoothDevice p1) {  // source line ~2331
        // try, on RuntimeException -> L18
        if (Build.VERSION.SDK_INT >= 30) {
            if (p1.getAlias() == 0) goto L9;
            v0 = p1.getAlias();
        } else {
          L9:
            v0 = p1.getName();
        }
        if (v0 != 0) {
            if (!v0.isEmpty()) goto L17;
        }
        v0 = p1.getAddress();
      L17:
        return v0;
        // catch (RuntimeException):
      L18:
        return "a device";
    }

    private boolean btRepeat(String p1) {  // source line ~2316
        v0 = System.currentTimeMillis();
        v3 = btLast;
        v3 = (Long) v3.put(p1, Long.valueOf(v0));
        if (v3 != 0) {
            if ((v0 - v3.longValue()) >= 4000L) goto L17;
            v3 = 1;
        } else {
          L17:
            v3 = 0;
        }
        return v3;
    }

    private View buildUi() {  // source line ~312
        v1 = new LinearLayout(this);
        rootView = v1;
        v1.setOrientation(1);
        v1.setFocusable(true);
        v1.setFocusableInTouchMode(true);
        v1.setBackgroundColor((Math.round(Math.max(0f, Math.min(1f, 0.55f)) * 255f) << 24) | (Config.BG & 0xffffff));
        v3 = dp(12);
        v6 = new LinearLayout(this);
        headerRow = v6;
        v6.setOrientation(0);
        headerRow.setGravity(16);
        headerLeft = headerText(0x800013);
        v6 = new View(this);
        headerGap = v6;
        headerRight = headerText(0x800015);
        v10 = new LinearLayout.LayoutParams(0, -1, 1f);
        headerRow.addView(headerLeft, v10);
        v6 = headerRow;
        v9 = headerGap;
        v10 = new LinearLayout.LayoutParams(dp(48), -1);
        v6.addView(v9, v10);
        v10 = new LinearLayout.LayoutParams(0, -1, 1f);
        headerRow.addView(headerRight, v10);
        v6 = headerRow;
        v9 = new LinearLayout.LayoutParams(-1, dp(28));
        v1.addView(v6, v9);
        v6 = new LinearLayout(this);
        musicBox = v6;
        v6.setOrientation(1);
        v6 = musicBox;
        v10 = dp(4);
        v6.setPadding(v3, v10, v3, dp(8));
        musicBox.setVisibility(8);
        v6 = text(20f, Config.FG);
        musicTitle = v6;
        v6.setSingleLine(true);
        musicTitle.setEllipsize(TextUtils.TruncateAt.END);
        v6 = text(20f, Config.FG);
        musicBars = v6;
        v6.setIncludeFontPadding(false);
        musicBars.setLineSpacing(0f, 0.72f);
        v13 = new LinearLayout.LayoutParams(-1, -2);
        musicBox.addView(musicTitle, v13);
        v13 = new LinearLayout.LayoutParams(-1, -2);
        musicBox.addView(musicBars, v13);
        v6 = λ lambda$buildUi$2$com-homage-term-MainActivity(this);
        musicBox.setOnClickListener(v6);
        v6 = λ lambda$buildUi$3$com-homage-term-MainActivity(this);
        musicBox.setOnLongClickListener(v6);
        v6 = λ lambda$buildUi$4$com-homage-term-MainActivity(this);
        musicBox.addOnLayoutChangeListener(v6);
        v6 = new LinearLayout.LayoutParams(-1, -2);
        v1.addView(musicBox, v6);
        v5 = text(20f, Config.FG);
        navLine = v5;
        v13 = dp(2);
        v5.setPadding(v3, v13, v3, dp(8));
        navLine.setMaxLines(3);
        navLine.setEllipsize(TextUtils.TruncateAt.END);
        navLine.setVisibility(8);
        v15 = λ lambda$buildUi$5$com-homage-term-MainActivity(this);
        navLine.setOnClickListener(v15);
        v15 = new LinearLayout.LayoutParams(-1, -2);
        v1.addView(navLine, v15);
        v5 = text(20f, Config.ORANGE);
        timerLine = v5;
        v15 = dp(2);
        v5.setPadding(v3, v15, v3, dp(6));
        timerLine.setVisibility(8);
        v8 = λ lambda$buildUi$6$com-homage-term-MainActivity(this);
        timerLine.setOnClickListener(v8);
        v8 = new LinearLayout.LayoutParams(-1, -2);
        v1.addView(timerLine, v8);
        v5 = text(20f, Config.FG);
        weatherLine = v5;
        v8 = dp(2);
        v5.setPadding(v3, v8, v3, dp(6));
        weatherLine.setSingleLine(true);
        weatherLine.setEllipsize(TextUtils.TruncateAt.END);
        weatherLine.setVisibility(8);
        v8 = λ lambda$buildUi$7$com-homage-term-MainActivity(this);
        weatherLine.setOnClickListener(v8);
        v8 = new LinearLayout.LayoutParams(-1, -2);
        v1.addView(weatherLine, v8);
        v5 = new View(this);
        v5.setBackgroundColor(Config.DIM);
        v8 = new LinearLayout.LayoutParams(-1, 1);
        v1.addView(v5, v8);
        v5 = new ScrollView(this);
        scroll = v5;
        v5.setFillViewport(true);
        scroll.setVerticalScrollBarEnabled(false);
        v5 = text(20f, Config.FG);
        output = v5;
        v5.setGravity(80);
        v5 = output;
        v8 = dp(8);
        v5.setPadding(v3, v8, v3, dp(8));
        output.setTextIsSelectable(false);
        v8 = λ lambda$buildUi$8$com-homage-term-MainActivity(this);
        output.setOnClickListener(v8);
        v5 = output;
        v5.setMovementMethod(LinkMovementMethod.getInstance());
        output.setHighlightColor(0);
        output.setFocusable(false);
        v8 = new MainActivity.3(this);
        v5 = new GestureDetector(this, v8);
        swipe = v5;
        v15 = new ViewGroup.LayoutParams(-1, -1);
        scroll.addView(output, v15);
        v8 = new LinearLayout.LayoutParams(-1, 0, 1f);
        v1.addView(scroll, v8);
        v8 = λ lambda$buildUi$9$com-homage-term-MainActivity(this);
        scroll.addOnLayoutChangeListener(v8);
        v5 = new LinearLayout(this);
        suggestions = v5;
        v5.setOrientation(1);
        suggestions.setPadding(v3, 0, v3, 0);
        v8 = new LinearLayout.LayoutParams(-1, -2);
        v1.addView(suggestions, v8);
        v5 = new LinearLayout(this);
        v5.setOrientation(0);
        v8 = new LinearLayout(this);
        carRow = v8;
        v8.setOrientation(0);
        v8 = carRow;
        v15 = v3 - dp(3);
        v4 = dp(6);
        v13 = v3 - dp(3);
        v8.setPadding(v15, v4, v13, dp(6));
        carRow.setVisibility(8);
        v8 = new LinearLayout.LayoutParams(-1, -2);
        v1.addView(carRow, v8);
        v5.setGravity(16);
        v8 = dp(4);
        v5.setPadding(v3, v8, v3, dp(10));
        v3 = text(20f, Config.GREEN);
        v3.setText(promptSpan());
        v4 = λ lambda$buildUi$10$com-homage-term-MainActivity(this);
        v3.setOnLongClickListener(v4);
        v4 = λ lambda$buildUi$11$com-homage-term-MainActivity(this);
        v3.setOnClickListener(v4);
        v4 = λ lambda$buildUi$12$com-homage-term-MainActivity(this);
        v5.setOnClickListener(v4);
        v4 = new LinearLayout.LayoutParams(-2, -2);
        v5.addView(v3, v4);
        v3 = new EditText(this);
        input = v3;
        v3.setBackground(null);
        v3 = input;
        v3.setPadding(dp(4), 0, 0, 0);
        v3 = input;
        v3.setTypeface(Fonts.get(this));
        input.setTextSize(2, 20f);
        input.setTextColor(Config.FG);
        input.setHighlightColor(0x8098be65);
        input.setSingleLine(true);
        input.setInputType(524289);
        input.setImeOptions(0x11000002);
        v2 = new GradientDrawable();
        v2.setColor(Config.GREEN);
        v3 = dp(8);
        v2.setSize(v3, dp(18));
        input.setTextCursorDrawable(v2);
        input.setCursorVisible(false);
        input.setShowSoftInputOnFocus(false);
        v3 = λ lambda$buildUi$13$com-homage-term-MainActivity(this);
        input.setOnClickListener(v3);
        v3 = λ lambda$buildUi$14$com-homage-term-MainActivity(this);
        input.setOnEditorActionListener(v3);
        v3 = new MainActivity.4(this);
        input.addTextChangedListener(v3);
        v3 = new LinearLayout.LayoutParams(-2, -2);
        v5.addView(input, v3);
        v2 = new View(this);
        cursorView = v2;
        v2.setBackgroundColor(Config.GREEN);
        v2 = cursorView;
        v4 = dp(9);
        v3 = new LinearLayout.LayoutParams(v4, dp(20));
        v5.addView(v2, v3);
        v2 = new View(this);
        v3 = λ lambda$buildUi$15$com-homage-term-MainActivity(this);
        v2.setOnClickListener(v3);
        v3 = new LinearLayout.LayoutParams(0, dp(36), 1f);
        v5.addView(v2, v3);
        v2 = new LinearLayout.LayoutParams(-1, -2);
        v1.addView(v5, v2);
        v2 = λ lambda$buildUi$16$com-homage-term-MainActivity(this);
        v1.setOnApplyWindowInsetsListener(v2);
        return v1;
    }

    private void buzz() {  // source line ~2429
        // try, on RuntimeException -> L12
        v2 = (Vibrator) getSystemService("vibrator");
        if (v2 != 0) {
            v0 = new long[6];
            v0 = {0, 180, 120, 180, 120, 400};
            v2.vibrate(VibrationEffect.createWaveform(v0, -1));
        }
        // catch (RuntimeException):
      L12:
        return;
    }

    private void calc(String p1) {  // source line ~1438
        if (p1.isEmpty()) {
            print("usage: .calc 18*1.0825", Config.ORANGE);
            return;
        }
        // try, on RuntimeException -> L44
        v0 = new MainActivity.Calc(p1);
        v0 = v0.parse();
        if (v0 == Math.rint(v0)) {
            if (Math.abs(v0) >= 1000000000000000.0) goto L24;
            p1 = String.valueOf((long) v0);
        } else {
          L24:
            p1 = new BigDecimal(v0);
            v0 = new MathContext(12);
            p1 = p1.round(v0).stripTrailingZeros().toPlainString();
        }
        v0 = new SpannableStringBuilder();
        add(v0, "= ", Config.DIM);
        add(v0, p1, Config.ORANGE);
        append(v0);
        goto L55;
        // catch (RuntimeException):
      L44:
        p1 = <caught>;
        print("calc: " + p1.getMessage(), Config.RED);
      L55:
        return;
    }

    private void carCmd(String p1) {  // source line ~2583
        v0 = p1.toLowerCase(Locale.ROOT);
        v0.hashCode();
        v2 = "off";
        v4 = 1;
        v6 = -1;
        switch (v0.hashCode()) { case 0: goto L32; case 3551: goto L26; case 109935: goto L20; case 3005871: goto L13; }
        goto L38;
      L13:
        if (!v0.equals("auto")) {
        } else {
            v6 = 3;
            goto L38;
          L20:
            if (!v0.equals("off")) {
            } else {
                v6 = 2;
                goto L38;
              L26:
                if (!v0.equals("on")) {
                } else {
                    v6 = 1;
                    goto L38;
                  L32:
                    if (!v0.equals("")) {
                    } else {
                        v6 = 0;
                    }
                }
            }
        }
      L38:
        switch (v6) { case 0,3: goto L51; case 1: goto L47; case 2: goto L43; }
        print("usage: .car [on|off|auto]", Config.ORANGE);
        return;
      L43:
        carForced = Boolean.valueOf(false);
        goto L56;
      L47:
        carForced = Boolean.valueOf(true);
        goto L56;
      L51:
        if (!p1.isEmpty()) {
            carForced = null;
        }
      L56:
        applyCar();
        p1 = car;
        if (p1 != 0) {
            if (p1.inCar() == 0) goto L63;
        } else {
          L63:
            v4 = 0;
        }
        if (carOn != 0) {
            v2 = "on";
        }
        if (carForced == 0) {
            if (v4 != 0) {
                p1 = "connected";
            } else {
                p1 = "not connected";
            }
            p1 = "  (auto, car bluetooth " + p1 + ")";
        } else {
            p1 = "  (manual; .car auto to follow bluetooth)";
        }
        print("car mode " + v2 + p1, Config.DIM);
        return;
    }

    private static int chargeSpeed(Intent p1) {  // source line ~2765
        if (p1 == 0) {
            return 0;
        }
        v1 = p1.getIntExtra("status", -1);
        v2 = p1.getIntExtra("plugged", 0);
        if (v1 != 2) {
            if (v1 == 5) {
                if (v2 == 0) goto L16;
            } else {
              L16:
                return 0;
            }
        }
        v1 = (long) p1.getIntExtra("max_charging_current", 0);
        v4 = (long) p1.getIntExtra("max_charging_voltage", 0);
        if (v1 > 0L) {
            if (v4 <= 0L) goto L36;
            v1 = (((double) v1) * ((double) v4)) / 1000000000000.0;
        } else {
          L36:
            v1 = 0;
        }
        p1 = p1.getBooleanExtra("hv_charger", false);
        if (v1 >= 24.0) {
            return 3;
        }
        if (p1 == 0) {
            if (v1 >= 14.0) {
            } else {
                return 1;
            }
        }
        return 2;
    }

    private void clearCache() {  // source line ~1225
        v0 = getCacheDir();
        v1 = getCodeCacheDir();
        v0 = {v0, v1, getExternalCacheDir()};
        v1 = 0;
        v4 = 0;
      L11:
        if (v4 < 3) {
            v1 = v1 + deleteTree(v0[v4], false);
            v4 = v4 + 1;
            continue L11;
        }
        v0 = "cleared launcher cache (" + gb(v1) + "). opening storage to clean other apps";
        print(v0, Config.GREEN);
        v0 = new Intent("com.samsung.android.sm.ACTION_STORAGE");
        if (v0.resolveActivity(getPackageManager()) != 0) {
            start(v0, "device care storage");
        } else {
            v0 = new Intent("android.settings.INTERNAL_STORAGE_SETTINGS");
            start(v0, "storage settings");
        }
        return;
    }

    private static String clockText(long p1) {  // source line ~1909
        p1 = (p1 + 999L) / 1000L;
        v0 = p1 / 3600L;
        v4 = (p1 / 60L) % 60L;
        p1 = p1 % 60L;
        if (v0 > 0L) {
            v2 = Locale.US;
            v0 = Long.valueOf(v0);
            v1 = Long.valueOf(v4);
            p1 = String.format(v2, "%d:%02d:%02d", {v0, v1, Long.valueOf(p1)});
        } else {
            v0 = Locale.US;
            v1 = Long.valueOf(v4);
            p1 = String.format(v0, "%02d:%02d", {v1, Long.valueOf(p1)});
        }
        return p1;
    }

    private void closeApp(String p1) {  // source line ~1290
        // try, on RuntimeException -> L13
        v0 = labelFor(p1);
        ((ActivityManager) getSystemService("activity")).killBackgroundProcesses(p1);
        v2 = λ lambda$closeApp$30$com-homage-term-MainActivity(this, p1, v0);
        ui.postDelayed(v2, 600L);
        return;
        // catch (RuntimeException):
      L13:
        p1 = <caught>;
        printError("close", p1);
        return;
    }

    private void crashLog() {  // source line ~2667
        v0 = new File(getFilesDir(), "crash.log");
        if (!v0.exists()) {
            print("no crash recorded", Config.GREEN);
            return;
        }
        // try, on Exception -> L29
        v1 = new String(Files.readAllBytes(v0.toPath()), StandardCharsets.UTF_8);
        if (v1.length() > 3000) {
            v1 = v1.substring(0, 3000);
        }
        print(v1, Config.ORANGE);
        goto L32;
        // catch (Exception):
      L29:
        v0 = <caught>;
        printError("crashlog", v0);
      L32:
        return;
    }

    private static long deleteTree(File p1, boolean p2) {  // source line ~1234
        v0 = 0;
        if (p1 != 0) {
            if (!p1.exists()) {
            } else {
                v2 = p1.listFiles();
                if (v2 != 0) {
                    v3 = v2.length;
                    v4 = 0;
                    v5 = 0;
                  L12:
                    if (v4 >= v3) goto L21;
                    v5 = v5 + deleteTree(v2[v4], true);
                    v4 = v4 + 1;
                    continue L12;
                }
                v5 = 0;
              L21:
                if (p2 != 0) {
                    if (p1.isFile()) {
                        v0 = p1.length();
                    }
                    if (p1.delete() != 0) {
                        v5 = v5 + v0;
                    }
                }
                return v5;
            }
        }
        return 0L;
    }

    private void dnd() {  // source line ~1392
        v0 = (NotificationManager) getSystemService("notification");
        if (!v0.isNotificationPolicyAccessGranted()) {
            print("needs do-not-disturb access. opening settings: allow term", Config.ORANGE);
            v0 = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
            start(v0, "dnd access settings");
            return;
        }
        v2 = 1;
        if (v0.getCurrentInterruptionFilter() != 1) {
            v1 = 1;
        } else {
            v1 = 0;
        }
        if (v1 != 0) {
        } else {
            v2 = 2;
        }
        v0.setInterruptionFilter(v2);
        if (v1 != 0) {
            v0 = "off";
        } else {
            v0 = "on";
        }
        v0 = "do not disturb ".concat(v0);
        if (v1 != 0) {
            v1 = Config.DIM;
        } else {
            v1 = Config.VIOLET;
        }
        print(v0, v1);
        return;
    }

    private void donut() {  // source line ~2149
        stopDonut();
        finishTyping();
        v0 = new TextPaint(output.getPaint());
        v0 = v0.measureText("M");
        v1 = output.getWidth();
        v1 = v1 - output.getPaddingLeft();
        v1 = v1 - output.getPaddingRight();
        if (v1 <= 0) {
            v1 = getResources().getDisplayMetrics().widthPixels;
            v1 = v1 - (dp(12) * 2);
        }
        if (v0 > 0f) {
            v3 = (int) (((float) v1) / v0);
        } else {
            v3 = 40;
        }
        v3 = Math.max(0.5f, Math.min(1f, ((float) v3) / 60f));
        v0 = Math.max(30, ((int) (((float) v1) / (v0 * v3))) - 1);
        v5 = new Donut(v0, Math.max(12, v0 / 2));
        v4 = new MainActivity.DonutSpan(v5, v3);
        v4.d.frame(v4.a, v4.b);
        v0 = new SpannableStringBuilder("￼");
        v0.setSpan(v4, 0, 1, 33);
        append(v0, false);
        if (animOn() != 0) {
            donutSpan = v4;
            donutUntil = System.currentTimeMillis() + 30000L;
            ui.postDelayed(donutTick, 50L);
        }
        return;
    }

    private int dp(int p1) {  // source line ~3107
        return Math.round(((float) p1) * getResources().getDisplayMetrics().density);
    }

    private static String duration(long p1) {  // source line ~3114
        p1 = p1 / 60000L;
        v2 = p1 / 60L;
        v6 = v2 / 24L;
        if (v6 > 0L) {
            p1 = v6 + "d " + (v2 % 24L) + "h";
        } else {
            p1 = v2 + "h " + (p1 % 60L) + "m";
        }
        return p1;
    }

    private void echo(String p1) {  // source line ~2853
        if (pomoOn() != 0) {
            return;
        }
        if (log.length() > 0) {
            log.append("\n");
        }
        v0 = new SpannableStringBuilder();
        v0.append(promptSpan());
        add(v0, " " + p1, Config.FG);
        append(v0, false);
        return;
    }

    private void finishTyping() {  // source line ~2908
        ui.removeCallbacks(typeTick);
        v0 = typeHide[0];
        if (v0 != 0) {
            log.removeSpan(v0);
        }
        typeHide[0] = 0;
        return;
    }

    private static String fit(String p1, int p2, boolean p3) {  // source line ~1845
        if (p1.length() >= p2) {
            return p1;
        }
        if (p3 != 0) {
            p3 = new StringBuilder().append(spaces(p2 - p1.length())).append(p1);
        } else {
            p3 = new StringBuilder().append(p1).append(spaces(p2 - p1.length()));
        }
        return p3.toString();
    }

    private void flash() {  // source line ~1370
        // try, on Exception -> L61
        v0 = (CameraManager) getSystemService("camera");
        if (torchWatching == 0) {
            v1 = new MainActivity.8(this);
            v0.registerTorchCallback(v1, ui);
            torchWatching = true;
        }
        v1 = v0.getCameraIdList();
        v3 = v1.length;
        v4 = 0;
      L16:
        if (v4 < v3) {
            v5 = v1[v4];
            v6 = (Boolean) v0.getCameraCharacteristics(v5).get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
            if (v6 != 0) {
                if (v6.booleanValue() != 0) {
                    goto L32;
                }
            }
            v4 = v4 + 1;
            continue L16;
        }
        v5 = 0;
      L32:
        if (v5 == 0) {
            print("no flashlight", Config.RED);
            return;
        }
        v0.setTorchMode(v5, torchOn ^ 1);
        v0 = torchOn ^ 1;
        torchOn = v0;
        if (v0 != 0) {
            v0 = "on";
        } else {
            v0 = "off";
        }
        v0 = "flashlight " + v0;
        if (torchOn != 0) {
            v1 = Config.YELLOW;
        } else {
            v1 = Config.DIM;
        }
        print(v0, v1);
        goto L64;
        // catch (Exception):
      L61:
        v0 = <caught>;
        printError(".flash", v0);
      L64:
        return;
    }

    private void font(String p1) {  // source line ~1327
        p1 = p1.trim().toLowerCase(Locale.ROOT);
        v0 = prefs.getString("font", "mono");
        if (!p1.isEmpty()) {
            if (!Fonts.exists(p1)) {
            } else {
                prefs.edit().putString("font", p1).commit();
                Fonts.reset();
                v0 = Fonts.get(this);
                applyFont(getWindow().getDecorView(), v0);
                output.requestLayout();
                output.invalidate();
                if (p1.equals("phone")) {
                    p1 = "phone (" + Fonts.phoneName() + ")";
                }
                print("font " + p1, Config.GREEN);
                if (Fonts.lastError != 0) {
                    print("font fallback: " + Fonts.lastError, Config.ORANGE);
                }
                return;
            }
        }
        if (!p1.isEmpty()) {
            print("no font called " + p1, Config.RED);
        }
        p1 = Fonts.LIST;
        v1 = p1.length;
        v5 = 0;
      L84:
        if (v5 < v1) {
            v6 = p1[v5];
            v7 = new SpannableStringBuilder();
            if (v6[0].equals(v0)) {
                v8 = "* ";
            } else {
                v8 = "  ";
            }
            v8 = "" + v8 + v6[0];
            if (v6[0].equals(v0)) {
                v10 = Config.GREEN;
            } else {
                v10 = Config.FG;
            }
            add(v7, v8, v10);
            v8 = v7.length();
            if (v6[0].equals("phone")) {
                v10 = "your phone's font (" + Fonts.phoneName() + ")";
            } else {
                v10 = v6[1];
            }
            v9 = "  " + v10;
            add(v7, v9, Config.DIM);
            add(v7, "   admin@s25:~$ ls -la", Config.CYAN);
            v9 = new TypefaceSpan(Fonts.load(this, v6[0]));
            v7.setSpan(v9, v8, v7.length(), 33);
            if (Fonts.lastError != 0) {
                add(v7, "  (fallback: " + Fonts.lastError + ")", Config.ORANGE);
            }
            append(v7, false);
            v5 = v5 + 1;
            continue L84;
        }
        p1 = "use: .font <name>   (now: " + v0 + ")";
        print(p1, Config.DIM);
        return;
    }

    private static String gb(long p1) {  // source line ~3110
        v0 = Locale.US;
        return String.format(v0, "%.1fG", {Double.valueOf(((double) p1) / 1073741824.0)});
    }

    private void handleIntent(Intent p1) {  // source line ~223
        if (p1 != 0) {
            if (p1.getBooleanExtra("request_home", false) != 0) {
                p1.removeExtra("request_home");
                v0 = λ $r8$lambda$f4Y3kq6K3o2hXsaJDw2SVoVLAUY(this);
                ui.postDelayed(v0, 300L);
            }
        }
        return;
    }

    private TextView headerText(int p1) {  // source line ~556
        v3 = text(20f, Config.CYAN);
        v3.setSingleLine(true);
        v3.setGravity(p1);
        v3.setIncludeFontPadding(false);
        v3.setAutoSizeTextTypeUniformWithConfiguration(12, 20, 1, 2);
        return v3;
    }

    private void help() {  // source line ~897
        v0 = {{"<app name>", "no dot: open the app whose name matches"}, {".ls", "list apps"}, {".open <app>", "open an app"}, {".search <text>", "web search"}, {".settings [wifi|bt|apps|display|battery|sound|dev]", "open settings"}, {".info <app>", "app info page"}, {".uninstall <app>", "uninstall an app"}, {".home", "choose the default home app"}, {".alias [name=cmd]", "list or set an alias"}, {".unalias <name>", "remove an alias"}, {".history", "past commands (long-press the prompt to recall)"}, {".neofetch", "system info"}, {".note", "private note (or swipe left-to-right)"}, {".camera", "camera (or swipe right-to-left)"}, {".music", "now-playing line (tap: open player, long-press: play/pause)"}, {".weather", "weather right now, with a picture (location checked when you ask)"}, {".running", "apps running now: foreground, background services, screen time today"}, {".screentime", "screen time today: total, unlocks, by hour, by app, vs yesterday"}, {".theme homage | mono | homage-minimal", "colour (homage-black), monochrome, or mono with green + colour music"}, {".font [name]", "list fonts with a preview, or switch: mono, phone, jetbrains, plex, ubuntu, fira, hack"}, {".termux <cmd>", "run a Linux command in Termux and show the output (no args: open Termux)"}, {".donut", "spinning ASCII donut (30 s; .clear stops it)"}, {".flash", "flashlight on/off"}, {".dnd", "do not disturb on/off"}, {".timer 10m", "start a Clock timer (90s, 10m, 1h30m; a plain number = minutes)"}, {".pomodoro [min]", "focus timer (25 min, then breaks); locks the launcher until you type pomodoro"}, {".calc 18*1.0825", "math: + - * / % ^ ( )"}, {".n <text>", "add a to-do line to your private note"}, {".todo", "to-do lines from the note (tap one to tick it off)"}, {".yt | .maps <text>", "search YouTube / Google Maps"}, {".ip", "network, IP, DNS and AdGuard state"}, {".netlog", "recent wifi and bluetooth connects and disconnects"}, {".uninstall <app>", "uninstall an app"}, {".launcher", "about this launcher: version, size, memory, permissions"}, {".command", "this list"}, {".cache", "clear this launcher's cache, then open Device care storage to clean the rest"}, {".rename <app> = <name>", "change how an app is shown (empty name resets; no args lists)"}, {".wallpaper", "pick a wallpaper"}, {".battery", "charge level, charging speed and source"}, {".car [on|off|auto]", "car mode (auto: on while the car's Bluetooth is connected)"}, {".clear | reload | date | echo | crashlog", ""}};
        v1 = new MainActivity.Table(this, {"command", "description"});
        v1 = v1.cap(0, 20);
        v2 = {Config.VIOLET, Config.DIM};
        v4 = 0;
      L184:
        if (v4 < 41) {
            v5 = v0[v4];
            v6 = v5[0];
            v1.row(v2, {v6, v5[1]});
            v4 = v4 + 1;
            continue L184;
        }
        v1.print();
        return;
    }

    private void hideKeyboard() {  // source line ~599
        v0 = input;
        if (v0 == 0) {
            return;
        }
        // try, on RuntimeException -> L29
        v0.requestFocus();
        v0 = (InputMethodManager) getSystemService("input_method");
        if (v0 != 0) {
            v0.hideSoftInputFromWindow(input.getWindowToken(), 0);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            if (getWindow().getInsetsController() != 0) {
                v3 = getWindow().getInsetsController();
                v3.hide(WindowInsets.Type.ime());
            }
        }
        // catch (RuntimeException):
      L29:
        return;
    }

    static String hm(Date p1) {  // source line ~2706
        v0 = new SimpleDateFormat("h:mm a", Locale.US);
        p1 = v0.format(p1);
        return p1.toLowerCase(Locale.US);
    }

    private void holdCursor() {  // source line ~623
        v0 = cursorView;
        if (v0 == 0) {
            return;
        }
        blinkOn = true;
        v0.animate().cancel();
        cursorView.setAlpha(1f);
        cursorView.setVisibility(0);
        ui.removeCallbacks(blink);
        ui.postDelayed(blink, 600L);
        return;
    }

    static String hour12(int p1) {  // source line ~2709
        v0 = p1 % 12;
        if (v0 == 0) {
            v0 = 12;
        }
        if ((p1 % 24) < 12) {
            p1 = "am";
        } else {
            p1 = "pm";
        }
        return "" + v0 + p1;
    }

    private void installCrashLogger() {  // source line ~3085
        v0 = Thread.getDefaultUncaughtExceptionHandler();
        v1 = new File(getFilesDir(), "crash.log");
        v3 = λ lambda$installCrashLogger$37(v1, v0);
        Thread.setDefaultUncaughtExceptionHandler(v3);
        return;
    }

    private void ipInfo() {  // source line ~1625
        // try, on RuntimeException -> L248
        v1 = (ConnectivityManager) getSystemService("connectivity");
        v2 = v1.getActiveNetwork();
        if (v2 == 0) {
            v4 = 0;
        } else {
            v4 = v1.getNetworkCapabilities(v2);
        }
        if (v2 == 0) {
            v1 = 0;
        } else {
            v1 = v1.getLinkProperties(v2);
        }
        if (v4 != 0) {
            if (v1 == 0) {
                goto L244;
            }
            v2 = 1;
            if (v4.hasTransport(1)) {
                v5 = "wifi";
            } else {
                if (v4.hasTransport(0)) {
                    v5 = "mobile data";
                } else {
                    if (v4.hasTransport(4)) {
                        v5 = "vpn";
                    } else {
                        v5 = "other";
                    }
                }
            }
            v4 = v4.hasCapability(16);
            v7 = new MainActivity.Table(this, {"iface", "type", "address"});
            v7 = v7.cap(0, 8).cap(1, 6);
            if (v1.getInterfaceName() == 0) {
                v8 = "-";
            } else {
                v8 = v1.getInterfaceName();
            }
            v9 = v1.getLinkAddresses().iterator();
          L67:
            if (v9.hasNext()) {
                v10 = (LinkAddress) v9.next();
                v11 = v10.getAddress().getHostAddress();
                if (v11 == 0) continue L67;
                if (v11.startsWith("fe80")) {
                    continue L67;
                }
                v12 = {Config.YELLOW, Config.DIM, Config.FG};
                if (v11.contains(":")) {
                    v13 = "inet6";
                } else {
                    v13 = "inet";
                }
                v7.row(v12, {v8, v13, v11 + "/" + v10.getPrefixLength()});
                continue L67;
            }
            v9 = v1.getDnsServers().iterator();
          L113:
            if (v9.hasNext()) {
                v11 = {Config.YELLOW, Config.DIM, Config.FG};
                v7.row(v11, {v8, "dns", ((InetAddress) v9.next()).getHostAddress()});
                continue L113;
            }
            v9 = v1.getRoutes().iterator();
          L135:
            if (v9.hasNext()) {
                v10 = (RouteInfo) v9.next();
                if (!v10.isDefaultRoute()) continue L135;
                if (v10.getGateway() == 0) continue L135;
                v11 = {Config.YELLOW, Config.DIM, Config.FG};
                v7.row(v11, {v8, "via", v10.getGateway().getHostAddress()});
                continue L135;
            }
            if (v4 != 0) {
                v8 = "  internet ok";
            } else {
                v8 = "  no internet";
            }
            v5 = "" + v5 + v8;
            if (v4 != 0) {
                v4 = Config.GREEN;
            } else {
                v4 = Config.RED;
            }
            print(v5, v4);
            v7.print();
            v4 = Settings.Global.getString(getContentResolver(), "private_dns_mode");
            v5 = Settings.Global.getString(getContentResolver(), "private_dns_specifier");
            if (getSharedPreferences("dnsguard", 0).getString("restore_host", null) != 0) {
            } else {
                v2 = 0;
            }
            if ("hostname".equals(v4)) {
                if (v1.isPrivateDnsActive()) {
                    v1 = " (active)";
                } else {
                    v1 = " (not active)";
                }
                v1 = "private dns " + v5 + v1;
            } else {
                if ("opportunistic".equals(v4)) {
                    if (v2 != 0) {
                        v1 = "  (AdGuard paused on this wifi; back on when you leave)";
                    } else {
                        v1 = "";
                    }
                    v1 = "private dns automatic" + v1;
                } else {
                    v1 = "private dns off";
                }
            }
            v1 = "" + v1;
            if ("hostname".equals(v4)) {
                v0 = Config.GREEN;
            } else {
                v0 = Config.ORANGE;
            }
            print(v1, v0);
        } else {
          L244:
            print("offline", Config.RED);
            return;
            // catch (RuntimeException):
          L248:
            v0 = <caught>;
            printError(".ip", v0);
        }
        return;
    }

    private boolean isCommand(String p1) {  // source line ~762
        v0 = COMMANDS;
        v1 = v0.length;
        v2 = 0;
        v3 = 0;
      L4:
        if (v3 < v1) {
            if (v0[v3].equals(p1)) {
                return true;
            }
            v3 = v3 + 1;
            continue L4;
        }
        if (p1.startsWith(".")) {
            v6 = aliases;
            if (v6.containsKey(p1.substring(1))) {
                v2 = 1;
            }
        }
        return v2;
    }

    private boolean isCommandOrAliasPrefix(String p1) {  // source line ~767
        v0 = COMMANDS;
        v1 = v0.length;
        v3 = 0;
      L4:
        if (v3 < v1) {
            if (v0[v3].startsWith(p1)) {
                return true;
            }
            v3 = v3 + 1;
            continue L4;
        }
        v6 = aliases.keySet().iterator();
      L18:
        if (v6.hasNext()) {
            if (!((String) v6.next()).startsWith(p1)) continue L18;
            return true;
        }
        return false;
    }

    private boolean isDefaultHome() {  // source line ~1618
        v0 = new Intent("android.intent.action.MAIN");
        v0 = v0.addCategory("android.intent.category.HOME");
        v2 = 0;
        v0 = getPackageManager().resolveActivity(v0, 0);
        if (v0 != 0) {
            if (v0.activityInfo != 0) {
                if (getPackageName().equals(v0.activityInfo.packageName)) {
                    v2 = 1;
                }
            }
        }
        return v2;
    }

    private void keyValues(String[][] p1) {  // source line ~1858
        v0 = p1.length;
        v2 = 0;
        v3 = 0;
      L4:
        if (v2 < v0) {
            v3 = Math.max(v3, p1[v2][0].length());
            v2 = v2 + 1;
            continue L4;
        }
        v0 = p1.length;
        v2 = 0;
      L15:
        if (v2 < v0) {
            v4 = p1[v2];
            v5 = new SpannableStringBuilder();
            add(v5, fit(v4[0], v3, true) + ": ", Config.VIOLET);
            v6 = v4[1];
            if (v4.length > 2) {
                v4 = Integer.parseInt(v4[2]);
            } else {
                v4 = Config.FG;
            }
            add(v5, v6, v4);
            append(v5, false);
            v2 = v2 + 1;
            continue L15;
        }
        return;
    }

    private String labelFor(String p1) {  // source line ~1667
        v0 = apps.all().iterator();
      L5:
        if (v0.hasNext()) {
            v1 = (Apps.App) v0.next();
            if (!v1.pkg.equals(p1)) continue L5;
            return v1.label;
        }
        // try, on Exception -> L29
        v0 = getPackageManager();
        return v0.getApplicationLabel(getPackageManager().getApplicationInfo(p1, 0)).toString();
        // catch (Exception):
      L29:
        return p1;
    }

    static void lambda$installCrashLogger$37(File p1, Thread.UncaughtExceptionHandler p2, Thread p3, Throwable p4) {  // source line ~3088
        // try, on Exception -> L33
        v0 = new FileOutputStream(p1);
        // try, on any -> L27
        p1 = new StringWriter();
        v1 = new PrintWriter(p1);
        p4.printStackTrace(v1);
        v1 = new Date();
        v1 = String.valueOf(v1);
        p1 = v1 + "\n" + String.valueOf(p1);
        v0.write(p1.getBytes(StandardCharsets.UTF_8));
        // try, on Exception -> L33
        v0.close();
        goto L33;
        // catch (finally):
      L27:
        p1 = <caught>;
        // try, on any -> L30
        v0.close();
        goto L32;
        // catch (finally):
      L30:
        v0 = <caught>;
        // try, on Exception -> L33
        p1.addSuppressed(v0);
      L32:
        throw p1;
        // catch (Exception):
      L33:
        if (p2 != 0) {
            p2.uncaughtException(p3, p4);
        }
        return;
    }

    static void lambda$onTyped$21() {  // source line ~0
        return;
    }

    static void lambda$onTyped$26() {  // source line ~0
        return;
    }

    private void launch(Apps.App p1) {  // source line ~1035
        if (pomoOn() != 0) {
            setInput("");
            pomoNudge = System.currentTimeMillis();
            renderPomodoro();
            return;
        }
        setInput("");
        suggestions.removeAllViews();
        launchedThisLine = true;
        addRecent(".open " + p1.label);
        v0 = new Intent("android.intent.action.MAIN");
        v1 = new SpannableStringBuilder();
        v0 = v0.addCategory("android.intent.category.LAUNCHER").setComponent(p1.component).addFlags(0x10200000);
        add(v1, "-> ", Config.GREEN);
        add(v1, p1.label, Config.YELLOW);
        append(v1);
        start(v0, p1.label);
        return;
    }

    private Set launchablePackages() {  // source line ~1661
        v0 = new HashSet();
        v2 = apps.all().iterator();
      L7:
        if (v2.hasNext()) {
            v0.add(((Apps.App) v2.next()).pkg);
            continue L7;
        }
        return v0;
    }

    private void launcherInfo() {  // source line ~0
        // try, on Exception -> L332
        v3 = getPackageManager();
        v3 = v3.getPackageInfo(getPackageName(), 4096);
        v4 = new File(getApplicationInfo().sourceDir);
        v4 = v4.length();
        v6 = new File(getApplicationInfo().dataDir);
        treeSize(getFilesDir());
        v7 = new File(v6, "shared_prefs");
        v7 = treeSize(v7);
        v9 = treeSize(getCacheDir());
        v9 = v9 + treeSize(getCodeCacheDir());
        v11 = treeSize(v6);
        v6 = new Debug.MemoryInfo();
        Debug.getMemoryInfo(v6);
        v13 = SystemClock.elapsedRealtime();
        v15 = new SimpleDateFormat("yyyy-MM-dd h:mm a", Locale.US);
        v16 = v13 - Process.getStartElapsedRealtime();
        v13 = new SpannableStringBuilder();
        v18 = v6;
        add(v13, "homage-term ", Config.GREEN);
        v6 = v3.versionName;
        v19 = v9;
        add(v13, v6 + " (build " + v3.getLongVersionCode() + ")", Config.FG);
        v6 = prefs.getString("theme", "homage");
        v2 = "   theme " + v6 + "   font " + prefs.getString("font", "mono");
        add(v13, v2, Config.DIM);
        append(v13);
        v21 = {"package", getPackageName()};
        v6 = new Date(v3.firstInstallTime);
        v9 = new Date(v3.lastUpdateTime);
        v6 = v15.format(v6);
        v22 = {"installed", v6 + "   updated " + v15.format(v9)};
        v23 = {"apk", size(v4)};
        v6 = size(v11);
        v9 = new File(getFilesDir(), "note.txt");
        v9 = size(treeSize(v9));
        v7 = size(v7);
        v24 = {"data", v6 + "  (note & to-dos " + v9 + ", settings " + v7 + ", cache " + size(v19) + ")"};
        v25 = {"total", size(v4 + v11)};
        v2 = size(((long) v18.getTotalPss()) * 1024L);
        v26 = {"memory", v2 + " in use   running " + duration(v16)};
        v2 = COMMANDS.length;
        v4 = aliases.size();
        v27 = {"commands", v2 + " built in, " + v4 + " aliases, " + apps.renames.size() + " renamed apps"};
        if (isDefaultHome()) {
            v2 = "yes";
        } else {
            v2 = "no (.home to set)";
        }
        v28 = {"default home", v2};
        v2 = new File(getFilesDir(), "crash.log");
        if (v2.exists()) {
            v2 = "logged (.crashlog)";
        } else {
            v2 = "none";
        }
        keyValues({v21, v22, v23, v24, v25, v26, v27, v28, {"crashes", v2}, {"source", "~/projects/homage-term on the PC, ./build.sh install"}});
        v5 = "";
        v0 = new StringBuilder();
        v2 = new StringBuilder();
        if (v3.requestedPermissions != 0) {
            v4 = 0;
          L250:
            // try, on Exception -> L332
            if (v4 < v3.requestedPermissions.length) {
                v7 = v3.requestedPermissions[v4];
                v9 = 1;
                v7 = v7.substring(v3.requestedPermissions[v4].lastIndexOf(46) + 1).toLowerCase(Locale.ROOT);
                if ((v3.requestedPermissionsFlags[v4] & 2) != 0) {
                } else {
                    v9 = 0;
                }
                if (v9 != 0) {
                    v8 = v0;
                } else {
                    v8 = v2;
                }
                if (v0.length() > 0) {
                    if (v9 != 0) goto L285;
                }
                if (v2.length() > 0) {
                    if (v9 != 0) goto L287;
                  L285:
                    v9 = ", ";
                } else {
                  L287:
                    v9 = "";
                }
                v8.append(v9);
                v8.append(v7);
                v4 = v4 + 1;
                continue L250;
            }
        }
        v3 = new ArrayList();
        v0 = v0.toString();
        v3.add({"permissions", v0, String.valueOf(Config.DIM)});
        if (v2.length() > 0) {
            v2 = String.valueOf(v2);
            if (Usage.hasAccess(this)) {
            } else {
                v5 = ", usage access";
            }
            v3.add({"not granted", "" + v2 + v5, String.valueOf(Config.ORANGE)});
        }
        keyValues((String[][]) v3.toArray(new String[][0]));
        goto L335;
        // catch (Exception):
      L332:
        v0 = <caught>;
        printError(".launcher", v0);
      L335:
        return;
    }

    private void layoutForInsets(View p1, WindowInsets p2) {  // source line ~504
        v1 = p2;
        v4 = 0;
        if (Build.VERSION.SDK_INT >= 30) {
            v2 = WindowInsets.Type.navigationBars();
            v2 = v1.getInsets(v2 | WindowInsets.Type.ime());
            v6 = v2.left;
            v7 = v2.right;
            v2 = v2.bottom;
            v3 = v1.getInsets(WindowInsets.Type.statusBars()).top;
            v1 = p2.getDisplayCutout();
            if (v1 == 0) goto L58;
            v8 = v1.getBoundingRectTop();
            if (v8 != 0) {
                if (v8.isEmpty()) goto L40;
                v16 = v8;
                v8 = Math.max(v1.getSafeInsetTop(), v8.bottom);
                v4 = v16;
            } else {
              L40:
                v8 = 0;
            }
            v6 = Math.max(v6, v1.getSafeInsetLeft());
            v7 = Math.max(v7, v1.getSafeInsetRight());
        } else {
            v6 = p2.getSystemWindowInsetLeft();
            v3 = p2.getSystemWindowInsetTop();
            v7 = p2.getSystemWindowInsetRight();
            v2 = p2.getSystemWindowInsetBottom();
          L58:
            v8 = 0;
        }
        v1 = (LinearLayout.LayoutParams) headerRow.getLayoutParams();
        v9 = (LinearLayout.LayoutParams) headerLeft.getLayoutParams();
        v10 = (LinearLayout.LayoutParams) headerGap.getLayoutParams();
        v11 = (LinearLayout.LayoutParams) headerRight.getLayoutParams();
        if (p1.getWidth() > 0) {
            p1.getWidth();
        } else {
            getResources().getDisplayMetrics().widthPixels;
        }
        if (v4 != 0) {
            if (v3 != 0) goto L124;
            v13 = dp(8);
            v1.height = Math.max(v8, dp(24));
            v9.width = Math.max(0, (v4.left - v13) - v6);
            v9.weight = 0f;
            v10.width = v4.width() + (v13 * 2);
            v11.width = 0;
            v11.weight = 1f;
            v4 = headerRow;
            v4.setPadding(0, 0, dp(14), 0);
            v4 = headerLeft;
            v4.setPadding(dp(24), 0, 0, 0);
            headerGap.setVisibility(0);
        } else {
          L124:
            v1.height = dp(28);
            v9.width = 0;
            v9.weight = 1f;
            v10.width = dp(16);
            v11.width = 0;
            v11.weight = 1f;
            v4 = headerRow;
            v9 = dp(12);
            v4.setPadding(v9, 0, dp(12), 0);
            headerLeft.setPadding(0, 0, 0, 0);
            headerGap.setVisibility(0);
        }
        headerRow.setLayoutParams(v1);
        p1.setPadding(v6, v3, v7, v2);
        return;
    }

    private static String limitLines(String p1) {  // source line ~2093
        v0 = p1.split("\n", -1);
        if (v0.length <= 300) {
            return p1;
        }
        v1 = v0.length - 300;
        p1 = new StringBuilder();
      L12:
        if (v1 < v0.length) {
            p1.append(v0[v1]);
            p1.append("\n");
            v1 = v1 + 1;
            continue L12;
        }
        return "... " + (v0.length - 300) + " earlier lines cut\n" + p1.toString().trim();
    }

    private void listApps() {  // source line ~986
        v0 = apps.all();
        v1 = v0.iterator();
        v2 = 4;
      L6:
        if (v1.hasNext()) {
            v2 = Math.max(v2, ((Apps.App) v1.next()).label.length());
            continue L6;
        }
        v1 = output.getPaint().measureText("M");
        v3 = output.getWidth();
        v3 = v3 - output.getPaddingLeft();
        v3 = v3 - output.getPaddingRight();
        if (v1 > 0f) {
            if (v3 <= 0) goto L44;
            v1 = (int) (((float) v3) / v1);
        } else {
          L44:
            v1 = 32;
        }
        v2 = Math.min(v2 + 2, Math.max(8, v1 / 2));
        v1 = Math.max(1, v1 / v2);
        v4 = ((v0.size() + v1) - 1) / v1;
        v3 = new SpannableStringBuilder();
        v7 = 0;
      L65:
        if (v7 < v4) {
            if (v7 > 0) {
                v3.append("\n");
            }
            v8 = 0;
          L70:
            if (v8 < v1) {
                v9 = (v8 * v4) + v7;
                if (v9 >= v0.size()) {
                } else {
                    v9 = (Apps.App) v0.get(v9);
                    if (v9.label.length() > v2 - 2) {
                        v10 = v9.label.substring(0, v2 - 3) + "~";
                    } else {
                        v10 = v9.label;
                    }
                    v11 = v3.length();
                    v3.append(v10);
                    v12 = new MainActivity.AppSpan(this, v9);
                    v3.setSpan(v12, v11, v3.length(), 33);
                    if (v8 < v1 - 1) {
                        v9 = v10.length();
                      L111:
                        if (v9 < v2) {
                            v3.append(" ");
                            v9 = v9 + 1;
                            continue L111;
                        }
                    }
                    v8 = v8 + 1;
                    continue L70;
                }
            }
            v7 = v7 + 1;
            continue L65;
        }
        append(v3);
        v1 = runningCount();
        v0 = v0.size();
        if (v1 >= 0) {
            v1 = "  ·  " + v1 + " running (.running)";
        } else {
            v1 = "";
        }
        v0 = v0 + " apps" + v1 + "  (tap one to open)";
        print(v0, Config.DIM);
        return;
    }

    private void loadPrefs() {  // source line ~3052
        aliases.clear();
        v0 = prefs.getString("aliases", "").split("\n");
        v3 = v0.length;
        v5 = 0;
      L13:
        if (v5 < v3) {
            v6 = v0[v5];
            v7 = v6.indexOf(61);
            if (v7 > 0) {
                v8 = aliases;
                v9 = v6.substring(0, v7);
                v8.put(v9, v6.substring(v7 + 1));
            }
            v5 = v5 + 1;
            continue L13;
        }
        history.clear();
        v0 = prefs.getString("history", "").split("\n");
        v3 = v0.length;
        v5 = 0;
      L38:
        if (v5 < v3) {
            v6 = v0[v5];
            if (!v6.isEmpty()) {
                history.add(v6);
            }
            v5 = v5 + 1;
            continue L38;
        }
        recent.clear();
        v0 = prefs.getString("recent", "").split("\n");
        v1 = v0.length;
        v2 = 0;
      L57:
        if (v2 < v1) {
            v3 = v0[v2];
            if (v3.isEmpty()) {
            } else {
                if (v3.startsWith("open ") != 0) {
                    v3 = "." + v3;
                } else {
                    if (!v3.startsWith(".")) {
                        if (isCommand("." + v3.split("\\s+", 2)[0]) != 0) {
                            v3 = "." + v3;
                        }
                    }
                }
                recent.add(v3);
            }
            v2 = v2 + 1;
            continue L57;
        }
        return;
    }

    private void loadRenames() {  // source line ~1206
        apps.renames.clear();
        v0 = prefs.getString("renames", "").split("\n");
        v1 = v0.length;
        v3 = 0;
      L14:
        if (v3 < v1) {
            v4 = v0[v3];
            v5 = v4.indexOf(61);
            if (v5 > 0) {
                v6 = apps.renames;
                v7 = v4.substring(0, v5);
                v6.put(v7, v4.substring(v5 + 1));
            }
            v3 = v3 + 1;
            continue L14;
        }
        return;
    }

    private void logEvent(String p1) {  // source line ~2559
        v0 = new SimpleDateFormat("EEE h:mm a", Locale.US);
        v1 = new Date();
        v0 = v0.format(v1);
        p1 = v0.toLowerCase(Locale.US) + "  " + p1;
        v0 = prefs.getString("netlog", "");
        v1 = new ArrayList;
        if (v0.isEmpty()) {
            v0 = new String[0];
        } else {
            v0 = v0.split("\n");
        }
        super(Arrays.asList(v0));
        v1.add(p1);
      L38:
        if (v1.size() > 40) {
            v1.remove(0);
            continue L38;
        }
        v6 = prefs.edit();
        v6.putString("netlog", String.join("\n", v1)).apply();
        return;
    }

    private void mapsSearch(String p1) {  // source line ~1548
        if (p1.isEmpty()) {
            print("usage: .maps <place or address>", Config.ORANGE);
            return;
        }
        v0 = new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=" + Uri.encode(p1)));
        v0.setPackage("com.google.android.apps.maps");
        if (v0.resolveActivity(getPackageManager()) == 0) {
            v0.setPackage(null);
        }
        start(v0, "maps");
        return;
    }

    private void maybeMorningWeather() {  // source line ~1924
        if (weatherLine == 0) {
            return;
        }
        v0 = Calendar.getInstance().get(11);
        if (v0 >= 9) {
            if (v0 < 12) {
                if (weatherText != 0) {
                    showWeatherLine();
                }
                if (weatherBusy == 0) {
                    if ((System.currentTimeMillis() - weatherAt) < 3600000L) {
                    } else {
                        weatherBusy = true;
                        v0 = λ lambda$maybeMorningWeather$33$com-homage-term-MainActivity(this);
                        Weather.fetch(this, v0);
                    }
                }
                return;
            }
        }
        weatherLine.setVisibility(8);
        return;
    }

    private static String mins(long p1) {  // source line ~1874
        p1 = p1 / 60000L;
        if (p1 >= 60L) {
            v4 = p1 / 60L;
            p1 = p1 % 60L;
            v0 = new StringBuilder().append(v4).append("h ");
        } else {
            v0 = new StringBuilder();
        }
        v0.append(p1);
        v0.append("m");
        return v0.toString();
    }

    private void musicCmd() {  // source line ~2658
        if (music.hasAccess()) {
            if (music.isPlaying()) {
                v0 = "playing. tap the music line to open the player, long-press to pause";
            } else {
                v0 = "nothing playing";
            }
            print(v0, Config.DIM);
        } else {
            print("the music line needs notification access (it only reads now-playing). opening settings", Config.ORANGE);
            v0 = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
            start(v0, "notification access settings");
        }
        return;
    }

    private boolean needUsageAccess() {  // source line ~1680
        if (Usage.hasAccess(this)) {
            return false;
        }
        print("needs usage access (read only, nothing leaves the phone). opening settings: allow term", Config.ORANGE);
        v0 = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
        start(v0, "usage access settings");
        return true;
    }

    private void neofetch() {  // source line ~1123
        v0 = {"  >_   ", "       ", "       ", "       ", "       ", "       ", "       ", "       ", "       "};
        v3 = {"admin@s25", ""};
        v4 = {"--------", ""};
        v5 = {"os", "Android " + Build.VERSION.RELEASE + " (sdk " + Build.VERSION.SDK_INT + ")"};
        v6 = {"device", Build.MANUFACTURER + " " + Build.MODEL};
        v7 = {"shell", "homage-term " + versionName()};
        v8 = {"uptime", duration(SystemClock.elapsedRealtime())};
        v9 = {"apps", String.valueOf(apps.all().size())};
        v10 = {"battery", batteryText()};
        v1 = ramText();
        v1 = {v3, v4, v5, v6, v7, v8, v9, v10, {"ram", v1 + "   storage " + storageText()}};
        v2 = 0;
        v3 = 0;
      L99:
        if (v3 < 9) {
            v4 = new SpannableStringBuilder();
            add(v4, v0[v3], Config.GREEN);
            if (v1[v3][1].isEmpty()) {
                v5 = v1[v3][0];
                if (v3 == 0) {
                    v6 = Config.GREEN;
                } else {
                    v6 = Config.DIM;
                }
                add(v4, v5, v6);
            } else {
                add(v4, String.format(Locale.US, "%-8s", {v1[v3][0]}), Config.VIOLET);
                add(v4, v1[v3][1], Config.FG);
            }
            append(v4);
            v3 = v3 + 1;
            continue L99;
        }
        v0 = new SpannableStringBuilder("       ");
        v1 = {Config.RED, Config.ORANGE, Config.YELLOW, Config.GREEN, Config.CYAN, Config.VIOLET, Config.FG};
      L149:
        if (v2 < 7) {
            add(v0, "██", v1[v2]);
            v2 = v2 + 1;
            continue L149;
        }
        append(v0);
        return;
    }

    private void netLog() {  // source line ~2568
        v0 = prefs.getString("netlog", "");
        if (v0.isEmpty()) {
            print("no connection events yet", Config.DIM);
            return;
        }
        v1 = new MainActivity.Table(this, {"time", "event"});
        v9 = v1.cap(0, 18);
        v0 = v0.split("\n");
        v1 = v0.length;
        v4 = 0;
      L27:
        if (v4 < v1) {
            v5 = v0[v4];
            v6 = v5.indexOf("  ");
            if (v6 > 0) {
                v7 = v5.substring(0, v6);
            } else {
                v7 = "";
            }
            if (v6 > 0) {
                v5 = v5.substring(v6);
            }
            v5 = v5.trim();
            v6 = Config.DIM;
            if (v5.contains("disconnected")) {
                v8 = Config.ORANGE;
            } else {
                if (v5.contains("connected")) {
                    v8 = Config.GREEN;
                } else {
                    v8 = Config.FG;
                }
            }
            v9.row({v6, v8}, {v7, v5});
            v4 = v4 + 1;
            continue L27;
        }
        v9.print();
        return;
    }

    private String networkText() {  // source line ~2837
        // try, on RuntimeException -> L43
        v2 = (ConnectivityManager) getSystemService("connectivity");
        if (v2 == 0) {
            return "net ?";
        }
        v1 = v2.getActiveNetwork();
        if (v1 == 0) {
            v2 = 0;
        } else {
            v2 = v2.getNetworkCapabilities(v1);
        }
        if (v2 == 0) {
            return "offline";
        }
        if (v2.hasTransport(1)) {
            return "wifi";
        }
        if (v2.hasTransport(0)) {
            return "mobile";
        }
        if (v2.hasTransport(4)) {
            return "vpn";
        }
        if (v2.hasTransport(3)) {
            return "eth";
        }
        return "net";
        // catch (RuntimeException):
      L43:
        return "net ?";
    }

    private void noteAdd(String p1) {  // source line ~1504
        if (p1.isEmpty()) {
            print("usage: .n buy zip ties", Config.ORANGE);
            return;
        }
        v0 = noteLines();
        v0.add("- " + p1);
        if (writeNote(v0) != 0) {
            p1 = "added to note: " + p1;
            v0 = Config.GREEN;
        } else {
            p1 = "could not write the note";
            v0 = Config.RED;
        }
        print(p1, v0);
        return;
    }

    private File noteFile() {  // source line ~1482
        v0 = new File(getFilesDir(), "note.txt");
        return v0;
    }

    private List noteLines() {  // source line ~1485
        v0 = new ArrayList();
        // try, on Exception -> L25
        v4 = noteFile();
        if (v4.exists()) {
            v1 = new String(Files.readAllBytes(v4.toPath()), StandardCharsets.UTF_8);
            v4 = v1.split("\n", -1);
            v1 = v4.length;
            v2 = 0;
          L20:
            if (v2 < v1) {
                v0.add(v4[v2]);
                v2 = v2 + 1;
                continue L20;
            }
        }
        // catch (Exception):
      L25:
        if (!v0.isEmpty()) {
            if (((String) v0.get(v0.size() - 1)).isEmpty()) {
                v0.remove(v0.size() - 1);
                continue L25;
            }
        }
        return v0;
    }

    private void onTyped(String p1) {  // source line ~681
        // try, on RuntimeException -> L277
        p1 = p1.trim();
        holdCursor();
        if (pomoOn() != 0) {
            suggestions.removeAllViews();
            if (!p1.equalsIgnoreCase("pomodoro")) {
                if (!p1.equalsIgnoreCase(".pomodoro")) goto L21;
            }
            v0 = λ $r8$lambda$DGY6HA8AVARedGg92q98aiDi1p0(this);
            ui.post(v0);
          L21:
            return;
        }
        if (pendingYes != 0) {
            p1 = p1.toLowerCase(Locale.ROOT);
            if (!p1.equals("y")) {
                if (p1.equals("yes")) {
                } else {
                    if (!p1.equals("n")) {
                        if (p1.equals("no")) {
                        } else {
                            suggestions.removeAllViews();
                            if (!p1.isEmpty()) {
                                v1 = λ lambda$onTyped$21();
                                addSuggestion("answer y or n", false, Config.DIM, v1);
                            }
                            return;
                        }
                    }
                    v0 = λ lambda$onTyped$20$com-homage-term-MainActivity(this);
                    ui.post(v0);
                    return;
                }
            }
            v0 = λ lambda$onTyped$19$com-homage-term-MainActivity(this);
            ui.post(v0);
            return;
        }
        suggestions.removeAllViews();
        if (p1.isEmpty()) {
            showRecent();
            return;
        }
        if (p1.startsWith(".")) {
            // try, on RuntimeException -> L277
            if (p1.contains(" ") == 0) {
                p1 = p1.toLowerCase(Locale.ROOT);
                v1 = new ArrayList();
                v4 = COMMANDS;
                v6 = v4.length;
                v7 = 0;
              L91:
                if (v7 < v6) {
                    v8 = v4[v7];
                    if (v8.startsWith(p1)) {
                        v1.add(v8);
                    }
                    v7 = v7 + 1;
                    continue L91;
                }
                v4 = aliases.keySet().iterator();
              L104:
                if (v4.hasNext()) {
                    v6 = (String) v4.next();
                    if (!("." + v6).startsWith(p1)) continue L104;
                    v1.add("." + v6);
                    continue L104;
                }
                if (v1.size() == 1) {
                    if (p1.length() >= 2) {
                        v0 = (String) v1.get(0);
                        if (Arrays.asList(DOT_NEEDS_ARGS).contains(v0)) {
                            if (!p1.equals(v0)) {
                                v1 = λ lambda$onTyped$22$com-homage-term-MainActivity(this, v0);
                                ui.post(v1);
                                goto L159;
                            }
                            v1 = λ lambda$onTyped$23$com-homage-term-MainActivity(this, v0);
                            addSuggestion(v0, false, Config.VIOLET, v1);
                        } else {
                            v1 = λ lambda$onTyped$24$com-homage-term-MainActivity(this, v0);
                            ui.post(v1);
                        }
                      L159:
                        return;
                    }
                }
                p1 = v1.iterator();
              L162:
                if (p1.hasNext()) {
                    v0 = (String) p1.next();
                    v4 = λ lambda$onTyped$25$com-homage-term-MainActivity(this, v0);
                    addSuggestion(v0, false, Config.VIOLET, v4);
                    continue L162;
                }
                if (v1.isEmpty()) {
                    v1 = λ lambda$onTyped$26();
                    addSuggestion("no such command", false, Config.DIM, v1);
                }
                return;
            }
        }
        v1 = p1.split("\\s+", 2)[0].toLowerCase(Locale.ROOT);
        v3 = p1.contains(" ");
        if (v3 != 0) {
            if (!v1.equals(".open")) {
                if (!v1.equals(".info")) {
                    if (!v1.equals(".uninstall")) goto L211;
                }
            }
            v1 = p1.substring(p1.indexOf(32) + 1);
        } else {
          L211:
            if (v3 != 0) {
                if (isCommand(v1)) {
                    return;
                }
            }
            v1 = p1;
        }
        v1 = apps.match(v1);
        v4 = v1.iterator();
        v6 = 0;
      L223:
        if (v4.hasNext()) {
            v7 = (Apps.App) v4.next();
            v9 = v6 + 1;
            if (v6 >= 8) {
            } else {
                v10 = λ lambda$onTyped$27$com-homage-term-MainActivity(this, v7);
                addSuggestion(v7.label, true, Config.YELLOW, v10);
                v6 = v9;
                continue L223;
            }
        }
        if (v1.size() > 8) {
            v4 = text(18f, Config.DIM);
            v4.setText("+" + (v1.size() - 8) + " more");
            suggestions.addView(v4, 0);
        }
        if (v1.size() == 1) {
            if (v3 == 0) {
                if (!p1.startsWith(".")) {
                    v1 = λ lambda$onTyped$28$com-homage-term-MainActivity(this, (Apps.App) v1.get(0));
                    ui.post(v1);
                    goto L280;
                    // catch (RuntimeException):
                  L277:
                    p1 = <caught>;
                    printError("suggest", p1);
                }
            }
        }
      L280:
        return;
    }

    private void openApp(String p1) {  // source line ~1029
        v0 = apps.find(p1);
        if (v0 == 0) {
            print("no app matches: " + p1, Config.RED);
        } else {
            launch(v0);
        }
        return;
    }

    private void openCamera() {  // source line ~954
        v1 = new Intent("android.media.action.STILL_IMAGE_CAMERA");
        // try, on ActivityNotFoundException -> L12, RuntimeException -> L9
        startActivity(v1.addFlags(0x10000000));
        goto L21;
        // catch (RuntimeException):
      L9:
        v1 = <caught>;
        printError("camera", v1);
        goto L21;
        // catch (ActivityNotFoundException):
      L12:
        v0 = apps.find("camera");
        if (v0 != 0) {
            launch(v0);
        } else {
            print("no camera app found", Config.RED);
        }
      L21:
        return;
    }

    private void openNav() {  // source line ~1172
        v0 = MediaListener.nav();
        if (v0 != 0) {
            if (sendPending(v0.open) != 0) {
                return;
            }
        }
        v0 = getPackageManager().getLaunchIntentForPackage("com.google.android.apps.maps");
        if (v0 != 0) {
            start(v0, "maps");
        }
        return;
    }

    private void openNote() {  // source line ~948
        v0 = new Intent(this, NoteActivity.class);
        start(v0, "note");
        overridePendingTransition(0x10a0002, 0x10a0001);
        return;
    }

    private void openTimer() {  // source line ~1914
        v0 = MediaListener.timer();
        if (v0 != 0) {
            if (sendPending(v0.open) != 0) {
                return;
            }
        }
        v0 = new Intent("android.intent.action.SHOW_TIMERS");
        start(v0, "clock");
        return;
    }

    private void openUrl(String p1, String p2, String p3) {  // source line ~1543
        if (p3.isEmpty()) {
            print("usage: .yt <search>", Config.ORANGE);
            return;
        }
        p3 = new Intent("android.intent.action.VIEW", Uri.parse(p1));
        start(p3, p2);
        return;
    }

    private static String pad(String p1, int p2) {  // source line ~1868
        v0 = new StringBuilder().append(p1);
      L2:
        if (v0.length() < p2) {
            v0.append(" ");
            continue L2;
        }
        return v0.toString();
    }

    private static int parseDuration(String p1) {  // source line ~1405
        p1 = p1.trim().toLowerCase(Locale.ROOT).replace(" ", "");
        v1 = -1;
        if (p1.isEmpty()) {
            return -1;
        }
        // try, on RuntimeException -> L88
        if (p1.matches("\\d+")) {
            return Integer.parseInt(p1) * 60;
        }
        v3 = 0;
        if (p1.matches("\\d+:\\d{1,2}")) {
            p1 = p1.split(":");
            v0 = Integer.parseInt(p1[0]) * 60;
            return v0 + Integer.parseInt(p1[1]);
        }
        v0 = Pattern.compile("(\\d+(?:\\.\\d+)?)([hms])").matcher(p1);
        v6 = 0;
      L47:
        if (v0.find()) {
            if (v0.start() != v3) {
                return -1;
            }
            v8 = Double.parseDouble(v0.group(1));
            if (v0.group(2).equals("h")) {
                v10 = 3600.0;
              L66:
                v8 = v8 * v10;
            } else {
                if (v0.group(2).equals("m")) {
                    v10 = 60.0;
                    continue L66;
                }
            }
            v6 = v6 + v8;
            v3 = v0.end();
            continue L47;
        }
        if (v3 == p1.length()) {
            if (v6 > 0.0) {
                v1 = (int) Math.round(v6);
            }
        }
        // catch (RuntimeException):
      L88:
        return v1;
    }

    private int pomoBreakMin() {  // source line ~2370
        if ((pomoRound % 4) == 0) {
            v0 = 15;
        } else {
            v0 = 5;
        }
        return v0;
    }

    private boolean pomoOn() {  // source line ~2351
        v1 = 1;
        if (pomoLoaded == 0) {
            v0 = prefs;
            if (v0 != 0) {
                pomoLoaded = true;
                pomoPhaseEnd = v0.getLong("pomo_end", 0L);
                pomoPhaseStart = prefs.getLong("pomo_start", 0L);
                pomoBreak = prefs.getBoolean("pomo_break", false);
                pomoRound = prefs.getInt("pomo_round", 1);
                pomoWorkMin = prefs.getInt("pomo_work", 25);
                pomoDone = prefs.getInt("pomo_done", 0);
                pomoStarted = prefs.getLong("pomo_started", 0L);
            }
        }
        if (pomoPhaseEnd > 0L) {
        } else {
            v1 = 0;
        }
        return v1;
    }

    private void pomoSave() {  // source line ~2365
        prefs.edit().putLong("pomo_end", pomoPhaseEnd).putLong("pomo_start", pomoPhaseStart).putBoolean("pomo_break", pomoBreak).putInt("pomo_round", pomoRound).putInt("pomo_work", pomoWorkMin).putInt("pomo_done", pomoDone).putLong("pomo_started", pomoStarted).apply();
        return;
    }

    private void pomodoroStart(String p1) {  // source line ~2375
        if (!p1.isEmpty()) {
            // try, on NumberFormatException -> L11
            p1 = Integer.parseInt(p1.replaceAll("[^0-9]", ""));
            goto L12;
            // catch (NumberFormatException):
          L11:
            p1 = -1;
          L12:
            if (p1 >= 1) {
                if (p1 <= 180) goto L20;
            }
            print("usage: .pomodoro [minutes 1-180]   (default 25)", Config.ORANGE);
            return;
        }
        p1 = 25;
      L20:
        v2 = System.currentTimeMillis();
        pomoWorkMin = p1;
        pomoRound = 1;
        pomoDone = 0;
        pomoBreak = false;
        pomoStarted = v2;
        pomoPhaseStart = v2;
        pomoPhaseEnd = v2 + (((long) p1) * 60000L);
        pomoLoaded = true;
        pomoSave();
        finishTyping();
        stopWeatherAnim();
        log.clear();
        suggestions.removeAllViews();
        hideKeyboard();
        ui.removeCallbacks(pomoTick);
        ui.post(pomoTick);
        return;
    }

    private void pomodoroStop() {  // source line ~2394
        if (pomoOn() == 0) {
            return;
        }
        v0 = ((long) (pomoDone * pomoWorkMin)) * 60000L;
        if (pomoBreak != 0) {
            v5 = 0;
        } else {
            v5 = Math.max(0L, System.currentTimeMillis() - pomoPhaseStart);
        }
        v0 = v0 + v5;
        pomoPhaseEnd = 0L;
        pomoSave();
        ui.removeCallbacks(pomoTick);
        setInput("");
        log.clear();
        output.setText("");
        v2 = new SpannableStringBuilder();
        add(v2, "[1]+  Done                    pomodoro", Config.GREEN);
        v2.append("\n");
        v3 = pomoDone;
        if (v3 == 1) {
            v4 = " round";
        } else {
            v4 = " rounds";
        }
        add(v2, "" + v3 + v4 + ", " + Math.round(((float) v0) / 60000f) + "m focused", Config.DIM);
        append(v2);
        return;
    }

    private void print(String p1, int p2) {  // source line ~2914
        v0 = new SpannableStringBuilder();
        add(v0, p1, p2);
        append(v0);
        return;
    }

    private void printError(String p1, Throwable p2) {  // source line ~2920
        v0 = p2.getClass().getSimpleName();
        if (p2.getMessage() == 0) {
            p2 = "";
        } else {
            p2 = ": " + p2.getMessage();
        }
        p1 = "error (" + p1 + "): " + v0 + p2;
        print(p1, Config.RED);
        return;
    }

    private void printWeather(Weather.Report p1) {  // source line ~2214
        v0 = new TextPaint(output.getPaint());
        v0 = v0.measureText("M");
        v1 = output.getWidth();
        v1 = v1 - output.getPaddingLeft();
        v1 = v1 - output.getPaddingRight();
        if (v1 <= 0) {
            v1 = getResources().getDisplayMetrics().widthPixels;
            v1 = v1 - (dp(12) * 2);
        }
        if (v0 > 0f) {
            v3 = (int) (((float) v1) / v0);
        } else {
            v3 = 40;
        }
        v3 = Math.max(0.45f, Math.min(1f, ((float) v3) / 80f));
        v0 = Math.max(24, ((int) (((float) v1) / (v0 * v3))) - 1);
        v4 = p1.code;
        v5 = p1.day;
        v0 = WeatherArt.scene(v4, v5, System.currentTimeMillis() / 600000L, v0);
        v4 = animOn();
        stopWeatherAnim();
        finishTyping();
        v5 = new MainActivity.WeatherSpan(v0, v3, v4);
        v0 = new SpannableStringBuilder("￼");
        v0.setSpan(v5, 0, 1, 33);
        append(v0, false);
        if (v4 != 0) {
            weatherSpan = v5;
            weatherAnimUntil = System.currentTimeMillis() + 60000L;
            ui.postDelayed(weatherTick, 16L);
        }
        v0 = new SpannableStringBuilder();
        add(v0, p1.condition, Config.GREEN);
        add(v0, "  " + p1.now, Config.ORANGE);
        add(v0, "  feels " + p1.feels, Config.FG);
        v0.append("\n");
        add(v0, "hi " + p1.hi + "  lo " + p1.lo, Config.FG);
        add(v0, "  rain " + p1.rain, Config.CYAN);
        add(v0, "  wind " + p1.wind, Config.FG);
        v0.append("\n");
        v5 = new Date();
        v3 = p1.sunset;
        v3 = "sunset " + v3 + "  as of " + hm(v5);
        add(v0, v3, Config.DIM);
        v3 = hour12(9);
        v2 = "  morning line " + v3 + "-" + hour12(12);
        add(v0, v2, Config.DIM);
        if (!p1.where.isEmpty()) {
            v0.append("\n");
            add(v0, "location ", Config.DIM);
            if (!p1.city.isEmpty()) {
                add(v0, p1.city + "  ", Config.FG);
            }
            v1 = Locale.US;
            v2 = p1.where;
            v3 = Float.valueOf(((float) p1.locMs) / 1000f);
            p1 = String.format(v1, "(%s, %.1fs)  forecast %.1fs", {v2, v3, Float.valueOf(((float) p1.netMs) / 1000f)});
            add(v0, p1, Config.DIM);
        }
        append(v0);
        return;
    }

    private CharSequence promptSpan() {  // source line ~574
        v2 = new SpannableStringBuilder();
        add(v2, "admin@s25", Config.GREEN);
        add(v2, ":", Config.FG);
        add(v2, "~", Config.VIOLET);
        add(v2, "$", Config.FG);
        return v2;
    }

    private void pushHistory(String p1) {  // source line ~3075
        if (!history.isEmpty()) {
            v0 = history;
            if (((String) v0.get(v0.size() - 1)).equals(p1)) {
                return;
            }
        }
        history.add(p1);
      L17:
        if (history.size() > 50) {
            history.remove(0);
            continue L17;
        }
        savePrefs();
        return;
    }

    private String ramText() {  // source line ~2821
        v5 = (ActivityManager) getSystemService("activity");
        if (v5 == 0) {
            return "?";
        }
        v0 = new ActivityManager.MemoryInfo();
        v5.getMemoryInfo(v0);
        v5 = gb(v0.totalMem - v0.availMem);
        return v5 + "/" + Math.round(((double) v0.totalMem) / 1073741824.0) + "G";
    }

    private void recallHistory() {  // source line ~814
        if (history.isEmpty()) {
            return;
        }
        v0 = historyCursor;
        if (v0 < 0) {
            v0 = history.size() - 1;
        } else {
            v0 = Math.max(0, v0 - 1);
        }
        historyCursor = v0;
        setInput((String) history.get(v0));
        return;
    }

    private void refreshClock() {  // source line ~2713
        // try, on RuntimeException -> L43
        v1 = new SpannableStringBuilder();
        v2 = new Date();
        v3 = new SimpleDateFormat("h:mm:ss", Locale.US);
        add(v1, v3.format(v2), Config.CLOCK);
        v3 = new SimpleDateFormat(" a", Locale.US);
        add(v1, v3.format(v2).toLowerCase(Locale.US), Config.DATE);
        v3 = new SimpleDateFormat("EEE dd", Locale.US);
        v2 = v3.format(v2);
        v0 = " " + v2.toLowerCase(Locale.US);
        add(v1, v0, Config.DATE);
        headerLeft.setText(v1);
        goto L46;
        // catch (RuntimeException):
      L43:
        headerLeft.setText("--:--:--");
      L46:
        return;
    }

    private void refreshHeader() {  // source line ~2727
        // try, on RuntimeException -> L11
        v0 = new SpannableStringBuilder();
        if (carOn != 0) {
            add(v0, "car  ", Config.GREEN);
        }
        appendBattery(v0);
        headerRight.setText(v0);
        goto L14;
        // catch (RuntimeException):
      L11:
        headerRight.setText("status unavailable");
      L14:
        return;
    }

    private void refreshNav() {  // source line ~1159
        if (navLine == 0) {
            return;
        }
        v0 = MediaListener.nav();
        if (v0 == 0) {
            navLine.setVisibility(8);
            return;
        }
        v1 = new SpannableStringBuilder();
        add(v1, "→ ", Config.GREEN);
        if (v0.title.isEmpty()) {
            v2 = v0.text;
        } else {
            v2 = v0.title;
        }
        add(v1, v2, Config.FG);
        if (v0.title.isEmpty()) {
            v0 = v0.sub;
        } else {
            v2 = v0.text;
            if (v0.sub.isEmpty()) {
                v0 = "";
            } else {
                v0 = "  " + v0.sub;
            }
            v0 = ("" + v2 + v0).trim();
        }
        if (!v0.isEmpty()) {
            v1.append("\n");
            add(v1, "" + v0, Config.DIM);
        }
        navLine.setText(v1);
        navLine.setVisibility(0);
        return;
    }

    private void refreshTimer() {  // source line ~1889
        if (timerLine == 0) {
            return;
        }
        v0 = MediaListener.timer();
        if (v0 == 0) {
            timerLine.setVisibility(8);
            return;
        }
        v1 = new SpannableStringBuilder();
        if (v0.stopwatch != 0) {
            v2 = "stopwatch ";
        } else {
            v2 = "timer ";
        }
        add(v1, v2, Config.DIM);
        if (v0.chronometer != 0) {
            if (v0.countDown != 0) {
                v2 = v0.when;
                v4 = System.currentTimeMillis();
            } else {
                v2 = System.currentTimeMillis();
                v4 = v0.when;
            }
            v2 = clockText(Math.max(0L, v2 - v4));
        } else {
            if (v0.text.isEmpty()) {
                v2 = v0.title;
            } else {
                v2 = v0.text;
            }
        }
        add(v1, v2, Config.ORANGE);
        if (v0.chronometer != 0) {
            if (!v0.title.isEmpty()) {
                if (!v0.title.matches(".*\\d+:\\d+.*")) {
                    add(v1, "  " + v0.title.toLowerCase(Locale.US), Config.DIM);
                }
            }
        }
        timerLine.setText(v1);
        v0 = timerLine;
        if (carOn != 0) {
            v1 = 26f;
        } else {
            v1 = 20f;
        }
        v0.setTextSize(2, v1);
        timerLine.setVisibility(0);
        return;
    }

    private void rename(String p1) {  // source line ~1181
        if (p1.isEmpty()) {
            if (apps.renames.isEmpty()) {
                print("no renamed apps. usage: .rename <app> = <name>", Config.DIM);
                return;
            }
            p1 = apps.renames.entrySet().iterator();
          L18:
            if (p1.hasNext()) {
                v0 = (Map.Entry) p1.next();
                v1 = new SpannableStringBuilder();
                add(v1, "" + ((String) v0.getValue()), Config.YELLOW);
                v2 = apps.original;
                v2 = (String) v2.get(v0.getKey());
                if (v2 == 0) {
                    v2 = (String) v0.getKey();
                }
                v0 = "  (" + v2 + ")";
                add(v1, v0, Config.DIM);
                append(v1);
                continue L18;
            }
            return;
        }
        v0 = p1.indexOf(61);
        if (v0 < 0) {
            print("usage: .rename <app> = <name>   (.rename <app> = resets it)", Config.ORANGE);
            return;
        }
        v1 = p1.substring(0, v0).trim();
        p1 = p1.substring(v0 + 1).trim();
        v0 = apps.find(v1);
        if (v0 == 0) {
            print("no app matches: " + v1, Config.RED);
            return;
        }
        v1 = v0.component.flattenToString();
        if (p1.isEmpty()) {
            apps.renames.remove(v1);
        } else {
            apps.renames.put(v1, p1);
        }
        saveRenames();
        apps.reload(this);
        v1 = (String) apps.original.get(v1);
        if (p1.isEmpty()) {
            p1 = v0.label + " -> " + v1 + " (reset)";
        } else {
            p1 = v0.label + " -> " + p1;
        }
        print(p1, Config.GREEN);
        return;
    }

    private void renderPomodoro() {  // source line ~2436
        if (pomoOn() != 0) {
            if (output == 0) {
            } else {
                v1 = System.currentTimeMillis();
                v3 = (Math.max(0L, pomoPhaseEnd - v1) + 999L) / 1000L;
                v9 = Locale.US;
                v10 = Long.valueOf(Math.min(99L, v3 / 60L));
                v3 = String.format(v9, "%02d:%02d", {v10, Long.valueOf(v3 % 60L)});
                if (pomoBreak != 0) {
                    v4 = Config.CYAN;
                } else {
                    v4 = Config.GREEN;
                }
                v7 = (v1 / 1000L) % 2L;
                if (v7 != 0L) {
                    if (animOn() == 0) {
                        goto L51;
                    }
                    v9 = 0;
                } else {
                  L51:
                    v9 = 1;
                }
                v12 = output.getPaint().measureText("M");
                v13 = output.getWidth();
                v13 = v13 - output.getPaddingLeft();
                v13 = v13 - output.getPaddingRight();
                v15 = cmp(v12, 0f);
                if (v15 > 0) {
                    if (v13 <= 0) goto L78;
                    v14 = ((int) (((float) v13) / v12)) - 1;
                } else {
                  L78:
                    v14 = 32;
                }
                v6 = Math.max(24, v14);
                v14 = new SpannableStringBuilder();
                v14.append(promptSpan());
                v5 = "focus ";
                if (pomoBreak != 0) {
                    v19 = v7;
                    v7 = "break " + pomoBreakMin();
                } else {
                    v19 = v7;
                    v7 = "focus " + pomoWorkMin;
                }
                add(v14, " pomodoro --" + v7 + "m", Config.FG);
                v14.append("\n");
                v10 = pomoRound;
                v11 = pomoBreak;
                if (v11 != 0) {
                    v5 = "sleep ";
                }
                if (v11 != 0) {
                    v11 = pomoBreakMin();
                } else {
                    v11 = pomoWorkMin;
                }
                v21 = v6;
                add(v14, "[" + v10 + "] " + v5 + v11 + "m", Config.DIM);
                v14.append("\n\n");
                if (v15 > 0) {
                    v7 = (int) (((float) v13) / v12);
                } else {
                    v7 = 40;
                }
                v8 = 1f;
                v7 = Math.max(0.45f, Math.min(1f, ((float) v7) / 80f));
                if (v13 > 0) {
                    v10 = ((int) (((float) v13) / (v12 * v7))) - 1;
                } else {
                    v10 = 60;
                }
                v10 = Math.max(24, v10);
                if (animOn() != 0) {
                    v11 = ((float) (v1 % 600000L)) / 1000f;
                } else {
                    v11 = 0;
                }
                v3 = WeatherArt.clock(v3, v10, v4, v11, v9);
                v9 = v14.length();
                v14.append("￼");
                v10 = new MainActivity.WeatherSpan(v3, v7, false);
                v14.setSpan(v10, v9, v9 + 1, 33);
                v14.append("\n\n");
                v12 = pomoPhaseStart;
                v9 = pomoPhaseEnd - v12;
                if (v9 <= 0L) {
                } else {
                    v8 = Math.min(1f, ((float) (v1 - v12)) / ((float) v9));
                }
                if (pomoBreak != 0) {
                    v3 = "break";
                } else {
                    v3 = "focus";
                }
                v9 = Locale.US;
                v9 = String.format(v9, "%.1f%%", {Float.valueOf(100f * v8)});
                v10 = (v21 - v3.length()) - 2;
                v10 = Math.max(8, v10 - v9.length());
                v8 = Math.round(v8 * ((float) v10));
                add(v14, v3, Config.CYAN);
                add(v14, "[", Config.FG);
                v6 = 0;
                v3 = new StringBuilder();
              L243:
                if (v6 < v10) {
                    if (v6 < v8) {
                        v12 = 124;
                    } else {
                        v12 = 32;
                    }
                    v3.append(v12);
                    v6 = v6 + 1;
                    continue L243;
                }
                add(v14, v3.toString(), v4);
                add(v14, v9, Config.DIM);
                add(v14, "]", Config.FG);
                v14.append("\n");
                add(v14, "rounds", Config.CYAN);
                add(v14, ": ", Config.FG);
                v3 = (pomoRound - 1) % 4;
                v10 = 0;
              L273:
                if (v10 < 4) {
                    if (v10 >= v3) {
                        if (v10 == v3) {
                            if (pomoBreak != 0) {
                                goto L281;
                            }
                        }
                        v12 = 0;
                    } else {
                      L281:
                        v12 = 1;
                    }
                    if (v10 == v3) {
                        if (pomoBreak != 0) goto L287;
                        v13 = 1;
                    } else {
                      L287:
                        v13 = 0;
                    }
                    if (v12 != 0) {
                        v15 = "● ";
                    } else {
                        v15 = "○ ";
                        if (v13 != 0) {
                            if (animOn() != 0) {
                                if (v19 != 1L) goto L300;
                            } else {
                              L300:
                                v15 = "◉ ";
                            }
                        }
                    }
                    if (v12 != 0) {
                        v12 = v4;
                    } else {
                        if (v13 != 0) {
                            v12 = Config.YELLOW;
                        } else {
                            v12 = Config.DIM;
                        }
                    }
                    add(v14, v15, v12);
                    v10 = v10 + 1;
                    continue L273;
                }
                add(v14, " " + pomoDone + " done", Config.DIM);
                v14.append("\n");
                add(v14, "next", Config.CYAN);
                add(v14, ": ", Config.FG);
                if (pomoBreak != 0) {
                    v3 = new Date(pomoPhaseEnd);
                    v3 = "focus at " + hm(v3);
                } else {
                    v6 = new Date(pomoPhaseEnd);
                    v3 = pomoBreakMin();
                    v3 = v3 + "m break at " + hm(v6);
                }
                add(v14, v3, Config.FG);
                v14.append("\n\n");
                if (pomoBreak != 0) {
                    v3 = "0:focus  1:break*";
                } else {
                    v3 = "0:focus* 1:break ";
                }
                v5 = new Date(v1);
                v3 = "[pomo] ".concat(v3);
                v5 = hm(v5) + " ";
                v6 = new StringBuilder().append(v3);
              L381:
                v3 = v6.length();
                v8 = v21;
                if ((v3 + v5.length()) < v8) {
                    v6.append(" ");
                    v21 = v8;
                    continue L381;
                }
                v6.append(v5);
                v3 = v14.length();
                v5 = v6.toString();
                add(v14, v5, Config.BG);
                v5 = new BackgroundColorSpan(v4);
                v14.setSpan(v5, v3, v14.length(), 33);
                v14.append("\n");
                if ((v1 - pomoNudge) < 2500L) {
                    add(v14, "-bash: locked (pomodoro to quit)", Config.RED);
                } else {
                    add(v14, "type pomodoro to quit", Config.DIM);
                }
                log.clear();
                log.append(v14);
                output.setText(log);
                scrollToBottom();
            }
        }
        return;
    }

    private void reportLastCrash() {  // source line ~3098
        v0 = new File(getFilesDir(), "crash.log");
        if (v0.exists()) {
            v1 = prefs.getLong("crashSeen", 0L);
            if (v1 != v0.lastModified()) {
                print("the last session crashed. run 'crashlog' for details", Config.ORANGE);
                v7 = prefs.edit();
                v7.putLong("crashSeen", v0.lastModified()).apply();
            }
        }
        return;
    }

    private void requestHome() {  // source line ~2681
        // try, on RuntimeException -> L21
        v1 = (RoleManager) getSystemService("role");
        if (v1 != 0) {
            if (v1.isRoleAvailable("android.app.role.HOME")) {
                if (v1.isRoleHeld("android.app.role.HOME")) {
                    print("term is already the home app", Config.GREEN);
                    return;
                }
                startActivityForResult(v1.createRequestRoleIntent("android.app.role.HOME"), 1);
                return;
            }
        }
        // catch (RuntimeException):
      L21:
        v0 = new Intent("android.settings.HOME_SETTINGS");
        start(v0, "home app settings");
        return;
    }

    private void resetInputOnly() {  // source line ~979
        setInput("");
        suggestions.removeAllViews();
        historyCursor = -1;
        return;
    }

    private void resetPrompt() {  // source line ~663
        scrollToBottom();
        setInput("");
        historyCursor = -1;
        hideKeyboard();
        showRecent();
        return;
    }

    private void runLine(String p1) {  // source line ~0
        if (pomoOn() != 0) {
            pomoNudge = System.currentTimeMillis();
            renderPomodoro();
            return;
        }
        v5 = 2;
        // try, on RuntimeException -> L512
        v6 = p1.split("\\s+", 2);
        v8 = v6[0].toLowerCase(Locale.ROOT);
        if (v6.length > 1) {
            // try, on RuntimeException -> L512
            v6 = v6[1].trim();
        } else {
            v6 = "";
        }
        if (!v8.startsWith(".")) {
            v0 = apps.find(p1);
            if (v0 != 0) {
                launch(v0);
            } else {
                print("no app matches: " + p1 + "   (commands start with a dot, e.g. .help)", Config.RED);
            }
            return;
        }
        v4 = v8.substring(1);
        v9 = (String) aliases.get(v4);
        if (v9 != 0) {
            if (v9.startsWith(".")) {
            } else {
                if (isCommand("." + v9.split("\\s+", 2)[0].toLowerCase(Locale.ROOT)) != 0) {
                    v9 = "." + v9;
                }
            }
            if (v6.isEmpty()) {
            } else {
                v9 = v9 + " " + v6;
            }
            runLine(v9);
            return;
        }
        switch (v4.hashCode()) { case -1407250528: goto L366; case -1367751899: goto L360; case -1048921977: goto L354; case -934641255: goto L348; case -934594754: goto L342; case -906336856: goto L336; case -877205489: goto L330; case -625596190: goto L324; case -602535288: goto L319; case -416416455: goto L313; case -331239923: goto L307; case -294142121: goto L301; case 110: goto L295; case 3367: goto L289; case 3463: goto L283; case 3867: goto L277; case 98260: goto L271; case 99610: goto L265; case 3045973: goto L259; case 3076014: goto L253; case 3107365: goto L247; case 3148879: goto L241; case 3198785: goto L235; case 3208415: goto L229; case 3237038: goto L223; case 3344023: goto L217; case 3387378: goto L211; case 3417674: goto L205; case 3565638: goto L199; case 92902992: goto L193; case 94416770: goto L187; case 94746189: goto L181; case 95768354: goto L175; case 97513456: goto L169; case 104263205: goto L163; case 110327241: goto L157; case 110364485: goto L151; case 581100393: goto L145; case 926934164: goto L139; case 950394699: goto L133; case 1154325538: goto L127; case 1223440372: goto L121; case 1434631203: goto L115; case 1474694658: goto L109; case 1550783935: goto L103; case 1722174013: goto L97; }
        goto L372;
      L97:
        if (v4.equals("crashlog")) {
            v5 = 18;
            goto L373;
          L103:
            if (!v4.equals("running")) goto L372;
            v5 = 28;
            goto L373;
          L109:
            if (!v4.equals("wallpaper")) goto L372;
            v5 = 25;
            goto L373;
          L115:
            if (!v4.equals("settings")) goto L372;
            v5 = 6;
            goto L373;
          L121:
            if (!v4.equals("weather")) goto L372;
            v5 = 24;
            goto L373;
          L127:
            if (!v4.equals("neofetch")) goto L372;
            v5 = 14;
            goto L373;
          L133:
            if (!v4.equals("command")) goto L372;
            v5 = 1;
            goto L373;
          L139:
            if (!v4.equals("history")) goto L372;
            v5 = 12;
            goto L373;
          L145:
            if (!v4.equals("pomodoro")) goto L372;
            v5 = 37;
            goto L373;
          L151:
            if (!v4.equals("timer")) goto L372;
            v5 = 36;
            goto L373;
          L157:
            if (!v4.equals("theme")) goto L372;
            v5 = 30;
            goto L373;
          L163:
            if (!v4.equals("music")) goto L372;
            v5 = 19;
            goto L373;
          L169:
            if (!v4.equals("flash")) goto L372;
            v5 = 34;
            goto L373;
          L175:
            if (!v4.equals("donut")) goto L372;
            v5 = 32;
            goto L373;
          L181:
            if (!v4.equals("clear")) goto L372;
            v5 = 13;
            goto L373;
          L187:
            if (!v4.equals("cache")) goto L372;
            v5 = 27;
            goto L373;
          L193:
            if (!v4.equals("alias")) goto L372;
            v5 = 10;
            goto L373;
          L199:
            if (!v4.equals("todo")) goto L372;
            v5 = 40;
            goto L373;
          L205:
            if (!v4.equals("open")) goto L372;
            v5 = 4;
            goto L373;
          L211:
            if (!v4.equals("note")) goto L372;
            v5 = 20;
            goto L373;
          L217:
            if (!v4.equals("maps")) goto L372;
            v5 = 42;
            goto L373;
          L223:
            if (!v4.equals("info")) goto L372;
            v5 = 7;
            goto L373;
          L229:
            if (!v4.equals("home")) goto L372;
            v5 = 9;
            goto L373;
          L235:
            if (!v4.equals("help")) goto L372;
            v5 = 0;
            goto L373;
          L241:
            if (!v4.equals("font")) goto L372;
            v5 = 31;
            goto L373;
          L247:
            if (!v4.equals("echo")) goto L372;
            v5 = 16;
            goto L373;
          L253:
            if (!v4.equals("date")) goto L372;
            v5 = 17;
            goto L373;
          L259:
            if (!v4.equals("calc")) goto L372;
            v5 = 38;
            goto L373;
          L265:
            if (!v4.equals("dnd")) goto L372;
            v5 = 35;
            goto L373;
          L271:
            if (!v4.equals("car")) goto L372;
            v5 = 22;
            goto L373;
          L277:
            if (!v4.equals("yt")) goto L372;
            v5 = 41;
            goto L373;
          L283:
            if (!v4.equals("ls")) goto L372;
            v5 = 3;
            goto L373;
          L289:
            if (!v4.equals("ip")) goto L372;
            v5 = 43;
            goto L373;
          L295:
            if (!v4.equals("n")) goto L372;
            v5 = 39;
            goto L373;
          L301:
            if (!v4.equals("unalias")) goto L372;
            v5 = 11;
            goto L373;
          L307:
            if (!v4.equals("battery")) goto L372;
            v5 = 23;
            goto L373;
          L313:
            if (!v4.equals("screentime")) goto L372;
            v5 = 29;
            goto L373;
          L319:
            if (!v4.equals("commands")) goto L372;
            goto L373;
          L324:
            if (!v4.equals("uninstall")) goto L372;
            v5 = 8;
            goto L373;
          L330:
            if (!v4.equals("termux")) goto L372;
            v5 = 33;
            goto L373;
          L336:
            if (!v4.equals("search")) goto L372;
            v5 = 5;
            goto L373;
          L342:
            if (!v4.equals("rename")) goto L372;
            v5 = 26;
            goto L373;
          L348:
            if (!v4.equals("reload")) goto L372;
            v5 = 15;
            goto L373;
          L354:
            if (!v4.equals("netlog")) goto L372;
            v5 = 44;
            goto L373;
          L360:
            if (!v4.equals("camera")) goto L372;
            v5 = 21;
            goto L373;
          L366:
            if (!v4.equals("launcher")) goto L372;
            v5 = 45;
        } else {
          L372:
            v5 = -1;
        }
      L373:
        switch (v5) { case 0,1,2: goto L501; case 3: goto L499; case 4: goto L497; case 5: goto L495; case 6: goto L493; case 7: goto L491; case 8: goto L489; case 9: goto L487; case 10: goto L485; case 11: goto L483; case 12: goto L481; case 13: goto L473; case 14: goto L471; case 15: goto L454; case 16: goto L451; case 17: goto L440; case 18: goto L438; case 19: goto L436; case 20: goto L434; case 21: goto L432; case 22: goto L430; case 23: goto L428; case 24: goto L426; case 25: goto L424; case 26: goto L422; case 27: goto L420; case 28: goto L418; case 29: goto L416; case 30: goto L414; case 31: goto L412; case 32: goto L410; case 33: goto L408; case 34: goto L406; case 35: goto L404; case 36: goto L402; case 37: goto L400; case 38: goto L398; case 39: goto L396; case 40: goto L394; case 41: goto L384; case 42: goto L382; case 43: goto L380; case 44: goto L378; case 45: goto L376; }
        v0 = new StringBuilder;
        goto L503;
      L376:
        launcherInfo();
        goto L514;
      L378:
        netLog();
        goto L514;
      L380:
        ipInfo();
        goto L514;
      L382:
        mapsSearch(v6);
        goto L514;
      L384:
        openUrl("https://www.youtube.com/results?search_query=" + Uri.encode(v6), "youtube", v6);
        goto L514;
      L394:
        todo();
        goto L514;
      L396:
        noteAdd(v6);
        goto L514;
      L398:
        calc(v6);
        goto L514;
      L400:
        pomodoroStart(v6);
        goto L514;
      L402:
        timerCmd(v6);
        goto L514;
      L404:
        dnd();
        goto L514;
      L406:
        flash();
        goto L514;
      L408:
        termux(v6);
        goto L514;
      L410:
        donut();
        goto L514;
      L412:
        font(v6);
        goto L514;
      L414:
        theme(v6);
        goto L514;
      L416:
        screenTime();
        goto L514;
      L418:
        runningReport();
        goto L514;
      L420:
        clearCache();
        goto L514;
      L422:
        rename(v6);
        goto L514;
      L424:
        wallpaper();
        goto L514;
      L426:
        weatherReport();
        goto L514;
      L428:
        batteryCmd();
        goto L514;
      L430:
        carCmd(v6);
        goto L514;
      L432:
        openCamera();
        goto L514;
      L434:
        openNote();
        goto L514;
      L436:
        musicCmd();
        goto L514;
      L438:
        crashLog();
        goto L514;
      L440:
        v0 = new SimpleDateFormat("EEE dd MMM yyyy h:mm:ss a zzz", Locale.US);
        v1 = new Date();
        v0 = v0.format(v1);
        print(v0, Config.FG);
        goto L514;
      L451:
        print(v6, Config.FG);
        goto L514;
      L454:
        apps.reload(this);
        print(apps.all().size() + " apps", Config.ORANGE);
        goto L514;
      L471:
        neofetch();
        goto L514;
      L473:
        finishTyping();
        stopWeatherAnim();
        stopDonut();
        log.clear();
        output.setText("");
        goto L514;
      L481:
        showHistory();
        goto L514;
      L483:
        unalias(v6);
        goto L514;
      L485:
        alias(v6);
        goto L514;
      L487:
        requestHome();
        goto L514;
      L489:
        uninstall(v6);
        goto L514;
      L491:
        appInfo(v6);
        goto L514;
      L493:
        settings(v6);
        goto L514;
      L495:
        search(v6);
        goto L514;
      L497:
        openApp(v6);
        goto L514;
      L499:
        listApps();
        goto L514;
      L501:
        help();
        goto L514;
      L503:
        super("command not found: ");
        v0.append(v8);
        v0.append("   (.help lists them)");
        print(v0.toString(), Config.RED);
        goto L514;
        // catch (RuntimeException):
      L512:
        v0 = <caught>;
        printError(p1, v0);
      L514:
        return;
    }

    private int runningCount() {  // source line ~1674
        if (!Usage.hasAccess(this)) {
            return -1;
        }
        // try, on RuntimeException -> L16
        v0 = launchablePackages();
        v2 = MediaListener.ongoingPackages();
        return Usage.running(this, v0, v2, getPackageName()).size();
        // catch (RuntimeException):
      L16:
        return -1;
    }

    private void runningReport() {  // source line ~1687
        if (needUsageAccess() != 0) {
            return;
        }
        v0 = launchablePackages();
        v1 = MediaListener.ongoingPackages();
        v0 = Usage.running(this, v0, v1, getPackageName());
        print(v0.size() + " running now", Config.GREEN);
        v1 = new MainActivity.Table(this, {"app", "state", "today", "last used"});
        v1 = v1.right({2}).cap(0, 16).cap(1, 10);
        v0 = v0.iterator();
      L46:
        if (v0.hasNext()) {
            v4 = (Usage.Running) v0.next();
            v5 = labelFor(v4.pkg);
            if (v5.length() > 16) {
                v5 = v5.substring(0, 15) + "…";
            }
            if ("on screen".equals(v4.state)) {
                v6 = "screen";
            } else {
                if (v4.service != 0) {
                    v6 = "service";
                } else {
                    v6 = "memory";
                }
            }
            if ("on screen".equals(v4.state)) {
                v7 = Config.GREEN;
            } else {
                if (v4.service != 0) {
                    v7 = Config.CYAN;
                } else {
                    v7 = Config.FG;
                }
            }
            v8 = v4.pkg;
            v7 = {Config.YELLOW, v7, Config.FG, Config.DIM};
            v10 = λ lambda$runningReport$32$com-homage-term-MainActivity(this, labelFor(v4.pkg), v8);
            v8 = mins(v4.todayMs);
            if (v4.lastUsed > 0L) {
                v4 = ago(v4.lastUsed);
            } else {
                v4 = "-";
            }
            v1.row(v7, v10, {v5, v6, v8, v4});
            continue L46;
        }
        v1.print();
        print("tap an app to close it", Config.DIM);
        print("screen = open now, service = playing/navigating/syncing, memory = used in the last 30 min", Config.DIM);
        return;
    }

    private void savePrefs() {  // source line ~3069
        v1 = aliases.entrySet().iterator();
        v0 = new StringBuilder();
      L7:
        if (v1.hasNext()) {
            v2 = (Map.Entry) v1.next();
            v0.append((String) v2.getKey());
            v0.append("=");
            v0.append((String) v2.getValue());
            v0.append("\n");
            continue L7;
        }
        v1 = prefs.edit();
        v0 = v1.putString("aliases", v0.toString());
        v0.putString("history", String.join("\n", history)).apply();
        return;
    }

    private void saveRenames() {  // source line ~1214
        v1 = apps.renames.entrySet().iterator();
        v0 = new StringBuilder();
      L8:
        if (v1.hasNext()) {
            v2 = (Map.Entry) v1.next();
            v0.append((String) v2.getKey());
            v0.append("=");
            v0.append((String) v2.getValue());
            v0.append("\n");
            continue L8;
        }
        v4 = prefs.edit();
        v4.putString("renames", v0.toString()).apply();
        return;
    }

    private int screenCols() {  // source line ~1761
        v0 = output.getPaint().measureText("M");
        v1 = output.getWidth();
        v1 = v1 - output.getPaddingLeft();
        v1 = v1 - output.getPaddingRight();
        if (v1 <= 0) {
            v1 = getResources().getDisplayMetrics().widthPixels;
            v1 = v1 - (dp(12) * 2);
        }
        if (v0 > 0f) {
            v3 = Math.max(20, (int) (((float) v1) / v0));
        } else {
            v3 = 40;
        }
        return v3;
    }

    private void screenTime() {  // source line ~1706
        if (needUsageAccess() != 0) {
            return;
        }
        v7 = System.currentTimeMillis();
        v1 = Usage.midnight(0);
        v10 = Usage.day(this, v1, v7, getPackageName());
        v1 = Usage.midnight(1);
        v0 = Usage.day(this, v1, v7 - 86400000L, getPackageName());
        v1 = new SpannableStringBuilder();
        add(v1, "screen time today  ", Config.DIM);
        add(v1, mins(v10.totalMs), Config.GREEN);
        v2 = v10.totalMs - v0.totalMs;
        if (v0.totalMs > 0L) {
            v0 = cmp(v2, 0L);
            if (v0 >= 0) {
                v4 = "+";
            } else {
                v4 = "-";
            }
            v2 = "  (" + v4 + mins(Math.abs(v2)) + " vs yesterday by now)";
            if (v0 > 0) {
                v0 = Config.ORANGE;
            } else {
                v0 = Config.GREEN;
            }
            add(v1, v2, v0);
        }
        append(v1);
        v0 = new SpannableStringBuilder();
        add(v0, "unlocks ", Config.DIM);
        add(v0, String.valueOf(v10.unlocks), Config.ORANGE);
        add(v0, "  app opens ", Config.DIM);
        add(v0, String.valueOf(v10.opens), Config.ORANGE);
        if (v10.firstUse > 0L) {
            add(v0, "  first unlock ", Config.DIM);
            v1 = new Date(v10.firstUse);
            add(v0, hm(v1), Config.FG);
        }
        append(v0);
        v0 = v10.hourMs;
        v1 = v0.length;
        v13 = 1;
        v4 = 0;
      L104:
        if (v4 < v1) {
            v13 = Math.max(v13, v0[v4]);
            v4 = v4 + 1;
            continue L104;
        }
        v0 = Calendar.getInstance().get(11);
        v1 = new SpannableStringBuilder();
        add(v1, "", Config.DIM);
        v4 = 0;
      L122:
        if (v4 < 24) {
            if (v4 > v0) {
                add(v1, "·", Config.DIM);
            } else {
                v7 = v10.hourMs[v4];
                if (v7 == 0L) {
                    v7 = " ";
                } else {
                    v7 = String.valueOf("▁▂▃▄▅▆▇█".charAt((int) Math.min(7L, (v7 * 8L) / (v13 + 1L))));
                }
                if (v4 == v0) {
                    v8 = Config.GREEN;
                } else {
                    v8 = Config.CYAN;
                }
                add(v1, v7, v8);
            }
            v4 = v4 + 1;
            continue L122;
        }
        append(v1);
        print("0     6     12    18   23", Config.DIM);
        if (v10.top.isEmpty()) {
            v7 = 1;
        } else {
            v7 = Long.parseLong(((String[]) v10.top.get(0))[1]);
        }
        v0 = new MainActivity.Table(this, {"app", "time", "opens", "usage"});
        v0 = v0.right({1, 2}).cap(0, 14);
        v11 = v10.top.iterator();
        v12 = 0;
      L196:
        if (v11.hasNext()) {
            v13 = (String[]) v11.next();
            v14 = v12 + 1;
            if (v12 >= 10) {
            } else {
                v15 = Long.parseLong(v13[1]);
                v12 = labelFor(v13[0]);
                if (v12.length() > 14) {
                    v12 = v12.substring(0, 13) + "…";
                }
                v21 = v10;
                v9 = (int) Math.max(1L, (12L * v15) / Math.max(1L, v7));
                v1 = 0;
                v10 = new StringBuilder();
              L238:
                if (v1 < v9) {
                    v10.append("━");
                    v1 = v1 + 1;
                    continue L238;
                }
                v1 = {Config.YELLOW, Config.FG, Config.DIM, Config.CYAN};
                v2 = mins(v15);
                v3 = v13[2];
                v0.row(v1, {v12, v2, v3, v10.toString()});
                v12 = v14;
                v10 = v21;
                continue L196;
            }
        }
        v1 = v10;
        if (!v1.top.isEmpty()) {
            v0.print();
        }
        if (v1.top.isEmpty()) {
            print("nothing yet today", Config.DIM);
        }
        return;
    }

    private void scrollToBottom() {  // source line ~3039
        v0 = scroll;
        if (v0 == 0) {
            return;
        }
        v1 = λ lambda$scrollToBottom$36$com-homage-term-MainActivity(this);
        v0.post(v1);
        return;
    }

    private void search(String p1) {  // source line ~1052
        if (p1.isEmpty()) {
            print("usage: .search <text>", Config.ORANGE);
            return;
        }
        v0 = new Intent("android.intent.action.VIEW", Uri.parse("https://duckduckgo.com/?q=" + Uri.encode(p1)));
        start(v0, "browser");
        return;
    }

    private boolean sendPending(PendingIntent p1) {  // source line ~2637
        if (p1 == 0) {
            return false;
        }
        // try, on Exception -> L23
        if (Build.VERSION.SDK_INT >= 34) {
            v1 = ActivityOptions.makeBasic();
            v1.setPendingIntentBackgroundActivityStartMode(1);
            p1.send(this, 0, null, null, null, null, v1.toBundle());
        } else {
            p1.send();
        }
        return true;
        // catch (Exception):
      L23:
        return false;
    }

    private void setInput(String p1) {  // source line ~671
        suppressWatcher = true;
        input.setText(p1);
        v0 = input;
        v0.setSelection(p1.length());
        suppressWatcher = false;
        return;
    }

    private void setTypeHide(int p1, int p2) {  // source line ~2886
        v0 = typeHide[0];
        if (v0 != 0) {
            log.removeSpan(v0);
        }
        v0 = typeHide;
        v0[0] = 0;
        if (p2 <= p1) {
            return;
        }
        v2 = new ForegroundColorSpan(0);
        v0[0] = v2;
        log.setSpan(typeHide[0], p1, p2, 33);
        return;
    }

    private void settings(String p1) {  // source line ~1058
        p1 = p1.toLowerCase(Locale.ROOT);
        p1.hashCode();
        v1 = -1;
        switch (p1.hashCode()) { case -331239923: goto L58; case 3154: goto L51; case 99349: goto L44; case 3000946: goto L37; case 3649301: goto L30; case 109627663: goto L23; case 1671764162: goto L16; case 1968882350: goto L9; }
        goto L64;
      L9:
        if (!p1.equals("bluetooth")) {
        } else {
            v1 = 7;
            goto L64;
          L16:
            if (!p1.equals("display")) {
            } else {
                v1 = 6;
                goto L64;
              L23:
                if (!p1.equals("sound")) {
                } else {
                    v1 = 5;
                    goto L64;
                  L30:
                    if (!p1.equals("wifi")) {
                    } else {
                        v1 = 4;
                        goto L64;
                      L37:
                        if (!p1.equals("apps")) {
                        } else {
                            v1 = 3;
                            goto L64;
                          L44:
                            if (!p1.equals("dev")) {
                            } else {
                                v1 = 2;
                                goto L64;
                              L51:
                                if (!p1.equals("bt")) {
                                } else {
                                    v1 = 1;
                                    goto L64;
                                  L58:
                                    if (!p1.equals("battery")) {
                                    } else {
                                        v1 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
      L64:
        switch (v1) { case 0: goto L79; case 1,7: goto L77; case 2: goto L75; case 3: goto L73; case 4: goto L71; case 5: goto L69; case 6: goto L67; }
        p1 = "android.settings.SETTINGS";
        goto L80;
      L67:
        p1 = "android.settings.DISPLAY_SETTINGS";
        goto L80;
      L69:
        p1 = "android.settings.SOUND_SETTINGS";
        goto L80;
      L71:
        p1 = "android.settings.WIFI_SETTINGS";
        goto L80;
      L73:
        p1 = "android.settings.APPLICATION_SETTINGS";
        goto L80;
      L75:
        p1 = "android.settings.APPLICATION_DEVELOPMENT_SETTINGS";
        goto L80;
      L77:
        p1 = "android.settings.BLUETOOTH_SETTINGS";
        goto L80;
      L79:
        p1 = "android.intent.action.POWER_USAGE_SUMMARY";
      L80:
        v0 = new Intent(p1);
        start(v0, "settings");
        return;
    }

    private void showHistory() {  // source line ~1114
        v0 = 0;
      L1:
        if (v0 < history.size()) {
            v1 = new SpannableStringBuilder();
            v3 = v0 + 1;
            v2 = Locale.US;
            add(v1, String.format(v2, "%4d  ", {Integer.valueOf(v3)}), Config.ORANGE);
            add(v1, (String) history.get(v0), Config.FG);
            append(v1);
            v0 = v3;
            continue L1;
        }
        return;
    }

    private void showKeyboard() {  // source line ~583
        if (input == 0) {
            return;
        }
        v1 = λ lambda$showKeyboard$17$com-homage-term-MainActivity(this);
        ui.postDelayed(v1, 120L);
        return;
    }

    private void showRecent() {  // source line ~634
        v0 = suggestions;
        if (v0 == 0) {
            return;
        }
        v0.removeAllViews();
        if (carOn != 0) {
            return;
        }
        v1 = 0;
        v0 = Math.min(0, recent.size());
      L13:
        if (v1 < v0) {
            v2 = (String) recent.get(v1);
            v3 = v2.startsWith(".open ");
            if (v3 != 0) {
                v4 = v2.substring(6);
            } else {
                v4 = v2;
            }
            v6 = λ lambda$showRecent$18$com-homage-term-MainActivity(this, v2);
            addSuggestion(v4, v3, Config.DIM, v6);
            v1 = v1 + 1;
            continue L13;
        }
        return;
    }

    private void showWeatherLine() {  // source line ~1947
        v0 = new SpannableStringBuilder();
        add(v0, "wx ", Config.DIM);
        add(v0, weatherText, Config.FG);
        add(v0, "  until " + hour12(12), Config.DIM);
        if (weatherAt > 0L) {
            v1 = new Date(weatherAt);
            add(v0, "  as of " + hm(v1), Config.DIM);
        }
        weatherLine.setText(v0);
        weatherLine.setVisibility(0);
        return;
    }

    private static String size(long p1) {  // source line ~1565
        if (p1 < 1024L) {
            return p1 + " B";
        }
        if (p1 < 1048576L) {
            v0 = Locale.US;
            return String.format(v0, "%.1f KB", {Double.valueOf(((double) p1) / 1024.0)});
        }
        v0 = Locale.US;
        return String.format(v0, "%.1f MB", {Double.valueOf(((double) p1) / 1048576.0)});
    }

    private void sizeBars() {  // source line ~2652
        v0 = musicBars.getPaint().measureText("|");
        v1 = musicBox.getWidth();
        v1 = v1 - musicBox.getPaddingLeft();
        v1 = v1 - musicBox.getPaddingRight();
        if (v0 > 0f) {
            if (v1 > 0) {
                v3 = music;
                if (v3 != 0) {
                    v3.setBarCount((int) (((float) v1) / v0));
                }
            }
        }
        return;
    }

    private static String spaces(int p1) {  // source line ~1850
        v1 = 0;
        v0 = new StringBuilder();
      L3:
        if (v1 < p1) {
            v0.append(" ");
            v1 = v1 + 1;
            continue L3;
        }
        return v0.toString();
    }

    private void start(Intent p1, String p2) {  // source line ~2692
        if (pomoOn() != 0) {
            pomoNudge = System.currentTimeMillis();
            renderPomodoro();
            return;
        }
        // try, on ActivityNotFoundException -> L13, RuntimeException -> L10
        startActivity(p1);
        goto L21;
        // catch (RuntimeException):
      L10:
        p1 = <caught>;
        printError(p2, p1);
        goto L21;
        // catch (ActivityNotFoundException):
      L13:
        p1 = "nothing can open " + p2;
        print(p1, Config.RED);
      L21:
        return;
    }

    private void stopDonut() {  // source line ~2172
        ui.removeCallbacks(donutTick);
        donutSpan = null;
        return;
    }

    private void stopWeatherAnim() {  // source line ~2190
        ui.removeCallbacks(weatherTick);
        v0 = weatherSpan;
        if (v0 != 0) {
            v0.rowsShown = v0.art.H;
            output.invalidate();
        }
        weatherSpan = null;
        return;
    }

    private String storageText() {  // source line ~2830
        // try, on RuntimeException -> L11
        v2 = new StatFs(Environment.getDataDirectory().getPath());
        return gb(v2.getAvailableBytes());
        // catch (RuntimeException):
      L11:
        return "?";
    }

    private void submit() {  // source line ~793
        v0 = input.getText().toString().trim();
        if (pomoOn() != 0) {
            setInput("");
            if (!v0.equalsIgnoreCase("pomodoro")) {
                if (v0.equalsIgnoreCase(".pomodoro")) {
                    goto L29;
                }
                if (v0.isEmpty()) goto L30;
                pomoNudge = System.currentTimeMillis();
                renderPomodoro();
            } else {
              L29:
                pomodoroStop();
            }
          L30:
            return;
        }
        v3 = 0;
        if (pendingYes != 0) {
            if (!v0.equalsIgnoreCase("y")) {
                if (!v0.equalsIgnoreCase("yes")) goto L43;
            }
            v3 = 1;
          L43:
            answer(v3);
            return;
        }
        setInput("");
        suggestions.removeAllViews();
        historyCursor = -1;
        if (v0.isEmpty()) {
            showRecent();
            return;
        }
        echo(v0);
        pushHistory(v0);
        launchedThisLine = false;
        runLine(v0);
        if (launchedThisLine == 0) {
            addRecent(v0);
        }
        if (input.length() == 0) {
            if (suggestions.getChildCount() == 0) {
                showRecent();
            }
        }
        return;
    }

    private void termux(String p1) {  // source line ~2046
        if (Termux.installed(this) == 0) {
            print("termux is not installed", Config.RED);
            return;
        }
        if (p1.isEmpty()) {
            p1 = getPackageManager().getLaunchIntentForPackage("com.termux");
            if (p1 != 0) {
                start(p1, "termux");
            }
            return;
        }
        if (checkSelfPermission("com.termux.permission.RUN_COMMAND") != 0) {
            print("needs the Termux run-command permission: allow it, then run the command again", Config.ORANGE);
            requestPermissions({"com.termux.permission.RUN_COMMAND"}, 7);
            return;
        }
        v0 = termuxNextId;
        termuxNextId = v0 + 1;
        v2 = termuxPending;
        v2.put(Integer.valueOf(v0), p1);
        // try, on RuntimeException -> L43
        Termux.run(this, p1, v0);
        print("termux: running...", Config.DIM);
        goto L52;
        // catch (RuntimeException):
      L43:
        p1 = <caught>;
        v2 = termuxPending;
        v2.remove(Integer.valueOf(v0));
        printError("termux", p1);
        print("open Termux once so it can finish setting up, then try again", Config.DIM);
      L52:
        return;
    }

    private TextView text(float p1, int p2) {  // source line ~566
        v0 = new TextView(this);
        v0.setTypeface(Fonts.get(this));
        v0.setTextSize(2, p1);
        v0.setTextColor(p2);
        return v0;
    }

    private void theme(String p1) {  // source line ~1314
        p1 = p1.trim().toLowerCase(Locale.ROOT);
        if (p1.equals("monochrome")) {
            p1 = "mono";
        }
        if (!p1.isEmpty()) {
            if (Config.applyTheme(p1) == 0) {
            } else {
                prefs.edit().putString("theme", p1).apply();
                recreate();
                return;
            }
        }
        print("themes: homage, mono, homage-minimal   (now: " + prefs.getString("theme", "homage") + ")", Config.DIM);
        Config.applyTheme(prefs.getString("theme", "homage"));
        return;
    }

    private void timerCmd(String p1) {  // source line ~1423
        p1 = parseDuration(p1);
        if (p1 > 0) {
            if (p1 > 86400) {
            } else {
                v1 = new Intent("android.intent.action.SET_TIMER");
                // try, on RuntimeException -> L37
                startActivity(v1.putExtra("android.intent.extra.alarm.LENGTH", p1).putExtra("android.intent.extra.alarm.SKIP_UI", true).putExtra("android.intent.extra.alarm.MESSAGE", "term"));
                print("timer " + clockText(((long) p1) * 1000L) + " started (it shows under the music)", Config.ORANGE);
                goto L40;
                // catch (RuntimeException):
              L37:
                p1 = <caught>;
                printError(".timer", p1);
              L40:
                return;
            }
        }
        print("usage: .timer 10m   (90s, 1h30m, 1:30, or minutes)", Config.ORANGE);
        return;
    }

    private void todo() {  // source line ~1511
        v0 = noteLines();
        v2 = 0;
        v3 = 0;
      L5:
        if (v2 < v0.size()) {
            v4 = (String) v0.get(v2);
            v5 = v4.startsWith("- ");
            v6 = v4.startsWith("x ");
            if (v5 == 0) {
                if (v6 != 0) goto L20;
            } else {
              L20:
                v7 = new SpannableStringBuilder();
                if (v5 != 0) {
                    v8 = "[ ] ";
                } else {
                    v8 = "[x] ";
                }
                if (v5 != 0) {
                    v9 = Config.GREEN;
                } else {
                    v9 = Config.DIM;
                }
                add(v7, v8, v9);
                v8 = v7.length();
                v4 = v4.substring(2);
                if (v5 != 0) {
                    v9 = Config.FG;
                } else {
                    v9 = Config.DIM;
                }
                add(v7, v4, v9);
                if (v6 != 0) {
                    v6 = new StrikethroughSpan();
                    v7.setSpan(v6, v8, v7.length(), 33);
                }
                if (v5 != 0) {
                    v3 = v3 + 1;
                    v5 = new MainActivity.9(this, v2);
                    v7.setSpan(v5, 0, v7.length(), 33);
                }
                append(v7);
            }
            v2 = v2 + 1;
            continue L5;
        }
        if (v3 == 0) {
            v0 = "nothing to do. add one with .n <text>";
        } else {
            v0 = v3 + " open  (tap one to tick it off)";
        }
        print(v0, Config.DIM);
        return;
    }

    private static long treeSize(File p1) {  // source line ~1556
        v0 = 0;
        if (p1 != 0) {
            if (!p1.exists()) {
            } else {
                if (p1.isFile()) {
                    return p1.length();
                }
                p1 = p1.listFiles();
                if (p1 != 0) {
                    v2 = p1.length;
                    v3 = 0;
                  L17:
                    if (v3 < v2) {
                        v0 = v0 + treeSize(p1[v3]);
                        v3 = v3 + 1;
                        continue L17;
                    }
                }
            }
        }
        return v0;
    }

    private void typeIn(int p1, int p2) {  // source line ~2879
        if (p2 <= p1) {
            return;
        }
        v0 = typeHide[0];
        if (v0 != 0) {
            if (log.getSpanStart(v0) < 0) goto L16;
            v0 = log.getSpanStart(typeHide[0]);
        } else {
          L16:
            v0 = p1;
        }
        setTypeHide(Math.min(v0, p1), p2);
        ui.removeCallbacks(typeTick);
        ui.post(typeTick);
        return;
    }

    private void unalias(String p1) {  // source line ~1109
        v0 = aliases;
        if (v0.remove(p1.toLowerCase(Locale.ROOT))) {
            savePrefs();
            print("removed " + p1, Config.GREEN);
        } else {
            print("no alias: " + p1, Config.RED);
        }
        return;
    }

    private void uninstall(String p1) {  // source line ~1078
        v0 = apps.find(p1);
        if (v0 == 0) {
            print("no app matches: " + p1, Config.RED);
            return;
        }
        print("asking android to uninstall " + v0.label, Config.ORANGE);
        p1 = new Intent("android.intent.action.DELETE", Uri.parse("package:" + v0.pkg));
        start(p1, v0.label);
        appsDirty = true;
        return;
    }

    private String versionName() {  // source line ~3119
        // try, on Exception -> L9
        v0 = getPackageManager();
        return v0.getPackageInfo(getPackageName(), 0).versionName;
        // catch (Exception):
      L9:
        return "?";
    }

    private void wallpaper() {  // source line ~1244
        v0 = new Intent();
        v0 = v0.setClassName("com.samsung.android.app.dressroom", "com.samsung.android.app.dressroom.presentation.settings.WallpaperSettingActivity");
        if (v0.resolveActivity(getPackageManager()) != 0) {
            start(v0, "wallpaper and style");
            return;
        }
        v0 = new Intent("android.intent.action.SET_WALLPAPER");
        if (v0.resolveActivity(getPackageManager()) != 0) {
            start(Intent.createChooser(v0, "wallpaper"), "wallpaper picker");
        } else {
            v0 = new Intent("android.settings.DISPLAY_SETTINGS");
            start(v0, "display settings");
        }
        return;
    }

    private void weatherReport() {  // source line ~1961
        if (weatherReporting != 0) {
            print("already checking the weather", Config.DIM);
            return;
        }
        weatherReporting = true;
        v0 = new MainActivity.Progress(this, "checking the weather");
        v1 = λ lambda$weatherReport$34$com-homage-term-MainActivity(this, v0);
        v2 = λ step(v0);
        Weather.fetch(this, v1, v2);
        return;
    }

    private boolean writeNote(List p1) {  // source line ~1495
        v1 = new File(getFilesDir(), "note.txt.tmp");
        // try, on Exception -> L35
        v2 = new FileOutputStream(v1);
        // try, on any -> L29
        v2.write((String.join("\n", p1) + "\n").getBytes(StandardCharsets.UTF_8));
        v2.getFD().sync();
        // try, on Exception -> L35
        v2.close();
        return v1.renameTo(noteFile());
        // catch (finally):
      L29:
        v4 = <caught>;
        // try, on any -> L32
        v2.close();
        goto L34;
        // catch (finally):
      L32:
        p1 = <caught>;
        // try, on Exception -> L35
        v4.addSuppressed(p1);
      L34:
        throw v4;
        // catch (Exception):
      L35:
        return false;
    }

    public boolean dispatchTouchEvent(MotionEvent p1) {  // source line ~139
        if (swipe != 0) {
            if (scroll != 0) {
                // try, on RuntimeException -> L25
                if (p1.getActionMasked() == 0) {
                    v0 = new int[2];
                    scroll.getLocationOnScreen(v0);
                    v2 = 1;
                    if (p1.getRawY() >= ((float) v0[1])) {
                    } else {
                        v2 = 0;
                    }
                    swipeTracking = v2;
                }
                if (swipeTracking != 0) {
                    swipe.onTouchEvent(p1);
                }
            }
        }
        // catch (RuntimeException):
      L25:
        return super.dispatchTouchEvent(p1);
    }

     void lambda$addSuggestion$29$com-homage-term-MainActivity(Runnable p1, View p2) {  // source line ~781
        // try, on RuntimeException -> L2
        p1.run();
        goto L5;
        // catch (RuntimeException):
      L2:
        p1 = <caught>;
        printError("tap", p1);
      L5:
        return;
    }

     void lambda$applyCar$35$com-homage-term-MainActivity(Apps.App p1, View p2) {  // source line ~2621
        launch(p1);
        return;
    }

     boolean lambda$buildUi$10$com-homage-term-MainActivity(View p1) {  // source line ~442
        recallHistory();
        return true;
    }

     void lambda$buildUi$11$com-homage-term-MainActivity(View p1) {  // source line ~443
        showKeyboard();
        return;
    }

     void lambda$buildUi$12$com-homage-term-MainActivity(View p1) {  // source line ~444
        showKeyboard();
        return;
    }

     void lambda$buildUi$13$com-homage-term-MainActivity(View p1) {  // source line ~465
        showKeyboard();
        return;
    }

     boolean lambda$buildUi$14$com-homage-term-MainActivity(TextView p1, int p2, KeyEvent p3) {  // source line ~0
        if (p3 != 0) {
            if (p3.getKeyCode() == 66) {
                if (p3.getAction() != 0) {
                    return true;
                }
            }
        }
        submit();
        return true;
    }

     void lambda$buildUi$15$com-homage-term-MainActivity(View p1) {  // source line ~484
        showKeyboard();
        return;
    }

     WindowInsets lambda$buildUi$16$com-homage-term-MainActivity(View p1, WindowInsets p2) {  // source line ~490
        // try, on RuntimeException -> L1
        layoutForInsets(p1, p2);
        // catch (RuntimeException):
      L1:
        return p2;
    }

     void lambda$buildUi$2$com-homage-term-MainActivity(View p1) {  // source line ~348
        v0 = music;
        if (v0 != 0) {
            v0.openPlayer();
        }
        return;
    }

     boolean lambda$buildUi$3$com-homage-term-MainActivity(View p1) {  // source line ~349
        v0 = music;
        if (v0 != 0) {
            v0.togglePlay();
        }
        return true;
    }

     void lambda$buildUi$4$com-homage-term-MainActivity(View p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9) {  // source line ~350
        sizeBars();
        return;
    }

     void lambda$buildUi$5$com-homage-term-MainActivity(View p1) {  // source line ~359
        openNav();
        return;
    }

     void lambda$buildUi$6$com-homage-term-MainActivity(View p1) {  // source line ~365
        openTimer();
        return;
    }

     void lambda$buildUi$7$com-homage-term-MainActivity(View p1) {  // source line ~373
        runLine(".weather");
        return;
    }

     void lambda$buildUi$8$com-homage-term-MainActivity(View p1) {  // source line ~387
        showKeyboard();
        return;
    }

     void lambda$buildUi$9$com-homage-term-MainActivity(View p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9) {  // source line ~0
        if ((p5 - p3) != p9 - p7) {
            scrollToBottom();
        }
        return;
    }

     void lambda$closeApp$30$com-homage-term-MainActivity(String p1, String p2) {  // source line ~1301
        // try, on RuntimeException -> L45
        v0 = launchablePackages();
        v1 = MediaListener.ongoingPackages();
        v0 = Usage.running(this, v0, v1, getPackageName()).iterator();
      L10:
        if (v0.hasNext()) {
            v1 = (Usage.Running) v0.next();
            if (!v1.pkg.equals(p1)) continue L10;
            if (v1.service == 0) continue L10;
            v0 = new StringBuilder().append(p2);
            v0.append(" is still running a service (music, navigation, sync...). opening app info: tap Force stop");
            p2 = v0.toString();
            print(p2, Config.ORANGE);
            p2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + p1));
            start(p2, "app info");
        } else {
            // catch (RuntimeException):
          L45:
            p1 = "closed " + p2;
            print(p1, Config.GREEN);
        }
        return;
    }

     void lambda$maybeMorningWeather$33$com-homage-term-MainActivity(Weather.Report p1, String p2) {  // source line ~0
        weatherBusy = false;
        if (p1 == 0) {
            return;
        }
        weatherAt = System.currentTimeMillis();
        weatherText = p1.summary();
        showWeatherLine();
        p2 = new SimpleDateFormat("yyyyMMdd", Locale.US);
        v0 = new Date();
        p2 = p2.format(v0);
        if (p2.equals(prefs.getString("weather_report_day", "")) == 0) {
            prefs.edit().putString("weather_report_day", p2).apply();
            printWeather(p1);
        }
        return;
    }

     void lambda$onCreate$0$com-homage-term-MainActivity(boolean p1) {  // source line ~186
        applyCar();
        return;
    }

     void lambda$onResume$1$com-homage-term-MainActivity() {  // source line ~256
        refreshNav();
        refreshTimer();
        return;
    }

     void lambda$onTyped$19$com-homage-term-MainActivity() {  // source line ~0
        answer(true);
        return;
    }

     void lambda$onTyped$20$com-homage-term-MainActivity() {  // source line ~0
        answer(false);
        return;
    }

     void lambda$onTyped$22$com-homage-term-MainActivity(String p1) {  // source line ~708
        setInput(p1 + " ");
        return;
    }

     void lambda$onTyped$23$com-homage-term-MainActivity(String p1) {  // source line ~709
        setInput(p1 + " ");
        return;
    }

     void lambda$onTyped$24$com-homage-term-MainActivity(String p1) {  // source line ~712
        setInput("");
        echo(p1);
        pushHistory(p1);
        addRecent(p1);
        runLine(p1);
        return;
    }

     void lambda$onTyped$25$com-homage-term-MainActivity(String p1) {  // source line ~722
        if (Arrays.asList(DOT_NEEDS_ARGS).contains(p1)) {
            setInput(p1 + " ");
        } else {
            setInput("");
            echo(p1);
            pushHistory(p1);
            addRecent(p1);
            runLine(p1);
        }
        return;
    }

     void lambda$onTyped$27$com-homage-term-MainActivity(Apps.App p1) {  // source line ~742
        launch(p1);
        return;
    }

     void lambda$onTyped$28$com-homage-term-MainActivity(Apps.App p1) {  // source line ~753
        launch(p1);
        return;
    }

     void lambda$runningReport$31$com-homage-term-MainActivity(String p1) {  // source line ~1697
        closeApp(p1);
        return;
    }

     void lambda$runningReport$32$com-homage-term-MainActivity(String p1, String p2) {  // source line ~1697
        v0 = λ lambda$runningReport$31$com-homage-term-MainActivity(this, p2);
        ask("close " + p1 + "?", v0);
        return;
    }

     void lambda$scrollToBottom$36$com-homage-term-MainActivity() {  // source line ~3040
        v0 = scroll;
        v1 = output.getHeight();
        v0.scrollTo(0, Math.max(0, v1 - scroll.getHeight()));
        return;
    }

     void lambda$showKeyboard$17$com-homage-term-MainActivity() {  // source line ~586
        // try, on RuntimeException -> L26
        input.requestFocus();
        if (Build.VERSION.SDK_INT >= 30) {
            if (getWindow().getInsetsController() == 0) goto L18;
            v2 = getWindow().getInsetsController();
            v2.show(WindowInsets.Type.ime());
        } else {
          L18:
            v0 = (InputMethodManager) getSystemService("input_method");
            if (v0 != 0) {
                v0.showSoftInput(input, 1);
            }
        }
        // catch (RuntimeException):
      L26:
        return;
    }

     void lambda$showRecent$18$com-homage-term-MainActivity(String p1) {  // source line ~643
        setInput("");
        launchedThisLine = false;
        echo(p1);
        pushHistory(p1);
        runLine(p1);
        if (launchedThisLine == 0) {
            addRecent(p1);
        }
        if (input.length() == 0) {
            if (!isFinishing()) {
                showRecent();
            }
        }
        return;
    }

     void lambda$weatherReport$34$com-homage-term-MainActivity(MainActivity.Progress p1, Weather.Report p2, String p3) {  // source line ~0
        weatherReporting = false;
        p1.done();
        if (p2 == 0) {
            print("weather: " + p3, Config.RED);
            return;
        }
        weatherText = p2.summary();
        weatherAt = System.currentTimeMillis();
        printWeather(p2);
        return;
    }

    public void onBackPressed() {  // source line ~306
        resetPrompt();
        return;
    }

    protected void onCreate(Bundle p1) {  // source line ~175
        super.onCreate(p1);
        installCrashLogger();
        DnsGuard.start(this);
        if (Build.VERSION.SDK_INT >= 30) {
            p1 = getWindow().getAttributes();
            p1.layoutInDisplayCutoutMode = 3;
            getWindow().setAttributes(p1);
        }
        p1 = getSharedPreferences("term", 0);
        prefs = p1;
        Config.applyTheme(p1.getString("theme", "homage"));
        p1 = new Music(this, this);
        music = p1;
        v1 = λ lambda$onCreate$0$com-homage-term-MainActivity(this);
        p1 = new Car(this, v1);
        car = p1;
        p1.setDeviceListener(bluetoothNotices);
        p1 = new Net(this);
        net = p1;
        p1.start(wifiNotices);
        loadPrefs();
        loadRenames();
        apps.reload(this);
        setContentView(buildUi());
        p1 = new IntentFilter();
        p1.addAction("android.intent.action.PACKAGE_ADDED");
        p1.addAction("android.intent.action.PACKAGE_REMOVED");
        p1.addAction("android.intent.action.PACKAGE_CHANGED");
        p1.addDataScheme("package");
        // try, on RuntimeException -> L76
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(packageReceiver, p1, 4);
        } else {
            registerReceiver(packageReceiver, p1);
        }
        p1 = new IntentFilter("com.homage.term.TERMUX_RESULT");
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(termuxReceiver, p1, 4);
        } else {
            registerReceiver(termuxReceiver, p1);
        }
        // catch (RuntimeException):
      L76:
        if (Build.VERSION.SDK_INT >= 33) {
            v1 = λ $r8$lambda$Yapyf65i0jUnv_2cj6S0ZwzUwlg(this);
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, v1);
        }
        reportLastCrash();
        handleIntent(getIntent());
        return;
    }

    protected void onDestroy() {  // source line ~284
        // try, on RuntimeException -> L2
        unregisterReceiver(packageReceiver);
        // catch (RuntimeException):
      L2:
        // try, on RuntimeException -> L4
        unregisterReceiver(termuxReceiver);
        // catch (RuntimeException):
      L4:
        v0 = car;
        if (v0 != 0) {
            v0.setDeviceListener(null);
            car.stop();
        }
        v0 = net;
        if (v0 != 0) {
            v0.stop();
        }
        stopWeatherAnim();
        stopDonut();
        ui.removeCallbacksAndMessages(null);
        super.onDestroy();
        return;
    }

    protected void onNewIntent(Intent p1) {  // source line ~297
        super.onNewIntent(p1);
        resetPrompt();
        handleIntent(p1);
        return;
    }

    protected void onPause() {  // source line ~271
        super.onPause();
        ui.removeCallbacks(headerTick);
        ui.removeCallbacks(blink);
        ui.removeCallbacks(weatherTick);
        ui.removeCallbacks(pomoTick);
        ui.removeCallbacks(donutTick);
        if (typeHide[0] != 0) {
            finishTyping();
            output.setText(log);
        }
        MediaListener.setOnNavChanged(null);
        // try, on RuntimeException -> L28
        music.stop();
        // catch (RuntimeException):
      L28:
        return;
    }

    protected void onResume() {  // source line ~247
        super.onResume();
        if (appsDirty != 0) {
            apps.reload(this);
            appsDirty = false;
        }
        applySystemBars();
        // try, on RuntimeException -> L10
        music.start();
        // catch (RuntimeException):
      L10:
        ui.removeCallbacks(headerTick);
        lastStatsAt = 0L;
        ui.post(headerTick);
        hideKeyboard();
        v0 = input;
        if (v0 != 0) {
            if (v0.length() == 0) {
                showRecent();
            }
        }
        v0 = λ lambda$onResume$1$com-homage-term-MainActivity(this);
        MediaListener.setOnNavChanged(v0);
        refreshNav();
        refreshTimer();
        v0 = car;
        if (v0 != 0) {
            v0.start();
        }
        applyCar();
        maybeMorningWeather();
        ui.removeCallbacks(blink);
        ui.post(blink);
        if (weatherSpan != 0) {
            weatherAnimUntil = System.currentTimeMillis() + 60000L;
            ui.removeCallbacks(weatherTick);
            ui.post(weatherTick);
        }
        if (pomoOn() != 0) {
            ui.removeCallbacks(pomoTick);
            ui.post(pomoTick);
        }
        if (donutSpan != 0) {
            v0 = donutUntil;
            if (v0 > System.currentTimeMillis()) {
                ui.removeCallbacks(donutTick);
                ui.post(donutTick);
            }
        }
        return;
    }

    public void onWindowFocusChanged(boolean p1) {  // source line ~231
        super.onWindowFocusChanged(p1);
        if (p1 != 0) {
            applySystemBars();
        }
        return;
    }

    public void showMusic(CharSequence p1, CharSequence p2) {  // source line ~1151
        if (p1 == 0) {
            musicBox.setVisibility(8);
            return;
        }
        musicTitle.setText(p1);
        musicBars.setText(p2);
        if (musicBox.getVisibility() != 0) {
            musicBox.setVisibility(0);
        }
        return;
    }
}
