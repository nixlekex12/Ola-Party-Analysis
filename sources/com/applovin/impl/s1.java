package com.applovin.impl;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: loaded from: classes.dex */
final class s1 {
    private final a a;
    private int b;
    private long c;
    private long d;
    private long e;
    private long f;

    private static final class a {
        private final AudioTrack a;
        private final AudioTimestamp b;
        private long c;
        private long d;
        private long e;

        public a(AudioTrack r1) {
            this.a = r1;
            this.b = new AudioTimestamp();
        }

        public long a() {
            return this.e;
        }

        public long b() {
            return this.b.nanoTime / 1000;
        }

        public boolean c() {
            boolean r0 = this.a.getTimestamp(this.b);
            if (r0 == false) goto L8;
            long r1 = this.b.framePosition;
            if (this.d <= r1) goto L7;
            this.c++;
        L7:
            this.d = r1;
            this.e = r1 + (this.c << 32);
        L8:
            return r0;
        }
    }

    public s1(AudioTrack r3) {
        if (yp.a < 19) goto L5;
        this.a = new a(r3);
        f();
        return;
    L5:
        this.a = null;
        a(3);
    }

    private void a(int r7) {
        this.b = r7;
        long r0 = 10000;
        if (r7 != 0) goto L5;
        this.e = 0;
        this.f = -1;
        this.c = System.nanoTime() / 1000;
    L17:
        this.d = r0;
        return;
    L5:
        if (r7 == 1) goto L17;
        if (r7 != 2) goto L9;
    L15:
        r0 = 10000000;
        goto L17
    L9:
        if (r7 == 3) goto L15;
        if (r7 != 4) goto L14;
        r0 = 500000;
        goto L17
    L14:
        throw new IllegalStateException();
    }

    public void a() {
        if (this.b != 4) goto L6;
        f();
        return;
    }

    public boolean a(long r8) {
        a r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        if ((r8 - this.e) < this.d) goto L38;
        this.e = r8;
        boolean r1 = r0.c();
        int r2 = this.b;
        if (r2 != 0) goto L10;
        if (r1 == false) goto L32;
        if (this.a.b() < this.c) goto L37;
        this.f = this.a.a();
        a(1);
    L35:
        return r1;
    L37:
        return false;
    L32:
        if ((r8 - this.c) <= 500000) goto L35;
        a(3);
        goto L35
    L10:
        if (r2 == 1) goto L22;
        if (r2 == 2) goto L20;
        if (r2 != 3) goto L14;
        if (r1 == false) goto L35;
    L26:
        f();
        goto L35
    L14:
        if (r2 == 4) goto L35;
        throw new IllegalStateException();
    L20:
        if (r1 == true) goto L35;
    L22:
        if (r1 == false) goto L26;
        if (this.a.a() <= this.f) goto L35;
        a(2);
        goto L35
    L38:
        return false;
    }

    public long b() {
        a r0 = this.a;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.a();
    }

    public long c() {
        a r0 = this.a;
        if (r0 != null) goto L7;
        return -9223372036854775807L;
    L7:
        return r0.b();
    }

    public boolean d() {
        if (this.b != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public void e() {
        a(4);
    }

    public void f() {
        if (this.a == null) goto L6;
        a(0);
        return;
    }
}
