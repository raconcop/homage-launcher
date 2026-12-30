class WeatherArt.Look extends Object {
     boolean bolt;
     float cover;
     boolean day;
     boolean drizzle;
     boolean fog;
     int glow;
     int lit;
     boolean moon;
     boolean rain;
     int shade;
     int skyLow;
     int skyTop;
     boolean snow;
     boolean stars;
     boolean sun;

    private void <init>() {  // source line ~77
        super();
        glow = 0;
        return;
    }

     void <init>(WeatherArt.Look-IA p1) {  // source line ~0
        this();
        return;
    }
}

class WeatherArt.Noise extends Object {
    private final int[] perm;
    final WeatherArt this$0;

     void <init>(WeatherArt p1, long p2) {  // source line ~51
        this$0 = p1;
        super();
        perm = new int[512];
        v0 = new Random(p2);
        v8 = new int[256];
        v1 = 0;
        v2 = 0;
      L11:
        if (v2 < 256) {
            v8[v2] = v2;
            v2 = v2 + 1;
            continue L11;
        }
        p2 = 255;
      L16:
        if (p2 > 0) {
            v2 = v0.nextInt(p2 + 1);
            v3 = v8[p2];
            v8[p2] = v8[v2];
            v8[v2] = v3;
            p2 = p2 - 1;
            continue L16;
        }
      L26:
        if (v1 < 512) {
            perm[v1] = v8[v1 & 0xff];
            v1 = v1 + 1;
            continue L26;
        }
        return;
    }

    private float h(int p1, int p2) {  // source line ~59
        v0 = perm;
        return ((float) v0[(v0[p1 & 0xff] + p2) & 0x1ff]) / 255f;
    }

     float at(float p1, float p2) {  // source line ~61
        v0 = (int) Math.floor((double) p1);
        v1 = (int) Math.floor((double) p2);
        p1 = p1 - ((float) v0);
        p2 = p2 - ((float) v1);
        v2 = p1 * p1;
        v2 = v2 * (3f - (p1 * 2f));
        p1 = p2 * p2;
        p1 = p1 * (3f - (p2 * 2f));
        v3 = v0 + 1;
        p2 = h(v0, v1);
        p2 = WeatherArt.mix(p2, h(v3, v1), v2);
        v1 = v1 + 1;
        v0 = h(v0, v1);
        return WeatherArt.mix(p2, WeatherArt.mix(v0, h(v3, v1), v2), p1);
    }

     float fbm(float p1, float p2) {  // source line ~69
        v0 = 0;
        v2 = 1f;
        v3 = 0;
        v4 = 0.5f;
      L5:
        if (v3 < 5) {
            v0 = v0 + (at(p1 * v2, p2 * v2) * v4);
            v2 = v2 * 2.03f;
            v4 = v4 * 0.5f;
            v3 = v3 + 1;
            continue L5;
        }
        return v0 / 0.96875f;
    }
}

class WeatherArt extends Object {
    static final float ASPECT = 0.6;
    private static final String[] DIGITS;
    private static final String RAMP = " .'`^\",:;Il!i~+_-?]}1)|/tfjrxnuvczXYUJCLQ0OZmwqpdbkhao*#MW&8%B@$";
    final int H;
    final int W;
     int bottom;
    final char[][] ch;
    private WeatherArt.Look look;
    final int[][] rgb;
    private long seed;
     int top;

    static void <clinit>() {  // source line ~333
        DIGITS = {"###|# #|# #|# #|###", "  #|  #|  #|  #|  #", "###|  #|###|#  |###", "###|  #|###|  #|###", "# #|# #|###|  #|  #", "###|#  |###|  #|###", "###|#  |###|# #|###", "###|  #|  #|  #|  #", "###|# #|###|# #|###", "###|# #|###|  #|###"};
        return;
    }

    private void <init>(int p1, int p2) {  // source line ~27
        super();
        top = 0;
        W = p1;
        H = p2;
        v2 = new int[2];
        v2[1] = p1;
        v2[0] = p2;
        ch = (char[][]) Array.newInstance(Character.TYPE, v2);
        v1 = new int[2];
        v1[1] = p1;
        v1[0] = p2;
        rgb = (int[][]) Array.newInstance(Integer.TYPE, v1);
        bottom = p2 - 1;
        return;
    }

    private static float[] add(float[] p1, float[] p2, float p3) {  // source line ~47
        v1 = p1[0] + (p2[0] * p3);
        v3 = p1[1] + (p2[1] * p3);
        p1 = p1[2] + (p2[2] * p3);
        p2 = new float[3];
        p2[0] = v1;
        p2[1] = v3;
        p2[2] = p1;
        return p2;
    }

