package com.google.android.gms.internal.p000authapi;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;

/* JADX INFO: loaded from: classes3.dex */
public final class zbn {
    public static PendingIntent zba(Context r3, @Nullable Auth.AuthCredentialsOptions r4, HintRequest r5, @Nullable String r6) {
        Preconditions.checkNotNull(r3, "context must not be null");
        Preconditions.checkNotNull(r5, "request must not be null");
        if (TextUtils.isEmpty(r6) == false) goto L5;
        String r7 = zbbj.zba();
    L6:
        Intent r8 = new Intent("com.google.android.gms.auth.api.credentials.PICKER").setPackage("com.google.android.gms").putExtra("claimedCallingPackage", null).putExtra("logSessionId", r7);
        SafeParcelableSerializer.serializeToIntentExtra(r5, r8, "com.google.android.gms.credentials.HintRequest");
        return PendingIntent.getActivity(r3, AdError.SERVER_ERROR_CODE, r8, zbbk.zba | 134217728);
    L5:
        r7 = (String) Preconditions.checkNotNull(r6);
        goto L6
    }
}
