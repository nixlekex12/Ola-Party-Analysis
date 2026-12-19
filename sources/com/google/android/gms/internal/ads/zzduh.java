package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdSDKNotificationListener;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzduh implements zzded, com.google.android.gms.ads.internal.client.zza, zzdaf, zzczp {
    private final Context zza;
    private final zzfig zzb;
    private final zzdvc zzc;
    private final zzfhf zzd;
    private final zzfgt zze;
    private final zzefz zzf;
    private final String zzg;

    @Nullable
    private Boolean zzh;
    private final boolean zzi;

    public zzduh(Context r1, zzfig r2, zzdvc r3, zzfhf r4, zzfgt r5, zzefz r6, String r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        zzbeg r8 = zzbep.zzha;
        this.zzi = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue();
        this.zzg = r7;
    }

    private final zzdvb zzd(String r6) {
        zzdvb r0 = this.zzc.zza();
        r0.zzd(this.zzd.zzb.zzb);
        r0.zzc(this.zze);
        r0.zzb("action", r6);
        r0.zzb("ad_format", this.zzg.toUpperCase(Locale.ROOT));
        boolean r1 = false;
        if (this.zze.zzu.isEmpty() == true) goto L6;
        r0.zzb("ancn", (String) this.zze.zzu.get(0));
    L6:
        if (this.zze.zzaj == false) goto L12;
        Context r7 = this.zza;
        if (true == com.google.android.gms.ads.internal.zzu.zzo().zzA(r7)) goto L10;
        String r8 = "offline";
    L11:
        r0.zzb("device_connectivity", r8);
        r0.zzb("event_timestamp", String.valueOf(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis()));
        r0.zzb("offline_ad", "1");
        goto L12
    L10:
        r8 = "online";
    L12:
        zzbeg r9 = zzbep.zzhj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).booleanValue() == true) goto L15;
    L20:
        return r0;
    L15:
        if (com.google.android.gms.ads.nonagon.signalgeneration.zzp.zzf(this.zzd.zza.zza) == 1) goto L17;
        r1 = true;
    L17:
        r0.zzb("scar", String.valueOf(r1));
        if (r1 == false) goto L20;
        com.google.android.gms.ads.internal.client.zzl r10 = this.zzd.zza.zza.zzd;
        r0.zzb("ragent", r10.zzp);
        r0.zzb("rtype", com.google.android.gms.ads.nonagon.signalgeneration.zzp.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzp.zzc(r10)));
        goto L20
    }

    private final void zze(zzdvb r8) {
        if (this.zze.zzaj == false) goto L6;
        String r5 = r8.zze();
        zzegb r9 = new zzegb(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis(), this.zzd.zzb.zzb.zzb, r5, 2);
        this.zzf.zzd(r9);
        return;
    L6:
        r8.zzf();
    }

    private final boolean zzf() {
        if (this.zzh != null) goto L26;
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L6:
        if (this.zzh != null) goto L20;
        zzbeg r0 = zzbep.zzbu;     // Catch: Throwable -> L22
        String r1 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0);     // Catch: Throwable -> L22
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L22
        String r2 = com.google.android.gms.ads.internal.util.zzt.zzp(this.zza);     // Catch: RemoteException -> L10 Throwable -> L22
    L11:
        boolean r3 = false;
        if (r1 == null) goto L19;
        if (r2 == null) goto L19;
        r3 = Pattern.matches(r1, r2);     // Catch: RuntimeException -> L17 Throwable -> L22
    L17:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "CsiActionsListener.isPatternMatched");     // Catch: Throwable -> L22
    L19:
        this.zzh = Boolean.valueOf(r3);     // Catch: Throwable -> L22
    L10:
        r2 = null;
    L20:
        monitor-exit(this);     // Catch: Throwable -> L22
    L26:
        return this.zzh.booleanValue();
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        if (this.zze.zzaj == true) goto L5;
        return;
    L5:
        zze(zzd("click"));
    }

    @Override // com.google.android.gms.internal.ads.zzczp
    public final void zza(com.google.android.gms.ads.internal.client.zze r6) {
        if (this.zzi == true) goto L5;
        return;
    L5:
        zzdvb r0 = zzd("ifts");
        r0.zzb("reason", "adapter");
        int r1 = r6.zza;
        String r2 = r6.zzb;
        if (r6.zzc.equals("com.google.android.gms.ads") == false) goto L12;
        com.google.android.gms.ads.internal.client.zze r3 = r6.zzd;
        if (r3 == null) goto L12;
        if (r3.zzc.equals("com.google.android.gms.ads") == true) goto L12;
        com.google.android.gms.ads.internal.client.zze r7 = r6.zzd;
        r1 = r7.zza;
        r2 = r7.zzb;
    L12:
        if (r1 < 0) goto L14;
        r0.zzb("arec", String.valueOf(r1));
    L14:
        String r8 = this.zzb.zza(r2);
        if (r8 == null) goto L17;
        r0.zzb("areec", r8);
    L17:
        r0.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzczp
    public final void zzb() {
        if (this.zzi == true) goto L5;
        return;
    L5:
        zzdvb r0 = zzd("ifts");
        r0.zzb("reason", "blocked");
        r0.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzczp
    public final void zzc(zzdjo r4) {
        if (this.zzi == true) goto L5;
        return;
    L5:
        zzdvb r0 = zzd("ifts");
        r0.zzb("reason", "exception");
        if (TextUtils.isEmpty(r4.getMessage()) == true) goto L8;
        r0.zzb(RemoteMessageConst.MessageBody.MSG, r4.getMessage());
    L8:
        r0.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzded
    public final void zzi() {
        if (zzf() == true) goto L5;
        return;
    L5:
        zzd("adapter_shown").zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzded
    public final void zzj() {
        if (zzf() == true) goto L5;
        return;
    L5:
        zzd("adapter_impression").zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzdaf
    public final void zzr() {
        if (zzf() == false) goto L5;
    L7:
        zze(zzd(AdSDKNotificationListener.IMPRESSION_EVENT));
        return;
    L5:
        if (this.zze.zzaj == true) goto L7;
    }
}
