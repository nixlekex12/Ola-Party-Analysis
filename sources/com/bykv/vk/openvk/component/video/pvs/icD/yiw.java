package com.bykv.vk.openvk.component.video.pvs.icD;

import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
class yiw extends com.bykv.vk.openvk.component.video.pvs.icD.pvs {
    private final vG IP;
    private final Socket Ju;
    private final Jd bNS;
    private volatile com.bykv.vk.openvk.component.video.pvs.icD.icD mnm;
    private volatile boolean vA;

    private static class icD {
        private int icD;
        private final OutputStream pvs;
        private boolean vG;

        icD(OutputStream r1, int r2) {
            this.pvs = r1;
            this.icD = r2;
        }

        int icD() {
            return this.icD;
        }

        void icD(byte[] r2, int r3, int r4) throws com.bykv.vk.openvk.component.video.pvs.icD.vG.Jd {
            this.pvs.write(r2, r3, r4);     // Catch: IOException -> L4
            this.icD += r4;     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new com.bykv.vk.openvk.component.video.pvs.icD.vG.Jd(e);
        }

        void pvs(byte[] r2, int r3, int r4) throws com.bykv.vk.openvk.component.video.pvs.icD.vG.Jd {
            if (this.vG == false) goto L10;
            return;
        L10:
            this.pvs.write(r2, r3, r4);     // Catch: IOException -> L6
            this.vG = true;     // Catch: IOException -> L6
            return;
        L6:
            e = move-exception;
            throw new com.bykv.vk.openvk.component.video.pvs.icD.vG.Jd(e);
        }

        boolean pvs() {
            return this.vG;
        }
    }

    static final class pvs {
        vG Jd;
        com.bykv.vk.openvk.component.video.pvs.icD.icD.vG icD;
        com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs pvs;
        Socket vG;

        pvs() {
        }

        pvs pvs(com.bykv.vk.openvk.component.video.pvs.icD.icD.vG r2) {
            if (r2 == null) goto L6;
            this.icD = r2;
            return this;
        L6:
            throw new IllegalArgumentException("db == null");
        }

        pvs pvs(vG r1) {
            this.Jd = r1;
            return this;
        }

        pvs pvs(Socket r2) {
            if (r2 == null) goto L6;
            this.vG = r2;
            return this;
        L6:
            throw new IllegalArgumentException("socket == null");
        }

        yiw pvs() {
            if (this.icD == null) goto L9;
            if (this.vG == null) goto L9;
            return new yiw(this);
        L9:
            throw new IllegalArgumentException();
        }
    }

    public interface vG {
        void icD(yiw r1);

        void pvs(yiw r1);
    }

    yiw(pvs r3) {
        super(r3.pvs, r3.icD);
        this.vA = true;
        this.Ju = r3.vG;
        this.IP = r3.Jd;
        this.bNS = Jd.vG();
    }

