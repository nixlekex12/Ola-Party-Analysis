package com.bytedance.sdk.component.sUS.pvs.icD.vG;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.sUS.pvs.NB;
import com.bytedance.sdk.component.sUS.pvs.pvs.Jd;
import com.bytedance.sdk.component.sUS.pvs.so;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.taskexecutor.hook.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class vG extends HandlerThread implements Handler.Callback {
    private static int cR = 200;
    private static int vA = 10;
    private final List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> IP;
    private com.bytedance.sdk.component.sUS.pvs.icD.vG Jd;
    private volatile Handler Ju;
    private final AtomicInteger Mxy;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> NB;
    private final long Wyp;
    private final AtomicInteger bNS;
    private volatile boolean icD;
    private final AtomicInteger kj;
    private final AtomicInteger mnm;
    protected Jd pvs;
    private final long qh;
    private final int rCZ;
    private volatile int sUS;
    private volatile long so;
    private final int uc;
    private final Object vG;
    private volatile long yiw;
    private final int zM;

    static {
    }

    public vG(PriorityBlockingQueue<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r6) {
        super(f.f("csj_log", "\u200bcom.bytedance.sdk.component.sUS.pvs.icD.vG.vG"));
        this.icD = true;
        this.vG = new Object();
        this.yiw = 0;
        this.so = 0;
        this.Mxy = new AtomicInteger(0);
        this.Wyp = 5000;
        this.qh = 5000000000L;
        this.kj = new AtomicInteger(0);
        this.IP = new ArrayList();
        this.bNS = new AtomicInteger(0);
        this.mnm = new AtomicInteger(0);
        this.zM = 1;
        this.uc = 2;
        this.rCZ = 3;
        this.NB = r6;
        this.pvs = new com.bytedance.sdk.component.sUS.pvs.pvs.icD();
    }

    private void Jd() {
        if (isAlive() == true) goto L7;
        com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs.Jd();
        return;
    L7:
        if (pvs() == true) goto L10;
        vG(6);
        return;
    }

    private boolean Jd(int r2) {
        if (r2 >= 4) goto L5;
        return false;
    L5:
        if (this.kj.get() != 0) goto L14;
        com.bytedance.sdk.component.sUS.pvs.icD.Jd r3 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs;
        if (r3.icD == false) goto L9;
        return false;
    L9:
        if (r3.vG == true) goto L16;
        return true;
    L16:
        return false;
    L14:
        return false;
    }

    private void Mxy() {
    L10:
        e = move-exception;
        e.getMessage();
        return;
    L3:
        if (this.NB.size() == 0) goto L5;
        return;
    L5:
        if (this.Ju.hasMessages(11) == true) goto L7;
        return;
    L7:
        if (pvs() == false) goto L17;
        pvs(false);     // Catch: Exception -> L10
        return;
    }

    private void NB() {
    L3:
        if (pvs() == false) goto L20;
        com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs r1 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd;     // Catch: Throwable -> L18
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r1.so(), 1);     // Catch: Throwable -> L18
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r2 = this.NB.poll(60000, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L18
        int r3 = this.NB.size();     // Catch: Throwable -> L18
        if ((r2 instanceof com.bytedance.sdk.component.sUS.pvs.Jd.icD) == true) goto L7;
        if (r2 == null) goto L9;
        pvs(r2);     // Catch: Throwable -> L18
        icD(r2);     // Catch: Throwable -> L18
        goto L3
    L9:
        int r4 = this.Mxy.incrementAndGet();     // Catch: Throwable -> L18
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r1.SE(), 1);     // Catch: Throwable -> L18
        if (Jd(r4) == false) goto L14;
        sUS();     // Catch: Throwable -> L18
        return;
    L14:
        if (r4 >= 4) goto L3;
        this.sUS = 1;     // Catch: Throwable -> L18
        icD(null);     // Catch: Throwable -> L18
        goto L3
    L7:
        pvs(r2, r3);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        th.getMessage();
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.qD(), 1);
        goto L3
    }

    private void NB(int r4) {
        if (pvs() == false) goto L5;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.pvs(), 1);
        return;
    L5:
        if (this.Ju != null) goto L7;
        return;
    L7:
        com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs r0 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r0.vG(), 1);
        if (this.Ju.hasMessages(1) == true) goto L22;
        if (r4 != 1) goto L13;
        AtomicLong r5 = r0.sUS();
    L11:
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r5, 1);
    L18:
        this.Ju.sendEmptyMessage(1);
        return;
    L13:
        if (r4 != 2) goto L16;
        r5 = r0.Jd();
        goto L11
    L16:
        if (r4 != 3) goto L18;
        r5 = r0.NB();
        goto L11
    }

    private void Wyp() {
        if (this.Ju.hasMessages(11) == false) goto L5;
        Mxy();
    L6:
        com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs r0 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r0.icD(), 1);
        if (this.sUS != 2) goto L38;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r0.yiw(), 1);
        Object r2 = this.vG;
        monitor-enter(r2);
        long r4 = System.nanoTime();     // Catch: Throwable -> L30 InterruptedException -> L32
        this.vG.wait(5000);     // Catch: Throwable -> L30 InterruptedException -> L32
        long r6 = System.nanoTime() - r4;     // Catch: Throwable -> L30 InterruptedException -> L32
        com.bytedance.sdk.component.sUS.pvs.icD.Jd r5 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs;     // Catch: Throwable -> L30 InterruptedException -> L32
        if (r5.icD == true) goto L14;
        boolean r7 = r5.vG;     // Catch: Throwable -> L30 InterruptedException -> L32
    L14:
        if (r6 < 5000000000L) goto L16;
    L27:
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r0.Wyp(), 1);     // Catch: Throwable -> L30 InterruptedException -> L32
        monitor-exit(r2);     // Catch: Throwable -> L30
        return;
    L16:
        if ((5000000000L - r6) < 50000000) goto L27;
        if (r5.icD == false) goto L21;
    L24:
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r0.qh(), 1);     // Catch: Throwable -> L30 InterruptedException -> L32
        monitor-exit(r2);     // Catch: Throwable -> L30
        return;
    L21:
        if (r5.vG == true) goto L24;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r0.gSd(), 1);     // Catch: Throwable -> L30 InterruptedException -> L32
        vG(2);     // Catch: Throwable -> L30 InterruptedException -> L32
    L34:
        monitor-exit(r2);     // Catch: Throwable -> L30
        return;
    L32:
        e = move-exception;
        e.getMessage();     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        throw th;
    L38:
        return;
    L5:
        NB(1);
        goto L6
    }

    static /* synthetic */ AtomicInteger icD(vG r0) {
        return r0.kj;
    }

    private void icD() {
        long r0 = so.yiw().vA();
        if (r0 > 0) goto L5;
        return;
    L5:
        this.pvs.pvs(Integer.MAX_VALUE, r0);
    }

    public static void icD(int r0) {
        cR = r0;
    }

    private void icD(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r8) {
        if (com.bytedance.sdk.component.sUS.pvs.vG.pvs.icD() == true) goto L5;
    L7:
        int r2 = 0;
        if (so() == false) goto L16;
        com.bytedance.sdk.component.sUS.pvs.vG.pvs.pvs(this.sUS);
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.kj(), 1);
        if (this.NB.size() == 0) goto L12;
        return;
    L12:
        if (this.Ju.hasMessages(2) == true) goto L14;
        com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs.icD = false;
        this.so = 0;
        this.yiw = 0;
        this.bNS.set(0);
        this.mnm.set(0);
        goto L16
    L14:
        pvs(false);
        return;
    L16:
        boolean r0 = pvs(this.sUS, com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs.icD);
        com.bytedance.sdk.component.sUS.pvs.vG.pvs.pvs(r0, this.sUS, r8);
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.Ju(), 1);
        if (r0 == false) goto L21;
        List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r3 = this.pvs.pvs(this.sUS, -1, null);
        if (r3 == null) goto L21;
        r3.size();
        pvs(r3);
    L22:
        r2 = r2 + 1;
        if (r0 == false) goto L26;
        if (r2 <= 6) goto L16;
        return;
    L26:
        return;
    L21:
        Mxy();
        goto L22
    L5:
        if (so.yiw().pvs() == false) goto L7;
    }

    private void icD(List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r5) {
        this.IP.addAll(r5);
        this.IP.size();
        NB r6 = so.yiw().mnm();
        if (r6 == null) goto L8;
        if (r6.kj() == null) goto L8;
        vA = r6.kj().icD();
    L8:
        if (this.IP.size() < vA) goto L15;
        if (this.Ju.hasMessages(11) == false) goto L12;
        this.Ju.removeMessages(11);
    L12:
        ArrayList r7 = new ArrayList(this.IP);
        this.IP.clear();
        pvs(r7, false, "max_size_dispatch");
        Wyp();
        return;
    L15:
        if (this.NB.size() != 0) goto L29;
        pvs(false);
        if (this.Ju.hasMessages(11) == false) goto L20;
        this.Ju.removeMessages(11);
    L20:
        if (this.Ju.hasMessages(1) == false) goto L22;
        this.Ju.removeMessages(1);
    L22:
        long r0 = cR;
        if (r6 != null) goto L25;
    L27:
        this.Ju.sendEmptyMessageDelayed(11, r0);
        return;
    L25:
        if (r6.kj() == null) goto L27;
        r0 = r6.kj().pvs();
        goto L27
    L29:
        this.IP.size();
    }

    private void icD(List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r8, final boolean r9, final long r10) {
        this.kj.incrementAndGet();
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.cGU(), 1);
        HashMap r0 = new HashMap();     // Catch: Exception -> L29
        Iterator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r2 = r8.iterator();     // Catch: Exception -> L29
    L5:
        if (r2.hasNext() == false) goto L14;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3 = r2.next();     // Catch: Exception -> L29
        if (r3 != null) goto L9;
        int r4 = 0;
    L11:
        if (r0.get(Integer.valueOf(r4)) != null) goto L13;
        r0.put(Integer.valueOf(r4), new ArrayList());     // Catch: Exception -> L29
    L13:
        ((List) r0.get(Integer.valueOf(r4))).add(r3);     // Catch: Exception -> L29
        goto L5
    L9:
        r4 = r3.Wyp();     // Catch: Exception -> L29
        goto L11
    L14:
        Iterator r1 = r0.keySet().iterator();     // Catch: Exception -> L29
    L15:
        if (r1.hasNext() == false) goto L28;
        int r5 = ((Integer) r1.next()).intValue();     // Catch: Exception -> L29
        if (r5 != 0) goto L20;
    L26:
        com.bytedance.sdk.component.sUS.pvs.icD.vG r6 = this.Jd;     // Catch: Exception -> L29
        com.bytedance.sdk.component.sUS.pvs.icD.icD r7 = new AnonymousClass2(this, r9, r10);     // Catch: Exception -> L29
    L25:
        r6.pvs(r8, r7);     // Catch: Exception -> L29
        goto L15
    L20:
        if (so.yiw().vG() == null) goto L26;
        if (so.yiw().vG().get(Integer.valueOf(r5)) == null) goto L26;
        r6 = so.yiw().vG().get(Integer.valueOf(r5));     // Catch: Exception -> L29
        r7 = new AnonymousClass3(this, r9, r10);     // Catch: Exception -> L29
        goto L25
    L28:
        return;
    L29:
        e = move-exception;
        e.getMessage();
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.qD(), 1);
        this.kj.decrementAndGet();
    }

    static /* synthetic */ int pvs(vG r0) {
        return r0.sUS;
    }

    public static void pvs(int r0) {
        vA = r0;
    }

    private void pvs(int r6, List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r7, long r8) {
        Object r0 = this.vG;
        monitor-enter(r0);
        if (r7 != null) goto L64;
    L59:
        monitor-exit(r0);     // Catch: Throwable -> L61
        return;
    L64:
    L61:
        th = move-exception;
        throw th;
    L6:
        if (this.Ju == null) goto L59;
        com.bytedance.sdk.component.sUS.pvs.vG.pvs.pvs(r6, r7, r8);     // Catch: Throwable -> L61
        this.pvs.pvs(r6, r7);     // Catch: Throwable -> L61
        so.yiw().mnm();     // Catch: Throwable -> L61
        if (r6 != (-2)) goto L11;
    L41:
        com.bytedance.sdk.component.sUS.pvs.icD.Jd r9 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs;     // Catch: Throwable -> L61
        r9.icD = false;     // Catch: Throwable -> L61
        r9.vG = true;     // Catch: Throwable -> L61
        if (this.Ju.hasMessages(3) == false) goto L46;
        monitor-exit(r0);     // Catch: Throwable -> L61
        return;
    L46:
        if ((System.currentTimeMillis() - this.so) >= 15000) goto L49;
        monitor-exit(r0);     // Catch: Throwable -> L61
        return;
    L49:
        this.so = System.currentTimeMillis();     // Catch: Throwable -> L61
        if (this.Ju.hasMessages(2) == false) goto L52;
        this.Ju.removeMessages(2);     // Catch: Throwable -> L61
    L52:
        pvs(3, 15000);     // Catch: Throwable -> L61
    L54:
        if (this.sUS != 2) goto L56;
        this.vG.notify();     // Catch: Throwable -> L61
    L56:
        monitor-exit(r0);     // Catch: Throwable -> L61
        this.NB.size();
        return;
    L11:
        if (r6 == (-1)) goto L30;
        if (r6 == 0) goto L41;
        if (r6 == 200) goto L30;
        if (r6 != 509) goto L54;
        com.bytedance.sdk.component.sUS.pvs.icD.Jd r10 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs;     // Catch: Throwable -> L61
        r10.icD = true;     // Catch: Throwable -> L61
        r10.vG = false;     // Catch: Throwable -> L61
        if (this.Ju.hasMessages(2) == false) goto L23;
        monitor-exit(r0);     // Catch: Throwable -> L61
        return;
    L23:
        if ((System.currentTimeMillis() - this.yiw) >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L26;
        monitor-exit(r0);     // Catch: Throwable -> L61
        return;
    L26:
        this.yiw = System.currentTimeMillis();     // Catch: Throwable -> L61
        if (this.Ju.hasMessages(3) == false) goto L29;
        this.Ju.removeMessages(3);     // Catch: Throwable -> L61
    L29:
        pvs(2, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);     // Catch: Throwable -> L61
    L30:
        com.bytedance.sdk.component.sUS.pvs.icD.Jd r11 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs;     // Catch: Throwable -> L61
        if (r11.icD == false) goto L33;
    L34:
        r11.icD = false;     // Catch: Throwable -> L61
        r11.vG = false;     // Catch: Throwable -> L61
        if (this.Ju.hasMessages(2) == false) goto L38;
        this.Ju.removeMessages(2);     // Catch: Throwable -> L61
    L38:
        if (this.Ju.hasMessages(3) == false) goto L40;
        this.Ju.removeMessages(3);     // Catch: Throwable -> L61
    L40:
        this.so = 0;     // Catch: Throwable -> L61
        this.yiw = 0;     // Catch: Throwable -> L61
        this.bNS.set(0);     // Catch: Throwable -> L61
        this.mnm.set(0);     // Catch: Throwable -> L61
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.od(), 1);     // Catch: Throwable -> L61
        vG(2);     // Catch: Throwable -> L61
        goto L54
    L33:
        if (r11.vG == false) goto L54;
        goto L34
    }

    private void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3) {
        this.Mxy.set(0);
        com.bytedance.sdk.component.sUS.pvs.icD.Jd r0 = com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs;
        if (r0.icD == false) goto L7;
        int r1 = 5;
    L5:
        this.sUS = r1;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.BSi(), 1);
        this.pvs.pvs(r3, this.sUS);
        com.bytedance.sdk.component.sUS.pvs.vG.pvs.yiw(r3);
        return;
    L7:
        if (r0.vG == false) goto L9;
        r1 = 7;
        goto L5
    L9:
        r1 = 4;
        goto L5
    }

    private void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3, int r4) {
        this.Mxy.set(0);
        if (r4 != 0) goto L9;
        this.sUS = ((com.bytedance.sdk.component.sUS.pvs.Jd.icD) r3).qh();
        if (this.sUS == 6) goto L16;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.jhZ(), 1);
    L7:
        icD(r3);
        return;
    L16:
        return;
    L9:
        com.bytedance.sdk.component.sUS.pvs.Jd.icD r5 = (com.bytedance.sdk.component.sUS.pvs.Jd.icD) r3;
        if (r5.qh() != 1) goto L13;
        this.sUS = 1;
        goto L7
    L13:
        if (r5.qh() != 2) goto L17;
        yiw();
        this.sUS = 2;
        icD(r3);
        return;
    }

    private void pvs(icD r4, List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.pvs == false) goto L25;
        List<Object> r6 = com.bytedance.sdk.component.sUS.pvs.icD.pvs();
        if (r5 == null) goto L26;
        if (r6 != null) goto L9;
        return;
    L9:
        if (r6.size() == 0) goto L28;
        Iterator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r7 = r5.iterator();
    L12:
        if (r7.hasNext() == false) goto L29;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r0 = r7.next();
        if (r0.NB() != 1) goto L12;
        com.bytedance.sdk.component.sUS.pvs.vG.pvs.pvs(r0);
        com.bytedance.sdk.component.sUS.pvs.vG.pvs.NB(r0);
        Iterator<Object> r1 = r6.iterator();
    L17:
        if (r1.hasNext() == false) goto L12;
        r1.next();
        goto L17
    L29:
        return;
    L28:
        return;
    L26:
        return;
    }

    static /* synthetic */ void pvs(vG r0, List r1, boolean r2, long r3, int r5) {
        r0.pvs(r1, r2, r3, r5);
    }

    static /* synthetic */ void pvs(vG r0, boolean r1, icD r2, List r3, long r4) {
        r0.pvs(r1, r2, r3, r4);
    }

    private void pvs(String r4) {
        if (this.Ju.hasMessages(11) == false) goto L6;
        this.Ju.removeMessages(11);
    L6:
        if (this.IP.size() == 0) goto L9;
        ArrayList r0 = new ArrayList(this.IP);
        this.IP.clear();
        pvs(r0, false, "before_".concat(String.valueOf(r4)));
        Wyp();
        r0.size();
        return;
    }

    private void pvs(List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r6) {
        if (r6.size() == 0) goto L36;
        com.bytedance.sdk.component.sUS.pvs.vG.pvs.pvs(r6, this.NB.size());
        if (r6.size() <= 1) goto L7;
    L35:
        String r0 = "batchRead";
    L14:
        pvs(r6, r0);
        return;
    L7:
        if (com.bytedance.sdk.component.sUS.pvs.vG.pvs.vG() == true) goto L35;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r1 = r6.get(0);
        if (r1 != null) goto L12;
        return;
    L12:
        if (r1.NB() != 1) goto L17;
        r0 = "highPriority";
        goto L14
    L17:
        if (r1.Jd() != 0) goto L26;
        if (r1.NB() != 2) goto L26;
        if (r1.icD() != 3) goto L23;
        r0 = "version_v3";
        goto L14
    L23:
        icD(r6);
        return;
    L26:
        if (r1.Jd() != 1) goto L29;
        r0 = "stats";
        goto L14
    L29:
        if (r1.Jd() != 3) goto L32;
        r0 = "adType_v3";
        goto L14
    L32:
        if (r1.Jd() != 2) goto L39;
        pvs(r6, "other");
        return;
    L39:
        return;
    L36:
        Mxy();
    }

    private void pvs(List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r2, String r3) {
        pvs(r3);
        pvs(r2, false, r3);
        Wyp();
    }

    private void pvs(final List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r10, final boolean r11, final long r12) {
        NB r0 = so.yiw().mnm();
        if (r0 == null) goto L11;
        Executor r1 = r0.NB();
        if (r10.get(0).NB() != 1) goto L7;
        r1 = r0.Jd();
    L7:
        if (r1 != null) goto L9;
        return;
    L9:
        this.kj.incrementAndGet();
        final String r4 = "csj_log_upload";
        r1.execute(new AnonymousClass1(this, r4, r10, r11, r12));
        return;
    }

    private void pvs(List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r8, boolean r9, long r10, int r12) {
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r13 = r8.get(0);     // Catch: Throwable -> L21
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.cGU(), 1);     // Catch: Throwable -> L21
        if (r13.Jd() != 0) goto L9;
        icD r14 = so.NB().pvs(r8);     // Catch: Throwable -> L21
        pvs(r14, r8);     // Catch: Throwable -> L21
        if (r14 == null) goto L8;
        com.bytedance.sdk.component.sUS.pvs.vG.pvs.pvs(r8, r14.Jd);     // Catch: Throwable -> L21
    L8:
        icD r3 = r14;
        this.kj.decrementAndGet();     // Catch: Throwable -> L21
        pvs(r9, r3, r8, r10);     // Catch: Throwable -> L21
        return;
    L9:
        JSONObject r15 = new JSONObject();     // Catch: Throwable -> L21
        JSONArray r1 = new JSONArray();     // Catch: Exception -> L16 Throwable -> L21
        Iterator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r2 = r8.iterator();     // Catch: Exception -> L16 Throwable -> L21
    L12:
        if (r2.hasNext() == false) goto L14;
        r1.put(r2.next().yiw());     // Catch: Exception -> L16 Throwable -> L21
        goto L12
    L14:
        r15.put("stats_list", r1);     // Catch: Exception -> L16 Throwable -> L21
    L18:
        r14 = so.NB().pvs(r15);     // Catch: Throwable -> L21
        goto L8
    L16:
        e = move-exception;
        e.getMessage();     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        th.getMessage();
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.qD(), 1);
        this.kj.decrementAndGet();
    }

    private void pvs(List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r4, boolean r5, String r6) {
        long r0 = System.currentTimeMillis();
        com.bytedance.sdk.component.sUS.pvs.vG.pvs.pvs(r4, this.sUS, r6);
        com.bytedance.sdk.component.sUS.pvs.icD.vG r7 = so.yiw().so();
        this.Jd = r7;
        if (r7 == null) goto L6;
        icD(r4, r5, r0);
        return;
    L6:
        pvs(r4, r5, r0);
    }

    private void pvs(boolean r3, icD r4, List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r5, long r6) {
        if (r3 == true) goto L28;
        if (r4 == null) goto L29;
        int r7 = r4.icD;
        int r1 = -2;
        if (r4.NB == false) goto L7;
        r7 = -1;
    L10:
        if (r7 != 510) goto L12;
    L13:
        r7 = -2;
    L15:
        if (r4.pvs == false) goto L17;
    L23:
        r1 = r7;
    L24:
        if (r5 == null) goto L26;
        r5.size();
        this.kj.get();
    L26:
        pvs(r1, r5, r6);
        return;
    L17:
        if (r7 < 500) goto L21;
        if (r7 < 509) goto L24;
    L21:
        if (r7 <= 513) goto L23;
    L12:
        if (r7 != 511) goto L15;
    L7:
        if (r7 >= 0) goto L10;
        r7 = -2;
        goto L10
    L29:
        return;
    }

    private void sUS() {
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.OT(), 1);
        pvs(false);
        com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs.vG();
    }

    private boolean so() {
        if (com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs.icD == true) goto L5;
        return false;
    L5:
        if (this.sUS != 4) goto L7;
        return true;
    L7:
        if (this.sUS != 7) goto L9;
        return true;
    L9:
        if (this.sUS != 6) goto L11;
        return true;
    L11:
        if (this.sUS != 5) goto L13;
        return true;
    L13:
        if (this.sUS != 2) goto L22;
        return true;
    L22:
        return false;
    }

    private void vG() {
        Jd();
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.sP(), 1);
        vG(1);
    }

    private void yiw() {
        if (this.NB.size() < 100) goto L11;
        int r0 = 0;
    L5:
        if (r0 >= 100) goto L16;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r2 = this.NB.poll();
        if ((r2 instanceof com.bytedance.sdk.component.sUS.pvs.Jd.icD) == true) goto L10;
        if (r2 == null) goto L10;
        pvs(r2);
    L10:
        r0 = r0 + 1;
        goto L5
    L16:
        return;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r4) {
        int r5 = r4.what;
        if (r5 != 1) goto L5;
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(com.bytedance.sdk.component.sUS.pvs.icD.Jd.Jd.Mxy(), 1);     // Catch: Throwable -> L15
        icD();     // Catch: Throwable -> L15
        pvs(true);     // Catch: Throwable -> L15
        NB();     // Catch: Throwable -> L15
    L18:
    L17:
        return true;
    L5:
        if (r5 != 2) goto L7;
    L12:
        vG();     // Catch: Throwable -> L15
        goto L18
    L7:
        if (r5 == 3) goto L12;
        if (r5 != 11) goto L17;
        ArrayList r6 = new ArrayList(this.IP);     // Catch: Throwable -> L15
        this.IP.clear();     // Catch: Throwable -> L15
        pvs(r6, false, "timeout_dispatch");     // Catch: Throwable -> L15
        Wyp();     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        th.getMessage();
        goto L17
    }

    @Override // android.os.HandlerThread
    protected void onLooperPrepared() {
        super.onLooperPrepared();
        this.Ju = new Handler(getLooper(), this);
        com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs.pvs(this.Ju);
        this.Ju.sendEmptyMessage(1);
    }

    public void pvs(int r5, long r6) {
        if (this.Ju != null) goto L5;
        return;
    L5:
        Message r0 = Message.obtain();
        r0.what = r5;
        if (r5 != 2) goto L10;
        this.Ju.sendMessageDelayed(r0, ((long) (((this.bNS.incrementAndGet() - 1) % 4) + 1)) * r6);
        return;
    L10:
        if (r5 != 3) goto L13;
        this.Ju.sendMessageDelayed(r0, ((long) (((this.mnm.incrementAndGet() - 1) % 4) + 1)) * r6);
        return;
    }

    public void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r2, boolean r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        r2.Jd();
        if (r3 == true) goto L7;
        this.NB.add(r2);
        NB(2);
        return;
    L7:
        if (this.Ju == null) goto L12;
        ArrayList r4 = new ArrayList(1);
        r4.add(r2);
        pvs(r4, true, "ignore_result_dispatch");
        return;
    }

    public void pvs(boolean r1) {
        this.icD = r1;
    }

    public boolean pvs() {
        return this.icD;
    }

    public boolean pvs(int r3, boolean r4) {
        NB r0 = so.yiw().mnm();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.pvs(so.yiw().sUS()) == true) goto L8;
        return false;
    L8:
        return this.pvs.pvs(r3, r4);
    }

    public void vG(int r3) {
        boolean r0 = pvs(r3, com.bytedance.sdk.component.sUS.pvs.icD.Jd.pvs.icD);     // Catch: Throwable -> L7
        if (r3 == 6) goto L5;
        if (r0 == true) goto L5;
        return;
    L5:
        com.bytedance.sdk.component.sUS.pvs.Jd.icD r1 = new com.bytedance.sdk.component.sUS.pvs.Jd.icD();     // Catch: Throwable -> L7
        r1.icD(r3);     // Catch: Throwable -> L7
        this.NB.add(r1);     // Catch: Throwable -> L7
        NB(3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        th.getMessage();
    }
}
