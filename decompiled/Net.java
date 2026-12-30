class Net.1 extends ConnectivityManager.NetworkCallback {
    final Net this$0;

     void <init>(Net p1, int p2) {  // source line ~64
        this$0 = p1;
        super(p2);
        return;
    }

    public void onAvailable(Network p1) {  // source line ~65
        this$0.available(p1);
        return;
    }

    public void onCapabilitiesChanged(Network p1, NetworkCapabilities p2) {  // source line ~66
        this$0.caps.put(p1, p2);
        return;
    }

    public void onLinkPropertiesChanged(Network p1, LinkProperties p2) {  // source line ~67
        this$0.links.put(p1, p2);
        return;
    }

    public void onLost(Network p1) {  // source line ~68
        this$0.lost(p1);
        return;
    }
}

class Net.2 extends ConnectivityManager.NetworkCallback {
    final Net this$0;

     void <init>(Net p1) {  // source line ~69
        this$0 = p1;
        super();
        return;
    }

    public void onAvailable(Network p1) {  // source line ~70
        this$0.available(p1);
        return;
    }

    public void onCapabilitiesChanged(Network p1, NetworkCapabilities p2) {  // source line ~71
        this$0.caps.put(p1, p2);
        return;
    }

    public void onLinkPropertiesChanged(Network p1, LinkProperties p2) {  // source line ~72
        this$0.links.put(p1, p2);
        return;
    }

    public void onLost(Network p1) {  // source line ~73
        this$0.lost(p1);
        return;
    }
}

class Net.Listener extends Object {

    public abstract void onWifiConnected(Net.Wifi p1) {  // source line ~0
    ;
    }

    public abstract void onWifiDisconnected(Net.Wifi p1, String p2) {  // source line ~0
    ;
    }
}

class Net.Wifi extends Object {
     String band;
     String gateway;
     boolean internet;
     String ip;
     int mbps;
     boolean metered;
     String name;
     int rssi;
     String security;
     boolean signIn;
     long since;
     String standard;

     void <init>() {  // source line ~31
        super();
        name = "wifi";
        band = "";
        standard = "";
        security = "";
        ip = "";
        gateway = "";
        rssi = 0x80000000;
        mbps = -1;
        return;
    }
}

class Net extends Object {
    private static final long SETTLE_MS = 3000;
    private ConnectivityManager.NetworkCallback callback;
    private final Map caps;
    private final ConnectivityManager cm;
    private final Map links;
    private Net.Listener listener;
    private boolean started;
    private final long startedAt;
    private final Handler ui;
    private final Map up;

     void <init>(Context p1) {  // source line ~47
        super();
        v0 = new Handler(Looper.getMainLooper());
        ui = v0;
        v0 = new HashMap();
        up = v0;
        v0 = new HashMap();
        caps = v0;
        v0 = new HashMap();
        links = v0;
        started = false;
        startedAt = System.currentTimeMillis();
        cm = (ConnectivityManager) p1.getApplicationContext().getSystemService("connectivity");
        return;
    }

    private void available(Network p1) {  // source line ~96
        if ((System.currentTimeMillis() - startedAt) < 2000L) {
            v0 = 1;
        } else {
            v0 = 0;
        }
        v1 = ui;
        v2 = λ lambda$available$0$com-homage-term-Net(this, p1, v0);
        if (v0 != 0) {
            v4 = 0;
        } else {
            v4 = 3000;
        }
        v1.postDelayed(v2, v4);
        return;
    }

    private Net.Wifi describe(Network p1) {  // source line ~131
        v0 = new Net.Wifi();
        v1 = (NetworkCapabilities) caps.get(p1);
        if (v1 == 0) {
            v1 = cm.getNetworkCapabilities(p1);
        }
        v2 = (LinkProperties) links.get(p1);
        if (v2 == 0) {
            v2 = cm.getLinkProperties(p1);
        }
        if (v1 != 0) {
            v0.internet = v1.hasCapability(16);
            v0.signIn = v1.hasCapability(17);
            v0.metered = v1.hasCapability(11) ^ 1;
            if ((v1.getTransportInfo() instanceof WifiInfo)) {
                wifiInfo(v0, (WifiInfo) v1.getTransportInfo());
            }
        }
        if (v2 != 0) {
            v3 = v2.getLinkAddresses().iterator();
          L45:
            if (v3.hasNext()) {
                p1 = (LinkAddress) v3.next();
                if (!(p1.getAddress() instanceof Inet4Address)) continue L45;
                v0.ip = p1.getAddress().getHostAddress();
            }
            v3 = v2.getRoutes().iterator();
          L64:
            if (v3.hasNext()) {
                p1 = (RouteInfo) v3.next();
                if (!p1.isDefaultRoute()) continue L64;
                if (!(p1.getGateway() instanceof Inet4Address)) continue L64;
                v0.gateway = p1.getGateway().getHostAddress();
            }
        }
        return v0;
    }

