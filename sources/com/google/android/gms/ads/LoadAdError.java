package com.google.android.gms.ads;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class LoadAdError extends AdError {

    @Nullable
    private final ResponseInfo zza;

    public LoadAdError(int r1, @NonNull String r2, @NonNull String r3, @Nullable AdError r4, @Nullable ResponseInfo r5) {
        super(r1, r2, r3, r4);
        this.zza = r5;
    }

    @Nullable
    public ResponseInfo getResponseInfo() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.AdError
    @NonNull
    public String toString() {
        return zzb().toString(2);
    L4:
        return "Error forming toString output.";
    }

    @Override // com.google.android.gms.ads.AdError
    @NonNull
    public final JSONObject zzb() throws JSONException {
        JSONObject r0 = super.zzb();
        ResponseInfo r1 = getResponseInfo();
        if (r1 != null) goto L5;
        Object r2 = "null";
    L6:
        r0.put("Response Info", r2);
        return r0;
    L5:
        r2 = r1.zzd();
        goto L6
    }
}
