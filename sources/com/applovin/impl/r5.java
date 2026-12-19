package com.applovin.impl;

import android.content.Context;
import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import com.facebook.ads.AdError;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class r5 implements x1, yo {
    public static final bb p = null;
    public static final ab q = null;
    public static final ab r = null;
    public static final ab s = null;
    public static final ab t = null;
    public static final ab u = null;
    public static final ab v = null;
    private static r5 w;
    private final cb a;
    private final x1.a.C0147a b;
    private final fk c;
    private final j3 d;
    private final boolean e;
    private int f;
    private long g;
    private long h;
    private int i;
    private long j;
    private long k;
    private long l;
    private long m;
    private boolean n;
    private int o;

    static /* synthetic */ class a {
    }

    public static final class b {
        private final Context a;
        private Map b;
        private int c;
        private j3 d;
        private boolean e;

        public b(Context r2) {
            if (r2 != null) goto L5;
            Context r0 = null;
        L6:
            this.a = r0;
            this.b = b(yp.b(r2));
            this.c = AdError.SERVER_ERROR_CODE;
            this.d = j3.a;
            this.e = true;
            return;
        L5:
            r0 = r2.getApplicationContext();
            goto L6
        }

        private static ab a(String r6) {
            ab r7 = r5.p.b(r6);
            if (r7.isEmpty() == true) goto L5;
            return r7;
        L5:
            return ab.a(2, 2, 2, 2, 2, 2);
        }

        private static Map b(String r8) {
            ab r9 = a(r8);
            HashMap r0 = new HashMap(8);
            r0.put(0, 1000000L);
            ab r4 = r5.q;
            r0.put(2, (Long) r4.get(((Integer) r9.get(0)).intValue()));
            r0.put(3, (Long) r5.r.get(((Integer) r9.get(1)).intValue()));
            r0.put(4, (Long) r5.s.get(((Integer) r9.get(2)).intValue()));
            r0.put(5, (Long) r5.t.get(((Integer) r9.get(3)).intValue()));
            r0.put(10, (Long) r5.u.get(((Integer) r9.get(4)).intValue()));
            r0.put(9, (Long) r5.v.get(((Integer) r9.get(5)).intValue()));
            r0.put(7, (Long) r4.get(((Integer) r9.get(0)).intValue()));
            return r0;
        }

        public r5 a() {
            return new r5(this.a, this.b, this.c, this.d, this.e, null);
        }
    }

    static {
        p = b();
        q = ab.a(6200000L, 3900000L, 2300000L, 1300000L, 620000L);
        r = ab.a(248000L, 160000L, 142000L, 127000L, 113000L);
        s = ab.a(2200000L, 1300000L, 950000L, 760000L, 520000L);
        t = ab.a(4400000L, 2300000L, 1500000L, 1100000L, 640000L);
        u = ab.a(10000000L, 7200000L, 5000000L, 2700000L, 1600000L);
        v = ab.a(2600000L, 2200000L, 2000000L, 1500000L, 470000L);
    }

    private r5(Context r1, Map r2, int r3, j3 r4, boolean r5) {
        this.a = cb.a(r2);
        this.b = new x1.a.C0147a();
        this.c = new fk(r3);
        this.d = r4;
        this.e = r5;
        if (r1 == null) goto L5;
        ag r6 = ag.b(r1);
        int r7 = r6.a();
        this.i = r7;
        this.l = a(r7);
        r6.b(new e60(this));
        return;
    L5:
        this.i = 0;
        this.l = a(0);
    }

    /* synthetic */ r5(Context r1, Map r2, int r3, j3 r4, boolean r5, a r6) {
        this(r1, r2, r3, r4, r5);
    }

    private long a(int r3) {
        Long r4 = (Long) this.a.get(Integer.valueOf(r3));
        if (r4 != null) goto L5;
        r4 = (Long) this.a.get(0);
    L5:
        if (r4 != null) goto L8;
        r4 = 1000000L;
    L8:
        return r4.longValue();
    }

    public static synchronized r5 a(Context r2) {
        monitor-enter(r5.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (w != null) goto L7;
        w = new b(r2).a();     // Catch: Throwable -> L10
    L7:
        r5 r3 = w;     // Catch: Throwable -> L10
        monitor-exit(r5.class);
        return r3;
    }

    private void a(int r10, long r11, long r13) {
        if (r10 == 0) goto L4;
    L8:
        this.m = r13;
        this.b.a(r10, r11, r13);
        return;
    L4:
        if (r11 != 0) goto L8;
        if (r13 != this.m) goto L8;
    }

    public static /* synthetic */ void a(r5 r0, int r1) {
        r0.b(r1);
    }

    private static boolean a(j5 r0, boolean r1) {
        if (r1 == true) goto L4;
    L6:
        return false;
    L4:
        if (r0.b(8) == true) goto L6;
        return true;
    }

    private static bb b() {
        return bb.k().b("AD", new Integer[]{1, 2, 0, 0, 2, 2}).b("AE", new Integer[]{1, 4, 4, 4, 2, 2}).b("AF", new Integer[]{4, 4, 3, 4, 2, 2}).b("AG", new Integer[]{4, 2, 1, 4, 2, 2}).b("AI", new Integer[]{1, 2, 2, 2, 2, 2}).b("AL", new Integer[]{1, 1, 1, 1, 2, 2}).b("AM", new Integer[]{2, 2, 1, 3, 2, 2}).b("AO", new Integer[]{3, 4, 3, 1, 2, 2}).b("AR", new Integer[]{2, 4, 2, 1, 2, 2}).b("AS", new Integer[]{2, 2, 3, 3, 2, 2}).b("AT", new Integer[]{0, 1, 0, 0, 0, 2}).b("AU", new Integer[]{0, 2, 0, 1, 1, 2}).b("AW", new Integer[]{1, 2, 0, 4, 2, 2}).b("AX", new Integer[]{0, 2, 2, 2, 2, 2}).b("AZ", new Integer[]{3, 3, 3, 4, 4, 2}).b("BA", new Integer[]{1, 1, 0, 1, 2, 2}).b("BB", new Integer[]{0, 2, 0, 0, 2, 2}).b("BD", new Integer[]{2, 0, 3, 3, 2, 2}).b("BE", new Integer[]{0, 0, 2, 3, 2, 2}).b("BF", new Integer[]{4, 4, 4, 2, 2, 2}).b("BG", new Integer[]{0, 1, 0, 0, 2, 2}).b("BH", new Integer[]{1, 0, 2, 4, 2, 2}).b("BI", new Integer[]{4, 4, 4, 4, 2, 2}).b("BJ", new Integer[]{4, 4, 4, 4, 2, 2}).b("BL", new Integer[]{1, 2, 2, 2, 2, 2}).b("BM", new Integer[]{0, 2, 0, 0, 2, 2}).b("BN", new Integer[]{3, 2, 1, 0, 2, 2}).b("BO", new Integer[]{1, 2, 4, 2, 2, 2}).b("BQ", new Integer[]{1, 2, 1, 2, 2, 2}).b("BR", new Integer[]{2, 4, 3, 2, 2, 2}).b("BS", new Integer[]{2, 2, 1, 3, 2, 2}).b("BT", new Integer[]{3, 0, 3, 2, 2, 2}).b("BW", new Integer[]{3, 4, 1, 1, 2, 2}).b("BY", new Integer[]{1, 1, 1, 2, 2, 2}).b("BZ", new Integer[]{2, 2, 2, 2, 2, 2}).b("CA", new Integer[]{0, 3, 1, 2, 4, 2}).b("CD", new Integer[]{4, 2, 2, 1, 2, 2}).b("CF", new Integer[]{4, 2, 3, 2, 2, 2}).b("CG", new Integer[]{3, 4, 2, 2, 2, 2}).b("CH", new Integer[]{0, 0, 0, 0, 1, 2}).b("CI", new Integer[]{3, 3, 3, 3, 2, 2}).b("CK", new Integer[]{2, 2, 3, 0, 2, 2}).b("CL", new Integer[]{1, 1, 2, 2, 2, 2}).b("CM", new Integer[]{3, 4, 3, 2, 2, 2}).b("CN", new Integer[]{2, 2, 2, 1, 3, 2}).b("CO", new Integer[]{2, 3, 4, 2, 2, 2}).b("CR", new Integer[]{2, 3, 4, 4, 2, 2}).b("CU", new Integer[]{4, 4, 2, 2, 2, 2}).b("CV", new Integer[]{2, 3, 1, 0, 2, 2}).b("CW", new Integer[]{1, 2, 0, 0, 2, 2}).b("CY", new Integer[]{1, 1, 0, 0, 2, 2}).b("CZ", new Integer[]{0, 1, 0, 0, 1, 2}).b("DE", new Integer[]{0, 0, 1, 1, 0, 2}).b("DJ", new Integer[]{4, 0, 4, 4, 2, 2}).b("DK", new Integer[]{0, 0, 1, 0, 0, 2}).b("DM", new Integer[]{1, 2, 2, 2, 2, 2}).b("DO", new Integer[]{3, 4, 4, 4, 2, 2}).b("DZ", new Integer[]{3, 3, 4, 4, 2, 4}).b("EC", new Integer[]{2, 4, 3, 1, 2, 2}).b("EE", new Integer[]{0, 1, 0, 0, 2, 2}).b("EG", new Integer[]{3, 4, 3, 3, 2, 2}).b("EH", new Integer[]{2, 2, 2, 2, 2, 2}).b("ER", new Integer[]{4, 2, 2, 2, 2, 2}).b("ES", new Integer[]{0, 1, 1, 1, 2, 2}).b("ET", new Integer[]{4, 4, 4, 1, 2, 2}).b("FI", new Integer[]{0, 0, 0, 0, 0, 2}).b("FJ", new Integer[]{3, 0, 2, 3, 2, 2}).b("FK", new Integer[]{4, 2, 2, 2, 2, 2}).b("FM", new Integer[]{3, 2, 4, 4, 2, 2}).b("FO", new Integer[]{1, 2, 0, 1, 2, 2}).b("FR", new Integer[]{1, 1, 2, 0, 1, 2}).b("GA", new Integer[]{3, 4, 1, 1, 2, 2}).b("GB", new Integer[]{0, 0, 1, 1, 1, 2}).b("GD", new Integer[]{1, 2, 2, 2, 2, 2}).b("GE", new Integer[]{1, 1, 1, 2, 2, 2}).b("GF", new Integer[]{2, 2, 2, 3, 2, 2}).b("GG", new Integer[]{1, 2, 0, 0, 2, 2}).b("GH", new Integer[]{3, 1, 3, 2, 2, 2}).b("GI", new Integer[]{0, 2, 0, 0, 2, 2}).b("GL", new Integer[]{1, 2, 0, 0, 2, 2}).b("GM", new Integer[]{4, 3, 2, 4, 2, 2}).b("GN", new Integer[]{4, 3, 4, 2, 2, 2}).b("GP", new Integer[]{2, 1, 2, 3, 2, 2}).b("GQ", new Integer[]{4, 2, 2, 4, 2, 2}).b("GR", new Integer[]{1, 2, 0, 0, 2, 2}).b("GT", new Integer[]{3, 2, 3, 1, 2, 2}).b("GU", new Integer[]{1, 2, 3, 4, 2, 2}).b("GW", new Integer[]{4, 4, 4, 4, 2, 2}).b("GY", new Integer[]{3, 3, 3, 4, 2, 2}).b("HK", new Integer[]{0, 1, 2, 3, 2, 0}).b("HN", new Integer[]{3, 1, 3, 3, 2, 2}).b("HR", new Integer[]{1, 1, 0, 0, 3, 2}).b("HT", new Integer[]{4, 4, 4, 4, 2, 2}).b("HU", new Integer[]{0, 0, 0, 0, 0, 2}).b("ID", new Integer[]{3, 2, 3, 3, 2, 2}).b("IE", new Integer[]{0, 0, 1, 1, 3, 2}).b("IL", new Integer[]{1, 0, 2, 3, 4, 2}).b("IM", new Integer[]{0, 2, 0, 1, 2, 2}).b("IN", new Integer[]{2, 1, 3, 3, 2, 2}).b("IO", new Integer[]{4, 2, 2, 4, 2, 2}).b("IQ", new Integer[]{3, 3, 4, 4, 2, 2}).b("IR", new Integer[]{3, 2, 3, 2, 2, 2}).b("IS", new Integer[]{0, 2, 0, 0, 2, 2}).b("IT", new Integer[]{0, 4, 0, 1, 2, 2}).b("JE", new Integer[]{2, 2, 1, 2, 2, 2}).b("JM", new Integer[]{3, 3, 4, 4, 2, 2}).b("JO", new Integer[]{2, 2, 1, 1, 2, 2}).b("JP", new Integer[]{0, 0, 0, 0, 2, 1}).b("KE", new Integer[]{3, 4, 2, 2, 2, 2}).b("KG", new Integer[]{2, 0, 1, 1, 2, 2}).b("KH", new Integer[]{1, 0, 4, 3, 2, 2}).b("KI", new Integer[]{4, 2, 4, 3, 2, 2}).b("KM", new Integer[]{4, 3, 2, 3, 2, 2}).b("KN", new Integer[]{1, 2, 2, 2, 2, 2}).b("KP", new Integer[]{4, 2, 2, 2, 2, 2}).b("KR", new Integer[]{0, 0, 1, 3, 1, 2}).b("KW", new Integer[]{1, 3, 1, 1, 1, 2}).b("KY", new Integer[]{1, 2, 0, 2, 2, 2}).b("KZ", new Integer[]{2, 2, 2, 3, 2, 2}).b("LA", new Integer[]{1, 2, 1, 1, 2, 2}).b("LB", new Integer[]{3, 2, 0, 0, 2, 2}).b("LC", new Integer[]{1, 2, 0, 0, 2, 2}).b("LI", new Integer[]{0, 2, 2, 2, 2, 2}).b("LK", new Integer[]{2, 0, 2, 3, 2, 2}).b("LR", new Integer[]{3, 4, 4, 3, 2, 2}).b("LS", new Integer[]{3, 3, 2, 3, 2, 2}).b("LT", new Integer[]{0, 0, 0, 0, 2, 2}).b("LU", new Integer[]{1, 0, 1, 1, 2, 2}).b("LV", new Integer[]{0, 0, 0, 0, 2, 2}).b("LY", new Integer[]{4, 2, 4, 3, 2, 2}).b("MA", new Integer[]{3, 2, 2, 1, 2, 2}).b("MC", new Integer[]{0, 2, 0, 0, 2, 2}).b("MD", new Integer[]{1, 2, 0, 0, 2, 2}).b("ME", new Integer[]{1, 2, 0, 1, 2, 2}).b("MF", new Integer[]{2, 2, 1, 1, 2, 2}).b("MG", new Integer[]{3, 4, 2, 2, 2, 2}).b("MH", new Integer[]{4, 2, 2, 4, 2, 2}).b("MK", new Integer[]{1, 1, 0, 0, 2, 2}).b("ML", new Integer[]{4, 4, 2, 2, 2, 2}).b("MM", new Integer[]{2, 3, 3, 3, 2, 2}).b("MN", new Integer[]{2, 4, 2, 2, 2, 2}).b("MO", new Integer[]{0, 2, 4, 4, 2, 2}).b("MP", new Integer[]{0, 2, 2, 2, 2, 2}).b("MQ", new Integer[]{2, 2, 2, 3, 2, 2}).b("MR", new Integer[]{3, 0, 4, 3, 2, 2}).b("MS", new Integer[]{1, 2, 2, 2, 2, 2}).b("MT", new Integer[]{0, 2, 0, 0, 2, 2}).b("MU", new Integer[]{2, 1, 1, 2, 2, 2}).b("MV", new Integer[]{4, 3, 2, 4, 2, 2}).b("MW", new Integer[]{4, 2, 1, 0, 2, 2}).b("MX", new Integer[]{2, 4, 4, 4, 4, 2}).b("MY", new Integer[]{1, 0, 3, 2, 2, 2}).b("MZ", new Integer[]{3, 3, 2, 1, 2, 2}).b("NA", new Integer[]{4, 3, 3, 2, 2, 2}).b("NC", new Integer[]{3, 0, 4, 4, 2, 2}).b("NE", new Integer[]{4, 4, 4, 4, 2, 2}).b("NF", new Integer[]{2, 2, 2, 2, 2, 2}).b("NG", new Integer[]{3, 3, 2, 3, 2, 2}).b("NI", new Integer[]{2, 1, 4, 4, 2, 2}).b("NL", new Integer[]{0, 2, 3, 2, 0, 2}).b("NO", new Integer[]{0, 1, 2, 0, 0, 2}).b("NP", new Integer[]{2, 0, 4, 2, 2, 2}).b("NR", new Integer[]{3, 2, 3, 1, 2, 2}).b("NU", new Integer[]{4, 2, 2, 2, 2, 2}).b("NZ", new Integer[]{0, 2, 1, 2, 4, 2}).b("OM", new Integer[]{2, 2, 1, 3, 3, 2}).b("PA", new Integer[]{1, 3, 3, 3, 2, 2}).b("PE", new Integer[]{2, 3, 4, 4, 2, 2}).b("PF", new Integer[]{2, 2, 2, 1, 2, 2}).b("PG", new Integer[]{4, 4, 3, 2, 2, 2}).b("PH", new Integer[]{2, 1, 3, 3, 3, 2}).b("PK", new Integer[]{3, 2, 3, 3, 2, 2}).b("PL", new Integer[]{1, 0, 1, 2, 3, 2}).b("PM", new Integer[]{0, 2, 2, 2, 2, 2}).b("PR", new Integer[]{2, 1, 2, 2, 4, 3}).b("PS", new Integer[]{3, 3, 2, 2, 2, 2}).b("PT", new Integer[]{0, 1, 1, 0, 2, 2}).b("PW", new Integer[]{1, 2, 4, 1, 2, 2}).b("PY", new Integer[]{2, 0, 3, 2, 2, 2}).b("QA", new Integer[]{2, 3, 1, 2, 3, 2}).b("RE", new Integer[]{1, 0, 2, 2, 2, 2}).b("RO", new Integer[]{0, 1, 0, 1, 0, 2}).b("RS", new Integer[]{1, 2, 0, 0, 2, 2}).b("RU", new Integer[]{0, 1, 0, 1, 4, 2}).b("RW", new Integer[]{3, 3, 3, 1, 2, 2}).b("SA", new Integer[]{2, 2, 2, 1, 1, 2}).b("SB", new Integer[]{4, 2, 3, 2, 2, 2}).b("SC", new Integer[]{4, 2, 1, 3, 2, 2}).b("SD", new Integer[]{4, 4, 4, 4, 2, 2}).b("SE", new Integer[]{0, 0, 0, 0, 0, 2}).b("SG", new Integer[]{1, 0, 1, 2, 3, 2}).b("SH", new Integer[]{4, 2, 2, 2, 2, 2}).b("SI", new Integer[]{0, 0, 0, 0, 2, 2}).b("SJ", new Integer[]{2, 2, 2, 2, 2, 2}).b("SK", new Integer[]{0, 1, 0, 0, 2, 2}).b("SL", new Integer[]{4, 3, 4, 0, 2, 2}).b("SM", new Integer[]{0, 2, 2, 2, 2, 2}).b("SN", new Integer[]{4, 4, 4, 4, 2, 2}).b("SO", new Integer[]{3, 3, 3, 4, 2, 2}).b("SR", new Integer[]{3, 2, 2, 2, 2, 2}).b("SS", new Integer[]{4, 4, 3, 3, 2, 2}).b("ST", new Integer[]{2, 2, 1, 2, 2, 2}).b("SV", new Integer[]{2, 1, 4, 3, 2, 2}).b("SX", new Integer[]{2, 2, 1, 0, 2, 2}).b("SY", new Integer[]{4, 3, 3, 2, 2, 2}).b("SZ", new Integer[]{3, 3, 2, 4, 2, 2}).b("TC", new Integer[]{2, 2, 2, 0, 2, 2}).b("TD", new Integer[]{4, 3, 4, 4, 2, 2}).b("TG", new Integer[]{3, 2, 2, 4, 2, 2}).b("TH", new Integer[]{0, 3, 2, 3, 2, 2}).b("TJ", new Integer[]{4, 4, 4, 4, 2, 2}).b("TL", new Integer[]{4, 0, 4, 4, 2, 2}).b("TM", new Integer[]{4, 2, 4, 3, 2, 2}).b("TN", new Integer[]{2, 1, 1, 2, 2, 2}).b("TO", new Integer[]{3, 3, 4, 3, 2, 2}).b("TR", new Integer[]{1, 2, 1, 1, 2, 2}).b("TT", new Integer[]{1, 4, 0, 1, 2, 2}).b("TV", new Integer[]{3, 2, 2, 4, 2, 2}).b("TW", new Integer[]{0, 0, 0, 0, 1, 0}).b("TZ", new Integer[]{3, 3, 3, 2, 2, 2}).b("UA", new Integer[]{0, 3, 1, 1, 2, 2}).b("UG", new Integer[]{3, 2, 3, 3, 2, 2}).b("US", new Integer[]{1, 1, 2, 2, 4, 2}).b("UY", new Integer[]{2, 2, 1, 1, 2, 2}).b("UZ", new Integer[]{2, 1, 3, 4, 2, 2}).b("VC", new Integer[]{1, 2, 2, 2, 2, 2}).b("VE", new Integer[]{4, 4, 4, 4, 2, 2}).b("VG", new Integer[]{2, 2, 1, 1, 2, 2}).b("VI", new Integer[]{1, 2, 1, 2, 2, 2}).b("VN", new Integer[]{0, 1, 3, 4, 2, 2}).b("VU", new Integer[]{4, 0, 3, 1, 2, 2}).b("WF", new Integer[]{4, 2, 2, 4, 2, 2}).b("WS", new Integer[]{3, 1, 3, 1, 2, 2}).b("XK", new Integer[]{0, 1, 1, 0, 2, 2}).b("YE", new Integer[]{4, 4, 4, 3, 2, 2}).b("YT", new Integer[]{4, 2, 2, 3, 2, 2}).b("ZA", new Integer[]{3, 3, 2, 1, 2, 2}).b("ZM", new Integer[]{3, 2, 3, 3, 2, 2}).b("ZW", new Integer[]{3, 2, 4, 3, 2, 2}).c();
    }

    private synchronized void b(int r9) {
        monitor-enter(this);
        int r0 = this.i;     // Catch: Throwable -> L30
        if (r0 == 0) goto L10;
        if (this.e == true) goto L10;
        monitor-exit(this);
        return;
    L10:
        if (this.n == false) goto L12;
        r9 = this.o;     // Catch: Throwable -> L30
    L12:
        if (r0 != r9) goto L15;
        monitor-exit(this);
        return;
    L15:
        this.i = r9;     // Catch: Throwable -> L30
        if (r9 == 1) goto L28;
        if (r9 == 0) goto L28;
        if (r9 == 8) goto L28;
        this.l = a(r9);     // Catch: Throwable -> L30
        long r1 = this.d.c();     // Catch: Throwable -> L30
        if (this.f <= 0) goto L24;
        int r3 = (int) (r1 - this.g);     // Catch: Throwable -> L30
    L25:
        a(r3, this.h, this.l);     // Catch: Throwable -> L30
        this.g = r1;     // Catch: Throwable -> L30
        this.h = 0;     // Catch: Throwable -> L30
        this.k = 0;     // Catch: Throwable -> L30
        this.j = 0;     // Catch: Throwable -> L30
        this.c.c();     // Catch: Throwable -> L30
        monitor-exit(this);
        return;
    L24:
        r3 = 0;
    L28:
        monitor-exit(this);
        return;
    L30:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.impl.x1
    public yo a() {
        return this;
    }

    @Override // com.applovin.impl.x1
    public void a(Handler r2, x1.a r3) {
        a1.a(r2);
        a1.a(r3);
        this.b.a(r2, r3);
    }

    @Override // com.applovin.impl.yo
    public synchronized void a(g5 r1, j5 r2, boolean r3) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (a(r2, r3) == true) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.f != 0) goto L10;
        this.g = this.d.c();     // Catch: Throwable -> L13
    L10:
        this.f++;     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    @Override // com.applovin.impl.yo
    public synchronized void a(g5 r1, j5 r2, boolean r3, int r4) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (a(r2, r3) == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        this.h += (long) r4;     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    @Override // com.applovin.impl.x1
    public void a(x1.a r2) {
        this.b.a(r2);
    }

    @Override // com.applovin.impl.yo
    public void b(g5 r1, j5 r2, boolean r3) {
    }

    @Override // com.applovin.impl.yo
    public synchronized void c(g5 r11, j5 r12, boolean r13) {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L4:
        if (a(r12, r13) == true) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.f <= 0) goto L10;
        boolean r14 = true;
    L11:
        a1.b(r14);     // Catch: Throwable -> L22
        long r0 = this.d.c();     // Catch: Throwable -> L22
        int r5 = (int) (r0 - this.g);     // Catch: Throwable -> L22
        this.j += (long) r5;     // Catch: Throwable -> L22
        long r2 = this.k;     // Catch: Throwable -> L22
        long r6 = this.h;     // Catch: Throwable -> L22
        this.k = r2 + r6;     // Catch: Throwable -> L22
        if (r5 <= 0) goto L19;
        this.c.a((int) Math.sqrt(r6), (r6 * 8000.0f) / r5);     // Catch: Throwable -> L22
        if (this.j < 2000) goto L16;
    L17:
        this.l = (long) this.c.a(0.5f);     // Catch: Throwable -> L22
    L18:
        a(r5, this.h, this.l);     // Catch: Throwable -> L22
        this.g = r0;     // Catch: Throwable -> L22
        this.h = 0;     // Catch: Throwable -> L22
        goto L19
    L16:
        if (this.k < PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) goto L18;
    L19:
        this.f--;     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L10:
        r14 = false;
        goto L11
    }
}
