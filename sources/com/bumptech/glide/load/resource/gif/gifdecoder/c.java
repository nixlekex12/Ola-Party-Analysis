package com.bumptech.glide.load.resource.gif.gifdecoder;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.m;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private final byte[] a;
    private ByteBuffer b;
    private b c;
    private int d;

    public c() {
        this.a = new byte[256];
    }

    private boolean b() {
        if (this.c.b == 0) goto L5;
        return true;
    L5:
        return false;
    }

    private int d() {
        return this.b.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L4:
        this.c.b = 1;
        return 0;
    }

    private void e() {
        this.c.d.a = n();
        this.c.d.b = n();
        this.c.d.c = n();
        this.c.d.d = n();
        int r0 = d();
        boolean r2 = false;
        if ((r0 & TJ.FLAG_FORCESSE3) == 0) goto L5;
        boolean r1 = true;
    L6:
        int r4 = (int) Math.pow(2.0d, (r0 & 7) + 1);
        a r5 = this.c.d;
        if ((r0 & 64) == 0) goto L9;
        r2 = true;
    L9:
        r5.e = r2;
        if (r1 == false) goto L12;
        r5.k = g(r4);
    L13:
        this.c.d.j = this.b.position();
        r();
        if (b() == false) goto L16;
        return;
    L16:
        b r3 = this.c;
        r3.c++;
        r3.e.add(r3.d);
        return;
    L12:
        r5.k = null;
        goto L13
    L5:
        r1 = false;
        goto L6
    }

    private void f() {
        int r0 = d();
        this.d = r0;
        if (r0 <= 0) goto L14;
        int r1 = 0;
    L11:
        int r2 = this.d;     // Catch: Exception -> L9
        if (r1 >= r2) goto L15;
        int r3 = r2 - r1;     // Catch: Exception -> L9
        this.b.get(this.a, r1, r3);     // Catch: Exception -> L9
        r1 = r1 + r3;
        goto L11
    L15:
        return;
    L9:
        m.u("GifHeaderParser", 3);
        this.c.b = 1;
        return;
    }

    @Nullable
    private int[] g(int r10) {
        byte[] r0 = new byte[r10 * 3];
        int[] r1 = null;
        this.b.get(r0);     // Catch: BufferUnderflowException -> L7
        r1 = new int[256];     // Catch: BufferUnderflowException -> L7
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r2 >= r10) goto L8;
        int r4 = r3 + 1;     // Catch: BufferUnderflowException -> L7
        int r5 = r0[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: BufferUnderflowException -> L7
        int r6 = r4 + 1;     // Catch: BufferUnderflowException -> L7
        int r7 = r0[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: BufferUnderflowException -> L7
        int r8 = r6 + 1;     // Catch: BufferUnderflowException -> L7
        int r9 = r2 + 1;     // Catch: BufferUnderflowException -> L7
        int r11 = ((r5 << 16) | (-16777216)) | (r7 << 8);     // Catch: BufferUnderflowException -> L7
        r1[r2] = r11 | (r0[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);     // Catch: BufferUnderflowException -> L7
        r3 = r8;
        r2 = r9;
    L8:
        return r1;
    L7:
        m.u("GifHeaderParser", 3);
        this.c.b = 1;
        goto L8
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int r6) {
        boolean r1 = false;
    L3:
        if (r1 == true) goto L38;
        if (b() == true) goto L63;
        if (this.c.c > r6) goto L64;
        int r2 = d();
        if (r2 != 33) goto L11;
        int r3 = d();
        if (r3 == 1) goto L37;
        if (r3 != 249) goto L25;
        b r4 = this.c;
        r4.d = new a();
        j();
        goto L3
    L25:
        if (r3 == 254) goto L37;
        if (r3 != 255) goto L37;
        f();
        StringBuilder r5 = new StringBuilder();
        int r7 = 0;
    L31:
        if (r7 >= 11) goto L34;
        r5.append((char) this.a[r7]);
        r7 = r7 + 1;
        goto L31
    L34:
        if (r5.toString().equals("NETSCAPE2.0") == false) goto L37;
        m();
    L37:
        q();
        goto L3
    L11:
        if (r2 != 44) goto L13;
        b r8 = this.c;
        if (r8.d != null) goto L19;
        r8.d = new a();
    L19:
        e();
        goto L3
    L13:
        if (r2 != 59) goto L14;
        r1 = true;
        goto L3
    L14:
        this.c.b = 1;
        goto L3
    L64:
        return;
    L63:
        return;
    }

    private void j() {
        d();
        int r0 = d();
        a r1 = this.c.d;
        int r2 = (r0 & 28) >> 2;
        r1.g = r2;
        boolean r4 = true;
        if (r2 != 0) goto L6;
        r1.g = 1;
    L6:
        if ((r0 & 1) != 0) goto L9;
        r4 = false;
    L9:
        r1.f = r4;
        int r3 = n();
        if (r3 >= 2) goto L12;
        r3 = 10;
    L12:
        a r5 = this.c.d;
        r5.i = r3 * 10;
        r5.h = d();
        d();
    }

    private void k() {
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L4:
        if (r1 >= 6) goto L7;
        r0.append((char) d());
        r1 = r1 + 1;
        goto L4
    L7:
        if (r0.toString().startsWith("GIF") == true) goto L10;
        this.c.b = 1;
        return;
    L10:
        l();
        if (this.c.h == true) goto L13;
        return;
    L13:
        if (b() == true) goto L18;
        b r2 = this.c;
        r2.a = g(r2.i);
        b r3 = this.c;
        r3.l = r3.a[r3.j];
        return;
    }

    private void l() {
        this.c.f = n();
        this.c.g = n();
        int r0 = d();
        b r1 = this.c;
        if ((r0 & TJ.FLAG_FORCESSE3) == 0) goto L5;
        boolean r2 = true;
    L6:
        r1.h = r2;
        r1.i = (int) Math.pow(2.0d, (r0 & 7) + 1);
        this.c.j = d();
        this.c.k = d();
        return;
    L5:
        r2 = false;
        goto L6
    }

    private void m() {
    L2:
        f();
        byte[] r0 = this.a;
        if (r0[0] != 1) goto L6;
        int r1 = r0[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r2 = r0[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r3 = (r2 << 8) | r1;
        this.c.m = r3;
    L6:
        if (this.d <= 0) goto L9;
        if (b() == false) goto L2;
        return;
    }

    private int n() {
        return this.b.getShort();
    }

    private void o() {
        this.b = null;
        Arrays.fill(this.a, (byte) 0);
        this.c = new b();
        this.d = 0;
    }

    private void q() {
    L2:
        int r0 = d();
        int r1 = Math.min(this.b.position() + r0, this.b.limit());
        this.b.position(r1);
        if (r0 > 0) goto L2;
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.b = null;
        this.c = null;
    }

    @NonNull
    public b c() {
        if (this.b == null) goto L16;
        if (b() == true) goto L7;
        k();
        if (b() == true) goto L14;
        h();
        b r0 = this.c;
        if (r0.c >= 0) goto L14;
        r0.b = 1;
    L14:
        return this.c;
    L7:
        return this.c;
    L16:
        throw new IllegalStateException("You must call setData() before parseHeader()");
    }

    public c p(@NonNull ByteBuffer r2) {
        o();
        ByteBuffer r3 = r2.asReadOnlyBuffer();
        this.b = r3;
        r3.position(0);
        this.b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
