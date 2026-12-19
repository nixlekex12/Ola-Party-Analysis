package com.bytedance.sdk.openadsdk.core.icD;

import android.util.SparseArray;
import android.view.MotionEvent;
import com.bytedance.sdk.openadsdk.core.mnm;

/* JADX INFO: loaded from: classes2.dex */
public class sUS {
    private static float IP = 0.0f;
    private static float Ju = 0.0f;
    public static int Wyp = 8;
    private static float bNS;
    private static float mnm;
    private static long vA;
    public float Jd;
    public int Mxy;
    public long NB;
    private int cR;
    public float icD;
    public SparseArray<vG.pvs> kj;
    public float pvs;
    public boolean qh;
    public long sUS;
    public int so;
    public float vG;
    public int yiw;
    private int zM;

    static {
        if (mnm.pvs() == null) goto L5;
        Wyp = mnm.icD();
    L5:
        Ju = 0.0f;
        IP = 0.0f;
        bNS = 0.0f;
        mnm = 0.0f;
        vA = 0;
    }

    public sUS() {
        this.pvs = -1.0f;
        this.icD = -1.0f;
        this.vG = -1.0f;
        this.Jd = -1.0f;
        this.NB = -1;
        this.sUS = -1;
        this.yiw = -1;
        this.so = -1024;
        this.Mxy = -1;
        this.qh = true;
        this.kj = new SparseArray();
        this.cR = 0;
        this.zM = 0;
    }

    public void pvs(MotionEvent r13) {
        this.so = r13.getDeviceId();
        this.yiw = r13.getToolType(0);
        this.Mxy = r13.getSource();
        int r1 = r13.getActionMasked();
        int r3 = 1;
        if (r1 == 0) goto L30;
        if (r1 != 1) goto L6;
        this.vG = r13.getRawX();
        this.Jd = r13.getRawY();
        this.sUS = System.currentTimeMillis();
        if (Math.abs(this.vG - this.cR) < Wyp) goto L27;
    L28:
        this.qh = false;
    L29:
        int r5 = 3;
    L31:
        this.kj.put(r13.getActionMasked(), new vG.pvs(r5, r13.getSize(), r13.getPressure(), System.currentTimeMillis()));
        return;
    L27:
        if (Math.abs(this.Jd - this.zM) < Wyp) goto L29;
    L6:
        if (r1 == 2) goto L10;
        if (r1 == 3) goto L9;
        r5 = -1;
        goto L31
    L9:
        r5 = 4;
        goto L31
    L10:
        bNS += Math.abs(r13.getX() - Ju);
        mnm += Math.abs(r13.getY() - IP);
        Ju = r13.getX();
        IP = r13.getY();
        if ((System.currentTimeMillis() - vA) <= 200) goto L17;
        float r2 = bNS;
        int r4 = Wyp;
        if (r2 <= r4) goto L15;
    L18:
        this.vG = r13.getRawX();
        this.Jd = r13.getRawY();
        if (Math.abs(this.vG - this.cR) < Wyp) goto L21;
    L22:
        this.qh = false;
    L23:
        r5 = r3;
        goto L31
    L21:
        if (Math.abs(this.Jd - this.zM) < Wyp) goto L23;
    L15:
        if (mnm > r4) goto L18;
    L17:
        r3 = 2;
        goto L18
    L30:
        this.cR = (int) r13.getRawX();
        this.zM = (int) r13.getRawY();
        this.pvs = r13.getRawX();
        this.icD = r13.getRawY();
        this.NB = System.currentTimeMillis();
        this.yiw = r13.getToolType(0);
        this.so = r13.getDeviceId();
        this.Mxy = r13.getSource();
        vA = System.currentTimeMillis();
        this.qh = true;
        r5 = 0;
        goto L31
    }
}
