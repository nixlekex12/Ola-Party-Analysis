package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Objects;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zaf extends zag {
    private final WeakReference zac;

    public zaf(ImageManager.OnImageLoadedListener r2, Uri r3) {
        super(r3, 0);
        Asserts.checkNotNull(r2);
        this.zac = new WeakReference(r2);
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zaf) == true) goto L8;
        return false;
    L8:
        zaf r6 = (zaf) r5;
        ImageManager.OnImageLoadedListener r1 = (ImageManager.OnImageLoadedListener) this.zac.get();
        ImageManager.OnImageLoadedListener r3 = (ImageManager.OnImageLoadedListener) r6.zac.get();
        if (r3 == null) goto L16;
        if (r1 == null) goto L16;
        if (Objects.equal(r3, r1) == false) goto L16;
        if (Objects.equal(r6.zaa, this.zaa) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zaa});
    }

    @Override // com.google.android.gms.common.images.zag
    protected final void zaa(@Nullable Drawable r1, boolean r2, boolean r3, boolean r4) {
        if (r3 == true) goto L7;
        ImageManager.OnImageLoadedListener r5 = (ImageManager.OnImageLoadedListener) this.zac.get();
        if (r5 == null) goto L8;
        r5.onImageLoaded(this.zaa.zaa, r1, r4);
        return;
    L8:
        return;
    }
}
