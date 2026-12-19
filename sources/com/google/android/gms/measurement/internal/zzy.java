package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzoi;

/* JADX INFO: loaded from: classes3.dex */
final class zzy extends zzx {
    final /* synthetic */ zzz zza;
    private final com.google.android.gms.internal.measurement.zzes zzh;

    zzy(zzz r1, String r2, int r3, com.google.android.gms.internal.measurement.zzes r4) {
        this.zza = r1;
        super(r2, r3);
        this.zzh = r4;
    }

    @Override // com.google.android.gms.measurement.internal.zzx
    final int zza() {
        return this.zzh.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzx
    final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzx
    final boolean zzc() {
        return true;
    }

    final boolean zzd(Long r11, Long r12, com.google.android.gms.internal.measurement.zzgl r13, boolean r14) {
        zzoi.zzc();
        boolean r0 = this.zza.zzs.zzf().zzs(this.zzb, zzel.zzV);
        boolean r1 = this.zzh.zzg();
        boolean r2 = this.zzh.zzh();
        boolean r3 = this.zzh.zzi();
        if (r1 == true) goto L8;
        if (r2 == true) goto L8;
        if (r3 == true) goto L8;
        boolean r4 = false;
    L9:
        Boolean r5 = null;
        Integer r6 = null;
        r5 = null;
        if (r14 == false) goto L17;
        if (r4 == true) goto L17;
        zzew r15 = this.zza.zzs.zzaz().zzj();
        Integer r16 = Integer.valueOf(this.zzc);
        if (this.zzh.zzj() == false) goto L15;
        r6 = Integer.valueOf(this.zzh.zza());
    L15:
        r15.zzc("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", r16, r6);
        return true;
    L17:
        com.google.android.gms.internal.measurement.zzel r7 = this.zzh.zzb();
        boolean r8 = r7.zzg();
        if (r13.zzr() == false) goto L26;
        if (r7.zzi() == true) goto L23;
        zzew r9 = this.zza.zzs.zzaz().zzk();
        String r10 = this.zza.zzs.zzj().zzf(r13.zzf());
        String r17 = "No number filter for long property. property";
    L22:
        r9.zzb(r17, r10);
    L44:
        zzew r18 = this.zza.zzs.zzaz().zzj();
        if (r5 != null) goto L47;
        Object r19 = "null";
    L48:
        r18.zzb("Property filter result", r19);
        if (r5 != null) goto L51;
        return false;
    L51:
        this.zzd = Boolean.TRUE;
        if (r3 == true) goto L54;
    L57:
        if (r14 == true) goto L59;
    L60:
        this.zze = r5;
    L62:
        if (r5.booleanValue() == false) goto L80;
        if (r4 == false) goto L80;
        if (r13.zzs() == false) goto L80;
        long r110 = r13.zzc();
        if (r11 == null) goto L69;
        r110 = r11.longValue();
    L69:
        if (r0 == false) goto L77;
        if (this.zzh.zzg() == false) goto L77;
        if (this.zzh.zzh() == true) goto L77;
        if (r12 == null) goto L77;
        r110 = r12.longValue();
    L77:
        if (this.zzh.zzh() == false) goto L79;
        this.zzg = Long.valueOf(r110);
        goto L80
    L79:
        this.zzf = Long.valueOf(r110);
    L80:
        return true;
    L59:
        if (this.zzh.zzg() == false) goto L62;
    L54:
        if (r5.booleanValue() == true) goto L57;
        return true;
    L47:
        r19 = r5;
        goto L48
    L23:
        Boolean r20 = zzx.zzh(r13.zzb(), r7.zzc());
    L24:
        r5 = zzx.zzj(r20, r8);
        goto L44
    L26:
        if (r13.zzq() == false) goto L32;
        if (r7.zzi() == true) goto L30;
        r9 = this.zza.zzs.zzaz().zzk();
        r10 = this.zza.zzs.zzj().zzf(r13.zzf());
        r17 = "No number filter for double property. property";
        goto L22
    L30:
        r20 = zzx.zzg(r13.zza(), r7.zzc());
        goto L24
    L32:
        if (r13.zzt() == true) goto L34;
        r9 = this.zza.zzs.zzaz().zzk();
        r10 = this.zza.zzs.zzj().zzf(r13.zzf());
        r17 = "User property has no value, property";
        goto L22
    L34:
        if (r7.zzk() == false) goto L36;
        r20 = zzx.zzf(r13.zzg(), r7.zzd(), this.zza.zzs.zzaz());
        goto L24
    L36:
        if (r7.zzi() == true) goto L39;
        r9 = this.zza.zzs.zzaz().zzk();
        r10 = this.zza.zzs.zzj().zzf(r13.zzf());
        r17 = "No string or number filter defined. property";
        goto L22
    L39:
        if (zzlk.zzx(r13.zzg()) == false) goto L41;
        r20 = zzx.zzi(r13.zzg(), r7.zzc());
        goto L24
    L41:
        this.zza.zzs.zzaz().zzk().zzc("Invalid user property value for Numeric number filter. property, value", this.zza.zzs.zzj().zzf(r13.zzf()), r13.zzg());
    L8:
        r4 = true;
        goto L9
    }
}
