package pl.droidsonroids.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes12.dex */
public class k extends e {
    public k(i r6, d r7, long r8) throws IOException {
        ByteBuffer r0 = ByteBuffer.allocate(8);
        if (r7.a == false) goto L5;
        ByteOrder r1 = ByteOrder.BIG_ENDIAN;
    L6:
        r0.order(r1);
        long r2 = r7.c + (r8 * ((long) r7.e));
        this.a = r6.j(r0, r2);
        this.b = r6.h(r0, 8 + r2);
        this.c = r6.h(r0, 16 + r2);
        this.d = r6.h(r0, r2 + 40);
        return;
    L5:
        r1 = ByteOrder.LITTLE_ENDIAN;
        goto L6
    }
}
