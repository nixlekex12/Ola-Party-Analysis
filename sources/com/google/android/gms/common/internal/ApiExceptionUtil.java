package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class ApiExceptionUtil {
    public ApiExceptionUtil() {
    }

    @NonNull
    @KeepForSdk
    public static ApiException fromStatus(@NonNull Status r1) {
        if (r1.hasResolution() == false) goto L7;
        return new ResolvableApiException(r1);
    L7:
        return new ApiException(r1);
    }
}
