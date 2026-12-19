package it.sephiroth.android.library.exif2;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes10.dex */
class e {
    private final c a;

    e(c r1) {
        this.a = r1;
    }

    protected b a(InputStream r5, int r6) throws ExifInvalidFormatException, IOException {
        d r7 = d.t(r5, r6, this.a);
        b r8 = new b(r7.d());
        r8.h(r7.k());
        r8.j = r7.o();
        r8.g(r7.j());
        r8.f(r7.i());
        int r0 = r7.h();
        int r1 = r7.g();
        if (r0 <= 0) goto L6;
        if (r1 <= 0) goto L6;
        r8.e(r0, r1);
    L6:
        int r2 = r7.s();
        if (r2 == 5) goto L35;
        if (r2 != 0) goto L10;
        r8.a(new g(r7.f()));
        goto L6
    L10:
        if (r2 != 1) goto L12;
        f r3 = r7.n();
        if (r3.u() == true) goto L33;
        r7.L(r3);
    L33:
        r8.b(r3.n()).f(r3);
        goto L6
    L12:
        if (r2 != 2) goto L14;
        r3 = r7.n();
        if (r3.l() != 7) goto L33;
        r7.z(r3);
        goto L33
    L14:
        if (r2 != 3) goto L16;
        int r4 = r7.e();
        byte[] r9 = new byte[r4];
        if (r4 != r7.x(r9)) goto L25;
        r8.d(r9);
        goto L6
    L25:
        String r10 = "Failed to read the compressed thumbnail";
    L26:
        Log.w("ExifReader", r10);
        goto L6
    L16:
        if (r2 != 4) goto L6;
        int r11 = r7.m();
        byte[] r12 = new byte[r11];
        if (r11 == r7.x(r12)) goto L20;
        r10 = "Failed to read the strip bytes";
        goto L26
    L20:
        r8.i(r7.l(), r12);
        goto L6
    L35:
        return r8;
    }
}
