package pl.droidsonroids.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes12.dex */
public class h extends d {
    private final i j;

    public h(boolean r4, i r5) throws IOException {
        this.a = r4;
        this.j = r5;
        ByteBuffer r0 = ByteBuffer.allocate(8);
        if (r4 == false) goto L5;
        ByteOrder r6 = ByteOrder.BIG_ENDIAN;
    L6:
        r0.order(r6);
        this.b = r5.g(r0, 16);
        this.c = r5.h(r0, 32);
        this.d = r5.h(r0, 40);
        this.e = r5.g(r0, 54);
        this.f = r5.g(r0, 56);
        this.g = r5.g(r0, 58);
        this.h = r5.g(r0, 60);
        this.i = r5.g(r0, 62);
        return;
    L5:
        r6 = ByteOrder.LITTLE_ENDIAN;
        goto L6
    }

    @Override // pl.droidsonroids.relinker.elf.d
    public c a(long r8, int r10) throws IOException {
        return new b(this.j, this, r8, r10);
    }

    @Override // pl.droidsonroids.relinker.elf.d
    public e b(long r3) throws IOException {
        return new k(this.j, this, r3);
    }

    @Override // pl.droidsonroids.relinker.elf.d
    public f c(int r3) throws IOException {
        return new m(this.j, this, r3);
    }
}
