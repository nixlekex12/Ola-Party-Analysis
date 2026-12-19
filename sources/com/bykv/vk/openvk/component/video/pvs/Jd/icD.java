package com.bykv.vk.openvk.component.video.pvs.Jd;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.applovin.impl.b30;
import com.bytedance.component.sdk.annotation.RequiresApi;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class icD extends com.bykv.vk.openvk.component.video.pvs.Jd.pvs {
    private com.bykv.vk.openvk.component.video.pvs.pvs.pvs Jd;
    private Surface NB;
    private final MediaPlayer icD;
    private final Object sUS;
    private final pvs vG;
    private volatile boolean yiw;

    private static class pvs implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {
        private final WeakReference<icD> pvs;

        public pvs(icD r2) {
            this.pvs = new WeakReference(r2);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer r1, int r2) {
            icD r3 = this.pvs.get();     // Catch: Throwable -> L6
            if (r3 == null) goto L9;
            r3.pvs(r2);     // Catch: Throwable -> L6
            return;
        L9:
            return;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer r1) {
            icD r2 = this.pvs.get();     // Catch: Throwable -> L6
            if (r2 == null) goto L9;
            r2.vG();     // Catch: Throwable -> L6
            return;
        L9:
            return;
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer r2, int r3, int r4) {
            icD r0 = this.pvs.get();     // Catch: Throwable -> L9
            if (r0 == null) goto L12;
            if (r0.pvs(r3, r4) == false) goto L13;
            return true;
        L13:
            return false;
        L12:
            return false;
        L14:
            return false;
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer r2, int r3, int r4) {
            icD r0 = this.pvs.get();     // Catch: Throwable -> L9
            if (r0 == null) goto L12;
            if (r0.icD(r3, r4) == false) goto L13;
            return true;
        L13:
            return false;
        L12:
            return false;
        L14:
            return false;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer r1) {
            icD r2 = this.pvs.get();     // Catch: Throwable -> L6
            if (r2 == null) goto L9;
            r2.icD();     // Catch: Throwable -> L6
            return;
        L9:
            return;
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer r1) {
            icD r2 = this.pvs.get();     // Catch: Throwable -> L6
            if (r2 == null) goto L9;
            r2.Jd();     // Catch: Throwable -> L6
            return;
        L9:
            return;
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer r2, int r3, int r4) {
            icD r5 = this.pvs.get();     // Catch: Throwable -> L6
            if (r5 == null) goto L9;
            r5.pvs(r3, r4, 1, 1);     // Catch: Throwable -> L6
            return;
        L9:
            return;
        }
    }

    public icD() {
        Object r0 = new Object();
        this.sUS = r0;
        monitor-enter(r0);
        MediaPlayer r1 = new MediaPlayer();     // Catch: Throwable -> L10
        this.icD = r1;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        pvs(r1);
        r1.setAudioStreamType(3);     // Catch: Throwable -> L13
    L8:
        this.vG = new pvs(this);
        mnm();
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private void bNS() {
        if (Build.VERSION.SDK_INT < 23) goto L12;
        com.bykv.vk.openvk.component.video.pvs.pvs.pvs r0 = this.Jd;
        if (r0 == null) goto L13;
        r0.close();     // Catch: Throwable -> L9
    L7:
        this.Jd = null;
        return;
    L13:
        return;
    }

    private void mnm() {
        this.icD.setOnPreparedListener(this.vG);
        this.icD.setOnBufferingUpdateListener(this.vG);
        this.icD.setOnCompletionListener(this.vG);
        this.icD.setOnSeekCompleteListener(this.vG);
        this.icD.setOnVideoSizeChangedListener(this.vG);
        this.icD.setOnErrorListener(this.vG);
        this.icD.setOnInfoListener(this.vG);
    }

    private void pvs(MediaPlayer r11) {
        if (Build.VERSION.SDK_INT < 28) goto L14;
        return;
    L14:
        Class<?> r0 = Class.forName("android.media.MediaTimeProvider");     // Catch: Throwable -> L11
        Class<?> r1 = Class.forName("android.media.SubtitleController");     // Catch: Throwable -> L11
        Class<?> r2 = Class.forName("android.media.SubtitleController$Anchor");     // Catch: Throwable -> L11
        Object r3 = r1.getConstructor(new Class[]{Context.class, r0, Class.forName("android.media.SubtitleController$Listener")}).newInstance(new Object[]{com.bykv.vk.openvk.component.video.api.vG.pvs(), null, null});     // Catch: Throwable -> L11
        Field r4 = r1.getDeclaredField("mHandler");     // Catch: Throwable -> L11
        r4.setAccessible(true);     // Catch: Throwable -> L11
        r4.set(r3, new Handler());     // Catch: Throwable -> L9
        r4.setAccessible(false);     // Catch: Throwable -> L11
        r11.getClass().getMethod("setSubtitleAnchor", new Class[]{r1, r2}).invoke(r11, new Object[]{r3, null});     // Catch: Throwable -> L11
        return;
    L9:
        r4.setAccessible(false);     // Catch: Throwable -> L11
        return;
    }

    private void vA() {
        Surface r0 = this.NB;     // Catch: Throwable -> L6
        if (r0 == null) goto L9;
        r0.release();     // Catch: Throwable -> L6
        this.NB = null;     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public int IP() {
        MediaPlayer r0 = this.icD;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getVideoHeight();
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void Jd(boolean r2) throws Throwable {
        MediaPlayer r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L9;
        float r3 = 0.0f;
    L7:
        r0.setVolume(r3, r3);
        return;
    L9:
        r3 = 1.0f;
        goto L7
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public int Ju() {
        MediaPlayer r0 = this.icD;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getVideoWidth();
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public long Mxy() {
        return this.icD.getCurrentPosition();
    L5:
        return 0;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void NB() throws Throwable {
        this.icD.start();
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public long Wyp() {
        return this.icD.getDuration();
    L5:
        return 0;
    }

    protected void finalize() throws Throwable {
        super.finalize();
        vA();
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void icD(boolean r2) throws Throwable {
        this.icD.setScreenOnWhilePlaying(r2);
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void kj() throws Throwable {
        this.icD.reset();     // Catch: Throwable -> L5
    L3:
        bNS();
        pvs();
        mnm();
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void pvs(long r3, int r5) throws Throwable {
        if (Build.VERSION.SDK_INT < 26) goto L21;
        if (r5 != 0) goto L6;
        a.a(this.icD, (int) r3, 0);
        return;
    L6:
        if (r5 != 1) goto L8;
        a.a(this.icD, (int) r3, 1);
        return;
    L8:
        if (r5 != 2) goto L10;
        a.a(this.icD, (int) r3, 2);
        return;
    L10:
        if (r5 == 3) goto L13;
        this.icD.seekTo((int) r3);
        return;
    L13:
        a.a(this.icD, (int) r3, 3);
        return;
    L21:
        this.icD.seekTo((int) r3);
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    @TargetApi(14)
    public void pvs(Surface r2) {
        vA();
        this.NB = r2;
        this.icD.setSurface(r2);
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void pvs(SurfaceHolder r3) throws Throwable {
        Object r0 = this.sUS;
        monitor-enter(r0);
        if (this.yiw == true) goto L20;
        if (r3 == null) goto L20;
        if (r3.getSurface() == null) goto L20;
        if (this.pvs == false) goto L20;
        this.icD.setDisplay(r3);     // Catch: Throwable -> L17
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    @RequiresApi(api = 23)
    public void pvs(com.bykv.vk.openvk.component.video.api.icD r3) throws Throwable {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        PlaybackParams r4 = b30.a(c.a(this.icD), r3.pvs());
        d.a(this.icD, r4);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    @RequiresApi(api = 23)
    public synchronized void pvs(com.bykv.vk.openvk.component.video.api.vG.vG r2) {
        monitor-enter(this);
        this.Jd = com.bykv.vk.openvk.component.video.pvs.pvs.pvs.pvs(com.bykv.vk.openvk.component.video.api.vG.pvs(), r2);     // Catch: Throwable -> L6
        com.bykv.vk.openvk.component.video.pvs.pvs.icD.vG.pvs(r2);     // Catch: Throwable -> L6
        b.a(this.icD, this.Jd);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void pvs(FileDescriptor r2) throws Throwable {
        this.icD.setDataSource(r2);
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void pvs(String r4) throws Throwable {
        Uri r0 = Uri.parse(r4);
        String r1 = r0.getScheme();
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L8:
        this.icD.setDataSource(r4);
        return;
    L5:
        if (r1.equalsIgnoreCase("file") == false) goto L8;
        this.icD.setDataSource(r0.getPath());
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void qh() throws Throwable {
        Object r0 = this.sUS;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.yiw == true) goto L7;
        this.icD.release();     // Catch: Throwable -> L9
        this.yiw = true;     // Catch: Throwable -> L9
        vA();     // Catch: Throwable -> L9
        bNS();     // Catch: Throwable -> L9
        pvs();     // Catch: Throwable -> L9
        mnm();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void sUS() throws Throwable {
        this.icD.stop();
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void so() {
        MediaPlayer r0 = this.icD;
        if (r0 == null) goto L6;
        r0.prepareAsync();
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void vG(boolean r2) throws Throwable {
        this.icD.setLooping(r2);
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void yiw() throws Throwable {
        this.icD.pause();
    }
}
