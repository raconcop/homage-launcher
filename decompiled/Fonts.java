class Fonts extends Object {
    static final String DEFAULT = "mono";
    static final String[][] LIST;
    private static Typeface current;
    static String lastError;
    private static String loaded;

    static void <clinit>() {  // source line ~21
        LIST = {{"mono", "Android monospace (Droid Sans Mono), the original look"}, {"phone", "your phone's font"}, {"jetbrains", "JetBrains Mono: clean, tall letters, easy to read"}, {"plex", "IBM Plex Mono: soft, slightly rounded, calm"}, {"ubuntu", "Ubuntu Mono: the Ubuntu terminal font, narrow"}, {"fira", "Fira Code: crisp, with -> => != ligatures"}, {"hack", "Hack: classic, sturdy terminal font"}};
        loaded = null;
        lastError = null;
        current = Typeface.MONOSPACE;
        return;
    }

    private void <init>() {  // source line ~17
        super();
        return;
    }

    static boolean exists(String p1) {  // source line ~37
        v0 = LIST;
        v1 = v0.length;
        v3 = 0;
      L4:
        if (v3 < v1) {
            if (v0[v3][0].equals(p1)) {
                return true;
            }
            v3 = v3 + 1;
            continue L4;
        }
        return false;
    }

    static Typeface get(Context p1) {  // source line ~43
        v0 = p1.getSharedPreferences("term", 0).getString("font", "mono");
        if (!v0.equals(loaded)) {
            current = load(p1, v0);
            loaded = v0;
        }
        return current;
    }

    static Typeface load(Context p1, String p2) {  // source line ~55
        lastError = null;
        // try, on RuntimeException -> L89
        switch (p2.hashCode()) { case -851256601: goto L41; case 3143218: goto L35; case 3194657: goto L29; case 3443631: goto L23; case 103716886: goto L17; case 106642798: goto L11; }
        goto L47;
      L11:
        if (p2.equals("phone")) {
            p2 = 0;
            goto L48;
          L17:
            if (!p2.equals("jetbrains")) goto L47;
            p2 = 1;
            goto L48;
          L23:
            if (!p2.equals("plex")) goto L47;
            p2 = 2;
            goto L48;
          L29:
            if (!p2.equals("hack")) goto L47;
            p2 = 5;
            goto L48;
          L35:
            if (!p2.equals("fira")) goto L47;
            p2 = 4;
            goto L48;
          L41:
            if (!p2.equals("ubuntu")) goto L47;
            p2 = 3;
        } else {
          L47:
            p2 = -1;
        }
      L48:
        if (p2 != 0) {
            if (p2 != 1) {
                if (p2 != 2) {
                    if (p2 != 3) {
                        if (p2 != 4) {
                            if (p2 != 5) {
                                return Typeface.MONOSPACE;
                            }
                            return p1.getResources().getFont(0x7f030001);
                        }
                        return p1.getResources().getFont(0x7f030000);
                    }
                    return p1.getResources().getFont(0x7f030004);
                }
                return p1.getResources().getFont(0x7f030002);
            }
            return p1.getResources().getFont(0x7f030003);
        }
        return phone();
        // catch (RuntimeException):
      L89:
        p1 = <caught>;
        p2 = p1.getClass().getSimpleName();
        if (p1.getMessage() == 0) {
            p1 = "";
        } else {
            p1 = ": " + p1.getMessage();
        }
        lastError = "" + p2 + p1;
        return Typeface.MONOSPACE;
    }

    private static Typeface phone() {  // source line ~73
        v0 = ", using the system font";
        v2 = phoneLoc();
        if (v2 != 0) {
            v3 = new File(v2[0], "DroidSans.ttf");
            // try, on RuntimeException -> L26
            if (v3.canRead()) {
                v0 = Typeface.createFromFile(v3);
                return v0;
            }
            lastError = "can't read " + String.valueOf(v3) + ", using the system font";
            goto L39;
            // catch (RuntimeException):
          L26:
            v1 = <caught>;
            lastError = "phone font: " + v1.getClass().getSimpleName() + v0;
        }
      L39:
        return Typeface.DEFAULT;
    }

    private static String[] phoneLoc() {  // source line ~88
        v1 = new File("/data/app_fonts/" + Process.myUserHandle().hashCode() + "/sans.loc");
        // try, on Exception -> L53
        v3 = new FileReader(v1);
        v2 = new BufferedReader(v3);
        // try, on any -> L47
        v1 = v2.readLine();
        if (v1 == 0) {
            // try, on Exception -> L53
            v2.close();
            return null;
        }
        // try, on any -> L47
        v3 = v1.indexOf(35);
        if (v3 < 0) {
            v1 = {v1.trim(), null};
        } else {
            v4 = v1.substring(0, v3).trim();
            v1 = {v4, v1.substring(v3 + 1).trim()};
        }
        // try, on Exception -> L53
        v2.close();
        return v1;
        // catch (finally):
      L47:
        v1 = <caught>;
        // try, on any -> L50
        v2.close();
        goto L52;
        // catch (finally):
      L50:
        v2 = <caught>;
        // try, on Exception -> L53
        v1.addSuppressed(v2);
      L52:
        throw v1;
        // catch (Exception):
      L53:
        return null;
    }

    static String phoneName() {  // source line ~103
        v0 = phoneLoc();
        if (v0 == 0) {
            return "system default";
        }
        v2 = v0[1];
        if (v2 != 0) {
            if (!v2.isEmpty()) {
                return v0[1].replace(" Latin", "");
            }
        }
        v1 = new File(v0[0]);
        return v1.getName().replace("_", " ");
    }

    static void reset() {  // source line ~52
        loaded = null;
        return;
    }
}
