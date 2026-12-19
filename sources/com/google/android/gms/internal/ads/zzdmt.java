package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdmt {
    static final ImageView.ScaleType zza = null;
    private final com.google.android.gms.ads.internal.util.zzg zzb;
    private final zzfho zzc;
    private final zzdly zzd;
    private final zzdlt zze;

    @Nullable
    private final zzdnf zzf;

    @Nullable
    private final zzdnn zzg;
    private final Executor zzh;
    private final Executor zzi;
    private final zzbhk zzj;
    private final zzdlq zzk;

    static {
        zza = ImageView.ScaleType.CENTER_INSIDE;
    }

    public zzdmt(com.google.android.gms.ads.internal.util.zzg r1, zzfho r2, zzdly r3, zzdlt r4, @Nullable zzdnf r5, @Nullable zzdnn r6, Executor r7, Executor r8, zzdlq r9) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzj = r2.zzi;
        this.zzd = r3;
        this.zze = r4;
        this.zzf = r5;
        this.zzg = r6;
        this.zzh = r7;
        this.zzi = r8;
        this.zzk = r9;
    }

    private static void zzh(RelativeLayout.LayoutParams r5, int r6) {
        if (r6 != 0) goto L5;
        r5.addRule(10);
        r5.addRule(9);
        return;
    L5:
        if (r6 != 2) goto L7;
        r5.addRule(12);
        r5.addRule(11);
        return;
    L7:
        if (r6 == 3) goto L10;
        r5.addRule(10);
        r5.addRule(11);
        return;
    L10:
        r5.addRule(12);
        r5.addRule(9);
    }

    private final boolean zzi(@NonNull ViewGroup r4, boolean r5) {
        if (r5 == false) goto L4;
        View r6 = this.zze.zzf();
    L5:
        if (r6 != null) goto L8;
        return false;
    L8:
        r4.removeAllViews();
        if ((r6.getParent() instanceof ViewGroup) == false) goto L11;
        ((ViewGroup) r6.getParent()).removeView(r6);
    L11:
        zzbeg r0 = zzbep.zzdQ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L14;
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, -1, 17);
    L15:
        r4.addView(r6, r1);
        return true;
    L14:
        r1 = new FrameLayout.LayoutParams(-2, -2, 17);
        goto L15
    L4:
        r6 = this.zze.zzg();
        goto L5
    }

    final /* synthetic */ void zza(ViewGroup r5) {
        zzdlt r0 = this.zze;
        if (r0.zzf() != null) goto L5;
        return;
    L5:
        if (r5 == null) goto L7;
        boolean r6 = true;
    L9:
        if (r0.zzc() != 2) goto L11;
    L17:
        com.google.android.gms.ads.internal.util.zzg r1 = this.zzb;
        zzfho r2 = this.zzc;
        String r3 = String.valueOf(r0.zzc());
        r1.zzK(r2.zzf, r3, r6);
        return;
    L11:
        if (r0.zzc() == 1) goto L17;
        if (r0.zzc() != 6) goto L20;
        this.zzb.zzK(this.zzc.zzf, "2", r6);
        this.zzb.zzK(this.zzc.zzf, "1", r6);
        return;
    L20:
        return;
    L7:
        r6 = false;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ void zzb(zzdnp r10) {
        Context r2 = null;
        if (this.zzd.zzf() == false) goto L5;
    L8:
        String[] r0 = {"1098", "3011"};
        int r3 = 0;
    L10:
        if (r3 >= 2) goto L7;
        View r4 = r10.zzg(r0[r3]);
        if (r4 == null) goto L16;
        if ((r4 instanceof ViewGroup) == false) goto L16;
        ViewGroup r5 = (ViewGroup) r4;
    L17:
        Context r1 = r10.zzf().getContext();
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-2, -2);
        zzdlt r7 = this.zze;
        if (r7.zze() == null) goto L25;
        zzbhk r8 = this.zzj;
        View r9 = r7.zze();
        if (r8 == null) goto L32;
        if (r5 != null) goto L32;
        zzh(r6, r8.zze);
        r9.setLayoutParams(r6);
        r5 = null;
    L32:
        if (r9 != null) goto L35;
    L43:
        zzgbc r11 = zzdmp.zza;
        int r12 = r11.size();
        int r13 = 0;
    L44:
        if (r13 >= r12) goto L48;
        View r14 = r10.zzg((String) r11.get(r13));
        r13 = r13 + 1;
        if ((r14 instanceof ViewGroup) == false) goto L44;
        final ViewGroup r15 = (ViewGroup) r14;
    L49:
        this.zzi.execute(new zzdmq(this, r15));
        if (r15 != null) goto L53;
        return;
    L53:
        if (zzi(r15, true) == false) goto L59;
        zzdlt r16 = this.zze;
        if (r16.zzs() == null) goto L96;
        r16.zzs().zzar(new zzdms(r10, r15));
        return;
    L96:
        return;
    L59:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjZ)).booleanValue() == true) goto L61;
    L66:
        r15.removeAllViews();
        View r17 = r10.zzf();
        if (r17 == null) goto L69;
        r2 = r17.getContext();
    L69:
        if (r2 == null) goto L98;
        zzbhs r18 = this.zzk.zza();
        if (r18 == null) goto L99;
        IObjectWrapper r19 = r18.zzi();     // Catch: RemoteException -> L85
        if (r19 == null) goto L100;
        Drawable r20 = (Drawable) ObjectWrapper.unwrap(r19);
        if (r20 == null) goto L101;
        ImageView r21 = new ImageView(r2);
        r21.setImageDrawable(r20);
        IObjectWrapper r110 = r10.zzj();
        if (r110 != null) goto L79;
    L82:
        ImageView.ScaleType r111 = zza;
    L83:
        r21.setScaleType(r111);
        r21.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        r15.addView(r21);
        return;
    L79:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzgr)).booleanValue() == false) goto L82;
        r111 = (ImageView.ScaleType) ObjectWrapper.unwrap(r110);
        goto L83
    L101:
        return;
    L100:
        return;
    L85:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not get main image drawable");
        return;
    L99:
        return;
    L98:
        return;
    L61:
        if (zzi(r15, false) == false) goto L66;
        zzdlt r22 = this.zze;
        if (r22.zzq() == null) goto L97;
        r22.zzq().zzar(new zzdms(r10, r15));
        return;
    L97:
        return;
    L48:
        r15 = null;
        goto L49
    L35:
        if ((r9.getParent() instanceof ViewGroup) == false) goto L37;
        ((ViewGroup) r9.getParent()).removeView(r9);
    L37:
        if (r5 == null) goto L39;
        r5.removeAllViews();
        r5.addView(r9);
    L42:
        r10.zzq(r10.zzk(), r9, true);
        goto L43
    L39:
        com.google.android.gms.ads.formats.zza r23 = new com.google.android.gms.ads.formats.zza(r10.zzf().getContext());
        r23.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        r23.addView(r9);
        FrameLayout r24 = r10.zzh();
        if (r24 == null) goto L42;
        r24.addView(r23);
        goto L42
    L25:
        if ((r7.zzl() instanceof zzbhf) == true) goto L27;
        r9 = null;
        goto L32
    L27:
        zzbhf r25 = (zzbhf) r7.zzl();
        if (r5 != null) goto L30;
        zzh(r6, r25.zzc());
        r5 = null;
    L30:
        View r26 = new zzbhg(r1, r25, r6);
        r26.setContentDescription((CharSequence) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzdO));
        r9 = r26;
    L16:
        r3 = r3 + 1;
    L7:
        r5 = null;
        goto L17
    L5:
        if (this.zzd.zze() == false) goto L7;
        goto L7
    }

    public final void zzc(@Nullable zzdnp r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.zzf != null) goto L6;
        return;
    L6:
        if (r2.zzh() != null) goto L9;
        return;
    L9:
        if (this.zzd.zzg() == false) goto L19;
        r2.zzh().addView(this.zzf.zza());     // Catch: zzchp -> L12
        return;
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("web view can not be obtained", e);
        return;
    }

    public final void zzd(@Nullable zzdnp r3) {
        if (r3 == null) goto L24;
        Context r0 = r3.zzf().getContext();
        if (com.google.android.gms.ads.internal.util.zzbz.zzh(r0, this.zzd.zza) == true) goto L7;
        return;
    L7:
        if ((r0 instanceof Activity) == true) goto L11;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Activity context is needed for policy validator.");
        return;
    L11:
        if (this.zzg != null) goto L13;
        return;
    L13:
        if (r3.zzh() == null) goto L23;
        WindowManager r1 = (WindowManager) r0.getSystemService("window");     // Catch: zzchp -> L16
        FrameLayout r4 = r3.zzh();     // Catch: zzchp -> L16
        r1.addView(this.zzg.zza(r4, r1), com.google.android.gms.ads.internal.util.zzbz.zzb());     // Catch: zzchp -> L16
        return;
    L16:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("web view can not be obtained", e);
        return;
    L23:
        return;
    }

    public final void zze(final zzdnp r2) {
        Runnable r0 = new zzdmr(this, r2);
        this.zzh.execute(r0);
    }

    public final boolean zzf(@NonNull ViewGroup r2) {
        return zzi(r2, false);
    }

    public final boolean zzg(@NonNull ViewGroup r2) {
        return zzi(r2, true);
    }
}
