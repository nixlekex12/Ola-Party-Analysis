package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbbb;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbgi;
import com.google.android.gms.internal.ads.zzbrb;
import java.util.concurrent.atomic.AtomicBoolean;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes2.dex */
public final class zzea {

    @VisibleForTesting
    final zzaz zza;
    private final zzbrb zzb;
    private final zzp zzc;
    private final AtomicBoolean zzd;
    private final VideoController zze;

    @Nullable
    private zza zzf;
    private AdListener zzg;
    private AdSize[] zzh;

    @Nullable
    private AppEventListener zzi;

    @Nullable
    private zzbu zzj;
    private VideoOptions zzk;
    private String zzl;

    @NotOnlyInitialized
    private final ViewGroup zzm;
    private int zzn;
    private boolean zzo;

    @Nullable
    private OnPaidEventListener zzp;

    public zzea(ViewGroup r8) {
        this(r8, null, false, zzp.zza, null, 0);
    }

    public zzea(ViewGroup r8, int r9) {
        this(r8, null, false, zzp.zza, null, r9);
    }

    public zzea(ViewGroup r8, AttributeSet r9, boolean r10) {
        this(r8, r9, r10, zzp.zza, null, 0);
    }

    public zzea(ViewGroup r8, AttributeSet r9, boolean r10, int r11) {
        this(r8, r9, r10, zzp.zza, null, r11);
    }

    @VisibleForTesting
    zzea(ViewGroup r1, @Nullable AttributeSet r2, boolean r3, zzp r4, @Nullable zzbu r5, int r6) {
        this.zzb = new zzbrb();
        this.zze = new VideoController();
        this.zza = new zzdz(this);
        this.zzm = r1;
        this.zzc = r4;
        this.zzj = null;
        this.zzd = new AtomicBoolean(false);
        this.zzn = r6;
        if (r2 == null) goto L19;
        Context r7 = r1.getContext();
        zzy r8 = new zzy(r7, r2);     // Catch: IllegalArgumentException -> L14
        this.zzh = r8.zzb(r3);     // Catch: IllegalArgumentException -> L14
        this.zzl = r8.zza();     // Catch: IllegalArgumentException -> L14
        if (r1.isInEditMode() == false) goto L20;
        com.google.android.gms.ads.internal.util.client.zzf r9 = zzay.zzb();
        AdSize r10 = this.zzh[0];
        int r11 = this.zzn;
        if (r10.equals(AdSize.INVALID) == false) goto L11;
        zzq r12 = zzq.zze();
    L12:
        r9.zzn(r1, r12, "Ads by Google");
        return;
    L11:
        zzq r13 = new zzq(r7, r10);
        r13.zzj = zzE(r11);
        r12 = r13;
        goto L12
    L20:
        return;
    L14:
        e = move-exception;
        zzay.zzb().zzm(r1, new zzq(r7, AdSize.BANNER), e.getMessage(), e.getMessage());
        return;
    }

