package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.internal.base.zak;
import com.google.android.gms.internal.base.zal;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zae extends zag {
    private final WeakReference zac;

    public zae(ImageView r2, int r3) {
        super(Uri.EMPTY, r3);
        Asserts.checkNotNull(r2);
        this.zac = new WeakReference(r2);
    }

    public zae(ImageView r2, Uri r3) {
        super(r3, 0);
        Asserts.checkNotNull(r2);
        this.zac = new WeakReference(r2);
    }

    public final boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof zae) == true) goto L8;
        return false;
    L8:
        ImageView r1 = (ImageView) this.zac.get();
        ImageView r5 = (ImageView) ((zae) r4).zac.get();
        if (r5 == null) goto L14;
        if (r1 == null) goto L14;
        if (Objects.equal(r5, r1) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // com.google.android.gms.common.images.zag
    protected final void zaa(@Nullable Drawable r3, boolean r4, boolean r5, boolean r6) {
        ImageView r0 = (ImageView) this.zac.get();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r5 == true) goto L12;
        if (r6 == true) goto L12;
        if ((r0 instanceof zal) == false) goto L12;
        zal r1 = (zal) r0;
        throw null;
    L12:
        boolean r7 = false;
        if (r5 == true) goto L17;
        if (r4 == true) goto L17;
        r7 = true;
    L17:
        if (r7 == false) goto L25;
        Drawable r8 = r0.getDrawable();
        if (r8 != null) goto L21;
        r8 = null;
    L24:
        r3 = new zak(r8, r3);
        goto L25
    L21:
        if ((r8 instanceof zak) == false) goto L24;
        r8 = ((zak) r8).zaa();
    L25:
        r0.setImageDrawable(r3);
        if ((r0 instanceof zal) == true) goto L31;
        if (r3 == null) goto L34;
        if (r7 == false) goto L35;
        ((zak) r3).zab(250);
        return;
    L35:
        return;
    L34:
        return;
    L31:
        zal r2 = (zal) r0;
        throw null;
    }
}
