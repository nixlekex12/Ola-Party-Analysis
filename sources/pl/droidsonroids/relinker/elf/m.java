package pl.droidsonroids.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes12.dex */
public class m extends f {
    public m(i r4, d r5, int r6) throws IOException {
        ByteBuffer r0 = ByteBuffer.allocate(8);
        if (r5.a == false) goto L5;
        ByteOrder r1 = ByteOrder.BIG_ENDIAN;
    L6:
        r0.order(r1);
        this.a = r4.j(r0, (r5.d + ((long) (r6 * r5.g))) + 44);
        return;
    L5:
        r1 = ByteOrder.LITTLE_ENDIAN;
        goto L6
    }
}
