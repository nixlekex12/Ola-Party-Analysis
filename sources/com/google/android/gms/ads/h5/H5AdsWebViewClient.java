package com.google.android.gms.ads.h5;

import android.content.Context;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.internal.ads.zzbmk;
import com.google.android.gms.internal.ads.zzbmx;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
public final class H5AdsWebViewClient extends zzbmk {
    private final zzbmx zza;

    public H5AdsWebViewClient(@NonNull Context r2, @NonNull WebView r3) {
        this.zza = new zzbmx(r2, r3);
    }

    public void clearAdObjects() {
        this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbmk
    @NonNull
    protected WebViewClient getDelegate() {
        return this.zza;
    }

    @Nullable
    public WebViewClient getDelegateWebViewClient() {
        return this.zza.getDelegate();
    }

    public void setDelegateWebViewClient(@Nullable WebViewClient r2) {
        this.zza.zzb(r2);
    }
}
