package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class IconCompatParcelizer {
    public IconCompatParcelizer() {
    }

    public static IconCompat read(VersionedParcel r3) {
        IconCompat r0 = new IconCompat();
        r0.a = r3.p(r0.a, 1);
        r0.c = r3.j(r0.c, 2);
        r0.d = r3.r(r0.d, 3);
        r0.e = r3.p(r0.e, 4);
        r0.f = r3.p(r0.f, 5);
        r0.g = (ColorStateList) r3.r(r0.g, 6);
        r0.i = r3.t(r0.i, 7);
        r0.j = r3.t(r0.j, 8);
        r0.u();
        return r0;
    }

    public static void write(IconCompat r3, VersionedParcel r4) {
        r4.x(true, true);
        r3.v(r4.f());
        int r1 = r3.a;
        if ((-1) == r1) goto L5;
        r4.F(r1, 1);
    L5:
        byte[] r0 = r3.c;
        if (r0 == null) goto L8;
        r4.B(r0, 2);
    L8:
        Parcelable r2 = r3.d;
        if (r2 == null) goto L11;
        r4.H(r2, 3);
    L11:
        int r5 = r3.e;
        if (r5 == 0) goto L14;
        r4.F(r5, 4);
    L14:
        int r6 = r3.f;
        if (r6 == 0) goto L17;
        r4.F(r6, 5);
    L17:
        ColorStateList r7 = r3.g;
        if (r7 == null) goto L20;
        r4.H(r7, 6);
    L20:
        String r8 = r3.i;
        if (r8 == null) goto L23;
        r4.J(r8, 7);
    L23:
        String r9 = r3.j;
        if (r9 == null) goto L27;
        r4.J(r9, 8);
        return;
    }
}
