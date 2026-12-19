package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.ny;
import com.bytedance.sdk.openadsdk.core.so;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TTDelegateActivity extends TTBaseActivity {
    private static final Map<String, com.bytedance.sdk.openadsdk.core.bannerexpress.pvs.InterfaceC0237pvs> vG = null;
    private ny icD;
    private Intent pvs;

    static {
        vG = Collections.synchronizedMap(new HashMap());
    }

    public TTDelegateActivity() {
    }

    private void icD() {
        Window r0 = getWindow();
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.alpha = 0.0f;
        r0.setAttributes(r1);
    }

    static /* synthetic */ ny pvs(TTDelegateActivity r0) {
        return r0.icD;
    }

    static /* synthetic */ Map pvs() {
        return vG;
    }

    static /* synthetic */ void pvs(TTDelegateActivity r0, String r1) {
        r0.pvs(r1);
    }

    public static void pvs(cR r1, String r2) {
        pvs(r1, r2, null);
    }

    public static void pvs(cR r3, String r4, com.bytedance.sdk.openadsdk.core.bannerexpress.pvs.InterfaceC0237pvs r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        Intent r0 = new Intent(mnm.pvs(), TTDelegateActivity.class);
        r0.addFlags(268435456);
        r0.putExtra("type", 6);
        r0.putExtra("ext_info", r3.HWd());
        r0.putExtra("filter_words", com.bytedance.sdk.openadsdk.tool.pvs.pvs(r3.Ayu()));
        r0.putExtra("creative_info", r3.wjr().toString());
        r0.putExtra("closed_listener_key", r4);
        if (r5 == null) goto L11;
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L9;
        so.icD().pvs(r4, r5);
        goto L11
    L9:
        vG.put(r4, r5);
    L11:
        if (mnm.pvs() == null) goto L14;
        mnm.pvs().startActivity(r0);
        return;
    }

    private void pvs(String r3) {
        Map<String, com.bytedance.sdk.openadsdk.core.bannerexpress.pvs.InterfaceC0237pvs> r0 = vG;
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L11;
        r0.remove(r3);
        if (Ju.Jd() == false) goto L12;
        r0.size();
        return;
    L12:
        return;
    }

    private void pvs(String r8, String r9, final String r10, String r11) {
        if (r9 == null) goto L7;
        if (r8 == null) goto L7;
        if (this.icD != null) goto L7;
        com.bytedance.sdk.openadsdk.dislike.icD r0 = new com.bytedance.sdk.openadsdk.dislike.icD(this, r8, com.bytedance.sdk.openadsdk.tool.pvs.pvs(r9), r11, "other");
        this.icD = r0;
        r0.pvs(r10);
        this.icD.pvs(new AnonymousClass1(this, r10));
    L7:
        ny r12 = this.icD;
        if (r12 == null) goto L11;
        r12.pvs();
        return;
    }

    private void vG() {
        int r0 = this.pvs.getIntExtra("type", 0);
        if (r0 != 1) goto L5;
        return;
    L5:
        if (r0 == 6) goto L8;
        finish();
        return;
    L8:
        String r1 = this.pvs.getStringExtra("ext_info");
        String r2 = this.pvs.getStringExtra("filter_words");
        String r3 = this.pvs.getStringExtra("creative_info");
        pvs(r1, r2, this.pvs.getStringExtra("closed_listener_key"), r3);
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r1) {
        super.onCreate(r1);
        if (com.bytedance.sdk.openadsdk.core.Ju.NB() == true) goto L6;
        finish();
        return;
    L6:
        icD();
        this.pvs = getIntent();
        if (mnm.pvs() != null) goto L10;
        mnm.pvs(this);
        return;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent r2) {
        super.onNewIntent(r2);
        if (mnm.pvs() != null) goto L5;
        mnm.pvs(this);
    L5:
        setIntent(r2);
        this.pvs = r2;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        ny r0 = this.icD;
        if (r0 == null) goto L10;
        if (((com.bytedance.sdk.openadsdk.dislike.icD) r0).pvs == null) goto L10;
        if (((com.bytedance.sdk.openadsdk.dislike.icD) r0).pvs.isShowing() == false) goto L10;
        return;
    L10:
        if (this.pvs == null) goto L13;
        vG();
        return;
    }
}