    private void ascii(float[][][] p1) {  // source line ~313
        v1 = 0;
      L2:
        if (v1 < H) {
            v2 = 0;
          L5:
            if (v2 < W) {
                v3 = p1[v1][v2];
                v4 = clamp(v3[0]);
                v5 = clamp(v3[1]);
                v3 = clamp(v3[2]);
                v7 = ch[v1];
                v7[v2] = " .'`^\",:;Il!i~+_-?]}1)|/tfjrxnuvczXYUJCLQ0OZmwqpdbkhao*#MW&8%B@$".charAt(Math.round(clamp(((float) Math.pow((double) (((0.2126f * v4) + (0.7152f * v5)) + (0.0722f * v3)), 1.3)) * 1.15f) * ((float) 63)));
                v6 = Math.max(v4, Math.max(v5, v3));
                if (v6 < 0.001f) {
                    v6 = 0;
                } else {
                    v8 = 1f / v6;
                    v6 = Math.min(v8, mix(1f, 1.6f, 1f - v6));
                }
                v4 = Math.round(clamp(v4 * v6) * 255f);
                v5 = Math.round(clamp(v5 * v6) * 255f);
                v3 = Math.round(clamp(v3 * v6) * 255f);
                rgb[v1][v2] = v3 | (((v4 << 16) | 0xff000000) | (v5 << 8));
                v2 = v2 + 1;
                continue L5;
            }
            v1 = v1 + 1;
            continue L2;
        }
        return;
    }

    private static float clamp(float p1) {  // source line ~0
        v0 = 0;
        if (p1 < 0f) {
          L3:
            p1 = v0;
        } else {
            v0 = 1f;
            if (p1 > 1f) {
                continue L3;
            }
        }
        return p1;
    }

