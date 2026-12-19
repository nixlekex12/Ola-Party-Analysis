package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public interface zzehb {
    @Nullable
    zzehg zza(String r1, WebView r2, String r3, String r4, @Nullable String r5, zzehd r6, zzehc r7, @Nullable String r8);

    @Nullable
    zzehg zzb(String r1, WebView r2, String r3, String r4, @Nullable String r5, String r6, zzehd r7, zzehc r8, @Nullable String r9);

    @Nullable
    zzfou zze(VersionInfoParcel r1, WebView r2, boolean r3);

    @Nullable
    String zzf(Context r1);

    void zzg(zzfoj r1, View r2);

    void zzh(zzfou r1, View r2);

    void zzi(zzfoj r1);

    void zzj(zzfoj r1, View r2);

    void zzk(zzfoj r1);

    boolean zzl(Context r1);

    void zzm(zzfou r1, zzchs r2);
}
