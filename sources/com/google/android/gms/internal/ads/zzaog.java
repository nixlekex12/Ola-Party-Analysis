package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzaog {
    private final zzafa zza;
    private boolean zzb;
    private boolean zzc;
    private boolean zzd;
    private int zze;
    private int zzf;
    private long zzg;
    private long zzh;

    public zzaog(zzafa r1) {
        this.zza = r1;
    }

    public final void zza(byte[] r3, int r4, int r5) {
        if (this.zzc == false) goto L14;
        int r1 = this.zzf;
        int r0 = (r4 + 1) - r1;
        if (r0 < r5) goto L7;
        this.zzf = r1 + (r5 - r4);
        return;
    L7:
        if (((r3[r0] & 192) >> 6) != 0) goto L9;
        boolean r6 = true;
    L10:
        this.zzd = r6;
        this.zzc = false;
        return;
    L9:
        r6 = false;
        goto L10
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
    public final void zzb(long r10, int r12, boolean r13) {
        if (this.zzh == (-9223372036854775807L)) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        if (this.zze != 182) goto L13;
        if (r13 == false) goto L13;
        if (this.zzb == false) goto L13;
        long r1 = r10 - this.zzg;
        boolean r5 = this.zzd;
        int r6 = r5 ? 1 : 0;
        this.zza.zzs(this.zzh, r6, (int) r1, r12, null);
    L13:
        if (this.zze == 179) goto L16;
        this.zzg = r10;
        return;
    L16:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void zzc(int r5, long r6) {
        this.zze = r5;
        this.zzd = false;
        boolean r3 = true;
        if (r5 == 182) goto L7;
        if (r5 != 179) goto L6;
        r5 = 179;
        goto L7
    L6:
        boolean r1 = false;
    L8:
        this.zzb = r1;
        if (r5 == 182) goto L12;
        r3 = false;
    L12:
        this.zzc = r3;
        this.zzf = 0;
        this.zzh = r6;
        return;
    L7:
        r1 = true;
        goto L8
    }

    public final void zzd() {
        this.zzb = false;
        this.zzc = false;
        this.zzd = false;
        this.zze = -1;
    }
}
