package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzaok {
    private final zzafa zza;
    private final SparseArray zzb;
    private final SparseArray zzc;
    private final zzgs zzd;
    private final byte[] zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private final zzaoj zzi;
    private final zzaoj zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private boolean zzn;
    private boolean zzo;

    public zzaok(zzafa r1, boolean r2, boolean r3) {
        this.zza = r1;
        this.zzb = new SparseArray();
        this.zzc = new SparseArray();
        this.zzi = new zzaoj(null);
        this.zzj = new zzaoj(null);
        byte[] r4 = new byte[TJ.FLAG_FORCESSE3];
        this.zze = r4;
        this.zzd = new zzgs(r4, 0, 0);
        this.zzk = false;
    }

    public final void zza(zzgp r3) {
        this.zzc.append(r3.zza, r3);
    }

    public final void zzb(zzgq r3) {
        this.zzb.append(r3.zzd, r3);
    }

    public final void zzc() {
        this.zzk = false;
    }

    public final void zzd(long r1, int r3, long r4, boolean r6) {
        this.zzf = r3;
        this.zzh = r4;
        this.zzg = r1;
        this.zzo = r6;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean zze(long r15, int r17, boolean r18) {
        boolean r2 = false;
        if (this.zzf != 9) goto L12;
        if (r18 == true) goto L7;
    L11:
        this.zzl = this.zzg;
        this.zzm = this.zzh;
        this.zzn = false;
        this.zzk = true;
        goto L12
    L7:
        if (this.zzk == false) goto L11;
        long r4 = this.zzg;
        int r11 = r17 + ((int) (r15 - r4));
        long r7 = this.zzm;
        if (r7 == (-9223372036854775807L)) goto L11;
        boolean r9 = this.zzn;
        long r5 = r4 - this.zzl;
        int r10 = r9 ? 1 : 0;
        this.zza.zzs(r7, r10, (int) r5, r11, null);
    L12:
        boolean r1 = this.zzo;
        boolean r6 = this.zzn;
        int r8 = this.zzf;
        if (r8 == 5) goto L16;
        if (r1 == false) goto L17;
        if (r8 == 1) goto L16;
    L17:
        boolean r3 = r6 | r2;
        this.zzn = r3;
        return r3;
    L16:
        r2 = true;
        goto L17
    }
}