    static WeatherArt clock(String p1, int p2, int p3, float p4, boolean p5) {  // source line ~342
        v0 = Math.max(24, Math.min(p2, 110));
        v1 = ((float) v0) * 0.6f;
        v3 = (0.84f * v1) / 17f;
        v5 = 5f * v3;
        v6 = Math.max(7, Math.round((1.6f * v3) + v5));
        v7 = new WeatherArt(v0, v6);
        v8 = new ArrayList();
        v4 = (v1 - (17f * v3)) / 2f;
        v10 = (float) v6;
        v11 = (v10 - v5) / 2f;
        v14 = 0;
        v15 = 0;
      L37:
        if (v14 < p1.length()) {
            v2 = p1.charAt(v14);
            if (v2 == 58) {
                if (p5 != 0) {
                    v16 = {1, 3};
                    v2 = 0;
                  L55:
                    if (v2 < 2) {
                        v25 = 0.36f * v3;
                        v12 = new float[4];
                        v9 = ((((float) v16[v2]) + 0.5f) * v3) + v11;
                        v12[0] = v4 + ((v15 + 0.5f) * v3);
                        v12[1] = v9;
                        v12[2] = v25;
                        v12[3] = v25;
                        v8.add(v12);
                        v2 = v2 + 1;
                        continue L55;
                    }
                }
                v15 = v15 + 2f;
                v27 = v4;
                v24 = v5;
            } else {
                v2 = DIGITS[v2 - 48].split("\\|");
                v9 = 0;
              L92:
                if (v9 < 5) {
                    v12 = 0;
                  L95:
                    if (v12 < 3) {
                        v25 = v2;
                        if (v2[v9].charAt(v12) == 35) {
                            v26 = v3 * 0.5f;
                            v27 = v4;
                            v24 = v5;
                            v5 = new float[4];
                            v5[0] = (((((float) v12) + v15) + 0.5f) * v3) + v4;
                            v5[1] = ((((float) v9) + 0.5f) * v3) + v11;
                            v5[2] = v26;
                            v5[3] = v26;
                            v8.add(v5);
                        } else {
                            v27 = v4;
                            v24 = v5;
                        }
                        v12 = v12 + 1;
                        v5 = v24;
                        v2 = v25;
                        v4 = v27;
                        continue L95;
                    }
                    v9 = v9 + 1;
                    v4 = v4;
                    continue L92;
                }
                v27 = v4;
                v24 = v5;
                v15 = v15 + 4f;
            }
            v14 = v14 + 1;
            v5 = v24;
            v4 = v27;
            continue L37;
        }
        v24 = v5;
        v2 = col(p3);
        v5 = new float[3];
        v5 = {1, 1, 1};
        v4 = scale(v2, 0.1f);
        v9 = (((p4 / 6f) % 1f) * (v1 + ((float) (v6 * 2)))) - v10;
        v1 = new WeatherArt.Noise(v7, 97L);
        v14 = new int[2];
        v14[1] = v0;
        v14[0] = v6;
        v13 = (float[][][]) Array.newInstance(float[].class, v14);
        v14 = 0;
      L184:
        if (v14 < v6) {
            v15 = ((float) v14) + 0.5f;
            v12 = 0;
          L188:
            if (v12 < v0) {
                v25 = v0;
                v0 = (((float) v12) + 0.5f) * 0.6f;
                v26 = v8.iterator();
                v28 = v6;
                v6 = 0x4e6e6b28;
              L199:
                if (v26.hasNext()) {
                    v27 = (float[]) v26.next();
                    v31 = v8;
                    v8 = Math.abs(v0 - v27[0]) - v27[2];
                    v29 = Math.abs(v15 - v27[1]);
                    v30 = v7;
                    v7 = v29 - v27[3];
                    p3 = v13;
                    v13 = (double) Math.max(v8, 0f);
                    p5 = v5;
                    v33 = v2;
                    v2 = (float) Math.hypot(v13, (double) Math.max(v7, 0f));
                    v32 = v3;
                    v6 = Math.min(v6, v2 + Math.min(Math.max(v8, v7), 0f));
                    v13 = p3;
                    v5 = p5;
                    v12 = v12;
                    v14 = v14;
                    v7 = v30;
                    v8 = v31;
                    v3 = v32;
                    v2 = v33;
                    continue L199;
                }
                v32 = v3;
                p5 = v5;
                v30 = v7;
                v31 = v8;
                v27 = v12;
                p3 = v13;
                v29 = v14;
                v33 = v2;
                v2 = Math.abs((v15 / v10) - 0.5f) * 2f;
                v2 = scale(v4, ((1f - (v2 * 0.8f)) * v1.at(v0 * 0.9f, (v15 * 0.9f) + (0.15f * p4))) * 0.9f);
                v13 = v33;
                v2 = add(v2, v13, ((float) Math.exp((double) ((-Math.max(v6, 0f)) / (v32 * 0.22f)))) * 0.3f);
                if (v6 < 0f) {
                    v2 = scale(v13, (((1f - ((v15 - v11) / v24)) * 0.22f) + 0.62f) + (v1.at((v0 * 1.7f) + 40f, 1.7f * v15) * 0.16f));
                    v0 = (v0 + (v15 * 0.6f)) - v9;
                    p1 = v4;
                    v3 = p5;
                    v2 = add(v2, v3, ((float) Math.exp((double) (((-v0) * v0) / 4f))) * 0.3f);
                } else {
                    v3 = p5;
                    p1 = v4;
                }
                p3[v29][v27] = v2;
                v12 = v27 + 1;
                v4 = p1;
                v5 = v3;
                v2 = v13;
                v0 = v25;
                v6 = v28;
                v14 = v29;
                v7 = v30;
                v8 = v31;
                v3 = v32;
                v13 = p3;
                continue L188;
            }
            v32 = v3;
            p3 = v13;
            v14 = v14 + 1;
            v5 = v5;
            v6 = v6;
            v7 = v7;
            v3 = v32;
            v13 = p3;
            continue L184;
        }
        v0 = v7;
        v0.ascii(v13);
        return v0;
    }

    private static float[] col(int p1) {  // source line ~44
        v0 = ((float) ((p1 >> 16) & 0xff)) / 255f;
        v2 = ((float) ((p1 >> 8) & 0xff)) / 255f;
        v1 = new float[3];
        v1[0] = v0;
        v1[1] = v2;
        v1[2] = ((float) (p1 & 0xff)) / 255f;
        return v1;
    }

    static int lambda$puffs$0(float[] p1, float[] p2) {  // source line ~157
        return Float.compare(p1[1], p2[1]);
    }

