package com.google.android.gms.fido.u2f.api.common;

import androidx.annotation.NonNull;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class Error {
    private final ErrorCode zza;
    private final String zzb;

    public Error(@NonNull ErrorCode r1) {
        this.zza = r1;
    }

    public Error(@NonNull ErrorCode r1, @NonNull String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @NonNull
    public ErrorCode getErrorCode() {
        return this.zza;
    }

    @NonNull
    public String getErrorMessage() {
        return this.zzb;
    }

    @NonNull
    public JSONObject toJsonObject() {
        JSONObject r0 = new JSONObject();
        r0.put("errorCode", this.zza.getCode());     // Catch: JSONException -> L7
        String r1 = this.zzb;     // Catch: JSONException -> L7
        if (r1 == null) goto L6;
        r0.put("errorMessage", r1);     // Catch: JSONException -> L7
    L6:
        return r0;
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @NonNull
    public String toString() {
        if (this.zzb != null) goto L7;
        return String.format(Locale.ENGLISH, "{errorCode: %d}", new Object[]{Integer.valueOf(this.zza.getCode())});
    L7:
        return String.format(Locale.ENGLISH, "{errorCode: %d, errorMessage: %s}", new Object[]{Integer.valueOf(this.zza.getCode()), this.zzb});
    }
}
