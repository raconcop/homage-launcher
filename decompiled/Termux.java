class Termux.Result extends Object {
     int err;
     String errmsg;
     int exitCode;
     String stderr;
     String stdout;

     void <init>() {  // source line ~24
        super();
        stdout = "";
        stderr = "";
        errmsg = "";
        exitCode = -1;
        err = -1;
        return;
    }
}

class Termux extends Object {
    static final String ACTION_RESULT = "com.homage.term.TERMUX_RESULT";
    static final String BASH = "/data/data/com.termux/files/usr/bin/bash";
    static final String HOME = "/data/data/com.termux/files/home";
    static final String PERMISSION = "com.termux.permission.RUN_COMMAND";
    static final String PKG = "com.termux";

    private void <init>() {  // source line ~16
        super();
        return;
    }

    static boolean installed(Context p1) {  // source line ~30
        // try, on Exception -> L7
        p1.getPackageManager().getPackageInfo("com.termux", 0);
        return true;
        // catch (Exception):
      L7:
        return false;
    }

    static Termux.Result parse(Intent p1) {  // source line ~50
        v0 = new Termux.Result();
        p1 = p1.getBundleExtra("result");
        if (p1 == 0) {
            v0.errmsg = "no result from Termux";
            return v0;
        }
        v0.stdout = strip(p1.getString("stdout", ""));
        v0.stderr = strip(p1.getString("stderr", ""));
        v0.exitCode = p1.getInt("exitCode", -1);
        v0.err = p1.getInt("err", -1);
        v0.errmsg = p1.getString("errmsg", "");
        return v0;
    }

    static void run(Context p1, String p2, int p3) {  // source line ~35
        v0 = new Intent("com.termux.RUN_COMMAND");
        v0.setClassName("com.termux", "com.termux.app.RunCommandService");
        v0.putExtra("com.termux.RUN_COMMAND_PATH", "/data/data/com.termux/files/usr/bin/bash");
        v0.putExtra("com.termux.RUN_COMMAND_ARGUMENTS", {"-lc", "export TERM=dumb NO_COLOR=1; " + p2});
        v0.putExtra("com.termux.RUN_COMMAND_WORKDIR", "/data/data/com.termux/files/home");
        v0.putExtra("com.termux.RUN_COMMAND_BACKGROUND", true);
        v0.putExtra("com.termux.RUN_COMMAND_COMMAND_LABEL", "homage-term: " + p2);
        p2 = new Intent("com.homage.term.TERMUX_RESULT");
        p2 = p2.setPackage(p1.getPackageName()).putExtra("id", p3);
        if (Build.VERSION.SDK_INT >= 31) {
            v1 = 0x2000000;
        } else {
            v1 = 0;
        }
        v0.putExtra("com.termux.RUN_COMMAND_PENDING_INTENT", PendingIntent.getBroadcast(p1, p3, p2, v1 | 0x8000000));
        p1.startForegroundService(v0);
        return;
    }

    static String strip(String p1) {  // source line ~63
        if (p1 == 0) {
            return "";
        }
        p1 = p1.replaceAll("\u001b\\[[0-9;?]*[ -/]*[@-~]", "").replaceAll("\u001b\\][^\u0007]*\u0007", "");
      L9:
        if (p1.endsWith("\n")) {
            p1 = p1.substring(0, p1.length() - 1);
            continue L9;
        }
        return p1;
    }
}
