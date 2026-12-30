class Car.1 extends BroadcastReceiver {
    final Car this$0;

     void <init>(Car p1) {  // source line ~53
        this$0 = p1;
        super();
        return;
    }

    public void onReceive(Context p1, Intent p2) {  // source line ~56
        // try, on RuntimeException -> L95
        p1 = (BluetoothDevice) p2.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
        if (p1 == 0) {
            return;
        }
        if ("android.bluetooth.device.action.BATTERY_LEVEL_CHANGED".equals(p2.getAction())) {
            p2 = p2.getIntExtra("android.bluetooth.device.extra.BATTERY_LEVEL", -1);
            if (p2 >= 0) {
                if (this$0.devices != 0) {
                    this$0.devices.onBattery(p1, p2);
                }
            }
            return;
        }
        p2 = "android.bluetooth.device.action.ACL_CONNECTED".equals(p2.getAction());
        if (p2 != 0) {
            if (p1.getBondState() != 12) {
                return;
            }
        }
        if (p2 == 0) {
            if (p1.getBondState() != 12) {
                v0 = this$0.carAddresses;
                if (!v0.contains(p1.getAddress())) {
                    return;
                }
            }
        }
        v0 = this$0.inCar();
        if (p2 != 0) {
            if (!Car.isCar(p1)) goto L70;
            v1 = this$0.carAddresses;
            v1.add(p1.getAddress());
        } else {
            v1 = this$0.carAddresses;
            v1.remove(p1.getAddress());
        }
      L70:
        if (v0 != this$0.inCar()) {
            v0 = this$0.listener;
            v0.onCarChanged(this$0.inCar());
        }
        if (this$0.devices != 0) {
            if (p2 != 0) {
                this$0.devices.onConnected(p1);
            } else {
                this$0.devices.onDisconnected(p1);
            }
        }
        // catch (RuntimeException):
      L95:
        return;
    }
}

class Car.2 extends Object implements BluetoothProfile.ServiceListener {
    final Car this$0;
    final BluetoothAdapter val$a;

     void <init>(Car p1, BluetoothAdapter p2) {  // source line ~107
        this$0 = p1;
        val$a = p2;
        super();
        return;
    }

    public void onServiceConnected(int p1, BluetoothProfile p2) {  // source line ~110
        // try, on RuntimeException -> L34
        v0 = this$0.inCar();
        v1 = p2.getConnectedDevices().iterator();
      L7:
        if (v1.hasNext()) {
            v2 = (BluetoothDevice) v1.next();
            if (!Car.isCar(v2)) continue L7;
            v3 = this$0.carAddresses;
            v3.add(v2.getAddress());
            continue L7;
        }
        if (v0 != this$0.inCar()) {
            v0 = this$0.listener;
            v0.onCarChanged(this$0.inCar());
        }
        // catch (RuntimeException):
      L34:
        // try, on RuntimeException -> L36
        val$a.closeProfileProxy(p1, p2);
        // catch (RuntimeException):
      L36:
        return;
    }

    public void onServiceDisconnected(int p1) {  // source line ~0
        return;
    }
}

class Car.DeviceListener extends Object {

    public abstract void onBattery(BluetoothDevice p1, int p2) {  // source line ~0
    ;
    }

    public abstract void onConnected(BluetoothDevice p1) {  // source line ~0
    ;
    }

    public abstract void onDisconnected(BluetoothDevice p1) {  // source line ~0
    ;
    }
}

class Car.Listener extends Object {

    public abstract void onCarChanged(boolean p1) {  // source line ~0
    ;
    }
}

class Car extends Object {
    static final String ACTION_BATTERY = "android.bluetooth.device.action.BATTERY_LEVEL_CHANGED";
    static final String EXTRA_BATTERY = "android.bluetooth.device.extra.BATTERY_LEVEL";
    private final Set carAddresses;
    private final Context ctx;
    private Car.DeviceListener devices;
    private final Car.Listener listener;
    private final BroadcastReceiver receiver;
    private boolean registered;