    private static WeatherArt.Look look(int p1, boolean p2) {  // source line ~86
        v0 = new WeatherArt.Look(null);
        v0.day = p2;
        v1 = 0;
        if (p1 == 0) {
            v3 = 1;
        } else {
            v3 = 0;
        }
        if (p1 != 1) {
            if (p1 == 2) {
                goto L16;
            }
            v4 = 0;
        } else {
          L16:
            v4 = 1;
        }
        if (p1 != 45) {
            if (p1 == 48) {
                goto L24;
            }
            v5 = 0;
        } else {
          L24:
            v5 = 1;
        }
        v0.fog = v5;
        if (p1 >= 51) {
            if (p1 > 57) goto L32;
            v5 = 1;
        } else {
          L32:
            v5 = 0;
        }
        v0.drizzle = v5;
        if (p1 >= 61) {
            if (p1 <= 67) goto L42;
        }
        if (p1 >= 80) {
            if (p1 > 82) goto L44;
          L42:
            v5 = 1;
        } else {
          L44:
            v5 = 0;
        }
        v0.rain = v5;
        if (p1 >= 71) {
            if (p1 <= 77) goto L57;
        }
        if (p1 != 85) {
            if (p1 == 86) {
                goto L57;
            }
            v5 = 0;
        } else {
          L57:
            v5 = 1;
        }
        v0.snow = v5;
        if (p1 >= 95) {
            p1 = 1;
        } else {
            p1 = 0;
        }
        v0.bolt = p1;
        if (v0.rain == 0) {
            if (v0.drizzle != 0) goto L76;
            if (v0.snow != 0) goto L76;
            if (v0.bolt != 0) {
                goto L76;
            }
            p1 = 0;
        } else {
          L76:
            p1 = 1;
        }
        v5 = 0xff000000;
        if (p2 != 0) {
            v0.skyTop = 0xff02060f;
            v0.skyLow = 0xff17649a;
            v0.glow = 0xffe58a6a;
            v0.lit = -780;
            v0.shade = 0xff2a3646;
        } else {
            v0.skyTop = 0xff000000;
            v0.skyLow = 0xff0a1830;
            v0.glow = 0xff1e2c52;
            v0.lit = 0xffb4bed2;
            v0.shade = 0xff10151f;
        }
        if (v3 != 0) {
            v0.cover = 0f;
            v0.sun = p2;
            v0.moon = p2 ^ 1;
            v0.stars = p2 ^ 1;
        } else {
            if (v4 != 0) {
                v0.cover = 0.45f;
                v0.sun = p2;
                v0.moon = p2 ^ 1;
                v0.stars = p2 ^ 1;
            } else {
                if (v0.fog != 0) {
                    v0.cover = 0f;
                } else {
                    if (p1 != 0) {
                        if (v0.bolt != 0) {
                            p1 = 0.62f;
                        } else {
                            p1 = 0.58f;
                        }
                        v0.cover = p1;
                        if (p2 != 0) {
                            v5 = 0xff050608;
                        }
                        v0.skyTop = v5;
                        if (p2 != 0) {
                            p1 = 0xff1e252e;
                        } else {
                            p1 = 0xff0a0d12;
                        }
                        v0.skyLow = p1;
                        v0.glow = 0;
                        if (p2 != 0) {
                            if (v0.snow != 0) {
                                p1 = 0xffe6ecf2;
                                goto L145;
                            }
                            p1 = 0xffb0b8c4;
                        } else {
                            p1 = 0xff6a7282;
                        }
                      L145:
                        v0.lit = p1;
                        if (p2 != 0) {
                            p1 = 0xff1a1f27;
                        } else {
                            p1 = 0xff07090d;
                        }
                        v0.shade = p1;
                        if (v0.bolt == 0) goto L171;
                        v0.lit = 0xff8c86a8;
                        v0.shade = 0xff15121f;
                    } else {
                        v0.cover = 0.6f;
                        if (p2 != 0) {
                            v5 = 0xff03070e;
                        }
                        v0.skyTop = v5;
                        if (p2 != 0) {
                            p1 = 0xff2c3e52;
                        } else {
                            p1 = 0xff0a101a;
                        }
                        v0.skyLow = p1;
                        if (p2 != 0) {
                            v1 = 0xffb59a90;
                        }
                        v0.glow = v1;
                    }
                }
            }
        }
      L171:
        return v0;
    }

    public static void main(String[] p1) {  // source line ~399
        if (p1.length > 0) {
            p1 = Integer.parseInt(p1[0]);
        } else {
            p1 = 44;
        }
        v2 = {{0, 1}, {0, 0}, {2, 1}, {2, 0}, {3, 1}, {45, 1}, {55, 1}, {63, 1}, {73, 1}, {95, 1}};
        v3 = 0;
      L47:
        if (v3 < 10) {
            v4 = v2[v3];
            v5 = System.out;
            v6 = v4[0];
            if (v4[1] == 1) {
                v7 = " day";
            } else {
                v7 = " night";
            }
            v5.println("code " + v6 + v7);
            v5 = v4[0];
            if (v4[1] == 1) {
                v4 = 1;
            } else {
                v4 = 0;
            }
            v4 = scene(v5, v4, 42L, p1);
            v6 = 0;
            v5 = new StringBuilder();
          L77:
            if (v6 < v4.H) {
                v7 = 0;
              L80:
                if (v7 < v4.W) {
                    v8 = v4.rgb[v6][v7];
                    v5.append("\u001b[38;2;");
                    v5.append((v8 >> 16) & 0xff);
                    v5.append(";");
                    v5.append((v8 >> 8) & 0xff);
                    v5.append(";");
                    v5.append(v8 & 0xff);
                    v5.append("m");
                    v5.append(v4.ch[v6][v7]);
                    v7 = v7 + 1;
                    continue L80;
                }
                v5.append("\u001b[0m\n");
                v6 = v6 + 1;
                continue L77;
            }
            System.out.print(v5);
            v3 = v3 + 1;
            continue L47;
        }
        return;
    }

