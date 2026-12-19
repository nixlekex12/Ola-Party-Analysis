package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgd;
import com.google.android.gms.internal.ads.zzcbd;
import com.google.android.gms.internal.ads.zzcbk;
import com.google.android.gms.internal.ads.zzfmc;
import com.google.android.gms.internal.ads.zzfmn;
import com.google.android.gms.internal.ads.zzgfp;
import com.google.common.util.concurrent.m;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzaf implements zzgfp {
    final /* synthetic */ m zza;
    final /* synthetic */ zzcbk zzb;
    final /* synthetic */ zzcbd zzc;
    final /* synthetic */ zzfmc zzd;
    final /* synthetic */ zzaj zze;

    zzaf(zzaj r1, m r2, zzcbk r3, zzcbd r4, zzfmc r5) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r4) {
        String r0 = r4.getMessage();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhP)).booleanValue() == false) goto L5;
        com.google.android.gms.ads.internal.zzu.zzo().zzv(r4, "SignalGeneratorImpl.generateSignals");
    L6:
        zzfmn r1 = zzaj.zzr(this.zza, this.zzb);
        if (((Boolean) zzbgd.zze.zze()).booleanValue() == false) goto L19;
        if (r1 == null) goto L19;
        zzfmc r2 = this.zzd;
        r2.zzi(r4);
        r2.zzh(false);
        r1.zza(r2);
        r1.zzi();
    L19:
    L16:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return;
    L11:
        if ("Unknown format is no longer supported.".equals(r0) == true) goto L14;
        r0 = "Internal error. " + r0;     // Catch: RemoteException -> L16
    L14:
        this.zzc.zzb(r0);     // Catch: RemoteException -> L16
        return;
    L5:
        com.google.android.gms.ads.internal.zzu.zzo().zzw(r4, "SignalGeneratorImpl.generateSignals");
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(@Nullable Object r11) {
        zzax r12 = (zzax) r11;
        zzfmn r1 = zzaj.zzr(this.zza, this.zzb);
        zzaj.zzD(this.zze).set(true);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhK)).booleanValue() == true) goto L70;
        this.zzc.zzb("QueryInfo generation has been disabled.");     // Catch: RemoteException -> L6
    L9:
        if (((Boolean) zzbgd.zze.zze()).booleanValue() == false) goto L64;
        if (r1 == null) goto L75;
        zzfmc r13 = this.zzd;
        r13.zzc("QueryInfo generation has been disabled.");
        r13.zzh(false);
    L12:
        r1.zza(r13);
        r1.zzi();
        return;
    L75:
        return;
    L64:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("QueryInfo generation has been disabled.".concat(e.toString()));
        goto L9
    L70:
        if (r12 != null) goto L73;
        this.zzc.zzc(null, null, null);     // Catch: Throwable -> L49 RemoteException -> L51
        this.zzd.zzh(true);     // Catch: Throwable -> L49 RemoteException -> L51
        if (((Boolean) zzbgd.zze.zze()).booleanValue() == false) goto L76;
        if (r1 == null) goto L77;
    L20:
        r13 = this.zzd;
        goto L12
    L77:
        return;
    L76:
        return;
    L73:
        if (TextUtils.isEmpty(new JSONObject(r12.zzb).optString("request_id", "")) == false) goto L29;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("The request ID is empty in request JSON.");     // Catch: Throwable -> L49 RemoteException -> L51
        this.zzc.zzb("Internal error: request ID is empty in request JSON.");     // Catch: Throwable -> L49 RemoteException -> L51
        zzfmc r14 = this.zzd;     // Catch: Throwable -> L49 RemoteException -> L51
        r14.zzc("Request ID empty");     // Catch: Throwable -> L49 RemoteException -> L51
        r14.zzh(false);     // Catch: Throwable -> L49 RemoteException -> L51
        if (((Boolean) zzbgd.zze.zze()).booleanValue() == false) goto L78;
        if (r1 != null) goto L20;
        return;
    L78:
        return;
    L29:
        Bundle r5 = r12.zzd;     // Catch: Throwable -> L49 RemoteException -> L51
        zzaj r6 = this.zze;     // Catch: Throwable -> L49 RemoteException -> L51
        if (zzaj.zzK(r6) == false) goto L35;
        if (r5 == null) goto L35;
        if (r5.getInt(zzaj.zzy(r6), -1) != (-1)) goto L35;
        zzaj r7 = this.zze;     // Catch: Throwable -> L49 RemoteException -> L51
        r5.putInt(zzaj.zzy(r7), zzaj.zzF(r7).get());     // Catch: Throwable -> L49 RemoteException -> L51
    L35:
        zzaj r8 = this.zze;     // Catch: Throwable -> L49 RemoteException -> L51
        if (zzaj.zzL(r8) == false) goto L44;
        if (r5 == null) goto L44;
        if (TextUtils.isEmpty(r5.getString(zzaj.zzA(r8))) == false) goto L44;
        if (TextUtils.isEmpty(zzaj.zzz(this.zze)) == false) goto L43;
        zzaj r9 = this.zze;     // Catch: Throwable -> L49 RemoteException -> L51
        com.google.android.gms.ads.internal.util.zzt r10 = com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L49 RemoteException -> L51
        zzaj r15 = this.zze;     // Catch: Throwable -> L49 RemoteException -> L51
        zzaj.zzG(r9, r10.zzc(zzaj.zzc(r15), zzaj.zzo(r15).afmaVersion));     // Catch: Throwable -> L49 RemoteException -> L51
    L43:
        zzaj r16 = this.zze;     // Catch: Throwable -> L49 RemoteException -> L51
        r5.putString(zzaj.zzA(r16), zzaj.zzz(r16));     // Catch: Throwable -> L49 RemoteException -> L51
    L44:
        this.zzc.zzc(r12.zza, r12.zzb, r5);     // Catch: Throwable -> L49 RemoteException -> L51
        this.zzd.zzh(true);     // Catch: Throwable -> L49 RemoteException -> L51
        if (((Boolean) zzbgd.zze.zze()).booleanValue() == false) goto L80;
        if (r1 != null) goto L20;
        return;
    L80:
        return;
    L53:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to create JSON object from the request string.");     // Catch: Throwable -> L49 RemoteException -> L51
        this.zzc.zzb("Internal error for request JSON: " + e.toString());     // Catch: Throwable -> L49 RemoteException -> L51
        zzfmc r3 = this.zzd;     // Catch: Throwable -> L49 RemoteException -> L51
        r3.zzi(e);     // Catch: Throwable -> L49 RemoteException -> L51
        r3.zzh(false);     // Catch: Throwable -> L49 RemoteException -> L51
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "SignalGeneratorImpl.generateSignals.onSuccess");     // Catch: Throwable -> L49 RemoteException -> L51
        if (((Boolean) zzbgd.zze.zze()).booleanValue() == false) goto L82;
        if (r1 != null) goto L20;
        return;
    L82:
        return;
    L51:
        e = move-exception;
        zzfmc r4 = this.zzd;     // Catch: Throwable -> L49
        r4.zzi(e);     // Catch: Throwable -> L49
        r4.zzh(false);     // Catch: Throwable -> L49
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);     // Catch: Throwable -> L49
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "SignalGeneratorImpl.generateSignals.onSuccess");     // Catch: Throwable -> L49
        if (((Boolean) zzbgd.zze.zze()).booleanValue() == false) goto L84;
        if (r1 != null) goto L20;
        return;
    L84:
        return;
    L49:
        th = move-exception;
        if (((Boolean) zzbgd.zze.zze()).booleanValue() == false) goto L69;
        if (r1 == null) goto L69;
        r1.zza(this.zzd);
        r1.zzi();
    L69:
        throw th;
    }
}
