class NoteActivity.1 extends Object implements TextWatcher {
    final NoteActivity this$0;

     void <init>(NoteActivity p1) {  // source line ~103
        this$0 = p1;
        super();
        return;
    }

    public void afterTextChanged(Editable p1) {  // source line ~107
        this$0.dirty = true;
        this$0.status.setText("editing");
        p1 = this$0.ui;
        p1.removeCallbacks(this$0.save);
        p1 = this$0.ui;
        p1.postDelayed(this$0.save, 600L);
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4) {  // source line ~0
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4) {  // source line ~0
        return;
    }
}

class NoteActivity.2 extends GestureDetector.SimpleOnGestureListener {
    final NoteActivity this$0;
    final float val$d;

     void <init>(NoteActivity p1, float p2) {  // source line ~118
        this$0 = p1;
        val$d = p2;
        super();
        return;
    }

    static void lambda$onFling$0(NoteActivity p1) {  // source line ~124
        p1.close();
        return;
    }

    public boolean onFling(MotionEvent p1, MotionEvent p2, float p3, float p4) {  // source line ~121
        if (p1 != 0) {
            if (p2 == 0) {
            } else {
                v0 = p2.getX();
                v0 = v0 - p1.getX();
                p2 = p2.getY();
                p1 = Math.abs(p2 - p1.getY());
                p2 = val$d;
                if (v0 < (-90f * p2)) {
                    if ((-v0) > (p1 * 1.5f)) {
                        if (p3 < (p2 * -250f)) {
                            p2 = λ lambda$onFling$0(this$0);
                            this$0.ui.post(p2);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}

class NoteActivity extends Activity {
    private static final long SAVE_DELAY_MS = 600;
    private boolean dirty;
    private File file;
    private EditText note;
    private final Runnable save;
    private TextView status;
    private GestureDetector swipe;
    private final Handler ui;

    public void <init>() {  // source line ~35
        super();
        v0 = new Handler(Looper.getMainLooper());
        ui = v0;
        dirty = false;
        v0 = λ $r8$lambda$HTz_pRj5cfPBei6lQnM_BKvEaBQ(this);
        save = v0;
        return;
    }

    private void close() {  // source line ~140
        if (isFinishing()) {
            return;
        }
        finish();
        overridePendingTransition(0x10a0000, 0x7f010000);
        return;
    }

    static WindowInsets lambda$onCreate$0(View p1, WindowInsets p2) {  // source line ~93
        if (Build.VERSION.SDK_INT >= 30) {
            v0 = WindowInsets.Type.systemBars();
            v0 = v0 | WindowInsets.Type.ime();
            v0 = p2.getInsets(v0 | WindowInsets.Type.displayCutout());
            v1 = v0.left;
            v2 = v0.top;
            v3 = v0.right;
            p1.setPadding(v1, v2, v3, v0.bottom);
        }
        return p2;
    }

    private void load() {  // source line ~154
        // try, on Exception -> L32
        if (file.exists()) {
            v1 = note;
            v2 = new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
            v1.setText(v2);
            v1 = status;
            v1.setText("saved  " + file.length() + " bytes  (private, swipe left or press back)");
        } else {
            status.setText("new note  (private, swipe left or press back)");
            goto L45;
            // catch (Exception):
          L32:
            v0 = <caught>;
            v5 = status;
            v5.setText("could not read the note: " + v0.getClass().getSimpleName());
        }
      L45:
        return;
    }

    private TextView mono(float p1, int p2) {  // source line ~185
        v0 = new TextView(this);
        v0.setTypeface(Fonts.get(this));
        v0.setTextSize(2, p1);
        v0.setTextColor(p2);
        return v0;
    }

    private void save() {  // source line ~167
        if (dirty != 0) {
            if (note == 0) {
            } else {
                v0 = new File(getFilesDir(), "note.txt.tmp");
                // try, on Exception -> L55
                v1 = new FileOutputStream(v0);
                // try, on any -> L49
                v1.write(note.getText().toString().getBytes(StandardCharsets.UTF_8));
                v1.getFD().sync();
                // try, on Exception -> L55
                v1.close();
                if (v0.renameTo(file) != 0) {
                    dirty = false;
                    v0 = status;
                    v0.setText("saved  " + file.length() + " bytes");
                } else {
                    status.setText("save failed: rename");
                }
                return;
                // catch (finally):
              L49:
                v0 = <caught>;
                // try, on any -> L52
                v1.close();
                goto L54;
                // catch (finally):
              L52:
                v1 = <caught>;
                // try, on Exception -> L55
                v0.addSuppressed(v1);
              L54:
                throw v0;
                // catch (Exception):
              L55:
                v0 = <caught>;
                v4 = status;
                v4.setText("save failed: " + v0.getClass().getSimpleName());
            }
        }
        return;
    }

    public boolean dispatchTouchEvent(MotionEvent p1) {  // source line ~135
        v0 = swipe;
        if (v0 != 0) {
            v0.onTouchEvent(p1);
        }
        return super.dispatchTouchEvent(p1);
    }

    protected void onCreate(Bundle p1) {  // source line ~50
        super.onCreate(p1);
        getWindow().addFlags(8192);
        p1 = new File(getFilesDir(), "note.txt");
        file = p1;
        v1 = new LinearLayout(this);
        p1 = Math.round(Math.max(0f, Math.min(1f, 0.55f)) * 255f);
        v1.setOrientation(1);
        v1.setBackgroundColor((Math.max(p1, 224) << 24) | (Config.BG & 0xffffff));
        p1 = Math.round(getResources().getDisplayMetrics().density * 14f);
        v3 = mono(20f, Config.GREEN);
        v3.setText("~/notes/private.txt");
        v3.setPadding(p1, p1, p1, 0);
        v6 = new LinearLayout.LayoutParams(-1, -2);
        v1.addView(v3, v6);
        v3 = mono(16f, Config.DIM);
        status = v3;
        v3.setPadding(p1, 0, p1, p1 / 2);
        v6 = new LinearLayout.LayoutParams(-1, -2);
        v1.addView(status, v6);
        v3 = new View(this);
        v3.setBackgroundColor(Config.DIM);
        v6 = new LinearLayout.LayoutParams(-1, 1);
        v1.addView(v3, v6);
        v2 = new EditText(this);
        note = v2;
        v2.setBackground(null);
        v2 = note;
        v2.setTypeface(Fonts.get(this));
        note.setTextSize(2, 20f);
        note.setTextColor(Config.FG);
        note.setHintTextColor(Config.DIM);
        note.setHint("type a note. it saves as you go.");
        note.setGravity(0x800033);
        note.setPadding(p1, p1, p1, p1);
        note.setHighlightColor(0x8098be65);
        note.setInputType(147457);
        note.setImeOptions(0x1000000);
        p1 = new GradientDrawable();
        p1.setColor(Config.GREEN);
        v2 = Math.round(getResources().getDisplayMetrics().density * 2f);
        p1.setSize(v2, Math.round(getResources().getDisplayMetrics().density * 20f));
        note.setTextCursorDrawable(p1);
        v2 = new LinearLayout.LayoutParams(-1, 0, 1f);
        v1.addView(note, v2);
        p1 = λ lambda$onCreate$0();
        v1.setOnApplyWindowInsetsListener(p1);
        setContentView(v1);
        load();
        v0 = new NoteActivity.1(this);
        note.addTextChangedListener(v0);
        note.requestFocus();
        p1 = note;
        p1.setSelection(p1.length());
        v1 = new NoteActivity.2(this, getResources().getDisplayMetrics().density);
        v0 = new GestureDetector(this, v1);
        swipe = v0;
        return;
    }

    protected void onPause() {  // source line ~147
        super.onPause();
        ui.removeCallbacks(save);
        save();
        return;
    }
}
