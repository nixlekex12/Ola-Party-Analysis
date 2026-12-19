package com.bytedance.sdk.openadsdk.core.ugen;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.core.widget.GifView;
import com.bytedance.sdk.openadsdk.sUS.Jd;

/* JADX INFO: loaded from: classes2.dex */
public class pvs implements com.bytedance.adsdk.ugeno.pvs {
    public pvs() {
    }

    @Override // com.bytedance.adsdk.ugeno.pvs
    public void pvs(final Context r2, String r3, final float r4, final com.bytedance.adsdk.ugeno.pvs.InterfaceC0201pvs r5) {
        Jd.pvs(r3).pvs(new AnonymousClass3(this, r4, r2)).pvs(new AnonymousClass2(this, r5));
    }

    @Override // com.bytedance.adsdk.ugeno.pvs
    public void pvs(Context r1, String r2, ImageView r3) {
        if ((r3 instanceof GifView) == false) goto L6;
        final GifView r4 = (GifView) r3;
        r4.setAdjustViewBounds(true);
        r4.setBackgroundColor(Color.parseColor("#00000000"));
        Jd.pvs(r2).vG(3).pvs(Bitmap.Config.RGB_565).pvs(new AnonymousClass1(this, r4));
        return;
    L6:
        Jd.pvs(r2).pvs(r3);
    }
}
