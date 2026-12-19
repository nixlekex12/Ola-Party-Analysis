package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.adapter.internal.CommonCode;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcgq extends zzcdv implements zzie, zzna {
    public static final /* synthetic */ int zza = 0;
    private final Context zzb;
    private final zzcgb zzc;
    private final zzze zzd;
    private final zzced zze;
    private final WeakReference zzf;
    private final zzwu zzg;

    @Nullable
    private zzjr zzh;
    private ByteBuffer zzi;
    private boolean zzj;
    private zzcdu zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private final String zzo;
    private final int zzp;
    private final Object zzq;

    @Nullable
    private Integer zzr;
    private final ArrayList zzs;

    @Nullable
    private volatile zzcgd zzt;
    private final Set zzu;

    public zzcgq(Context r4, zzced r5, zzcee r6, @Nullable Integer r7) {
        this.zzq = new Object();
        this.zzu = new HashSet();
        this.zzb = r4;
        this.zze = r5;
        this.zzr = r7;
        this.zzf = new WeakReference(r6);
        zzcgb r8 = new zzcgb();
        this.zzc = r8;
        zzze r0 = new zzze(r4);
        this.zzd = r0;
        if (com.google.android.gms.ads.internal.util.zze.zzc() == false) goto L5;
        com.google.android.gms.ads.internal.util.zze.zza("SimpleExoPlayerAdapter initialize ".concat(toString()));
    L5:
        zzcdv.zzD().incrementAndGet();
        zzms r1 = new zzms(r4, new zzcgn(this));
        r1.zzb(r0);
        r1.zza(r8);
        zzmt r9 = r1.zzc();
        this.zzh = r9;
        r9.zzz(this);
        final boolean r10 = false;
        this.zzl = 0;
        this.zzn = 0;
        this.zzm = 0;
        this.zzs = new ArrayList();
        String r2 = null;
        this.zzt = null;
        if (r6 == null) goto L8;
        r2 = r6.zzr();
    L8:
        this.zzo = (String) zzfyb.zzd(r2).zzb("");
        if (r6 == null) goto L11;
        int r3 = r6.zzf();
    L12:
        this.zzp = r3;
        final String r11 = com.google.android.gms.ads.internal.zzu.zzp().zzc(r4, r6.zzn().afmaVersion);
        if (this.zzj == true) goto L15;
    L17:
        zzbeg r12 = zzbep.zzbZ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r12)).booleanValue() == false) goto L22;
        zzbeg r13 = zzbep.zzbR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r13)).booleanValue() == false) goto L22;
    L23:
        r10 = true;
    L25:
        if (r5.zzm == false) goto L28;
        final zzha r14 = new zzcgh(this, r11, r10);
    L32:
        if (r5.zzj == false) goto L34;
        final zzha r15 = new zzcgk(this, r14);
    L35:
        ByteBuffer r16 = this.zzi;
        if (r16 != null) goto L38;
    L40:
        zzbeg r17 = zzbep.zzo;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r17)).booleanValue() == false) goto L43;
        zzaea r18 = new zzcgp();
    L44:
        this.zzg = new zzwu(r15, new zzwt(r18));
        return;
    L43:
        r18 = new zzcgg();
        goto L44
    L38:
        if (r16.limit() <= 0) goto L40;
        final byte[] r19 = new byte[this.zzi.limit()];
        this.zzi.get(r19);
        r15 = new zzcgl(r15, r19);
        goto L40
    L34:
        r15 = r14;
        goto L35
    L28:
        if (r5.zzi <= 0) goto L30;
        r14 = new zzcgi(this, r11, r10);
        goto L32
    L30:
        r14 = new zzcgj(this, r11, r10);
    L22:
        if (r5.zzj == true) goto L25;
    L15:
        if (this.zzi.limit() <= 0) goto L17;
        final byte[] r20 = new byte[this.zzi.limit()];
        this.zzi.get(r20);
        r15 = new zzcgf(r20);
        goto L40
    L11:
        r3 = 0;
        goto L12
    }

    private final boolean zzad() {
        if (this.zzt != null) goto L5;
        return false;
    L5:
        if (this.zzt.zzq() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final void finalize() {
        zzcdv.zzD().decrementAndGet();
        if (com.google.android.gms.ads.internal.util.zze.zzc() == false) goto L6;
        com.google.android.gms.ads.internal.util.zze.zza("SimpleExoPlayerAdapter finalize ".concat(toString()));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final long zzA() {
        if (zzad() == false) goto L5;
        return 0;
    L5:
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final long zzB() {
        if (zzad() == true) goto L33;
        Object r0 = this.zzq;
        monitor-enter(r0);
    L35:
    L29:
        th = move-exception;
        throw th;
    L7:
        if (this.zzs.isEmpty() == true) goto L26;
        long r1 = this.zzn;     // Catch: Throwable -> L29
        Map r3 = ((zzhz) this.zzs.remove(0)).zze();     // Catch: Throwable -> L29
        long r5 = 0;
        if (r3 == null) goto L25;
        Iterator r4 = r3.entrySet().iterator();     // Catch: Throwable -> L29
    L12:
        if (r4.hasNext() == false) goto L25;
        Map.Entry r7 = (Map.Entry) r4.next();     // Catch: Throwable -> L29
        if (r7 == null) goto L12;
        if (r7.getKey() == null) goto L12;
        if (zzfxm.zzc("content-length", (CharSequence) r7.getKey()) == false) goto L12;
        if (r7.getValue() == null) goto L12;
        if (((List) r7.getValue()).get(0) == null) goto L12;
        r5 = Long.parseLong((String) ((List) r7.getValue()).get(0));     // Catch: NumberFormatException -> L34 Throwable -> L29
    L25:
        this.zzn = r1 + r5;     // Catch: Throwable -> L29
        goto L35
    L26:
        monitor-exit(r0);     // Catch: Throwable -> L29
        return this.zzn;
    L33:
        return this.zzt.zzl();
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    @Nullable
    public final Integer zzC() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzF(Uri[] r3, String r4) {
        zzG(r3, r4, ByteBuffer.allocate(0), false);
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzG(Uri[] r2, String r3, ByteBuffer r4, boolean r5) {
        if (this.zzh == null) goto L15;
        this.zzi = r4;
        this.zzj = r5;
        int r6 = r2.length;
        if (r6 != 1) goto L7;
        zzvq r7 = zzaa(r2[0]);
    L12:
        this.zzh.zzB(r7);
        this.zzh.zzp();
        zzcdv.zzE().incrementAndGet();
        return;
    L7:
        zzvq[] r8 = new zzvq[r6];
        int r9 = 0;
    L9:
        if (r9 >= r2.length) goto L11;
        r8[r9] = zzaa(r2[r9]);
        r9 = r9 + 1;
        goto L9
    L11:
        r7 = new zzwf(false, false, new zzuz(), r8);
        goto L12
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzH() {
        zzjr r0 = this.zzh;
        if (r0 == null) goto L6;
        r0.zzA(this);
        this.zzh.zzq();
        this.zzh = null;
        zzcdv.zzE().decrementAndGet();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzI(long r8) {
        zzm r1 = (zzm) this.zzh;
        r1.zza(r1.zzd(), r8, 5, false);
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzJ(int r2) {
        this.zzc.zzk(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzK(int r2) {
        this.zzc.zzl(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzL(zzcdu r1) {
        this.zzk = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzM(int r2) {
        this.zzc.zzm(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzN(int r2) {
        this.zzc.zzn(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzO(boolean r2) {
        this.zzh.zzr(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzP(@Nullable Integer r1) {
        this.zzr = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzQ(boolean r5) {
        if (this.zzh == null) goto L8;
        int r0 = 0;
    L5:
        this.zzh.zzy();
        if (r0 >= 2) goto L10;
        zzze r1 = this.zzd;
        zzyq r2 = r1.zzf().zzc();
        r2.zzp(r0, !r5);
        r1.zzl(r2);
        r0 = r0 + 1;
        goto L5
    L10:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzR(int r3) {
        Iterator r0 = this.zzu.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        zzcga r1 = (zzcga) ((WeakReference) r0.next()).get();
        if (r1 == null) goto L4;
        r1.zzm(r3);
        goto L4
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzS(Surface r1, boolean r2) {
        zzjr r3 = this.zzh;
        if (r3 == null) goto L6;
        r3.zzs(r1);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzT(float r1, boolean r2) {
        zzjr r3 = this.zzh;
        if (r3 == null) goto L6;
        r3.zzt(r1);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final void zzU() {
        this.zzh.zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final boolean zzV() {
        if (this.zzh == null) goto L6;
        return true;
    L6:
        return false;
    }

    final /* synthetic */ zzhb zzW(String r11, boolean r12) {
        if (true == r12) goto L5;
        zzcgq r2 = null;
    L6:
        zzced r13 = this.zze;
        return new zzcgt(r11, r2, r13.zzd, r13.zzf, r13.zzn, r13.zzo);
    L5:
        r2 = this;
        goto L6
    }

    final /* synthetic */ zzhb zzX(String r8, boolean r9) {
        if (true == r9) goto L5;
        zzcgq r2 = null;
    L6:
        zzced r10 = this.zze;
        zzcga r6 = new zzcga(r8, r2, r10.zzd, r10.zzf, r10.zzi);
        this.zzu.add(new WeakReference(r6));
        return r6;
    L5:
        r2 = this;
        goto L6
    }

    final /* synthetic */ zzhb zzY(String r2, boolean r3) {
        zzhk r0 = new zzhk();
        r0.zzf(r2);
        if (true == r3) goto L5;
        zzcgq r4 = null;
    L6:
        r0.zze(r4);
        r0.zzc(this.zze.zzd);
        r0.zzd(this.zze.zzf);
        r0.zzb(true);
        return r0.zzg();
    L5:
        r4 = this;
        goto L6
    }

    final /* synthetic */ zzhb zzZ(zzha r9) {
        zzhb r2 = r9.zza();
        zzcgo r6 = new zzcgo(this);
        String r3 = this.zzo;
        int r4 = this.zzp;
        return new zzcgd(this.zzb, r2, r3, r4, this, r6);
    }

    @Override // com.google.android.gms.internal.ads.zzie
    public final void zza(zzhb r1, zzhh r2, boolean r3, int r4) {
        this.zzl += r4;
    }

    @VisibleForTesting
    final zzvq zzaa(Uri r3) {
        zzaw r0 = new zzaw();
        r0.zzb(r3);
        zzbu r4 = r0.zzc();
        zzwu r1 = this.zzg;
        r1.zza(this.zze.zzg);
        return r1.zzb(r4);
    }

    final /* synthetic */ void zzab(boolean r2, long r3) {
        zzcdu r0 = this.zzk;
        if (r0 == null) goto L6;
        r0.zzi(r2, r3);
        return;
    }

    final /* synthetic */ zzmn[] zzac(Handler r22, zzaci r23, zzqo r24, zzxu r25, zzun r26) {
        zztx r13 = zztx.zza;
        Context r2 = this.zzb;
        zzsf r9 = new zzsf(r2, new zztj(r2), r13, false, r22, r24, new zzrl(r2).zzd());
        Context r11 = this.zzb;
        return new zzmn[]{r9, new zzabj(r11, new zztj(r11), r13, 0, false, r22, r23, -1, 30.0f)};
    }

    @Override // com.google.android.gms.internal.ads.zzie
    public final void zzb(zzhb r1, zzhh r2, boolean r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzie
    public final void zzc(zzhb r1, zzhh r2, boolean r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzie
    public final void zzd(zzhb r2, zzhh r3, boolean r4) {
        if ((r2 instanceof zzhz) == false) goto L13;
        Object r5 = this.zzq;
        monitor-enter(r5);
        this.zzs.add((zzhz) r2);     // Catch: Throwable -> L9
        monitor-exit(r5);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L13:
        if ((r2 instanceof zzcgd) == false) goto L23;
        this.zzt = (zzcgd) r2;
        final zzcee r6 = (zzcee) this.zzf.get();
        zzbeg r7 = zzbep.zzbR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L24;
        if (r6 != null) goto L18;
        return;
    L18:
        if (this.zzt.zzn() == false) goto L26;
        final HashMap r8 = new HashMap();
        r8.put("gcacheHit", String.valueOf(this.zzt.zzp()));
        r8.put("gcacheDownloaded", String.valueOf(this.zzt.zzo()));
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcgm(r6, r8));
        return;
    L26:
        return;
    L24:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zze(zzmy r3, zzan r4, @Nullable zziy r5) {
        zzcee r6 = (zzcee) this.zzf.get();
        zzbeg r7 = zzbep.zzbR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L16;
        if (r6 == null) goto L17;
        HashMap r8 = new HashMap();
        String r0 = r4.zzm;
        if (r0 == null) goto L8;
        r8.put("audioMime", r0);
    L8:
        String r1 = r4.zzn;
        if (r1 == null) goto L11;
        r8.put("audioSampleMime", r1);
    L11:
        String r9 = r4.zzk;
        if (r9 == null) goto L14;
        r8.put("audioCodec", r9);
    L14:
        r6.zzd("onMetadataEvent", r8);
        return;
    L17:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void zzf(zzmy r1, int r2, long r3, long r5) {
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void zzg(zzmy r1, zzvk r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzh(zzmy r1, int r2, long r3) {
        this.zzm += r2;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void zzi(zzct r1, zzmz r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzj(zzmy r1, zzvf r2, zzvk r3, IOException r4, boolean r5) {
        zzcdu r6 = this.zzk;
        if (r6 != null) goto L5;
        return;
    L5:
        if (this.zze.zzk == false) goto L8;
        r6.zzl("onLoadException", r4);
        return;
    L8:
        r6.zzk("onLoadError", r4);
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzk(zzmy r1, int r2) {
        zzcdu r3 = this.zzk;
        if (r3 == null) goto L6;
        r3.zzm(r2);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzl(zzmy r2, zzcj r3) {
        zzcdu r4 = this.zzk;
        if (r4 == null) goto L6;
        r4.zzk("onPlayerError", r3);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void zzm(zzmy r1, zzcs r2, zzcs r3, int r4) {
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzn(zzmy r1, Object r2, long r3) {
        zzcdu r4 = this.zzk;
        if (r4 == null) goto L6;
        r4.zzv();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void zzo(zzmy r1, zzix r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzp(zzmy r4, zzan r5, @Nullable zziy r6) {
        zzcee r7 = (zzcee) this.zzf.get();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbR)).booleanValue() == false) goto L16;
        if (r7 == null) goto L17;
        HashMap r8 = new HashMap();
        r8.put("frameRate", String.valueOf(r5.zzu));
        r8.put("bitRate", String.valueOf(r5.zzj));
        r8.put(CommonCode.MapKey.HAS_RESOLUTION, r5.zzs + "x" + r5.zzt);
        String r0 = r5.zzm;
        if (r0 == null) goto L8;
        r8.put("videoMime", r0);
    L8:
        String r1 = r5.zzn;
        if (r1 == null) goto L11;
        r8.put("videoSampleMime", r1);
    L11:
        String r9 = r5.zzk;
        if (r9 == null) goto L14;
        r8.put("videoCodec", r9);
    L14:
        r7.zzd("onMetadataEvent", r8);
        return;
    L17:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzq(zzmy r2, zzdv r3) {
        zzcdu r4 = this.zzk;
        if (r4 == null) goto L6;
        r4.zzD(r3.zzc, r3.zzd);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final int zzr() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final int zzt() {
        return this.zzh.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final long zzv() {
        return this.zzh.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final long zzw() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final long zzx() {
        if (zzad() == true) goto L6;
        return 0;
    L6:
        if (this.zzt.zzp() == true) goto L8;
        return 0;
    L8:
        return Math.min(this.zzl, this.zzt.zzk());
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final long zzy() {
        return this.zzh.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzcdv
    public final long zzz() {
        return this.zzh.zzl();
    }
}