    private String fallback() {  // source line ~117
        // try, on RuntimeException -> L38
        v0 = cm.getActiveNetwork();
        if (v0 == 0) {
            v1 = 0;
        } else {
            v1 = cm.getNetworkCapabilities(v0);
        }
        if (v1 == 0) {
            return "offline";
        }
        if (v1.hasTransport(1)) {
            return "another wifi";
        }
        if (v1.hasTransport(0)) {
            return "mobile data";
        }
        if (v1.hasTransport(3)) {
            return "ethernet";
        }
        if (v1.hasTransport(4)) {
            return "vpn";
        }
        return "another network";
        // catch (RuntimeException):
      L38:
        return "?";
    }

    private void lost(Network p1) {  // source line ~107
        v0 = (Net.Wifi) up.remove(p1);
        caps.remove(p1);
        links.remove(p1);
        if (v0 == 0) {
            return;
        }
        v1 = λ lambda$lost$1$com-homage-term-Net(this, v0);
        ui.postDelayed(v1, 1500L);
        return;
    }

    static String signal(int p1) {  // source line ~186
        if (p1 == 0x80000000) {
            return "";
        }
        if (p1 >= -55) {
            p1 = "excellent";
        } else {
            if (p1 >= -67) {
                p1 = "good";
            } else {
                if (p1 >= -75) {
                    p1 = "fair";
                } else {
                    p1 = "weak";
                }
            }
        }
        return p1;
    }

    private static void wifiInfo(Net.Wifi p1, WifiInfo p2) {  // source line ~152
        v0 = p2.getSSID();
        if (v0 != 0) {
            if (v0.contains("unknown ssid") == 0) {
                p1.name = v0.replaceAll("^\"|\"$", "");
            }
        }
        p1.rssi = p2.getRssi();
        p1.mbps = p2.getLinkSpeed();
        v0 = p2.getFrequency();
        if (v0 > 0) {
            if (v0 < 3000) {
                v0 = "2.4 GHz";
            } else {
                if (v0 < 5925) {
                    v0 = "5 GHz";
                } else {
                    v0 = "6 GHz";
                }
            }
            p1.band = v0;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            switch (p2.getWifiStandard()) { case 4: goto L51; case 5: goto L48; case 6: goto L46; case 7: goto L44; case 8: goto L41; }
            goto L53;
          L41:
            p1.standard = "Wi-Fi 7";
            goto L53;
          L44:
            p1.standard = "Wi-Fi 6E";
            goto L53;
          L46:
            p1.standard = "Wi-Fi 6";
            goto L53;
          L48:
            p1.standard = "Wi-Fi 5";
            goto L53;
          L51:
            p1.standard = "Wi-Fi 4";
          L53:
            if ("6 GHz".equals(p1.band)) {
                if ("Wi-Fi 6".equals(p1.standard)) {
                    p1.standard = "Wi-Fi 6E";
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            p2 = p2.getCurrentSecurityType();
            if (p2 != 9) {
                switch (p2) { case 0: goto L83; case 1: goto L80; case 2: goto L77; case 3,5: goto L86; case 4: goto L74; case 6: goto L71; }
                goto L88;
              L71:
                p1.security = "enhanced open";
                goto L88;
              L74:
                p1.security = "WPA3";
                goto L88;
              L77:
                p1.security = "WPA2";
                goto L88;
              L80:
                p1.security = "WEP";
                goto L88;
              L83:
                p1.security = "open";
            } else {
              L86:
                p1.security = "enterprise";
            }
        }
      L88:
        return;
    }

     void lambda$available$0$com-homage-term-Net(Network p1, boolean p2) {  // source line ~98
        if (!caps.containsKey(p1)) {
            if (cm.getNetworkCapabilities(p1) == 0) {
                return;
            }
        }
        v0 = describe(p1);
        v1 = System.currentTimeMillis();
        if (p2 != 0) {
            v3 = 0;
        } else {
            v3 = 3000;
        }
        v0.since = v1 - v3;
        up.put(p1, v0);
        if (p2 == 0) {
            v5 = listener;
            if (v5 != 0) {
                v5.onWifiConnected(v0);
            }
        }
        return;
    }

     void lambda$lost$1$com-homage-term-Net(Net.Wifi p1) {  // source line ~111
        v0 = listener;
        if (v0 != 0) {
            v0.onWifiDisconnected(p1, fallback());
        }
        return;
    }

     void start(Net.Listener p1) {  // source line ~59
        listener = p1;
        if (started == 0) {
            if (cm == 0) {
            } else {
                started = true;
                v0 = new NetworkRequest.Builder();
                v0 = v0.addTransportType(1).build();
                if (Build.VERSION.SDK_INT >= 31) {
                    v1 = new Net.1(this, 1);
                } else {
                    v1 = new Net.2(this);
                }
                // try, on RuntimeException -> L26
                cm.registerNetworkCallback(v0, v1, ui);
                callback = v1;
            }
        }
        // catch (RuntimeException):
      L26:
        return;
    }

     void stop() {  // source line ~81
        listener = null;
        ui.removeCallbacksAndMessages(null);
        v1 = callback;
        if (v1 != 0) {
            // try, on RuntimeException -> L8
            cm.unregisterNetworkCallback(v1);
        }
        // catch (RuntimeException):
      L8:
        callback = null;
        started = false;
        return;
    }
}
