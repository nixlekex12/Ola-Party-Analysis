package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    public b() {
    }

    public static b h(ByteBuffer r1) {
        return i(r1, new b());
    }

    public static b i(ByteBuffer r2, b r3) {
        r2.order(ByteOrder.LITTLE_ENDIAN);
        return r3.f(r2.getInt(r2.position()) + r2.position(), r2);
    }

    public b f(int r1, ByteBuffer r2) {
        g(r1, r2);
        return this;
    }

    public void g(int r1, ByteBuffer r2) {
        c(r1, r2);
    }

    public a j(a r2, int r3) {
        int r0 = b(6);
        if (r0 != 0) goto L7;
        return null;
    L7:
        return r2.f(a(d(r0) + (r3 * 4)), this.b);
    }

    public int k() {
        int r0 = b(6);
        if (r0 != 0) goto L7;
        return 0;
    L7:
        return e(r0);
    }

    public int l() {
        int r0 = b(4);
        if (r0 != 0) goto L7;
        return 0;
    L7:
        return this.b.getInt(r0 + this.a);
    }
}
