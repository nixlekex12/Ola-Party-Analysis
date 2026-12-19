package pl.droidsonroids.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes12.dex */
public class j extends e {
    public j(i r6, d r7, long r8) throws IOException {
        ByteBuffer r0 = ByteBuffer.allocate(4);
        if (r7.a == false) goto L5;
        ByteOrder r1 = ByteOrder.BIG_ENDIAN;
    L6:
        r0.order(r1);
        long r2 = r7.c + (r8 * ((long) r7.e));
        this.a = r6.j(r0, r2);
        this.b = r6.j(r0, 4 + r2);
        this.c = r6.j(r0, 8 + r2);
        this.d = r6.j(r0, r2 + 20);
        return;
    L5:
        r1 = ByteOrder.LITTLE_ENDIAN;
        goto L6
    }
}
