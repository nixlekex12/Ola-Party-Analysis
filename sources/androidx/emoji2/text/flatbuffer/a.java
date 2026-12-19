package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {
    public a() {
    }

    public a f(int r1, ByteBuffer r2) {
        g(r1, r2);
        return this;
    }

    public void g(int r1, ByteBuffer r2) {
        c(r1, r2);
    }

    public int h(int r3) {
        int r0 = b(16);
        if (r0 != 0) goto L7;
        return 0;
    L7:
        return this.b.getInt(d(r0) + (r3 * 4));
    }

    public int i() {
        int r0 = b(16);
        if (r0 != 0) goto L7;
        return 0;
    L7:
        return e(r0);
    }

    public boolean j() {
        int r0 = b(6);
        if (r0 != 0) goto L5;
        return false;
    L5:
        if (this.b.get(r0 + this.a) == 0) goto L9;
        return true;
    L9:
        return false;
    }

    public short k() {
        int r0 = b(14);
        if (r0 != 0) goto L7;
        return 0;
    L7:
        return this.b.getShort(r0 + this.a);
    }

    public int l() {
        int r0 = b(4);
        if (r0 != 0) goto L7;
        return 0;
    L7:
        return this.b.getInt(r0 + this.a);
    }

    public short m() {
        int r0 = b(8);
        if (r0 != 0) goto L7;
        return 0;
    L7:
        return this.b.getShort(r0 + this.a);
    }

    public short n() {
        int r0 = b(12);
        if (r0 != 0) goto L7;
        return 0;
    L7:
        return this.b.getShort(r0 + this.a);
    }
}
