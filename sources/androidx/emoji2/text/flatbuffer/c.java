package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class c {
    protected int a;
    protected ByteBuffer b;
    private int c;
    private int d;
    Utf8 e;

    public c() {
        this.e = Utf8.a();
    }

    protected int a(int r2) {
        return r2 + this.b.getInt(r2);
    }

    protected int b(int r3) {
        if (r3 < this.d) goto L7;
        return 0;
    L7:
        return this.b.getShort(this.c + r3);
    }

    protected void c(int r1, ByteBuffer r2) {
        this.b = r2;
        if (r2 == null) goto L5;
        this.a = r1;
        int r3 = r1 - r2.getInt(r1);
        this.c = r3;
        short r4 = this.b.getShort(r3);
    L6:
        this.d = r4;
        return;
    L5:
        r4 = 0;
        this.a = 0;
        this.c = 0;
        goto L6
    }

    protected int d(int r2) {
        int r3 = r2 + this.a;
        return (r3 + this.b.getInt(r3)) + 4;
    }

    protected int e(int r2) {
        int r3 = r2 + this.a;
        int r4 = r3 + this.b.getInt(r3);
        return this.b.getInt(r4);
    }
}
