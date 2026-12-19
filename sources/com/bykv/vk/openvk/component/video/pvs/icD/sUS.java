package com.bykv.vk.openvk.component.video.pvs.icD;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import com.facebook.ads.AdError;
import com.yy.base.taskexecutor.hook.f;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class sUS {
    private static volatile sUS Jd;
    private final AtomicBoolean Ju;
    private final yiw.vG Mxy;
    private volatile com.bykv.vk.openvk.component.video.pvs.icD.icD.vG NB;
    private volatile vG Wyp;
    private volatile int icD;
    private final Runnable kj;
    private volatile ServerSocket pvs;
    private volatile vG qh;
    private volatile com.bykv.vk.openvk.component.video.pvs.icD.pvs.vG sUS;
    private final SparseArray<Set<yiw>> so;
    private final AtomicInteger vG;
    private volatile com.bykv.vk.openvk.component.video.pvs.icD.pvs.icD yiw;

    private static final class pvs implements Callable<Boolean> {
        private final int icD;
        private final String pvs;

        pvs(String r1, int r2) {
            this.pvs = r1;
            this.icD = r2;
        }

        @Override // java.util.concurrent.Callable
        public /* synthetic */ Boolean call() throws Exception {
            return pvs();
        }

        public Boolean pvs() {
            Socket r1 = new Socket(this.pvs, this.icD);     // Catch: Throwable -> L12
            r1.setSoTimeout(AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L10
            OutputStream r0 = r1.getOutputStream();     // Catch: Throwable -> L10
            r0.write("Ping\n".getBytes(com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs));     // Catch: Throwable -> L10
            r0.flush();     // Catch: Throwable -> L10
            if ("OK".equals(new BufferedReader(new InputStreamReader(r1.getInputStream())).readLine()) == false) goto L15;
            Boolean r2 = Boolean.TRUE;     // Catch: Throwable -> L10
            com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r1);
            return r2;
        L15:
            com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r1);
            return Boolean.FALSE;
        L10:
            Throwable th = th;
        L24:
            th.getMessage();     // Catch: Throwable -> L17
            sUS.pvs("ping error", Log.getStackTraceString(th));     // Catch: Throwable -> L17
        L17:
            th = move-exception;
            com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r1);
            throw th;
        L12:
            th = move-exception;
            r1 = null;
            th = th;
            goto L24
        }
    }

    private sUS() {
        this.vG = new AtomicInteger(0);
        SparseArray<Set<yiw>> r0 = new SparseArray(2);
        this.so = r0;
        this.Mxy = new AnonymousClass1(this);
        this.kj = new AnonymousClass2(this);
        this.Ju = new AtomicBoolean();
        r0.put(0, new HashSet());
        r0.put(1, new HashSet());
    }

    static /* synthetic */ ServerSocket Jd(sUS r0) {
        return r0.pvs;
    }

    static /* synthetic */ yiw.vG Mxy(sUS r0) {
        return r0.Mxy;
    }

    private String Mxy() {
        return new String(Base64.decode("MTI3LjAuMC4x".getBytes(), 0));
    }

    static /* synthetic */ int NB(sUS r0) {
        return r0.icD;
    }

    private void NB() {
        if (this.vG.compareAndSet(1, 2) == false) goto L5;
    L6:
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(this.pvs);
        sUS();
        return;
    L5:
        if (this.vG.compareAndSet(0, 2) == true) goto L6;
    }

    static /* synthetic */ String icD(sUS r0) {
        return r0.Mxy();
    }

    static /* synthetic */ int pvs(sUS r0, int r1) {
        r0.icD = r1;
        return r1;
    }

    static /* synthetic */ SparseArray pvs(sUS r0) {
        return r0.so;
    }

    public static sUS pvs() {
        if (Jd != null) goto L15;
        monitor-enter(sUS.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (Jd != null) goto L9;
        Jd = new sUS();     // Catch: Throwable -> L11
    L9:
        monitor-exit(sUS.class);     // Catch: Throwable -> L11
    L15:
        return Jd;
    }

    static /* synthetic */ ServerSocket pvs(sUS r0, ServerSocket r1) {
        r0.pvs = r1;
        return r1;
    }

    static /* synthetic */ void pvs(String r0, String r1) {
    }

    private void sUS() {
        ArrayList r0 = new ArrayList();
        SparseArray<Set<yiw>> r1 = this.so;
        monitor-enter(r1);
        int r2 = 0;
        int r3 = this.so.size();     // Catch: Throwable -> L17
    L6:
        if (r2 >= r3) goto L11;
        SparseArray<Set<yiw>> r4 = this.so;     // Catch: Throwable -> L17
        Set<yiw> r5 = r4.get(r4.keyAt(r2));     // Catch: Throwable -> L17
        if (r5 == null) goto L10;
        r0.addAll(r5);     // Catch: Throwable -> L17
        r5.clear();     // Catch: Throwable -> L17
    L10:
        r2 = r2 + 1;     // Catch: Throwable -> L17
        goto L6
    L11:
        monitor-exit(r1);     // Catch: Throwable -> L17
        Iterator r6 = r0.iterator();
    L14:
        if (r6.hasNext() == false) goto L16;
        ((yiw) r6.next()).pvs();
        goto L14
    L16:
        return;
    L17:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ boolean sUS(sUS r0) {
        return r0.yiw();
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.pvs.icD.icD.vG so(sUS r0) {
        return r0.NB;
    }

    private void so() {
        Socket r0 = null;
        r0 = this.pvs.accept();     // Catch: Throwable -> L8 IOException -> L10
        r0.setSoTimeout(AdError.SERVER_ERROR_CODE);     // Catch: Throwable -> L8 IOException -> L10
        if ("Ping".equals(new BufferedReader(new InputStreamReader(r0.getInputStream())).readLine()) == false) goto L6;
        OutputStream r1 = r0.getOutputStream();     // Catch: Throwable -> L8 IOException -> L10
        r1.write("OK\n".getBytes(com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs));     // Catch: Throwable -> L8 IOException -> L10
        r1.flush();     // Catch: Throwable -> L8 IOException -> L10
    L6:
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r0);
        return;
    L8:
        th = move-exception;
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r0);
        throw th;
    L10:
        e = move-exception;
        Log.getStackTraceString(e);     // Catch: Throwable -> L8
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r0);
    }

    static /* synthetic */ void vG(sUS r0) {
        r0.NB();
    }

    static /* synthetic */ AtomicInteger yiw(sUS r0) {
        return r0.vG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean yiw() {
        com.bytedance.sdk.component.so.yiw r1 = new com.bytedance.sdk.component.so.yiw(new pvs(Mxy(), this.icD), 5, 1);
        com.bytedance.sdk.component.so.sUS.vG().submit(r1);
        so();
    L9:
        th = move-exception;
        Log.getStackTraceString(th);
        NB();
        return false;
    L4:
        if (((Boolean) r1.get()).booleanValue() == true) goto L7;
        Log.e("ProxyServer", "Ping error");     // Catch: Throwable -> L9
        NB();     // Catch: Throwable -> L9
        return false;
    L7:
        boolean r0 = NB.vG;     // Catch: Throwable -> L9
        return true;
    }

    public void Jd() {
        if (this.Ju.compareAndSet(false, true) == false) goto L6;
        f r0 = new f(this.kj, "\u200bcom.bykv.vk.openvk.component.video.pvs.icD.sUS", "com.bykv.vk.openvk.component.video.pvs.icD.sUS#Jd");
        r0.setName(f.f("csj_proxy_server", "\u200bcom.bykv.vk.openvk.component.video.pvs.icD.sUS"));
        f.h(r0, "\u200bcom.bykv.vk.openvk.component.video.pvs.icD.sUS").start();
        return;
    }

    vG icD() {
        return this.Wyp;
    }

    public String pvs(boolean r4, boolean r5, String r6, String... r7) {
        if (r7 != null) goto L4;
        return null;
    L4:
        if (r7.length != 0) goto L7;
        return null;
    L7:
        if (TextUtils.isEmpty(r6) == false) goto L11;
        return r7[0];
    L11:
        if (this.NB == null) goto L13;
        if (r4 == false) goto L16;
        com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs r0 = this.yiw;
    L17:
        if (r0 != null) goto L21;
        return r7[0];
    L21:
        if (this.vG.get() != 1) goto L23;
        List<String> r1 = com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r7);
        if (r1 == null) goto L27;
        if (r5 == false) goto L30;
        String r8 = r6;
    L31:
        String r9 = Mxy.pvs(r6, r8, r1);
        if (r9 != null) goto L36;
        return r7[0];
    L36:
        if (r4 == false) goto L38;
        StringBuilder r10 = new StringBuilder("https://");
        r10.append(Mxy());
        r10.append(":");
        r10.append(this.icD);
        String r11 = "?f=1&";
    L39:
        r10.append(r11);
        r10.append(r9);
        return r10.toString().replaceFirst("s", "");
    L38:
        r10 = new StringBuilder("https://");
        r10.append(Mxy());
        r10.append(":");
        r10.append(this.icD);
        r11 = "?";
        goto L39
    L30:
        r8 = com.bykv.vk.openvk.component.video.api.sUS.icD.pvs(r6);
        goto L31
    L27:
        return r7[0];
    L23:
        return r7[0];
    L16:
        r0 = this.sUS;
        goto L17
    L13:
        return r7[0];
    }

    void pvs(com.bykv.vk.openvk.component.video.pvs.icD.icD.vG r1) {
        this.NB = r1;
    }

    void pvs(com.bykv.vk.openvk.component.video.pvs.icD.pvs.vG r1) {
        this.sUS = r1;
    }

    boolean pvs(int r4, String r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        SparseArray<Set<yiw>> r1 = this.so;
        monitor-enter(r1);
        Set<yiw> r6 = this.so.get(r4);     // Catch: Throwable -> L21
        if (r6 == null) goto L19;
        Iterator<yiw> r7 = r6.iterator();     // Catch: Throwable -> L21
    L11:
        if (r7.hasNext() == false) goto L19;
        yiw r2 = r7.next();     // Catch: Throwable -> L21
        if (r2 == null) goto L11;
        if (r5.equals(r2.so) == false) goto L11;
        monitor-exit(r1);     // Catch: Throwable -> L21
        return true;
    L19:
        monitor-exit(r1);
        return false;
    L21:
        th = move-exception;
        throw th;
    }

    vG vG() {
        return this.qh;
    }
}