    private static float mix(float p1, float p2, float p3) {  // source line ~0
        return p1 + ((p2 - p1) * p3);
    }

    private static float[] mix(float[] p1, float[] p2, float p3) {  // source line ~45
        v1 = mix(p1[0], p2[0], p3);
        v3 = mix(p1[1], p2[1], p3);
        p1 = mix(p1[2], p2[2], p3);
        p2 = new float[3];
        p2[0] = v1;
        p2[1] = v3;
        p2[2] = p1;
        return p2;
    }

    private void paint(WeatherArt.Look p1, long p2, float p3) {  // source line ~182
        v1 = p1;
        v2 = p2;
        v4 = p3;
        v5 = new WeatherArt.Noise(this, v2);
        v6 = new WeatherArt.Noise(this, (31L * v2) + 7L);
        v7 = new Random(v2 ^ 25214903917L);
        v2 = ((float) W) * 0.6f;
        v8 = (float) H;
        v9 = col(v1.skyTop);
        v10 = col(v1.skyLow);
        if (v1.glow == 0) {
            v11 = 0;
        } else {
            v11 = col(v1.glow);
        }
        v12 = col(v1.lit);
        v13 = col(v1.shade);
        v14 = ((v7.nextFloat() * 0.15f) + 0.3f) * v2;
        v17 = v8 * 0.3f;
        v15 = new float[H];
        v18 = ((v7.nextFloat() * 0.2f) + 0.45f) * v2;
        v22 = v12;
        v3 = 0;
      L61:
        v23 = v13;
        if (v3 < H) {
            v15[v3] = v18;
            v18 = v18 + ((v7.nextFloat() - 0.5f) * 2.2f);
            v3 = v3 + 1;
            v13 = v23;
            continue L61;
        }
        v3 = puffs(v1, v2, v8, v7);
        v13 = new int[2];
        v7 = H;
        v13[1] = W;
        v13[0] = v7;
        v7 = (float[][][]) Array.newInstance(float[].class, v13);
        v12 = 0;
      L89:
        if (v12 < H) {
            v25 = v7;
            v13 = 0;
          L93:
            if (v13 < W) {
                v7 = (((float) v13) + 0.5f) * 0.6f;
                v0 = ((float) v12) + 0.5f;
                v26 = v7 / v2;
                v27 = v13;
                v13 = v0 / v8;
                v28 = v2;
                v29 = v3;
                v30 = v14;
                v31 = v15;
                v2 = mix(v9, v10, (float) Math.pow((double) v13, 1.35));
                if (v11 != 0) {
                    v15 = smooth(0.55f, 1f, v13);
                    v2 = mix(v2, v11, clamp(v15 * (1f - (Math.abs(v26 - 0.5f) * 1.6f))) * 0.75f);
                }
                v33 = v4 * 0.35f;
                v2 = scale(v2, ((v6.at((v7 * 0.12f) - v33, (0.22f * v0) + (0.05f * v4)) - 0.5f) * 0.22f) + 1f);
                if (v1.stars != 0) {
                    if (v13 >= 0.7f) goto L192;
                    v3 = v6.at(3.1f * v7, v0 * 3.1f);
                    v14 = (((float) Math.sin((double) ((2.5f * v4) + (97f * v3)))) * 0.45f) + 0.55f;
                    if (v3 <= 0.93f) goto L192;
                    v36 = v8;
                    v8 = new float[3];
                    v8 = {1, 1, 0.95};
                    v2 = add(v2, v8, ((v3 - 0.93f) * 12f) * v14);
                } else {
                  L192:
                    v36 = v8;
                }
                v3 = v7 - v30;
                v14 = (double) v3;
                v8 = v0 - v17;
                v37 = v9;
                v38 = v10;
                v9 = (double) v8;
                v39 = v12;
                v40 = v13;
                v12 = (float) Math.hypot(v14, v9);
                v42 = v6;
                if (v1.sun != 0) {
                    v43 = v11;
                    v44 = v7;
                    v13 = col(-14224);
                    v11 = v8;
                    v6 = ((float) Math.exp((double) (((-v12) * v12) / 9f))) * 0.55f;
                    v2 = add(v2, v13, v6 * ((((float) Math.sin((double) (v4 * 1.3f))) * 0.15f) + 1f));
                    if (v12 < 2.2f) {
                        v8 = new float[3];
                        v8 = {1, 0.97, 0.85};
                        v2 = mix(v2, v8, smooth(2.2f, 1.6f, v12));
                    }
                    v7 = Math.atan2(v9, v14) * 9.0;
                    v7 = (float) Math.pow((Math.sin(v7 + (((double) v4) * 0.5)) * 0.5) + 0.5, 6.0);
                    v8 = col(-10096);
                    v7 = v7 * smooth(9f, 2.5f, v12);
                    v2 = add(v2, v8, (v7 * smooth(1.8f, 2.6f, v12)) * 0.35f);
                } else {
                    v44 = v7;
                    v43 = v11;
                    v11 = v8;
                }
                if (v1.moon != 0) {
                    v6 = (float) Math.hypot((double) (v3 - 1.3f), (double) (v11 + 0.7f));
                    v7 = col(0xff8fa6d6);
                    v9 = ((float) Math.exp((double) (((-v12) * v12) / 40f))) * 0.35f;
                    v2 = add(v2, v7, v9 * ((((float) Math.sin((double) (v4 * 0.8f))) * 0.2f) + 1f));
                    v7 = smooth(3f, 2.4f, v12);
                    v7 = v7 * smooth(2f, 2.8f, v6);
                    v2 = mix(v2, col(0xfff1ebd0), v7);
                } else {
                }
                v6 = v29;
                if (v6.length > 0) {
                    v7 = v5.fbm((v44 * 0.35f) + (0.06f * v4), (v0 * 0.5f) - (0.02f * v4));
                    if (v1.rain == 0) {
                        if (v1.drizzle != 0) goto L364;
                        if (v1.snow != 0) goto L364;
                        if (v1.bolt != 0) {
                            goto L364;
                        }
                        v12 = 0;
                    } else {
                      L364:
                        v12 = 1;
                    }
                    v13 = v28 + 12f;
                    v14 = v6.length;
                    v15 = 0;
                  L369:
                    if (v15 < v14) {
                        v29 = v6[v15];
                        v35 = v29[1];
                        if (v12 != 0) {
                            v45 = (v29[0] + 6f) + (v29[3] * v33);
                            v45 = (v45 - (((float) Math.floor((double) (v45 / v13))) * v13)) - 6f;
                        } else {
                            v3 = v29[0];
                            v45 = v3 + (((float) Math.sin((double) ((v4 * 0.25f) + v35))) * 0.6f);
                            v3 = v29[1];
                            v35 = v3 + (((float) Math.sin((double) ((v4 * 0.3f) + v29[0]))) * 0.2f);
                        }
                        v8 = v29[2];
                        v3 = (v44 - v45) / v8;
                        v9 = (v0 - v35) / v8;
                        v8 = (v3 * v3) + (v9 * v9);
                        v11 = (1f - v8) + ((v7 - 0.5f) * 0.4f);
                        if (v11 <= 0f) {
                            v35 = v6;
                            v52 = v7;
                            v10 = v23;
                            v11 = v40;
                            v3 = v43;
                        } else {
                            v35 = v6;
                            v6 = smooth(0f, 0.18f, v11);
                            v3 = clamp((((((float) Math.sqrt((double) Math.max(0f, 1f - Math.min(1f, v8)))) * 0.5f) - (v9 * 0.62f)) - (v3 * 0.18f)) + 0.18f);
                            v3 = clamp(v3 * ((v7 * 0.3f) + 0.85f)) * v29[3];
                            v9 = v22;
                            v10 = v23;
                            v8 = mix(v10, v9, (float) Math.pow((double) v3, 1.15));
                            if (v43 != 0) {
                                if (v1.rain != 0) goto L502;
                                if (v1.snow != 0) goto L502;
                                if (v1.bolt != 0) goto L502;
                                v52 = v7;
                                v22 = v9;
                                v11 = v40;
                                v7 = (smooth(0.6f, 1f, v11) * (1f - v3)) * 0.55f;
                                v3 = v43;
                                v8 = mix(v8, v3, v7);
                            } else {
                              L502:
                                v52 = v7;
                                v22 = v9;
                                v11 = v40;
                                v3 = v43;
                            }
                            v2 = mix(v2, v8, v6);
                        }
                        v15 = v15 + 1;
                        v7 = v52;
                        v43 = v3;
                        v23 = v10;
                        v40 = v11;
                        v6 = v35;
                        continue L369;
                    }
                }
                v35 = v6;
                v10 = v23;
                v11 = v40;
                v3 = v43;
                if (v1.fog != 0) {
                    v7 = v5.fbm((v44 * 0.08f) + (v4 * 0.12f), v0 * 0.55f);
                    v12 = (((float) Math.sin((double) ((1.1f * v0) + (4f * v7)))) * 0.5f) + 0.5f;
                    if (v1.day != 0) {
                        v13 = 0xffb8c0c8;
                    } else {
                        v13 = 0xff4a525e;
                    }
                    v13 = col(v13);
                    v2 = mix(v2, v13, clamp((((v12 * 0.45f) * v7) + 0.25f) + (v11 * 0.25f)));
                } else {
                }
                if (v1.rain == 0) {
                    if (v1.drizzle != 0) goto L578;
                    if (v1.bolt != 0) {
                        goto L578;
                    }
                    v13 = v42;
                  L576:
                    v14 = 1f;
                } else {
                  L578:
                    if (v1.drizzle != 0) {
                        v45 = 4f;
                    } else {
                        v45 = 9f;
                    }
                    v7 = v0 - (v4 * v45);
                    v12 = v44 - (v7 * 0.35f);
                    if (v1.drizzle != 0) {
                        v13 = 2f;
                    } else {
                        v13 = 3f;
                    }
                    v12 = v12 * v13;
                    v13 = v42;
                    v7 = v13.at(v12, v7 * 0.09f);
                    if (v1.drizzle != 0) {
                        v15 = 0.8f;
                    } else {
                        v15 = 0.7f;
                    }
                    v23 = smooth(0.35f, 0.5f, v11);
                    if (v7 <= v15) continue L576;
                    v12 = col(0xff8cbdf0);
                    v14 = 1f;
                    v7 = v7 - v15;
                    v7 = (v7 / (1f - v15)) * v23;
                    if (v1.drizzle != 0) {
                        v47 = 0.55f;
                    } else {
                        v47 = 0.8f;
                    }
                    v2 = add(v2, v12, v7 * v47);
                }
                if (v1.snow != 0) {
                    v7 = v0 - (v4 * 1.3f);
                    v23 = v10;
                    v0 = v13.at((v44 + (((float) Math.sin((double) ((0.9f * v4) + (v0 * 0.4f)))) * 0.4f)) * 1.9f, v7 * 1.9f);
                    if (v0 <= 0.86f) goto L665;
                    v7 = new float[3];
                    v7 = {1, 1, 1};
                    v2 = mix(v2, v7, smooth(0.86f, 0.95f, v0));
                } else {
                    v23 = v10;
                }
              L665:
                if (v1.bolt != 0) {
                    v0 = v4 % 5f;
                    v9 = cmp(v4, 0f);
                    if (v9 != 0) {
                        if (v0 >= 0.15f) {
                            if (v0 > 0.3f) {
                                if (v0 >= 0.45f) goto L680;
                            } else {
                              L680:
                                v14 = 0.12f;
                            }
                        }
                    }
                    v0 = col(0xff3a3060);
                    if (v14 > 0.5f) {
                        if (v9 <= 0) goto L690;
                        v9 = 0.25f;
                    } else {
                      L690:
                        v9 = 0;
                    }
                    v2 = add(v2, v0, v9);
                    if (v11 <= 0.2f) goto L734;
                    if (v11 >= 0.95f) goto L734;
                    v0 = Math.abs(v44 - v31[v39]);
                    v8 = (-v0) * v0;
                    v7 = col(-3408);
                    v0 = add(v2, v7, (((float) Math.exp((double) (v8 / 0.35f))) * 1.2f) * v14);
                    v2 = col(0xff8a70ff);
                    v2 = add(v0, v2, (((float) Math.exp((double) (v8 / 6f))) * 0.25f) * v14);
                } else {
                }
              L734:
                v25[v39][v27] = v2;
                v11 = v3;
                v6 = v13;
                v2 = v28;
                v14 = v30;
                v15 = v31;
                v3 = v35;
                v8 = v36;
                v9 = v37;
                v10 = v38;
                v12 = v39;
                v13 = v27 + 1;
                continue L93;
            }
            v35 = v3;
            v12 = v12 + 1;
            v6 = v6;
            v7 = v25;
            v3 = v35;
            v10 = v10;
            continue L89;
        }
        ascii(v7);
        return;
    }

