class MediaListener.Nav extends Object {
    final PendingIntent open;
    final String sub;
    final String text;
    final String title;

     void <init>(String p1, String p2, String p3, PendingIntent p4) {  // source line ~27
        super();
        title = p1;
        text = p2;
        sub = p3;
        open = p4;
        return;
    }
}

class MediaListener.Timer extends Object {
    final boolean chronometer;
    final boolean countDown;
    final PendingIntent open;
    final boolean stopwatch;
    final String text;
    final String title;
    final long when;

     void <init>(String p1, String p2, long p3, boolean p4, boolean p5, boolean p6, PendingIntent p7) {  // source line ~41
        super();
        title = p1;
        text = p2;
        when = p3;
        chronometer = p4;
        countDown = p5;
        stopwatch = p6;
        open = p7;
        return;
    }
}

class MediaListener extends NotificationListenerService {
    static final Set CLOCKS;
    static final String MAPS = "com.google.android.apps.maps";
    private static volatile MediaListener.Nav nav;
    private static volatile String navKey;
    private static volatile Runnable onNavChanged;
    private static final ConcurrentHashMap ongoing;
    private static volatile MediaListener.Timer timer;
    private static volatile String timerKey;
    private static final Handler ui;

    static void <clinit>() {  // source line ~32
        v0 = new HashSet(Arrays.asList({"com.sec.android.app.clockpackage", "com.google.android.deskclock"}));
        CLOCKS = v0;
        v0 = new ConcurrentHashMap();
        ongoing = v0;
        v0 = new Handler(Looper.getMainLooper());
        ui = v0;
        return;
    }

    public void <init>() {  // source line ~19
        super();
        return;
    }

    private static void changed() {  // source line ~150
        v1 = λ lambda$changed$0();
        ui.post(v1);
        return;
    }

    private static boolean isNavigation(StatusBarNotification p1) {  // source line ~111
        v1 = 0;
        if (!"com.google.android.apps.maps".equals(p1.getPackageName())) {
            return false;
        }
        v0 = p1.getNotification();
        if ("navigation".equals(v0.category)) {
            return true;
        }
        v0 = v0.getChannelId();
        if (p1.isOngoing()) {
            if (v0 != 0) {
                if (v0.toLowerCase().contains("navigation")) {
                    v1 = 1;
                }
            }
        }
        return v1;
    }

    private static boolean isTimer(StatusBarNotification p1) {  // source line ~120
        v0 = CLOCKS;
        v1 = 0;
        if (v0.contains(p1.getPackageName())) {
            if (!p1.isOngoing()) {
            } else {
                p1 = p1.getNotification();
                if (p1.getChannelId() == 0) {
                    v0 = "";
                } else {
                    v0 = p1.getChannelId().toLowerCase();
                }
                v2 = str(p1.extras.getCharSequence("android.title")).toLowerCase();
                if (v0.contains("alarm")) {
                    if (!v0.contains("timer")) {
                        return false;
                    }
                }
                if (p1.extras.getBoolean("android.showChronometer") == 0) {
                    if (!v0.contains("timer")) {
                        if (!v0.contains("stopwatch")) {
                            if (!v2.contains("timer")) {
                                if (!v2.contains("stopwatch")) goto L58;
                            }
                        }
                    }
                }
                v1 = 1;
            }
        }
      L58:
        return v1;
    }

    static void lambda$changed$0() {  // source line ~150
        v0 = onNavChanged;
        if (v0 != 0) {
            // try, on RuntimeException -> L3
            v0.run();
        }
        // catch (RuntimeException):
      L3:
        return;
    }

    static MediaListener.Nav nav() {  // source line ~69
        return nav;
    }

    static Set ongoingPackages() {  // source line ~55
        v0 = new HashSet(ongoing.values());
        return v0;
    }

    private static void set(String p1, MediaListener.Nav p2) {  // source line ~144
        navKey = p1;
        nav = p2;
        changed();
        return;
    }

    static void setOnNavChanged(Runnable p1) {  // source line ~72
        onNavChanged = p1;
        return;
    }

    private static void setTimer(StatusBarNotification p1) {  // source line ~130
        v0 = p1.getNotification();
        v1 = v0.extras;
        v4 = str(v1.getCharSequence("android.title"));
        v5 = str(v1.getCharSequence("android.text"));
        if (v0.getChannelId() == 0) {
            v2 = "";
        } else {
            v2 = v0.getChannelId().toLowerCase();
        }
        v8 = v1.getBoolean("android.showChronometer");
        v9 = v1.getBoolean("android.chronometerCountDown");
        if (!v2.contains("stopwatch")) {
            if (v4.toLowerCase().contains("stopwatch")) {
                goto L40;
            }
            v1 = 0;
        } else {
          L40:
            v1 = 1;
        }
        timerKey = p1.getKey();
        super(v4, v5, v0.when, v8, v9, v1, v0.contentIntent);
        timer = p1;
        changed();
        return;
    }

    private static String str(CharSequence p1) {  // source line ~153
        if (p1 == 0) {
            p1 = "";
        } else {
            p1 = p1.toString().trim();
        }
        return p1;
    }

    static MediaListener.Timer timer() {  // source line ~50
        return timer;
    }

    private static void track(StatusBarNotification p1, boolean p2) {  // source line ~59
        if (p2 != 0) {
            // try, on RuntimeException -> L15
            if (!p1.isOngoing()) goto L11;
            p2 = ongoing;
            v0 = p1.getKey();
            p2.put(v0, p1.getPackageName());
        } else {
          L11:
            p2 = ongoing;
            p2.remove(p1.getKey());
        }
        // catch (RuntimeException):
      L15:
        return;
    }

    public void onListenerConnected() {  // source line ~77
        // try, on RuntimeException -> L10
        v0 = getActiveNotifications();
        if (v0 != 0) {
            v1 = v0.length;
            v2 = 0;
          L5:
            if (v2 < v1) {
                onNotificationPosted(v0[v2]);
                v2 = v2 + 1;
                continue L5;
            }
        }
        // catch (RuntimeException):
      L10:
        return;
    }

    public void onListenerDisconnected() {  // source line ~83
        ongoing.clear();
        set(null, null);
        timerKey = null;
        timer = null;
        return;
    }

    public void onNotificationPosted(StatusBarNotification p1) {  // source line ~87
        track(p1, true);
        // try, on RuntimeException -> L44
        if (isTimer(p1)) {
            setTimer(p1);
            return;
        }
        if (!isNavigation(p1)) {
            return;
        }
        v4 = p1.getNotification().extras;
        v0 = str(v4.getCharSequence("android.title"));
        v1 = str(v4.getCharSequence("android.text"));
        v4 = str(v4.getCharSequence("android.subText"));
        if (v0.isEmpty()) {
            if (v1.isEmpty()) {
                return;
            }
        }
        v2 = p1.getKey();
        v3 = new MediaListener.Nav(v0, v1, v4, p1.getNotification().contentIntent);
        set(v2, v3);
        // catch (RuntimeException):
      L44:
        return;
    }

    public void onNotificationRemoved(StatusBarNotification p1) {  // source line ~102
        track(p1, false);
        // try, on RuntimeException -> L19
        if (p1.getKey().equals(navKey)) {
            set(null, null);
        }
        v1 = p1.getKey();
        if (v1.equals(timerKey)) {
            timerKey = null;
            timer = null;
            changed();
        }
        // catch (RuntimeException):
      L19:
        return;
    }
}
