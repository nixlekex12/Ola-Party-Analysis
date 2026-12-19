package com.google.android.gms.auth.api.phone;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.p001authapiphone.zzr;
import com.google.android.gms.internal.p001authapiphone.zzv;

/* JADX INFO: loaded from: classes2.dex */
public final class SmsCodeRetriever {
    private SmsCodeRetriever() {
    }

    @NonNull
    public static SmsCodeAutofillClient getAutofillClient(@NonNull Activity r1) {
        return new zzr(r1);
    }

    @NonNull
    public static SmsCodeAutofillClient getAutofillClient(@NonNull Context r1) {
        return new zzr(r1);
    }

    @NonNull
    public static SmsCodeBrowserClient getBrowserClient(@NonNull Activity r1) {
        return new zzv(r1);
    }

    @NonNull
    public static SmsCodeBrowserClient getBrowserClient(@NonNull Context r1) {
        return new zzv(r1);
    }
}
