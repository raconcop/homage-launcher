class Apps.App extends Object {
    final ComponentName component;
    final String key;
    final String label;
    final String pkg;

     void <init>(String p1, String p2, ComponentName p3) {  // source line ~24
        super();
        label = p1;
        pkg = p2;
        component = p3;
        key = Apps.normalize(p1);
        return;
    }
}

class Apps extends Object {
    private final List apps;
    final Map original;
    final Map renames;

     void <init>() {  // source line ~16
        super();
        v0 = new ArrayList();
        apps = v0;
        v0 = new HashMap();
        renames = v0;
        v0 = new HashMap();
        original = v0;
        return;
    }

    static int lambda$reload$0(Apps.App p1, Apps.App p2) {  // source line ~59
        return p1.label.compareToIgnoreCase(p2.label);
    }

    static String normalize(String p1) {  // source line ~105
        if (p1 == 0) {
            return "";
        }
        p1 = Normalizer.normalize(p1, Normalizer.Form.NFD);
        v1 = 0;
        v0 = new StringBuilder();
      L11:
        if (v1 < p1.length()) {
            v2 = p1.charAt(v1);
            if (Character.isLetterOrDigit(v2)) {
                v0.append(v2);
            }
            v1 = v1 + 1;
            continue L11;
        }
        p1 = v0.toString();
        return p1.toLowerCase(Locale.ROOT);
    }

    private static boolean wordStartsWith(String p1, String p2) {  // source line ~98
        p1 = p1.split("[\\s\\-_.]+");
        v0 = p1.length;
        v2 = 0;
      L6:
        if (v2 < v0) {
            if (normalize(p1[v2]).startsWith(p2)) {
                return true;
            }
            v2 = v2 + 1;
            continue L6;
        }
        return false;
    }

     List all() {  // source line ~68
        return Collections.unmodifiableList(apps);
    }

     Apps.App find(String p1) {  // source line ~90
        v0 = normalize(p1);
        v2 = 0;
        if (v0.isEmpty()) {
            return null;
        }
        v1 = apps.iterator();
      L10:
        if (v1.hasNext()) {
            v3 = (Apps.App) v1.next();
            if (!v3.key.equals(v0)) continue L10;
            return v3;
        }
        v5 = match(p1);
        if (v5.isEmpty()) {
        } else {
            v2 = (Apps.App) v5.get(0);
        }
        return v2;
    }

     List match(String p1) {  // source line ~76
        p1 = normalize(p1);
        v0 = new ArrayList();
        v1 = new ArrayList();
        if (p1.isEmpty()) {
            return v0;
        }
        v4 = apps.iterator();
      L13:
        if (v4.hasNext()) {
            v2 = (Apps.App) v4.next();
            if (!v2.key.startsWith(p1)) {
                if (wordStartsWith(v2.label, p1) != 0) {
                } else {
                    if (!v2.key.contains(p1)) continue L13;
                    v1.add(v2);
                    continue L13;
                }
            }
            v0.add(v2);
            continue L13;
        }
        v0.addAll(v1);
        return v0;
    }

     void reload(Context p1) {  // source line ~41
        // try, on RuntimeException -> L79
        v0 = p1.getPackageManager();
        v1 = new Intent("android.intent.action.MAIN");
        v2 = new ArrayList();
        v1 = v0.queryIntentActivities(v1.addCategory("android.intent.category.LAUNCHER"), 0);
        p1 = p1.getPackageName();
        v1 = v1.iterator();
      L17:
        if (v1.hasNext()) {
            v3 = (ResolveInfo) v1.next();
            if (v3.activityInfo == 0) {
                continue L17;
            }
            v4 = v3.activityInfo.packageName;
            if (p1.equals(v4)) {
                continue L17;
            }
            v5 = v3.loadLabel(v0);
            if (v5 == 0) {
                v5 = v4;
            } else {
                v5 = v5.toString().trim();
            }
            if (v5.isEmpty()) {
                v5 = v4;
            }
            v6 = new ComponentName(v4, v3.activityInfo.name);
            v7 = original;
            v7.put(v6.flattenToString(), v5);
            v7 = renames;
            v6 = (String) v7.get(v6.flattenToString());
            if (v6 != 0) {
                if (!v6.isEmpty()) {
                    v5 = v6;
                }
            }
            v7 = new ComponentName(v4, v3.activityInfo.name);
            v6 = new Apps.App(v5, v4, v7);
            v2.add(v6);
            continue L17;
        }
        p1 = λ lambda$reload$0();
        Collections.sort(v2, p1);
        apps.clear();
        apps.addAll(v2);
        // catch (RuntimeException):
      L79:
        return;
    }
}
