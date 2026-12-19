package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.UserMessagingPlatform;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbn {
    private final zzdr zza;
    private final Executor zzb;
    private final AtomicReference zzc;
    private final AtomicReference zzd;

    zzbn(zzdr r2, Executor r3) {
        this.zzc = new AtomicReference();
        this.zzd = new AtomicReference();
        this.zza = r2;
        this.zzb = r3;
    }

    final /* synthetic */ void zza(zzbb r3) {
        final AtomicReference r0 = this.zzd;
        Objects.requireNonNull(r0);
        r3.zzb(new zzbe(r0), zzbf.zza);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.consent_sdk.zzav, java.lang.Object] */
    public final void zzb(UserMessagingPlatform.OnConsentFormLoadSuccessListener r3, UserMessagingPlatform.OnConsentFormLoadFailureListener r4) {
        zzcr.zza();
        zzbp r0 = (zzbp) this.zzc.get();
        if (r0 != null) goto L6;
        r4.onConsentFormLoadFailure(new zzg(3, "No available form can be built.").zza());
        return;
    L6:
        ?? r1 = this.zza.zza();
        r1.zza(r0);
        r1.zzb().zza().zzb(r3, r4);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.consent_sdk.zzav, java.lang.Object] */
    @WorkerThread
    public final void zzc() {
        zzbp r0 = (zzbp) this.zzc.get();
        if (r0 != null) goto L6;
        Log.e("UserMessagingPlatform", "Failed to load and cache a form due to null consent form resources.");
        return;
    L6:
        ?? r1 = this.zza.zza();
        r1.zza(r0);
        final zzbb r2 = r1.zzb().zza();
        r2.zza = true;
        zzcr.zza.post(new zzbd(this, r2));
    }

    public final void zzd(zzbp r2) {
        this.zzc.set(r2);
    }

    public final void zze(Activity r4, final ConsentForm.OnConsentFormDismissedListener r5) {
        zzcr.zza();
        zzj r0 = zza.zza(r4).zzb();
        if (r0 != null) goto L7;
        zzcr.zza.post(new zzbg(r5));
        return;
    L7:
        if (r0.isConsentFormAvailable() == true) goto L14;
        if (r0.getPrivacyOptionsRequirementStatus() == ConsentInformation.PrivacyOptionsRequirementStatus.NOT_REQUIRED) goto L14;
        zzcr.zza.post(new zzbh(r5));
        r0.zza(r4);
        return;
    L14:
        if (r0.getPrivacyOptionsRequirementStatus() != ConsentInformation.PrivacyOptionsRequirementStatus.NOT_REQUIRED) goto L17;
        zzcr.zza.post(new zzbi(r5));
        return;
    L17:
        ConsentForm r1 = (ConsentForm) this.zzd.get();
        if (r1 != null) goto L21;
        zzcr.zza.post(new zzbj(r5));
        return;
    L21:
        r1.show(r4, r5);
        this.zzb.execute(new zzbk(this));
    }

    public final boolean zzf() {
        if (this.zzc.get() == null) goto L6;
        return true;
    L6:
        return false;
    }
}
