package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzaom {
    private final zzafa zza;
    private long zzb;
    private boolean zzc;
    private int zzd;
    private long zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private long zzk;
    private long zzl;
    private boolean zzm;

    public zzaom(zzafa r1) {
        this.zza = r1;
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
    private final void zze(int r9) {
        long r1 = this.zzl;
        if (r1 != (-9223372036854775807L)) goto L5;
        return;
    L5:
        boolean r3 = this.zzm;
        long r4 = this.zzb - this.zzk;
        int r5 = r3 ? 1 : 0;
        this.zza.zzs(r1, r5, (int) r4, r9, null);
    }

    public final void zza(long r3, int r5, boolean r6) {
        if (this.zzj == false) goto L10;
        if (this.zzg == false) goto L10;
        this.zzm = this.zzc;
        this.zzj = false;
        return;
    L10:
        if (this.zzh == false) goto L12;
    L15:
        if (r6 == true) goto L17;
    L19:
        this.zzk = this.zzb;
        this.zzl = this.zze;
        this.zzm = this.zzc;
        this.zzi = true;
        return;
    L17:
        if (this.zzi == false) goto L19;
        zze(r5 + ((int) (r3 - this.zzb)));
        goto L19
    L12:
        if (this.zzg == true) goto L15;
    }

    public final void zzb(byte[] r3, int r4, int r5) {
        if (this.zzf == false) goto L14;
        int r1 = this.zzd;
        int r0 = (r4 + 2) - r1;
        if (r0 < r5) goto L7;
        this.zzd = r1 + (r5 - r4);
        return;
    L7:
        if ((r3[r0] & 128) == 0) goto L9;
        boolean r6 = true;
    L10:
        this.zzg = r6;
        this.zzf = false;
        return;
    L9:
        r6 = false;
        goto L10
    }

    public final void zzc() {
        this.zzf = false;
        this.zzg = false;
        this.zzh = false;
        this.zzi = false;
        this.zzj = false;
    }

    public final void zzd(long r2, int r4, int r5, long r6, boolean r8) {
        boolean r0 = false;
        this.zzg = false;
        this.zzh = false;
        this.zze = r6;
        this.zzd = 0;
        this.zzb = r2;
        if (r5 < 32) goto L20;
        if (r5 == 40) goto L20;
        if (this.zzi == false) goto L15;
        if (this.zzj == true) goto L15;
        if (r8 == false) goto L13;
        zze(r4);
    L13:
        this.zzi = false;
    L15:
        if (r5 > 35) goto L17;
    L18:
        this.zzh = !this.zzj;
        this.zzj = true;
        goto L20
    L17:
        if (r5 == 39) goto L18;
    L20:
        if (r5 >= 16) goto L22;
    L24:
        boolean r3 = false;
    L25:
        this.zzc = r3;
        if (r3 == false) goto L28;
    L29:
        r0 = true;
    L30:
        this.zzf = r0;
        return;
    L28:
        if (r5 > 9) goto L30;
    L22:
        if (r5 > 21) goto L24;
        r3 = true;
        goto L25
    }
}
