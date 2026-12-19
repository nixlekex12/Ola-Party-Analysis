package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzbe;
import com.google.android.gms.ads.internal.client.zzbh;
import com.google.android.gms.ads.internal.client.zzbk;
import com.google.android.gms.ads.internal.client.zzbt;
import com.google.android.gms.ads.internal.client.zzby;
import com.google.android.gms.ads.internal.client.zzcb;
import com.google.android.gms.ads.internal.client.zzcf;
import com.google.android.gms.ads.internal.client.zzci;
import com.google.android.gms.ads.internal.client.zzdg;
import com.google.android.gms.ads.internal.client.zzdn;
import com.google.android.gms.ads.internal.client.zzdq;
import com.google.android.gms.ads.internal.client.zzdu;
import com.google.android.gms.ads.internal.client.zzfk;
import com.google.android.gms.ads.internal.client.zzw;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzaxd;
import com.google.android.gms.internal.ads.zzaxe;
import com.google.android.gms.internal.ads.zzbcj;
import com.google.android.gms.internal.ads.zzbfk;
import com.google.android.gms.internal.ads.zzbfx;
import com.google.android.gms.internal.ads.zzbvp;
import com.google.android.gms.internal.ads.zzbvs;
import com.google.android.gms.internal.ads.zzbyn;
import com.google.android.gms.internal.ads.zzcci;
import com.huawei.hms.actions.SearchIntents;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Future;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzt extends zzbt {
    private final VersionInfoParcel zza;
    private final com.google.android.gms.ads.internal.client.zzq zzb;
    private final Future zzc;
    private final Context zzd;
    private final zzs zze;

    @Nullable
    private WebView zzf;

    @Nullable
    private zzbh zzg;

    @Nullable
    private zzaxd zzh;
    private AsyncTask zzi;

    public zzt(Context r1, com.google.android.gms.ads.internal.client.zzq r2, String r3, VersionInfoParcel r4) {
        this.zzd = r1;
        this.zza = r4;
        this.zzb = r2;
        this.zzf = new WebView(r1);
        this.zzc = zzcci.zza.zzb(new zzp(this));
        this.zze = new zzs(r1, r3);
        zzV(0);
        this.zzf.setVerticalScrollBarEnabled(false);
        this.zzf.getSettings().setJavaScriptEnabled(true);
        this.zzf.setWebViewClient(new zzn(this));
        this.zzf.setOnTouchListener(new zzo(this));
    }

    static /* bridge */ /* synthetic */ Context zzc(zzt r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ WebView zze(zzt r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ zzaxd zzf(zzt r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ zzbh zzh(zzt r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ VersionInfoParcel zzm(zzt r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ String zzo(zzt r2, String r3) {
        if (r2.zzh == null) goto L13;
        Uri r4 = Uri.parse(r3);
        r4 = r2.zzh.zza(r4, r2.zzd, null, null);     // Catch: zzaxe -> L7
    L10:
        return r4.toString();
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to process ad data", e);
        goto L10
    L13:
        return r3;
    }

    static /* bridge */ /* synthetic */ Future zzu(zzt r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ void zzv(zzt r0, zzaxd r1) {
        r0.zzh = r1;
    }

    static /* bridge */ /* synthetic */ void zzw(zzt r2, String r3) {
        Intent r0 = new Intent("android.intent.action.VIEW");
        r0.setData(Uri.parse(r3));
        r2.zzd.startActivity(r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzA() throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzB() throws RemoteException {
        Preconditions.checkMainThread("resume must be called on the main UI thread.");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzC(zzbe r2) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzD(zzbh r1) throws RemoteException {
        this.zzg = r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzE(zzby r2) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzF(com.google.android.gms.ads.internal.client.zzq r2) throws RemoteException {
        throw new IllegalStateException("AdSize must be set before initialization");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzG(zzcb r2) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzH(zzbcj r2) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzI(zzw r2) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzJ(zzci r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzK(zzdu r2) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzL(boolean r2) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzM(zzbvp r2) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzN(boolean r1) throws RemoteException {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzO(zzbfk r2) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzP(zzdg r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzQ(zzbvs r1, String r2) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzR(String r2) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzS(zzbyn r2) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzT(String r2) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzU(zzfk r2) {
        throw new IllegalStateException("Unused method");
    }

    @VisibleForTesting
    final void zzV(int r3) {
        if (this.zzf != null) goto L5;
        return;
    L5:
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, r3);
        this.zzf.setLayoutParams(r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzW(IObjectWrapper r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzX() throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final boolean zzY() throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final boolean zzZ() throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final boolean zzaa() throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final boolean zzab(com.google.android.gms.ads.internal.client.zzl r3) throws RemoteException {
        Preconditions.checkNotNull(this.zzf, "This Search Ad has already been torn down");
        VersionInfoParcel r0 = this.zza;
        this.zze.zzf(r3, r0);
        this.zzi = new zzr(this, null).execute(new Void[0]);
        return true;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzac(zzcf r2) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @VisibleForTesting
    final int zzb(String r3) {
        String r4 = Uri.parse(r3).getQueryParameter("height");
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return 0;
    L8:
        zzay.zzb();     // Catch: NumberFormatException -> L7
        return com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzd, Integer.parseInt(r4));
    L7:
        return 0;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final Bundle zzd() {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final com.google.android.gms.ads.internal.client.zzq zzg() throws RemoteException {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final zzbh zzi() {
        throw new IllegalStateException("getIAdListener not implemented");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final zzcb zzj() {
        throw new IllegalStateException("getIAppEventListener not implemented");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    @Nullable
    public final zzdn zzk() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    @Nullable
    public final zzdq zzl() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final IObjectWrapper zzn() throws RemoteException {
        Preconditions.checkMainThread("getAdFrame must be called on the main UI thread.");
        return ObjectWrapper.wrap(this.zzf);
    }

    @VisibleForTesting
    final String zzp() {
        Uri.Builder r0 = new Uri.Builder();
        r0.scheme("https://").appendEncodedPath((String) zzbfx.zzd.zze());
        r0.appendQueryParameter(SearchIntents.EXTRA_QUERY, this.zze.zzd());
        r0.appendQueryParameter("pubId", this.zze.zzc());
        r0.appendQueryParameter("mappver", this.zze.zza());
        Map r1 = this.zze.zze();
        Iterator r2 = r1.keySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        String r3 = (String) r2.next();
        r0.appendQueryParameter(r3, (String) r1.get(r3));
        goto L4
    L6:
        Uri r4 = r0.build();
        zzaxd r5 = this.zzh;
        if (r5 == null) goto L13;
        r4 = r5.zzb(r4, this.zzd);     // Catch: zzaxe -> L10
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to process ad data", e);
    L13:
        return zzq() + "#" + r4.getEncodedQuery();
    }

    @VisibleForTesting
    final String zzq() {
        String r0 = this.zze.zzb();
        if (true != TextUtils.isEmpty(r0)) goto L6;
        r0 = "www.google.com";
    L6:
        return "https://" + r0 + ((String) zzbfx.zzd.zze());
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final String zzr() {
        throw new IllegalStateException("getAdUnitId not implemented");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    @Nullable
    public final String zzs() throws RemoteException {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    @Nullable
    public final String zzt() throws RemoteException {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzx() throws RemoteException {
        Preconditions.checkMainThread("destroy must be called on the main UI thread.");
        this.zzi.cancel(true);
        this.zzc.cancel(false);
        this.zzf.destroy();
        this.zzf = null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzy(com.google.android.gms.ads.internal.client.zzl r1, zzbk r2) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzz() throws RemoteException {
        Preconditions.checkMainThread("pause must be called on the main UI thread.");
    }
}
