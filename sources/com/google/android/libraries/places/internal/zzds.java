package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.android.volley.toolbox.i;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzds extends i {
    final /* synthetic */ Map zza;

    zzds(zzdt r10, String r11, com.android.volley.i.b r12, int r13, int r14, ImageView.ScaleType r15, Bitmap.Config r16, com.android.volley.i.a r17, Map r18) {
        this.zza = r18;
        super(r11, r12, 0, 0, r15, r16, r17);
    }

    @Override // com.android.volley.Request
    public final Map getHeaders() {
        return this.zza;
    }
}
