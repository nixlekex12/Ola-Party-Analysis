package com.applovin.impl;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public interface o1 {
    public static final ByteBuffer a = null;

    public static final class a {
        public static final a e = null;
        public final int a;
        public final int b;
        public final int c;
        public final int d;

        static {
            e = new a(-1, -1, -1);
        }

        public a(int r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            if (yp.g(r3) == false) goto L5;
            int r4 = yp.b(r3, r2);
        L6:
            this.d = r4;
            return;
        L5:
            r4 = -1;
            goto L6
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.a + ", channelCount=" + this.b + ", encoding=" + this.c + ']';
        }
    }

    public static final class b extends Exception {
        public b(a r3) {
            super("Unhandled format: " + r3);
        }
    }

    static {
        a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    }

    a a(a r1);

    void a(ByteBuffer r1);

    void b();

    boolean c();

    ByteBuffer d();

    void e();

    boolean f();

    void reset();
}
