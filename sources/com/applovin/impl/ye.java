package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public interface ye {
    public static final ye a = null;

    class a implements ye {
        a() {
        }

        @Override // com.applovin.impl.ye
        public boolean a(d9 r2) {
            String r3 = r2.m;
            if ("application/id3".equals(r3) == false) goto L5;
        L14:
            return true;
        L5:
            if ("application/x-emsg".equals(r3) == true) goto L14;
            if ("application/x-scte35".equals(r3) == true) goto L14;
            if ("application/x-icy".equals(r3) == true) goto L14;
            if ("application/vnd.dvb.ait".equals(r3) == true) goto L14;
            return false;
        }

        @Override // com.applovin.impl.ye
        public xe b(d9 r4) {
            String r5 = r4.m;
            if (r5 == null) goto L40;
            byte r0 = -1;
            switch(r5.hashCode()) {
                case -1354451219: goto L24;
                case -1348231605: goto L20;
                case -1248341703: goto L16;
                case 1154383568: goto L12;
                case 1652648887: goto L8;
                default: goto L27;
            };
        L27:
            switch(r0) {
                case 0: goto L38;
                case 1: goto L36;
                case 2: goto L34;
                case 3: goto L32;
                case 4: goto L30;
                default: goto L40;
            };
        L30:
            return new qk();
        L32:
            return new v7();
        L34:
            return new ta();
        L36:
            return new qa();
        L38:
            return new z0();
        L8:
            if (r5.equals("application/x-scte35") == false) goto L27;
            r0 = 4;
            goto L27
        L12:
            if (r5.equals("application/x-emsg") == false) goto L27;
            r0 = 3;
            goto L27
        L16:
            if (r5.equals("application/id3") == false) goto L27;
            r0 = 2;
            goto L27
        L20:
            if (r5.equals("application/x-icy") == false) goto L27;
            r0 = 1;
            goto L27
        L24:
            if (r5.equals("application/vnd.dvb.ait") == false) goto L27;
            r0 = 0;
        L40:
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + r5);
        }
    }

    static {
        a = new a();
    }

    boolean a(d9 r1);

    xe b(d9 r1);
}
