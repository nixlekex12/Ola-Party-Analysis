package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzsf extends zztv implements zzlp {
    private final Context zzb;
    private final zzqn zzc;
    private final zzqv zzd;
    private int zze;
    private boolean zzf;
    private boolean zzg;

    @Nullable
    private zzan zzh;

    @Nullable
    private zzan zzi;
    private long zzj;
    private boolean zzk;
    private boolean zzl;

    @Nullable
    private zzmm zzm;
    private boolean zzn;

    public zzsf(Context r7, zztl r8, zztx r9, boolean r10, @Nullable Handler r11, @Nullable zzqo r12, zzqv r13) {
        super(1, r8, r9, false, 44100.0f);
        this.zzb = r7.getApplicationContext();
        this.zzd = r13;
        this.zzc = new zzqn(r11, r12);
        r13.zzq(new zzse(this, null));
    }

    private final int zzaM(zztp r2, zzan r3) {
        if ("OMX.google.raw.decoder".equals(r2.zza) == false) goto L13;
        int r4 = zzgd.zza;
        if (r4 >= 24) goto L13;
        if (r4 == 23) goto L9;
        return -1;
    L9:
        if (zzgd.zzN(this.zzb) == true) goto L13;
        return -1;
    L13:
        return r3.zzo;
    }

    private static List zzaN(zztx r0, zzan r1, boolean r2, zzqv r3) throws zzud {
        if (r1.zzn != null) goto L7;
        return zzgbc.zzm();
    L7:
        if (r3.zzA(r1) == false) goto L13;
        zztp r4 = zzuj.zzb();
        if (r4 == null) goto L13;
        return zzgbc.zzn(r4);
    L13:
        return zzuj.zzf(r0, r1, false, false);
    }

    private final void zzaO() {
        long r0 = this.zzd.zzb(zzW());
        if (r0 != Long.MIN_VALUE) goto L5;
        return;
    L5:
        if (this.zzk == true) goto L8;
        r0 = Math.max(this.zzj, r0);
    L8:
        this.zzj = r0;
        this.zzk = false;
    }

    static /* bridge */ /* synthetic */ zzmm zzad(zzsf r0) {
        return r0.zzm;
    }

    static /* bridge */ /* synthetic */ zzqn zzae(zzsf r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ void zzah(zzsf r0, boolean r1) {
        r0.zzn = true;
    }

    static /* synthetic */ void zzai(zzsf r0) {
        r0.zzB();
    }

    @Override // com.google.android.gms.internal.ads.zziw
    protected final void zzA() {
        this.zzd.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zziw
    protected final void zzC() {
        this.zzn = false;
        super.zzC();     // Catch: Throwable -> L8
        if (this.zzl == false) goto L16;
        this.zzl = false;
        this.zzd.zzl();
        return;
    L16:
        return;
    L8:
        th = move-exception;
        if (this.zzl == false) goto L13;
        this.zzl = false;
        this.zzd.zzl();
    L13:
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zziw
    protected final void zzD() {
        this.zzd.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zziw
    protected final void zzE() {
        zzaO();
        this.zzd.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzmn, com.google.android.gms.internal.ads.zzmp
    public final String zzU() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zzmn
    public final boolean zzW() {
        if (super.zzW() == true) goto L5;
        return false;
    L5:
        if (this.zzd.zzz() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zzmn
    public final boolean zzX() {
        if (this.zzd.zzy() == false) goto L5;
        return true;
    L5:
        if (super.zzX() == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final float zzZ(float r4, zzan r5, zzan[] r6) {
        int r0 = 0;
        int r1 = -1;
    L4:
        if (r0 >= r6.length) goto L9;
        int r2 = r6[r0].zzB;
        if (r2 == (-1)) goto L8;
        r1 = Math.max(r1, r2);
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        if (r1 != (-1)) goto L13;
        return -1.0f;
    L13:
        return r1 * r4;
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final long zza() {
        if (zzcU() != 2) goto L6;
        zzaO();
    L6:
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final int zzaa(zztx r10, zzan r11) throws zzud {
        boolean r0 = zzcg.zzg(r11.zzn);
        int r1 = TJ.FLAG_FORCESSE3;
        if (r0 == true) goto L5;
        return TJ.FLAG_FORCESSE3;
    L5:
        int r2 = zzgd.zza;
        int r3 = r11.zzH;
        boolean r4 = zztv.zzaL(r11);
        int r5 = 1;
        if (r4 == false) goto L25;
        if (r3 != 0) goto L9;
    L10:
        zzqa r6 = this.zzd.zzd(r11);
        if (r6.zzb == true) goto L14;
        int r7 = 0;
    L21:
        if (this.zzd.zzA(r11) == false) goto L27;
        return r7 | 172;
    L27:
        if ("audio/raw".equals(r11.zzn) == false) goto L32;
        if (this.zzd.zzA(r11) == true) goto L32;
    L40:
        return r5 | TJ.FLAG_FORCESSE3;
    L32:
        if (this.zzd.zzA(zzgd.zzz(2, r11.zzA, r11.zzB)) == false) goto L40;
        List r12 = zzaN(r10, r11, false, this.zzd);
        if (r12.isEmpty() == true) goto L40;
        if (r4 == true) goto L41;
        r5 = 2;
        goto L40
    L41:
        zztp r8 = (zztp) r12.get(0);
        boolean r9 = r8.zze(r11);
        if (r9 == true) goto L50;
        int r13 = 1;
    L45:
        if (r13 >= r12.size()) goto L50;
        zztp r14 = (zztp) r12.get(r13);
        if (r14.zze(r11) == true) goto L48;
        r13 = r13 + 1;
        goto L45
    L48:
        r8 = r14;
        boolean r15 = false;
        r9 = true;
    L51:
        if (true == r9) goto L53;
        int r16 = 3;
    L54:
        int r17 = 8;
        if (r9 == false) goto L60;
        if (r8.zzf(r11) == false) goto L60;
        r17 = 16;
    L60:
        if (true == r8.zzg) goto L62;
        int r18 = 0;
    L63:
        if (true == r15) goto L66;
        r1 = 0;
    L66:
        return ((((r16 | r17) | 32) | r18) | r1) | r7;
    L62:
        r18 = 64;
        goto L63
    L53:
        r16 = 4;
    L50:
        r15 = true;
        goto L51
    L14:
        if (true == r6.zzc) goto L16;
        r7 = 512;
    L18:
        if (r6.zzd == false) goto L21;
        r7 = r7 | 2048;
        goto L21
    L16:
        r7 = 1536;
        goto L18
    L9:
        if (zzuj.zzb() != null) goto L10;
    L25:
        r7 = 0;
        goto L27
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final zziy zzab(zztp r9, zzan r10, zzan r11) {
        zziy r0 = r9.zzb(r10, r11);
        int r1 = r0.zze;
        if (zzaJ(r11) == false) goto L6;
        r1 = r1 | 32768;
    L6:
        if (zzaM(r9, r11) <= this.zze) goto L8;
        r1 = r1 | 64;
    L8:
        String r3 = r9.zza;
        if (r1 == 0) goto L11;
        int r7 = r1;
        int r6 = 0;
    L13:
        return new zziy(r3, r10, r11, r6, r7);
    L11:
        r6 = r0.zzd;
        r7 = 0;
        goto L13
    }

    @Override // com.google.android.gms.internal.ads.zztv
    @Nullable
    protected final zziy zzac(zzlj r3) throws zzjh {
        zzan r0 = r3.zza;
        r0.getClass();
        this.zzh = r0;
        zziy r4 = super.zzac(r3);
        this.zzc.zzi(r0, r4);
        return r4;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final zztk zzaf(zztp r8, zzan r9, @Nullable MediaCrypto r10, float r11) {
        zzan[] r12 = zzT();
        int r0 = r12.length;
        int r1 = zzaM(r8, r9);
        if (r0 == 1) goto L11;
        int r4 = 0;
    L6:
        if (r4 >= r0) goto L11;
        zzan r5 = r12[r4];
        if (r8.zzb(r9, r5).zzd == 0) goto L10;
        r1 = Math.max(r1, zzaM(r8, r5));
    L10:
        r4 = r4 + 1;
    L11:
        this.zze = r1;
        String r13 = r8.zza;
        int r2 = zzgd.zza;
        if (r2 < 24) goto L14;
    L24:
        boolean r14 = false;
    L25:
        this.zzf = r14;
        String r15 = r8.zza;
        if (r15.equals("OMX.google.opus.decoder") == false) goto L28;
    L35:
        boolean r16 = true;
    L36:
        this.zzg = r16;
        String r17 = r8.zzc;
        int r6 = this.zze;
        MediaFormat r7 = new MediaFormat();
        r7.setString("mime", r17);
        r7.setInteger("channel-count", r9.zzA);
        r7.setInteger("sample-rate", r9.zzB);
        zzfn.zzb(r7, r9.zzp);
        zzfn.zza(r7, "max-input-size", r6);
        if (r2 < 23) goto L47;
        r7.setInteger(RemoteMessageConst.Notification.PRIORITY, 0);
        if (r11 == (-1.0f)) goto L47;
        if (r2 != 23) goto L45;
        String r18 = zzgd.zzd;
        if ("ZTE B2017G".equals(r18) == true) goto L47;
        if ("AXON 7 mini".equals(r18) == true) goto L47;
    L45:
        r7.setFloat("operating-rate", r11);
    L47:
        if (r2 <= 28) goto L49;
    L51:
        if (r2 < 24) goto L56;
        if (this.zzd.zza(zzgd.zzz(4, r9.zzA, r9.zzB)) != 2) goto L56;
        r7.setInteger("pcm-encoding", 4);
    L56:
        if (r2 < 32) goto L59;
        r7.setInteger("max-output-channel-count", 99);
    L59:
        if ("audio/raw".equals(r8.zzb) == true) goto L61;
    L63:
        zzan r19 = null;
    L64:
        this.zzi = r19;
        return zztk.zza(r8, r7, r9, null);
    L61:
        if ("audio/raw".equals(r9.zzn) == true) goto L63;
        r19 = r9;
        goto L64
    L49:
        if ("audio/ac4".equals(r9.zzn) == false) goto L51;
        r7.setInteger("ac4-is-sync", 1);
        goto L51
    L28:
        if (r15.equals("c2.android.opus.decoder") == true) goto L35;
        if (r15.equals("OMX.google.vorbis.decoder") == true) goto L35;
        if (r15.equals("c2.android.vorbis.decoder") == true) goto L35;
        r16 = false;
        goto L36
    L14:
        if ("OMX.SEC.aac.dec".equals(r13) == false) goto L24;
        if ("samsung".equals(zzgd.zzc) == false) goto L24;
        String r110 = zzgd.zzb;
        if (r110.startsWith("zeroflte") == false) goto L20;
    L23:
        r14 = true;
        goto L25
    L20:
        if (r110.startsWith("herolte") == true) goto L23;
        if (r110.startsWith("heroqlte") == false) goto L24;
        goto L23
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final List zzag(zztx r2, zzan r3, boolean r4) throws zzud {
        return zzuj.zzg(zzaN(r2, r3, false, this.zzd), r3);
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final void zzaj(zzin r6) {
        if (zzgd.zza < 29) goto L14;
        zzan r0 = r6.zza;
        if (r0 != null) goto L7;
        return;
    L7:
        if (Objects.equals(r0.zzn, "audio/opus") == true) goto L9;
        return;
    L9:
        if (zzaI() == false) goto L17;
        ByteBuffer r1 = r6.zzf;
        r1.getClass();
        zzan r7 = r6.zza;
        r7.getClass();
        if (r1.remaining() != 8) goto L18;
        int r8 = r7.zzD;
        long r2 = r1.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000;
        this.zzd.zzr(r8, (int) (r2 / 1000000000));
        return;
    L18:
        return;
    L17:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final void zzak(Exception r3) {
        zzfk.zzd("MediaCodecAudioRenderer", "Audio codec error", r3);
        this.zzc.zza(r3);
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final void zzal(String r7, zztk r8, long r9, long r11) {
        this.zzc.zze(r7, r9, r11);
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final void zzam(String r2) {
        this.zzc.zzf(r2);
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final void zzan(zzan r6, @Nullable MediaFormat r7) throws zzjh {
        zzan r0 = this.zzi;
        int[] r2 = null;
        if (r0 == null) goto L6;
        r6 = r0;
    L63:
        int r8 = zzgd.zza;     // Catch: zzqq -> L60
        if (r8 >= 29) goto L52;
    L58:
        this.zzd.zze(r6, 0, r2);     // Catch: zzqq -> L60
        return;
    L52:
        if (zzaI() == false) goto L54;
        zzm();     // Catch: zzqq -> L60
    L54:
        if (r8 < 29) goto L56;
        boolean r9 = true;
    L57:
        zzeq.zzf(r9);     // Catch: zzqq -> L60
        goto L58
    L56:
        r9 = false;
    L60:
        e = move-exception;
        throw zzi(e, e.zza, false, 5001);
    L6:
        if (zzaw() == null) goto L63;
        r7.getClass();
        if ("audio/raw".equals(r6.zzn) == false) goto L12;
        int r1 = r6.zzC;
    L20:
        zzal r4 = new zzal();
        r4.zzX("audio/raw");
        r4.zzR(r1);
        r4.zzF(r6.zzD);
        r4.zzG(r6.zzE);
        r4.zzQ(r6.zzl);
        r4.zzK(r6.zzb);
        r4.zzM(r6.zzc);
        r4.zzN(r6.zzd);
        r4.zzO(r6.zze);
        r4.zzZ(r6.zzf);
        r4.zzV(r6.zzg);
        r4.zzy(r7.getInteger("channel-count"));
        r4.zzY(r7.getInteger("sample-rate"));
        zzan r10 = r4.zzad();
        if (this.zzf == false) goto L31;
        if (r10.zzA != 6) goto L31;
        int r3 = r6.zzA;
        if (r3 >= 6) goto L31;
        r2 = new int[r3];
        int r5 = 0;
    L28:
        if (r5 >= r6.zzA) goto L48;
        r2[r5] = r5;
        r5 = r5 + 1;
    L48:
        r6 = r10;
    L31:
        if (this.zzg == false) goto L48;
        int r11 = r10.zzA;
        if (r11 != 3) goto L35;
        int[] r12 = {0, 2, 1};
    L47:
        r2 = r12;
        goto L48
    L35:
        if (r11 == 5) goto L45;
        if (r11 != 6) goto L38;
        r12 = new int[]{0, 2, 1, 5, 3, 4};
        goto L47
    L38:
        if (r11 != 7) goto L40;
        r12 = new int[]{0, 2, 1, 6, 5, 3, 4};
        goto L47
    L40:
        if (r11 != 8) goto L48;
        r12 = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
        goto L47
    L45:
        r12 = new int[]{0, 2, 1, 3, 4};
        goto L47
    L12:
        if (zzgd.zza < 24) goto L17;
        if (r7.containsKey("pcm-encoding") == false) goto L17;
        r1 = r7.getInteger("pcm-encoding");
    L17:
        if (r7.containsKey("v-bits-per-sample") == false) goto L19;
        r1 = zzgd.zzl(r7.getInteger("v-bits-per-sample"));
        goto L20
    L19:
        r1 = 2;
        goto L20
    }

    @CallSuper
    protected final void zzao() {
        this.zzk = true;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final void zzap() {
        this.zzd.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final void zzaq() throws zzjh {
        this.zzd.zzj();     // Catch: zzqu -> L4
        return;
    L4:
        e = move-exception;
        if (true == zzaI()) goto L8;
        int r1 = 5002;
    L10:
        throw zzi(e, e.zzc, e.zzb, r1);
    L8:
        r1 = 5003;
        goto L10
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final boolean zzar(long r1, long r3, @Nullable zztm r5, @Nullable ByteBuffer r6, int r7, int r8, int r9, long r10, boolean r12, boolean r13, zzan r14) throws zzjh {
        r6.getClass();
        if (this.zzi != null) goto L5;
    L8:
        if (r12 == false) goto L33;
        if (r5 == null) goto L11;
        r5.zzn(r7, false);
    L11:
        this.zza.zzf += r9;
        this.zzd.zzg();
        return true;
    L33:
        if (this.zzd.zzx(r6, r10, r9) == false) goto L19;
        if (r5 == null) goto L17;
        r5.zzn(r7, false);
    L17:
        this.zza.zze += r9;
        return true;
    L19:
        return false;
    L27:
        e = move-exception;
        zzan r2 = this.zzh;
        if (zzaI() == false) goto L32;
        zzm();
    L32:
        throw zzi(e, r2, e.zzb, 5001);
    L20:
        e = move-exception;
        if (zzaI() == false) goto L26;
        zzm();
    L26:
        throw zzi(e, r14, e.zzb, 5002);
    L5:
        if ((r8 & 2) == 0) goto L8;
        r5.getClass();
        r5.zzn(r7, false);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zztv
    protected final boolean zzas(zzan r2) {
        zzm();
        return this.zzd.zzA(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final zzcl zzc() {
        return this.zzd.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final void zzg(zzcl r2) {
        this.zzd.zzs(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzlp
    public final boolean zzj() {
        boolean r0 = this.zzn;
        this.zzn = false;
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zziw, com.google.android.gms.internal.ads.zzmn
    @Nullable
    public final zzlp zzk() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zziw, com.google.android.gms.internal.ads.zzmi
    public final void zzt(int r2, @Nullable Object r3) throws zzjh {
        if (r2 != 2) goto L5;
        zzqv r4 = this.zzd;
        r3.getClass();
        r4.zzw(((Float) r3).floatValue());
        return;
    L5:
        if (r2 != 3) goto L7;
        zzk r5 = (zzk) r3;
        zzqv r6 = this.zzd;
        r5.getClass();
        r6.zzm(r5);
        return;
    L7:
        if (r2 == 6) goto L20;
        switch(r2) {
            case 9: goto L18;
            case 10: goto L16;
            case 11: goto L14;
            case 12: goto L11;
            default: goto L27;
        };
    L14:
        this.zzm = (zzmm) r3;
        return;
    L16:
        zzqv r7 = this.zzd;
        r3.getClass();
        r7.zzn(((Integer) r3).intValue());
        return;
    L18:
        zzqv r8 = this.zzd;
        r3.getClass();
        r8.zzv(((Boolean) r3).booleanValue());
        return;
    L27:
        return;
    L11:
        if (zzgd.zza < 23) goto L26;
        zzsc.zza(this.zzd, r3);
        return;
    L26:
        return;
    L20:
        zzl r9 = (zzl) r3;
        zzqv r10 = this.zzd;
        r9.getClass();
        r10.zzo(r9);
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zziw
    protected final void zzw() {
        this.zzl = true;
        this.zzh = null;
        this.zzd.zzf();     // Catch: Throwable -> L9
        super.zzw();     // Catch: Throwable -> L7
        this.zzc.zzg(this.zza);
        return;
    L7:
        th = move-exception;
        this.zzc.zzg(this.zza);
        throw th;
    L9:
        th = move-exception;
        super.zzw();     // Catch: Throwable -> L7
        this.zzc.zzg(this.zza);
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zziw
    protected final void zzx(boolean r1, boolean r2) throws zzjh {
        super.zzx(r1, r2);
        this.zzc.zzh(this.zza);
        zzm();
        this.zzd.zzt(zzn());
        this.zzd.zzp(zzh());
    }

    @Override // com.google.android.gms.internal.ads.zztv, com.google.android.gms.internal.ads.zziw
    protected final void zzz(long r1, boolean r3) throws zzjh {
        super.zzz(r1, r3);
        this.zzd.zzf();
        this.zzj = r1;
        this.zzn = false;
        this.zzk = true;
    }
}
