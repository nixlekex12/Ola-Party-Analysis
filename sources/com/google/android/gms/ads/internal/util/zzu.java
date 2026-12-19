package com.google.android.gms.ads.internal.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbdm;
import com.google.android.gms.internal.ads.zzchd;
import com.google.android.gms.internal.ads.zzchl;
import com.google.android.gms.internal.ads.zzcim;
import com.google.android.gms.internal.ads.zzegk;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(21)
public class zzu extends zzab {
    public zzu() {
        super(null);
    }

    @Override // com.google.android.gms.ads.internal.util.zzab
    @Nullable
    public final CookieManager zza(Context r4) {
        com.google.android.gms.ads.internal.zzu.zzp();
        if (zzt.zzF() == false) goto L10;
        return null;
    L10:
        return CookieManager.getInstance();
    L7:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Failed to obtain CookieManager.", th);
        com.google.android.gms.ads.internal.zzu.zzo().zzv(th, "ApiLevelUtil.getCookieManager");
        return null;
    }

    @Override // com.google.android.gms.ads.internal.util.zzab
    public final WebResourceResponse zzb(String r9, String r10, int r11, String r12, Map r13, InputStream r14) {
        return new WebResourceResponse(r9, r10, r11, r12, r13, r14);
    }

    @Override // com.google.android.gms.ads.internal.util.zzab
    public final zzchl zzc(zzchd r2, zzbdm r3, boolean r4, @Nullable zzegk r5) {
        return new zzcim(r2, r3, r4, r5);
    }
}
