class DnsGuard.1 extends ConnectivityManager.NetworkCallback {
    final ConnectivityManager val$cm;
    final Context val$ctx;
    final SharedPreferences val$prefs;
    final Handler val$ui;

     void <init>(Handler p1, Context p2, ConnectivityManager p3, SharedPreferences p4) {  // source line ~43
        val$ui = p1;
        val$ctx = p2;
        val$cm = p3;
        val$prefs = p4;
        super();
        return;
    }

    static void lambda$onAvailable$0(Context p1, ConnectivityManager p2, Network p3, SharedPreferences p4) {  // source line ~45
        DnsGuard.check(p1, p2, p3, p4);
        return;
    }

    static void lambda$onLost$1(Context p1, SharedPreferences p2) {  // source line ~48
        DnsGuard.restore(p1, p2);
        return;
    }

    public void onAvailable(Network p1) {  // source line ~45
        v3 = λ lambda$onAvailable$0(val$ctx, val$cm, p1, val$prefs);
        val$ui.postDelayed(v3, 10000L);
        return;
    }

    public void onLost(Network p1) {  // source line ~48
        v1 = λ lambda$onLost$1(val$ctx, val$prefs);
        val$ui.post(v1);
        return;
    }
}

class DnsGuard extends Object {
    private static boolean started;

    static void <clinit>() {  // source line ~0
        return;
    }

    private void <init>() {  // source line ~28
        super();
        return;
    }

    private static void check(Context p1, ConnectivityManager p2, Network p3, SharedPreferences p4) {  // source line ~57
        // try, on RuntimeException -> L39
        p2 = p2.getNetworkCapabilities(p3);
        if (p2 != 0) {
            if (p2.hasCapability(16)) {
            } else {
                p2 = Settings.Global.getString(p1.getContentResolver(), "private_dns_mode");
                p3 = Settings.Global.getString(p1.getContentResolver(), "private_dns_specifier");
                if ("hostname".equals(p2)) {
                    if (p3 != 0) {
                        if (p3.isEmpty()) {
                        } else {
                            if (Settings.Global.putString(p1.getContentResolver(), "private_dns_mode", "opportunistic") != 0) {
                                p4.edit().putString("restore_host", p3).apply();
                            }
                        }
                    }
                }
            }
        }
        // catch (RuntimeException):
      L39:
        return;
    }

    private static void restore(Context p1, SharedPreferences p2) {  // source line ~70
        v1 = p2.getString("restore_host", null);
        if (v1 == 0) {
            return;
        }
        // try, on RuntimeException -> L28
        if ("opportunistic".equals(Settings.Global.getString(p1.getContentResolver(), "private_dns_mode")) != 0) {
            Settings.Global.putString(p1.getContentResolver(), "private_dns_specifier", v1);
            Settings.Global.putString(p1.getContentResolver(), "private_dns_mode", "hostname");
        }
        p2.edit().remove("restore_host").apply();
        // catch (RuntimeException):
      L28:
        return;
    }

    static declared_synchronized void start(Context p1) {  // source line ~31
        v0 = DnsGuard.class;
        monitor-enter(v0);
        // try, on any -> L36
        if (started == 0) {
            started = true;
            p1 = p1.getApplicationContext();
            v2 = (ConnectivityManager) p1.getSystemService("connectivity");
            if (v2 == 0) {
                monitor-exit(v0);
                return;
            }
            // try, on any -> L36
            v3 = new Handler(Looper.getMainLooper());
            v5 = new NetworkRequest.Builder();
            v4 = p1.getSharedPreferences("dnsguard", 0);
            // try, on RuntimeException -> L32, any -> L36
            v1 = v5.addTransportType(1).build();
            v5 = new DnsGuard.1(v3, p1, v2, v4);
            v2.registerNetworkCallback(v1, v5, v3);
            // catch (RuntimeException):
          L32:
            monitor-exit(v0);
            return;
        }
        monitor-exit(v0);
        return;
        // catch (finally):
      L36:
        p1 = <caught>;
        monitor-exit(v0);
        throw p1;
    }
}
