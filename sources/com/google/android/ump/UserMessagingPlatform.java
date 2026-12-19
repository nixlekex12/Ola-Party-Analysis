package com.google.android.ump;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.internal.consent_sdk.zzbl;
import com.google.android.gms.internal.consent_sdk.zzbm;
import com.google.android.gms.internal.consent_sdk.zzbn;
import com.google.android.gms.internal.consent_sdk.zzcr;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class UserMessagingPlatform {

    public interface OnConsentFormLoadFailureListener {
        void onConsentFormLoadFailure(@RecentlyNonNull FormError r1);
    }

    public interface OnConsentFormLoadSuccessListener {
        void onConsentFormLoadSuccess(@RecentlyNonNull ConsentForm r1);
    }

    private UserMessagingPlatform() {
    }

    @RecentlyNonNull
    public static ConsentInformation getConsentInformation(@RecentlyNonNull Context r0) {
        return com.google.android.gms.internal.consent_sdk.zza.zza(r0).zzb();
    }

    public static void loadAndShowConsentFormIfRequired(@RecentlyNonNull final Activity r2, @RecentlyNonNull final ConsentForm.OnConsentFormDismissedListener r3) {
        if (com.google.android.gms.internal.consent_sdk.zza.zza(r2).zzb().canRequestAds() == false) goto L6;
        r3.onConsentFormDismissed(null);
        return;
    L6:
        zzbn r0 = com.google.android.gms.internal.consent_sdk.zza.zza(r2).zzc();
        zzcr.zza();
        OnConsentFormLoadSuccessListener r1 = new zzbl(r2, r3);
        Objects.requireNonNull(r3);
        r0.zzb(r1, new zzbm(r3));
    }

    public static void loadConsentForm(@RecentlyNonNull Context r0, @RecentlyNonNull OnConsentFormLoadSuccessListener r1, @RecentlyNonNull OnConsentFormLoadFailureListener r2) {
        com.google.android.gms.internal.consent_sdk.zza.zza(r0).zzc().zzb(r1, r2);
    }

    public static void showPrivacyOptionsForm(@RecentlyNonNull Activity r1, @RecentlyNonNull ConsentForm.OnConsentFormDismissedListener r2) {
        com.google.android.gms.internal.consent_sdk.zza.zza(r1).zzc().zze(r1, r2);
    }
}
