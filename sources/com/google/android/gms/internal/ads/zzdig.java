package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdig extends zzcup {
    private final Context zzc;
    private final WeakReference zzd;
    private final zzdgm zze;
    private final zzdjp zzf;
    private final zzcvk zzg;
    private final zzfrp zzh;
    private final zzczy zzi;
    private final zzccc zzj;
    private boolean zzk;

    zzdig(zzcuo r1, Context r2, @Nullable zzchd r3, zzdgm r4, zzdjp r5, zzcvk r6, zzfrp r7, zzczy r8, zzccc r9) {
        super(r1);
        this.zzc = r2;
        this.zzd = new WeakReference(r3);
        this.zze = r4;
        this.zzf = r5;
        this.zzg = r6;
        this.zzh = r7;
        this.zzi = r8;
        this.zzj = r9;
    }

    public final void finalize() throws Throwable {
        final zzchd r0 = (zzchd) this.zzd.get();     // Catch: Throwable -> L12
        zzbeg r1 = zzbep.zzgU;     // Catch: Throwable -> L12
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L5;
        if (r0 == null) goto L10;
        r0.destroy();     // Catch: Throwable -> L12
    L10:
        super.finalize();
        return;
    L5:
        if (this.zzk == true) goto L10;
        if (r0 == null) goto L10;
        zzcci.zze.execute(new zzdif(r0));     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        super.finalize();
        throw th;
    }

    public final boolean zza() {
        return this.zzg.zzg();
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
    public final boolean zzc(boolean r5, @Nullable Activity r6) {
        this.zze.zzb();
        zzbeg r0 = zzbep.zzaC;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L9;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzG(this.zzc) == false) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://googlemobileadssdk.page.link/admob-interstitial-policies");
        this.zzi.zzb();
        zzbeg r7 = zzbep.zzaD;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L31;
        this.zzh.zza(this.zza.zzb.zzb.zzb);
    L31:
        return false;
    L9:
        zzchd r1 = (zzchd) this.zzd.get();
        zzbeg r2 = zzbep.zzlQ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L20;
        if (r1 == null) goto L20;
        zzfgt r3 = r1.zzD();
        if (r3 == null) goto L20;
        if (r3.zzas == false) goto L20;
        if (r3.zzat == this.zzj.zzb()) goto L20;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("The interstitial consent form has been shown.");
        this.zzi.zza(zzfiq.zzd(12, "The consent form has already been shown.", null));
    L20:
        if (this.zzk == false) goto L22;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("The interstitial ad has been shown.");
        this.zzi.zza(zzfiq.zzd(10, null, null));
    L22:
        Context r8 = r6;
        if (this.zzk == true) goto L31;
        if (r6 != null) goto L32;
        r8 = this.zzc;
    L32:
        this.zzf.zza(r5, r8, this.zzi);     // Catch: zzdjo -> L29
        this.zze.zza();     // Catch: zzdjo -> L29
        this.zzk = true;
        return true;
    L29:
        e = move-exception;
        this.zzi.zzc(e);
        goto L31
    }
}
