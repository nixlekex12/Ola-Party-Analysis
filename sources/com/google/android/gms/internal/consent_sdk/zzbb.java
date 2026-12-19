package com.google.android.gms.internal.consent_sdk;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.view.Window;
import androidx.annotation.UiThread;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.UserMessagingPlatform;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@UiThread
public final class zzbb implements ConsentForm {
    boolean zza;
    private final Application zzb;
    private final zzab zzc;
    private final zzbw zzd;
    private final zzap zze;
    private final zzbp zzf;
    private final zzdr zzg;
    private Dialog zzh;
    private zzbu zzi;
    private final AtomicBoolean zzj;
    private final AtomicReference zzk;
    private final AtomicReference zzl;
    private final AtomicReference zzm;

    public zzbb(Application r2, zzab r3, zzbw r4, zzap r5, zzbp r6, zzdr r7) {
        this.zzj = new AtomicBoolean();
        this.zzk = new AtomicReference();
        this.zzl = new AtomicReference();
        this.zzm = new AtomicReference();
        this.zza = false;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
    }

    private final void zzg() {
        Dialog r0 = this.zzh;
        if (r0 == null) goto L5;
        r0.dismiss();
        this.zzh = null;
    L5:
        this.zzd.zza(null);
        zzay r1 = (zzay) this.zzm.getAndSet(null);
        if (r1 == null) goto L9;
        r1.zza.zzb.unregisterActivityLifecycleCallbacks(r1);
        return;
    }

    @Override // com.google.android.ump.ConsentForm
    public final void show(Activity r5, ConsentForm.OnConsentFormDismissedListener r6) {
        zzcr.zza();
        if (this.zzj.compareAndSet(false, true) == false) goto L5;
        this.zzi.zzc();
        zzay r0 = new zzay(this, r5);
        this.zzb.registerActivityLifecycleCallbacks(r0);
        this.zzm.set(r0);
        this.zzd.zza(r5);
        Dialog r1 = new Dialog(r5, R.style.Theme.Translucent.NoTitleBar);
        r1.setContentView(this.zzi);
        r1.setCancelable(false);
        Window r7 = r1.getWindow();
        if (r7 != null) goto L14;
        r6.onConsentFormDismissed(new zzg(3, "Activity with null windows is passed in.").zza());
        return;
    L14:
        r7.setLayout(-1, -1);
        r7.setBackgroundDrawable(new ColorDrawable(0));
        r7.setFlags(16777216, 16777216);
        this.zzl.set(r6);
        r1.show();
        this.zzh = r1;
        this.zzi.zzd("UMP_messagePresented", "");
        return;
    L5:
        if (true == this.zza) goto L7;
        String r2 = "ConsentForm#show can only be invoked once.";
    L8:
        r6.onConsentFormDismissed(new zzg(3, r2).zza());
        return;
    L7:
        r2 = "Privacy options form is being loading. Please try again later.";
        goto L8
    }

    final zzbu zza() {
        return this.zzi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void zzb(UserMessagingPlatform.OnConsentFormLoadSuccessListener r8, UserMessagingPlatform.OnConsentFormLoadFailureListener r9) {
        zzbu r0 = ((zzbv) this.zzg).zzb();
        this.zzi = r0;
        r0.setBackgroundColor(0);
        r0.getSettings().setJavaScriptEnabled(true);
        r0.setWebViewClient(new zzbt(r0, null));
        zzba r1 = new zzba(r8, r9, 0 == true ? 1 : 0);
        this.zzk.set(r1);
        zzbu r2 = this.zzi;
        zzbp r10 = this.zzf;
        r2.loadDataWithBaseURL(r10.zza(), r10.zzb(), "text/html", "UTF-8", null);
        zzcr.zza.postDelayed(new zzax(this), 10000);
    }

    final void zzc(int r4) {
        zzg();
        ConsentForm.OnConsentFormDismissedListener r5 = (ConsentForm.OnConsentFormDismissedListener) this.zzl.getAndSet(null);
        if (r5 != null) goto L5;
        return;
    L5:
        this.zze.zzg(3);
        r5.onConsentFormDismissed(null);
    }

    final void zzd(zzg r3) {
        zzg();
        ConsentForm.OnConsentFormDismissedListener r0 = (ConsentForm.OnConsentFormDismissedListener) this.zzl.getAndSet(null);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onConsentFormDismissed(r3.zza());
    }

    final void zze() {
        zzba r0 = (zzba) this.zzk.getAndSet(null);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onConsentFormLoadSuccess(this);
    }

    final void zzf(zzg r3) {
        zzba r0 = (zzba) this.zzk.getAndSet(null);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onConsentFormLoadFailure(r3.zza());
    }
}
