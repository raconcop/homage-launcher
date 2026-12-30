class Weather.Callback extends Object {

    public abstract void done(Weather.Report p1, String p2) {  // source line ~0
    ;
    }
}

class Weather.Progress extends Object {

    public abstract void step(String p1, float p2) {  // source line ~0
    ;
    }
}

class Weather.Report extends Object {
     String city;
     int code;
     String condition;
     boolean day;
     String feels;
     String hi;
     String lo;
     long locMs;
     long netMs;
     String now;
     String rain;
     boolean seattle;
     String sunset;
     String where;
     String wind;

     void <init>() {  // source line ~27
        super();
        where = "";
        city = "";
        condition = "";
        now = "";
        feels = "";
        hi = "";
        lo = "";
        rain = "";
        wind = "";
        sunset = "";
        return;
    }

     String summary() {  // source line ~33
        return now + " " + condition + "  hi " + hi + " lo " + lo + "  rain " + rain;
    }
}

class Weather extends Object {
    private static final long LOCATION_WAIT_MS = 10000;
    private static final Handler ui;

    static void <clinit>() {  // source line ~36
        v0 = new Handler(Looper.getMainLooper());
        ui = v0;
        return;
    }

    private void <init>() {  // source line ~38
        super();
        return;
    }

    private static String accuracy(Location p1) {  // source line ~155
        if (p1.hasAccuracy()) {
            p1 = ", ±" + Math.round(p1.getAccuracy()) + " m";
        } else {
            p1 = "";
        }
        return p1;
    }

    private static String city(Context p1, double p2, double p3) {  // source line ~139
        v0 = "";
        // try, on Exception -> L64
        if (!Geocoder.isPresent()) {
            return "";
        }
        v2 = new Geocoder(p1, Locale.getDefault());
        p1 = v2.getFromLocation(p2, p3, 1);
        if (p1 != 0) {
            if (p1.isEmpty()) {
            } else {
                p1 = (Address) p1.get(0);
                if (p1.getLocality() != 0) {
                    p2 = p1.getLocality();
                } else {
                    if (p1.getSubAdminArea() != 0) {
                        p2 = p1.getSubAdminArea();
                    } else {
                        p2 = p1.getSubLocality();
                    }
                }
                if (p1.getAdminArea() != 0) {
                    p1 = p1.getAdminArea();
                } else {
                    p1 = p1.getCountryName();
                }
                if (p2 == 0) {
                    if (p1 == 0) {
                    } else {
                        v0 = p1;
                    }
                    return v0;
                }
                if (p1 != 0) {
                    if (p1.equals(p2)) {
                    } else {
                        p2 = p2 + ", " + p1;
                    }
                }
                return p2;
            }
        }
        // catch (Exception):
      L64:
        return v0;
    }

    static String describe(int p1) {  // source line ~219
        if (p1 == 0) {
            return "clear";
        }
        if (p1 <= 2) {
            return "partly cloudy";
        }
        if (p1 == 3) {
            return "cloudy";
        }
        if (p1 != 45) {
            if (p1 == 48) {
            } else {
                if (p1 >= 51) {
                    if (p1 <= 57) {
                        return "drizzle";
                    }
                }
                if (p1 >= 61) {
                    if (p1 <= 67) {
                        return "rain";
                    }
                }
                if (p1 >= 71) {
                    if (p1 <= 77) {
                        return "snow";
                    }
                }
                if (p1 >= 80) {
                    if (p1 <= 82) {
                        return "showers";
                    }
                }
                if (p1 != 85) {
                    if (p1 == 86) {
                    } else {
                        if (p1 >= 95) {
                            return "thunderstorm";
                        }
                        return "code " + p1;
                    }
                }
                return "snow showers";
            }
        }
        return "fog";
    }

    static void fetch(Context p1, Weather.Callback p2) {  // source line ~46
        fetch(p1, p2, null);
        return;
    }

    static void fetch(Context p1, Weather.Callback p2, Weather.Progress p3) {  // source line ~50
        p1 = p1.getApplicationContext();
        if (p3 == 0) {
            p3 = λ lambda$fetch$0();
        } else {
            v0 = λ lambda$fetch$2(p3);
            p3 = v0;
        }
        v1 = λ lambda$fetch$4(p1, p3, p2);
        v0 = new Thread(v1, "weather");
        v0.start();
        return;
    }

