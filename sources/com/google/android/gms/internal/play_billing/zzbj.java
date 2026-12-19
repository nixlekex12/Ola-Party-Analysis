package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzbj implements zzey {
    private final zzbi zza;

    private zzbj(zzbi r2) {
        byte[] r0 = zzcg.zzd;
        this.zza = r2;
        r2.zza = this;
    }

    public static zzbj zza(zzbi r1) {
        zzbj r0 = r1.zza;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new zzbj(r1);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzA(int r2, int r3) throws IOException {
        int r0 = r3 + r3;
        int r4 = (r3 >> 31) ^ r0;
        this.zza.zzp(r2, r4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzB(int r4, List r5, boolean r6) throws IOException {
        int r0 = 0;
        if (r6 == false) goto L13;
        this.zza.zzo(r4, 2);
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r5.size()) goto L8;
        int r1 = ((Integer) r5.get(r7)).intValue();
        int r2 = r1 + r1;
        r8 = r8 + zzbi.zzx((r1 >> 31) ^ r2);
        r7 = r7 + 1;
        goto L6
    L8:
        this.zza.zzq(r8);
    L10:
        if (r0 >= r5.size()) goto L15;
        zzbi r9 = this.zza;
        int r10 = ((Integer) r5.get(r0)).intValue();
        int r3 = r10 + r10;
        r9.zzq((r10 >> 31) ^ r3);
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r5.size()) goto L19;
        zzbi r11 = this.zza;
        int r12 = ((Integer) r5.get(r0)).intValue();
        int r13 = r12 + r12;
        r11.zzp(r4, (r12 >> 31) ^ r13);
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzC(int r4, long r5) throws IOException {
        long r0 = r5 + r5;
        long r6 = (r5 >> 63) ^ r0;
        this.zza.zzr(r4, r6);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzD(int r7, List r8, boolean r9) throws IOException {
        int r1 = 0;
        if (r9 == false) goto L13;
        this.zza.zzo(r7, 2);
        int r10 = 0;
        int r11 = 0;
    L6:
        if (r10 >= r8.size()) goto L8;
        long r2 = ((Long) r8.get(r10)).longValue();
        long r4 = r2 + r2;
        r11 = r11 + zzbi.zzy((r2 >> 63) ^ r4);
        r10 = r10 + 1;
        goto L6
    L8:
        this.zza.zzq(r11);
    L10:
        if (r1 >= r8.size()) goto L15;
        zzbi r12 = this.zza;
        long r3 = ((Long) r8.get(r1)).longValue();
        long r5 = r3 + r3;
        r12.zzs((r3 >> 63) ^ r5);
        r1 = r1 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r1 >= r8.size()) goto L19;
        zzbi r13 = this.zza;
        long r6 = ((Long) r8.get(r1)).longValue();
        long r14 = r6 + r6;
        r13.zzr(r7, (r6 >> 63) ^ r14);
        r1 = r1 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    @Deprecated
    public final void zzE(int r3) throws IOException {
        this.zza.zzo(r3, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzF(int r2, String r3) throws IOException {
        this.zza.zzm(r2, r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzG(int r5, List r6) throws IOException {
        int r1 = 0;
        if ((r6 instanceof zzcn) == false) goto L13;
        zzcn r0 = (zzcn) r6;
    L6:
        if (r1 >= r6.size()) goto L15;
        Object r2 = r0.zzf(r1);
        if ((r2 instanceof String) == false) goto L10;
        this.zza.zzm(r5, (String) r2);
    L11:
        r1 = r1 + 1;
        goto L6
    L10:
        this.zza.zze(r5, (zzba) r2);
        goto L11
    L15:
        return;
    L13:
        if (r1 >= r6.size()) goto L20;
        this.zza.zzm(r5, (String) r6.get(r1));
        r1 = r1 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzH(int r2, int r3) throws IOException {
        this.zza.zzp(r2, r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzI(int r3, List r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.zza.zzo(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        r7 = r7 + zzbi.zzx(((Integer) r4.get(r6)).intValue());
        r6 = r6 + 1;
        goto L6
    L8:
        this.zza.zzq(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.zza.zzq(((Integer) r4.get(r0)).intValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.zza.zzp(r3, ((Integer) r4.get(r0)).intValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzJ(int r2, long r3) throws IOException {
        this.zza.zzr(r2, r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzK(int r4, List r5, boolean r6) throws IOException {
        int r0 = 0;
        if (r6 == false) goto L13;
        this.zza.zzo(r4, 2);
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r5.size()) goto L8;
        r8 = r8 + zzbi.zzy(((Long) r5.get(r7)).longValue());
        r7 = r7 + 1;
        goto L6
    L8:
        this.zza.zzq(r8);
    L10:
        if (r0 >= r5.size()) goto L15;
        this.zza.zzs(((Long) r5.get(r0)).longValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r5.size()) goto L19;
        this.zza.zzr(r4, ((Long) r5.get(r0)).longValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzb(int r2, boolean r3) throws IOException {
        this.zza.zzd(r2, r3);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzc(int r3, List r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.zza.zzo(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        ((Boolean) r4.get(r6)).booleanValue();
        r7 = r7 + 1;
        r6 = r6 + 1;
        goto L6
    L8:
        this.zza.zzq(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.zza.zzb(((Boolean) r4.get(r0)).booleanValue() ? 1 : 0);
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.zza.zzd(r3, ((Boolean) r4.get(r0)).booleanValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzd(int r2, zzba r3) throws IOException {
        this.zza.zze(r2, r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zze(int r4, List r5) throws IOException {
        int r0 = 0;
    L4:
        if (r0 >= r5.size()) goto L6;
        this.zza.zze(r4, (zzba) r5.get(r0));
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzf(int r2, double r3) throws IOException {
        this.zza.zzh(r2, Double.doubleToRawLongBits(r3));
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzg(int r4, List r5, boolean r6) throws IOException {
        int r0 = 0;
        if (r6 == false) goto L13;
        this.zza.zzo(r4, 2);
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r5.size()) goto L8;
        ((Double) r5.get(r7)).doubleValue();
        r8 = r8 + 8;
        r7 = r7 + 1;
        goto L6
    L8:
        this.zza.zzq(r8);
    L10:
        if (r0 >= r5.size()) goto L15;
        this.zza.zzi(Double.doubleToRawLongBits(((Double) r5.get(r0)).doubleValue()));
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r5.size()) goto L19;
        this.zza.zzh(r4, Double.doubleToRawLongBits(((Double) r5.get(r0)).doubleValue()));
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    @Deprecated
    public final void zzh(int r3) throws IOException {
        this.zza.zzo(r3, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzi(int r2, int r3) throws IOException {
        this.zza.zzj(r2, r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzj(int r3, List r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.zza.zzo(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        r7 = r7 + zzbi.zzu(((Integer) r4.get(r6)).intValue());
        r6 = r6 + 1;
        goto L6
    L8:
        this.zza.zzq(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.zza.zzk(((Integer) r4.get(r0)).intValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.zza.zzj(r3, ((Integer) r4.get(r0)).intValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzk(int r2, int r3) throws IOException {
        this.zza.zzf(r2, r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzl(int r3, List r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.zza.zzo(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        ((Integer) r4.get(r6)).intValue();
        r7 = r7 + 4;
        r6 = r6 + 1;
        goto L6
    L8:
        this.zza.zzq(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.zza.zzg(((Integer) r4.get(r0)).intValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.zza.zzf(r3, ((Integer) r4.get(r0)).intValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzm(int r2, long r3) throws IOException {
        this.zza.zzh(r2, r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzn(int r4, List r5, boolean r6) throws IOException {
        int r0 = 0;
        if (r6 == false) goto L13;
        this.zza.zzo(r4, 2);
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r5.size()) goto L8;
        ((Long) r5.get(r7)).longValue();
        r8 = r8 + 8;
        r7 = r7 + 1;
        goto L6
    L8:
        this.zza.zzq(r8);
    L10:
        if (r0 >= r5.size()) goto L15;
        this.zza.zzi(((Long) r5.get(r0)).longValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r5.size()) goto L19;
        this.zza.zzh(r4, ((Long) r5.get(r0)).longValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzo(int r2, float r3) throws IOException {
        this.zza.zzf(r2, Float.floatToRawIntBits(r3));
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzp(int r3, List r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.zza.zzo(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        ((Float) r4.get(r6)).floatValue();
        r7 = r7 + 4;
        r6 = r6 + 1;
        goto L6
    L8:
        this.zza.zzq(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.zza.zzg(Float.floatToRawIntBits(((Float) r4.get(r0)).floatValue()));
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.zza.zzf(r3, Float.floatToRawIntBits(((Float) r4.get(r0)).floatValue()));
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzq(int r3, Object r4, zzdp r5) throws IOException {
        zzbi r0 = this.zza;
        r0.zzo(r3, 3);
        r5.zzi((zzdf) r4, r0.zza);
        r0.zzo(r3, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzr(int r2, int r3) throws IOException {
        this.zza.zzj(r2, r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzs(int r3, List r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.zza.zzo(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        r7 = r7 + zzbi.zzu(((Integer) r4.get(r6)).intValue());
        r6 = r6 + 1;
        goto L6
    L8:
        this.zza.zzq(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.zza.zzk(((Integer) r4.get(r0)).intValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.zza.zzj(r3, ((Integer) r4.get(r0)).intValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzt(int r2, long r3) throws IOException {
        this.zza.zzr(r2, r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzu(int r4, List r5, boolean r6) throws IOException {
        int r0 = 0;
        if (r6 == false) goto L13;
        this.zza.zzo(r4, 2);
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r5.size()) goto L8;
        r8 = r8 + zzbi.zzy(((Long) r5.get(r7)).longValue());
        r7 = r7 + 1;
        goto L6
    L8:
        this.zza.zzq(r8);
    L10:
        if (r0 >= r5.size()) goto L15;
        this.zza.zzs(((Long) r5.get(r0)).longValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r5.size()) goto L19;
        this.zza.zzr(r4, ((Long) r5.get(r0)).longValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzv(int r2, Object r3, zzdp r4) throws IOException {
        zzdf r5 = (zzdf) r3;
        zzbf r0 = (zzbf) this.zza;
        r0.zzq((r2 << 3) | 2);
        r0.zzq(((zzak) r5).zza(r4));
        r4.zzi(r5, r0.zza);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzw(int r2, int r3) throws IOException {
        this.zza.zzf(r2, r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzx(int r3, List r4, boolean r5) throws IOException {
        int r0 = 0;
        if (r5 == false) goto L13;
        this.zza.zzo(r3, 2);
        int r6 = 0;
        int r7 = 0;
    L6:
        if (r6 >= r4.size()) goto L8;
        ((Integer) r4.get(r6)).intValue();
        r7 = r7 + 4;
        r6 = r6 + 1;
        goto L6
    L8:
        this.zza.zzq(r7);
    L10:
        if (r0 >= r4.size()) goto L15;
        this.zza.zzg(((Integer) r4.get(r0)).intValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r4.size()) goto L19;
        this.zza.zzf(r3, ((Integer) r4.get(r0)).intValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzy(int r2, long r3) throws IOException {
        this.zza.zzh(r2, r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzey
    public final void zzz(int r4, List r5, boolean r6) throws IOException {
        int r0 = 0;
        if (r6 == false) goto L13;
        this.zza.zzo(r4, 2);
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r5.size()) goto L8;
        ((Long) r5.get(r7)).longValue();
        r8 = r8 + 8;
        r7 = r7 + 1;
        goto L6
    L8:
        this.zza.zzq(r8);
    L10:
        if (r0 >= r5.size()) goto L15;
        this.zza.zzi(((Long) r5.get(r0)).longValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r5.size()) goto L19;
        this.zza.zzh(r4, ((Long) r5.get(r0)).longValue());
        r0 = r0 + 1;
        goto L13
    }
}
