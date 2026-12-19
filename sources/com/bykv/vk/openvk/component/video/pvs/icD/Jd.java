package com.bykv.vk.openvk.component.video.pvs.icD;

import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.yy.base.taskexecutor.hook.g;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    private static volatile Jd NB;
    private volatile boolean IP;
    private final ExecutorService Jd;
    private volatile String Ju;
    private final HashSet<pvs> Mxy;
    private final com.bykv.vk.openvk.component.video.pvs.icD.icD.InterfaceC0184icD Wyp;
    private final SparseArray<Map<String, com.bykv.vk.openvk.component.video.pvs.icD.icD>> icD;
    private volatile vG kj;
    private volatile int pvs;
    private volatile vG qh;
    private volatile com.bykv.vk.openvk.component.video.pvs.icD.icD.vG sUS;
    private volatile com.bykv.vk.openvk.component.video.pvs.icD.pvs.icD so;
    private final icD<Runnable> vG;
    private volatile com.bykv.vk.openvk.component.video.pvs.icD.pvs.vG yiw;

    private static final class icD<T> extends LinkedBlockingDeque<T> {
        private ThreadPoolExecutor pvs;

        private icD() {
        }

        /* synthetic */ icD(AnonymousClass1 r1) {
            this();
        }

        @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
        public boolean offer(T r4) {
            monitor-enter(this);
            int r0 = this.pvs.getPoolSize();     // Catch: Throwable -> L15
            int r1 = this.pvs.getActiveCount();     // Catch: Throwable -> L15
            int r2 = this.pvs.getMaximumPoolSize();     // Catch: Throwable -> L15
            if (r1 < r0) goto L12;
            if (r0 >= r2) goto L12;
            if (NB.vG == false) goto L10;
            Log.i("TAG_PROXY_TT", "create new preloader thread");     // Catch: Throwable -> L15
        L10:
            monitor-exit(this);     // Catch: Throwable -> L15
            return false;
        L12:
            monitor-exit(this);
            return offerFirst(r4);
        L15:
            th = move-exception;
            throw th;
        }

        public void pvs(ThreadPoolExecutor r2) {
            monitor-enter(this);
        L13:
            th = move-exception;
            throw th;
        L4:
            if (this.pvs != null) goto L12;
            if (r2 == null) goto L10;
            this.pvs = r2;     // Catch: Throwable -> L13
            monitor-exit(this);     // Catch: Throwable -> L13
            return;
        L10:
            throw new NullPointerException("executor argument can't be null!");     // Catch: Throwable -> L13
        L12:
            throw new IllegalStateException("You can only call setExecutor() once!");     // Catch: Throwable -> L13
        }
    }

    private static final class pvs {
        final String Jd;
        final Map<String, String> NB;
        final boolean icD;
        final boolean pvs;
        final String[] sUS;
        final int vG;

        pvs(boolean r1, boolean r2, int r3, String r4, Map<String, String> r5, String[] r6) {
            this.pvs = r1;
            this.icD = r2;
            this.vG = r3;
            this.Jd = r4;
            this.NB = r5;
            this.sUS = r6;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if (r4 != null) goto L8;
        L21:
            return false;
        L8:
            if (pvs.class != r4.getClass()) goto L21;
            pvs r5 = (pvs) r4;
            if (this.pvs == r5.pvs) goto L14;
            return false;
        L14:
            if (this.icD == r5.icD) goto L17;
            return false;
        L17:
            if (this.vG == r5.vG) goto L20;
            return false;
        L20:
            return this.Jd.equals(r5.Jd);
        }

        public int hashCode() {
            return ((((((this.pvs ? 1 : 0) * 31) + (this.icD ? 1 : 0)) * 31) + this.vG) * 31) + this.Jd.hashCode();
        }
    }

    private Jd() {
        this.pvs = 163840;
        SparseArray<Map<String, com.bykv.vk.openvk.component.video.pvs.icD.icD>> r0 = new SparseArray(2);
        this.icD = r0;
        this.Mxy = new HashSet();
        this.Wyp = new AnonymousClass1(this);
        icD<Runnable> r1 = new icD(null);
        this.vG = r1;
        ExecutorService r2 = pvs(r1);
        this.Jd = r2;
        r1.pvs((ThreadPoolExecutor) r2);
        r0.put(0, new HashMap());
        r0.put(1, new HashMap());
    }

    static /* synthetic */ icD icD(Jd r0) {
        return r0.vG;
    }

    static /* synthetic */ SparseArray pvs(Jd r0) {
        return r0.icD;
    }

    private static ExecutorService pvs(final icD<Runnable> r12) {
        int r0 = com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs();
        if (r0 > 0) goto L5;
        int r3 = 1;
    L9:
        return new g(0, r3, 60, TimeUnit.SECONDS, r12, new AnonymousClass4(), new AnonymousClass5(r12), "\u200bcom.bykv.vk.openvk.component.video.pvs.icD.Jd", "com.bykv.vk.openvk.component.video.pvs.icD.Jd#pvs");
    L5:
        if (r0 <= 4) goto L7;
        r3 = 4;
        goto L9
    L7:
        r3 = r0;
        goto L9
    }

    public static Jd vG() {
        if (NB != null) goto L15;
        monitor-enter(Jd.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (NB != null) goto L9;
        NB = new Jd();     // Catch: Throwable -> L11
    L9:
        monitor-exit(Jd.class);     // Catch: Throwable -> L11
    L15:
        return NB;
    }

    public void Jd() {
        final String r1 = "cancelAll";
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(new AnonymousClass3(this, r1));
    }

    vG icD() {
        return this.kj;
    }

    vG pvs() {
        return this.qh;
    }

    public void pvs(int r2) {
        if (r2 <= 0) goto L5;
        this.pvs = r2;
    L5:
        if (NB.vG == false) goto L8;
        Log.i("TAG_PROXY_Preloader", "MaxPreloadSize: ".concat(String.valueOf(r2)));
        return;
    }

    void pvs(com.bykv.vk.openvk.component.video.pvs.icD.icD.vG r1) {
        this.sUS = r1;
    }

    void pvs(com.bykv.vk.openvk.component.video.pvs.icD.pvs.vG r1) {
        this.yiw = r1;
    }

    public void pvs(String r2) {
        pvs(false, false, r2);
    }

    void pvs(boolean r8, String r9) {
        this.Ju = r9;
        this.IP = r8;
        if (NB.vG == false) goto L5;
        Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, ".concat(String.valueOf(r9)));
    L5:
        HashSet r0 = null;
        HashSet r1 = null;
        com.bykv.vk.openvk.component.video.pvs.icD.icD r2 = null;
        if (r9 != null) goto L24;
        HashSet<pvs> r10 = this.Mxy;
        monitor-enter(r10);
    L21:
        th = move-exception;
        throw th;
    L10:
        if (this.Mxy.isEmpty() == true) goto L12;
        r1 = new HashSet(this.Mxy);     // Catch: Throwable -> L21
        this.Mxy.clear();     // Catch: Throwable -> L21
    L12:
        monitor-exit(r10);     // Catch: Throwable -> L21
        if (r1 == null) goto L20;
        Iterator r11 = r1.iterator();
    L16:
        if (r11.hasNext() == false) goto L113;
        pvs r12 = (pvs) r11.next();
        pvs(r12.pvs, r12.icD, r12.vG, r12.Jd, r12.NB, r12.sUS);
        if (NB.vG == false) goto L16;
        Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, resume preload: " + r12.Jd);
        goto L16
    L113:
        return;
    L20:
        return;
    L24:
        int r3 = NB.so;
        if (r3 != 3) goto L27;
    L43:
        SparseArray<Map<String, com.bykv.vk.openvk.component.video.pvs.icD.icD>> r13 = this.icD;
        monitor-enter(r13);
        int r14 = 0;
        int r4 = this.icD.size();     // Catch: Throwable -> L84
    L47:
        if (r14 >= r4) goto L59;
        SparseArray<Map<String, com.bykv.vk.openvk.component.video.pvs.icD.icD>> r5 = this.icD;     // Catch: Throwable -> L84
        Map<String, com.bykv.vk.openvk.component.video.pvs.icD.icD> r6 = r5.get(r5.keyAt(r14));     // Catch: Throwable -> L84
        if (r6 == null) goto L58;
        Collection<com.bykv.vk.openvk.component.video.pvs.icD.icD> r7 = r6.values();     // Catch: Throwable -> L84
        if (r7 != null) goto L53;
    L57:
        r6.clear();     // Catch: Throwable -> L84
        goto L58
    L53:
        if (r7.isEmpty() == true) goto L57;
        if (r0 != null) goto L56;
        r0 = new HashSet();     // Catch: Throwable -> L84
    L56:
        r0.addAll(r7);     // Catch: Throwable -> L84
    L58:
        r14 = r14 + 1;     // Catch: Throwable -> L84
        goto L47
    L59:
        monitor-exit(r13);     // Catch: Throwable -> L84
        if (r0 != null) goto L62;
        return;
    L62:
        if (r0.isEmpty() == true) goto L116;
        Iterator r15 = r0.iterator();
    L65:
        if (r15.hasNext() == false) goto L69;
        com.bykv.vk.openvk.component.video.pvs.icD.icD r16 = (com.bykv.vk.openvk.component.video.pvs.icD.icD) r15.next();
        r16.pvs();
        if (NB.vG == false) goto L65;
        Log.i("TAG_PROXY_Preloader", "setCurrentPlayKey, cancel preload: " + r16.yiw);
        goto L65
    L69:
        if (r3 != 3) goto L117;
        HashSet<pvs> r17 = this.Mxy;
        monitor-enter(r17);
        Iterator r18 = r0.iterator();     // Catch: Throwable -> L80
    L74:
        if (r18.hasNext() == false) goto L78;
        pvs r19 = (pvs) ((com.bykv.vk.openvk.component.video.pvs.icD.icD) r18.next()).IP;     // Catch: Throwable -> L80
        if (r19 == null) goto L74;
        this.Mxy.add(r19);     // Catch: Throwable -> L80
        goto L74
    L78:
        monitor-exit(r17);     // Catch: Throwable -> L80
        return;
    L80:
        th = move-exception;
        throw th;
    L117:
        return;
    L116:
        return;
    L84:
        th = move-exception;
        throw th;
    L27:
        if (r3 == 2) goto L43;
        if (r3 != 1) goto L42;
        SparseArray<Map<String, com.bykv.vk.openvk.component.video.pvs.icD.icD>> r20 = this.icD;
        monitor-enter(r20);
        Map<String, com.bykv.vk.openvk.component.video.pvs.icD.icD> r21 = this.icD.get(com.bykv.vk.openvk.component.video.pvs.icD.icD.icD.pvs(r8));     // Catch: Throwable -> L39
        if (r21 == null) goto L36;
        r2 = r21.remove(r9);     // Catch: Throwable -> L39
    L36:
        monitor-exit(r20);     // Catch: Throwable -> L39
        if (r2 == null) goto L114;
        r2.pvs();
        return;
    L114:
        return;
    L39:
        th = move-exception;
        throw th;
    }

    public void pvs(boolean r19, boolean r20, int r21, String r22, Map<String, String> r23, String... r24) {
        boolean r2 = NB.vG;
        if (r19 == false) goto L5;
        com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs r3 = this.so;
    L6:
        com.bykv.vk.openvk.component.video.pvs.icD.pvs.pvs r11 = r3;
        com.bykv.vk.openvk.component.video.pvs.icD.icD.vG r12 = this.sUS;
        if (r11 == null) goto L96;
        if (r12 == null) goto L96;
        if (TextUtils.isEmpty(r22) == true) goto L94;
        if (r24 != null) goto L14;
        return;
    L14:
        if (r24.length <= 0) goto L108;
        if (r21 > 0) goto L18;
        int r13 = this.pvs;
    L19:
        if (r20 == false) goto L21;
        String r14 = r22;
    L22:
        File r4 = r11.Jd(r14);
        if (r4 == null) goto L31;
        if (r4.length() < r13) goto L31;
        if (NB.vG == false) goto L105;
        Log.i("TAG_PROXY_Preloader", "no need preload, file size: " + r4.length() + ", need preload size: " + r13);
        return;
    L105:
        return;
    L31:
        if (sUS.pvs().pvs(com.bykv.vk.openvk.component.video.pvs.icD.icD.icD.pvs(r19), r14) == true) goto L33;
        SparseArray<Map<String, com.bykv.vk.openvk.component.video.pvs.icD.icD>> r15 = this.icD;
        monitor-enter(r15);
        SparseArray<Map<String, com.bykv.vk.openvk.component.video.pvs.icD.icD>> r5 = this.icD;     // Catch: Throwable -> L91
        if (r19 == false) goto L41;
        int r6 = 1;
    L42:
        Map<String, com.bykv.vk.openvk.component.video.pvs.icD.icD> r7 = r5.get(r6);     // Catch: Throwable -> L91
        if (r7.containsKey(r14) == false) goto L46;
        monitor-exit(r15);     // Catch: Throwable -> L91
        return;
    L46:
        int r25 = r13;
        pvs r8 = new pvs(r19, r20, r13, r22, r23, r24);     // Catch: Throwable -> L91
        String r9 = this.Ju;     // Catch: Throwable -> L91
        if (r9 == null) goto L79;
        int r10 = NB.so;     // Catch: Throwable -> L91
        if (r10 != 3) goto L63;
        HashSet<pvs> r16 = this.Mxy;     // Catch: Throwable -> L91
        monitor-enter(r16);     // Catch: Throwable -> L91
        this.Mxy.add(r8);     // Catch: Throwable -> L59
        monitor-exit(r16);     // Catch: Throwable -> L59
    L55:
        if (NB.vG == false) goto L57;
        Log.w("TAG_PROXY_Preloader", "cancel preload: " + r22 + ", add to pending queue");     // Catch: Throwable -> L91
    L57:
        monitor-exit(r15);     // Catch: Throwable -> L91
        return;
    L59:
        th = move-exception;
        throw th;     // Catch: Throwable -> L91
    L63:
        if (r10 == 2) goto L65;
        if (r10 != 1) goto L79;
        if (this.IP != r19) goto L79;
        if (r9.equals(r14) == false) goto L79;
        if (NB.vG == false) goto L77;
        Log.w("TAG_PROXY_Preloader", "cancel preload: " + r22 + ", it is playing");     // Catch: Throwable -> L91
    L77:
        monitor-exit(r15);     // Catch: Throwable -> L91
        return;
    L65:
        if (NB.vG == false) goto L67;
        Log.w("TAG_PROXY_Preloader", "cancel preload: ".concat(String.valueOf(r22)));     // Catch: Throwable -> L91
    L67:
        monitor-exit(r15);     // Catch: Throwable -> L91
        return;
    L79:
        ArrayList r0 = null;
        List<Mxy.icD> r17 = com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r23));     // Catch: Throwable -> L91
        if (r17 == null) goto L87;
        r0 = new ArrayList(r17.size());     // Catch: Throwable -> L91
        int r18 = r17.size();     // Catch: Throwable -> L91
        int r26 = 0;
    L82:
        if (r26 >= r18) goto L87;
        Mxy.icD r27 = r17.get(r26);     // Catch: Throwable -> L91
        if (r27 == null) goto L86;
        r0.add(new Mxy.icD(r27.pvs, r27.icD));     // Catch: Throwable -> L91
    L86:
        r26 = r26 + 1;     // Catch: Throwable -> L91
    L87:
        com.bykv.vk.openvk.component.video.pvs.icD.icD r1 = new com.bykv.vk.openvk.component.video.pvs.icD.icD.pvs().pvs(r11).pvs(r12).pvs(r22).icD(r14).pvs(new kj(com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(r24))).pvs(r0).pvs(r25).pvs(this.Wyp).pvs(r8).pvs();     // Catch: Throwable -> L91
        r7.put(r14, r1);     // Catch: Throwable -> L91
        monitor-exit(r15);     // Catch: Throwable -> L91
        this.Jd.execute(r1);
        return;
    L41:
        r6 = 0;
    L91:
        th = move-exception;
        throw th;
    L33:
        if (NB.vG == false) goto L106;
        Log.w("TAG_PROXY_Preloader", "has running proxy task, skip preload for key: ".concat(String.valueOf(r22)));
        return;
    L106:
        return;
    L21:
        r14 = com.bykv.vk.openvk.component.video.api.sUS.icD.pvs(r22);
        goto L22
    L18:
        r13 = r21;
        goto L19
    L108:
        return;
    L94:
        return;
    L96:
        if (NB.vG == false) goto L109;
        Log.e("TAG_PROXY_Preloader", "cache or videoProxyDB null in Preloader!!!");
        return;
    L109:
        return;
    L5:
        r3 = this.yiw;
        goto L6
    }

    public void pvs(boolean r8, boolean r9, int r10, String r11, String... r12) {
        pvs(r8, r9, r10, r11, null, r12);
    }

    public void pvs(final boolean r8, final boolean r9, final String r10) {
        if (TextUtils.isEmpty(r10) == false) goto L5;
        return;
    L5:
        final String r3 = "cancel b b S";
        com.bykv.vk.openvk.component.video.pvs.vG.pvs.pvs(new AnonymousClass2(this, r3, r8, r9, r10));
    }
}
