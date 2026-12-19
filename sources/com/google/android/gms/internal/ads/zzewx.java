package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public final class zzewx implements zzexw {
    final String zza;
    private final zzgge zzb;
    private final ScheduledExecutorService zzc;
    private final zzeny zzd;
    private final Context zze;
    private final zzfho zzf;
    private final zzenu zzg;
    private final zzdst zzh;
    private final zzdxh zzi;

    zzewx(zzgge r1, ScheduledExecutorService r2, String r3, zzeny r4, Context r5, zzfho r6, zzenu r7, zzdst r8, zzdxh r9) {
        this.zzb = r1;
        this.zzc = r2;
        this.zza = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
    }

    public static /* synthetic */ com.google.common.util.concurrent.m zzc(zzewx r11) {
        zzbeg r0 = zzbep.zzkR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L5;
        String r1 = r11.zzf.zzf.toLowerCase(Locale.ROOT);
    L6:
        zzbeg r2 = zzbep.zzbE;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L9;
        final Bundle r3 = r11.zzi.zzg();
    L10:
        final ArrayList r4 = new ArrayList();
        zzbeg r5 = zzbep.zzbN;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == true) goto L17;
        Iterator<E> r6 = ((zzgbf) r11.zzd.zzb(r11.zza, r1)).zzh().iterator();
    L14:
        if (r6.hasNext() == false) goto L16;
        Map.Entry r7 = (Map.Entry) r6.next();
        String r8 = (String) r7.getKey();
        r4.add(r11.zzg(r8, (List) r7.getValue(), r11.zzf(r8), true, true));
        goto L14
    L16:
        Map r9 = r11.zzd.zzc();
    L18:
        r11.zzi(r4, r9);
        return zzgft.zzb(r4).zza(new zzews(r4, r3), r11.zzb);
    L17:
        r9 = r11.zzd.zza(r11.zza, r1);
        goto L18
    L9:
        r3 = new Bundle();
        goto L10
    L5:
        r1 = r11.zzf.zzf;
        goto L6
    }

    @Nullable
    private final Bundle zzf(String r2) {
        Bundle r0 = this.zzf.zzd.zzm;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getBundle(r2);
    }

    private final zzgfk zzg(final String r9, final List r10, final Bundle r11, final boolean r12, final boolean r13) {
        zzgfk r14 = zzgfk.zzu(zzgft.zzk(new zzewu(this, r9, r10, r11, r12, r13), this.zzb));
        zzbeg r15 = zzbep.zzbA;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r15)).booleanValue() == true) goto L6;
        zzbeg r16 = zzbep.zzbt;
        long r17 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r16)).longValue();
        ScheduledExecutorService r18 = this.zzc;
        r14 = (zzgfk) zzgft.zzo(r14, r17, TimeUnit.MILLISECONDS, r18);
    L6:
        return (zzgfk) zzgft.zze(r14, Throwable.class, new zzewv(r9), this.zzb);
    }

    private final void zzh(zzbte r9, Bundle r10, @NonNull List r11, zzeob r12) throws RemoteException {
        IObjectWrapper r2 = ObjectWrapper.wrap(this.zze);
        Bundle r5 = (Bundle) r11.get(0);
        r9.zzh(r2, this.zza, r10, r5, this.zzf.zze, r12);
    }

    private final void zzi(List r8, Map r9) {
        Iterator r10 = r9.entrySet().iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        zzeoc r0 = (zzeoc) ((Map.Entry) r10.next()).getValue();
        String r2 = r0.zza;
        Bundle r4 = zzf(r2);
        r8.add(zzg(r2, Collections.singletonList(r0.zze), r4, r0.zzb, r0.zzc));
        goto L4
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 32;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        zzfho r0 = this.zzf;
        if (r0.zzr == false) goto L9;
        String r1 = com.google.android.gms.ads.nonagon.signalgeneration.zzp.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzp.zzc(r0.zzd));
        zzbeg r2 = zzbep.zzbG;
        if (Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).split(",")).contains(r1) == true) goto L9;
        return zzgft.zzh(new zzewy(new JSONArray().toString(), new Bundle()));
    L9:
        return zzgft.zzk(new zzewr(this), this.zzb);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzd(String r9, final List r10, final Bundle r11, boolean r12, boolean r13) throws Exception {
        final zzccn r7 = new zzccn();
        if (r13 == true) goto L5;
    L26:
        zzbte r14 = this.zzh.zzb(r9);     // Catch: RemoteException -> L9
    L11:
        if (r14 == null) goto L13;
        final zzeob r6 = new zzeob(r9, r14, r7, com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbA)).booleanValue() == false) goto L19;
        this.zzc.schedule(new zzeww(r6), ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbt)).longValue(), TimeUnit.MILLISECONDS);
    L19:
        if (r12 == true) goto L21;
        r6.zzd();
    L25:
        return r7;
    L21:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbH)).booleanValue() == false) goto L23;
        final zzbte r2 = r14;
        this.zzb.zza(new zzewt(this, r2, r11, r10, r6, r7));
        goto L25
    L23:
        zzh(r14, r11, r10, r6);
        goto L25
    L13:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbv)).booleanValue() == false) goto L15;
        zzeob.zzb(r9, r7);
        goto L25
    L15:
        throw null;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Couldn't create RTB adapter : ", e);
        r14 = null;
        goto L11
    L5:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbF)).booleanValue() == true) goto L26;
        this.zzg.zzb(r9);
        r14 = this.zzg.zza(r9);
        goto L11
    }

    final /* synthetic */ void zze(zzbte r1, Bundle r2, List r3, zzeob r4, zzccn r5) {
        zzh(r1, r2, r3, r4);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        r5.zzd(e);
    }
}
