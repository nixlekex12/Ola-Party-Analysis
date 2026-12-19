package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import androidx.annotation.Nullable;
import com.huawei.hms.adapter.internal.CommonCode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcdi extends zzcdk implements TextureView.SurfaceTextureListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener {
    private static final Map zzc = null;
    private final zzcee zzd;
    private final zzcef zze;
    private final boolean zzf;
    private int zzg;
    private int zzh;
    private MediaPlayer zzi;
    private Uri zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private zzcec zzn;
    private final boolean zzo;
    private int zzp;
    private zzcdj zzq;
    private boolean zzr;
    private Integer zzs;

    static {
        HashMap r0 = new HashMap();
        zzc = r0;
        r0.put(-1004, "MEDIA_ERROR_IO");
        r0.put(-1007, "MEDIA_ERROR_MALFORMED");
        r0.put(-1010, "MEDIA_ERROR_UNSUPPORTED");
        r0.put(-110, "MEDIA_ERROR_TIMED_OUT");
        r0.put(3, "MEDIA_INFO_VIDEO_RENDERING_START");
        r0.put(100, "MEDIA_ERROR_SERVER_DIED");
        r0.put(1, "MEDIA_ERROR_UNKNOWN");
        r0.put(1, "MEDIA_INFO_UNKNOWN");
        r0.put(700, "MEDIA_INFO_VIDEO_TRACK_LAGGING");
        r0.put(701, "MEDIA_INFO_BUFFERING_START");
        r0.put(702, "MEDIA_INFO_BUFFERING_END");
        r0.put(800, "MEDIA_INFO_BAD_INTERLEAVING");
        r0.put(801, "MEDIA_INFO_NOT_SEEKABLE");
        r0.put(802, "MEDIA_INFO_METADATA_UPDATE");
        r0.put(901, "MEDIA_INFO_UNSUPPORTED_SUBTITLE");
        r0.put(902, "MEDIA_INFO_SUBTITLE_TIMED_OUT");
    }

    public zzcdi(Context r1, zzcee r2, boolean r3, boolean r4, zzced r5, zzcef r6) {
        super(r1);
        setSurfaceTextureListener(this);
        this.zzd = r2;
        this.zze = r6;
        this.zzo = r3;
        this.zzf = r4;
        r6.zza(this);
    }

    private final void zzD() {
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView init MediaPlayer");
        SurfaceTexture r0 = getSurfaceTexture();
        if (this.zzj == null) goto L24;
        if (r0 == null) goto L25;
        zzE(false);
        com.google.android.gms.ads.internal.zzu.zzk();     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        MediaPlayer r3 = new MediaPlayer();     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        this.zzi = r3;     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        r3.setOnBufferingUpdateListener(this);     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        this.zzi.setOnCompletionListener(this);     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        this.zzi.setOnErrorListener(this);     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        this.zzi.setOnInfoListener(this);     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        this.zzi.setOnPreparedListener(this);     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        this.zzi.setOnVideoSizeChangedListener(this);     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        this.zzm = 0;     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        if (this.zzo == false) goto L13;
        zzcec r4 = new zzcec(getContext());     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        this.zzn = r4;     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        r4.zzd(r0, getWidth(), getHeight());     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        com.yy.base.taskexecutor.hook.f.h(this.zzn, "\u200bcom.google.android.gms.internal.ads.zzcdi").start();     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        SurfaceTexture r5 = this.zzn.zzb();     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        if (r5 == null) goto L12;
        r0 = r5;
        goto L13
    L12:
        this.zzn.zze();     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        this.zzn = null;     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
    L13:
        this.zzi.setDataSource(getContext(), this.zzj);     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        com.google.android.gms.ads.internal.zzu.zzl();     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        Surface r6 = new Surface(r0);     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        this.zzi.setSurface(r6);     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        this.zzi.setAudioStreamType(3);     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        this.zzi.setScreenOnWhilePlaying(true);     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        this.zzi.prepareAsync();     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        zzF(1);     // Catch: IllegalStateException -> L15 IllegalArgumentException -> L17 Throwable -> L19
        return;
    L19:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to initialize MediaPlayer at ".concat(String.valueOf(this.zzj)), e);
        onError(this.zzi, 1, 0);
        return;
    L25:
        return;
    }

    private final void zzE(boolean r3) {
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView release");
        zzcec r0 = this.zzn;
        if (r0 == null) goto L5;
        r0.zze();
        this.zzn = null;
    L5:
        MediaPlayer r1 = this.zzi;
        if (r1 == null) goto L11;
        r1.reset();
        this.zzi.release();
        this.zzi = null;
        zzF(0);
        if (r3 == false) goto L12;
        this.zzh = 0;
        return;
    L12:
        return;
    }

    private final void zzF(int r3) {
        if (r3 != 3) goto L6;
        this.zze.zzc();
        this.zzb.zzb();
    L8:
        this.zzg = r3;
        return;
    L6:
        if (this.zzg != 3) goto L8;
        this.zze.zze();
        this.zzb.zzc();
        goto L8
    }

    private final void zzG(float r2) {
        MediaPlayer r0 = this.zzi;
        if (r0 != null) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
        return;
    L9:
        r0.setVolume(r2, r2);     // Catch: IllegalStateException -> L8
        return;
    }

    private final boolean zzH() {
        if (this.zzi == null) goto L10;
        int r0 = this.zzg;
        if (r0 == (-1)) goto L12;
        if (r0 != 0) goto L8;
        return false;
    L8:
        if (r0 == 1) goto L14;
        return true;
    L14:
        return false;
    L12:
        return false;
    L10:
        return false;
    }

    static /* bridge */ /* synthetic */ zzcdj zzi(zzcdi r0) {
        return r0.zzq;
    }

    static /* bridge */ /* synthetic */ void zzk(zzcdi r0, boolean r1) {
        r0.zzr = true;
    }

    static /* bridge */ /* synthetic */ void zzl(zzcdi r10, MediaPlayer r11) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbR)).booleanValue() == true) goto L5;
        return;
    L5:
        if (r10.zzd == null) goto L78;
        if (r11 == null) goto L81;
        MediaPlayer.TrackInfo[] r12 = r11.getTrackInfo();     // Catch: RuntimeException -> L60
        if (r12 == null) goto L79;
        HashMap r1 = new HashMap();
        int r2 = 0;
    L12:
        if (r2 >= r12.length) goto L57;
        MediaPlayer.TrackInfo r3 = r12[r2];
        if (r3 == null) goto L55;
        int r4 = r3.getTrackType();
        if (r4 != 1) goto L19;
        MediaFormat r5 = r3.getFormat();
        if (r5 == null) goto L55;
        if (r5.containsKey("frame-rate") == false) goto L40;
        r1.put("frameRate", String.valueOf(r5.getFloat("frame-rate")));     // Catch: ClassCastException -> L38
    L38:
        r1.put("frameRate", String.valueOf(r5.getInteger("frame-rate")));
    L40:
        if (r5.containsKey("bitrate") == false) goto L43;
        Integer r6 = Integer.valueOf(r5.getInteger("bitrate"));
        r10.zzs = r6;
        r1.put("bitRate", String.valueOf(r6));
    L43:
        if (r5.containsKey("width") == false) goto L48;
        if (r5.containsKey("height") == false) goto L48;
        r1.put(CommonCode.MapKey.HAS_RESOLUTION, r5.getInteger("width") + "x" + r5.getInteger("height"));
    L48:
        if (r5.containsKey("mime") == false) goto L51;
        r1.put("videoMime", r5.getString("mime"));
    L51:
        if (Build.VERSION.SDK_INT < 30) goto L55;
        if (r5.containsKey("codecs-string") == false) goto L55;
        String r7 = r5.getString("codecs-string");
        String r8 = "videoCodec";
    L31:
        r1.put(r8, r7);
        goto L55
    L19:
        if (r4 != 2) goto L55;
        MediaFormat r9 = r3.getFormat();
        if (r9 == null) goto L55;
        if (r9.containsKey("mime") == false) goto L27;
        r1.put("audioMime", r9.getString("mime"));
    L27:
        if (Build.VERSION.SDK_INT < 30) goto L55;
        if (r9.containsKey("codecs-string") == false) goto L55;
        r7 = r9.getString("codecs-string");
        r8 = "audioCodec";
    L55:
        r2 = r2 + 1;
        goto L12
    L57:
        if (r1.isEmpty() == true) goto L80;
        r10.zzd.zzd("onMetadataEvent", r1);
        return;
    L80:
        return;
    L79:
        return;
    L60:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AdMediaPlayerView.reportMetadata");
        return;
    L81:
        return;
    }

    static /* bridge */ /* synthetic */ boolean zzv(zzcdi r0) {
        return r0.zzr;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer r1, int r2) {
        this.zzm = r2;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer r2) {
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView completion");
        zzF(5);
        this.zzh = 5;
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcdb(this));
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer r2, int r3, int r4) {
        Map r5 = zzc;
        String r6 = (String) r5.get(Integer.valueOf(r3));
        String r7 = (String) r5.get(Integer.valueOf(r4));
        com.google.android.gms.ads.internal.util.client.zzm.zzj("AdMediaPlayerView MediaPlayer error: " + r6 + ":" + r7);
        zzF(-1);
        this.zzh = -1;
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcdc(this, r6, r7));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer r2, int r3, int r4) {
        Map r5 = zzc;
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView MediaPlayer info: " + ((String) r5.get(Integer.valueOf(r3))) + ":" + ((String) r5.get(Integer.valueOf(r4))));
        return true;
    }

    @Override // android.view.View
    protected final void onMeasure(int r6, int r7) {
        int r0 = View.getDefaultSize(this.zzk, r6);
        int r1 = View.getDefaultSize(this.zzl, r7);
        if (this.zzk > 0) goto L5;
    L40:
        setMeasuredDimension(r0, r1);
        zzcec r8 = this.zzn;
        if (r8 == null) goto L44;
        r8.zzc(r0, r1);
        return;
    L44:
        return;
    L5:
        if (this.zzl <= 0) goto L40;
        if (this.zzn != null) goto L40;
        int r2 = View.MeasureSpec.getMode(r6);
        int r9 = View.MeasureSpec.getSize(r6);
        int r3 = View.MeasureSpec.getMode(r7);
        int r10 = View.MeasureSpec.getSize(r7);
        if (r2 != 1073741824) goto L19;
        if (r3 != 1073741824) goto L17;
        int r4 = this.zzk;
        int r5 = r4 * r10;
        int r11 = this.zzl;
        int r12 = r9 * r11;
        if (r5 >= r12) goto L15;
        r0 = r5 / r11;
    L14:
        r1 = r10;
        goto L40
    L15:
        if (r5 <= r12) goto L30;
        r1 = r12 / r4;
    L25:
        r0 = r9;
    L30:
        r0 = r9;
        goto L14
    L17:
        r2 = 1073741824;
    L19:
        if (r2 != 1073741824) goto L26;
        int r13 = (this.zzl * r9) / this.zzk;
        if (r3 != Integer.MIN_VALUE) goto L24;
        if (r13 > r10) goto L30;
    L24:
        r1 = r13;
        goto L25
    L26:
        if (r3 != 1073741824) goto L32;
        int r14 = (this.zzk * r10) / this.zzl;
        if (r2 != Integer.MIN_VALUE) goto L31;
        if (r14 > r9) goto L30;
    L31:
        r0 = r14;
        goto L14
    L32:
        int r15 = this.zzk;
        int r16 = this.zzl;
        if (r3 != Integer.MIN_VALUE) goto L36;
        if (r16 <= r10) goto L36;
        r14 = (r10 * r15) / r16;
    L37:
        if (r2 != Integer.MIN_VALUE) goto L31;
        if (r14 <= r9) goto L31;
        r1 = (r16 * r9) / r15;
    L36:
        r14 = r15;
        r10 = r16;
        goto L37
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer r9) {
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView prepared");
        zzF(2);
        this.zze.zzb();
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcda(this, r9));
        this.zzk = r9.getVideoWidth();
        this.zzl = r9.getVideoHeight();
        int r10 = this.zzp;
        if (r10 == 0) goto L6;
        zzq(r10);
    L6:
        if (this.zzf == true) goto L9;
    L22:
        com.google.android.gms.ads.internal.util.client.zzm.zzi("AdMediaPlayerView stream dimensions: " + this.zzk + " x " + this.zzl);
        if (this.zzh != 3) goto L25;
        zzp();
    L25:
        zzn();
        return;
    L9:
        if (zzH() == false) goto L22;
        if (this.zzi.getCurrentPosition() <= 0) goto L22;
        if (this.zzh == 3) goto L22;
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView nudging MediaPlayer");
        zzG(0.0f);
        this.zzi.start();
        int r11 = this.zzi.getCurrentPosition();
        long r1 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
    L16:
        if (zzH() == false) goto L21;
        if (this.zzi.getCurrentPosition() != r11) goto L21;
        if ((com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() - r1) <= 250) goto L16;
    L21:
        this.zzi.pause();
        zzn();
        goto L22
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture r1, int r2, int r3) {
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView surface created");
        zzD();
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcdd(this));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture r2) {
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView surface destroyed");
        MediaPlayer r3 = this.zzi;
        if (r3 != null) goto L5;
    L7:
        zzcec r4 = this.zzn;
        if (r4 == null) goto L10;
        r4.zze();
    L10:
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcdf(this));
        zzE(true);
        return true;
    L5:
        if (this.zzp != 0) goto L7;
        this.zzp = r3.getCurrentPosition();
        goto L7
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture r3, int r4, int r5) {
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView surface changed");
        int r6 = this.zzh;
        boolean r1 = false;
        if (this.zzk != r4) goto L8;
        if (this.zzl != r5) goto L8;
        r1 = true;
    L8:
        if (this.zzi != null) goto L10;
    L16:
        zzcec r7 = this.zzn;
        if (r7 == null) goto L19;
        r7.zzc(r4, r5);
    L19:
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcde(this, r4, r5));
        return;
    L10:
        if (r6 != 3) goto L16;
        if (r1 == false) goto L16;
        int r8 = this.zzp;
        if (r8 == 0) goto L15;
        zzq(r8);
    L15:
        zzp();
        goto L16
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture r3) {
        this.zze.zzf(this);
        zzcdj r0 = this.zzq;
        this.zza.zza(r3, r0);
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer r3, int r4, int r5) {
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView size changed: " + r4 + " x " + r5);
        this.zzk = r3.getVideoWidth();
        int r6 = r3.getVideoHeight();
        this.zzl = r6;
        if (this.zzk == 0) goto L7;
        if (r6 == 0) goto L8;
        requestLayout();
        return;
    L8:
        return;
    }

    @Override // android.view.View
    protected final void onWindowVisibilityChanged(final int r3) {
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView window visibility changed to " + r3);
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzccz(this, r3));
        super.onWindowVisibilityChanged(r3);
    }

    @Override // android.view.View
    public final String toString() {
        return zzcdi.class.getName() + "@" + Integer.toHexString(hashCode());
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final int zza() {
        if (zzH() == true) goto L5;
        return 0;
    L5:
        return this.zzi.getCurrentPosition();
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final int zzb() {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return -1;
    L5:
        if (zzH() == true) goto L7;
        return -1;
    L7:
        return m.a(this.zzi).getInt("android.media.mediaplayer.dropped");
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final int zzc() {
        if (zzH() == true) goto L5;
        return -1;
    L5:
        return this.zzi.getDuration();
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final int zzd() {
        MediaPlayer r0 = this.zzi;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getVideoHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final int zze() {
        MediaPlayer r0 = this.zzi;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getVideoWidth();
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final long zzf() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final long zzg() {
        if (this.zzs != null) goto L5;
        return -1;
    L5:
        return (zzh() * ((long) this.zzm)) / 100;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final long zzh() {
        if (this.zzs != null) goto L5;
        return -1;
    L5:
        return ((long) zzc()) * ((long) this.zzs.intValue());
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final String zzj() {
        if (true == this.zzo) goto L5;
        String r0 = "";
    L7:
        return "MediaPlayer".concat(r0);
    L5:
        r0 = " spherical";
        goto L7
    }

    final /* synthetic */ void zzm(int r2) {
        zzcdj r0 = this.zzq;
        if (r0 == null) goto L6;
        r0.onWindowVisibilityChanged(r2);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk, com.google.android.gms.internal.ads.zzceh
    public final void zzn() {
        zzG(this.zzb.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzo() {
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView pause");
        if (zzH() == true) goto L5;
    L7:
        this.zzh = 4;
        return;
    L5:
        if (this.zzi.isPlaying() == false) goto L7;
        this.zzi.pause();
        zzF(4);
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcdh(this));
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzp() {
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView play");
        if (zzH() == false) goto L5;
        this.zzi.start();
        zzF(3);
        this.zza.zzb();
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcdg(this));
    L5:
        this.zzh = 3;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzq(int r3) {
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView seek " + r3);
        if (zzH() == false) goto L6;
        this.zzi.seekTo(r3);
        this.zzp = 0;
        return;
    L6:
        this.zzp = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzr(zzcdj r1) {
        this.zzq = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzs(@Nullable String r3) {
        Uri r4 = Uri.parse(r3);
        zzbcy r0 = zzbcy.zza(r4);
        if (r0 != null) goto L5;
    L8:
        if (r0 == null) goto L10;
        r4 = Uri.parse(r0.zza);
    L10:
        this.zzj = r4;
        this.zzp = 0;
        zzD();
        requestLayout();
        invalidate();
        return;
    L5:
        if (r0.zza != null) goto L8;
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzt() {
        com.google.android.gms.ads.internal.util.zze.zza("AdMediaPlayerView stop");
        MediaPlayer r0 = this.zzi;
        if (r0 == null) goto L5;
        r0.stop();
        this.zzi.release();
        this.zzi = null;
        zzF(0);
        this.zzh = 0;
    L5:
        this.zze.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzcdk
    public final void zzu(float r2, float r3) {
        zzcec r0 = this.zzn;
        if (r0 == null) goto L6;
        r0.zzf(r2, r3);
        return;
    }
}
