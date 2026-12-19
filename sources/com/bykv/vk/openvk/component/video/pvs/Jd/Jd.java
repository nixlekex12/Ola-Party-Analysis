package com.bykv.vk.openvk.component.video.pvs.Jd;

import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.sdk.component.utils.dyT;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class Jd implements com.bykv.vk.openvk.component.video.api.pvs, vG.Jd, vG.NB, vG.icD, vG.pvs, vG.sUS, vG.InterfaceC0183vG, vG.yiw, dyT.pvs {
    private static final SparseIntArray ZhG = null;
    private com.bykv.vk.openvk.component.video.api.vG.vG CvL;
    private boolean Gp;
    private boolean IP;
    private int Jd;
    private dyT Ju;
    private boolean Mxy;
    private boolean NB;
    private int OT;
    private final Runnable Pj;
    private boolean Wyp;
    private CountDownLatch ae;
    private long bNS;
    private long cR;
    private final pvs cRf;
    private final List<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> dX;
    private Surface dx;
    private boolean dyT;
    private volatile int gA;
    private long gSd;
    private SurfaceHolder icD;
    private AtomicBoolean jlb;
    private long kj;
    private long mnm;
    private String ny;
    private boolean od;
    private SurfaceTexture pvs;
    private long qD;
    private volatile int qh;
    private ArrayList<Runnable> rCZ;
    private volatile boolean sP;
    private volatile vG sUS;
    private boolean so;
    private boolean uc;
    private long vA;
    private int vG;
    private final boolean yiw;
    private long zM;

    class pvs implements Runnable {
        private long icD;
        final /* synthetic */ Jd pvs;
        private boolean vG;

        pvs(Jd r1) {
            this.pvs = r1;
        }

        public void pvs(long r1) {
            this.icD = r1;
        }

        public void pvs(boolean r1) {
            this.vG = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Jd.pvs(this.pvs) == null) goto L12;
        L9:
            th = move-exception;
            th.toString();
            goto L12
        L5:
            if (this.vG == true) goto L7;
            long r0 = Jd.pvs(this.pvs).Mxy();     // Catch: Throwable -> L9
            Jd.Jd(this.pvs, Math.max(this.icD, r0));     // Catch: Throwable -> L9
        L7:
            Jd.Wyp(this.pvs);     // Catch: Throwable -> L9
        L12:
            if (Jd.so(this.pvs) == null) goto L17;
            Jd.so(this.pvs).sendEmptyMessageDelayed(100, 0);
            return;
        }
    }

    static {
        ZhG = new SparseIntArray();
    }

    public Jd() {
        this.qh = 201;
        this.kj = -1;
        this.mnm = Long.MIN_VALUE;
        this.ny = "0";
        this.dX = new CopyOnWriteArrayList();
        this.CvL = null;
        this.Gp = false;
        this.ae = new CountDownLatch(1);
        this.gA = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.jlb = new AtomicBoolean(false);
        this.dx = null;
        this.Pj = new AnonymousClass1(this);
        this.cRf = new pvs(this);
        this.gSd = 0;
        this.qD = 0;
        this.od = false;
        pvs("SSMediaPlayerWrapper");
    }

    private void CvL() {
        dyT r0 = this.Ju;
        if (r0 == null) goto L6;
        r0.post(new AnonymousClass7(this));
        return;
    }

    private void Gp() {
        if (this.Mxy == false) goto L5;
        return;
    L5:
        this.Mxy = true;
        Iterator r0 = new ArrayList(this.rCZ).iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        ((Runnable) r0.next()).run();
        goto L7
    L9:
        this.rCZ.clear();
        this.Mxy = false;
    }

    static /* synthetic */ long Jd(Jd r2) {
        return r2.vA;
    }

    static /* synthetic */ long Jd(Jd r0, long r1) {
        r0.kj = r1;
        return r1;
    }

    static /* synthetic */ boolean Jd(Jd r0, boolean r1) {
        r0.Gp = r1;
        return r1;
    }

    static /* synthetic */ List Mxy(Jd r0) {
        return r0.dX;
    }

    static /* synthetic */ int NB(Jd r0) {
        return r0.gA;
    }

    private void OT() {
        icD(new AnonymousClass14(this));
    }

    static /* synthetic */ long Wyp(Jd r2) {
        return r2.kj;
    }

    private void ZhG() {
        dyT r0 = this.Ju;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getLooper() == null) goto L10;
        this.Ju.post(new AnonymousClass6(this));
        return;
    }

    private void ae() {
        ArrayList<Runnable> r0 = this.rCZ;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return;
    L11:
        Gp();
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    private void dX() {
        long r0 = SystemClock.elapsedRealtime() - this.zM;
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r2 = this.dX.iterator();
    L4:
        if (r2.hasNext() == false) goto L10;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r3 = r2.next();
        if (r3 == null) goto L4;
        if (r3.get() == null) goto L4;
        r3.get().pvs(this, r0);
        goto L4
    L10:
        this.NB = true;
    }

    private void dyT() {
        SparseIntArray r0 = ZhG;
        Integer r1 = Integer.valueOf(r0.get(this.OT));
        if (r1 != null) goto L6;
        r0.put(this.OT, 1);
        return;
    L6:
        r0.put(this.OT, r1.intValue() + 1);
    }

    private void gA() {
        ArrayList<Runnable> r0 = this.rCZ;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L10;
        this.rCZ.clear();
        return;
    }

    static /* synthetic */ long icD(Jd r2) {
        return r2.mnm;
    }

    static /* synthetic */ long icD(Jd r0, long r1) {
        r0.bNS = r1;
        return r1;
    }

    private void icD(int r9, int r10) {
        if (r9 != 701) goto L14;
        this.gSd = SystemClock.elapsedRealtime();
        this.vG++;
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r11 = this.dX.iterator();
    L6:
        if (r11.hasNext() == false) goto L12;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r0 = r11.next();
        if (r0 == null) goto L6;
        if (r0.get() == null) goto L6;
        r0.get().pvs(this, Integer.MAX_VALUE, 0, 0);
        goto L6
    L12:
        return;
    L14:
        if (r9 != 702) goto L28;
        if (this.gSd <= 0) goto L18;
        this.qD += SystemClock.elapsedRealtime() - this.gSd;
        this.gSd = 0;
    L18:
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r12 = this.dX.iterator();
    L20:
        if (r12.hasNext() == false) goto L26;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r1 = r12.next();
        if (r1 == null) goto L20;
        if (r1.get() == null) goto L20;
        r1.get().pvs(this, Integer.MAX_VALUE);
        goto L20
    L26:
        return;
    L28:
        if (this.od == true) goto L30;
        return;
    L30:
        if (r9 != 3) goto L48;
        ae();
        dX();
        icD(this.Gp);
        return;
    }

    private void icD(long r2) {
        this.cRf.pvs(r2);
        if (this.dyT == false) goto L7;
        icD(this.cRf);
        return;
    L7:
        if (icD(this.CvL) == false) goto L10;
        icD(this.cRf);
        return;
    L10:
        pvs(this.cRf);
    }

    private void icD(Runnable r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (so() == false) goto L7;
        return;
    L7:
        if (this.Wyp == true) goto L10;
        r2.run();
        return;
    L10:
        pvs(r2);
    }

    private void icD(String r3) throws Throwable {
        FileInputStream r0 = new FileInputStream(r3);
        this.sUS.pvs(r0.getFD());
        r0.close();
    }

    private boolean icD(com.bykv.vk.openvk.component.video.api.vG.vG r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.Jd() == false) goto L9;
        return true;
    L9:
        return false;
    }

    static /* synthetic */ boolean icD(Jd r0, boolean r1) {
        r0.so = r1;
        return r1;
    }

    private void ny() {
        if (this.sUS != null) goto L13;
        return;
    L13:
        this.sUS.kj();     // Catch: Throwable -> L9
    L6:
        this.sUS.pvs(null);
        this.sUS.pvs(null);
        this.sUS.pvs(null);
        this.sUS.pvs(null);
        this.sUS.pvs(null);
        this.sUS.pvs(null);
        this.sUS.pvs(null);
        this.sUS.qh();     // Catch: Throwable -> L10
        return;
    }

    static /* synthetic */ int pvs(Jd r0, int r1) {
        r0.qh = r1;
        return r1;
    }

    static /* synthetic */ long pvs(Jd r0, long r1) {
        r0.vA = r1;
        return r1;
    }

    static /* synthetic */ vG pvs(Jd r0) {
        return r0.sUS;
    }

    static /* synthetic */ vG pvs(Jd r0, vG r1) {
        r0.sUS = r1;
        return r1;
    }

    static /* synthetic */ dyT pvs(Jd r0, dyT r1) {
        r0.Ju = r1;
        return r1;
    }

    static /* synthetic */ String pvs(Jd r0, String r1) {
        r0.ny = r1;
        return r1;
    }

    private void pvs(long r9, long r11) {
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r0 = this.dX.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r1 = r0.next();
        if (r1 == null) goto L4;
        if (r1.get() == null) goto L4;
        r1.get().pvs(this, r9, r11);
        goto L4
    }

    static /* synthetic */ void pvs(Jd r0, int r1, int r2) {
        r0.icD(r1, r2);
    }

    static /* synthetic */ void pvs(Jd r0, long r1, long r3) {
        r0.pvs(r1, r3);
    }

    private void pvs(Runnable r2) {
    L7:
        th = move-exception;
        th.getMessage();
        return;
    L3:
        if (this.rCZ != null) goto L5;
        this.rCZ = new ArrayList();     // Catch: Throwable -> L7
    L5:
        this.rCZ.add(r2);     // Catch: Throwable -> L7
    }

    private void pvs(String r3) {
        this.OT = 0;
        this.Ju = com.bytedance.sdk.component.so.pvs.pvs.pvs().pvs(this, "csj_".concat(String.valueOf(r3)));
        this.od = true;
        rCZ();
    }

    private boolean pvs(int r3, int r4) {
        if (r3 != (-1010)) goto L5;
    L15:
        boolean r5 = true;
    L16:
        if (r4 != 1) goto L18;
        return true;
    L18:
        if (r4 != 700) goto L20;
        return true;
    L20:
        if (r4 != 800) goto L22;
        return true;
    L22:
        return r5;
    L5:
        if (r3 == (-1007)) goto L15;
        if (r3 == (-1004)) goto L15;
        if (r3 == (-110)) goto L15;
        if (r3 == 100) goto L15;
        if (r3 == 200) goto L15;
        r5 = false;
        goto L16
    }

    static /* synthetic */ boolean pvs(Jd r0, boolean r1) {
        r0.IP = r1;
        return r1;
    }

    static /* synthetic */ void qh(Jd r0) {
        r0.rCZ();
    }

    private void rCZ() {
        dyT r0 = this.Ju;
        if (r0 == null) goto L6;
        r0.post(new AnonymousClass10(this));
        return;
    }

    static /* synthetic */ long sUS(Jd r2) {
        return r2.bNS;
    }

    static /* synthetic */ dyT so(Jd r0) {
        return r0.Ju;
    }

    private void uc() {
        this.bNS = 0;
        this.vG = 0;
        this.vA = 0;
        this.IP = false;
        this.mnm = Long.MIN_VALUE;
    }

    static /* synthetic */ long vG(Jd r0, long r1) {
        r0.mnm = r1;
        return r1;
    }

    static /* synthetic */ boolean vG(Jd r0) {
        return r0.IP;
    }

    static /* synthetic */ boolean vG(Jd r0, boolean r1) {
        r0.sP = r1;
        return r1;
    }

    static /* synthetic */ int yiw(Jd r0) {
        return r0.vG;
    }

    public long IP() {
        if (Build.VERSION.SDK_INT < 23) goto L13;
        if (this.IP == false) goto L11;
        long r0 = this.vA;
        if (r0 <= 0) goto L11;
        return this.bNS + r0;
    L11:
        return this.bNS;
    L13:
        return this.qD;
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs
    public int Jd() {
        if (this.sUS != null) goto L5;
        return 0;
    L5:
        if (so() == false) goto L7;
        return 0;
    L7:
        return this.sUS.Ju();
    }

    public boolean Ju() {
        if (this.qh != 205) goto L6;
        return true;
    L6:
        return false;
    }

    public void Mxy() {
        if (so() == false) goto L6;
        return;
    L6:
        if (this.sUS != null) goto L8;
        return;
    L8:
        this.jlb.set(true);
        if (this.qh == 206) goto L13;
        uc();
        this.sP = false;
        this.cRf.pvs(true);
        icD(0);
        dyT r0 = this.Ju;
        if (r0 == null) goto L13;
        r0.removeCallbacks(this.Pj);
        this.Ju.postDelayed(this.Pj, this.gA);
    L13:
        this.ae.countDown();
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs
    public int NB() {
        if (this.sUS != null) goto L5;
        return 0;
    L5:
        if (so() == false) goto L7;
        return 0;
    L7:
        return this.sUS.IP();
    }

    public void Wyp() {
        if (so() == false) goto L6;
        return;
    L6:
        if (this.Ju == null) goto L9;
        this.jlb.set(true);
        this.Ju.post(new AnonymousClass11(this));
        return;
    }

    public int bNS() {
        return this.vG;
    }

    public SurfaceHolder cR() {
        return this.icD;
    }

    public void icD(int r1) {
        this.Jd = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG.NB
    public void icD(vG r3) {
        if (so() == false) goto L5;
        return;
    L5:
        this.qh = 205;
        com.bykv.vk.openvk.component.video.api.vG.vG r4 = this.CvL;     // Catch: Throwable -> L12
        if (r4 == null) goto L14;
        float r5 = r4.kj();     // Catch: Throwable -> L12
        if (r5 <= 0.0f) goto L14;
        com.bykv.vk.openvk.component.video.api.icD r0 = new com.bykv.vk.openvk.component.video.api.icD();     // Catch: Throwable -> L12
        r0.pvs(r5);     // Catch: Throwable -> L12
        this.sUS.pvs(r0);     // Catch: Throwable -> L12
    L14:
        if (this.Ju != null) goto L16;
    L19:
        ZhG.delete(this.OT);
        boolean r6 = this.od;
        boolean r1 = this.uc;
        if (r6 == true) goto L23;
        if (r1 == true) goto L23;
        dX();
        this.uc = true;
    L23:
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r7 = this.dX.iterator();
    L25:
        if (r7.hasNext() == false) goto L31;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r2 = r7.next();
        if (r2 == null) goto L25;
        if (r2.get() == null) goto L25;
        r2.get().icD(this);
        goto L25
    L31:
        return;
    L16:
        if (this.sP == false) goto L18;
        CvL();
        goto L19
    L18:
        dyT r8 = this.Ju;
        r8.sendMessage(r8.obtainMessage(100, -1, -1));
        goto L19
    }

    public void icD(final boolean r3) {
        if (so() == false) goto L5;
        return;
    L5:
        dyT r0 = this.Ju;
        if (r0 != null) goto L8;
        return;
    L8:
        r0.post(new AnonymousClass8(this, r3));
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs
    public boolean icD() {
        if (this.qh != 209) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG.Jd
    public boolean icD(vG r5, int r6, int r7) {
        if (this.sUS == r5) goto L6;
        return false;
    L6:
        if (r7 != (-1004)) goto L15;
        com.bykv.vk.openvk.component.video.api.vG.pvs r8 = new com.bykv.vk.openvk.component.video.api.vG.pvs(r6, r7);
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r0 = this.dX.iterator();
    L9:
        if (r0.hasNext() == false) goto L15;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r2 = r0.next();
        if (r2 == null) goto L9;
        if (r2.get() == null) goto L9;
        r2.get().pvs(this, r8);
    L15:
        icD(r6, r7);
        return false;
    }

    public void kj() {
        if (so() == false) goto L5;
        return;
    L5:
        this.Wyp = true;
        gA();
        dyT r0 = this.Ju;
        if (r0 != null) goto L15;
        return;
    L15:
        r0.removeCallbacksAndMessages(null);     // Catch: Throwable -> L13
        if (this.sUS == null) goto L11;
        this.Ju.sendEmptyMessage(103);     // Catch: Throwable -> L13
    L11:
        ZhG();
        return;
    L13:
        ZhG();
    }

    public long mnm() {
        long r0 = this.cR;
        if (r0 == 0) goto L6;
        return r0;
    L6:
        if (this.qh != 206) goto L8;
    L13:
        this.cR = this.sUS.Wyp();     // Catch: Throwable -> L12
    L11:
        return this.cR;
    L8:
        if (this.qh != 207) goto L11;
        goto L13
    }

    public void pvs(int r2) {
        if (so() == false) goto L5;
        return;
    L5:
        this.gA = r2;
    }

    public void pvs(final long r3) {
        if (so() == false) goto L6;
        return;
    L6:
        if (this.qh != 207) goto L8;
    L11:
        icD(new AnonymousClass2(this, r3));
        return;
    L8:
        if (this.qh == 206) goto L11;
        if (this.qh == 209) goto L11;
    }

    public void pvs(final SurfaceTexture r2) {
        if (so() == false) goto L5;
        return;
    L5:
        this.pvs = r2;
        pvs(true);
        icD(new AnonymousClass3(this, r2));
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r17) {
        int r2 = this.qh;
        int r3 = r17.what;
        if (this.sUS == null) goto L120;
        switch(r17.what) {
            case 100: goto L107;
            case 101: goto L85;
            case 102: goto L82;
            case 103: goto L136;
            case 104: goto L65;
            case 105: goto L53;
            case 106: goto L45;
            case 107: goto L11;
            case 108: goto L120;
            case 109: goto L120;
            case 110: goto L9;
            case 111: goto L7;
            default: goto L120;
        };
    L7:
        this.dx = new Surface((SurfaceTexture) r17.obj);     // Catch: Throwable -> L8
        this.sUS.pvs(this.dx);     // Catch: Throwable -> L8
        this.sUS.icD(true);     // Catch: Throwable -> L8
        this.ae.await(1, TimeUnit.SECONDS);     // Catch: Throwable -> L8
        ae();     // Catch: Throwable -> L8
        goto L120
    L9:
        this.sUS.pvs((SurfaceHolder) r17.obj);     // Catch: Throwable -> L8
        this.sUS.icD(true);     // Catch: Throwable -> L8
        this.ae.await(1, TimeUnit.SECONDS);     // Catch: Throwable -> L8
        ae();     // Catch: Throwable -> L8
        goto L120
    L11:
        uc();
        if (this.qh != 201) goto L14;
    L15:
        com.bykv.vk.openvk.component.video.api.vG.vG r1 = (com.bykv.vk.openvk.component.video.api.vG.vG) r17.obj;     // Catch: Throwable -> L8
        if (TextUtils.isEmpty(r1.icD()) == false) goto L18;
        r1.pvs(com.bykv.vk.openvk.component.video.api.vG.icD());     // Catch: Throwable -> L8
    L18:
        File r4 = new File(r1.icD(), r1.IP());     // Catch: Throwable -> L8
        if (r4.exists() == false) goto L25;
        r4.getAbsolutePath();     // Catch: Throwable -> L8
        if (com.bykv.vk.openvk.component.video.api.vG.vG() == false) goto L24;
        String r5 = r4.getAbsolutePath();     // Catch: Throwable -> L8
    L23:
        icD(r5);     // Catch: Throwable -> L8
    L42:
        this.qh = 202;     // Catch: Throwable -> L8
        goto L120
    L24:
        this.sUS.pvs(r4.getAbsolutePath());     // Catch: Throwable -> L8
        goto L42
    L25:
        r1.Ju();     // Catch: Throwable -> L8
        if (r1.icD != 1) goto L32;
        if (Build.VERSION.SDK_INT >= 23) goto L32;
        this.sUS.pvs(r1.Ju());     // Catch: Throwable -> L8
    L30:
        r1.Ju();     // Catch: Throwable -> L8
    L32:
        if (Build.VERSION.SDK_INT < 23) goto L34;
        this.sUS.pvs(r1);     // Catch: Throwable -> L8
        goto L30
    L34:
        String r6 = com.bykv.vk.openvk.component.video.pvs.icD.sUS.pvs.pvs().icD(r1);     // Catch: Throwable -> L8
        if (r6 != null) goto L37;
    L41:
        this.sUS.pvs(r6);     // Catch: Throwable -> L8
        goto L42
    L37:
        if (com.bykv.vk.openvk.component.video.api.vG.vG() == false) goto L41;
        if (r6.startsWith("file") == false) goto L41;
        r5 = Uri.parse(r6).getPath();     // Catch: Throwable -> L8
        goto L23
    L14:
        if (this.qh == 203) goto L15;
    L69:
        boolean r7 = true;
    L121:
        if (r7 == false) goto L162;
        this.qh = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        if (this.so == true) goto L163;
        com.bykv.vk.openvk.component.video.api.vG.pvs r8 = new com.bykv.vk.openvk.component.video.api.vG.pvs(308, r3);
        r8.pvs(r2 + "," + r3);
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r9 = this.dX.iterator();
    L126:
        if (r9.hasNext() == false) goto L132;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r10 = r9.next();
        if (r10 == null) goto L126;
        if (r10.get() == null) goto L126;
        r10.get().pvs(this, r8);
        goto L126
    L132:
        this.so = true;
        return;
    L163:
        return;
    L162:
        return;
    L82:
        this.sUS.kj();     // Catch: Throwable -> L8
        this.qh = 201;     // Catch: Throwable -> L8
        goto L120
    L136:
        ny();     // Catch: Throwable -> L135
    L73:
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r11 = this.dX.iterator();
    L75:
        if (r11.hasNext() == false) goto L81;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r12 = r11.next();
        if (r12 == null) goto L75;
        if (r12.get() == null) goto L75;
        r12.get().vG(this);
        goto L75
    L81:
        this.qh = 203;
        goto L120
    L45:
        if (this.qh != 206) goto L47;
    L50:
        this.sUS.pvs(((Long) r17.obj).longValue(), this.Jd);     // Catch: Throwable -> L8
        goto L120
    L47:
        if (this.qh == 207) goto L50;
        if (this.qh != 209) goto L69;
    L53:
        if (this.qh != 205) goto L55;
    L62:
        this.sUS.sUS();     // Catch: Throwable -> L8
        this.qh = 208;     // Catch: Throwable -> L8
        goto L120
    L55:
        if (this.qh == 206) goto L62;
        if (this.qh == 208) goto L62;
        if (this.qh == 207) goto L62;
        if (this.qh != 209) goto L69;
    L65:
        if (this.qh != 202) goto L67;
    L70:
        this.sUS.so();     // Catch: Throwable -> L8
        goto L120
    L67:
        if (this.qh != 208) goto L69;
    L85:
        if (this.IP == false) goto L87;
        this.bNS += this.vA;
    L87:
        this.IP = false;
        this.vA = 0;
        this.mnm = Long.MIN_VALUE;
        if (this.qh != 206) goto L90;
    L138:
        this.sUS.yiw();     // Catch: Throwable -> L104
        this.qh = 207;     // Catch: Throwable -> L104
        this.sP = false;     // Catch: Throwable -> L134
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r13 = this.dX.iterator();     // Catch: Throwable -> L134
    L97:
        if (r13.hasNext() == false) goto L120;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r14 = r13.next();     // Catch: Throwable -> L134
        if (r14 == null) goto L97;
        if (r14.get() == null) goto L97;
        r14.get().Jd(this);     // Catch: Throwable -> L134
        goto L97
    L90:
        if (this.qh == 207) goto L138;
        if (this.qh != 209) goto L69;
    L107:
        if (this.qh != 205) goto L109;
    L112:
        this.sUS.NB();     // Catch: Throwable -> L134
        this.zM = SystemClock.elapsedRealtime();     // Catch: Throwable -> L134
        this.qh = 206;     // Catch: Throwable -> L134
        if (this.kj <= 0) goto L116;
        this.sUS.pvs(this.kj, this.Jd);     // Catch: Throwable -> L134
        this.kj = -1;     // Catch: Throwable -> L134
    L116:
        if (this.CvL == null) goto L120;
        icD(this.Gp);     // Catch: Throwable -> L134
        goto L120
    L109:
        if (this.qh == 207) goto L112;
        if (this.qh != 209) goto L69;
    L120:
        r7 = false;
        goto L121
    }

    public void pvs(final SurfaceHolder r2) {
        if (so() == false) goto L5;
        return;
    L5:
        this.icD = r2;
        pvs(true);
        icD(new AnonymousClass4(this, r2));
    }

    public void pvs(com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r0 = this.dX.iterator();
    L6:
        if (r0.hasNext() == false) goto L12;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r1 = r0.next();
        if (r1 == null) goto L6;
        if (r1.get() != r3) goto L6;
        return;
    L12:
        this.dX.add(new WeakReference(r3));
    }

    public void pvs(final com.bykv.vk.openvk.component.video.api.vG.vG r2) {
        if (so() == false) goto L5;
        return;
    L5:
        this.CvL = r2;
        if (r2 != null) goto L8;
    L14:
        icD(new AnonymousClass5(this, r2));
        return;
    L8:
        if (this.od == true) goto L10;
    L12:
        boolean r0 = false;
    L13:
        this.od = r0;
        goto L14
    L10:
        if (r2.Jd() == true) goto L12;
        r0 = true;
        goto L13
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG.icD
    public void pvs(vG r3) {
        this.qh = 209;
        ZhG.delete(this.OT);
        dyT r4 = this.Ju;
        if (r4 == null) goto L5;
        r4.removeCallbacks(this.Pj);
    L5:
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r5 = this.dX.iterator();
    L7:
        if (r5.hasNext() == false) goto L13;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r0 = r5.next();
        if (r0 == null) goto L7;
        if (r0.get() == null) goto L7;
        r0.get().pvs(this);
        goto L7
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG.pvs
    public void pvs(vG r3, int r4) {
        if (this.sUS == r3) goto L5;
        return;
    L5:
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r5 = this.dX.iterator();
    L7:
        if (r5.hasNext() == false) goto L13;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r0 = r5.next();
        if (r0 == null) goto L7;
        if (r0.get() == null) goto L7;
        r0.get().icD(this, r4);
        goto L7
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG.yiw
    public void pvs(vG r1, int r2, int r3, int r4, int r5) {
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r6 = this.dX.iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r7 = r6.next();
        if (r7 == null) goto L4;
        if (r7.get() == null) goto L4;
        r7.get().pvs(this, r2, r3);
        goto L4
    }

    public void pvs(final boolean r3) {
        if (so() == false) goto L5;
        return;
    L5:
        this.dyT = r3;
        if (this.sUS == null) goto L9;
        this.sUS.pvs(r3);
        return;
    L9:
        dyT r0 = this.Ju;
        if (r0 == null) goto L13;
        r0.post(new AnonymousClass9(this, r3));
        return;
    }

    public void pvs(boolean r3, long r4, boolean r6) {
        if (so() == false) goto L5;
        return;
    L5:
        rCZ();
        this.Gp = r6;
        this.jlb.set(true);
        this.sP = false;
        icD(r6);
        if (r3 == false) goto L8;
        this.kj = r4;
        OT();
    L9:
        dyT r5 = this.Ju;
        if (r5 == null) goto L12;
        r5.removeCallbacks(this.Pj);
        this.Ju.postDelayed(this.Pj, this.gA);
    L12:
        this.ae.countDown();
        return;
    L8:
        icD(r4);
        goto L9
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs
    public boolean pvs() {
        return this.NB;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG.InterfaceC0183vG
    public boolean pvs(vG r3, int r4, int r5) {
        dyT();
        this.qh = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        dyT r6 = this.Ju;
        if (r6 == null) goto L6;
        r6.removeCallbacks(this.Pj);
    L6:
        if (pvs(r4, r5) == false) goto L9;
        ZhG();
    L9:
        if (this.jlb.get() == true) goto L11;
        return true;
    L11:
        this.jlb.set(false);
        com.bykv.vk.openvk.component.video.api.vG.pvs r7 = new com.bykv.vk.openvk.component.video.api.vG.pvs(r4, r5);
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r8 = this.dX.iterator();
    L13:
        if (r8.hasNext() == false) goto L19;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r9 = r8.next();
        if (r9 == null) goto L13;
        if (r9.get() == null) goto L13;
        r9.get().pvs(this, r7);
        goto L13
    L19:
        return true;
    }

    public void qh() {
        if (so() == false) goto L5;
        return;
    L5:
        dyT r0 = this.Ju;
        if (r0 == null) goto L30;
        r0.removeMessages(100);
        this.sP = true;
        if (this.od == true) goto L21;
        if (this.uc == false) goto L12;
    L16:
        dyT r1 = this.Ju;
        if (r1 == null) goto L31;
        r1.sendEmptyMessage(101);
        return;
    L31:
        return;
    L12:
        if (icD(this.CvL) == true) goto L16;
        pvs(new AnonymousClass12(this));
        return;
    L21:
        if (this.NB == false) goto L23;
    L26:
        dyT r2 = this.Ju;
        if (r2 == null) goto L33;
        r2.sendEmptyMessage(101);
        return;
    L33:
        return;
    L23:
        if (icD(this.CvL) == true) goto L26;
        pvs(new AnonymousClass13(this));
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs
    public boolean sUS() {
        if (this.qh == 206) goto L9;
        dyT r0 = this.Ju;
        if (r0 != null) goto L7;
        return false;
    L7:
        if (r0.hasMessages(100) == true) goto L9;
        return false;
    L9:
        if (this.sP == true) goto L15;
        return true;
    L15:
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs
    public boolean so() {
        return this.Wyp;
    }

    public long vA() {
        if (so() == false) goto L6;
        return 0;
    L6:
        if (this.qh != 206) goto L8;
    L13:
        return this.sUS.Mxy();
    L11:
        return 0;
    L8:
        if (this.qh != 207) goto L11;
        goto L11
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG.sUS
    public void vG(vG r3) {
        Iterator<WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs>> r4 = this.dX.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        WeakReference<com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs> r0 = r4.next();
        if (r0 == null) goto L4;
        if (r0.get() == null) goto L4;
        r0.get().pvs(this, true);
        goto L4
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs
    public boolean vG() {
        if (Ju() == false) goto L5;
        return true;
    L5:
        if (sUS() == false) goto L7;
        return true;
    L7:
        if (yiw() == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // com.bykv.vk.openvk.component.video.api.pvs
    public boolean yiw() {
        if (this.qh != 207) goto L5;
    L6:
        dyT r0 = this.Ju;
        if (r0 != null) goto L9;
        return false;
    L9:
        if (r0.hasMessages(100) == true) goto L15;
        return true;
    L15:
        return false;
    L5:
        if (this.sP == true) goto L6;
        return false;
    }

    public SurfaceTexture zM() {
        return this.pvs;
    }
}
