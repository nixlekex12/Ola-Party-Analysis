package com.bytedance.sdk.openadsdk.core.icD;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.settings.kj;

/* JADX INFO: loaded from: classes2.dex */
public abstract class vG implements View.OnClickListener, View.OnTouchListener {
    private static float Jd = 0.0f;
    private static long NB = 0;
    protected static int gA = 8;
    private static float icD;
    private static float pvs;
    private static float vG;
    protected int CvL;
    protected int Gp;
    protected float OT;
    public SparseArray<pvs> Pj;
    protected float ZhG;
    protected int ae;
    protected long dX;
    protected View dx;
    protected long dyT;
    protected boolean jlb;
    protected float ny;
    protected float rCZ;
    private int sUS;
    private int yiw;

    public static class pvs {
        public long Jd;
        public double icD;
        public int pvs;
        public double vG;

        public pvs(int r1, double r2, double r4, long r6) {
            this.pvs = r1;
            this.icD = r2;
            this.vG = r4;
            this.Jd = r6;
        }
    }

    static {
        if (mnm.pvs() == null) goto L5;
        gA = mnm.icD();
    L5:
        pvs = 0.0f;
        icD = 0.0f;
        vG = 0.0f;
        Jd = 0.0f;
        NB = 0;
    }

    public vG() {
        this.rCZ = -1.0f;
        this.OT = -1.0f;
        this.ny = -1.0f;
        this.ZhG = -1.0f;
        this.dyT = -1;
        this.dX = -1;
        this.CvL = -1;
        this.Gp = -1024;
        this.ae = -1;
        this.jlb = true;
        this.Pj = new SparseArray();
        this.sUS = 0;
        this.yiw = 0;
    }

    private boolean pvs(View r7, Point r8) {
        if ((r7 instanceof ViewGroup) == false) goto L25;
        ViewGroup r0 = (ViewGroup) r7;
        int r2 = 0;
    L6:
        if (r2 >= r0.getChildCount()) goto L25;
        View r3 = r0.getChildAt(r2);
        if (icD.vG(r3) == true) goto L9;
        if (pvs(r3, r8) == true) goto L23;
        r2 = r2 + 1;
        goto L6
    L23:
        return true;
    L9:
        int[] r1 = new int[2];
        r3.getLocationOnScreen(r1);
        if (r7.isShown() == false) goto L20;
        int r9 = r8.x;
        int r4 = r1[0];
        if (r9 < r4) goto L20;
        if (r9 > (r4 + r3.getWidth())) goto L20;
        int r10 = r8.y;
        int r11 = r1[1];
        if (r10 < r11) goto L20;
        if (r10 > (r11 + r3.getHeight())) goto L20;
        return true;
    L20:
        return false;
    L25:
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r10) {
        if (kj.pvs() == true) goto L5;
        return;
    L5:
        pvs(r10, this.rCZ, this.OT, this.ny, this.ZhG, this.Pj, this.jlb);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r13, MotionEvent r14) {
        this.Gp = r14.getDeviceId();
        this.CvL = r14.getToolType(0);
        this.ae = r14.getSource();
        int r1 = r14.getActionMasked();
        if (r1 == 0) goto L37;
        if (r1 != 1) goto L6;
        this.ny = r14.getRawX();
        this.ZhG = r14.getRawY();
        this.dX = System.currentTimeMillis();
        if (Math.abs(this.ny - this.sUS) < gA) goto L27;
    L28:
        this.jlb = false;
    L29:
        Point r2 = new Point((int) this.ny, (int) this.ZhG);
        if (r13 != null) goto L32;
    L36:
        int r5 = 3;
    L38:
        this.Pj.put(r14.getActionMasked(), new pvs(r5, r14.getSize(), r14.getPressure(), System.currentTimeMillis()));
        return false;
    L32:
        if (icD.vG(r13) == true) goto L36;
        if (pvs((View) r13.getParent(), r2) == false) goto L36;
        return true;
    L27:
        if (Math.abs(this.ZhG - this.yiw) < gA) goto L29;
    L6:
        if (r1 == 2) goto L10;
        if (r1 == 3) goto L9;
        r5 = -1;
        goto L38
    L9:
        r5 = 4;
        goto L38
    L10:
        vG += Math.abs(r14.getX() - pvs);
        Jd += Math.abs(r14.getY() - icD);
        pvs = r14.getX();
        icD = r14.getY();
        if ((System.currentTimeMillis() - NB) <= 200) goto L17;
        float r3 = vG;
        int r4 = gA;
        if (r3 <= r4) goto L15;
    L16:
        int r6 = 1;
    L18:
        this.ny = r14.getRawX();
        this.ZhG = r14.getRawY();
        if (Math.abs(this.ny - this.sUS) < gA) goto L21;
    L22:
        this.jlb = false;
    L23:
        r5 = r6;
        goto L38
    L21:
        if (Math.abs(this.ZhG - this.yiw) < gA) goto L23;
    L15:
        if (Jd > r4) goto L16;
    L17:
        r6 = 2;
        goto L18
    L37:
        this.sUS = (int) r14.getRawX();
        this.yiw = (int) r14.getRawY();
        this.rCZ = r14.getRawX();
        this.OT = r14.getRawY();
        this.dyT = System.currentTimeMillis();
        this.CvL = r14.getToolType(0);
        this.Gp = r14.getDeviceId();
        this.ae = r14.getSource();
        NB = System.currentTimeMillis();
        this.jlb = true;
        this.dx = r13;
        com.bytedance.sdk.openadsdk.core.NB.vG.pvs(r14);
        r5 = 0;
        goto L38
    }

    protected abstract void pvs(View r1, float r2, float r3, float r4, float r5, SparseArray<pvs> r6, boolean r7);

    public boolean yiw() {
        return this.jlb;
    }
}
