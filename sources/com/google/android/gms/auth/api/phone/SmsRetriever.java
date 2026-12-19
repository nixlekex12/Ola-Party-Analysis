package com.google.android.gms.auth.api.phone;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.p001authapiphone.zzab;

/* JADX INFO: loaded from: classes2.dex */
public final class SmsRetriever {
    private SmsRetriever() {
    }

    @NonNull
    public static SmsRetrieverClient getClient(@NonNull Activity r1) {
        return new zzab(r1);
    }

    @NonNull
    public static SmsRetrieverClient getClient(@NonNull Context r1) {
        return new zzab(r1);
    }
}
