package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcpp implements zzcot {
    private final CookieManager zza;

    public zzcpp(Context r2) {
        this.zza = com.google.android.gms.ads.internal.zzu.zzq().zza(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzcot
    public final void zza(Map r8) {
        if (this.zza != null) goto L6;
        return;
    L6:
        if (((String) r8.get("clear")) == null) goto L17;
        String r9 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzaO);
        String r0 = this.zza.getCookie(r9);
        if (r0 == null) goto L19;
        List r1 = zzfyt.zzc(zzfxr.zzc(';')).zzf(r0);
        int r2 = 0;
    L11:
        if (r2 >= r1.size()) goto L26;
        CookieManager r3 = this.zza;
        Iterator r4 = zzfyt.zzc(zzfxr.zzc('=')).zzd((String) r1.get(r2)).iterator();
        r4.getClass();
        if (r4.hasNext() == false) goto L16;
        r3.setCookie(r9, String.valueOf((String) r4.next()).concat(String.valueOf((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzay))));
        r2 = r2 + 1;
        goto L11
    L16:
        throw new IndexOutOfBoundsException("position (0) must be less than the number of elements that remained (0)");
    L26:
        return;
    L19:
        return;
    L17:
        String r10 = (String) r8.get("cookie");
        if (TextUtils.isEmpty(r10) == true) goto L24;
        this.zza.setCookie((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzaO), r10);
        return;
    }
}
