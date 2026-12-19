package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzexe implements zzexv {

    @Nullable
    private final String zza;

    public zzexe(@Nullable String r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Bundle r4 = (Bundle) r3;
        if (TextUtils.isEmpty(this.zza) == false) goto L5;
        return;
    L5:
        r4.putString("query_info", this.zza);
    }
}
