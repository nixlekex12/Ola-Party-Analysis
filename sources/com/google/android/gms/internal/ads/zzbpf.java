package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzbpf implements zzblp {
    final /* synthetic */ zzboo zza;
    final /* synthetic */ com.google.android.gms.ads.internal.util.zzcc zzb;
    final /* synthetic */ zzbpt zzc;

    zzbpf(zzbpt r1, zzaxd r2, zzboo r3, com.google.android.gms.ads.internal.util.zzcc r4) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.zzblp, java.lang.Object] */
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
    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r3, Map r4) {
        zzbpu r5 = (zzbpu) r3;
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /requestReload handler: Trying to acquire lock");
        Object r6 = zzbpt.zzf(this.zzc);
        monitor-enter(r6);
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /requestReload handler: Lock acquired");     // Catch: Throwable -> L11
        com.google.android.gms.ads.internal.util.client.zzm.zzi("JS Engine is requesting an update");     // Catch: Throwable -> L11
        if (zzbpt.zza(this.zzc) != 0) goto L7;
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Starting reload.");     // Catch: Throwable -> L11
        zzbpt.zzh(this.zzc, 2);     // Catch: Throwable -> L11
        this.zzc.zzd(null);     // Catch: Throwable -> L11
    L7:
        this.zza.zzr("/requestReload", this.zzb.zza());     // Catch: Throwable -> L11
        monitor-exit(r6);     // Catch: Throwable -> L11
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /requestReload handler: Lock released");
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
