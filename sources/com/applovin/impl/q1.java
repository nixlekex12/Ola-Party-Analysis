package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface q1 {

    public static final class a extends Exception {
        public final d9 a;

        public a(String r1, d9 r2) {
            super(r1);
            this.a = r2;
        }

        public a(Throwable r1, d9 r2) {
            super(r1);
            this.a = r2;
        }
    }

    public static final class b extends Exception {
        public final int a;
        public final boolean b;
        public final d9 c;

        public b(int r3, int r4, int r5, int r6, d9 r7, boolean r8, Exception r9) {
            StringBuilder r0 = new StringBuilder();
            r0.append("AudioTrack init failed ");
            r0.append(r3);
            r0.append(" ");
            r0.append("Config(");
            r0.append(r4);
            r0.append(", ");
            r0.append(r5);
            r0.append(", ");
            r0.append(r6);
            r0.append(")");
            if (r8 == false) goto L5;
            String r10 = " (recoverable)";
        L6:
            r0.append(r10);
            super(r0.toString(), r9);
            this.a = r3;
            this.b = r8;
            this.c = r7;
            return;
        L5:
            r10 = "";
            goto L6
        }
    }

    public interface c {
        void a();

        void a(int r1, long r2, long r4);

        void a(long r1);

        void a(Exception r1);

        void a(boolean r1);

        void b();

        void b(long r1);
    }

    public static final class d extends Exception {
        public final long a;
        public final long b;

        public d(long r3, long r5) {
            super("Unexpected audio track timestamp discontinuity: expected " + r5 + ", got " + r3);
            this.a = r3;
            this.b = r5;
        }
    }

    public static final class e extends Exception {
        public final int a;
        public final boolean b;
        public final d9 c;

        public e(int r3, d9 r4, boolean r5) {
            super("AudioTrack write failed: " + r3);
            this.b = r5;
            this.a = r3;
            this.c = r4;
        }
    }

    long a(boolean r1);

    mh a();

    void a(float r1);

    void a(int r1);

    void a(d9 r1, int r2, int[] r3);

    void a(k1 r1);

    void a(mh r1);

    void a(c r1);

    void a(u1 r1);

    boolean a(d9 r1);

    boolean a(ByteBuffer r1, long r2, int r4);

    int b(d9 r1);

    void b();

    void b(boolean r1);

    boolean c();

    void d();

    void e();

    void f();

    boolean g();

    void h();

    void i();

    void j();

    void pause();

    void reset();
}
