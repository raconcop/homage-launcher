class Usage.Day extends Object {
     long firstUse;
    final long[] hourMs;
     int opens;
    final List top;
     long totalMs;
     int unlocks;

     void <init>() {  // source line ~36
        super();
        hourMs = new long[24];
        v0 = new ArrayList();
        top = v0;
        return;
    }
}

class Usage.Running extends Object {
     long lastUsed;
     String pkg;
     boolean service;
     String state;
     long todayMs;

     void <init>() {  // source line ~29
        super();
        return;
    }
}

class Usage extends Object {
    static final long RECENT_MS = 1800000;

    private void <init>() {  // source line ~43
        super();
        return;
    }

    private static void add(Usage.Day p1, Map p2, String p3, long p4, long p5) {  // source line ~98
        if (p5 <= p4) {
            return;
        }
        v0 = λ lambda$add$2();
        p2 = (long[]) p2.computeIfAbsent(p3, v0);
        p2[0] = p2[0] + (p5 - p4);
        p2 = Calendar.getInstance();
      L15:
        if (p4 < p5) {
            p2.setTimeInMillis(p4);
            v0 = p2.get(11);
            p2.set(12, 0);
            p2.set(13, 0);
            p2.set(14, 0);
            v1 = Math.min(p5, p2.getTimeInMillis() + 3600000L);
            v3 = p1.hourMs;
            v3[v0] = v3[v0] + (v1 - p4);
            p4 = v1;
            continue L15;
        }
        return;
    }

    static Usage.Day day(Context p1, long p2, long p3, String p4) {  // source line ~62
        v7 = new Usage.Day();
        v10 = ((UsageStatsManager) p1.getSystemService("usagestats")).queryEvents(p2, p3);
        v11 = new HashMap();
        v12 = new HashMap();
        v13 = new UsageEvents.Event();
        v14 = 0;
      L19:
        if (v10.hasNextEvent()) {
            v10.getNextEvent(v13);
            v2 = v13.getPackageName();
            v0 = v13.getEventType();
            v5 = v13.getTimeStamp();
            if (v0 == 18) {
                v7.unlocks = v7.unlocks + 1;
                if (v7.firstUse != 0L) continue L19;
                v7.firstUse = v5;
                continue L19;
            }
            if (v0 == 1) {
                if (!v2.equals(v14)) {
                    v0 = λ lambda$day$0();
                    v0 = (long[]) v12.computeIfAbsent(v2, v0);
                    v0[1] = v0[1] + 1L;
                }
                v11.put(v2, Long.valueOf(v5));
                v14 = v2;
                continue L19;
            }
            if (v0 != 2) {
                if (v0 != 23) continue L19;
            }
            v0 = (Long) v11.remove(v2);
            if (v0 == 0) continue L19;
            v3 = v0.longValue();
            add(v7, v12, v2, v3, v5);
            continue L19;
        }
        v10 = v11.entrySet().iterator();
      L77:
        if (v10.hasNext()) {
            v0 = (Map.Entry) v10.next();
            v2 = (String) v0.getKey();
            v3 = ((Long) v0.getValue()).longValue();
            add(v7, v12, v2, v3, p3);
            continue L77;
        }
        v0 = new ArrayList(v12.entrySet());
        v1 = λ lambda$day$1();
        Collections.sort(v0, v1);
        v0 = v0.iterator();
      L106:
        if (v0.hasNext()) {
            v1 = (Map.Entry) v0.next();
            if (((String) v1.getKey()).equals(p4)) continue L106;
            if (((long[]) v1.getValue())[0] < 1000L) {
                continue L106;
            }
            v5 = v7.totalMs;
            v7.totalMs = v5 + ((long[]) v1.getValue())[0];
            v5 = (long) v7.opens;
            v7.opens = (int) (v5 + ((long[]) v1.getValue())[1]);
            v2 = v7.top;
            v5 = (String) v1.getKey();
            v4 = String.valueOf(((long[]) v1.getValue())[0]);
            v2.add({v5, v4, String.valueOf(((long[]) v1.getValue())[1])});
            continue L106;
        }
        return v7;
    }

    static boolean hasAccess(Context p1) {  // source line ~47
        v0 = 0;
        // try, on RuntimeException -> L14
        v1 = (AppOpsManager) p1.getSystemService("appops");
        v3 = Process.myUid();
        if (v1.unsafeCheckOpNoThrow("android:get_usage_stats", v3, p1.getPackageName()) == 0) {
            v0 = 1;
        }
        // catch (RuntimeException):
      L14:
        return v0;
    }

    static long[] lambda$add$2(String p1) {  // source line ~98
        return new long[2];
    }

    static long[] lambda$day$0(String p1) {  // source line ~76
        return new long[2];
    }

    static int lambda$day$1(Map.Entry p1, Map.Entry p2) {  // source line ~86
        v1 = ((long[]) p2.getValue())[0];
        return Long.compare(v1, ((long[]) p1.getValue())[0]);
    }

