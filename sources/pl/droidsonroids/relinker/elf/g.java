package pl.droidsonroids.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes12.dex */
public class g extends d {
    private final i j;

    public g(boolean r4, i r5) throws IOException {
        this.a = r4;
        this.j = r5;
        ByteBuffer r0 = ByteBuffer.allocate(4);
        if (r4 == false) goto L5;
        ByteOrder r6 = ByteOrder.BIG_ENDIAN;
    L6:
        r0.order(r6);
        this.b = r5.g(r0, 16);
        this.c = r5.j(r0, 28);
        this.d = r5.j(r0, 32);
        this.e = r5.g(r0, 42);
        this.f = r5.g(r0, 44);
        this.g = r5.g(r0, 46);
        this.h = r5.g(r0, 48);
        this.i = r5.g(r0, 50);
        return;
    L5:
        r6 = ByteOrder.LITTLE_ENDIAN;
        goto L6
    }

    @Override // pl.droidsonroids.relinker.elf.d
    public c a(long r8, int r10) throws IOException {
        return new a(this.j, this, r8, r10);
    }

    @Override // pl.droidsonroids.relinker.elf.d
    public e b(long r3) throws IOException {
        return new j(this.j, this, r3);
    }

    @Override // pl.droidsonroids.relinker.elf.d
    public f c(int r3) throws IOException {
        return new l(this.j, this, r3);
    }
}
