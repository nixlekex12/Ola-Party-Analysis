package androidx.emoji2.text;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
@AnyThread
@RequiresApi
@RestrictTo
class i {

    private static class a implements c {

        @NonNull
        private final ByteBuffer a;

        a(@NonNull ByteBuffer r2) {
            this.a = r2;
            r2.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.i.c
        public void a(int r3) throws IOException {
            ByteBuffer r0 = this.a;
            r0.position(r0.position() + r3);
        }

        @Override // androidx.emoji2.text.i.c
        public int b() throws IOException {
            return this.a.getInt();
        }

        @Override // androidx.emoji2.text.i.c
        public long c() throws IOException {
            return i.c(this.a.getInt());
        }

        @Override // androidx.emoji2.text.i.c
        public long getPosition() {
            return this.a.position();
        }

        @Override // androidx.emoji2.text.i.c
        public int readUnsignedShort() throws IOException {
            return i.d(this.a.getShort());
        }
    }

    private static class b {
        private final long a;
        private final long b;

        b(long r1, long r3) {
            this.a = r1;
            this.b = r3;
        }

        long a() {
            return this.a;
        }
    }

    private interface c {
        void a(int r1) throws IOException;

        int b() throws IOException;

        long c() throws IOException;

        long getPosition();

        int readUnsignedShort() throws IOException;
    }

    private static b a(c r12) throws IOException {
        r12.a(4);
        int r1 = r12.readUnsignedShort();
        if (r1 > 100) goto L28;
        r12.a(6);
        int r3 = 0;
        int r4 = 0;
    L6:
        if (r4 >= r1) goto L11;
        int r7 = r12.b();
        r12.a(4);
        long r8 = r12.c();
        r12.a(4);
        if (1835365473 == r7) goto L13;
        r4 = r4 + 1;
    L13:
        if (r8 == (-1)) goto L26;
        r12.a((int) (r8 - r12.getPosition()));
        r12.a(12);
        long r0 = r12.c();
    L16:
        if (r3 >= r0) goto L26;
        int r5 = r12.b();
        long r6 = r12.c();
        long r10 = r12.c();
        if (1164798569 == r5) goto L24;
        if (1701669481 == r5) goto L24;
        r3 = r3 + 1;
    L24:
        return new b(r6 + r8, r10);
    L26:
        throw new IOException("Cannot read metadata.");
    L11:
        r8 = -1;
        goto L13
    L28:
        throw new IOException("Cannot read metadata.");
    }

    static androidx.emoji2.text.flatbuffer.b b(ByteBuffer r2) throws IOException {
        ByteBuffer r3 = r2.duplicate();
        r3.position((int) a(new a(r3)).a());
        return androidx.emoji2.text.flatbuffer.b.h(r3);
    }

    static long c(int r4) {
        return ((long) r4) & 4294967295L;
    }

    static int d(short r1) {
        return r1 & 65535;
    }
}
