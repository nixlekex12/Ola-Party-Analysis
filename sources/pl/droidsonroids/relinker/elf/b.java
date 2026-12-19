package pl.droidsonroids.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes12.dex */
public class b extends c {
    public b(i r4, d r5, long r6, int r8) throws IOException {
        ByteBuffer r0 = ByteBuffer.allocate(8);
        if (r5.a == false) goto L5;
        ByteOrder r7 = ByteOrder.BIG_ENDIAN;
    L6:
        r0.order(r7);
        long r9 = r6 + ((long) (r8 * 16));
        this.a = r4.h(r0, r9);
        this.b = r4.h(r0, r9 + 8);
        return;
    L5:
        r7 = ByteOrder.LITTLE_ENDIAN;
        goto L6
    }
}
