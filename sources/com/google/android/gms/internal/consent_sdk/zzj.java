package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj implements ConsentInformation {
    private final zzap zza;
    private final zzu zzb;
    private final zzbn zzc;
    private final Object zzd;
    private final Object zze;
    private boolean zzf;
    private boolean zzg;
    private ConsentRequestParameters zzh;

    public zzj(zzap r2, zzu r3, zzbn r4) {
        this.zzd = new Object();
        this.zze = new Object();
        this.zzf = false;
        this.zzg = false;
        this.zzh = new ConsentRequestParameters.Builder().build();
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.ump.ConsentInformation
    public final boolean canRequestAds() {
        if (zzc() == true) goto L5;
        int r0 = 0;
    L7:
        if (r0 != 1) goto L9;
    L12:
        return true;
    L9:
        if (r0 == 3) goto L12;
        return false;
    L5:
        r0 = this.zza.zza();
        goto L7
    }

    @Override // com.google.android.ump.ConsentInformation
    public final int getConsentStatus() {
        if (zzc() == true) goto L7;
        return 0;
    L7:
        return this.zza.zza();
    }

    @Override // com.google.android.ump.ConsentInformation
    public final ConsentInformation.PrivacyOptionsRequirementStatus getPrivacyOptionsRequirementStatus() {
        if (zzc() == true) goto L7;
        return ConsentInformation.PrivacyOptionsRequirementStatus.UNKNOWN;
    L7:
        return this.zza.zzb();
    }

    @Override // com.google.android.ump.ConsentInformation
    public final boolean isConsentFormAvailable() {
        return this.zzc.zzf();
    }

    @Override // com.google.android.ump.ConsentInformation
    public final void requestConsentInfoUpdate(@Nullable Activity r3, ConsentRequestParameters r4, ConsentInformation.OnConsentInfoUpdateSuccessListener r5, ConsentInformation.OnConsentInfoUpdateFailureListener r6) {
        Object r0 = this.zzd;
        monitor-enter(r0);
        this.zzf = true;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        this.zzh = r4;
        this.zzb.zzc(r3, r4, r5, r6);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.ump.ConsentInformation
    public final void reset() {
        this.zzc.zzd(null);
        this.zza.zze();
        Object r0 = this.zzd;
        monitor-enter(r0);
        this.zzf = false;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void zza(@Nullable Activity r5) {
        if (zzc() == true) goto L5;
    L9:
        Log.w("UserMessagingPlatform", "Retry request is not executed. consentInfoUpdateHasBeenCalled=" + zzc() + ", retryRequestIsInProgress=" + zzd());
        return;
    L5:
        if (zzd() == true) goto L9;
        zzb(true);
        this.zzb.zzc(r5, this.zzh, new zzh(this), new zzi(this));
    }

    public final void zzb(boolean r2) {
        Object r0 = this.zze;
        monitor-enter(r0);
        this.zzg = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean zzc() {
        Object r0 = this.zzd;
        monitor-enter(r0);
        boolean r1 = this.zzf;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean zzd() {
        Object r0 = this.zze;
        monitor-enter(r0);
        boolean r1 = this.zzg;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }
}