    private static zzq zzD(Context r4, AdSize[] r5, int r6) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        if (r5[r1].equals(AdSize.INVALID) == true) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return zzq.zze();
    L9:
        zzq r2 = new zzq(r4, r5);
        r2.zzj = zzE(r6);
        return r2;
    }

    private static boolean zzE(int r1) {
        if (r1 != 1) goto L5;
        return true;
    L5:
        return false;
    }

    static /* bridge */ /* synthetic */ VideoController zze(zzea r0) {
        return r0.zze;
    }

    public final boolean zzA() {
        zzbu r0 = this.zzj;     // Catch: RemoteException -> L6
        if (r0 == null) goto L12;
        return r0.zzY();
    L12:
        return false;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return false;
    }

    public final boolean zzB() {
        zzbu r0 = this.zzj;     // Catch: RemoteException -> L6
        if (r0 == null) goto L12;
        return r0.zzZ();
    L12:
        return false;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return false;
    }

    public final AdSize[] zzC() {
        return this.zzh;
    }

    public final AdListener zza() {
        return this.zzg;
    }

    @Nullable
    public final AdSize zzb() {
        zzbu r0 = this.zzj;     // Catch: RemoteException -> L8
        if (r0 == null) goto L10;
        zzq r1 = r0.zzg();     // Catch: RemoteException -> L8
        if (r1 == null) goto L10;
        return com.google.android.gms.ads.zzb.zzc(r1.zze, r1.zzb, r1.zza);
    L10:
        AdSize[] r2 = this.zzh;
        if (r2 != null) goto L13;
        return null;
    L13:
        return r2[0];
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L10
    }

    @Nullable
    public final OnPaidEventListener zzc() {
        return this.zzp;
    }

    @Nullable
    public final ResponseInfo zzd() {
        zzdn r0 = null;
        zzbu r1 = this.zzj;     // Catch: RemoteException -> L7
        if (r1 == null) goto L10;
        r0 = r1.zzk();     // Catch: RemoteException -> L7
    L10:
        return ResponseInfo.zza(r0);
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L10
    }

    public final VideoController zzf() {
        return this.zze;
    }

    public final VideoOptions zzg() {
        return this.zzk;
    }

    @Nullable
    public final AppEventListener zzh() {
        return this.zzi;
    }

    @Nullable
    public final zzdq zzi() {
        zzbu r0 = this.zzj;
        if (r0 != null) goto L9;
    L8:
        return null;
    L9:
        return r0.zzl();
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L8
    }

    public final String zzj() {
        if (this.zzl != null) goto L11;
        zzbu r0 = this.zzj;
        if (r0 == null) goto L11;
        this.zzl = r0.zzr();     // Catch: RemoteException -> L8
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    L11:
        return this.zzl;
    }

    public final void zzk() {
        zzbu r0 = this.zzj;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzx();     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    final /* synthetic */ void zzl(IObjectWrapper r2) {
        View r3 = (View) ObjectWrapper.unwrap(r2);
        this.zzm.addView(r3);
    }

    public final void zzm(zzdx r11) {
    L43:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return;
    L4:
        if (this.zzj == null) goto L6;
    L39:
        zzbu r1 = this.zzj;     // Catch: RemoteException -> L43
        r1.getClass();
        r1.zzab(this.zzc.zza(this.zzm.getContext(), r11));     // Catch: RemoteException -> L43
        return;
    L6:
        if (this.zzh == null) goto L38;
        if (this.zzl == null) goto L38;
        Context r2 = this.zzm.getContext();     // Catch: RemoteException -> L43
        zzq r5 = zzD(r2, this.zzh, this.zzn);     // Catch: RemoteException -> L43
        if ("search_v2".equals(r5.zza) == false) goto L13;
        Object r3 = new zzal(zzay.zza(), r2, r5, this.zzl).zzd(r2, false);     // Catch: RemoteException -> L43
    L12:
        zzbu r4 = (zzbu) r3;     // Catch: RemoteException -> L43
        this.zzj = r4;     // Catch: RemoteException -> L43
        r4.zzD(new zzg(this.zza));     // Catch: RemoteException -> L43
        zza r6 = this.zzf;     // Catch: RemoteException -> L43
        if (r6 == null) goto L17;
        this.zzj.zzC(new zzb(r6));     // Catch: RemoteException -> L43
    L17:
        AppEventListener r7 = this.zzi;     // Catch: RemoteException -> L43
        if (r7 == null) goto L21;
        this.zzj.zzG(new zzbbb(r7));     // Catch: RemoteException -> L43
    L21:
        if (this.zzk == null) goto L23;
        this.zzj.zzU(new zzfk(this.zzk));     // Catch: RemoteException -> L43
    L23:
        this.zzj.zzP(new zzfe(this.zzp));     // Catch: RemoteException -> L43
        this.zzj.zzN(this.zzo);     // Catch: RemoteException -> L43
        zzbu r8 = this.zzj;     // Catch: RemoteException -> L43
        if (r8 == null) goto L39;
        final IObjectWrapper r9 = r8.zzn();     // Catch: RemoteException -> L35
        if (r9 != null) goto L29;
    L47:
    L29:
        if (((Boolean) zzbgi.zzf.zze()).booleanValue() == false) goto L33;
        zzbeg r10 = zzbep.zzlg;     // Catch: RemoteException -> L35
        if (((Boolean) zzba.zzc().zza(r10)).booleanValue() == false) goto L33;
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzdy(this, r9));     // Catch: RemoteException -> L35
    L33:
        this.zzm.addView((View) ObjectWrapper.unwrap(r9));     // Catch: RemoteException -> L35
    L35:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);     // Catch: RemoteException -> L43
        goto L39
    L13:
        r3 = new zzaj(zzay.zza(), r2, r5, this.zzl, this.zzb).zzd(r2, false);     // Catch: RemoteException -> L43
    L38:
        throw new IllegalStateException("The ad size and ad unit ID must be set before loadAd is called.");     // Catch: RemoteException -> L43
    }

    public final void zzn() {
        zzbu r0 = this.zzj;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzz();     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    public final void zzo() {
        if (this.zzd.getAndSet(true) == true) goto L15;
        zzbu r0 = this.zzj;     // Catch: RemoteException -> L9
        if (r0 == null) goto L14;
        r0.zzA();     // Catch: RemoteException -> L9
        return;
    L14:
        return;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return;
    }

    public final void zzp() {
        zzbu r0 = this.zzj;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzB();     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    public final void zzq(@Nullable zza r3) {
        this.zzf = r3;     // Catch: RemoteException -> L9
        zzbu r0 = this.zzj;     // Catch: RemoteException -> L9
        if (r0 == null) goto L14;
        if (r3 == null) goto L6;
        zzb r1 = new zzb(r3);     // Catch: RemoteException -> L9
    L7:
        r0.zzC(r1);     // Catch: RemoteException -> L9
        return;
    L6:
        r1 = null;
        goto L7
    L14:
        return;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    public final void zzr(AdListener r2) {
        this.zzg = r2;
        this.zza.zza(r2);
    }

    public final void zzs(AdSize... r2) {
        if (this.zzh != null) goto L7;
        zzt(r2);
        return;
    L7:
        throw new IllegalStateException("The ad size can only be set once on AdView.");
    }

    public final void zzt(AdSize... r4) {
        this.zzh = r4;
        zzbu r5 = this.zzj;     // Catch: RemoteException -> L7
        if (r5 == null) goto L9;
        r5.zzF(zzD(this.zzm.getContext(), this.zzh, this.zzn));     // Catch: RemoteException -> L7
    L9:
        this.zzm.requestLayout();
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L9
    }

    public final void zzu(String r2) {
        if (this.zzl != null) goto L7;
        this.zzl = r2;
        return;
    L7:
        throw new IllegalStateException("The ad unit ID can only be set once on AdView.");
    }

    public final void zzv(@Nullable AppEventListener r3) {
        this.zzi = r3;     // Catch: RemoteException -> L9
        zzbu r0 = this.zzj;     // Catch: RemoteException -> L9
        if (r0 == null) goto L14;
        if (r3 == null) goto L6;
        zzbbb r1 = new zzbbb(r3);     // Catch: RemoteException -> L9
    L7:
        r0.zzG(r1);     // Catch: RemoteException -> L9
        return;
    L6:
        r1 = null;
        goto L7
    L14:
        return;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    public final void zzw(boolean r2) {
        this.zzo = r2;
        zzbu r0 = this.zzj;     // Catch: RemoteException -> L7
        if (r0 == null) goto L12;
        r0.zzN(r2);     // Catch: RemoteException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    public final void zzx(@Nullable OnPaidEventListener r3) {
        this.zzp = r3;     // Catch: RemoteException -> L6
        zzbu r0 = this.zzj;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzP(new zzfe(r3));     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    public final void zzy(VideoOptions r3) {
        this.zzk = r3;
        zzbu r0 = this.zzj;     // Catch: RemoteException -> L10
        if (r0 == null) goto L15;
        if (r3 != null) goto L7;
        zzfk r4 = null;
    L8:
        r0.zzU(r4);     // Catch: RemoteException -> L10
        return;
    L7:
        r4 = new zzfk(r3);     // Catch: RemoteException -> L10
        goto L8
    L15:
        return;
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    public final boolean zzz(zzbu r4) {
        IObjectWrapper r1 = r4.zzn();     // Catch: RemoteException -> L11
        if (r1 != null) goto L7;
    L10:
        return false;
    L7:
        if (((View) ObjectWrapper.unwrap(r1)).getParent() != null) goto L10;
        this.zzm.addView((View) ObjectWrapper.unwrap(r1));
        this.zzj = r4;
        return true;
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return false;
    }
}