    private static String get(String p1, Weather.Progress p2) {  // source line ~197
        v1 = new UR(p1);
        p1 = (HttpURLConnection) v1.openConnection();
        p1.setConnectTimeout(8000);
        p1.setReadTimeout(8000);
        // try, on Exception -> L55
        v1 = p1.getResponseCode();
        if (v1 == 200) {
            v2 = ", downloading";
        } else {
            v2 = "";
        }
        p2.step("server answered " + v1 + v2, 0.8f);
        // try, on any -> L52
        p2 = p1.getInputStream();
        // try, on any -> L45
        v0 = new ByteArrayOutputStream();
        v1 = new byte[4096];
      L30:
        v2 = p2.read(v1);
        if (v2 > 0) {
            v0.write(v1, 0, v2);
            continue L30;
        }
        v1 = new String(v0.toByteArray(), StandardCharsets.UTF_8);
        if (p2 != 0) {
            // try, on any -> L52
            p2.close();
        }
        p1.disconnect();
        return v1;
        // catch (finally):
      L45:
        v0 = <caught>;
        if (p2 != 0) {
            // try, on any -> L49
            p2.close();
            goto L51;
            // catch (finally):
          L49:
            p2 = <caught>;
            // try, on any -> L52
            v0.addSuppressed(p2);
        }
      L51:
        throw v0;
        // catch (finally):
      L52:
        p2 = <caught>;
        p1.disconnect();
        throw p2;
        // catch (Exception):
      L55:
        p2 = <caught>;
        p1.disconnect();
        throw p2;
    }

    static void lambda$fetch$0(String p1, float p2) {  // source line ~0
        return;
    }

    static void lambda$fetch$1(Weather.Progress p1, String p2, float p3) {  // source line ~51
        p1.step(p2, p3);
        return;
    }

    static void lambda$fetch$2(Weather.Progress p1, String p2, float p3) {  // source line ~51
        v1 = λ lambda$fetch$1(p1, p2, p3);
        ui.post(v1);
        return;
    }

    static void lambda$fetch$3(Weather.Callback p1, Weather.Report p2, String p3) {  // source line ~78
        p1.done(p2, p3);
        return;
    }

    static void lambda$fetch$4(Context p1, Weather.Progress p2, Weather.Callback p3) {  // source line ~55
        v0 = 0;
        // try, on SecurityException -> L63, UnknownHostException -> L61, SocketTimeoutException -> L59, Exception -> L45
        v1 = System.currentTimeMillis();
        v4 = new String[1];
        v5 = location(p1, p2, v4);
        v6 = System.currentTimeMillis();
        if (v5 == 0) {
            p1 = "no location yet (turn on location, or set WEATHER_LAT/LON in Config.java)";
        } else {
            v9 = request(v5[0], v5[1], p2);
            // try, on SecurityException -> L43, UnknownHostException -> L41, SocketTimeoutException -> L39, Exception -> L36
            v9.where = v4[0];
            p2.step("looking up the city", 0.96f);
            v9.city = city(p1, v5[0], v5[1]);
            v9.locMs = v6 - v1;
            v9.netMs = System.currentTimeMillis() - v6;
            p1 = 0;
            v0 = v9;
            goto L64;
            // catch (Exception):
          L36:
            p1 = <caught>;
            v0 = v9;
            goto L46;
            // catch (SocketTimeoutException):
          L39:
            v0 = v9;
            goto L59;
            // catch (UnknownHostException):
          L41:
            v0 = v9;
            goto L61;
            // catch (SecurityException):
          L43:
            v0 = v9;
            goto L63;
            // catch (Exception):
          L45:
            p1 = <caught>;
          L46:
            p1 = "could not reach the weather service (" + p1.getClass().getSimpleName() + ")";
            goto L64;
            // catch (SocketTimeoutException):
          L59:
            p1 = "the weather service took too long to answer";
            goto L64;
            // catch (UnknownHostException):
          L61:
            p1 = "no internet (could not look up api.open-meteo.com)";
            goto L64;
            // catch (SecurityException):
          L63:
            p1 = "needs the location permission";
        }
      L64:
        v1 = λ lambda$fetch$3(p3, v0, p1);
        ui.post(v1);
        return;
    }

    static void lambda$location$5(Location[] p1, CountDownLatch p2, Location p3) {  // source line ~107
        p1[0] = p3;
        p2.countDown();
        return;
    }

