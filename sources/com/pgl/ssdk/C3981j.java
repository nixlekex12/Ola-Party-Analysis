package com.pgl.ssdk;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: com.pgl.ssdk.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C3981j implements InterfaceC3984m {
    private final FileChannel a;
    private final long b;
    private final long c;

    public C3981j(FileChannel r4, long r5, long r7) {
        if (r5 < 0) goto L11;
        if (r7 < 0) goto L9;
        this.a = r4;
        this.b = r5;
        this.c = r7;
        return;
    L9:
        throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(r7)));
    L11:
        throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(r7)));
    }

    private static void a(long r7, long r9, long r11) {
        if (r7 < 0) goto L22;
        if (r9 < 0) goto L20;
        if (r7 > r11) goto L18;
        long r3 = r7 + r9;
        if (r3 < r7) goto L16;
        if (r3 > r11) goto L14;
        return;
    L14:
        throw new IndexOutOfBoundsException("offset (" + r7 + ") + size (" + r9 + ") > source size (" + r11 + ")");
    L16:
        throw new IndexOutOfBoundsException("offset (" + r7 + ") + size (" + r9 + ") overflow");
    L18:
        throw new IndexOutOfBoundsException("offset (" + r7 + ") > source size (" + r11 + ")");
    L20:
        throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(r9)));
    L22:
        throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(r7)));
    }

    public long a() {
        long r0 = this.c;
        if (r0 != (-1)) goto L10;
        return this.a.size();
    L6:
        return 0;
    L10:
        return r0;
    }

    public InterfaceC3984m a(long r9, long r11) {
        long r6 = a();
        a(r9, r11, r6);
        if (r9 != 0) goto L8;
        if (r11 != r6) goto L8;
        return this;
    L8:
        return new C3981j(this.a, this.b + r9, r11);
    }

    public ByteBuffer a(long r8, int r10) throws IOException {
        if (r10 < 0) goto L27;
        ByteBuffer r0 = ByteBuffer.allocate(r10);
        a(r8, r10, a());
        if (r10 != 0) goto L6;
    L24:
        r0.flip();
        return r0;
    L6:
        if (r10 > r0.remaining()) goto L23;
        long r1 = this.b + r8;
        int r9 = r0.limit();
        r0.limit(r0.position() + r10);     // Catch: Throwable -> L19
    L9:
        if (r10 <= 0) goto L18;
        FileChannel r11 = this.a;     // Catch: Throwable -> L19
        monitor-enter(r11);     // Catch: Throwable -> L19
        this.a.position(r1);     // Catch: Throwable -> L15
        int r3 = this.a.read(r0);     // Catch: Throwable -> L15
        monitor-exit(r11);
        r1 = r1 + ((long) r3);
        r10 = r10 - r3;
        goto L9
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L18:
        r0.limit(r9);
    L19:
        th = move-exception;
        r0.limit(r9);
        throw th;
    L23:
        throw new BufferOverflowException();
    L27:
        throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(r10)));
    }
}