     void <init>(Context p1, Car.Listener p2) {  // source line ~43
        super();
        v0 = new HashSet();
        carAddresses = v0;
        registered = false;
        v0 = new Car.1(this);
        receiver = v0;
        ctx = p1.getApplicationContext();
        listener = p2;
        return;
    }

    static int battery(BluetoothDevice p1) {  // source line ~125
        v0 = -1;
        // try, on Exception -> L13, LinkageError -> L13
        p1 = BluetoothDevice.class.getMethod("getBatteryLevel", null).invoke(p1, null);
        if ((p1 instanceof Integer)) {
            v0 = ((Integer) p1).intValue();
        }
        // catch (Exception | LinkageError):
      L13:
        return v0;
    }

    private void checkConnected(int p1) {  // source line ~104
        // try, on RuntimeException -> L19
        v0 = (BluetoothManager) ctx.getSystemService("bluetooth");
        if (v0 == 0) {
            v0 = 0;
        } else {
            v0 = v0.getAdapter();
        }
        if (v0 != 0) {
            if (!v0.isEnabled()) {
            } else {
                v2 = new Car.2(this, v0);
                v0.getProfileProxy(ctx, v2, p1);
            }
        }
        // catch (RuntimeException):
      L19:
        return;
    }

    private static boolean isCar(BluetoothDevice p1) {  // source line ~159
        p1 = p1.getName();
        if (p1 == 0) {
            return false;
        }
        p1 = p1.toLowerCase(Locale.ROOT);
        v1 = Config.CAR_BLUETOOTH_NAMES;
        v2 = v1.length;
        v3 = 0;
      L11:
        if (v3 < v2) {
            if (p1.contains(v1[v3].toLowerCase(Locale.ROOT))) {
                return true;
            }
            v3 = v3 + 1;
            continue L11;
        }
        return false;
    }

    static String kind(BluetoothDevice p1) {  // source line ~135
        // try, on RuntimeException -> L46
        p1 = p1.getBluetoothClass();
        if (p1 == 0) {
            return "";
        }
        v1 = p1.getDeviceClass();
        if (v1 != 1028) {
            if (v1 != 1032) {
                if (v1 != 1044) {
                    if (v1 == 1048) goto L44;
                    if (v1 != 1056) {
                        p1 = p1.getMajorDeviceClass();
                        if (p1 != 256) {
                            if (p1 != 512) {
                                if (p1 != 1024) {
                                    if (p1 != 1280) {
                                        if (p1 != 1792) {
                                            return "";
                                        }
                                        return "watch";
                                    }
                                    return "keyboard / mouse";
                                }
                                return "audio";
                            }
                            return "phone";
                        }
                        return "computer";
                    }
                    return "car";
                }
                return "speaker";
            }
        }
      L44:
        return "headphones";
        // catch (RuntimeException):
      L46:
        return "";
    }

     boolean inCar() {  // source line ~51
        return carAddresses.isEmpty() ^ 1;
    }

     void setDeviceListener(Car.DeviceListener p1) {  // source line ~39
        devices = p1;
        return;
    }

     void start() {  // source line ~81
        if (registered != 0) {
            return;
        }
        // try, on RuntimeException -> L24
        v2 = new IntentFilter();
        v2.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        v2.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        v2.addAction("android.bluetooth.device.action.BATTERY_LEVEL_CHANGED");
        if (Build.VERSION.SDK_INT >= 33) {
            ctx.registerReceiver(receiver, v2, 2);
        } else {
            ctx.registerReceiver(receiver, v2);
        }
        registered = true;
        // catch (RuntimeException):
      L24:
        checkConnected(2);
        checkConnected(1);
        return;
    }

     void stop() {  // source line ~96
        if (registered == 0) {
            return;
        }
        // try, on RuntimeException -> L6
        ctx.unregisterReceiver(receiver);
        // catch (RuntimeException):
      L6:
        registered = false;
        return;
    }
}