    private static double[] location(Context p1, Weather.Progress p2, String[] p3) {  // source line ~88
        v0 = p2;
        v3 = Double.valueOf(nan);
        if (!Double.isNaN(nan)) {
            if (!Double.isNaN(nan)) {
                p3[0] = "fixed place from Config";
                v0.step(String.format(Locale.US, "using the fixed place in Config (%.2f, %.2f)", {v3, v3}), 0.5f);
                v0 = new double[2];
                v0 = {nan, nan};
                return v0;
            }
        }
        v0.step("checking which location sources are on", 0.05f);
        v1 = (LocationManager) p1.getSystemService("location");
        if (v1 == 0) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            v3 = {"fused", "network", "gps"};
            v4 = 0;
          L46:
            if (v4 < 3) {
                v9 = v3[v4];
                if (v1.getAllProviders().contains(v9)) {
                    if (v1.isProviderEnabled(v9)) {
                        goto L61;
                    }
                }
                v4 = v4 + 1;
                continue L46;
            }
            v9 = 0;
          L61:
            if (v9 != 0) {
                v0.step("asking " + v9 + " for a fresh fix (waits up to 10s)", 0.45f);
                v3 = new Location[1];
                v4 = new CountDownLatch(1);
                v10 = new CancellationSignal();
                v12 = λ lambda$location$5(v3, v4);
                v1.getCurrentLocation(v9, v10, Executors.newSingleThreadExecutor(), v12);
                if (v4.await(10000L, TimeUnit.MILLISECONDS) == 0) {
                    v10.cancel();
                }
                v4 = v3[0];
                if (v4 != 0) {
                    v1 = "" + v9 + accuracy(v4);
                    p3[0] = v1;
                    v0.step("got a fresh fix from " + v1, 0.5f);
                    v0 = v3[0].getLatitude();
                    v4 = new double[2];
                    v2 = v3[0].getLongitude();
                    v4[0] = v0;
                    v4[1] = v2;
                    return v4;
                }
                v0.step("no fresh fix from " + v9 + ", looking for the last known one", 0.5f);
            } else {
                v0.step("no location source is on, looking for the last known fix", 0.3f);
            }
        }
        v3 = v1.getProviders(true).iterator();
        v4 = "";
        v9 = 0;
      L135:
        if (v3.hasNext()) {
            v10 = (String) v3.next();
            v11 = v1.getLastKnownLocation(v10);
            if (v11 == 0) continue L135;
            if (v9 != 0) {
                v12 = v11.getTime();
                if (v12 <= v9.getTime()) continue L135;
            }
            v4 = v10;
            v9 = v11;
            continue L135;
        }
        if (v9 == 0) {
            v0.step("no last known fix either", 0.5f);
            return null;
        }
        v1 = System.currentTimeMillis();
        v1 = Math.max(0L, (v1 - v9.getTime()) / 60000L);
        v3 = accuracy(v9);
        if (v1 < 60L) {
            v10 = new StringBuilder().append(v1);
            v1 = " min";
        } else {
            v10 = new StringBuilder().append((v1 / 60L));
            v1 = " h";
        }
        v10.append(v1);
        v1 = "last known " + v4 + v3 + ", " + v10.toString() + " old";
        p3[0] = v1;
        v0.step("using the " + v1, 0.5f);
        v0 = v9.getLatitude();
        v4 = new double[2];
        v2 = v9.getLongitude();
        v4[0] = v0;
        v4[1] = v2;
        return v4;
    }

    private static Weather.Report request(double p1, double p2, Weather.Progress p3) {  // source line ~162
        v0 = Locale.US;
        v1 = Double.valueOf(p1);
        v0 = String.format(v0, "https://api.open-meteo.com/v1/forecast?latitude=%.3f&longitude=%.3f&current=temperature_2m,apparent_temperature,weather_code,is_day,wind_speed_10m&daily=temperature_2m_max,temperature_2m_min,precipitation_probability_max,sunset&temperature_unit=%s&wind_speed_unit=%s&timezone=auto&forecast_days=1", {v1, Double.valueOf(p2), "fahrenheit", "mph"});
        p3.step("connecting to api.open-meteo.com", 0.6f);
        v0 = get(v0, p3);
        v1 = Locale.US;
        p3.step("reading the forecast (" + String.format(v1, "%.1f KB", {Float.valueOf(((float) v0.length()) / 1024f)}) + ")", 0.92f);
        p3 = new JSONObject(v0);
        v0 = p3.getJSONObject("current");
        p3 = p3.getJSONObject("daily");
        v1 = new Weather.Report();
        v1.code = v0.getInt("weather_code");
        v3 = 1;
        if (v0.optInt("is_day", 1) == 1) {
            v2 = 1;
        } else {
            v2 = 0;
        }
        v1.day = v2;
        if (p1 > 47.0) {
            if (p1 >= 48.1) goto L77;
            if (p2 <= -122.7) goto L77;
            if (p2 >= -121.7) goto L77;
        } else {
          L77:
            v3 = 0;
        }
        v1.seattle = v3;
        v1.condition = describe(v1.code);
        v1.now = Math.round(v0.getDouble("temperature_2m")) + "°F";
        v1.feels = Math.round(v0.optDouble("apparent_temperature", v0.getDouble("temperature_2m"))) + "°F";
        v1.hi = "" + Math.round(p3.getJSONArray("temperature_2m_max").getDouble(0));
        v1.lo = "" + Math.round(p3.getJSONArray("temperature_2m_min").getDouble(0));
        p1 = p3.getJSONArray("precipitation_probability_max").optInt(0, -1);
        if (p1 < 0) {
            p1 = "?";
        } else {
            p1 = p1 + "%";
        }
        v1.rain = p1;
        v1.wind = Math.round(v0.optDouble("wind_speed_10m", 0.0)) + " mph";
        p1 = p3.getJSONArray("sunset").optString(0, "");
        v1.sunset = "?";
        if (p1.length() >= 16) {
            v8 = Integer.parseInt(p1.substring(11, 13));
            p3 = v8 % 12;
            if (p3 == 0) {
                p3 = 12;
            }
            p1 = p1.substring(13, 16);
            if (v8 < 12) {
                v8 = " am";
            } else {
                v8 = " pm";
            }
            v1.sunset = "" + p3 + p1 + v8;
        }
        return v1;
    }
}
