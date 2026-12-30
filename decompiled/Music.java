class Music.1 extends MediaController.Callback {
    final Music this$0;

     void <init>(Music p1) {  // source line ~71
        this$0 = p1;
        super();
        return;
    }

    public void onMetadataChanged(MediaMetadata p1) {  // source line ~72
        this$0.updateColors();
        this$0.render();
        return;
    }

    public void onPlaybackStateChanged(PlaybackState p1) {  // source line ~75
        if (!Music.isActive(p1)) {
            if (this$0.msm != 0) {
                // try, on RuntimeException -> L17
                p1 = this$0;
                v0 = p1.msm;
                p1.pick(v0.getActiveSessions(this$0.listener));
                return;
            }
        }
        // catch (RuntimeException):
      L17:
        this$0.render();
        this$0.animate();
        return;
    }

    public void onSessionDestroyed() {  // source line ~80
        this$0.setController(null);
        return;
    }
}

class Music.2 extends Object implements Runnable {
    final Music this$0;

     void <init>(Music p1) {  // source line ~273
        this$0 = p1;
        super();
        return;
    }

    public void run() {  // source line ~275
        if (this$0.running == 0) {
            return;
        }
        this$0.step();
        this$0.render();
        if (!this$0.isPlaying()) {
            if (this$0.settling() == 0) goto L22;
        }
        this$0.ui.postDelayed(this, 70L);
      L22:
        return;
    }
}

class Music.View extends Object {

    public abstract void showMusic(CharSequence p1, CharSequence p2) {  // source line ~0
    ;
    }
}

class Music extends Object {
    private static final long FRAME_MS = 70;
    private static final char[] LEVELS;
    private static final int MAX_LEVEL = 0;
    private static final int ROWS = 1;
    private static final int STEPS;
    private int bars;
    private final MediaController.Callback callback;
    private int[] colors;
    private MediaController controller;
    private final Context ctx;
    private int frame;
    private float[] level;
    private final ComponentName listener;
    private MediaSessionManager msm;
    private final Random rnd;
    private boolean running;
    private final MediaSessionManager.OnActiveSessionsChangedListener sessionsChanged;
    private float[] target;
    private final Runnable tick;
    private final Handler ui;
    private final Music.View view;

    static void <clinit>() {  // source line ~33
        v0 = new char[4];
        v0 = {32, 46, 58, 124};
        LEVELS = v0;
        v0 = v0.length - 1;
        STEPS = v0;
        MAX_LEVEL = v0;
        return;
    }

     void <init>(Context p1, Music.View p2) {  // source line ~41
        super();
        v0 = new Handler(Looper.getMainLooper());
        ui = v0;
        v0 = new Random();
        rnd = v0;
        colors = {Config.GREEN, Config.CYAN, Config.VIOLET};
        level = new float[0];
        target = new float[0];
        bars = 28;
        frame = 0;
        running = false;
        v0 = λ lambda$new$0$com-homage-term-Music(this);
        sessionsChanged = v0;
        v0 = new Music.1(this);
        callback = v0;
        v0 = new Music.2(this);
        tick = v0;
        ctx = p1;
        view = p2;
        p2 = new ComponentName(p1, MediaListener.class);
        listener = p2;
        return;
    }

    private static void add(SpannableStringBuilder p1, String p2, int p3) {  // source line ~345
        v0 = p1.length();
        p1.append(p2);
        p2 = new ForegroundColorSpan(p3);
        p1.setSpan(p2, v0, p1.length(), 33);
        return;
    }

    private void animate() {  // source line ~283
        ui.removeCallbacks(tick);
        if (running != 0) {
            if (controller != 0) {
                ui.post(tick);
            }
        }
        return;
    }

    private int barColor(int p1) {  // source line ~267
        v0 = bars;
        if (v0 <= 1) {
            p1 = 0;
        } else {
            p1 = ((float) p1) / ((float) (v0 - 1));
        }
        v4 = colors;
        if (p1 < 0.5f) {
            v0 = v4[0];
            v4 = mix(v0, v4[1], p1 * 2f);
        } else {
            v1 = v4[1];
            v4 = mix(v1, v4[2], (p1 - 0.5f) * 2f);
        }
        return v4;
    }

    private static float clamp(float p1, float p2, float p3) {  // source line ~256
        return Math.max(p2, Math.min(p3, p1));
    }