    static int lambda$running$3(Usage.Running p1, Usage.Running p2) {  // source line ~155
        return Long.compare(p2.lastUsed, p1.lastUsed);
    }

    static long midnight(int p1) {  // source line ~54
        v0 = Calendar.getInstance();
        v0.set(11, 0);
        v0.set(12, 0);
        v0.set(13, 0);
        v0.set(14, 0);
        v0.add(6, -p1);
        return v0.getTimeInMillis();
    }

    private static Usage.Running r(Map p1, String p2) {  // source line ~160
        v0 = (Usage.Running) p1.get(p2);
        if (v0 == 0) {
            v0 = new Usage.Running();
            v0.pkg = p2;
            p1.put(p2, v0);
        }
        return v0;
    }

    static List running(Context p1, Set p2, Set p3, String p4) {  // source line ~112
        v0 = System.currentTimeMillis();
        v3 = Math.min(midnight(0), v0 - 21600000L);
        v3 = ((UsageStatsManager) p1.getSystemService("usagestats")).queryEvents(v3, v0);
        v4 = new HashMap();
        v5 = new HashMap();
        v6 = new HashMap();
        v7 = new UsageEvents.Event();
        v8 = midnight(0);
        v11 = 0;
      L27:
        if (v3.hasNextEvent()) {
            v3.getNextEvent(v7);
            v12 = v7.getPackageName();
            v14 = v7.getEventType();
            p1 = v3;
            v2 = v7.getTimeStamp();
            if (v14 == 1) {
                r(v4, v12).lastUsed = v2;
                v6.put(v12, Long.valueOf(v2));
                v17 = v0;
                v11 = v12;
            } else {
                if (v14 != 2) {
                    if (v14 == 23) {
                        goto L72;
                    }
                    if (v14 == 19) {
                        v3 = new Usage..ExternalSyntheticLambda0();
                        v5.merge(v12, Integer.valueOf(1), v3);
                    } else {
                        if (v14 == 20) {
                            v3 = new Usage..ExternalSyntheticLambda0();
                            v5.merge(v12, Integer.valueOf(-1), v3);
                        }
                    }
                    v17 = v0;
                } else {
                  L72:
                    v13 = r(v4, v12);
                    v15 = v11;
                    v13.lastUsed = Math.max(v13.lastUsed, v2);
                    v10 = (Long) v6.remove(v12);
                    if (v10 != 0) {
                        if (v2 <= v8) goto L95;
                        v17 = v0;
                        v0 = v13.todayMs;
                        v13.todayMs = v0 + (v2 - Math.max(v10.longValue(), v8));
                    } else {
                      L95:
                        v17 = v0;
                    }
                    v10 = v15;
                    if (v12.equals(v10)) {
                        if (v14 != 2) goto L104;
                        v11 = 0;
                    } else {
                      L104:
                        v11 = v10;
                    }
                }
            }
            v3 = p1;
            v0 = v17;
            continue L27;
        }
        v17 = v0;
        v10 = v11;
        v0 = v6.entrySet().iterator();
      L115:
        if (v0.hasNext()) {
            v1 = (Map.Entry) v0.next();
            v2 = r(v4, (String) v1.getKey());
            v6 = v2.todayMs;
            v2.todayMs = v6 + (v17 - Math.max(((Long) v1.getValue()).longValue(), v8));
            continue L115;
        }
        v0 = p3.iterator();
      L140:
        if (v0.hasNext()) {
            r(v4, (String) v0.next());
            continue L140;
        }
        v0 = new ArrayList();
        v1 = v4.values().iterator();
      L154:
        if (v1.hasNext()) {
            v2 = (Usage.Running) v1.next();
            if (v2.pkg.equals(p4)) {
                continue L154;
            }
            v3 = v2.pkg;
            if (((Integer) v5.getOrDefault(v3, Integer.valueOf(0))).intValue() <= 0) {
                if (p3.contains(v2.pkg)) {
                    goto L185;
                }
                v3 = 0;
            } else {
              L185:
                v3 = 1;
            }
            if (v2.lastUsed > 0L) {
                if ((v17 - v2.lastUsed) >= 1800000L) goto L197;
                v7 = 1;
            } else {
              L197:
                v7 = 0;
            }
            v8 = v2.pkg.equals(v10);
            if (v8 == 0) {
                if (v3 == 0) {
                    if (v7 == 0) {
                        continue L154;
                    }
                }
            }
            if (!p2.contains(v2.pkg)) {
                if (v3 == 0) {
                    continue L154;
                }
            }
            v2.service = v3;
            if (v8 != 0) {
                v3 = "on screen";
            } else {
                if (v3 != 0) {
                    v3 = "background service";
                } else {
                    v3 = "in memory";
                }
            }
            v2.state = v3;
            v0.add(v2);
            continue L154;
        }
        v1 = λ lambda$running$3();
        Collections.sort(v0, v1);
        return v0;
    }
}