    private static float[][] puffs(WeatherArt.Look p1, float p2, float p3, Random p4) {  // source line ~127
        v0 = p1;
        v1 = new ArrayList();
        if (v0.cover <= 0f) {
            return new float[][0];
        }
        if (v0.rain == 0) {
            if (v0.drizzle == 0) {
                if (v0.snow == 0) {
                    if (v0.bolt != 0) {
                    } else {
                        if (v0.cover >= 0.55f) {
                            v0 = new float[][3];
                            v1 = new float[3];
                            v1 = {0.12, 0.75, 0.42};
                            v0[0] = v1;
                            v1 = new float[3];
                            v1 = {0.88, 0.8, 0.42};
                            v0[1] = v1;
                            v1 = new float[3];
                            v1 = {0.5, 0.45, 0.5};
                            v0[2] = v1;
                        } else {
                            v0 = new float[][2];
                            v1 = new float[3];
                            v1 = {0.1, 0.6, 0.34};
                            v0[0] = v1;
                            v1 = new float[3];
                            v1 = {0.92, 0.85, 0.34};
                            v0[1] = v1;
                        }
                        v1 = new ArrayList();
                        v2 = v0.length;
                        v11 = 0;
                      L50:
                        if (v11 < v2) {
                            v12 = v0[v11];
                            v13 = v12[0] * p2;
                            v14 = v12[1] * p3;
                            v12 = v12[2] * p2;
                            v15 = Math.round(1.1f * v12);
                            v9 = 0;
                          L63:
                            if (v9 < v15) {
                                v16 = (p4.nextFloat() * 2f) - 1f;
                                v18 = v13 + (v16 * v12);
                                v6 = (float) Math.sqrt((double) Math.max(0f, 1f - (v16 * v16)));
                                v17 = v9;
                                v8 = (p3 + 1.5f) - ((v14 * v6) * ((p4.nextFloat() * 0.5f) + 0.55f));
                                v9 = ((p4.nextFloat() * 2.8f) + 1.8f) * ((v6 * 0.5f) + 0.7f);
                                v6 = new float[4];
                                v6[0] = v18;
                                v6[1] = v8;
                                v6[2] = v9;
                                v6[3] = 0;
                                v1.add(v6);
                                v9 = v17 + 1;
                                continue L63;
                            }
                            v11 = v11 + 1;
                            continue L50;
                        }
                        v0 = λ lambda$puffs$0();
                        v1.sort(v0);
                        v0 = 0;
                      L121:
                        if (v0 < v1.size()) {
                            v2 = (float[]) v1.get(v0);
                            v2[3] = ((((float) v0) * 0.25f) / ((float) Math.max(1, v1.size() - 1))) + 0.75f;
                            v0 = v0 + 1;
                            continue L121;
                        }
                        return (float[][]) v1.toArray(new float[][0]);
                    }
                }
            }
        }
        v0 = 0;
      L150:
        if (v0 < 3) {
            v2 = (float) v0;
            v8 = ((v2 * 0.12f) + 0f) * p3;
            v9 = (p4.nextFloat() * 2f) - 2f;
          L162:
            if (v9 < (p2 + 3f)) {
                v12 = (p4.nextFloat() * 3.4f) + 3.4f;
                v15 = new float[4];
                v13 = (((p4.nextFloat() - 0.3f) * p3) * 0.12f) + v8;
                v15[0] = v9;
                v15[1] = v13;
                v15[2] = v12;
                v15[3] = (0.22f * v2) + 0.55f;
                v1.add(v15);
                v9 = v9 + ((p4.nextFloat() * 3.5f) + 3.5f);
                continue L162;
            }
            v0 = v0 + 1;
            continue L150;
        }
        return (float[][]) v1.toArray(new float[][0]);
    }

    private static float[] scale(float[] p1, float p2) {  // source line ~46
        v1 = p1[0] * p2;
        v3 = p1[1] * p2;
        p1 = p1[2] * p2;
        p2 = new float[3];
        p2[0] = v1;
        p2[1] = v3;
        p2[2] = p1;
        return p2;
    }

    static WeatherArt scene(int p1, boolean p2, long p3, int p4) {  // source line ~169
        p4 = Math.max(24, Math.min(p4, 110));
        v1 = new WeatherArt(p4, Math.max(10, Math.round((((float) p4) * 0.6f) / 1.45f)));
        v1.look = look(p1, p2);
        v1.seed = p3;
        v1.frame(0f);
        return v1;
    }

    private static float smooth(float p1, float p2, float p3) {  // source line ~41
        p1 = clamp((p3 - p1) / (p2 - p1));
        p2 = p1 * p1;
        return p2 * (3f - (p1 * 2f));
    }

     void frame(float p1) {  // source line ~179
        v0 = look;
        if (v0 != 0) {
            paint(v0, seed, p1);
        }
        return;
    }
}
