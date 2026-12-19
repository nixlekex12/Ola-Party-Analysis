package com.bytedance.sdk.openadsdk.dislike;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.ny;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class icD implements ny {
    private boolean Jd;
    private ny.pvs NB;
    private final Context icD;
    public NB pvs;
    private vG vG;

    public icD(Context r2, String r3, List<FilterWord> r4, String r5, String r6) {
        if ((r2 instanceof Activity) == true) goto L5;
        Ju.icD("Dislike Initialization must use activity, please pass in TTAdManager.createAdNative(activity)");
    L5:
        this.icD = r2;
        pvs(r3, r4, r5, r6);
    }

    static /* synthetic */ vG icD(icD r0) {
        return r0.vG;
    }

    static /* synthetic */ ny.pvs pvs(icD r0) {
        return r0.NB;
    }

    private void pvs(String r3, List<FilterWord> r4, String r5, String r6) {
        this.vG = new vG(this.icD, r3, r4, r6);
        NB r7 = new NB(this.icD);
        this.pvs = r7;
        r7.pvs(r3, r5);
        this.pvs.pvs(r6);
        this.pvs.pvs(new AnonymousClass1(this));
        this.vG.pvs(new AnonymousClass2(this));
    }

    private void vG() {
        Context r0 = this.icD;
        if ((r0 instanceof Activity) == true) goto L6;
        return;
    L6:
        if ((!((Activity) r0).isFinishing()) == true) goto L8;
        return;
    L8:
        if (this.pvs.isShowing() == true) goto L12;
        this.pvs.show();
        return;
    }

    static /* synthetic */ void vG(icD r0) {
        r0.vG();
    }

    public boolean icD() {
        return this.Jd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ny
    public void pvs() {
        Context r0 = this.icD;
        if ((r0 instanceof Activity) == true) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        if (this.vG.isShowing() == true) goto L14;
        this.vG.show();
        return;
    L14:
        return;
    L5:
        if (((Activity) r0).isFinishing() == true) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.bytedance.sdk.openadsdk.core.ny
    public void pvs(ny.pvs r1) {
        this.NB = r1;
    }

    public void pvs(String r2) {
        vG r0 = this.vG;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void pvs(String r2, List<FilterWord> r3) {
        this.vG.pvs(r2, r3);
    }

    public void pvs(boolean r1) {
        this.Jd = r1;
    }
}
