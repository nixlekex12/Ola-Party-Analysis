package com.applovin.impl;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.AudioTrack$Builder;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class q5 implements q1 {
    public static boolean a0;
    private long A;
    private long B;
    private long C;
    private int D;
    private boolean E;
    private boolean F;
    private long G;
    private float H;
    private o1[] I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private ByteBuffer[] f827J;
    private ByteBuffer K;
    private int L;
    private ByteBuffer M;
    private byte[] N;
    private int O;
    private int P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private int U;
    private u1 V;
    private boolean W;
    private long X;
    private boolean Y;
    private boolean Z;
    private final m1 a;
    private final b b;
    private final boolean c;
    private final b3 d;
    private final ap e;
    private final o1[] f;
    private final o1[] g;
    private final ConditionVariable h;
    private final t1 i;
    private final ArrayDeque j;
    private final boolean k;
    private final int l;
    private i m;
    private final g n;
    private final g o;
    private q1.c p;
    private c q;
    private c r;
    private AudioTrack s;
    private k1 t;
    private f u;
    private f v;
    private mh w;
    private ByteBuffer x;
    private int y;
    private long z;

    class a extends Thread {
        final /* synthetic */ AudioTrack a;
        final /* synthetic */ q5 b;

        a(q5 r1, String r2, AudioTrack r3) {
            this.b = r1;
            this.a = r3;
            super(com.yy.base.taskexecutor.hook.f.f(r2, "\u200bcom.applovin.impl.q5$a"));
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.a.flush();     // Catch: Throwable -> L5
            this.a.release();     // Catch: Throwable -> L5
            q5.a(this.b).open();
            return;
        L5:
            th = move-exception;
            q5.a(this.b).open();
            throw th;
        }
    }

    public interface b {
        long a(long r1);

        mh a(mh r1);

        boolean a(boolean r1);

        o1[] a();

        long b();
    }

    private static final class c {
        public final d9 a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final o1[] i;

        public c(d9 r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, boolean r9, o1[] r10) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
            this.i = r10;
            this.h = a(r8, r9);
        }

        private int a(float r7) {
            int r0 = AudioTrack.getMinBufferSize(this.e, this.f, this.g);
            if (r0 == (-2)) goto L5;
            boolean r1 = true;
        L6:
            a1.b(r1);
            int r2 = yp.a(r0 * 4, ((int) a(250000)) * this.d, Math.max(r0, ((int) a(750000)) * this.d));
            if (r7 != 1.0f) goto L9;
            return r2;
        L9:
            return Math.round(r2 * r7);
        L5:
            r1 = false;
            goto L6
        }

        private int a(int r1, boolean r2) {
            if (r1 == 0) goto L4;
            return r1;
        L4:
            int r3 = this.c;
            if (r3 != 0) goto L7;
            if (r2 == false) goto L18;
            float r4 = 8.0f;
        L20:
            return a(r4);
        L18:
            r4 = 1.0f;
            goto L20
        L7:
            if (r3 != 1) goto L9;
            long r5 = 50000000;
        L12:
            return c(r5);
        L9:
            if (r3 != 2) goto L14;
            r5 = 250000;
            goto L12
        L14:
            throw new IllegalStateException();
        }

        private static AudioAttributes a() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        private static AudioAttributes a(k1 r0, boolean r1) {
            if (r1 == false) goto L6;
            return a();
        L6:
            return r0.a();
        }

        private AudioTrack a(k1 r9, int r10) {
            int r1 = yp.e(r9.c);
            int r2 = this.e;
            int r3 = this.f;
            int r4 = this.g;
            int r5 = this.h;
            if (r10 != 0) goto L7;
            return new AudioTrack(r1, r2, r3, r4, r5, 1);
        L7:
            return new AudioTrack(r1, r2, r3, r4, r5, 1, r10);
        }

        private AudioTrack b(boolean r3, k1 r4, int r5) {
            int r0 = yp.a;
            if (r0 < 29) goto L7;
            return d(r3, r4, r5);
        L7:
            if (r0 < 21) goto L11;
            return c(r3, r4, r5);
        L11:
            return a(r4, r5);
        }

        private int c(long r4) {
            int r0 = q5.b(this.g);
            if (this.g != 5) goto L6;
            r0 = r0 * 2;
        L6:
            return (int) ((r4 * ((long) r0)) / 1000000);
        }

        private AudioTrack c(boolean r8, k1 r9, int r10) {
            return new AudioTrack(a(r9, r8), q5.a(this.e, this.f, this.g), this.h, 1, r10);
        }

        private AudioTrack d(boolean r4, k1 r5, int r6) {
            AudioFormat r0 = q5.a(this.e, this.f, this.g);
            AudioAttributes r7 = a(r5, r4);
            AudioTrack$Builder r8 = l30.a(k30.a(new AudioTrack$Builder(), r7), r0);
            boolean r9 = true;
            AudioTrack$Builder r10 = o30.a(n30.a(m30.a(r8, 1), this.h), r6);
            if (this.c == 1) goto L7;
            r9 = false;
        L7:
            return q30.a(p30.a(r10, r9));
        }

        public long a(long r3) {
            return (r3 * ((long) this.e)) / 1000000;
        }

        public AudioTrack a(boolean r9, k1 r10, int r11) {
            AudioTrack r12 = b(r9, r10, r11);     // Catch: Throwable -> L9 UnsupportedOperationException -> L11
            int r1 = r12.getState();
            if (r1 != 1) goto L15;
            return r12;
        L15:
            r12.release();     // Catch: Exception -> L14
        L8:
            throw new q1.b(r1, this.e, this.f, this.h, this.a, b(), null);
        L9:
            e = move-exception;
            throw new q1.b(0, this.e, this.f, this.h, this.a, b(), e);
        }

        public boolean a(c r3) {
            if (r3.c == this.c) goto L5;
        L13:
            return false;
        L5:
            if (r3.g != this.g) goto L13;
            if (r3.e != this.e) goto L13;
            if (r3.f != this.f) goto L13;
            if (r3.d != this.d) goto L13;
            return true;
        }

        public long b(long r3) {
            return (r3 * 1000000) / ((long) this.e);
        }

        public boolean b() {
            if (this.c == 1) goto L7;
            return false;
        L7:
            return true;
        }

        public long d(long r3) {
            return (r3 * 1000000) / ((long) this.a.A);
        }
    }

    public static class d implements b {
        private final o1[] a;
        private final xj b;
        private final lk c;

        public d(o1... r3) {
            this(r3, new xj(), new lk());
        }

        public d(o1[] r4, xj r5, lk r6) {
            o1[] r0 = new o1[r4.length + 2];
            this.a = r0;
            System.arraycopy(r4, 0, r0, 0, r4.length);
            this.b = r5;
            this.c = r6;
            r0[r4.length] = r5;
            r0[r4.length + 1] = r6;
        }

        @Override // com.applovin.impl.q5.b
        public long a(long r2) {
            return this.c.a(r2);
        }

        @Override // com.applovin.impl.q5.b
        public mh a(mh r3) {
            this.c.b(r3.a);
            this.c.a(r3.b);
            return r3;
        }

        @Override // com.applovin.impl.q5.b
        public boolean a(boolean r2) {
            this.b.a(r2);
            return r2;
        }

        @Override // com.applovin.impl.q5.b
        public o1[] a() {
            return this.a;
        }

        @Override // com.applovin.impl.q5.b
        public long b() {
            return this.b.j();
        }
    }

    public static final class e extends RuntimeException {
        private e(String r1) {
            super(r1);
        }

        /* synthetic */ e(String r1, a r2) {
            this(r1);
        }
    }

    private static final class f {
        public final mh a;
        public final boolean b;
        public final long c;
        public final long d;

        private f(mh r1, boolean r2, long r3, long r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
        }

        /* synthetic */ f(mh r1, boolean r2, long r3, long r5, a r7) {
            this(r1, r2, r3, r5);
        }
    }

    private static final class g {
        private final long a;
        private Exception b;
        private long c;

        public g(long r1) {
            this.a = r1;
        }

        public void a() {
            this.b = null;
        }

        public void a(Exception r6) {
            long r0 = SystemClock.elapsedRealtime();
            if (this.b != null) goto L6;
            this.b = r6;
            this.c = this.a + r0;
        L6:
            if (r0 < this.c) goto L12;
            Exception r1 = this.b;
            if (r1 == r6) goto L10;
            r1.addSuppressed(r6);
        L10:
            Exception r7 = this.b;
            a();
            throw r7;
        }
    }

    private final class h implements t1.a {
        final /* synthetic */ q5 a;

        private h(q5 r1) {
            this.a = r1;
        }

        /* synthetic */ h(q5 r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.impl.t1.a
        public void a(int r11, long r12) {
            if (q5.c(this.a) == null) goto L6;
            long r8 = SystemClock.elapsedRealtime() - q5.g(this.a);
            q5.c(this.a).a(r11, r12, r8);
            return;
        }

        @Override // com.applovin.impl.t1.a
        public void a(long r2) {
            if (q5.c(this.a) == null) goto L6;
            q5.c(this.a).a(r2);
            return;
        }

        @Override // com.applovin.impl.t1.a
        public void a(long r3, long r5, long r7, long r9) {
            String r4 = "Spurious audio timestamp (frame position mismatch): " + r3 + ", " + r5 + ", " + r7 + ", " + r9 + ", " + q5.e(this.a) + ", " + q5.f(this.a);
            if (q5.a0 == true) goto L7;
            kc.d("DefaultAudioSink", r4);
            return;
        L7:
            throw new e(r4, null);
        }

        @Override // com.applovin.impl.t1.a
        public void b(long r3) {
            kc.d("DefaultAudioSink", "Ignoring impossibly large audio latency: " + r3);
        }

        @Override // com.applovin.impl.t1.a
        public void b(long r3, long r5, long r7, long r9) {
            String r4 = "Spurious audio timestamp (system clock mismatch): " + r3 + ", " + r5 + ", " + r7 + ", " + r9 + ", " + q5.e(this.a) + ", " + q5.f(this.a);
            if (q5.a0 == true) goto L7;
            kc.d("DefaultAudioSink", r4);
            return;
        L7:
            throw new e(r4, null);
        }
    }

    private final class i {
        private final Handler a;
        private final AudioTrack$StreamEventCallback b;
        final /* synthetic */ q5 c;

        class a extends AudioTrack$StreamEventCallback {
            final /* synthetic */ q5 a;
            final /* synthetic */ i b;

            a(i r1, q5 r2) {
                this.b = r1;
                this.a = r2;
            }

            public void onDataRequest(AudioTrack r1, int r2) {
                if (r1 != q5.b(this.b.c)) goto L5;
                boolean r3 = true;
            L6:
                a1.b(r3);
                if (q5.c(this.b.c) != null) goto L9;
                return;
            L9:
                if (q5.d(this.b.c) == false) goto L13;
                q5.c(this.b.c).a();
                return;
            L13:
                return;
            L5:
                r3 = false;
                goto L6
            }

            public void onTearDown(AudioTrack r2) {
                if (r2 != q5.b(this.b.c)) goto L5;
                boolean r3 = true;
            L6:
                a1.b(r3);
                if (q5.c(this.b.c) != null) goto L9;
                return;
            L9:
                if (q5.d(this.b.c) == false) goto L13;
                q5.c(this.b.c).a();
                return;
            L13:
                return;
            L5:
                r3 = false;
                goto L6
            }
        }

        public i(q5 r2) {
            this.c = r2;
            this.a = new Handler();
            this.b = new a(this, r2);
        }

        public void a(AudioTrack r3) {
            final Handler r0 = this.a;
            Objects.requireNonNull(r0);
            s30.a(r3, new t30(r0), this.b);
        }

        public void b(AudioTrack r2) {
            r30.a(r2, this.b);
            this.a.removeCallbacksAndMessages(null);
        }
    }

    static {
    }

    public q5(m1 r11, b r12, boolean r13, boolean r14, int r15) {
        this.a = r11;
        this.b = (b) a1.a(r12);
        int r16 = yp.a;
        if (r16 < 21) goto L6;
        if (r13 == false) goto L6;
        boolean r17 = true;
    L7:
        this.c = r17;
        if (r16 < 23) goto L11;
        if (r14 == false) goto L11;
        boolean r18 = true;
    L12:
        this.k = r18;
        if (r16 >= 29) goto L16;
        r15 = 0;
    L16:
        this.l = r15;
        this.h = new ConditionVariable(true);
        this.i = new t1(new h(this, null));
        b3 r19 = new b3();
        this.d = r19;
        ap r110 = new ap();
        this.e = r110;
        ArrayList r111 = new ArrayList();
        Collections.addAll(r111, new y1[]{new ri(), r19, r110});
        Collections.addAll(r111, r12.a());
        this.f = (o1[]) r111.toArray(new o1[0]);
        this.g = new o1[]{new a9()};
        this.H = 1.0f;
        this.t = k1.g;
        this.U = 0;
        this.V = new u1(0, 0.0f);
        mh r112 = mh.d;
        this.v = new f(r112, false, 0, 0, null);
        this.w = r112;
        this.P = -1;
        this.I = new o1[0];
        this.f827J = new ByteBuffer[0];
        this.j = new ArrayDeque();
        this.n = new g(100);
        this.o = new g(100);
        return;
    L11:
        r18 = false;
    L6:
        r17 = false;
        goto L7
    }

    private static int a(int r4, int r5) {
        AudioAttributes r0 = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        int r1 = 8;
    L3:
        if (r1 <= 0) goto L8;
        if (tz.a(new AudioFormat.Builder().setEncoding(r4).setSampleRate(r5).setChannelMask(yp.a(r1)).build(), r0) == true) goto L6;
        r1 = r1 - 1;
        goto L3
    L6:
        return r1;
    L8:
        return 0;
    }

    private static int a(int r2, ByteBuffer r3) {
        switch(r2) {
            case 5: goto L27;
            case 6: goto L27;
            case 7: goto L25;
            case 8: goto L25;
            case 9: goto L19;
            case 10: goto L18;
            case 11: goto L16;
            case 12: goto L16;
            case 13: goto L5;
            case 14: goto L11;
            case 15: goto L9;
            case 16: goto L8;
            case 17: goto L7;
            case 18: goto L27;
            default: goto L5;
        };
    L8:
        return Segment.SHARE_MINIMUM;
    L9:
        return 512;
    L11:
        int r4 = k.a(r3);
        if (r4 != (-1)) goto L15;
        return 0;
    L15:
        return k.a(r3, r4) * 16;
    L16:
        return 2048;
    L18:
        return Segment.SHARE_MINIMUM;
    L19:
        int r5 = of.d(yp.a(r3, r3.position()));
        if (r5 == (-1)) goto L23;
        return r5;
    L23:
        throw new IllegalArgumentException();
    L5:
        throw new IllegalStateException("Unexpected audio encoding: " + r2);
    L7:
        return n.a(r3);
    L25:
        return d7.a(r3);
    L27:
        return k.b(r3);
    }

    private int a(AudioFormat r3, AudioAttributes r4) {
        int r0 = yp.a;
        if (r0 < 31) goto L7;
        return z20.a(r3, r4);
    L7:
        if (a30.a(r3, r4) == true) goto L11;
        return 0;
    L11:
        if (r0 == 30) goto L13;
        return 1;
    L13:
        if (yp.d.startsWith("Pixel") == false) goto L18;
        return 2;
    L18:
        return 1;
    }

    private static int a(AudioTrack r1, ByteBuffer r2, int r3) {
        return r1.write(r2, r3, 1);
    }

    private int a(AudioTrack r11, ByteBuffer r12, int r13, long r14) {
        if (yp.a < 26) goto L7;
        return i30.a(r11, r12, r13, 1, r14 * 1000);
    L7:
        if (this.x != null) goto L10;
        ByteBuffer r0 = ByteBuffer.allocate(16);
        this.x = r0;
        r0.order(ByteOrder.BIG_ENDIAN);
        this.x.putInt(1431633921);
    L10:
        if (this.y != 0) goto L12;
        this.x.putInt(4, r13);
        this.x.putLong(8, r14 * 1000);
        this.x.position(0);
        this.y = r13;
    L12:
        int r15 = this.x.remaining();
        if (r15 <= 0) goto L20;
        int r16 = r11.write(this.x, r15, 1);
        if (r16 >= 0) goto L18;
        this.y = 0;
        return r16;
    L18:
        if (r16 >= r15) goto L20;
        return 0;
    L20:
        int r17 = a(r11, r12, r13);
        if (r17 >= 0) goto L24;
        this.y = 0;
        return r17;
    L24:
        this.y -= r17;
        return r17;
    }

    static /* synthetic */ AudioFormat a(int r0, int r1, int r2) {
        return b(r0, r1, r2);
    }

    static /* synthetic */ ConditionVariable a(q5 r0) {
        return r0.h;
    }

    private static Pair a(d9 r7, m1 r8) {
        if (r8 != null) goto L5;
        return null;
    L5:
        int r1 = df.b((String) a1.a(r7.m), r7.j);
        int r5 = 6;
        if (r1 == 5) goto L17;
        if (r1 == 6) goto L17;
        if (r1 == 18) goto L17;
        if (r1 == 17) goto L17;
        if (r1 == 7) goto L17;
        if (r1 == 8) goto L17;
        if (r1 == 14) goto L17;
        return null;
    L17:
        if (r1 == 18) goto L19;
    L21:
        if (r1 == 8) goto L23;
    L26:
        if (r8.a(r1) == true) goto L28;
        return null;
    L28:
        if (r1 == 18) goto L30;
        r5 = r7.z;
        if (r5 <= r8.c()) goto L38;
        return null;
    L38:
        int r9 = c(r5);
        if (r9 != 0) goto L42;
        return null;
    L42:
        return Pair.create(Integer.valueOf(r1), Integer.valueOf(r9));
    L30:
        if (yp.a < 29) goto L38;
        r5 = a(18, r7.A);
        if (r5 != 0) goto L38;
        kc.d("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
        return null;
    L23:
        if (r8.a(8) == true) goto L26;
        r1 = 7;
        goto L26
    L19:
        if (r8.a(18) == true) goto L21;
        r1 = 6;
        goto L26
    }

    private void a(long r12) {
        if (z() == false) goto L5;
        mh r0 = this.b.a(n());
    L6:
        mh r2 = r0;
        if (z() == false) goto L9;
        boolean r1 = this.b.a(p());
    L10:
        boolean r3 = r1;
        this.j.add(new f(r2, r3, Math.max(0, r12), this.r.b(r()), null));
        y();
        q1.c r13 = this.p;
        if (r13 == null) goto L14;
        r13.a(r1);
        return;
    L14:
        return;
    L9:
        r1 = false;
        goto L10
    L5:
        r0 = mh.d;
        goto L6
    }

    private static void a(AudioTrack r0, float r1) {
        r0.setVolume(r1);
    }

    private void a(mh r10, boolean r11) {
        f r0 = o();
        if (r10.equals(r0.a) == true) goto L5;
    L6:
        f r1 = new f(r10, r11, -9223372036854775807L, -9223372036854775807L, null);
        if (t() == false) goto L9;
        this.u = r1;
        return;
    L9:
        this.v = r1;
        return;
    L5:
        if (r11 != r0.b) goto L6;
    }

    private void a(ByteBuffer r13, long r14) {
        if (r13.hasRemaining() == true) goto L5;
        return;
    L5:
        ByteBuffer r0 = this.M;
        boolean r2 = true;
        if (r0 == null) goto L11;
        if (r0 != r13) goto L9;
        boolean r1 = true;
    L10:
        a1.a(r1);
    L19:
        int r3 = r13.remaining();
        if (yp.a >= 21) goto L28;
        int r15 = this.i.b(this.B);
        if (r15 <= 0) goto L26;
        int r16 = this.s.write(this.N, this.O, Math.min(r3, r15));
        if (r16 <= 0) goto L35;
        this.O += r16;
        r13.position(r13.position() + r16);
    L35:
        this.X = SystemClock.elapsedRealtime();
        if (r16 >= 0) goto L48;
        boolean r17 = e(r16);
        if (r17 == false) goto L40;
        u();
    L40:
        q1.e r18 = new q1.e(r16, this.r.a, r17);
        q1.c r19 = this.p;
        if (r19 == null) goto L44;
        r19.a(r18);
    L44:
        if (r18.b == true) goto L47;
        this.o.a(r18);
        return;
    L47:
        throw r18;
    L48:
        this.o.a();
        if (a(this.s) == false) goto L61;
        long r4 = this.C;
        if (r4 <= 0) goto L54;
        this.Z = false;
    L54:
        if (this.S == false) goto L61;
        if (this.p == null) goto L61;
        if (r16 >= r3) goto L61;
        if (this.Z == true) goto L61;
        this.p.b(this.i.c(r4));
    L61:
        int r110 = this.r.c;
        if (r110 != 0) goto L64;
        this.B += (long) r16;
    L64:
        if (r16 != r3) goto L73;
        if (r110 != 0) goto L67;
    L71:
        this.M = null;
        return;
    L67:
        if (r13 == this.K) goto L70;
        r2 = false;
    L70:
        a1.b(r2);
        this.C += (long) (this.D * this.L);
        goto L71
    L73:
        return;
    L26:
        r16 = 0;
        goto L35
    L28:
        if (this.W == true) goto L30;
        r16 = a(this.s, r13, r3);
        goto L35
    L30:
        if (r14 == (-9223372036854775807L)) goto L32;
        boolean r5 = true;
    L33:
        a1.b(r5);
        r16 = a(this.s, r13, r3, r14);
        goto L35
    L32:
        r5 = false;
        goto L33
    L9:
        r1 = false;
        goto L10
    L11:
        this.M = r13;
        if (yp.a >= 21) goto L19;
        int r6 = r13.remaining();
        byte[] r7 = this.N;
        if (r7 != null) goto L16;
    L17:
        this.N = new byte[r6];
    L18:
        int r8 = r13.position();
        r13.get(this.N, 0, r6);
        r13.position(r8);
        this.O = 0;
        goto L19
    L16:
        if (r7.length >= r6) goto L18;
        goto L17
    }

    private static boolean a(AudioTrack r2) {
        if (yp.a >= 29) goto L5;
    L7:
        return false;
    L5:
        if (j30.a(r2) == false) goto L7;
        return true;
    }

    private boolean a(d9 r5, k1 r6) {
        if (yp.a >= 29) goto L5;
        return false;
    L5:
        if (this.l == 0) goto L40;
        int r0 = df.b((String) a1.a(r5.m), r5.j);
        if (r0 != 0) goto L10;
        return false;
    L10:
        int r2 = yp.a(r5.z);
        if (r2 != 0) goto L13;
        return false;
    L13:
        int r7 = a(b(r5.A, r2, r0), r6.a());
        if (r7 != 0) goto L16;
        return false;
    L16:
        if (r7 == 1) goto L23;
        if (r7 != 2) goto L21;
        return true;
    L21:
        throw new IllegalStateException();
    L23:
        if (r5.C == 0) goto L25;
    L28:
        boolean r8 = true;
    L30:
        if (this.l != 1) goto L32;
        boolean r9 = true;
    L33:
        if (r8 == false) goto L35;
        if (r9 == false) goto L35;
        return false;
    L35:
        return true;
    L32:
        r9 = false;
        goto L33
    L25:
        if (r5.D != 0) goto L28;
        r8 = false;
        goto L30
    L40:
        return false;
    }

    static /* synthetic */ int b(int r0) {
        return d(r0);
    }

    private long b(long r5) {
    L3:
        if (this.j.isEmpty() == true) goto L7;
        if (r5 < ((f) this.j.getFirst()).d) goto L7;
        this.v = (f) this.j.remove();
    L7:
        f r0 = this.v;
        long r1 = r5 - r0.d;
        if (r0.a.equals(mh.d) == false) goto L12;
        return this.v.c + r1;
    L12:
        if (this.j.isEmpty() == false) goto L15;
        long r6 = this.b.a(r1);
        return this.v.c + r6;
    L15:
        f r2 = (f) this.j.getFirst();
        long r7 = yp.a(r2.d - r5, this.v.a.a);
        return r2.c - r7;
    }

    private static AudioFormat b(int r1, int r2, int r3) {
        return new AudioFormat.Builder().setSampleRate(r1).setChannelMask(r2).setEncoding(r3).build();
    }

    static /* synthetic */ AudioTrack b(q5 r0) {
        return r0.s;
    }

    private void b(AudioTrack r2) {
        if (this.m != null) goto L5;
        this.m = new i(this);
    L5:
        this.m.a(r2);
    }

    private static void b(AudioTrack r0, float r1) {
        r0.setStereoVolume(r1, r1);
    }

    private void b(mh r3) {
        if (t() == false) goto L10;
        PlaybackParams r4 = d30.a(c30.a(b30.a(w20.a(new PlaybackParams()), r3.a), r3.b), 2);
        e30.a(this.s, r4);     // Catch: IllegalArgumentException -> L7
    L9:
        r3 = new mh(g30.a(f30.a(this.s)), h30.a(f30.a(this.s)));
        this.i.a(r3.a);
    L7:
        e = move-exception;
        kc.c("DefaultAudioSink", "Failed to set playback params", e);
    L10:
        this.w = r3;
    }

    private static boolean b(d9 r0, m1 r1) {
        if (a(r0, r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    private static int c(int r2) {
        int r0 = yp.a;
        if (r0 > 28) goto L15;
        if (r2 != 7) goto L8;
        r2 = 8;
        goto L15
    L8:
        if (r2 != 3) goto L10;
    L13:
        r2 = 6;
        goto L15
    L10:
        if (r2 == 4) goto L13;
        if (r2 == 5) goto L13;
    L15:
        if (r0 > 26) goto L22;
        if ("fugu".equals(yp.b) == false) goto L22;
        if (r2 != 1) goto L22;
        r2 = 2;
    L22:
        return yp.a(r2);
    }

    private long c(long r4) {
        return r4 + this.r.b(this.b.b());
    }

    static /* synthetic */ q1.c c(q5 r0) {
        return r0.p;
    }

    private static int d(int r0) {
        switch(r0) {
            case 5: goto L27;
            case 6: goto L25;
            case 7: goto L23;
            case 8: goto L21;
            case 9: goto L19;
            case 10: goto L17;
            case 11: goto L15;
            case 12: goto L13;
            case 13: goto L4;
            case 14: goto L11;
            case 15: goto L9;
            case 16: goto L7;
            case 17: goto L5;
            case 18: goto L25;
            default: goto L4;
        };
    L5:
        return 336000;
    L7:
        return 256000;
    L9:
        return JosStatusCodes.RTN_CODE_COMMON_ERROR;
    L11:
        return 3062500;
    L13:
        return 7000;
    L15:
        return 16000;
    L17:
        return 100000;
    L19:
        return 40000;
    L21:
        return 2250000;
    L23:
        return 192000;
    L25:
        return 768000;
    L27:
        return 80000;
    L4:
        throw new IllegalArgumentException();
    }

    private void d(long r6) {
        int r0 = this.I.length;
        int r1 = r0;
    L3:
        if (r1 < 0) goto L22;
        if (r1 <= 0) goto L6;
        ByteBuffer r2 = this.f827J[r1 - 1];
    L10:
        if (r1 == r0) goto L11;
        o1 r3 = this.I[r1];
        if (r1 <= this.P) goto L15;
        r3.a(r2);
    L15:
        ByteBuffer r4 = r3.d();
        this.f827J[r1] = r4;
        if (r4.hasRemaining() == false) goto L19;
        r1 = r1 + 1;
    L19:
        if (r2.hasRemaining() == true) goto L20;
        r1 = r1 - 1;
        goto L3
    L20:
        return;
    L11:
        a(r2, r6);
        goto L19
    L6:
        r2 = this.K;
        if (r2 != null) goto L10;
        r2 = o1.a;
        goto L10
    }

    static /* synthetic */ boolean d(q5 r0) {
        return r0.S;
    }

    static /* synthetic */ long e(q5 r2) {
        return r2.q();
    }

    private static boolean e(int r2) {
        if (yp.a < 24) goto L7;
        if (r2 != (-6)) goto L7;
    L8:
        return true;
    L7:
        if (r2 == (-32)) goto L8;
        return false;
    }

    static /* synthetic */ long f(q5 r2) {
        return r2.r();
    }

    private boolean f(int r2) {
        if (this.c == true) goto L5;
    L7:
        return false;
    L5:
        if (yp.f(r2) == false) goto L7;
        return true;
    }

    static /* synthetic */ long g(q5 r2) {
        return r2.X;
    }

    private AudioTrack k() {
        return ((c) a1.a(this.r)).a(this.W, this.t, this.U);
    L4:
        e = move-exception;
        u();
        q1.c r1 = this.p;
        if (r1 == null) goto L8;
        r1.a(e);
    L8:
        throw e;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    private boolean l() {
        if (this.P != (-1)) goto L6;
        this.P = 0;
    L5:
        boolean r0 = true;
    L7:
        int r4 = this.P;
        o1[] r5 = this.I;
        if (r4 >= r5.length) goto L16;
        o1 r6 = r5[r4];
        if (r0 == false) goto L12;
        r6.e();
    L12:
        d(-9223372036854775807L);
        if (r6.c() == true) goto L15;
        return false;
    L15:
        this.P++;
        goto L5
    L16:
        ByteBuffer r1 = this.M;
        if (r1 == null) goto L21;
        a(r1, -9223372036854775807L);
        if (this.M == null) goto L21;
        return false;
    L21:
        this.P = -1;
        return true;
    L6:
        r0 = false;
        goto L7
    }

    private void m() {
        int r0 = 0;
    L3:
        o1[] r1 = this.I;
        if (r0 >= r1.length) goto L6;
        o1 r2 = r1[r0];
        r2.b();
        this.f827J[r0] = r2.d();
        r0 = r0 + 1;
        goto L3
    }

    private mh n() {
        return o().a;
    }

    private f o() {
        f r0 = this.u;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (this.j.isEmpty() == true) goto L9;
        return (f) this.j.getLast();
    L9:
        return this.v;
    }

    private long q() {
        c r0 = this.r;
        if (r0.c != 0) goto L6;
        return this.z / ((long) r0.b);
    L6:
        return this.A;
    }

    private long r() {
        c r0 = this.r;
        if (r0.c != 0) goto L6;
        return this.B / ((long) r0.d);
    L6:
        return this.C;
    }

    private void s() {
        this.h.block();
        AudioTrack r0 = k();
        this.s = r0;
        if (a(r0) == false) goto L7;
        b(this.s);
        if (this.l == 3) goto L7;
        AudioTrack r1 = this.s;
        d9 r2 = this.r.a;
        y20.a(r1, r2.C, r2.D);
    L7:
        this.U = this.s.getAudioSessionId();
        t1 r3 = this.i;
        AudioTrack r4 = this.s;
        c r5 = this.r;
        if (r5.c != 2) goto L10;
        boolean r6 = true;
    L11:
        r3.a(r4, r6, r5.g, r5.d, r5.h);
        x();
        int r7 = this.V.a;
        if (r7 == 0) goto L14;
        this.s.attachAuxEffect(r7);
        this.s.setAuxEffectSendLevel(this.V.b);
    L14:
        this.F = true;
        return;
    L10:
        r6 = false;
        goto L11
    }

    private boolean t() {
        if (this.s == null) goto L5;
        return true;
    L5:
        return false;
    }

    private void u() {
        if (this.r.b() == true) goto L5;
        return;
    L5:
        this.Y = true;
    }

    private void v() {
        if (this.R == true) goto L6;
        this.R = true;
        this.i.d(r());
        this.s.stop();
        this.y = 0;
        return;
    }

    private void w() {
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.Z = false;
        this.D = 0;
        this.v = new f(n(), p(), 0, 0, null);
        this.G = 0;
        this.u = null;
        this.j.clear();
        this.K = null;
        this.L = 0;
        this.M = null;
        this.R = false;
        this.Q = false;
        this.P = -1;
        this.x = null;
        this.y = 0;
        this.e.k();
        m();
    }

    private void x() {
        if (t() == true) goto L6;
        return;
    L6:
        if (yp.a < 21) goto L8;
        a(this.s, this.H);
        return;
    L8:
        b(this.s, this.H);
    }

    private void y() {
        o1[] r0 = this.r.i;
        ArrayList r1 = new ArrayList();
        int r2 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L9;
        o1 r4 = r0[r3];
        if (r4.f() == false) goto L7;
        r1.add(r4);
    L8:
        r3 = r3 + 1;
        goto L3
    L7:
        r4.b();
        goto L8
    L9:
        int r5 = r1.size();
        this.I = (o1[]) r1.toArray(new o1[r5]);
        this.f827J = new ByteBuffer[r5];
        m();
    }

    private boolean z() {
        if (this.W == false) goto L5;
    L9:
        return false;
    L5:
        if ("audio/raw".equals(this.r.a.m) == false) goto L9;
        if (f(this.r.a.B) == true) goto L9;
        return true;
    }

    @Override // com.applovin.impl.q1
    public long a(boolean r5) {
        if (t() == true) goto L5;
        return Long.MIN_VALUE;
    L5:
        if (this.F == false) goto L8;
        return Long.MIN_VALUE;
    L8:
        return c(b(Math.min(this.i.a(r5), this.r.b(r()))));
    }

    @Override // com.applovin.impl.q1
    public mh a() {
        if (this.k == false) goto L6;
        return this.w;
    L6:
        return n();
    }

    @Override // com.applovin.impl.q1
    public void a(float r2) {
        if (this.H == r2) goto L6;
        this.H = r2;
        x();
        return;
    }

    @Override // com.applovin.impl.q1
    public void a(int r2) {
        if (this.U == r2) goto L10;
        this.U = r2;
        if (r2 == 0) goto L7;
        boolean r3 = true;
    L8:
        this.T = r3;
        b();
        return;
    L7:
        r3 = false;
        goto L8
    }

    @Override // com.applovin.impl.q1
    public void a(d9 r15, int r16, int[] r17) {
        if ("audio/raw".equals(r15.m) == false) goto L28;
        a1.a(yp.g(r15.B));
        int r0 = yp.b(r15.B, r15.z);
        if (f(r15.B) == false) goto L7;
        o1[] r2 = this.g;
    L8:
        this.e.a(r15.C, r15.D);
        if (yp.a < 21) goto L11;
    L16:
        int[] r6 = r17;
    L17:
        this.d.a(r6);
        o1.a r5 = new o1.a(r15.A, r15.z, r15.B);
        int r7 = r2.length;
        int r8 = 0;
    L18:
        if (r8 >= r7) goto L27;
        o1 r9 = r2[r8];
        o1.a r10 = r9.a(r5);     // Catch: o1.b -> L24
        if (r9.f() == false) goto L23;
        r5 = r10;
    L23:
        r8 = r8 + 1;
    L24:
        e = move-exception;
        throw new q1.a(e, r15);
    L27:
        int r11 = r5.c;
        int r12 = r5.a;
        int r13 = yp.a(r5.b);
        o1[] r14 = r2;
        int r18 = r11;
        int r19 = yp.b(r11, r5.b);
        int r20 = 0;
    L35:
        if (r18 == 0) goto L45;
        if (r13 == 0) goto L43;
        this.Y = false;
        c r110 = new c(r15, r0, r20, r19, r12, r13, r18, r16, this.k, r14);
        if (t() == false) goto L40;
        this.q = r110;
        return;
    L40:
        this.r = r110;
        return;
    L43:
        throw new q1.a("Invalid output channel config (mode=" + r20 + ") for: " + r15, r15);
    L45:
        throw new q1.a("Invalid output encoding (mode=" + r20 + ") for: " + r15, r15);
    L11:
        if (r15.z != 8) goto L16;
        if (r17 != null) goto L16;
        r6 = new int[6];
        int r21 = 0;
    L14:
        if (r21 >= 6) goto L17;
        r6[r21] = r21;
        r21 = r21 + 1;
        goto L14
    L7:
        r2 = this.f;
        goto L8
    L28:
        o1[] r1 = new o1[0];
        int r22 = r15.A;
        if (a(r15, this.t) == false) goto L31;
        r14 = r1;
        r18 = df.b((String) a1.a(r15.m), r15.j);
        r13 = yp.a(r15.z);
        r0 = -1;
        r19 = -1;
        r12 = r22;
        r20 = 1;
        goto L35
    L31:
        Pair r23 = a(r15, this.a);
        if (r23 == null) goto L47;
        r14 = r1;
        r18 = ((Integer) r23.first).intValue();
        r0 = -1;
        r19 = -1;
        r13 = ((Integer) r23.second).intValue();
        r12 = r22;
        r20 = 2;
        goto L35
    L47:
        throw new q1.a("Unable to configure passthrough for: " + r15, r15);
    }

    @Override // com.applovin.impl.q1
    public void a(k1 r2) {
        if (this.t.equals(r2) == false) goto L5;
        return;
    L5:
        this.t = r2;
        if (this.W == false) goto L8;
        return;
    L8:
        b();
    }

    @Override // com.applovin.impl.q1
    public void a(mh r5) {
        mh r0 = new mh(yp.a(r5.a, 0.1f, 8.0f), yp.a(r5.b, 0.1f, 8.0f));
        if (this.k == true) goto L5;
    L7:
        a(r0, p());
        return;
    L5:
        if (yp.a < 23) goto L7;
        b(r0);
    }

    @Override // com.applovin.impl.q1
    public void a(q1.c r1) {
        this.p = r1;
    }

    @Override // com.applovin.impl.q1
    public void a(u1 r5) {
        if (this.V.equals(r5) == false) goto L5;
        return;
    L5:
        int r0 = r5.a;
        float r1 = r5.b;
        AudioTrack r2 = this.s;
        if (r2 != null) goto L8;
    L12:
        this.V = r5;
        return;
    L8:
        if (this.V.a == r0) goto L10;
        r2.attachAuxEffect(r0);
    L10:
        if (r0 == 0) goto L12;
        this.s.setAuxEffectSendLevel(r1);
        goto L12
    }

    @Override // com.applovin.impl.q1
    public boolean a(d9 r1) {
        if (b(r1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.applovin.impl.q1
    public boolean a(ByteBuffer r18, long r19, int r21) {
        ByteBuffer r5 = this.K;
        if (r5 == null) goto L7;
        if (r18 == r5) goto L7;
        boolean r6 = false;
    L8:
        a1.a(r6);
        if (this.q == null) goto L26;
        if (l() == true) goto L14;
        return false;
    L14:
        if (this.q.a(this.r) == true) goto L19;
        v();
        if (g() == false) goto L18;
        return false;
    L18:
        b();
    L24:
        a(r19);
        goto L26
    L19:
        this.r = this.q;
        this.q = null;
        if (a(this.s) == false) goto L24;
        if (this.l == 3) goto L24;
        x20.a(this.s);
        AudioTrack r7 = this.s;
        d9 r9 = this.r.a;
        y20.a(r7, r9.C, r9.D);
        this.Z = true;
    L26:
        if (t() == false) goto L99;
    L35:
        this.n.a();
        if (this.F == false) goto L46;
        this.G = Math.max(0, r19);
        this.E = false;
        this.F = false;
        if (this.k == true) goto L40;
    L42:
        a(r19);
        if (this.S == false) goto L46;
        j();
        goto L46
    L40:
        if (yp.a < 23) goto L42;
        b(this.w);
    L46:
        if (this.i.g(r()) == true) goto L49;
        return false;
    L49:
        if (this.K == null) goto L51;
    L90:
        d(r19);
        if (this.K.hasRemaining() == true) goto L95;
        this.K = null;
        this.L = 0;
        return true;
    L95:
        if (this.i.f(r()) == false) goto L98;
        kc.d("DefaultAudioSink", "Resetting stalled audio track");
        b();
        return true;
    L98:
        return false;
    L51:
        if (r18.order() != ByteOrder.LITTLE_ENDIAN) goto L53;
        boolean r8 = true;
    L54:
        a1.a(r8);
        if (r18.hasRemaining() == true) goto L57;
        return true;
    L57:
        c r10 = this.r;
        if (r10.c == 0) goto L65;
        if (this.D != 0) goto L65;
        int r11 = a(r10.g, r18);
        this.D = r11;
        if (r11 != 0) goto L65;
        return true;
    L65:
        if (this.u != null) goto L67;
    L70:
        long r12 = this.G + this.r.d(q() - this.e.j());
        if (this.E == true) goto L76;
        if (Math.abs(r12 - r19) <= 200000) goto L76;
        this.p.a(new q1.d(r19, r12));
        this.E = true;
    L76:
        if (this.E == false) goto L86;
        if (l() == true) goto L80;
        return false;
    L80:
        long r13 = r19 - r12;
        this.G += r13;
        this.E = false;
        a(r19);
        q1.c r14 = this.p;
        if (r14 == null) goto L86;
        if (r13 == 0) goto L86;
        r14.b();
    L86:
        if (this.r.c != 0) goto L88;
        this.z += (long) r18.remaining();
    L89:
        this.K = r18;
        this.L = r21;
        goto L90
    L88:
        this.A += (long) (this.D * r21);
        goto L89
    L67:
        if (l() == true) goto L69;
        return false;
    L69:
        a(r19);
        this.u = null;
        goto L70
    L53:
        r8 = false;
        goto L54
    L99:
        s();     // Catch: q1.b -> L29
    L29:
        e = move-exception;
        if (e.b == true) goto L34;
        this.n.a(e);
        return false;
    L34:
        throw e;
    L7:
        r6 = true;
        goto L8
    }

    @Override // com.applovin.impl.q1
    public int b(d9 r4) {
        if ("audio/raw".equals(r4.m) == false) goto L19;
        if (yp.g(r4.B) == true) goto L8;
        kc.d("DefaultAudioSink", "Invalid PCM encoding: " + r4.B);
        return 0;
    L8:
        int r5 = r4.B;
        if (r5 != 2) goto L11;
    L17:
        return 2;
    L11:
        if (this.c == true) goto L13;
        return 1;
    L13:
        if (r5 == 4) goto L17;
        return 1;
    L19:
        if (this.Y == true) goto L24;
        if (a(r4, this.t) == false) goto L24;
        return 2;
    L24:
        if (b(r4, this.a) == false) goto L26;
        return 2;
    L26:
        return 0;
    }

    @Override // com.applovin.impl.q1
    public void b() {
        if (t() == false) goto L19;
        w();
        if (this.i.d() == false) goto L8;
        this.s.pause();
    L8:
        if (a(this.s) == false) goto L10;
        ((i) a1.a(this.m)).b(this.s);
    L10:
        AudioTrack r0 = this.s;
        this.s = null;
        if (yp.a < 21) goto L13;
    L15:
        c r2 = this.q;
        if (r2 == null) goto L18;
        this.r = r2;
        this.q = null;
    L18:
        this.i.g();
        this.h.close();
        com.yy.base.taskexecutor.hook.f.h(new a(this, "ExoPlayer:AudioTrackReleaseThread", r0), "\u200bcom.applovin.impl.q5").start();
        goto L19
    L13:
        if (this.T == true) goto L15;
        this.U = 0;
    L19:
        this.o.a();
        this.n.a();
    }

    @Override // com.applovin.impl.q1
    public void b(boolean r2) {
        a(n(), r2);
    }

    @Override // com.applovin.impl.q1
    public boolean c() {
        if (t() == true) goto L5;
    L10:
        return true;
    L5:
        if (this.Q == true) goto L7;
    L9:
        return false;
    L7:
        if (g() == true) goto L9;
        goto L9
    }

    @Override // com.applovin.impl.q1
    public void d() {
        if (this.W == false) goto L6;
        this.W = false;
        b();
        return;
    }

    @Override // com.applovin.impl.q1
    public void e() {
        if (yp.a < 21) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        a1.b(this.T);
        if (this.W == true) goto L10;
        this.W = true;
        b();
        return;
    L10:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.applovin.impl.q1
    public void f() {
        if (this.Q == false) goto L5;
        return;
    L5:
        if (t() == true) goto L7;
        return;
    L7:
        if (l() == false) goto L12;
        v();
        this.Q = true;
        return;
    }

    @Override // com.applovin.impl.q1
    public boolean g() {
        if (t() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.i.e(r()) == false) goto L7;
        return true;
    }

    @Override // com.applovin.impl.q1
    public void h() {
        if (yp.a >= 25) goto L6;
        b();
        return;
    L6:
        this.o.a();
        this.n.a();
        if (t() == true) goto L9;
        return;
    L9:
        w();
        if (this.i.d() == false) goto L12;
        this.s.pause();
    L12:
        this.s.flush();
        this.i.g();
        t1 r1 = this.i;
        AudioTrack r2 = this.s;
        c r0 = this.r;
        if (r0.c != 2) goto L15;
        boolean r3 = true;
    L16:
        r1.a(r2, r3, r0.g, r0.d, r0.h);
        this.F = true;
        return;
    L15:
        r3 = false;
        goto L16
    }

    @Override // com.applovin.impl.q1
    public void i() {
        this.E = true;
    }

    @Override // com.applovin.impl.q1
    public void j() {
        this.S = true;
        if (t() == false) goto L6;
        this.i.i();
        this.s.play();
        return;
    }

    public boolean p() {
        return o().b;
    }

    @Override // com.applovin.impl.q1
    public void pause() {
        this.S = false;
        if (t() == true) goto L5;
        return;
    L5:
        if (this.i.f() == false) goto L9;
        this.s.pause();
        return;
    }

    @Override // com.applovin.impl.q1
    public void reset() {
        b();
        o1[] r0 = this.f;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        r0[r3].reset();
        r3 = r3 + 1;
        goto L3
    L5:
        o1[] r2 = this.g;
        int r4 = r2.length;
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L8;
        r2[r5].reset();
        r5 = r5 + 1;
        goto L6
    L8:
        this.S = false;
        this.Y = false;
    }
}
