package com.bytedance.sdk.openadsdk.sUS;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.NB.mnm;
import com.bytedance.sdk.component.NB.qh;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class vG implements mnm<Bitmap> {
    private final String icD;
    private final WeakReference<ImageView> pvs;

    private vG(ImageView r2) {
        this.icD = "ImageLoaderToViewWrapper";
        this.pvs = new WeakReference(r2);
    }

    public static mnm pvs(cR r1, String r2, ImageView r3) {
        return new icD(r1, r2, new vG(r3));
    }

    @Override // com.bytedance.sdk.component.NB.mnm
    public void pvs(int r1, String r2, @Nullable Throwable r3) {
    }

    @Override // com.bytedance.sdk.component.NB.mnm
    public void pvs(qh<Bitmap> r4) {
        final ImageView r0 = this.pvs.get();
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r4.icD() instanceof Bitmap) == false) goto L13;
        final Bitmap r5 = r4.icD();
        if (ae.NB() == false) goto L10;
        r0.setImageBitmap(r5);
        return;
    L10:
        Ju.vG().post(new AnonymousClass1(this, r0, r5));
        return;
    }
}
