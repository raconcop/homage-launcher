class Config extends Object {
    static final boolean ANIMATIONS = true;
    static final boolean AUTO_LAUNCH_SINGLE_MATCH = true;
    static int BG;
    static final float BG_OPACITY = 0.55;
    static final String[] CAR_APPS;
    static final String[] CAR_BLUETOOTH_NAMES;
    static final boolean CAR_MODE_AUTO = true;
    static int CLOCK;
    static final int CLOCK_INSET_DP = 24;
    static final long CURSOR_BLINK_MS = 600;
    static int CYAN;
    static int DATE;
    static int DIM;
    static final boolean DNS_GUARD = true;
    static final long DNS_GUARD_WAIT_MS = 10000;
    static int FG;
    static int GREEN;
    static final float HEADER_MIN_SP = 12;
    static final long HEADER_REFRESH_MS = 30000;
    static final float HEADER_SP = 20;
    static final boolean HIDE_STATUS_BAR = true;
    static final String HOST = "s25";
    static final int LEFT_DP = 12;
    static final int MAX_HISTORY = 50;
    static final int MAX_OUTPUT_CHARS = 12000;
    static final int MAX_SUGGESTIONS = 8;
    static boolean MONO;
    static boolean MONO_MUSIC;
    static final boolean MORNING_WEATHER = true;
    static int ORANGE;
    static final int RECENT_COUNT = 0;
    static int RED;
    static final String SEARCH_URL = "https://duckduckgo.com/?q=";
    static final boolean SHOW_MAPS_TRIP = true;
    static final boolean SHOW_MOTD = false;
    static final boolean SHOW_TIMER = true;
    static final boolean SWIPE_SIDEWAYS = true;
    static final boolean SWIPE_UP_APP_LIST = true;
    static final float TEXT_SP = 20;
    static final String[] THEMES;
    static final String USER = "admin";
    static int VIOLET;
    static int VIOLET_DIM;
    static final boolean WEATHER_FAHRENHEIT = true;
    static final int WEATHER_FROM_HOUR = 9;
    static final double WEATHER_LAT = nan;
    static final double WEATHER_LON = nan;
    static final int WEATHER_UNTIL_HOUR = 12;
    static int YELLOW;
    static int YELLOW_DIM;

    static void <clinit>() {  // source line ~16
        THEMES = {"homage", "mono", "homage-minimal"};
        applyTheme("homage");
        CAR_BLUETOOTH_NAMES = {"BMW"};
        CAR_APPS = {"Maps", "Spotify", "Phone", "BimmerLink"};
        return;
    }

    private void <init>() {  // source line ~8
        super();
        return;
    }

    static boolean applyTheme(String p1) {  // source line ~22
        p1.hashCode();
        switch (p1.hashCode()) { case -1211681031: goto L23; case 3357411: goto L16; case 684302029: goto L9; }
      L7:
        p1 = -1;
        goto L29;
      L9:
        if (!p1.equals("homage-minimal")) {
            continue L7;
        }
        p1 = 2;
        goto L29;
      L16:
        if (!p1.equals("mono")) {
            continue L7;
        }
        p1 = 1;
        goto L29;
      L23:
        if (!p1.equals("homage")) {
            continue L7;
        }
        p1 = 0;
      L29:
        switch (p1) { case 0: goto L69; case 1: goto L54; case 2: goto L40; }
        return false;
      L40:
        BG = 0xff000000;
        FG = 0xffc8c8c8;
        DIM = 0xff5e5e5e;
        GREEN = 0xff98be65;
        YELLOW = 0xffdadada;
        RED = -1;
        VIOLET = 0xffa8a8a8;
        CYAN = 0xffbdbdbd;
        ORANGE = -1;
        YELLOW_DIM = 0xff7a7a7a;
        VIOLET_DIM = 0xff6e6e6e;
        MONO = true;
        MONO_MUSIC = false;
        goto L91;
      L54:
        BG = 0xff000000;
        FG = 0xffc8c8c8;
        DIM = 0xff5e5e5e;
        GREEN = 0xfff2f2f2;
        YELLOW = 0xffdadada;
        RED = -1;
        VIOLET = 0xffa8a8a8;
        CYAN = 0xffbdbdbd;
        ORANGE = -1;
        YELLOW_DIM = 0xff7a7a7a;
        VIOLET_DIM = 0xff6e6e6e;
        MONO = true;
        MONO_MUSIC = true;
        goto L91;
      L69:
        BG = 0xff000000;
        FG = 0xffbbc2cf;
        DIM = 0xff5b6268;
        GREEN = 0xff98be65;
        YELLOW = 0xffecbe7b;
        RED = -37781;
        VIOLET = 0xffc678dd;
        CYAN = 0xff46d9ff;
        ORANGE = 0xffda8548;
        YELLOW_DIM = 0xff8c7a55;
        VIOLET_DIM = 0xff7d5a8a;
        MONO = false;
        MONO_MUSIC = false;
      L91:
        CLOCK = FG;
        DATE = DIM;
        return true;
    }

    static int grey(int p1) {  // source line ~51
        v0 = Math.round(((((float) ((p1 >> 16) & 0xff)) * 0.3f) + (((float) ((p1 >> 8) & 0xff)) * 0.59f)) + (((float) (p1 & 0xff)) * 0.11f));
        return (((p1 & 0xff000000) | (v0 << 16)) | (v0 << 8)) | v0;
    }
}