    private void Jd(icD r13, kj.pvs r14) throws com.bykv.vk.openvk.component.video.pvs.icD.vG.Jd, IOException, com.bykv.vk.openvk.component.video.pvs.icD.vG.pvs, com.bykv.vk.openvk.component.video.pvs.icD.vG.icD {
        Mxy();
        long r0 = SystemClock.elapsedRealtime();
        int r2 = r13.icD();
        com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs r3 = pvs(r14, r2, this.Mxy.vG.NB, "GET");
        if (r3 != null) goto L5;
        return;
    L5:
        so r5 = null;
        int r6 = 0;
        String r4 = com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r3, false, true);     // Catch: Throwable -> L82
        if (r4 != null) goto L81;
        com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs r7 = this.icD.pvs(this.so, sUS());     // Catch: Throwable -> L82
        int r8 = com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r3);     // Catch: Throwable -> L82
        if (r7 == null) goto L20;
        if (r7.vG == r8) goto L20;
        if (NB.vG == false) goto L18;
        Log.e("TAG_PROXY_ProxyTask", "Content-Length not match, old: " + r7.vG + ", " + r8 + ", key: " + this.so);     // Catch: Throwable -> L82
    L18:
        throw new com.bykv.vk.openvk.component.video.pvs.icD.vG.icD("Content-Length not match, old length: " + r7.vG + ", new length: " + r8 + ", rawKey: " + this.yiw + ", currentUrl: " + r14 + ", previousInfo: " + r7.NB);     // Catch: Throwable -> L82
    L20:
        if (r13.pvs() == true) goto L22;
        String r15 = com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r3, r2);     // Catch: Throwable -> L82
        NB();     // Catch: Throwable -> L82
        byte[] r16 = r15.getBytes(com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs);     // Catch: Throwable -> L82
        r13.pvs(r16, 0, r16.length);     // Catch: Throwable -> L82
    L22:
        NB();     // Catch: Throwable -> L82
        File r17 = this.pvs.Jd(this.so);     // Catch: Throwable -> L82
        if (this.vA == false) goto L38;
        if (r17 == null) goto L38;
        if (r17.length() < r13.icD()) goto L38;
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r3, this.icD, this.so, this.Mxy.vG.pvs);     // Catch: Throwable -> L82
        so r9 = new so(r17, "rwd");     // Catch: so.pvs -> L32 Throwable -> L82
        r9.pvs(r13.icD());     // Catch: so.pvs -> L32 Throwable -> L78
    L34:
        if (NB.vG == false) goto L41;
        Log.i("TAG_PROXY_ProxyTask", "can write to cache file in network task, cache file size: " + r17.length() + ", from: " + r13.icD());     // Catch: Throwable -> L78
    L41:
        com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs r18 = this.icD.pvs(this.so, sUS());     // Catch: Throwable -> L78
        if (r18 != null) goto L44;
        int r19 = 0;
    L45:
        byte[] r10 = new byte[Segment.SIZE];     // Catch: Throwable -> L78
        InputStream r11 = r3.Jd();     // Catch: Throwable -> L78
        int r12 = 0;
    L97:
        int r110 = r11.read(r10);     // Catch: Throwable -> L75
        if (r110 < 0) goto L67;
        NB();     // Catch: Throwable -> L75
        if (r110 <= 0) goto L65;
        r13.icD(r10, 0, r110);     // Catch: Throwable -> L75
        r12 = r12 + r110;
        if (r9 != null) goto L95;
    L64:
        pvs(r19, r13.icD());     // Catch: Throwable -> L75
        goto L65
    L95:
        r9.pvs(r10, 0, r110);     // Catch: Throwable -> L56
    L56:
        th = move-exception;
        r9.pvs();     // Catch: Throwable -> L75
    L62:
        th = th;
    L77:
        r6 = r12;
    L83:
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r3.Jd());
        if (r5 == null) goto L86;
        r5.pvs();
    L86:
        this.vG.addAndGet(r6);
        this.Jd.addAndGet(SystemClock.elapsedRealtime() - r0);
        throw th;
    L59:
        if (NB.vG == false) goto L61;
        Log.e("TAG_PROXY_ProxyTask", "append to cache file error in network task!!! " + Log.getStackTraceString(th));     // Catch: Throwable -> L62
    L61:
        r9 = null;
    L65:
        NB();     // Catch: Throwable -> L75
        goto L97
    L67:
        if (NB.vG == false) goto L69;
        Log.i("TAG_PROXY_ProxyTask", "read from net complete!");     // Catch: Throwable -> L75
    L69:
        vG();     // Catch: Throwable -> L75
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r3.Jd());
        if (r9 == null) goto L73;
        r9.pvs();
    L73:
        this.vG.addAndGet(r12);
        this.Jd.addAndGet(SystemClock.elapsedRealtime() - r0);
        return;
    L75:
        th = th;
        r5 = r9;
        goto L77
    L44:
        r19 = r18.vG;     // Catch: Throwable -> L78
    L78:
        th = th;
        r5 = r9;
    L32:
        r9 = null;
    L38:
        if (NB.vG == false) goto L40;
        Log.w("TAG_PROXY_ProxyTask", "can't write to cache file in network task, cache file size: " + r17.length() + ", from: " + r13.icD());     // Catch: Throwable -> L82
    L40:
        r9 = null;
        goto L41
    L81:
        throw new com.bykv.vk.openvk.component.video.pvs.icD.vG.vG(r4 + ", rawKey: " + this.yiw + ", url: " + r14);     // Catch: Throwable -> L82
    L82:
        th = th;
        goto L83
    }

    private void Mxy() {
        com.bykv.vk.openvk.component.video.pvs.icD.icD r0 = this.mnm;
        this.mnm = null;
        if (r0 == null) goto L6;
        r0.pvs();
        return;
    }

    private void icD(icD r4, kj.pvs r5) throws IOException, com.bykv.vk.openvk.component.video.pvs.icD.vG.Jd {
        byte[] r6 = pvs(this.icD.pvs(this.so, this.Mxy.vG.pvs), r4, r5);
        if (r6 != null) goto L5;
        return;
    L5:
        r4.pvs(r6, 0, r6.length);
    }

    static /* synthetic */ Jd pvs(yiw r0) {
        return r0.bNS;
    }

    private void pvs(com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs r8, File r9, icD r10, kj.pvs r11) throws IOException, com.bykv.vk.openvk.component.video.pvs.icD.vG.Jd, so.pvs, com.bykv.vk.openvk.component.video.pvs.icD.vG.pvs, com.bykv.vk.openvk.component.video.pvs.icD.vG.icD {
        if (r10.pvs() == true) goto L8;
        byte[] r0 = pvs(r8, r10, r11);
        NB();
        if (r0 != null) goto L7;
        return;
    L7:
        r10.pvs(r0, 0, r0.length);
    L8:
        so r1 = null;
        if (r8 != null) goto L21;
        r8 = this.icD.pvs(this.so, this.Mxy.vG.pvs);
        if (r8 != null) goto L21;
        if (NB.vG == false) goto L15;
        Log.e("TAG_PROXY_ProxyTask", "failed to get video header info from db");
    L15:
        pvs(null, r10, r11);
        r8 = this.icD.pvs(this.so, this.Mxy.vG.pvs);
        if (r8 != null) goto L21;
        throw new com.bykv.vk.openvk.component.video.pvs.icD.vG.vG("failed to get header, rawKey: " + this.yiw + ", url: " + r11);
    L21:
        if (r9.length() >= r8.vG) goto L31;
        com.bykv.vk.openvk.component.video.pvs.icD.icD r2 = this.mnm;
        if (r2 != null) goto L25;
    L28:
        com.bykv.vk.openvk.component.video.pvs.icD.icD r3 = new com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs().pvs(this.pvs).pvs(this.icD).pvs(this.yiw).icD(this.so).pvs(new kj(r11.pvs)).pvs(this.sUS).pvs(this.Mxy).pvs(new AnonymousClass1(this)).pvs();
        this.mnm = r3;
        final com.bytedance.sdk.component.so.yiw r4 = new com.bytedance.sdk.component.so.yiw(r3, null, 10, 1);
        final String r5 = "processCacheNetWorkConcurrent";
        com.bytedance.sdk.component.so.sUS.icD(new AnonymousClass2(this, r5, r4));
        if (NB.vG == false) goto L32;
        Log.e("TAG_PROXY_ProxyTask", "fire download in process cache task");
    L32:
        byte[] r6 = new byte[Segment.SIZE];
        so r7 = new so(r9, "r");     // Catch: Throwable -> L84
        r7.pvs(r10.icD());     // Catch: Throwable -> L82
        if (this.Mxy.vG.NB <= 0) goto L37;
        int r12 = Math.min(r8.vG, this.Mxy.vG.NB);     // Catch: Throwable -> L82
    L39:
        if (r10.icD() >= r12) goto L75;
        NB();     // Catch: Throwable -> L82
        int r13 = r7.pvs(r6);     // Catch: Throwable -> L82
        if (r13 > 0) goto L72;
        com.bykv.vk.openvk.component.video.pvs.icD.icD r14 = this.mnm;     // Catch: Throwable -> L82
        if (r14 == null) goto L51;
        com.bykv.vk.openvk.component.video.pvs.icD.vG.icD r15 = r14.Mxy();     // Catch: Throwable -> L82
        if (r15 != null) goto L50;
        so.pvs r16 = r14.so();     // Catch: Throwable -> L82
        if (r16 == null) goto L51;
        throw r16;     // Catch: Throwable -> L82
    L50:
        throw r15;     // Catch: Throwable -> L82
    L51:
        if (r14 == null) goto L68;
        if (r14.icD() == true) goto L68;
        if (r14.Jd() == true) goto L68;
        NB();     // Catch: Throwable -> L82
        Object r17 = r14.Ju;     // Catch: Throwable -> L82
        monitor-enter(r17);     // Catch: Throwable -> L82
        r14.Ju.wait(1000);     // Catch: Throwable -> L61 InterruptedException -> L90
    L61:
        th = move-exception;
        throw th;     // Catch: Throwable -> L82
    L63:
        monitor-exit(r17);     // Catch: Throwable -> L61
    L73:
        NB();     // Catch: Throwable -> L82
    L68:
        if (NB.vG == false) goto L71;
        Log.e("TAG_PROXY_ProxyTask", "download task has finished!!!");     // Catch: Throwable -> L82
    L71:
        throw new com.bykv.vk.openvk.component.video.pvs.icD.vG.vG("illegal state download task has finished, rawKey: " + this.yiw + ", url: " + r11);     // Catch: Throwable -> L82
    L72:
        r10.icD(r6, 0, r13);     // Catch: Throwable -> L82
        goto L73
    L75:
        if (NB.vG == false) goto L77;
        Log.i("TAG_PROXY_ProxyTask", "read cache file complete: " + r10.icD() + ", " + r12);     // Catch: Throwable -> L82
    L77:
        vG();     // Catch: Throwable -> L82
        r7.pvs();
        if (r4 == null) goto L111;
        r4.get();     // Catch: Throwable -> L91
        return;
    L112:
        return;
    L111:
        return;
    L37:
        r12 = r8.vG;     // Catch: Throwable -> L82
    L82:
        th = th;
        r1 = r7;
    L85:
        if (r1 == null) goto L87;
        r1.pvs();
    L87:
        if (r4 != null) goto L98;
    L89:
        throw th;
    L98:
        r4.get();     // Catch: Throwable -> L92
    L84:
        th = th;
        goto L85
    L25:
        if (r2.icD() == true) goto L28;
        if (r2.Jd() == true) goto L28;
    L31:
        r4 = null;
        goto L32
    }

    private void pvs(icD r3, kj.pvs r4) throws com.bykv.vk.openvk.component.video.pvs.icD.vG.Jd, IOException, so.pvs, com.bykv.vk.openvk.component.video.pvs.icD.vG.pvs, com.bykv.vk.openvk.component.video.pvs.icD.vG.icD {
        if ("HEAD".equalsIgnoreCase(this.Mxy.pvs.pvs) == false) goto L6;
        icD(r3, r4);
        return;
    L6:
        vG(r3, r4);
    }

    private boolean pvs(icD r5) throws com.bykv.vk.openvk.component.video.pvs.icD.vG.pvs {
    L4:
        if (this.Wyp.pvs() == false) goto L42;
        NB();
        kj.pvs r1 = this.Wyp.icD();
        pvs(r5, r1);     // Catch: Exception -> L8 com.bykv.vk.openvk.component.video.pvs.icD.vG.icD -> L12 so.pvs -> L17 com.bykv.vk.openvk.component.video.pvs.icD.vG.Jd -> L22 IOException -> L27 com.bykv.vk.openvk.component.video.pvs.icD.vG.vG -> L40
    L7:
        return true;
    L17:
        e = move-exception;
        if (NB.vG == false) goto L21;
        Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e));
    L21:
        this.vA = false;
    L41:
        yiw();
    L22:
        e = move-exception;
        if (NB.vG == false) goto L26;
        Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e));
    L26:
        return true;
    L12:
        e = move-exception;
        if (NB.vG == false) goto L16;
        Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e));
    L16:
        return false;
    L40:
        r1.pvs();
    L27:
        e = move-exception;
        if ((e instanceof SocketTimeoutException) == false) goto L32;
        r1.icD();
    L32:
        if (icD() == false) goto L41;
        if (NB.vG == false) goto L4;
        if ("Canceled".equalsIgnoreCase(e.getMessage()) == true) goto L37;
        String r2 = Log.getStackTraceString(e);
    L39:
        Log.e("TAG_PROXY_ProxyTask", r2);
        goto L4
    L37:
        Log.w("TAG_PROXY_ProxyTask", "okhttp call canceled");
    L8:
        e = move-exception;
        if (NB.vG == false) goto L4;
        r2 = Log.getStackTraceString(e);
        goto L39
    L42:
        return false;
    }

    private byte[] pvs(com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs r4, icD r5, kj.pvs r6) throws IOException {
        if (r4 != null) goto L5;
        com.bykv.vk.openvk.component.video.pvs.icD.NB.pvs r7 = pvs(r6, 0, -1, "HEAD");
        if (r7 != null) goto L26;
        return null;
    L26:
        String r1 = com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r7, false, false);     // Catch: Throwable -> L23
        if (r1 != null) goto L22;
        com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs r8 = com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r7, this.icD, this.so, this.Mxy.vG.pvs);     // Catch: Throwable -> L23
        if (NB.vG == false) goto L18;
        Log.w("TAG_PROXY_ProxyTask", "get header from network");     // Catch: Throwable -> L23
    L18:
        byte[] r9 = com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r8, r5.icD()).getBytes(com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs);     // Catch: Throwable -> L23
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r7.Jd());
        return r9;
    L22:
        throw new com.bykv.vk.openvk.component.video.pvs.icD.vG.vG(r1 + ", rawKey: " + this.yiw + ", url: " + r6);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r7.Jd());
        throw th;
    L5:
        if (NB.vG == false) goto L8;
        Log.i("TAG_PROXY_ProxyTask", "get header from db");
    L8:
        return com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r4, r5.icD()).getBytes(com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs);
    }

    private icD so() {
        this.Mxy = Mxy.pvs(this.Ju.getInputStream());     // Catch: Mxy.Jd -> L17 IOException -> L24
        OutputStream r2 = this.Ju.getOutputStream();     // Catch: Mxy.Jd -> L17 IOException -> L24
        if (this.Mxy.vG.pvs != 1) goto L6;
        com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs r3 = NB.pvs;     // Catch: Mxy.Jd -> L17 IOException -> L24
    L7:
        if (r3 == null) goto L9;
        this.pvs = r3;     // Catch: Mxy.Jd -> L17 IOException -> L24
        this.yiw = this.Mxy.vG.icD;     // Catch: Mxy.Jd -> L17 IOException -> L24
        this.so = this.Mxy.vG.vG;     // Catch: Mxy.Jd -> L17 IOException -> L24
        this.Wyp = new kj(this.Mxy.vG.yiw);     // Catch: Mxy.Jd -> L17 IOException -> L24
        this.sUS = this.Mxy.icD;     // Catch: Mxy.Jd -> L17 IOException -> L24
        if (NB.vG == false) goto L16;
        Log.i("TAG_PROXY_ProxyTask", "request from MediaPlayer:    " + this.Mxy.toString());     // Catch: Mxy.Jd -> L17 IOException -> L24
    L16:
        return new icD(r2, this.Mxy.vG.Jd);
    L9:
        if (NB.vG == false) goto L11;
        Log.e("TAG_PROXY_ProxyTask", "cache is null");     // Catch: Mxy.Jd -> L17 IOException -> L24
    L11:
        return null;
    L6:
        r3 = NB.icD;     // Catch: Mxy.Jd -> L17 IOException -> L24
    L17:
        e = move-exception;
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(this.Ju);
        if (NB.vG == false) goto L22;
        Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e));
    L22:
        if (this.pvs == null) goto L31;
    L23:
        yiw();
    L31:
        return null;
    L24:
        e = move-exception;
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(this.Ju);
        if (NB.vG == false) goto L29;
        Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e));
    L29:
        if (this.pvs == null) goto L31;
        goto L31
    }

    private void vG(icD r9, kj.pvs r10) throws so.pvs, com.bykv.vk.openvk.component.video.pvs.icD.vG.Jd, IOException, com.bykv.vk.openvk.component.video.pvs.icD.vG.pvs, com.bykv.vk.openvk.component.video.pvs.icD.vG.icD {
        if (this.vA == false) goto L11;
        File r0 = this.pvs.vG(this.so);
        long r1 = r0.length();
        com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs r3 = this.icD.pvs(this.so, this.Mxy.vG.pvs);
        int r4 = r9.icD();
        if (r1 > r9.icD()) goto L7;
    L12:
        Jd(r9, r10);
        return;
    L7:
        if (NB.vG == false) goto L9;
        Log.i("TAG_PROXY_ProxyTask", "cache hit, remainSize: " + (r1 - ((long) r4)));
    L9:
        pvs(r3, r0, r9, r10);
        return;
    L11:
        r9.icD();
        goto L12
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.icD.pvs
    public void pvs() {
        super.pvs();
        Mxy();
    }

    @Override // java.lang.Runnable
    public void run() {
        icD r1 = so();
        if (r1 != null) goto L5;
        return;
    L5:
        vG r2 = this.IP;
        if (r2 == null) goto L8;
        r2.pvs(this);
    L8:
        this.pvs.pvs(this.so);
        if (NB.so == 0) goto L29;
        com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs r3 = this.icD.pvs(this.so, this.Mxy.vG.pvs);
        if (r3 != null) goto L13;
    L14:
        this.bNS.pvs(yiw(), this.so);
        goto L29
    L13:
        if (this.pvs.vG(this.so).length() < r3.vG) goto L14;
    L29:
        pvs(r1);     // Catch: Throwable -> L17 com.bykv.vk.openvk.component.video.pvs.icD.vG.pvs -> L21
    L25:
        this.pvs.icD(this.so);
        this.bNS.pvs(yiw(), null);
        pvs();
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(this.Ju);
        vG r0 = this.IP;
        if (r0 == null) goto L31;
        r0.icD(this);
        return;
    L31:
        return;
    L21:
        e = e;
        if (NB.vG == false) goto L25;
    L20:
        Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e));
    L17:
        e = th;
        if (NB.vG == false) goto L25;
        goto L20
    }
}
