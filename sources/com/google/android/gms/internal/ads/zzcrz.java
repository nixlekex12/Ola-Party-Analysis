package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcrz extends zzcup {

    @Nullable
    private final zzchd zzc;
    private final int zzd;
    private final Context zze;
    private final zzcrn zzf;
    private final zzdjp zzg;
    private final zzdgm zzh;
    private final zzczy zzi;
    private final boolean zzj;
    private final zzccc zzk;
    private boolean zzl;

    zzcrz(zzcuo r1, Context r2, @Nullable zzchd r3, int r4, zzcrn r5, zzdjp r6, zzdgm r7, zzczy r8, zzccc r9) {
        super(r1);
        this.zzc = r3;
        this.zze = r2;
        this.zzd = r4;
        this.zzf = r5;
        this.zzg = r6;
        this.zzh = r7;
        this.zzi = r8;
        zzbeg r10 = zzbep.zzfs;
        this.zzj = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r10)).booleanValue();
        this.zzk = r9;
    }

    public final int zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzcup
    public final void zzb() {
        super.zzb();
        zzchd r0 = this.zzc;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    public final void zzc(zzbca r2) {
        zzchd r0 = this.zzc;
        if (r0 == null) goto L6;
        r0.zzak(r2);
        return;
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
    public final void zzd(Activity r3, zzbcn r4, boolean r5) throws RemoteException {
        if (r3 != null) goto L5;
        Context r6 = this.zze;
    L5:
        if (this.zzj == false) goto L7;
        this.zzh.zzb();
    L7:
        zzbeg r7 = zzbep.zzaC;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L15;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzG(r6) == false) goto L15;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://googlemobileadssdk.page.link/admob-interstitial-policies");
        this.zzi.zzb();
        zzbeg r8 = zzbep.zzaD;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == false) goto L43;
        new zzfrp(r6.getApplicationContext(), com.google.android.gms.ads.internal.zzu.zzt().zzb()).zza(this.zza.zzb.zzb.zzb);
        return;
    L43:
        return;
    L15:
        zzbeg r9 = zzbep.zzlQ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).booleanValue() == false) goto L29;
        zzchd r10 = this.zzc;
        if (r10 == null) goto L29;
        zzfgt r11 = r10.zzD();
        if (r11 == null) goto L29;
        if (r11.zzas == false) goto L29;
        if (r11.zzat == this.zzk.zzb()) goto L29;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("The app open consent form has been shown.");
        this.zzi.zza(zzfiq.zzd(12, "The consent form has already been shown.", null));
        return;
    L29:
        if (this.zzl == false) goto L32;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("App open interstitial ad is already visible.");
        this.zzi.zza(zzfiq.zzd(10, null, null));
    L32:
        if (this.zzl == true) goto L44;
        this.zzg.zza(r5, r6, this.zzi);     // Catch: zzdjo -> L38
        if (this.zzj == false) goto L36;
        this.zzh.zza();     // Catch: zzdjo -> L38
    L36:
        this.zzl = true;
        return;
    L38:
        e = move-exception;
        this.zzi.zzc(e);
        return;
    }

    public final void zze(long r2, int r4) {
        this.zzf.zza(r2, r4);
    }
}
