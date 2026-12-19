package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.ny;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BackupView extends PAGFrameLayout {
    protected com.bytedance.sdk.openadsdk.dislike.icD Jd;
    protected int Mxy;
    protected TTDislikeDialogAbstract NB;
    protected boolean Wyp;
    protected Context icD;
    protected String kj;
    private com.bytedance.sdk.openadsdk.icD.yiw pvs;
    protected boolean qh;
    protected String sUS;
    protected int so;
    protected cR vG;
    protected int yiw;

    public BackupView(@NonNull Context r1) {
        super(r1);
        this.sUS = "embeded_ad";
        this.Wyp = true;
        this.qh = true;
        setTag("tt_express_backup_fl_tag_26");
    }

    public BackupView(@NonNull Context r1, String r2) {
        super(r1);
        this.sUS = "embeded_ad";
        this.Wyp = true;
        this.qh = true;
        this.kj = r2;
        setTag("tt_express_backup_fl_tag_26");
    }

    protected String getDescription() {
        if (TextUtils.isEmpty(this.vG.qd()) == true) goto L7;
        return this.vG.qd();
    L7:
        if (TextUtils.isEmpty(this.vG.rW()) == false) goto L9;
        return "";
    L9:
        return this.vG.rW();
    }

    protected String getNameOrSource() {
        cR r0 = this.vG;
        if (r0 != null) goto L6;
        return "";
    L6:
        if (r0.Ca() == null) goto L12;
        if (TextUtils.isEmpty(this.vG.Ca().icD()) == true) goto L12;
        return this.vG.Ca().icD();
    L12:
        if (TextUtils.isEmpty(this.vG.OhP()) == false) goto L14;
        return "";
    L14:
        return this.vG.OhP();
    }

    public float getRealHeight() {
        return Pj.vG(this.icD, this.so);
    }

    public float getRealWidth() {
        return Pj.vG(this.icD, this.yiw);
    }

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    protected String getTitle() {
        if (this.vG.Ca() == null) goto L9;
        if (TextUtils.isEmpty(this.vG.Ca().icD()) == true) goto L9;
        return this.vG.Ca().icD();
    L9:
        if (TextUtils.isEmpty(this.vG.OhP()) == true) goto L13;
        return this.vG.OhP();
    L13:
        if (TextUtils.isEmpty(this.vG.qd()) == false) goto L15;
        return "";
    L15:
        return this.vG.qd();
    }

    protected NativeVideoTsView getVideoView() {
        cR r0 = this.vG;
        if (r0 != null) goto L5;
    L20:
        return null;
    L5:
        if (this.icD == null) goto L20;
        if (cR.NB(r0) == true) goto L21;
    L12:
        NativeVideoTsView r1 = null;
    L14:
        if (cR.NB(this.vG) == false) goto L20;
        if (r1 == null) goto L20;
        if (r1.pvs(0, true, false) == false) goto L20;
        return r1;
    L21:
        r1 = new NativeVideoTsView(this.icD, this.vG, this.sUS, true, false, this.pvs);     // Catch: Throwable -> L11
        r1.setVideoCacheUrl(this.kj);     // Catch: Throwable -> L11
        r1.setControllerStatusCallBack(new AnonymousClass2(this));     // Catch: Throwable -> L11
        r1.setIsAutoPlay(this.Wyp);     // Catch: Throwable -> L11
        r1.setIsQuiet(this.qh);     // Catch: Throwable -> L11
        goto L14
    }

    public void pvs() {
        TTDislikeDialogAbstract r0 = this.NB;
        if (r0 == null) goto L6;
        r0.show();
        return;
    L6:
        com.bytedance.sdk.openadsdk.dislike.icD r1 = this.Jd;
        if (r1 == null) goto L10;
        r1.pvs();
        return;
    L10:
        TTDelegateActivity.pvs(this.vG, null);
    }

    protected void pvs(int r4) {
        this.qh = com.bytedance.sdk.openadsdk.core.mnm.Jd().vG(String.valueOf(this.Mxy));
        int r5 = com.bytedance.sdk.openadsdk.core.mnm.Jd().icD(r4);
        if (3 != r5) goto L6;
        this.Wyp = false;
        return;
    L6:
        int r0 = com.bytedance.sdk.component.utils.mnm.vG(com.bytedance.sdk.openadsdk.core.mnm.pvs());
        if (1 != r5) goto L11;
        if (jlb.Jd(r0) == false) goto L11;
    L26:
        this.Wyp = true;
        return;
    L11:
        if (2 != r5) goto L21;
        if (jlb.NB(r0) == false) goto L15;
    L18:
        this.Wyp = true;
        return;
    L15:
        if (jlb.Jd(r0) == true) goto L18;
        if (jlb.sUS(r0) == true) goto L18;
        return;
    L21:
        if (5 == r5) goto L23;
        return;
    L23:
        if (jlb.Jd(r0) == true) goto L26;
        if (jlb.sUS(r0) == true) goto L26;
    }

    protected void pvs(View r3) {
        cR r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.od() == null) goto L17;
        if (r3 == null) goto L18;
        boolean r1 = true;
        if (this.vG.ZhG() == 1) goto L11;
    L13:
        r1 = false;
    L14:
        pvs(r3, r1);
        return;
    L11:
        if (this.Wyp == false) goto L13;
    L18:
        return;
    }

    protected abstract void pvs(View r1, int r2, com.bytedance.sdk.openadsdk.core.model.IP r3);

    protected void pvs(View r5, boolean r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r6 == false) goto L6;
        Context r0 = this.icD;
        cR r1 = this.vG;
        String r2 = this.sUS;
        com.bytedance.sdk.openadsdk.core.icD.icD r7 = new com.bytedance.sdk.openadsdk.core.icD.pvs(r0, r1, r2, jlb.pvs(r2));
    L7:
        r5.setOnTouchListener(r7);
        r5.setOnClickListener(r7);
        r7.pvs(new AnonymousClass1(this));
        return;
    L6:
        Context r3 = this.icD;
        cR r4 = this.vG;
        String r8 = this.sUS;
        r7 = new com.bytedance.sdk.openadsdk.core.icD.icD(r3, r4, r8, jlb.pvs(r8));
        goto L7
    }

    public void setDislikeInner(ny r2) {
        if ((r2 instanceof com.bytedance.sdk.openadsdk.dislike.icD) == false) goto L6;
        this.Jd = (com.bytedance.sdk.openadsdk.dislike.icD) r2;
        return;
    }

    public void setDislikeOuter(TTDislikeDialogAbstract r3) {
        if (r3 == null) goto L6;
        cR r0 = this.vG;
        if (r0 == null) goto L6;
        r3.setMaterialMeta(r0.HWd(), this.vG.Ayu());
    L6:
        this.NB = r3;
    }

    @Override // android.view.View
    public void setTag(Object r1) {
        super.setTag("tt_express_backup_fl_tag_26");
    }
}
