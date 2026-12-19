package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcew extends zzcdk implements TextureView.SurfaceTextureListener, zzcdu {
    private final zzcee zzc;
    private final zzcef zzd;
    private final zzced zze;
    private zzcdj zzf;
    private Surface zzg;
    private zzcdv zzh;
    private String zzi;
    private String[] zzj;
    private boolean zzk;
    private int zzl;
    private zzcec zzm;
    private final boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private float zzs;

    public zzcew(Context r1, zzcef r2, zzcee r3, boolean r4, boolean r5, zzced r6) {
        super(r1);
        this.zzl = 1;
        this.zzc = r3;
        this.zzd = r2;
        this.zzn = r4;
        this.zze = r6;
        setSurfaceTextureListener(this);
        r2.zza(this);
    }

    private static String zzT(String r2, Exception r3) {
        return r2 + "/" + r3.getClass().getCanonicalName() + ":" + r3.getMessage();
    }

    private final void zzU() {
        zzcdv r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzQ(true);
        return;
    }

    private final void zzV() {
        if (this.zzo == true) goto L10;
        this.zzo = true;
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcev(this));
        zzn();
        this.zzd.zzb();
        if (this.zzp == false) goto L9;
        zzp();
        return;
    L9:
        return;
    }

    private final void zzW(boolean r6, @Nullable Integer r7) {
        zzcdv r0 = this.zzh;
        if (r0 == null) goto L9;
        if (r6 == true) goto L9;
        r0.zzP(r7);
        return;
    L9:
        if (this.zzi != null) goto L11;
        return;
    L11:
        if (this.zzg == null) goto L50;
        if (r6 == false) goto L21;
        if (zzad() == false) goto L17;
        r0.zzU();
        zzY();
        goto L21
    L17:
        String r8 = "No valid ExoPlayerAdapter exists when switch source.";
    L18:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(r8);
        return;
    L21:
        if (this.zzi.startsWith("cache:") == false) goto L35;
        zzcfp r9 = this.zzc.zzp(this.zzi);
        if ((r9 instanceof zzcfy) == false) goto L29;
        zzcdv r10 = ((zzcfy) r9).zza();
        this.zzh = r10;
        r10.zzP(r7);
        if (this.zzh.zzV() == true) goto L40;
        r8 = "Precached video player has been released.";
    L40:
        this.zzh.zzL(this);
        zzZ(this.zzg, false);
        if (this.zzh.zzV() == false) goto L48;
        int r11 = this.zzh.zzt();
        this.zzl = r11;
        if (r11 != 3) goto L49;
        zzV();
        return;
    L49:
        return;
    L48:
        return;
    L29:
        if ((r9 instanceof zzcfv) == false) goto L34;
        zzcfv r12 = (zzcfv) r9;
        String r1 = zzF();
        ByteBuffer r2 = r12.zzk();
        boolean r3 = r12.zzl();
        String r13 = r12.zzi();
        if (r13 != null) goto L33;
        r8 = "Stream cache URL is null.";
        goto L18
    L33:
        zzcdv r14 = zzE(r7);
        this.zzh = r14;
        r14.zzG(new Uri[]{Uri.parse(r13)}, r1, r2, r3);
        goto L40
    L34:
        r8 = "Stream cache miss: ".concat(String.valueOf(this.zzi));
        goto L18
    L35:
        this.zzh = zzE(r7);
        String r15 = zzF();
        Uri[] r16 = new Uri[this.zzj.length];
        int r4 = 0;
    L36:
        String[] r5 = this.zzj;
        if (r4 >= r5.length) goto L39;
        r16[r4] = Uri.parse(r5[r4]);
        r4 = r4 + 1;
        goto L36
    L39:
        this.zzh.zzF(r16, r15);
        goto L40
    }

    private final void zzX() {
        zzcdv r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzQ(false);
        return;
    }

    private final void zzY() {
        if (this.zzh == null) goto L9;
        zzZ(null, true);
        zzcdv r2 = this.zzh;
        if (r2 == null) goto L7;
        r2.zzL(null);
        this.zzh.zzH();
        this.zzh = null;
    L7:
        this.zzl = 1;
        this.zzk = false;
        this.zzo = false;
        this.zzp = false;
        return;
    }

    private final void zzZ(Surface r2, boolean r3) {
        zzcdv r0 = this.zzh;
        if (r0 != null) goto L11;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Trying to set surface before player is initialized.");
        return;
    L11:
        r0.zzS(r2, r3);     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("", e);
    }

    private final void zzaa() {
        zzab(this.zzq, this.zzr);
    }

    private final void zzab(int r1, int r2) {
        if (r2 <= 0) goto L4;
        float r3 = r1 / r2;
    L6:
        if (this.zzs == r3) goto L9;
        this.zzs = r3;
        requestLayout();
        return;
    L9:
        return;
    L4:
        r3 = 1.0f;
        goto L6
    }

    private final boolean zzac() {
        if (zzad() == true) goto L5;
        return false;
    L5:
        if (this.zzl == 1) goto L9;
        return true;
    L9:
        return false;
    }

    private final boolean zzad() {
        zzcdv r0 = this.zzh;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.zzV() == true) goto L7;
        return false;
    L7:
        if (this.zzk == true) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // android.view.View
    protected final void onMeasure(int r5, int r6) {
        super.onMeasure(r5, r6);
        int r7 = getMeasuredWidth();
        int r8 = getMeasuredHeight();
        float r0 = this.zzs;
        if (r0 != 0.0f) goto L5;
    L12:
        setMeasuredDimension(r7, r8);
        zzcec r1 = this.zzm;
        if (r1 == null) goto L16;
        r1.zzc(r7, r8);
        return;
    L16:
        return;
    L5:
        if (this.zzm != null) goto L12;
        float r2 = r7;
        float r3 = r2 / r8;
        if (r0 <= r3) goto L10;
        r8 = (int) (r2 / r0);
    L10:
        if (r0 >= r3) goto L12;
        r7 = (int) (r8 * r0);
        goto L12
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture r4, int r5, int r6) {
        if (this.zzn == false) goto L8;
        zzcec r0 = new zzcec(getContext());
        this.zzm = r0;
        r0.zzd(r4, r5, r6);
        com.yy.base.taskexecutor.hook.f.h(this.zzm, "\u200bcom.google.android.gms.internal.ads.zzcew").start();
        SurfaceTexture r1 = this.zzm.zzb();
        if (r1 == null) goto L7;
        r4 = r1;
        goto L8
    L7:
        this.zzm.zze();
        this.zzm = null;
    L8:
        Surface r2 = new Surface(r4);
        this.zzg = r2;
        if (this.zzh != null) goto L11;
        zzW(false, null);
    L15:
        if (this.zzq != 0) goto L17;
    L20:
        zzab(r5, r6);
    L21:
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzces(this));
        return;
    L17:
        if (this.zzr == 0) goto L20;
        zzaa();
        goto L21
    L11:
        zzZ(r2, true);
        if (this.zze.zza == true) goto L15;
        zzU();
        goto L15
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture r3) {
        zzo();
        zzcec r4 = this.zzm;
        if (r4 == null) goto L6;
        r4.zze();
        this.zzm = null;
    L6:
        if (this.zzh == null) goto L11;
        zzX();
        Surface r5 = this.zzg;
        if (r5 == null) goto L10;
        r5.release();
    L10:
        this.zzg = null;
        zzZ(null, true);
    L11:
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzceo(this));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture r2, final int r3, final int r4) {
        zzcec r5 = this.zzm;
        if (r5 == null) goto L5;
        r5.zzc(r3, r4);
    L5:
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcen(this, r3, r4));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture r3) {
        this.zzd.zzf(this);
        zzcdj r0 = this.zzf;
        this.zza.zza(r3, r0);
    }

    @Override // android.view.View
    protected final void onWindowVisibilityChanged(final int r3) {
        com.google.android.gms.ads.internal.util.zze.zza("AdExoPlayerView3 window visibility changed to " + r3);
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcem(this, r3));
        super.onWindowVisibilityChanged(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzA(int r2) {
        zzcdv r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzN(r2);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzB(int r2) {
        zzcdv r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzR(r2);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzC(@Nullable String r4, @Nullable String[] r5, @Nullable Integer r6) {
        if (r4 != null) goto L4;
        return;
    L4:
        boolean r0 = true;
        if (r5 != null) goto L7;
        this.zzj = new String[]{r4};
    L8:
        String r7 = this.zzi;
        if (this.zze.zzl == false) goto L16;
        if (r7 == null) goto L16;
        if (r4.equals(r7) == true) goto L16;
        if (this.zzl != 4) goto L16;
    L17:
        this.zzi = r4;
        zzW(r0, r6);
        return;
    L16:
        r0 = false;
        goto L17
    L7:
        this.zzj = (String[]) Arrays.copyOf(r5, r5.length);
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzcdu
    public final void zzD(int r1, int r2) {
        this.zzq = r1;
        this.zzr = r2;
        zzaa();
    }

    final zzcdv zzE(@Nullable Integer r5) {
        zzced r1 = this.zze;
        zzcee r2 = this.zzc;
        zzcgq r0 = new zzcgq(r2.getContext(), r1, r2, r5);
        com.google.android.gms.ads.internal.util.client.zzm.zzi("ExoPlayerAdapter initialized.");
        return r0;
    }

    final String zzF() {
        zzcee r0 = this.zzc;
        return com.google.android.gms.ads.internal.zzu.zzp().zzc(r0.getContext(), r0.zzn().afmaVersion);
    }

    final /* synthetic */ void zzG(String r3) {
        zzcdj r0 = this.zzf;
        if (r0 == null) goto L6;
        r0.zzb("ExoPlayerAdapter error", r3);
        return;
    }

    final /* synthetic */ void zzH() {
        zzcdj r0 = this.zzf;
        if (r0 == null) goto L6;
        r0.zza();
        return;
    }

    final /* synthetic */ void zzI() {
        zzcdj r0 = this.zzf;
        if (r0 == null) goto L6;
        r0.zzf();
        return;
    }

    final /* synthetic */ void zzJ(boolean r2, long r3) {
        this.zzc.zzv(r2, r3);
    }

    final /* synthetic */ void zzK(String r3) {
        zzcdj r0 = this.zzf;
        if (r0 == null) goto L6;
        r0.zzc("ExoPlayerAdapter exception", r3);
        return;
    }

    final /* synthetic */ void zzL() {
        zzcdj r0 = this.zzf;
        if (r0 == null) goto L6;
        r0.zzg();
        return;
    }

    final /* synthetic */ void zzM() {
        zzcdj r0 = this.zzf;
        if (r0 == null) goto L6;
        r0.zzh();
        return;
    }

    final /* synthetic */ void zzN() {
        zzcdj r0 = this.zzf;
        if (r0 == null) goto L6;
        r0.zzi();
        return;
    }

    final /* synthetic */ void zzO(int r2, int r3) {
        zzcdj r0 = this.zzf;
        if (r0 == null) goto L6;
        r0.zzj(r2, r3);
        return;
    }

    final /* synthetic */ void zzP() {
        float r0 = this.zzb.zza();
        zzcdv r1 = this.zzh;
        if (r1 != null) goto L12;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Trying to set volume before player is initialized.");
        return;
    L12:
        r1.zzT(r0, false);     // Catch: IOException -> L7
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("", e);
    }

    final /* synthetic */ void zzQ(int r2) {
        zzcdj r0 = this.zzf;
        if (r0 == null) goto L6;
        r0.onWindowVisibilityChanged(r2);
        return;
    }

    final /* synthetic */ void zzR() {
        zzcdj r0 = this.zzf;
        if (r0 == null) goto L6;
        r0.zzd();
        return;
    }

    final /* synthetic */ void zzS() {
        zzcdj r0 = this.zzf;
        if (r0 == null) goto L6;
        r0.zze();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final int zza() {
        if (zzac() == true) goto L5;
        return 0;
    L5:
        return (int) this.zzh.zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final int zzb() {
        zzcdv r0 = this.zzh;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final int zzc() {
        if (zzac() == true) goto L5;
        return 0;
    L5:
        return (int) this.zzh.zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final int zzd() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final int zze() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final long zzf() {
        zzcdv r0 = this.zzh;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final long zzg() {
        zzcdv r0 = this.zzh;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.zzA();
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final long zzh() {
        zzcdv r0 = this.zzh;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.zzB();
    }

    @Override // com.google.android.gms.internal.ads.zzcdu
    public final void zzi(final boolean r3, final long r4) {
        if (this.zzc == null) goto L6;
        zzcci.zze.execute(new zzcep(this, r3, r4));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final String zzj() {
        if (true == this.zzn) goto L5;
        String r0 = "";
    L7:
        return "ExoPlayer/2".concat(r0);
    L5:
        r0 = " spherical";
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzcdu
    public final void zzk(String r3, Exception r4) {
        final String r5 = zzT(r3, r4);
        com.google.android.gms.ads.internal.util.client.zzm.zzj("ExoPlayerAdapter error: ".concat(r5));
        this.zzk = true;
        if (this.zze.zza == false) goto L5;
        zzX();
    L5:
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcet(this, r5));
        com.google.android.gms.ads.internal.zzu.zzo().zzv(r4, "AdExoPlayerView.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzcdu
    public final void zzl(String r3, Exception r4) {
        final String r5 = zzT("onLoadException", r4);
        com.google.android.gms.ads.internal.util.client.zzm.zzj("ExoPlayerAdapter exception: ".concat(r5));
        com.google.android.gms.ads.internal.zzu.zzo().zzv(r4, "AdExoPlayerView.onException");
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzceq(this, r5));
    }

    @Override // com.google.android.gms.internal.ads.zzcdu
    public final void zzm(int r2) {
        if (this.zzl == r2) goto L16;
        this.zzl = r2;
        if (r2 != 3) goto L7;
        zzV();
        return;
    L7:
        if (r2 == 4) goto L10;
        return;
    L10:
        if (this.zze.zza == false) goto L12;
        zzX();
    L12:
        this.zzd.zze();
        this.zzb.zzc();
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzceu(this));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk, com.google.android.gms.internal.ads.zzceh
    public final void zzn() {
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcel(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzo() {
        if (zzac() == true) goto L5;
        return;
    L5:
        if (this.zze.zza == false) goto L7;
        zzX();
    L7:
        this.zzh.zzO(false);
        this.zzd.zze();
        this.zzb.zzc();
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcer(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzp() {
        if (zzac() == true) goto L5;
        this.zzp = true;
        return;
    L5:
        if (this.zze.zza == false) goto L7;
        zzU();
    L7:
        this.zzh.zzO(true);
        this.zzd.zzc();
        this.zzb.zzb();
        this.zza.zzb();
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcek(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzq(int r4) {
        if (zzac() == false) goto L6;
        this.zzh.zzI(r4);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzr(zzcdj r1) {
        this.zzf = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzs(@Nullable String r2) {
        if (r2 == null) goto L5;
        zzC(r2, null, null);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzt() {
        if (zzad() == false) goto L5;
        this.zzh.zzU();
        zzY();
    L5:
        this.zzd.zze();
        this.zzb.zzc();
        this.zzd.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzu(float r2, float r3) {
        zzcec r0 = this.zzm;
        if (r0 == null) goto L6;
        r0.zzf(r2, r3);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdu
    public final void zzv() {
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcej(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    @Nullable
    public final Integer zzw() {
        zzcdv r0 = this.zzh;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzx(int r2) {
        zzcdv r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzJ(r2);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzy(int r2) {
        zzcdv r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzK(r2);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzz(int r2) {
        zzcdv r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzM(r2);
        return;
    }
}
