class Donut extends Object {
    static final String RAMP = ".,-~:;=!*#$@";
    final int H;
    final int W;
    final char[][] chars;
    final int[][] lum;
    private final float[] z;

     void <init>(int p1, int p2) {  // source line ~14
        super();
        W = p1;
        H = p2;
        v1 = new int[2];
        v1[1] = p1;
        v1[0] = p2;
        chars = (char[][]) Array.newInstance(Character.TYPE, v1);
        v0 = new int[2];
        v0[1] = p1;
        v0[0] = p2;
        lum = (int[][]) Array.newInstance(Integer.TYPE, v0);
        z = new float[p1 * p2];
        return;
    }

     void frame(float p1, float p2) {  // source line ~22
        Arrays.fill(z, 0f);
        v1 = 0;
      L5:
        if (v1 < H) {
            Arrays.fill(chars[v1], " ");
            Arrays.fill(lum[v1], -1);
            v1 = v1 + 1;
            continue L5;
        }
        v3 = (double) p1;
        v1 = (float) Math.cos(v3);
        v3 = (float) Math.sin(v3);
        v4 = (double) p2;
        v6 = (float) Math.cos(v4);
        v4 = (float) Math.sin(v4);
        v5 = ((((float) W) * 5f) * 0.8f) / 6f;
        v10 = ((((float) H) * 5f) * 0.8f) / 6f;
        v8 = 0;
      L47:
        if (v8 < 6.283f) {
            v11 = (double) v8;
            v13 = (float) Math.cos(v11);
            v11 = (float) Math.sin(v11);
            v12 = 0;
          L58:
            if (v12 < 6.283f) {
                v14 = (double) v12;
                p1 = v10;
                v9 = (float) Math.cos(v14);
                v10 = (float) Math.sin(v14);
                v15 = v13 + 2f;
                v17 = v11 * v1;
                v16 = (((v6 * v9) + ((v3 * v4) * v10)) * v15) - (v17 * v4);
                v18 = (((v4 * v9) - ((v3 * v6) * v10)) * v15) + (v17 * v6);
                v19 = v11 * v3;
                v20 = 1f / ((((v15 * v1) * v10) + 5f) + v19);
                v15 = W;
                v7 = (int) ((((float) v15) / 2f) + ((v5 * v20) * v16));
                v2 = H;
                v21 = v5;
                v5 = (int) ((((float) v2) / 2f) - ((p1 * v20) * v18));
                if (v7 >= 0) {
                    if (v7 >= v15) goto L149;
                    if (v5 < 0) goto L149;
                    if (v5 >= v2) {
                        goto L149;
                    }
                    v9 = ((((v9 * v13) * v4) - ((v1 * v13) * v10)) - v19) + ((v17 - ((v13 * v3) * v10)) * v6);
                    v15 = (v15 * v5) + v7;
                    if (v9 <= 0f) goto L150;
                    v10 = z;
                    if (v20 <= v10[v15]) goto L150;
                    v10[v15] = v20;
                    v9 = Math.min(11, (int) (v9 * 8f));
                    v10 = chars[v5];
                    v10[v7] = ".,-~:;=!*#$@".charAt(v9);
                    lum[v5][v7] = v9;
                } else {
                  L149:
                }
              L150:
                v12 = v12 + 0.02f;
                v10 = p1;
                v5 = v21;
                continue L58;
            }
            v8 = v8 + 0.07f;
            v5 = v5;
            continue L47;
        }
        return;
    }
}
