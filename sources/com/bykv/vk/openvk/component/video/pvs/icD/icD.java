package com.bykv.vk.openvk.component.video.pvs.icD;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
class icD extends com.bykv.vk.openvk.component.video.pvs.icD.pvs {
    final Object IP;
    final Object Ju;
    private final int bNS;
    private volatile com.bykv.vk.openvk.component.video.pvs.icD.vG.icD cR;
    private final InterfaceC0184icD mnm;
    private volatile so.pvs vA;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.component.video.pvs.icD.icD$icD, reason: collision with other inner class name */
    public interface InterfaceC0184icD {
        void pvs(icD r1);
    }

    static final class pvs {
        com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs Jd;
        InterfaceC0184icD Mxy;
        com.bykv.vk.openvk.component.video.pvs.icD.icD.vG NB;
        Object Wyp;
        String icD;
        String pvs;
        List<Mxy.icD> sUS;
        Mxy so;
        kj vG;
        int yiw;

        pvs() {
        }

        pvs icD(String r2) {
            if (TextUtils.isEmpty(r2) == true) goto L7;
            this.icD = r2;
            return this;
        L7:
            throw new IllegalArgumentException("key == null");
        }

        pvs pvs(int r1) {
            this.yiw = r1;
            return this;
        }

        pvs pvs(Mxy r1) {
            this.so = r1;
            return this;
        }

        pvs pvs(InterfaceC0184icD r1) {
            this.Mxy = r1;
            return this;
        }

        pvs pvs(com.bykv.vk.openvk.component.video.pvs.icD.icD.vG r2) {
            if (r2 == null) goto L6;
            this.NB = r2;
            return this;
        L6:
            throw new IllegalArgumentException("db == null");
        }

        pvs pvs(kj r2) {
            if (r2 == null) goto L6;
            this.vG = r2;
            return this;
        L6:
            throw new IllegalArgumentException("urls is empty");
        }

        pvs pvs(com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs r2) {
            if (r2 == null) goto L6;
            this.Jd = r2;
            return this;
        L6:
            throw new IllegalArgumentException("cache == null");
        }

        pvs pvs(Object r1) {
            this.Wyp = r1;
            return this;
        }

        pvs pvs(String r2) {
            if (TextUtils.isEmpty(r2) == true) goto L7;
            this.pvs = r2;
            return this;
        L7:
            throw new IllegalArgumentException("rawKey == null");
        }

        pvs pvs(List<Mxy.icD> r1) {
            this.sUS = r1;
            return this;
        }

        icD pvs() {
            if (this.Jd == null) goto L15;
            if (this.NB == null) goto L15;
            if (TextUtils.isEmpty(this.pvs) == true) goto L15;
            if (TextUtils.isEmpty(this.icD) == true) goto L15;
            if (this.vG == null) goto L15;
            return new icD(this);
        L15:
            throw new IllegalArgumentException();
        }
    }

    icD(pvs r3) {
        super(r3.Jd, r3.NB);
        this.bNS = r3.yiw;
        this.mnm = r3.Mxy;
        this.Ju = this;
        this.yiw = r3.pvs;
        this.so = r3.icD;
        this.sUS = r3.sUS;
        this.Wyp = r3.vG;
        this.Mxy = r3.so;
        this.IP = r3.Wyp;
    }

    private boolean Wyp() throws com.bykv.vk.openvk.component.video.pvs.icD.vG.pvs {
    L3:
        if (this.Wyp.pvs() == false) goto L24;
        NB();
        kj.pvs r0 = this.Wyp.icD();
        pvs(r0);     // Catch: Throwable -> L8 com.bykv.vk.openvk.component.video.pvs.icD.vG.icD -> L9 so.pvs -> L12 IOException -> L15 com.bykv.vk.openvk.component.video.pvs.icD.vG.vG -> L22
    L6:
        return true;
    L12:
        e = move-exception;
        this.vA = e;
        yiw();
        return false;
    L9:
        e = move-exception;
        this.cR = e;
        return false;
    L22:
        r0.pvs();
    L23:
        yiw();
    L15:
        e = move-exception;
        if ((e instanceof SocketTimeoutException) == false) goto L20;
        r0.icD();
    L20:
        if (icD() == true) goto L3;
    L8:
        return false;
    L24:
        return false;
    }

