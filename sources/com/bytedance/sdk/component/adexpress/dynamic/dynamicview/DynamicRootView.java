package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.vG.sUS;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.adexpress.icD.IP;
import com.bytedance.sdk.component.adexpress.icD.Ju;
import com.bytedance.sdk.component.adexpress.icD.qh;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class DynamicRootView extends FrameLayout implements com.bytedance.sdk.component.adexpress.dynamic.Jd, com.bytedance.sdk.component.adexpress.theme.pvs {
    private int IP;
    private qh Jd;
    private int Ju;
    private ViewGroup Mxy;
    private DynamicBaseWidget NB;
    private int Wyp;
    private Ju bNS;
    private Map<Integer, String> cR;
    boolean icD;
    private com.bytedance.sdk.component.adexpress.dynamic.NB kj;
    private Context mnm;
    protected final IP pvs;
    private List<com.bytedance.sdk.component.adexpress.dynamic.vG> qh;
    private com.bytedance.sdk.component.adexpress.dynamic.NB.pvs sUS;
    private com.bytedance.sdk.component.adexpress.dynamic.icD so;
    private String vA;
    public View vG;
    private ThemeStatusBroadcastReceiver yiw;

    public DynamicRootView(Context r2, ThemeStatusBroadcastReceiver r3, boolean r4, Ju r5, com.bytedance.sdk.component.adexpress.dynamic.NB.pvs r6) {
        super(r2);
        this.qh = new ArrayList();
        this.Ju = 0;
        this.IP = 0;
        this.mnm = r2;
        IP r7 = new IP();
        this.pvs = r7;
        r7.pvs(2);
        this.sUS = r6;
        r6.pvs(this);
        this.yiw = r3;
        r3.pvs(this);
        this.icD = r4;
        this.bNS = r5;
    }

    private void pvs(ViewGroup r1, so r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        ViewGroup r3 = (ViewGroup) r1.getParent();
        if (r3 != null) goto L7;
        return;
    L7:
        if (r2.ZhG() == false) goto L13;
        r3.setClipChildren(false);
        r3.setClipToPadding(false);
        ViewGroup r4 = (ViewGroup) r3.getParent();
        if (r4 == null) goto L14;
        r4.setClipChildren(false);
        r4.setClipToPadding(false);
        return;
    L14:
        return;
    }

    private void pvs(so r2) {
        com.bytedance.sdk.component.adexpress.dynamic.vG.NB r3 = r2.Wyp();
        if (r3 != null) goto L5;
        return;
    L5:
        sUS r4 = r3.NB();
        if (r4 != null) goto L8;
        return;
    L8:
        this.pvs.icD(r4.LEC());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd
    public void d_() {
        this.kj.pvs();     // Catch: Exception -> L4
        return;
    }

    public String getBgColor() {
        return this.vA;
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.cR;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.NB.pvs getDynamicClickListener() {
        return this.sUS;
    }

    public int getLogoUnionHeight() {
        return this.Ju;
    }

    public qh getRenderListener() {
        return this.Jd;
    }

    public Ju getRenderRequest() {
        return this.bNS;
    }

    public int getScoreCountWithIcon() {
        return this.IP;
    }

    public ViewGroup getTimeOut() {
        return this.Mxy;
    }

    public List<com.bytedance.sdk.component.adexpress.dynamic.vG> getTimeOutListener() {
        return this.qh;
    }

    public int getTimedown() {
        return this.Wyp;
    }

    public DynamicBaseWidget pvs(so r5, ViewGroup r6, int r7) {
        if (r5 != null) goto L5;
        return null;
    L5:
        List<so> r1 = r5.qh();
        DynamicBaseWidget r2 = com.bytedance.sdk.component.adexpress.dynamic.pvs.icD.pvs(this.mnm, this, r5);
        if ((r2 instanceof DynamicUnKnowView) == true) goto L8;
        pvs(r5);
        r2.vG();
        if (r6 == null) goto L16;
        r6.addView(r2);
        pvs(r6, r5);
    L16:
        if (r1 != null) goto L18;
    L25:
        return null;
    L18:
        if (r1.size() <= 0) goto L25;
        Iterator<so> r8 = r1.iterator();
    L22:
        if (r8.hasNext() == false) goto L24;
        pvs(r8.next(), r2, r7);
        goto L22
    L24:
        return r2;
    L8:
        if (r7 != 3) goto L10;
        int r9 = TJ.FLAG_FORCESSE3;
    L11:
        pvs(r9, "unknow widget");
        return null;
    L10:
        r9 = 118;
        goto L11
    }

    public void pvs(double r2, double r4, double r6, double r8, float r10) {
        this.pvs.vG(r2);
        this.pvs.Jd(r4);
        this.pvs.NB(r6);
        this.pvs.sUS(r8);
        this.pvs.pvs(r10);
        this.pvs.icD(r10);
        this.pvs.vG(r10);
        this.pvs.Jd(r10);
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.pvs
    public void pvs(int r2) {
        DynamicBaseWidget r0 = this.NB;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs(r2);
    }

    public void pvs(int r3, String r4) {
        this.pvs.pvs(false);
        this.pvs.icD(r3);
        this.pvs.pvs(r4);
        this.Jd.pvs(this.pvs);
    }

    public void pvs(so r3, int r4) {
        this.NB = pvs(r3, this, r4);
        this.pvs.pvs(true);
        this.pvs.pvs(this.NB.NB);
        this.pvs.icD(this.NB.sUS);
        this.pvs.pvs(this.vG);
        this.Jd.pvs(this.pvs);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd
    public void pvs(CharSequence r5, int r6, int r7, boolean r8) {
        int r1 = 0;
    L4:
        if (r1 >= this.qh.size()) goto L13;
        if (this.qh.get(r1) == null) goto L12;
        com.bytedance.sdk.component.adexpress.dynamic.vG r2 = this.qh.get(r1);
        boolean r3 = true;
        if (r6 == 1) goto L11;
        r3 = false;
    L11:
        r2.pvs(r5, r3, r7, r8);
    L12:
        r1 = r1 + 1;
        goto L4
    }

    public void setBgColor(String r1) {
        this.vA = r1;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> r1) {
        this.cR = r1;
    }

    public void setDislikeView(View r2) {
        this.sUS.icD(r2);
    }

    public void setLogoUnionHeight(int r1) {
        this.Ju = r1;
    }

    public void setMuteListener(com.bytedance.sdk.component.adexpress.dynamic.icD r1) {
        this.so = r1;
    }

    public void setRenderListener(qh r2) {
        this.Jd = r2;
        this.sUS.pvs(r2);
    }

    public void setScoreCountWithIcon(int r1) {
        this.IP = r1;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd
    public void setSoundMute(boolean r2) {
        com.bytedance.sdk.component.adexpress.dynamic.icD r0 = this.so;
        if (r0 == null) goto L6;
        r0.setSoundMute(r2);
        return;
    }

    public void setTimeOut(ViewGroup r1) {
        this.Mxy = r1;
    }

    public void setTimeOutListener(com.bytedance.sdk.component.adexpress.dynamic.vG r2) {
        this.qh.add(r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Jd
    public void setTimeUpdate(int r2) {
        this.kj.setTimeUpdate(r2);
    }

    public void setTimedown(int r1) {
        this.Wyp = r1;
    }

    public void setVideoListener(com.bytedance.sdk.component.adexpress.dynamic.NB r1) {
        this.kj = r1;
    }
}
