package org.chromium.net;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class b0 {

    private static final class a extends z {
        private final ByteBuffer a;

        private a(ByteBuffer r1) {
            this.a = r1;
        }

        /* synthetic */ a(ByteBuffer r1, a0 r2) {
            this(r1);
        }

        @Override // org.chromium.net.z
        public long a() {
            return this.a.limit();
        }

        @Override // org.chromium.net.z
        public void b(c0 r5, ByteBuffer r6) {
            if (r6.hasRemaining() == false) goto L11;
            if (r6.remaining() < this.a.remaining()) goto L7;
            r6.put(this.a);
        L8:
            r5.b(false);
            return;
        L7:
            int r0 = this.a.limit();
            ByteBuffer r1 = this.a;
            r1.limit(r1.position() + r6.remaining());
            r6.put(this.a);
            this.a.limit(r0);
            goto L8
        L11:
            throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
        }

        @Override // org.chromium.net.z
        public void c(c0 r3) {
            this.a.position(0);
            r3.d();
        }
    }

    public static z a(byte[] r2) {
        return b(r2, 0, r2.length);
    }

    public static z b(byte[] r1, int r2, int r3) {
        return new a(ByteBuffer.wrap(r1, r2, r3).slice(), null);
    }
}