    private void pvs(kj.pvs r13) throws IOException, so.pvs, com.bykv.vk.openvk.component.video.pvs.icD.vG.pvs, com.bykv.vk.openvk.component.video.pvs.icD.vG.icD {
        File r0 = this.pvs.vG(this.so);
        long r1 = r0.length();
        int r3 = this.bNS;
        if (r3 > 0) goto L5;
    L10:
        int r4 = sUS();
        com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs r5 = this.icD.pvs(this.so, r4);
        if (r5 != null) goto L13;
    L18:
        NB();
        int r6 = (int) r1;
        com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs r7 = pvs(r13, r6, this.bNS, "GET");
        if (r7 != null) goto L21;
        return;
    L21:
        so r8 = null;
        boolean r9 = true;
        NB();     // Catch: Throwable -> L90
        if (this.Mxy == null) goto L25;
    L27:
        boolean r10 = false;
    L28:
        String r11 = com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r7, r10, true);     // Catch: Throwable -> L90
        if (r11 != null) goto L89;
        int r12 = com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r7);     // Catch: Throwable -> L90
        if (r5 != null) goto L33;
    L39:
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r7, this.icD, this.so, r4);     // Catch: Throwable -> L90
        com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs r14 = this.icD.pvs(this.so, r4);     // Catch: Throwable -> L90
        if (r14 != null) goto L42;
        int r15 = 0;
    L43:
        InputStream r16 = r7.Jd();     // Catch: Throwable -> L90
        if (NB.Jd == false) goto L46;
        String r17 = "rwd";
    L47:
        so r18 = new so(r0, r17);     // Catch: Throwable -> L90
        r18.pvs(r1);     // Catch: Throwable -> L86
        if (NB.vG == false) goto L51;
        Log.i("TAG_PROXY_DownloadTask", "preload start from: ".concat(String.valueOf(r1)));     // Catch: Throwable -> L86
    L51:
        byte[] r2 = new byte[Segment.SIZE];     // Catch: Throwable -> L86
    L52:
        int r19 = r16.read(r2);     // Catch: Throwable -> L86
        if (r19 < 0) goto L102;
        NB();     // Catch: Throwable -> L86
        if (r19 <= 0) goto L67;
        r18.pvs(r2, 0, r19);     // Catch: Throwable -> L86
        r6 = r6 + r19;     // Catch: Throwable -> L86
        if (this.Mxy == null) goto L66;
        Object r20 = this.Ju;     // Catch: Throwable -> L86
        monitor-enter(r20);     // Catch: Throwable -> L86
        this.Ju.notifyAll();     // Catch: Throwable -> L63
        monitor-exit(r20);     // Catch: Throwable -> L63
    L63:
        th = move-exception;
        throw th;     // Catch: Throwable -> L86
    L66:
        this.vG.addAndGet(r19);     // Catch: Throwable -> L86
        pvs(r15, r6);     // Catch: Throwable -> L86
    L67:
        int r21 = this.bNS;     // Catch: Throwable -> L86
        if (r21 <= 0) goto L77;
        if (r6 < r21) goto L77;
        boolean r110 = NB.vG;     // Catch: Throwable -> L86
        if (r110 == false) goto L73;
        Log.w("TAG_PROXY_DownloadTask", "download, more data received, currentCacheFileSize: " + r6 + ", max: " + this.bNS);     // Catch: Throwable -> L86
    L73:
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r7.Jd());
        r18.pvs();
        pvs();
        if (r110 == false) goto L110;
        Log.w("TAG_PROXY_DownloadTask", "cancel call");
        return;
    L110:
        return;
    L77:
        NB();     // Catch: Throwable -> L86
        goto L52
    L102:
        vG();     // Catch: Throwable -> L84
        if (NB.vG == false) goto L82;
        Log.i("TAG_PROXY_DownloadTask", "download succeed, no need to cancel call");     // Catch: Throwable -> L84
    L82:
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r7.Jd());
        r18.pvs();
        return;
    L84:
        th = th;
        r8 = r18;
        r9 = false;
    L91:
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r7.Jd());
        if (r8 == null) goto L94;
        r8.pvs();
    L94:
        if (r9 == false) goto L98;
        pvs();
        if (NB.vG == false) goto L98;
        Log.w("TAG_PROXY_DownloadTask", "cancel call");
    L98:
        throw th;
    L86:
        th = th;
        r8 = r18;
        goto L91
    L46:
        r17 = "rw";
        goto L47
    L42:
        r15 = r14.vG;     // Catch: Throwable -> L90
        goto L43
    L33:
        if (r5.vG == r12) goto L39;
        if (NB.vG == false) goto L38;
        Log.e("TAG_PROXY_DownloadTask", "Content-Length not match, old: " + r5.vG + ", " + r12 + ", key: " + this.so);     // Catch: Throwable -> L90
    L38:
        throw new com.bykv.vk.openvk.component.video.pvs.icD.vG.icD("Content-Length not match, old length: " + r5.vG + ", new length: " + r12 + ", rawKey: " + this.yiw + ", currentUrl: " + r13 + ", previousInfo: " + r5.NB);     // Catch: Throwable -> L90
    L89:
        throw new com.bykv.vk.openvk.component.video.pvs.icD.vG.vG(r11 + ", rawKey: " + this.yiw + ", url: " + r13);     // Catch: Throwable -> L90
    L25:
        if (NB.NB == false) goto L27;
        r10 = true;
    L90:
        th = th;
        goto L91
    L13:
        if (r1 < r5.vG) goto L18;
        if (NB.vG == false) goto L109;
        Log.i("TAG_PROXY_DownloadTask", "file download complete, key: " + this.so);
        return;
    L109:
        return;
    L5:
        if (r1 < r3) goto L10;
        if (NB.vG == false) goto L108;
        Log.i("TAG_PROXY_DownloadTask", "no necessary to download for " + this.so + ", cache file size: " + r1 + ", max: " + this.bNS);
        return;
    }

    com.bykv.vk.openvk.component.video.pvs.icD.vG.icD Mxy() {
        return this.cR;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.pvs.pvs(this.so);
        long r0 = SystemClock.elapsedRealtime();
        Wyp();     // Catch: Throwable -> L5
    L6:
        this.Jd.set(SystemClock.elapsedRealtime() - r0);
        this.pvs.icD(this.so);
        InterfaceC0184icD r1 = this.mnm;
        if (r1 == null) goto L12;
        r1.pvs(this);
        return;
    }

    so.pvs so() {
        return this.vA;
    }
}
