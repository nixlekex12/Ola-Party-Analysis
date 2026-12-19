package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzhau implements zzhfi {
    private final zzhat zza;

    private zzhau(zzhat r2) {
        zzhcb.zzc(r2, "output");
        this.zza = r2;
        r2.zze = this;
    }

    public static zzhau zza(zzhat r1) {
        zzhau r0 = r1.zze;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new zzhau(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzA(int r4, List r5, boolean r6) throws IOException {
        int r2 = 0;
        if ((r5 instanceof zzhct) == false) goto L17;
        zzhct r7 = (zzhct) r5;
        if (r6 == false) goto L15;
        this.zza.zzs(r4, 2);
        int r8 = 0;
        int r9 = 0;
    L8:
        if (r8 >= r7.size()) goto L10;
        r7.zza(r8);
        r9 = r9 + 8;
        r8 = r8 + 1;
        goto L8
    L10:
        this.zza.zzu(r9);
    L12:
        if (r2 >= r7.size()) goto L29;
        this.zza.zzk(r7.zza(r2));
        r2 = r2 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r2 >= r7.size()) goto L36;
        this.zza.zzj(r4, r7.zza(r2));
        r2 = r2 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzs(r4, 2);
        int r10 = 0;
        int r11 = 0;
    L20:
        if (r10 >= r5.size()) goto L22;
        ((Long) r5.get(r10)).longValue();
        r11 = r11 + 8;
        r10 = r10 + 1;
        goto L20
    L22:
        this.zza.zzu(r11);
    L24:
        if (r2 >= r5.size()) goto L37;
        this.zza.zzk(((Long) r5.get(r2)).longValue());
        r2 = r2 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r2 >= r5.size()) goto L38;
        this.zza.zzj(r4, ((Long) r5.get(r2)).longValue());
        r2 = r2 + 1;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzB(int r2, int r3) throws IOException {
        int r0 = r3 + r3;
        int r4 = (r3 >> 31) ^ r0;
        this.zza.zzt(r2, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzC(int r4, List r5, boolean r6) throws IOException {
        int r2 = 0;
        if ((r5 instanceof zzhbp) == false) goto L17;
        zzhbp r7 = (zzhbp) r5;
        if (r6 == false) goto L15;
        this.zza.zzs(r4, 2);
        int r8 = 0;
        int r9 = 0;
    L8:
        if (r8 >= r7.size()) goto L10;
        int r0 = r7.zzd(r8);
        int r1 = r0 + r0;
        r9 = r9 + zzhat.zzD((r0 >> 31) ^ r1);
        r8 = r8 + 1;
        goto L8
    L10:
        this.zza.zzu(r9);
    L12:
        if (r2 >= r7.size()) goto L29;
        zzhat r10 = this.zza;
        int r11 = r7.zzd(r2);
        int r3 = r11 + r11;
        r10.zzu((r11 >> 31) ^ r3);
        r2 = r2 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r2 >= r7.size()) goto L36;
        zzhat r12 = this.zza;
        int r13 = r7.zzd(r2);
        int r14 = r13 + r13;
        r12.zzt(r4, (r13 >> 31) ^ r14);
        r2 = r2 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzs(r4, 2);
        int r15 = 0;
        int r16 = 0;
    L20:
        if (r15 >= r5.size()) goto L22;
        int r17 = ((Integer) r5.get(r15)).intValue();
        int r18 = r17 + r17;
        r16 = r16 + zzhat.zzD((r17 >> 31) ^ r18);
        r15 = r15 + 1;
        goto L20
    L22:
        this.zza.zzu(r16);
    L24:
        if (r2 >= r5.size()) goto L37;
        zzhat r19 = this.zza;
        int r20 = ((Integer) r5.get(r2)).intValue();
        int r21 = r20 + r20;
        r19.zzu((r20 >> 31) ^ r21);
        r2 = r2 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r2 >= r5.size()) goto L38;
        zzhat r22 = this.zza;
        int r23 = ((Integer) r5.get(r2)).intValue();
        int r24 = r23 + r23;
        r22.zzt(r4, (r23 >> 31) ^ r24);
        r2 = r2 + 1;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzD(int r4, long r5) throws IOException {
        long r0 = r5 + r5;
        long r6 = (r5 >> 63) ^ r0;
        this.zza.zzv(r4, r6);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzE(int r7, List r8, boolean r9) throws IOException {
        int r3 = 0;
        if ((r8 instanceof zzhct) == false) goto L17;
        zzhct r10 = (zzhct) r8;
        if (r9 == false) goto L15;
        this.zza.zzs(r7, 2);
        int r11 = 0;
        int r12 = 0;
    L8:
        if (r11 >= r10.size()) goto L10;
        long r0 = r10.zza(r11);
        long r4 = r0 + r0;
        r12 = r12 + zzhat.zzE((r0 >> 63) ^ r4);
        r11 = r11 + 1;
        goto L8
    L10:
        this.zza.zzu(r12);
    L12:
        if (r3 >= r10.size()) goto L29;
        zzhat r13 = this.zza;
        long r1 = r10.zza(r3);
        long r5 = r1 + r1;
        r13.zzw((r1 >> 63) ^ r5);
        r3 = r3 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r3 >= r10.size()) goto L36;
        zzhat r14 = this.zza;
        long r2 = r10.zza(r3);
        long r6 = r2 + r2;
        r14.zzv(r7, (r2 >> 63) ^ r6);
        r3 = r3 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r9 == false) goto L27;
        this.zza.zzs(r7, 2);
        int r15 = 0;
        int r16 = 0;
    L20:
        if (r15 >= r8.size()) goto L22;
        long r17 = ((Long) r8.get(r15)).longValue();
        long r18 = r17 + r17;
        r16 = r16 + zzhat.zzE((r17 >> 63) ^ r18);
        r15 = r15 + 1;
        goto L20
    L22:
        this.zza.zzu(r16);
    L24:
        if (r3 >= r8.size()) goto L37;
        zzhat r19 = this.zza;
        long r20 = ((Long) r8.get(r3)).longValue();
        long r21 = r20 + r20;
        r19.zzw((r20 >> 63) ^ r21);
        r3 = r3 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r3 >= r8.size()) goto L38;
        zzhat r22 = this.zza;
        long r23 = ((Long) r8.get(r3)).longValue();
        long r24 = r23 + r23;
        r22.zzv(r7, (r23 >> 63) ^ r24);
        r3 = r3 + 1;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    @Deprecated
    public final void zzF(int r3) throws IOException {
        this.zza.zzs(r3, 3);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzG(int r2, String r3) throws IOException {
        this.zza.zzq(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzH(int r5, List r6) throws IOException {
        int r1 = 0;
        if ((r6 instanceof zzhcm) == false) goto L13;
        zzhcm r0 = (zzhcm) r6;
    L6:
        if (r1 >= r6.size()) goto L15;
        Object r2 = r0.zze(r1);
        if ((r2 instanceof String) == false) goto L10;
        this.zza.zzq(r5, (String) r2);
    L11:
        r1 = r1 + 1;
        goto L6
    L10:
        this.zza.zzO(r5, (zzhac) r2);
        goto L11
    L15:
        return;
    L13:
        if (r1 >= r6.size()) goto L20;
        this.zza.zzq(r5, (String) r6.get(r1));
        r1 = r1 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzI(int r2, int r3) throws IOException {
        this.zza.zzt(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzJ(int r4, List r5, boolean r6) throws IOException {
        int r2 = 0;
        if ((r5 instanceof zzhbp) == false) goto L17;
        zzhbp r7 = (zzhbp) r5;
        if (r6 == false) goto L15;
        this.zza.zzs(r4, 2);
        int r8 = 0;
        int r9 = 0;
    L8:
        if (r8 >= r7.size()) goto L10;
        r9 = r9 + zzhat.zzD(r7.zzd(r8));
        r8 = r8 + 1;
        goto L8
    L10:
        this.zza.zzu(r9);
    L12:
        if (r2 >= r7.size()) goto L29;
        this.zza.zzu(r7.zzd(r2));
        r2 = r2 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r2 >= r7.size()) goto L36;
        this.zza.zzt(r4, r7.zzd(r2));
        r2 = r2 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzs(r4, 2);
        int r10 = 0;
        int r11 = 0;
    L20:
        if (r10 >= r5.size()) goto L22;
        r11 = r11 + zzhat.zzD(((Integer) r5.get(r10)).intValue());
        r10 = r10 + 1;
        goto L20
    L22:
        this.zza.zzu(r11);
    L24:
        if (r2 >= r5.size()) goto L37;
        this.zza.zzu(((Integer) r5.get(r2)).intValue());
        r2 = r2 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r2 >= r5.size()) goto L38;
        this.zza.zzt(r4, ((Integer) r5.get(r2)).intValue());
        r2 = r2 + 1;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzK(int r2, long r3) throws IOException {
        this.zza.zzv(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzL(int r4, List r5, boolean r6) throws IOException {
        int r2 = 0;
        if ((r5 instanceof zzhct) == false) goto L17;
        zzhct r7 = (zzhct) r5;
        if (r6 == false) goto L15;
        this.zza.zzs(r4, 2);
        int r8 = 0;
        int r9 = 0;
    L8:
        if (r8 >= r7.size()) goto L10;
        r9 = r9 + zzhat.zzE(r7.zza(r8));
        r8 = r8 + 1;
        goto L8
    L10:
        this.zza.zzu(r9);
    L12:
        if (r2 >= r7.size()) goto L29;
        this.zza.zzw(r7.zza(r2));
        r2 = r2 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r2 >= r7.size()) goto L36;
        this.zza.zzv(r4, r7.zza(r2));
        r2 = r2 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzs(r4, 2);
        int r10 = 0;
        int r11 = 0;
    L20:
        if (r10 >= r5.size()) goto L22;
        r11 = r11 + zzhat.zzE(((Long) r5.get(r10)).longValue());
        r10 = r10 + 1;
        goto L20
    L22:
        this.zza.zzu(r11);
    L24:
        if (r2 >= r5.size()) goto L37;
        this.zza.zzw(((Long) r5.get(r2)).longValue());
        r2 = r2 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r2 >= r5.size()) goto L38;
        this.zza.zzv(r4, ((Long) r5.get(r2)).longValue());
        r2 = r2 + 1;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzb(int r2, boolean r3) throws IOException {
        this.zza.zzN(r2, r3);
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
    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzc(int r4, List r5, boolean r6) throws IOException {
        int r2 = 0;
        if ((r5 instanceof zzgzp) == false) goto L17;
        zzgzp r7 = (zzgzp) r5;
        if (r6 == false) goto L15;
        this.zza.zzs(r4, 2);
        int r8 = 0;
        int r9 = 0;
    L8:
        if (r8 >= r7.size()) goto L10;
        r7.zzh(r8);
        r9 = r9 + 1;
        r8 = r8 + 1;
        goto L8
    L10:
        this.zza.zzu(r9);
    L12:
        if (r2 >= r7.size()) goto L29;
        this.zza.zzM(r7.zzh(r2) ? 1 : 0);
        r2 = r2 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r2 >= r7.size()) goto L36;
        this.zza.zzN(r4, r7.zzh(r2));
        r2 = r2 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzs(r4, 2);
        int r10 = 0;
        int r11 = 0;
    L20:
        if (r10 >= r5.size()) goto L22;
        ((Boolean) r5.get(r10)).booleanValue();
        r11 = r11 + 1;
        r10 = r10 + 1;
        goto L20
    L22:
        this.zza.zzu(r11);
    L24:
        if (r2 >= r5.size()) goto L37;
        this.zza.zzM(((Boolean) r5.get(r2)).booleanValue() ? 1 : 0);
        r2 = r2 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r2 >= r5.size()) goto L38;
        this.zza.zzN(r4, ((Boolean) r5.get(r2)).booleanValue());
        r2 = r2 + 1;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzd(int r2, zzhac r3) throws IOException {
        this.zza.zzO(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zze(int r4, List r5) throws IOException {
        int r0 = 0;
    L4:
        if (r0 >= r5.size()) goto L6;
        this.zza.zzO(r4, (zzhac) r5.get(r0));
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzf(int r2, double r3) throws IOException {
        this.zza.zzj(r2, Double.doubleToRawLongBits(r3));
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzg(int r4, List r5, boolean r6) throws IOException {
        int r2 = 0;
        if ((r5 instanceof zzhav) == false) goto L17;
        zzhav r7 = (zzhav) r5;
        if (r6 == false) goto L15;
        this.zza.zzs(r4, 2);
        int r8 = 0;
        int r9 = 0;
    L8:
        if (r8 >= r7.size()) goto L10;
        r7.zzd(r8);
        r9 = r9 + 8;
        r8 = r8 + 1;
        goto L8
    L10:
        this.zza.zzu(r9);
    L12:
        if (r2 >= r7.size()) goto L29;
        this.zza.zzk(Double.doubleToRawLongBits(r7.zzd(r2)));
        r2 = r2 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r2 >= r7.size()) goto L36;
        this.zza.zzj(r4, Double.doubleToRawLongBits(r7.zzd(r2)));
        r2 = r2 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzs(r4, 2);
        int r10 = 0;
        int r11 = 0;
    L20:
        if (r10 >= r5.size()) goto L22;
        ((Double) r5.get(r10)).doubleValue();
        r11 = r11 + 8;
        r10 = r10 + 1;
        goto L20
    L22:
        this.zza.zzu(r11);
    L24:
        if (r2 >= r5.size()) goto L37;
        this.zza.zzk(Double.doubleToRawLongBits(((Double) r5.get(r2)).doubleValue()));
        r2 = r2 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r2 >= r5.size()) goto L38;
        this.zza.zzj(r4, Double.doubleToRawLongBits(((Double) r5.get(r2)).doubleValue()));
        r2 = r2 + 1;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    @Deprecated
    public final void zzh(int r3) throws IOException {
        this.zza.zzs(r3, 4);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzi(int r2, int r3) throws IOException {
        this.zza.zzl(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzj(int r4, List r5, boolean r6) throws IOException {
        int r0 = 0;
        if (r6 == false) goto L13;
        this.zza.zzs(r4, 2);
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r7 >= r5.size()) goto L8;
        r8 = r8 + zzhat.zzE(((Integer) r5.get(r7)).intValue());
        r7 = r7 + 1;
        goto L6
    L8:
        this.zza.zzu(r8);
    L10:
        if (r0 >= r5.size()) goto L15;
        this.zza.zzm(((Integer) r5.get(r0)).intValue());
        r0 = r0 + 1;
        goto L10
    L15:
        return;
    L13:
        if (r0 >= r5.size()) goto L19;
        this.zza.zzl(r4, ((Integer) r5.get(r0)).intValue());
        r0 = r0 + 1;
        goto L13
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzk(int r2, int r3) throws IOException {
        this.zza.zzh(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzl(int r4, List r5, boolean r6) throws IOException {
        int r2 = 0;
        if ((r5 instanceof zzhbp) == false) goto L17;
        zzhbp r7 = (zzhbp) r5;
        if (r6 == false) goto L15;
        this.zza.zzs(r4, 2);
        int r8 = 0;
        int r9 = 0;
    L8:
        if (r8 >= r7.size()) goto L10;
        r7.zzd(r8);
        r9 = r9 + 4;
        r8 = r8 + 1;
        goto L8
    L10:
        this.zza.zzu(r9);
    L12:
        if (r2 >= r7.size()) goto L29;
        this.zza.zzi(r7.zzd(r2));
        r2 = r2 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r2 >= r7.size()) goto L36;
        this.zza.zzh(r4, r7.zzd(r2));
        r2 = r2 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzs(r4, 2);
        int r10 = 0;
        int r11 = 0;
    L20:
        if (r10 >= r5.size()) goto L22;
        ((Integer) r5.get(r10)).intValue();
        r11 = r11 + 4;
        r10 = r10 + 1;
        goto L20
    L22:
        this.zza.zzu(r11);
    L24:
        if (r2 >= r5.size()) goto L37;
        this.zza.zzi(((Integer) r5.get(r2)).intValue());
        r2 = r2 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r2 >= r5.size()) goto L38;
        this.zza.zzh(r4, ((Integer) r5.get(r2)).intValue());
        r2 = r2 + 1;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzm(int r2, long r3) throws IOException {
        this.zza.zzj(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzn(int r4, List r5, boolean r6) throws IOException {
        int r2 = 0;
        if ((r5 instanceof zzhct) == false) goto L17;
        zzhct r7 = (zzhct) r5;
        if (r6 == false) goto L15;
        this.zza.zzs(r4, 2);
        int r8 = 0;
        int r9 = 0;
    L8:
        if (r8 >= r7.size()) goto L10;
        r7.zza(r8);
        r9 = r9 + 8;
        r8 = r8 + 1;
        goto L8
    L10:
        this.zza.zzu(r9);
    L12:
        if (r2 >= r7.size()) goto L29;
        this.zza.zzk(r7.zza(r2));
        r2 = r2 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r2 >= r7.size()) goto L36;
        this.zza.zzj(r4, r7.zza(r2));
        r2 = r2 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzs(r4, 2);
        int r10 = 0;
        int r11 = 0;
    L20:
        if (r10 >= r5.size()) goto L22;
        ((Long) r5.get(r10)).longValue();
        r11 = r11 + 8;
        r10 = r10 + 1;
        goto L20
    L22:
        this.zza.zzu(r11);
    L24:
        if (r2 >= r5.size()) goto L37;
        this.zza.zzk(((Long) r5.get(r2)).longValue());
        r2 = r2 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r2 >= r5.size()) goto L38;
        this.zza.zzj(r4, ((Long) r5.get(r2)).longValue());
        r2 = r2 + 1;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzo(int r2, float r3) throws IOException {
        this.zza.zzh(r2, Float.floatToRawIntBits(r3));
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzp(int r4, List r5, boolean r6) throws IOException {
        int r2 = 0;
        if ((r5 instanceof zzhbf) == false) goto L17;
        zzhbf r7 = (zzhbf) r5;
        if (r6 == false) goto L15;
        this.zza.zzs(r4, 2);
        int r8 = 0;
        int r9 = 0;
    L8:
        if (r8 >= r7.size()) goto L10;
        r7.zzd(r8);
        r9 = r9 + 4;
        r8 = r8 + 1;
        goto L8
    L10:
        this.zza.zzu(r9);
    L12:
        if (r2 >= r7.size()) goto L29;
        this.zza.zzi(Float.floatToRawIntBits(r7.zzd(r2)));
        r2 = r2 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r2 >= r7.size()) goto L36;
        this.zza.zzh(r4, Float.floatToRawIntBits(r7.zzd(r2)));
        r2 = r2 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzs(r4, 2);
        int r10 = 0;
        int r11 = 0;
    L20:
        if (r10 >= r5.size()) goto L22;
        ((Float) r5.get(r10)).floatValue();
        r11 = r11 + 4;
        r10 = r10 + 1;
        goto L20
    L22:
        this.zza.zzu(r11);
    L24:
        if (r2 >= r5.size()) goto L37;
        this.zza.zzi(Float.floatToRawIntBits(((Float) r5.get(r2)).floatValue()));
        r2 = r2 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r2 >= r5.size()) goto L38;
        this.zza.zzh(r4, Float.floatToRawIntBits(((Float) r5.get(r2)).floatValue()));
        r2 = r2 + 1;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzq(int r3, Object r4, zzhdz r5) throws IOException {
        zzhat r0 = this.zza;
        r0.zzs(r3, 3);
        r5.zzj((zzhde) r4, r0.zze);
        r0.zzs(r3, 4);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzr(int r2, int r3) throws IOException {
        this.zza.zzl(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzs(int r4, List r5, boolean r6) throws IOException {
        int r2 = 0;
        if ((r5 instanceof zzhbp) == false) goto L17;
        zzhbp r7 = (zzhbp) r5;
        if (r6 == false) goto L15;
        this.zza.zzs(r4, 2);
        int r8 = 0;
        int r9 = 0;
    L8:
        if (r8 >= r7.size()) goto L10;
        r9 = r9 + zzhat.zzE(r7.zzd(r8));
        r8 = r8 + 1;
        goto L8
    L10:
        this.zza.zzu(r9);
    L12:
        if (r2 >= r7.size()) goto L29;
        this.zza.zzm(r7.zzd(r2));
        r2 = r2 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r2 >= r7.size()) goto L36;
        this.zza.zzl(r4, r7.zzd(r2));
        r2 = r2 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzs(r4, 2);
        int r10 = 0;
        int r11 = 0;
    L20:
        if (r10 >= r5.size()) goto L22;
        r11 = r11 + zzhat.zzE(((Integer) r5.get(r10)).intValue());
        r10 = r10 + 1;
        goto L20
    L22:
        this.zza.zzu(r11);
    L24:
        if (r2 >= r5.size()) goto L37;
        this.zza.zzm(((Integer) r5.get(r2)).intValue());
        r2 = r2 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r2 >= r5.size()) goto L38;
        this.zza.zzl(r4, ((Integer) r5.get(r2)).intValue());
        r2 = r2 + 1;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzt(int r2, long r3) throws IOException {
        this.zza.zzv(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzu(int r4, List r5, boolean r6) throws IOException {
        int r2 = 0;
        if ((r5 instanceof zzhct) == false) goto L17;
        zzhct r7 = (zzhct) r5;
        if (r6 == false) goto L15;
        this.zza.zzs(r4, 2);
        int r8 = 0;
        int r9 = 0;
    L8:
        if (r8 >= r7.size()) goto L10;
        r9 = r9 + zzhat.zzE(r7.zza(r8));
        r8 = r8 + 1;
        goto L8
    L10:
        this.zza.zzu(r9);
    L12:
        if (r2 >= r7.size()) goto L29;
        this.zza.zzw(r7.zza(r2));
        r2 = r2 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r2 >= r7.size()) goto L36;
        this.zza.zzv(r4, r7.zza(r2));
        r2 = r2 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzs(r4, 2);
        int r10 = 0;
        int r11 = 0;
    L20:
        if (r10 >= r5.size()) goto L22;
        r11 = r11 + zzhat.zzE(((Long) r5.get(r10)).longValue());
        r10 = r10 + 1;
        goto L20
    L22:
        this.zza.zzu(r11);
    L24:
        if (r2 >= r5.size()) goto L37;
        this.zza.zzw(((Long) r5.get(r2)).longValue());
        r2 = r2 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r2 >= r5.size()) goto L38;
        this.zza.zzv(r4, ((Long) r5.get(r2)).longValue());
        r2 = r2 + 1;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzv(int r2, Object r3, zzhdz r4) throws IOException {
        zzhat r0 = this.zza;
        r0.zzn(r2, (zzhde) r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzw(int r2, Object r3) throws IOException {
        if ((r3 instanceof zzhac) == false) goto L6;
        this.zza.zzp(r2, (zzhac) r3);
        return;
    L6:
        this.zza.zzo(r2, (zzhde) r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzx(int r2, int r3) throws IOException {
        this.zza.zzh(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzy(int r4, List r5, boolean r6) throws IOException {
        int r2 = 0;
        if ((r5 instanceof zzhbp) == false) goto L17;
        zzhbp r7 = (zzhbp) r5;
        if (r6 == false) goto L15;
        this.zza.zzs(r4, 2);
        int r8 = 0;
        int r9 = 0;
    L8:
        if (r8 >= r7.size()) goto L10;
        r7.zzd(r8);
        r9 = r9 + 4;
        r8 = r8 + 1;
        goto L8
    L10:
        this.zza.zzu(r9);
    L12:
        if (r2 >= r7.size()) goto L29;
        this.zza.zzi(r7.zzd(r2));
        r2 = r2 + 1;
        goto L12
    L29:
        return;
    L15:
        if (r2 >= r7.size()) goto L36;
        this.zza.zzh(r4, r7.zzd(r2));
        r2 = r2 + 1;
        goto L15
    L36:
        return;
    L17:
        if (r6 == false) goto L27;
        this.zza.zzs(r4, 2);
        int r10 = 0;
        int r11 = 0;
    L20:
        if (r10 >= r5.size()) goto L22;
        ((Integer) r5.get(r10)).intValue();
        r11 = r11 + 4;
        r10 = r10 + 1;
        goto L20
    L22:
        this.zza.zzu(r11);
    L24:
        if (r2 >= r5.size()) goto L37;
        this.zza.zzi(((Integer) r5.get(r2)).intValue());
        r2 = r2 + 1;
        goto L24
    L37:
        return;
    L27:
        if (r2 >= r5.size()) goto L38;
        this.zza.zzh(r4, ((Integer) r5.get(r2)).intValue());
        r2 = r2 + 1;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zzhfi
    public final void zzz(int r2, long r3) throws IOException {
        this.zza.zzj(r2, r3);
    }
}
