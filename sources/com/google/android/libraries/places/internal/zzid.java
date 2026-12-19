package com.google.android.libraries.places.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzid extends d0 {
    private final zzhq zza;
    private final zzig zzb;
    private final zzih zzc;
    private final Handler zzd;
    private Runnable zze;
    private final t zzf;

    /* synthetic */ zzid(zzhq r2, zzig r3, zzih r4, zzic r5) {
        this.zzd = new Handler(Looper.getMainLooper());
        this.zzf = new t();
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    private static Status zzn(Exception r2) {
        if ((r2 instanceof ApiException) == false) goto L6;
        return ((ApiException) r2).getStatus();
    L6:
        return new Status(13, r2.getMessage());
    }

    private final void zzo(zzhl r2) {
        if (r2.equals(this.zzf.f()) == true) goto L6;
        this.zzf.q(r2);
        return;
    }

    private static boolean zzp(Status r2) {
        if (r2.isCanceled() == false) goto L5;
        return true;
    L5:
        if (r2.getStatusCode() != 9012) goto L7;
        return true;
    L7:
        if (r2.getStatusCode() == 9011) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // androidx.lifecycle.d0
    protected final void onCleared() {
        this.zza.zzc();     // Catch: RuntimeException -> L4 Throwable -> L6
        this.zzd.removeCallbacks(this.zze);     // Catch: RuntimeException -> L4 Throwable -> L6
        this.zzb.zzo();     // Catch: RuntimeException -> L4 Throwable -> L6
        this.zzc.zza(this.zzb);     // Catch: RuntimeException -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    public final LiveData zza() {
        return this.zzf;
    }

    final /* synthetic */ void zzb(String r2, Task r3) {
        if (r3.isCanceled() == false) goto L5;
        return;
    L5:
        Exception r0 = r3.getException();
        if (r0 != null) goto L13;
        this.zzb.zzp();
        List<AutocompletePrediction> r4 = ((FindAutocompletePredictionsResponse) r3.getResult()).getAutocompletePredictions();
        if (r4.isEmpty() == false) goto L12;
        zzhl r5 = zzhl.zzh(r2);
    L10:
        zzo(r5);
        return;
    L12:
        r5 = zzhl.zzj(r4);
        goto L10
    L13:
        this.zzb.zzr();
        Status r6 = zzn(r0);
        if (zzp(r6) == false) goto L16;
        r5 = zzhl.zzq(r6);
        goto L10
    L16:
        r5 = zzhl.zzi(r2, r6);
        goto L10
    }

    final /* synthetic */ void zzc(AutocompletePrediction r2, Task r3) {
        if (r3.isCanceled() == false) goto L5;
        return;
    L5:
        Exception r0 = r3.getException();
        if (r0 != null) goto L10;
        this.zzb.zzq();
        zzhl r4 = zzhl.zzn(((FetchPlaceResponse) r3.getResult()).getPlace());
    L8:
        zzo(r4);
        return;
    L10:
        this.zzb.zzs();
        Status r5 = zzn(r0);
        if (zzp(r5) == false) goto L13;
        r4 = zzhl.zzq(r5);
        goto L8
    L13:
        r4 = zzhl.zzm(r2, r5);
        goto L8
    }

    final /* synthetic */ void zzd(final String r3) {
        this.zza.zzb(r3).addOnCompleteListener(new zzhz(this, r3));
    }

    public final void zze(@Nullable Bundle r2) {
        if (r2 != null) goto L5;
        this.zzf.q(zzhl.zzo());
        return;
    }

    public final void zzf(final AutocompletePrediction r2, int r3) {
        this.zzb.zzu(r3);
        Task r4 = this.zza.zza(r2);
        if (r4.isComplete() == true) goto L5;
        zzo(zzhl.zzg());
    L5:
        r4.addOnCompleteListener(new zzhy(this, r2));
    }

    public final void zzg() {
        this.zzb.zzv();
    }

    public final void zzh() {
        this.zzb.zzl();
    }

    public final void zzi() {
        this.zzb.zzm();
    }

    public final void zzj() {
        this.zzb.zzn();
        zzo(zzhl.zzl());
    }

    public final void zzk() {
        this.zzb.zzw();
        zzm("");
    }

    public final void zzl(String r2) {
        this.zza.zzc();
        zzm(r2);
        zzo(zzhl.zzp());
    }

    public final void zzm(final String r4) {
        this.zzb.zzt(r4);
        this.zzd.removeCallbacks(this.zze);
        if (r4.isEmpty() == false) goto L7;
        this.zza.zzc();
        zzhl r5 = zzhl.zzk();
    L5:
        zzo(r5);
        return;
    L7:
        Runnable r0 = new zzia(this, r4);
        this.zze = r0;
        this.zzd.postDelayed(r0, 100);
        r5 = zzhl.zzg();
        goto L5
    }
}
