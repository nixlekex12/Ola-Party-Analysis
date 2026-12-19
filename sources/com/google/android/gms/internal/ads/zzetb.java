package com.google.android.gms.internal.ads;

import android.os.Bundle;
import javax.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzetb implements zzexv {

    @Nullable
    private final JSONObject zza;

    @Nullable
    private final JSONObject zzb;

    public zzetb(@Nullable JSONObject r1, @Nullable JSONObject r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        JSONObject r0 = this.zza;
        Bundle r4 = (Bundle) r3;
        if (r0 == null) goto L5;
        r4.putString("fwd_cld", r0.toString());
    L5:
        JSONObject r1 = this.zzb;
        if (r1 == null) goto L9;
        r4.putString("fwd_common_cld", r1.toString());
        return;
    }
}
