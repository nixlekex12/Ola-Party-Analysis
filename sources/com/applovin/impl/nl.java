package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public interface nl {
    public static final nl a = null;

    class a implements nl {
        a() {
        }

        @Override // com.applovin.impl.nl
        public boolean a(d9 r2) {
            String r3 = r2.m;
            if ("text/vtt".equals(r3) == false) goto L5;
        L28:
            return true;
        L5:
            if ("text/x-ssa".equals(r3) == true) goto L28;
            if ("application/ttml+xml".equals(r3) == true) goto L28;
            if ("application/x-mp4-vtt".equals(r3) == true) goto L28;
            if ("application/x-subrip".equals(r3) == true) goto L28;
            if ("application/x-quicktime-tx3g".equals(r3) == true) goto L28;
            if ("application/cea-608".equals(r3) == true) goto L28;
            if ("application/x-mp4-cea-608".equals(r3) == true) goto L28;
            if ("application/cea-708".equals(r3) == true) goto L28;
            if ("application/dvbsubs".equals(r3) == true) goto L28;
            if ("application/pgs".equals(r3) == true) goto L28;
            if ("text/x-exoplayer-cues".equals(r3) == true) goto L28;
            return false;
        }

        @Override // com.applovin.impl.nl
        public ll b(d9 r5) {
            String r0 = r5.m;
            if (r0 == null) goto L80;
            byte r1 = -1;
            switch(r0.hashCode()) {
                case -1351681404: goto L52;
                case -1248334819: goto L48;
                case -1026075066: goto L44;
                case -1004728940: goto L40;
                case 691401887: goto L36;
                case 822864842: goto L32;
                case 930165504: goto L28;
                case 1201784583: goto L24;
                case 1566015601: goto L20;
                case 1566016562: goto L16;
                case 1668750253: goto L12;
                case 1693976202: goto L8;
                default: goto L55;
            };
        L55:
            switch(r1) {
                case 0: goto L78;
                case 1: goto L76;
                case 2: goto L74;
                case 3: goto L72;
                case 4: goto L70;
                case 5: goto L68;
                case 6: goto L66;
                case 7: goto L64;
                case 8: goto L66;
                case 9: goto L62;
                case 10: goto L60;
                case 11: goto L58;
                default: goto L80;
            };
        L58:
            return new gp();
        L60:
            return new gl();
        L62:
            return new x2(r5.E, r5.o);
        L64:
            return new g8();
        L66:
            return new w2(r0, r5.E, 16000);
        L68:
            return new uk(r5.o);
        L70:
            return new mp(r5.o);
        L72:
            return new zr();
        L74:
            return new lf();
        L76:
            return new gh();
        L78:
            return new h7(r5.o);
        L8:
            if (r0.equals("application/ttml+xml") == false) goto L55;
            r1 = 11;
            goto L55
        L12:
            if (r0.equals("application/x-subrip") == false) goto L55;
            r1 = 10;
            goto L55
        L16:
            if (r0.equals("application/cea-708") == false) goto L55;
            r1 = 9;
            goto L55
        L20:
            if (r0.equals("application/cea-608") == false) goto L55;
            r1 = 8;
            goto L55
        L24:
            if (r0.equals("text/x-exoplayer-cues") == false) goto L55;
            r1 = 7;
            goto L55
        L28:
            if (r0.equals("application/x-mp4-cea-608") == false) goto L55;
            r1 = 6;
            goto L55
        L32:
            if (r0.equals("text/x-ssa") == false) goto L55;
            r1 = 5;
            goto L55
        L36:
            if (r0.equals("application/x-quicktime-tx3g") == false) goto L55;
            r1 = 4;
            goto L55
        L40:
            if (r0.equals("text/vtt") == false) goto L55;
            r1 = 3;
            goto L55
        L44:
            if (r0.equals("application/x-mp4-vtt") == false) goto L55;
            r1 = 2;
            goto L55
        L48:
            if (r0.equals("application/pgs") == false) goto L55;
            r1 = 1;
            goto L55
        L52:
            if (r0.equals("application/dvbsubs") == false) goto L55;
            r1 = 0;
        L80:
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + r0);
        }
    }

    static {
        a = new a();
    }

    boolean a(d9 r1);

    ll b(d9 r1);
}