    private static boolean isActive(PlaybackState p1) {  // source line ~141
        if (p1 == 0) {
            return false;
        }
        p1 = p1.getState();
        if (p1 != 0) {
            if (p1 != 1) {
                if (p1 != 7) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int mix(int p1, int p2, float p3) {  // source line ~259
        v0 = (float) Color.red(p1);
        v1 = Color.red(p2);
        v0 = (int) (v0 + (((float) (v1 - Color.red(p1))) * p3));
        v1 = (float) Color.green(p1);
        v2 = Color.green(p2);
        v1 = (int) (v1 + (((float) (v2 - Color.green(p1))) * p3));
        v2 = (float) Color.blue(p1);
        p2 = Color.blue(p2);
        return Color.rgb(v0, v1, (int) (v2 + (((float) (p2 - Color.blue(p1))) * p3)));
    }

    static int[] paletteOf(Bitmap p1, int[] p2) {  // source line ~202
        v0 = Bitmap.createScaledBitmap(p1.copy(Bitmap.Config.ARGB_8888, false), 32, 32, true);
        v5 = new float[18];
        v7 = new int[2];
        v7[1] = 3;
        v7[0] = 18;
        v7 = (float[][]) Array.newInstance(Float.TYPE, v7);
        v9 = new float[18];
        v10 = new float[18];
        v11 = new float[3];
        v12 = 0;
      L24:
        if (v12 < 32) {
            v14 = 0;
          L27:
            if (v14 < 32) {
                Color.colorToHSV(v0.getPixel(v14, v12), v11);
                if (v11[1] >= 0.22f) {
                    if (v11[2] < 0.18f) {
                        goto L85;
                    }
                    v2 = Math.min(17, (int) ((v11[0] / 360f) * 18f));
                    v15 = v11[1] * v11[2];
                    v5[v2] = v5[v2] + v15;
                    v16 = v7[v2];
                    v16[0] = v16[0] + (v11[1] * v15);
                    v16[1] = v16[1] + (v11[2] * v15);
                    v18 = v7;
                    v6 = Math.toRadians((double) v11[0]);
                    v13 = v9[v2];
                    v9[v2] = v13 + (((float) Math.cos(v6)) * v15);
                    v3 = v10[v2];
                    v10[v2] = v3 + (((float) Math.sin(v6)) * v15);
                } else {
                  L85:
                    v18 = v7;
                }
                v14 = v14 + 1;
                v7 = v18;
                continue L27;
            }
            v12 = v12 + 1;
            continue L24;
        }
        v18 = v7;
        v0 = new int[3];
        v3 = new boolean[18];
        v4 = 0;
      L106:
        if (v4 < 3) {
            v7 = -1;
            v12 = 0;
          L110:
            if (v12 < 18) {
                if (v3[v12] == 0) {
                    if (v5[v12] <= 0.5f) {
                    } else {
                        v13 = 0;
                      L119:
                        if (v13 < 18) {
                            if (v3[v13] != 0) {
                                v14 = v13 - v12;
                                v15 = Math.abs(v14);
                                if (Math.min(v15, 18 - Math.abs(v14)) < 2) {
                                    goto L141;
                                }
                            }
                            v13 = v13 + 1;
                            continue L119;
                        }
                        if (v7 >= 0) {
                            if (v5[v12] <= v5[v7]) goto L141;
                        }
                        v7 = v12;
                    }
                }
              L141:
                v12 = v12 + 1;
                continue L110;
            }
            if (v7 < 0) {
            } else {
                v3[v7] = 1;
                v12 = (float) Math.toDegrees(Math.atan2((double) v10[v7], (double) v9[v7]));
                if (v12 < 0f) {
                    v12 = v12 + 360f;
                }
                v13 = clamp(v18[v7][0] / v5[v7], 0.45f, 0.85f);
                v14 = v18[v7][1];
                v6 = clamp(v14 / v5[v7], 0.85f, 1f);
                v14 = new float[3];
                v14[0] = v12;
                v14[1] = v13;
                v14[2] = v6;
                v0[v4] = Color.HSVToColor(v14);
                v4 = v4 + 1;
                continue L106;
            }
        }
        if (v4 == 0) {
            return p2;
        }
        v2 = v4;
      L190:
        if (v2 < 3) {
            v3 = v2 - v4;
            Color.colorToHSV(v0[v3], v11);
            v11[0] = (v11[0] + (((float) (v3 + 1)) * 25f)) % 360f;
            v11[1] = clamp(v11[1] * 0.8f, 0.35f, 0.85f);
            v0[v2] = Color.HSVToColor(v11);
            v2 = v2 + 1;
            continue L190;
        }
        return v0;
    }

    private void pick(List p1) {  // source line ~116
        v0 = 0;
        if (p1 != 0) {
            p1 = p1.iterator();
            v1 = 0;
          L5:
            if (p1.hasNext()) {
                v2 = (MediaController) p1.next();
                v3 = v2.getPlaybackState();
                if (v3 != 0) {
                    if (v3.getState() != 3) goto L20;
                    v1 = v2;
                } else {
                  L20:
                    if (v0 == 0) {
                        if (isActive(v3)) {
                            v0 = v2;
                        }
                    }
                    if (v1 != 0) continue L5;
                    v1 = v2;
                    continue L5;
                }
            }
            if (v0 != 0) {
                if (v1 == 0) goto L37;
                if (isActive(v1.getPlaybackState())) goto L36;
            } else {
              L36:
                v0 = v1;
            }
        }
      L37:
        setController(v0);
        return;
    }

    private void render() {  // source line ~313
        v1 = controller;
        if (v1 == 0) {
            view.showMusic(null, null);
            return;
        }
        // try, on RuntimeException -> L114
        if (!isActive(v1.getPlaybackState())) {
            view.showMusic(null, null);
            return;
        }
        v1 = controller.getMetadata();
        if (v1 == 0) {
            v3 = 0;
        } else {
            v3 = v1.getString("android.media.metadata.TITLE");
        }
        if (v1 == 0) {
            v1 = 0;
        } else {
            v1 = v1.getString("android.media.metadata.ARTIST");
        }
        if (v3 != 0) {
            if (!v3.isEmpty()) goto L35;
        }
        v3 = "unknown";
      L35:
        v4 = isPlaying();
        v5 = new SpannableStringBuilder();
        if (v4 != 0) {
            v6 = "♪ ";
        } else {
            v6 = "‖ ";
        }
        add(v5, v6, colors[0]);
        add(v5, v3, colors[0]);
        if (v1 != 0) {
            if (!v1.isEmpty()) {
                v0 = "  " + v1;
                add(v5, v0, Config.DIM);
            }
        }
        v1 = bars;
        if (level.length != v1) {
            level = new float[v1];
            target = new float[v1];
        }
        v0 = new SpannableStringBuilder();
        v1 = 0;
      L72:
        if (v1 >= 0) {
            if (v0.length() > 0) {
                v0.append("\n");
            }
            v3 = 0;
          L79:
            if (v3 < bars) {
                v7 = STEPS;
                v9 = LEVELS;
                v6 = v9[Math.max(0, Math.min(v7, Math.round(level[v3]) - (v1 * v7)))];
                if (v4 != 0) {
                    v7 = barColor(v3);
                } else {
                    v7 = mix(barColor(v3), Config.BG, 0.6f);
                }
                add(v0, String.valueOf(v6), v7);
                v3 = v3 + 1;
                continue L79;
            }
            v1 = v1 - 1;
            continue L72;
        }
        view.showMusic(v5, v0);
        goto L116;
        // catch (RuntimeException):
      L114:
        view.showMusic(null, null);
      L116:
        return;
    }

    private void setController(MediaController p1) {  // source line ~128
        v0 = controller;
        if (v0 != 0) {
            // try, on RuntimeException -> L4
            v0.unregisterCallback(callback);
        }
        // catch (RuntimeException):
      L4:
        controller = p1;
        if (p1 != 0) {
            // try, on RuntimeException -> L9
            p1.registerCallback(callback, ui);
            // catch (RuntimeException):
          L9:
            updateColors();
        }
        render();
        animate();
        return;
    }

    private boolean settling() {  // source line ~288
        v1 = 0;
      L2:
        v2 = level;
        if (v1 < v2.length) {
            if (Math.abs(v2[v1] - target[v1]) > 0.05f) {
                return true;
            }
            v1 = v1 + 1;
            continue L2;
        }
        return false;
    }

    private void step() {  // source line ~294
        v1 = bars;
        if (level.length != v1) {
            level = new float[v1];
            target = new float[v1];
        }
        v0 = isPlaying();
        frame = frame + 1;
        v1 = 0;
      L15:
        v3 = bars;
        if (v1 < v3) {
            if (v0 == 0) {
                target[v1] = 1f;
            } else {
                if (((frame + v1) % 3) == 0) {
                    v3 = (((float) Math.cos((((double) (((float) v1) / ((float) Math.max(1, v3 - 1)))) * 3.141592653589793) * 0.9)) * 0.25f) + 0.75f;
                    if ((frame % 9) < 2) {
                        if (v1 >= bars / 4) goto L54;
                        v6 = 0.35f;
                    } else {
                      L54:
                        v6 = 0;
                    }
                    v7 = target;
                    v7[v1] = clamp((((rnd.nextFloat() * 0.85f) + 0.15f) * v3) + v6, 0.08f, 1f) * ((float) MAX_LEVEL);
                }
            }
            v3 = target[v1];
            v4 = level;
            v5 = v4[v1];
            if (v3 > v5) {
                v6 = 0.55f;
            } else {
                v6 = 0.22f;
            }
            v4[v1] = v5 + ((v3 - v5) * v6);
            v1 = v1 + 1;
            continue L15;
        }
        v0 = 1;
      L87:
        if (v0 < bars - 1) {
            v1 = level;
            v6 = v0 + 1;
            v1[v0] = (v1[v0] * 0.7f) + ((v1[v0 - 1] + v1[v6]) * 0.15f);
            v0 = v6;
            continue L87;
        }
        return;
    }

    private void updateColors() {  // source line ~181
        v4 = 0;
        if (Config.MONO != 0) {
            if (Config.MONO_MUSIC != 0) goto L16;
            v0 = new int[3];
            v0[0] = 0xff98be65;
            v0[1] = 0xff46d9ff;
            v0[2] = 0xffc678dd;
        } else {
          L16:
            v0 = new int[3];
            v0[0] = Config.GREEN;
            v0[1] = Config.CYAN;
            v0[2] = Config.VIOLET;
        }
        // try, on RuntimeException -> L49
        v1 = controller;
        v2 = 0;
        if (v1 == 0) {
            v1 = 0;
        } else {
            v1 = v1.getMetadata();
        }
        if (v1 != 0) {
            v2 = v1.getBitmap("android.media.metadata.ALBUM_ART");
            if (v2 == 0) {
                v2 = v1.getBitmap("android.media.metadata.ART");
            }
            if (v2 == 0) {
                v2 = v1.getBitmap("android.media.metadata.DISPLAY_ICON");
            }
        }
        if (v2 == 0) {
            v1 = v0;
        } else {
            v1 = paletteOf(v2, v0);
        }
        colors = v1;
        goto L50;
        // catch (RuntimeException):
      L49:
        colors = v0;
      L50:
        if (Config.MONO_MUSIC != 0) {
          L52:
            v0 = colors;
            if (v4 < v0.length) {
                v0[v4] = Config.grey(v0[v4]);
                v4 = v4 + 1;
                continue L52;
            }
        }
        return;
    }

     boolean hasAccess() {  // source line ~86
        v0 = 0;
        // try, on RuntimeException -> L15
        v1 = Settings.Secure.getString(ctx.getContentResolver(), "enabled_notification_listeners");
        if (v1 != 0) {
            if (v1.contains(listener.flattenToString())) {
                v0 = 1;
            }
        }
        // catch (RuntimeException):
      L15:
        return v0;
    }

     boolean isPlaying() {  // source line ~153
        v0 = 0;
        // try, on RuntimeException -> L13
        v2 = controller;
        if (v2 == 0) {
            v2 = 0;
        } else {
            v2 = v2.getPlaybackState();
        }
        if (v2 != 0) {
            if (v2.getState() == 3) {
                v0 = 1;
            }
        }
        // catch (RuntimeException):
      L13:
        return v0;
    }

     void lambda$new$0$com-homage-term-Music(List p1) {  // source line ~69
        pick(p1);
        return;
    }

     void openPlayer() {  // source line ~169
        v0 = controller;
        if (v0 == 0) {
            return;
        }
        // try, on Exception -> L22
        v0 = v0.getSessionActivity();
        if (v0 != 0) {
            v0.send();
            return;
        }
        v0 = ctx.getPackageManager();
        v0 = v0.getLaunchIntentForPackage(controller.getPackageName());
        if (v0 != 0) {
            v2 = ctx;
            v2.startActivity(v0.addFlags(0x10000000));
        }
        // catch (Exception):
      L22:
        return;
    }

     void setBarCount(int p1) {  // source line ~61
        if (p1 != bars) {
            if (p1 < 4) {
            } else {
                bars = p1;
                level = new float[p1];
                target = new float[p1];
            }
        }
        return;
    }

     void start() {  // source line ~92
        running = true;
        if (!hasAccess()) {
            view.showMusic(null, null);
            return;
        }
        // try, on RuntimeException -> L27
        v0 = (MediaSessionManager) ctx.getSystemService("media_session");
        msm = v0;
        if (v0 == 0) {
            return;
        }
        v0.addOnActiveSessionsChangedListener(sessionsChanged, listener, ui);
        pick(msm.getActiveSessions(listener));
        goto L29;
        // catch (RuntimeException):
      L27:
        view.showMusic(null, null);
      L29:
        return;
    }

     void stop() {  // source line ~105
        running = false;
        ui.removeCallbacks(tick);
        // try, on RuntimeException -> L9
        v0 = msm;
        if (v0 != 0) {
            v0.removeOnActiveSessionsChangedListener(sessionsChanged);
        }
        // catch (RuntimeException):
      L9:
        setController(null);
        return;
    }

     void togglePlay() {  // source line ~160
        if (controller == 0) {
            return;
        }
        // try, on RuntimeException -> L15
        if (isPlaying()) {
            controller.getTransportControls().pause();
        } else {
            controller.getTransportControls().play();
        }
        // catch (RuntimeException):
      L15:
        return;
    }
}
