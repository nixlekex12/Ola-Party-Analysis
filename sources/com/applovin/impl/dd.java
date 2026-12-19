package com.applovin.impl;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class dd extends gd implements bd {
    private final Context J0;
    private final p1.a K0;
    private final q1 L0;
    private int M0;
    private boolean N0;
    private d9 O0;
    private long P0;
    private boolean Q0;
    private boolean R0;
    private boolean S0;
    private boolean T0;
    private li.a U0;

    static /* synthetic */ class a {
    }

    private final class b implements q1.c {
        final /* synthetic */ dd a;

        private b(dd r1) {
            this.a = r1;
        }

        /* synthetic */ b(dd r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.impl.q1.c
        public void a() {
            if (dd.b(this.a) == null) goto L6;
            dd.b(this.a).a();
            return;
        }

        @Override // com.applovin.impl.q1.c
        public void a(int r8, long r9, long r11) {
            dd.a(this.a).b(r8, r9, r11);
        }

        @Override // com.applovin.impl.q1.c
        public void a(long r2) {
            dd.a(this.a).b(r2);
        }

        @Override // com.applovin.impl.q1.c
        public void a(Exception r3) {
            kc.a("MediaCodecAudioRenderer", "Audio sink error", r3);
            dd.a(this.a).b(r3);
        }

        @Override // com.applovin.impl.q1.c
        public void a(boolean r2) {
            dd.a(this.a).b(r2);
        }

        @Override // com.applovin.impl.q1.c
        public void b() {
            this.a.d0();
        }

        @Override // com.applovin.impl.q1.c
        public void b(long r2) {
            if (dd.b(this.a) == null) goto L6;
            dd.b(this.a).a(r2);
            return;
        }
    }

    public dd(Context r7, cd.b r8, hd r9, boolean r10, Handler r11, p1 r12, q1 r13) {
        super(1, r8, r9, r10, 44100.0f);
        this.J0 = r7.getApplicationContext();
        this.L0 = r13;
        this.K0 = new p1.a(r11, r12);
        r13.a(new b(this, null));
    }

    public dd(Context r9, hd r10, boolean r11, Handler r12, p1 r13, q1 r14) {
        this(r9, cd.b.a, r10, r11, r12, r13, r14);
    }

    private int a(fd r2, d9 r3) {
        if ("OMX.google.raw.decoder".equals(r2.a) == false) goto L13;
        int r4 = yp.a;
        if (r4 >= 24) goto L13;
        if (r4 == 23) goto L9;
        return -1;
    L9:
        if (yp.d(this.J0) == true) goto L13;
        return -1;
    L13:
        return r3.n;
    }

    static /* synthetic */ p1.a a(dd r0) {
        return r0.K0;
    }

    static /* synthetic */ li.a b(dd r0) {
        return r0.U0;
    }

    private static boolean c0() {
        if (yp.a != 23) goto L9;
        String r0 = yp.d;
        if ("ZTE B2017G".equals(r0) == false) goto L7;
    L8:
        return true;
    L7:
        if ("AXON 7 mini".equals(r0) == true) goto L8;
    L9:
        return false;
    }

    private void e0() {
        long r0 = this.L0.a(c());
        if (r0 != Long.MIN_VALUE) goto L5;
        return;
    L5:
        if (this.R0 == true) goto L8;
        r0 = Math.max(this.P0, r0);
    L8:
        this.P0 = r0;
        this.R0 = false;
    }

    private static boolean h(String r2) {
        if (yp.a < 24) goto L5;
    L15:
        return false;
    L5:
        if ("OMX.SEC.aac.dec".equals(r2) == false) goto L15;
        if ("samsung".equals(yp.c) == false) goto L15;
        String r3 = yp.b;
        if (r3.startsWith("zeroflte") == false) goto L11;
    L14:
        return true;
    L11:
        if (r3.startsWith("herolte") == true) goto L14;
        if (r3.startsWith("heroqlte") == false) goto L15;
        goto L14
    }

    @Override // com.applovin.impl.gd
    protected void Q() {
        super.Q();
        this.L0.i();
    }

    @Override // com.applovin.impl.gd
    protected void V() {
        this.L0.f();     // Catch: q1.e -> L4
        return;
    L4:
        e = move-exception;
        throw a(e, e.c, e.b, 5002);
    }

    @Override // com.applovin.impl.gd
    protected float a(float r5, d9 r6, d9[] r7) {
        int r8 = r7.length;
        int r1 = 0;
        int r2 = -1;
    L3:
        if (r1 >= r8) goto L8;
        int r3 = r7[r1].A;
        if (r3 == (-1)) goto L7;
        r2 = Math.max(r2, r3);
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        if (r2 != (-1)) goto L11;
        return -1.0f;
    L11:
        return r5 * r2;
    }

    protected int a(fd r6, d9 r7, d9[] r8) {
        int r0 = a(r6, r7);
        if (r8.length != 1) goto L5;
        return r0;
    L5:
        int r1 = r8.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L11;
        d9 r3 = r8[r2];
        if (r6.a(r7, r3).d == 0) goto L10;
        r0 = Math.max(r0, a(r6, r3));
    L10:
        r2 = r2 + 1;
        goto L6
    L11:
        return r0;
    }

    @Override // com.applovin.impl.gd
    protected int a(hd r11, d9 r12) {
        if (df.g(r12.m) == true) goto L7;
        return a00.a(0);
    L7:
        if (yp.a < 21) goto L9;
        int r0 = 32;
    L11:
        if (r12.F == 0) goto L13;
        boolean r2 = true;
    L14:
        boolean r4 = gd.d(r12);
        int r5 = 8;
        int r6 = 4;
        if (r4 == false) goto L24;
        if (this.L0.a(r12) == false) goto L24;
        if (r2 == false) goto L22;
        if (id.a() == null) goto L24;
    L22:
        return a00.b(4, 8, r0);
    L24:
        if ("audio/raw".equals(r12.m) == false) goto L30;
        if (this.L0.a(r12) == true) goto L30;
        return a00.a(1);
    L30:
        if (this.L0.a(yp.b(2, r12.z, r12.A)) == false) goto L32;
        List r13 = a(r11, r12, false);
        if (r13.isEmpty() == true) goto L36;
        if (r4 == false) goto L39;
        fd r14 = (fd) r13.get(0);
        boolean r1 = r14.b(r12);
        if (r1 == true) goto L43;
    L45:
        if (r1 == true) goto L49;
        r6 = 3;
    L49:
        return a00.b(r6, r5, r0);
    L43:
        if (r14.c(r12) == false) goto L45;
        r5 = 16;
        goto L45
    L39:
        return a00.a(2);
    L36:
        return a00.a(1);
    L32:
        return a00.a(1);
    L13:
        r2 = false;
        goto L14
    L9:
        r0 = 0;
        goto L11
    }

    protected MediaFormat a(d9 r3, String r4, int r5, float r6) {
        MediaFormat r0 = new MediaFormat();
        r0.setString("mime", r4);
        r0.setInteger("channel-count", r3.z);
        r0.setInteger("sample-rate", r3.A);
        nd.a(r0, r3.o);
        nd.a(r0, "max-input-size", r5);
        int r7 = yp.a;
        if (r7 < 23) goto L10;
        r0.setInteger(RemoteMessageConst.Notification.PRIORITY, 0);
        if (r6 == (-1.0f)) goto L10;
        if (c0() == true) goto L10;
        r0.setFloat("operating-rate", r6);
    L10:
        if (r7 > 28) goto L15;
        if ("audio/ac4".equals(r3.m) == false) goto L15;
        r0.setInteger("ac4-is-sync", 1);
    L15:
        if (r7 >= 24) goto L17;
    L19:
        return r0;
    L17:
        if (this.L0.b(yp.b(4, r3.z, r3.A)) != 2) goto L19;
        r0.setInteger("pcm-encoding", 4);
        goto L19
    }

    @Override // com.applovin.impl.gd
    protected cd.a a(fd r3, d9 r4, MediaCrypto r5, float r6) {
        this.M0 = a(r3, r4, t());
        this.N0 = h(r3.a);
        MediaFormat r7 = a(r4, r3.c, this.M0, r6);
        if ("audio/raw".equals(r3.b) == true) goto L5;
    L7:
        d9 r0 = null;
    L8:
        this.O0 = r0;
        return cd.a.a(r3, r7, r4, r5);
    L5:
        if ("audio/raw".equals(r4.m) == true) goto L7;
        r0 = r4;
        goto L8
    }

    @Override // com.applovin.impl.bd
    public mh a() {
        return this.L0.a();
    }

    @Override // com.applovin.impl.gd
    protected o5 a(e9 r3) {
        o5 r0 = super.a(r3);
        this.K0.a(r3.b, r0);
        return r0;
    }

    @Override // com.applovin.impl.gd
    protected o5 a(fd r9, d9 r10, d9 r11) {
        o5 r0 = r9.a(r10, r11);
        int r1 = r0.e;
        if (a(r9, r11) <= this.M0) goto L5;
        r1 = r1 | 64;
    L5:
        int r7 = r1;
        String r3 = r9.a;
        if (r7 == 0) goto L8;
        int r6 = 0;
    L10:
        return new o5(r3, r10, r11, r6, r7);
    L8:
        r6 = r0.d;
        goto L10
    }

    @Override // com.applovin.impl.gd
    protected List a(hd r4, d9 r5, boolean r6) {
        String r0 = r5.m;
        if (r0 != null) goto L7;
        return Collections.emptyList();
    L7:
        if (this.L0.a(r5) == false) goto L12;
        fd r1 = id.a();
        if (r1 == null) goto L12;
        return Collections.singletonList(r1);
    L12:
        List r7 = id.a(r4.a(r0, r6, false), r5);
        if ("audio/eac3-joc".equals(r0) == false) goto L16;
        ArrayList r2 = new ArrayList(r7);
        r2.addAll(r4.a("audio/eac3", r6, false));
        r7 = r2;
    L16:
        return Collections.unmodifiableList(r7);
    }

    @Override // com.applovin.impl.d2, com.applovin.impl.oh.b
    public void a(int r2, Object r3) {
        if (r2 != 2) goto L5;
        this.L0.a(((Float) r3).floatValue());
        return;
    L5:
        if (r2 != 3) goto L7;
        q1 r4 = this.L0;
        r4.a((k1) r3);
        return;
    L7:
        if (r2 == 6) goto L13;
        switch(r2) {
            case 9: goto L12;
            case 10: goto L11;
            case 11: goto L10;
            default: goto L9;
        };
    L9:
        super.a(r2, r3);
        return;
    L10:
        this.U0 = (li.a) r3;
        return;
    L11:
        this.L0.a(((Integer) r3).intValue());
        return;
    L12:
        this.L0.b(((Boolean) r3).booleanValue());
        return;
    L13:
        q1 r5 = this.L0;
        r5.a((u1) r3);
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.d2
    protected void a(long r1, boolean r3) {
        super.a(r1, r3);
        if (this.T0 == false) goto L5;
        this.L0.h();
    L6:
        this.P0 = r1;
        this.Q0 = true;
        this.R0 = true;
        return;
    L5:
        this.L0.b();
        goto L6
    }

    @Override // com.applovin.impl.gd
    protected void a(d9 r6, MediaFormat r7) {
        d9 r0 = this.O0;
        int[] r2 = null;
        if (r0 == null) goto L6;
        r6 = r0;
    L40:
        this.L0.a(r6, 0, r2);     // Catch: q1.a -> L37
        return;
    L37:
        e = move-exception;
        throw a(e, e.a, 5001);
    L6:
        if (I() == null) goto L40;
        if ("audio/raw".equals(r6.m) == false) goto L12;
    L10:
        int r1 = r6.B;
    L23:
        d9 r8 = new d9.b().f("audio/raw").j(r1).e(r6.C).f(r6.D).c(r7.getInteger("channel-count")).n(r7.getInteger("sample-rate")).a();
        if (this.N0 == true) goto L26;
    L34:
        r6 = r8;
        goto L40
    L26:
        if (r8.z != 6) goto L34;
        int r3 = r6.z;
        if (r3 >= 6) goto L34;
        int[] r4 = new int[r3];
        int r5 = 0;
    L31:
        if (r5 >= r6.z) goto L33;
        r4[r5] = r5;
        r5 = r5 + 1;
        goto L31
    L33:
        r2 = r4;
        goto L34
    L12:
        if (yp.a < 24) goto L17;
        if (r7.containsKey("pcm-encoding") == false) goto L17;
        r1 = r7.getInteger("pcm-encoding");
    L17:
        if (r7.containsKey("v-bits-per-sample") == false) goto L20;
        r1 = yp.d(r7.getInteger("v-bits-per-sample"));
        goto L23
    L20:
        if ("audio/raw".equals(r6.m) == true) goto L10;
        r1 = 2;
        goto L23
    }

    @Override // com.applovin.impl.bd
    public void a(mh r2) {
        this.L0.a(r2);
    }

    @Override // com.applovin.impl.gd
    protected void a(Exception r3) {
        kc.a("MediaCodecAudioRenderer", "Audio codec error", r3);
        this.K0.a(r3);
    }

    @Override // com.applovin.impl.gd
    protected void a(String r7, long r8, long r10) {
        this.K0.a(r7, r8, r10);
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.d2
    protected void a(boolean r1, boolean r2) {
        super.a(r1, r2);
        this.K0.b(this.E0);
        if (q().a == false) goto L5;
        this.L0.e();
        return;
    L5:
        this.L0.d();
    }

    @Override // com.applovin.impl.gd
    protected boolean a(long r1, long r3, cd r5, ByteBuffer r6, int r7, int r8, int r9, long r10, boolean r12, boolean r13, d9 r14) {
        a1.a(r6);
        if (this.O0 != null) goto L5;
    L8:
        if (r12 == false) goto L26;
        if (r5 == null) goto L11;
        r5.a(r7, false);
    L11:
        this.E0.f += r9;
        this.L0.i();
        return true;
    L26:
        if (this.L0.a(r6, r10, r9) == false) goto L19;
        if (r5 == null) goto L17;
        r5.a(r7, false);
    L17:
        this.E0.e += r9;
        return true;
    L19:
        return false;
    L23:
        e = move-exception;
        throw a(e, e.c, e.b, 5001);
    L20:
        e = move-exception;
        throw a(e, r14, e.b, 5002);
    L5:
        if ((r8 & 2) == 0) goto L8;
        ((cd) a1.a(r5)).a(r7, false);
        return true;
    }

    @Override // com.applovin.impl.gd
    protected void b(n5 r6) {
        if (this.Q0 == true) goto L5;
        return;
    L5:
        if (r6.d() == false) goto L7;
        return;
    L7:
        if (Math.abs(r6.f - this.P0) <= 500000) goto L9;
        this.P0 = r6.f;
    L9:
        this.Q0 = false;
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.li
    public boolean c() {
        if (super.c() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.L0.c() == false) goto L7;
        return true;
    }

    @Override // com.applovin.impl.gd
    protected boolean c(d9 r2) {
        return this.L0.a(r2);
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.li
    public boolean d() {
        if (this.L0.g() == false) goto L5;
    L8:
        return true;
    L5:
        if (super.d() == true) goto L8;
        return false;
    }

    protected void d0() {
        this.R0 = true;
    }

    @Override // com.applovin.impl.gd
    protected void g(String r2) {
        this.K0.a(r2);
    }

    @Override // com.applovin.impl.li, com.applovin.impl.mi
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.applovin.impl.d2, com.applovin.impl.li
    public bd l() {
        return this;
    }

    @Override // com.applovin.impl.bd
    public long p() {
        if (b() != 2) goto L6;
        e0();
    L6:
        return this.P0;
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.d2
    protected void v() {
        this.S0 = true;
        this.L0.b();     // Catch: Throwable -> L10
        super.v();     // Catch: Throwable -> L7
        this.K0.a(this.E0);
        return;
    L7:
        th = move-exception;
        this.K0.a(this.E0);
        throw th;
    L10:
        th = move-exception;
        super.v();     // Catch: Throwable -> L14
        this.K0.a(this.E0);
        throw th;
    L14:
        th = move-exception;
        this.K0.a(this.E0);
        throw th;
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.d2
    protected void w() {
        super.w();     // Catch: Throwable -> L8
        if (this.S0 == false) goto L15;
        this.S0 = false;
        this.L0.reset();
        return;
    L15:
        return;
    L8:
        th = move-exception;
        if (this.S0 == false) goto L12;
        this.S0 = false;
        this.L0.reset();
    L12:
        throw th;
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.d2
    protected void x() {
        super.x();
        this.L0.j();
    }

    @Override // com.applovin.impl.gd, com.applovin.impl.d2
    protected void y() {
        e0();
        this.L0.pause();
        super.y();
    }
}
