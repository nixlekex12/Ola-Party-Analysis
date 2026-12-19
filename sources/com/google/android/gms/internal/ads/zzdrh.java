package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdrh extends zzcup {
    private final Context zzc;
    private final WeakReference zzd;
    private final zzdjp zze;
    private final zzdgm zzf;
    private final zzczy zzg;
    private final zzdbf zzh;
    private final zzcvk zzi;
    private final zzbyx zzj;
    private final zzfrp zzk;
    private final zzfhh zzl;
    private boolean zzm;

    zzdrh(zzcuo r1, Context r2, @Nullable zzchd r3, zzdjp r4, zzdgm r5, zzczy r6, zzdbf r7, zzcvk r8, zzfgt r9, zzfrp r10, zzfhh r11) {
        super(r1);
        this.zzc = r2;
        this.zze = r4;
        this.zzd = new WeakReference(r3);
        this.zzf = r5;
        this.zzg = r6;
        this.zzh = r7;
        this.zzi = r8;
        this.zzk = r10;
        zzbyt r12 = r9.zzm;
        if (r12 == null) goto L5;
        String r13 = r12.zza;
    L6:
        if (r12 == null) goto L8;
        int r14 = r12.zzb;
    L9:
        this.zzj = new zzbzr(r13, r14);
        this.zzl = r11;
        return;
    L8:
        r14 = 1;
        goto L9
    L5:
        r13 = "";
        goto L6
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
        if (this.zzm == true) goto L10;
        if (r0 == null) goto L10;
        zzcci.zze.execute(new zzdrg(r0));     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        super.finalize();
        throw th;
    }

    public final Bundle zza() {
        return this.zzh.zzb();
    }

    public final zzbyx zzc() {
        return this.zzj;
    }

    public final zzfhh zzd() {
        return this.zzl;
    }

    public final boolean zze() {
        return this.zzi.zzg();
    }

    public final boolean zzf() {
        return this.zzm;
    }

    public final boolean zzg() {
        zzchd r0 = (zzchd) this.zzd.get();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.zzaG() == true) goto L10;
        return true;
    L10:
        return false;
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
    public final boolean zzh(boolean r5, @Nullable Activity r6) {
        zzbeg r0 = zzbep.zzaC;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L11;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzG(this.zzc) == false) goto L11;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Rewarded ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://googlemobileadssdk.page.link/admob-interstitial-policies");
        this.zzg.zzb();
        zzbeg r7 = zzbep.zzaD;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L9;
        this.zzk.zza(this.zza.zzb.zzb.zzb);
    L9:
        return false;
    L11:
        if (this.zzm == false) goto L14;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("The rewarded ad have been showed.");
        this.zzg.zza(zzfiq.zzd(10, null, null));
        return false;
    L14:
        this.zzm = true;
        this.zzf.zzb();
        Context r8 = r6;
        if (r6 != null) goto L22;
        r8 = this.zzc;
    L22:
        this.zze.zza(r5, r8, this.zzg);     // Catch: zzdjo -> L19
        this.zzf.zza();     // Catch: zzdjo -> L19
        return true;
    L19:
        e = move-exception;
        this.zzg.zzc(e);
        return false;
    }
}
