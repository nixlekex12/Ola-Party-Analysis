package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.view.View;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class IP extends com.bytedance.sdk.component.adexpress.icD.pvs<BackupView> {
    private com.bytedance.sdk.component.adexpress.icD.vG Jd;
    private com.bytedance.sdk.component.adexpress.icD.yiw NB;
    private BackupView icD;
    AtomicBoolean pvs;
    private final com.bytedance.sdk.component.adexpress.icD.Ju sUS;
    private final View vG;

    public IP(View r2, ThemeStatusBroadcastReceiver r3, com.bytedance.sdk.component.adexpress.icD.Ju r4) {
        this.pvs = new AtomicBoolean(false);
        this.vG = r2;
        this.sUS = r4;
    }

    private void icD() {
        if (this.pvs.get() == false) goto L5;
        return;
    L5:
        com.bytedance.sdk.component.adexpress.icD.vG r0 = this.Jd;
        boolean r2 = false;
        if (r0 == null) goto L11;
        if (r0.pvs((NativeExpressView) this.vG, 0) == false) goto L11;
        r2 = true;
    L11:
        if (r2 == true) goto L14;
        this.NB.pvs(107, "backup false");
        return;
    L14:
        this.sUS.NB().yiw();
        BackupView r3 = (BackupView) this.vG.findViewWithTag("tt_express_backup_fl_tag_26");
        this.icD = r3;
        if (r3 == null) goto L26;
        com.bytedance.sdk.component.adexpress.icD.IP r1 = new com.bytedance.sdk.component.adexpress.icD.IP();
        BackupView r4 = this.icD;
        float r5 = 0.0f;
        if (r4 != null) goto L19;
        float r6 = 0.0f;
    L20:
        BackupView r7 = this.icD;
        if (r7 == null) goto L24;
        r5 = r7.getRealHeight();
    L24:
        r1.pvs(true);
        r1.pvs(r6);
        r1.icD(r5);
        this.NB.pvs(this.icD, r1);
        return;
    L19:
        r6 = r4.getRealWidth();
        goto L20
    L26:
        this.NB.pvs(107, "backupview is null");
    }

    static /* synthetic */ void pvs(IP r0) {
        r0.icD();
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Jd
    public /* synthetic */ View NB() {
        return pvs();
    }

    public BackupView pvs() {
        return this.icD;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.pvs
    public void pvs(com.bytedance.sdk.component.adexpress.icD.vG r1) {
        this.Jd = r1;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Jd
    public void pvs(com.bytedance.sdk.component.adexpress.icD.yiw r1) {
        this.NB = r1;
        ae.pvs(new AnonymousClass1(this));
    }
}
