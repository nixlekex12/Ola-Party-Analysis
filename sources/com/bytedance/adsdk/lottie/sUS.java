package com.bytedance.adsdk.lottie;

import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class sUS {
    private boolean IP;
    private Map<String, Mxy> Jd;
    private float Ju;
    private List<com.bytedance.adsdk.lottie.vG.vG.Jd> Mxy;
    private Map<String, com.bytedance.adsdk.lottie.vG.vG> NB;
    private Rect Wyp;
    private int bNS;
    private final HashSet<String> icD;
    private float kj;
    private final vA pvs;
    private float qh;
    private List<com.bytedance.adsdk.lottie.vG.sUS> sUS;
    private LongSparseArray<com.bytedance.adsdk.lottie.vG.vG.Jd> so;
    private Map<String, List<com.bytedance.adsdk.lottie.vG.vG.Jd>> vG;
    private SparseArray<com.bytedance.adsdk.lottie.vG.Jd> yiw;

    public sUS() {
        this.pvs = new vA();
        this.icD = new HashSet();
        this.bNS = 0;
    }

    public Rect Jd() {
        return this.Wyp;
    }

    public float Ju() {
        return this.kj - this.qh;
    }

    public List<com.bytedance.adsdk.lottie.vG.vG.Jd> Mxy() {
        return this.Mxy;
    }

    public float NB() {
        return (long) ((Ju() / this.Ju) * 1000.0f);
    }

    public SparseArray<com.bytedance.adsdk.lottie.vG.Jd> Wyp() {
        return this.yiw;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int icD() {
        return this.bNS;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public List<com.bytedance.adsdk.lottie.vG.vG.Jd> icD(String r2) {
        return this.vG.get(r2);
    }

    public void icD(boolean r2) {
        this.pvs.pvs(r2);
    }

    public Map<String, Mxy> kj() {
        return this.Jd;
    }

    public float pvs(float r3) {
        return com.bytedance.adsdk.lottie.sUS.NB.pvs(this.qh, this.kj, r3);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public com.bytedance.adsdk.lottie.vG.vG.Jd pvs(long r2) {
        return this.so.get(r2);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void pvs(int r2) {
        this.bNS += r2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void pvs(Rect r1, float r2, float r3, float r4, List<com.bytedance.adsdk.lottie.vG.vG.Jd> r5, LongSparseArray<com.bytedance.adsdk.lottie.vG.vG.Jd> r6, Map<String, List<com.bytedance.adsdk.lottie.vG.vG.Jd>> r7, Map<String, Mxy> r8, SparseArray<com.bytedance.adsdk.lottie.vG.Jd> r9, Map<String, com.bytedance.adsdk.lottie.vG.vG> r10, List<com.bytedance.adsdk.lottie.vG.sUS> r11) {
        this.Wyp = r1;
        this.qh = r2;
        this.kj = r3;
        this.Ju = r4;
        this.Mxy = r5;
        this.so = r6;
        this.vG = r7;
        this.Jd = r8;
        this.yiw = r9;
        this.NB = r10;
        this.sUS = r11;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void pvs(String r2) {
        this.icD.add(r2);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void pvs(boolean r1) {
        this.IP = r1;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean pvs() {
        return this.IP;
    }

    public Map<String, com.bytedance.adsdk.lottie.vG.vG> qh() {
        return this.NB;
    }

    public float sUS() {
        return this.qh;
    }

    public float so() {
        return this.Ju;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("LottieComposition:\n");
        Iterator<com.bytedance.adsdk.lottie.vG.vG.Jd> r1 = this.Mxy.iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        r0.append(r1.next().pvs("\t"));
        goto L4
    L7:
        return r0.toString();
    }

    public vA vG() {
        return this.pvs;
    }

    public com.bytedance.adsdk.lottie.vG.sUS vG(String r5) {
        int r0 = this.sUS.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        com.bytedance.adsdk.lottie.vG.sUS r2 = this.sUS.get(r1);
        if (r2.pvs(r5) == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L8:
        return null;
    }

    public float yiw() {
        return this.kj;
    }
}
