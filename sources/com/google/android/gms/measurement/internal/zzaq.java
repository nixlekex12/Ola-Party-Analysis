package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaq {
    final String zza;
    final String zzb;
    final String zzc;
    final long zzd;
    final long zze;
    final zzat zzf;

    zzaq(zzgi r3, String r4, String r5, String r6, long r7, long r9, Bundle r11) {
        Preconditions.checkNotEmpty(r5);
        Preconditions.checkNotEmpty(r6);
        this.zza = r5;
        this.zzb = r6;
        if (true != TextUtils.isEmpty(r4)) goto L5;
        r4 = null;
    L5:
        this.zzc = r4;
        this.zzd = r7;
        this.zze = r9;
        if (r9 != 0) goto L8;
    L10:
        if (r11 != null) goto L12;
    L25:
        zzat r8 = new zzat(new Bundle());
    L26:
        this.zzf = r8;
        return;
    L12:
        if (r11.isEmpty() == true) goto L25;
        Bundle r10 = new Bundle(r11);
        Iterator<String> r12 = r10.keySet().iterator();
    L15:
        if (r12.hasNext() == false) goto L24;
        String r13 = r12.next();
        if (r13 == null) goto L18;
        Object r14 = r3.zzv().zzA(r13, r10.get(r13));
        if (r14 == null) goto L22;
        r3.zzv().zzO(r10, r13, r14);
        goto L15
    L22:
        r3.zzaz().zzk().zzb("Param value can't be null", r3.zzj().zze(r13));
    L19:
        r12.remove();
        goto L15
    L18:
        r3.zzaz().zzd().zza("Param name can't be null");
        goto L19
    L24:
        r8 = new zzat(r10);
        goto L26
    L8:
        if (r9 <= r7) goto L10;
        r3.zzaz().zzk().zzb("Event created with reverse previous/current timestamps. appId", zzey.zzn(r5));
        goto L10
    }

    private zzaq(zzgi r3, String r4, String r5, String r6, long r7, long r9, zzat r11) {
        Preconditions.checkNotEmpty(r5);
        Preconditions.checkNotEmpty(r6);
        Preconditions.checkNotNull(r11);
        this.zza = r5;
        this.zzb = r6;
        if (true != TextUtils.isEmpty(r4)) goto L5;
        r4 = null;
    L5:
        this.zzc = r4;
        this.zzd = r7;
        this.zze = r9;
        if (r9 != 0) goto L8;
    L10:
        this.zzf = r11;
        return;
    L8:
        if (r9 <= r7) goto L10;
        r3.zzaz().zzk().zzc("Event created with reverse previous/current timestamps. appId, name", zzey.zzn(r5), zzey.zzn(r6));
        goto L10
    }

    public final String toString() {
        return "Event{appId='" + this.zza + "', name='" + this.zzb + "', params=" + this.zzf.toString() + "}";
    }

    final zzaq zza(zzgi r12, long r13) {
        return new zzaq(r12, this.zzc, this.zza, this.zzb, this.zzd, r13, this.zzf);
    }
}
