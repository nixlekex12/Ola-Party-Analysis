package com.google.android.gms.internal.auth;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbz extends FastSafeParcelableJsonResponse {
    public zzbz() {
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    @Nullable
    public final byte[] toByteArray() {
        return toString().getBytes("UTF-8");
    L4:
        e = move-exception;
        Log.e("AUTH", "Error serializing object.", e);
        return null;
    }
}
