package com.bytedance.sdk.component.NB.vG;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.sdk.component.NB.IP;
import com.bytedance.sdk.component.NB.Mxy;
import com.bytedance.sdk.component.NB.Wyp;
import com.bytedance.sdk.component.NB.mnm;
import com.bytedance.sdk.component.NB.qh;
import com.bytedance.sdk.component.NB.uc;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class vG implements Mxy {
    private int CvL;
    private boolean Gp;
    private boolean IP;
    private String Jd;
    private volatile boolean Ju;
    private int Mxy;
    private mnm NB;
    private int OT;
    private com.bytedance.sdk.component.NB.so Wyp;
    private com.bytedance.sdk.component.NB.vG.pvs ZhG;
    private ExecutorService ae;
    private boolean bNS;
    private Queue<com.bytedance.sdk.component.NB.Jd.Mxy> cR;
    private int dX;
    private com.bytedance.sdk.component.NB.icD dyT;
    private boolean gA;
    private String icD;
    private IP jlb;
    private WeakReference<ImageView> kj;
    private uc mnm;
    private sUS ny;
    Future<?> pvs;
    private int qh;
    private com.bytedance.sdk.component.NB.yiw rCZ;
    private ImageView.ScaleType sUS;
    private int so;
    private boolean uc;
    private int vA;
    private String vG;
    private Bitmap.Config yiw;
    private final Handler zM;

    public static class icD implements Wyp {
        private String IP;
        private String Jd;
        private boolean Ju;
        private int Mxy;
        private ImageView.ScaleType NB;
        private boolean OT;
        private int Wyp;
        private com.bytedance.sdk.component.NB.icD bNS;
        private int cR;
        private ImageView icD;
        private boolean kj;
        private sUS mnm;
        private IP ny;
        private mnm pvs;
        private uc qh;
        private ExecutorService rCZ;
        private Bitmap.Config sUS;
        private int so;
        private boolean uc;
        private com.bytedance.sdk.component.NB.so vA;
        private String vG;
        private int yiw;
        private int zM;

        public icD(sUS r2) {
            this.Mxy = 1;
            this.Wyp = 5;
            this.mnm = r2;
        }

        static /* synthetic */ sUS IP(icD r0) {
            return r0.mnm;
        }

        static /* synthetic */ ImageView.ScaleType Jd(icD r0) {
            return r0.NB;
        }

        static /* synthetic */ boolean Ju(icD r0) {
            return r0.Ju;
        }

        static /* synthetic */ int Mxy(icD r0) {
            return r0.Wyp;
        }

        static /* synthetic */ Bitmap.Config NB(icD r0) {
            return r0.sUS;
        }

        static /* synthetic */ com.bytedance.sdk.component.NB.icD OT(icD r0) {
            return r0.bNS;
        }

        static /* synthetic */ uc Wyp(icD r0) {
            return r0.qh;
        }

        static /* synthetic */ com.bytedance.sdk.component.NB.so bNS(icD r0) {
            return r0.vA;
        }

        static /* synthetic */ ExecutorService cR(icD r0) {
            return r0.rCZ;
        }

        static /* synthetic */ mnm icD(icD r0) {
            return r0.pvs;
        }

        static /* synthetic */ boolean kj(icD r0) {
            return r0.kj;
        }

        static /* synthetic */ int mnm(icD r0) {
            return r0.zM;
        }

        static /* synthetic */ String ny(icD r0) {
            return r0.IP;
        }

        static /* synthetic */ String pvs(icD r0) {
            return r0.Jd;
        }

        static /* synthetic */ String qh(icD r0) {
            return r0.vG;
        }

        static /* synthetic */ IP rCZ(icD r0) {
            return r0.ny;
        }

        static /* synthetic */ int sUS(icD r0) {
            return r0.yiw;
        }

        static /* synthetic */ int so(icD r0) {
            return r0.Mxy;
        }

        static /* synthetic */ boolean uc(icD r0) {
            return r0.OT;
        }

        static /* synthetic */ int vA(icD r0) {
            return r0.cR;
        }

        static /* synthetic */ ImageView vG(icD r0) {
            return r0.icD;
        }

        static /* synthetic */ int yiw(icD r0) {
            return r0.so;
        }

        static /* synthetic */ boolean zM(icD r0) {
            return r0.uc;
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Wyp Jd(int r1) {
            this.cR = r1;
            return this;
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Wyp NB(int r1) {
            this.zM = r1;
            return this;
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Wyp icD(int r1) {
            this.so = r1;
            return this;
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Wyp icD(String r1) {
            this.IP = r1;
            return this;
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Mxy pvs(ImageView r2) {
            this.icD = r2;
            return vG.Jd(new vG(this, null));
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Mxy pvs(mnm r2) {
            this.pvs = r2;
            return vG.Jd(new vG(this, null));
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Mxy pvs(mnm r1, int r2) {
            this.Wyp = r2;
            return pvs(r1);
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Wyp pvs(int r1) {
            this.yiw = r1;
            return this;
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Wyp pvs(Bitmap.Config r1) {
            this.sUS = r1;
            return this;
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Wyp pvs(ImageView.ScaleType r1) {
            this.NB = r1;
            return this;
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Wyp pvs(com.bytedance.sdk.component.NB.so r1) {
            this.vA = r1;
            return this;
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Wyp pvs(uc r1) {
            this.qh = r1;
            return this;
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Wyp pvs(String r1) {
            this.vG = r1;
            return this;
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Wyp pvs(boolean r1) {
            this.Ju = r1;
            return this;
        }

        @Override // com.bytedance.sdk.component.NB.Wyp
        public Wyp vG(int r1) {
            this.Mxy = r1;
            return this;
        }

        public Wyp vG(String r1) {
            this.Jd = r1;
            return this;
        }
    }

    private class pvs implements mnm {
        private mnm icD;
        final /* synthetic */ vG pvs;

        public pvs(vG r1, mnm r2) {
            this.pvs = r1;
            this.icD = r2;
        }

        static /* synthetic */ mnm pvs(pvs r0) {
            return r0.icD;
        }

        private boolean pvs(ImageView r3) {
            if (r3 == null) goto L10;
            Object r4 = r3.getTag(1094453505);
            if (r4 == null) goto L10;
            if (r4.equals(vG.Wyp(this.pvs)) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.bytedance.sdk.component.NB.mnm
        public void pvs(final int r3, final String r4, final Throwable r5) {
            if (vG.Mxy(this.pvs) != 5) goto L6;
            vG.yiw(this.pvs).post(new AnonymousClass3(this, r3, r4, r5));
            return;
        L6:
            mnm r0 = this.icD;
            if (r0 == null) goto L10;
            r0.pvs(r3, r4, r5);
            return;
        }

        @Override // com.bytedance.sdk.component.NB.mnm
        public void pvs(final qh r5) {
            final ImageView r0 = (ImageView) vG.NB(this.pvs).get();
            if (r0 != null) goto L5;
        L28:
            if (vG.so(this.pvs) == null) goto L21;
            if ((r5.icD() instanceof Bitmap) == false) goto L21;
            Bitmap r1 = vG.so(this.pvs).pvs((Bitmap) r5.icD());     // Catch: Throwable -> L19
            if (r1 == null) goto L21;
            r5.pvs(r1);     // Catch: Throwable -> L19
        L21:
            if (vG.Mxy(this.pvs) != 5) goto L24;
            vG.yiw(this.pvs).postAtFrontOfQueue(new AnonymousClass2(this, r5));
            return;
        L24:
            mnm r2 = this.icD;
            if (r2 == null) goto L30;
            r2.pvs(r5);
            return;
        L30:
            return;
        L5:
            if (vG.sUS(this.pvs) == 3) goto L28;
            if (pvs(r0) == false) goto L28;
            if ((r5.icD() instanceof Bitmap) == false) goto L28;
            final Bitmap r3 = (Bitmap) r5.icD();
            vG.yiw(this.pvs).post(new AnonymousClass1(this, r0, r3));
            goto L28
        }
    }

    private vG(icD r3) {
        this.cR = new LinkedBlockingQueue();
        this.zM = new Handler(Looper.getMainLooper());
        this.uc = true;
        this.icD = icD.pvs(r3);
        this.NB = new pvs(this, icD.icD(r3));
        this.kj = new WeakReference(icD.vG(r3));
        this.sUS = icD.Jd(r3);
        this.yiw = icD.NB(r3);
        this.so = icD.sUS(r3);
        this.Mxy = icD.yiw(r3);
        this.qh = icD.so(r3);
        this.vA = icD.Mxy(r3);
        this.mnm = icD.Wyp(r3);
        this.dyT = pvs(r3);
        if (TextUtils.isEmpty(icD.qh(r3)) == true) goto L5;
        icD(icD.qh(r3));
        pvs(icD.qh(r3));
    L5:
        this.IP = icD.kj(r3);
        this.bNS = icD.Ju(r3);
        this.ny = icD.IP(r3);
        this.Wyp = icD.bNS(r3);
        this.CvL = icD.mnm(r3);
        this.dX = icD.vA(r3);
        this.ae = icD.cR(r3);
        this.Gp = icD.zM(r3);
        this.gA = icD.uc(r3);
        this.jlb = icD.rCZ(r3);
        this.cR.add(new com.bytedance.sdk.component.NB.Jd.vG());
    }

    /* synthetic */ vG(icD r1, AnonymousClass1 r2) {
        this(r1);
    }

    static /* synthetic */ Mxy Jd(vG r0) {
        return r0.ZhG();
    }

    static /* synthetic */ int Mxy(vG r0) {
        return r0.vA;
    }

    static /* synthetic */ WeakReference NB(vG r0) {
        return r0.kj;
    }

    static /* synthetic */ String Wyp(vG r0) {
        return r0.vG;
    }

    private Mxy ZhG() {
        sUS r0 = this.ny;     // Catch: Exception -> L21
        ExecutorService r1 = null;
        if (r0 != null) goto L9;
        mnm r2 = this.NB;     // Catch: Exception -> L21
        if (r2 == null) goto L7;
        r2.pvs(1005, "not init !", null);     // Catch: Exception -> L21
    L7:
        return this;
    L9:
        if (this.ae != null) goto L11;
        r1 = r0.sUS();     // Catch: Exception -> L21
    L11:
        Runnable r3 = new AnonymousClass1(this);     // Catch: Exception -> L21
        if (this.gA == false) goto L14;
        r3.run();     // Catch: Exception -> L21
    L23:
        return this;
    L14:
        ExecutorService r4 = this.ae;     // Catch: Exception -> L21
        if (r4 == null) goto L18;
        Future<?> r5 = r4.submit(r3);     // Catch: Exception -> L21
    L17:
        this.pvs = r5;     // Catch: Exception -> L21
        goto L23
    L18:
        if (r1 == null) goto L23;
        r5 = r1.submit(r3);     // Catch: Exception -> L21
    L21:
        e = move-exception;
        Log.e("ImageRequest", e.getMessage());
        goto L23
    }

    static /* synthetic */ Queue icD(vG r0) {
        return r0.cR;
    }

    private com.bytedance.sdk.component.NB.icD pvs(icD r2) {
        if (icD.OT(r2) == null) goto L7;
        return icD.OT(r2);
    L7:
        if (TextUtils.isEmpty(icD.ny(r2)) == true) goto L11;
        return com.bytedance.sdk.component.NB.vG.pvs.pvs.pvs(new File(icD.ny(r2)));
    L11:
        return com.bytedance.sdk.component.NB.vG.pvs.pvs.yiw();
    }

    private void pvs(int r2, String r3, Throwable r4) {
        new com.bytedance.sdk.component.NB.Jd.so(r2, r3, r4).pvs(this);
        this.cR.clear();
    }

    static /* synthetic */ void pvs(vG r0, int r1, String r2, Throwable r3) {
        r0.pvs(r1, r2, r3);
    }

    static /* synthetic */ boolean pvs(vG r0) {
        return r0.Ju;
    }

    static /* synthetic */ int sUS(vG r0) {
        return r0.qh;
    }

    static /* synthetic */ com.bytedance.sdk.component.NB.so so(vG r0) {
        return r0.Wyp;
    }

    static /* synthetic */ uc vG(vG r0) {
        return r0.mnm;
    }

    static /* synthetic */ Handler yiw(vG r0) {
        return r0.zM;
    }

    public boolean IP() {
        return this.bNS;
    }

    @Override // com.bytedance.sdk.component.NB.Mxy
    public ImageView.ScaleType Jd() {
        return this.sUS;
    }

    public boolean Ju() {
        return this.IP;
    }

    public mnm Mxy() {
        return this.NB;
    }

    @Override // com.bytedance.sdk.component.NB.Mxy
    public String NB() {
        return this.vG;
    }

    public IP OT() {
        return this.jlb;
    }

    public String Wyp() {
        return this.Jd;
    }

    public boolean bNS() {
        return this.uc;
    }

    public com.bytedance.sdk.component.NB.vG.pvs cR() {
        return this.ZhG;
    }

    @Override // com.bytedance.sdk.component.NB.Mxy
    public int icD() {
        return this.so;
    }

    public void icD(String r3) {
        WeakReference<ImageView> r0 = this.kj;
        if (r0 != null) goto L5;
    L7:
        this.vG = r3;
        return;
    L5:
        if (r0.get() == null) goto L7;
        this.kj.get().setTag(1094453505, r3);
        goto L7
    }

    public int kj() {
        return this.qh;
    }

    public com.bytedance.sdk.component.NB.yiw mnm() {
        return this.rCZ;
    }

    public String ny() {
        return NB() + kj();
    }

    @Override // com.bytedance.sdk.component.NB.Mxy
    public String pvs() {
        return this.icD;
    }

    public void pvs(int r1) {
        this.OT = r1;
    }

    public void pvs(com.bytedance.sdk.component.NB.vG.pvs r1) {
        this.ZhG = r1;
    }

    public void pvs(com.bytedance.sdk.component.NB.yiw r1) {
        this.rCZ = r1;
    }

    public void pvs(String r1) {
        this.Jd = r1;
    }

    public void pvs(boolean r1) {
        this.uc = r1;
    }

    public boolean pvs(com.bytedance.sdk.component.NB.Jd.Mxy r2) {
        if (this.Ju == false) goto L7;
        return false;
    L7:
        return this.cR.add(r2);
    }

    public Bitmap.Config qh() {
        return this.yiw;
    }

    public boolean rCZ() {
        return this.Gp;
    }

    @Override // com.bytedance.sdk.component.NB.Mxy
    public Bitmap.Config sUS() {
        return this.yiw;
    }

    public int so() {
        return this.CvL;
    }

    public com.bytedance.sdk.component.NB.icD uc() {
        return this.dyT;
    }

    public int vA() {
        return this.OT;
    }

    @Override // com.bytedance.sdk.component.NB.Mxy
    public int vG() {
        return this.Mxy;
    }

    public int yiw() {
        return this.dX;
    }

    public sUS zM() {
        return this.ny;
    }
}
