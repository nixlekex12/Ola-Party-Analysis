package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.OT;
import com.bytedance.sdk.openadsdk.core.model.cR;

/* JADX INFO: loaded from: classes2.dex */
public class AdActivity extends Activity {
    private icD pvs;

    public AdActivity() {
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.pvs(this);
        return;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        icD r0 = this.pvs;
        if (r0 != null) goto L6;
        super.onBackPressed();
        return;
    L6:
        r0.Jd();
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r5) {
        super.onCreate(r5);
        com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs r0 = OT.pvs().vG();
        com.bytedance.sdk.openadsdk.apiImpl.icD.icD r1 = OT.pvs().Jd();
        cR r2 = com.bytedance.sdk.openadsdk.component.reward.pvs.icD.pvs(getIntent(), r5, null);
        if (r2 == null) goto L6;
        icD r3 = new icD(this, r2);
        this.pvs = r3;
        r3.pvs(this, r5, r0, r1);
        return;
    L6:
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        icD r0 = this.pvs;
        if (r0 == null) goto L5;
        r0.NB(this);
    L5:
        OT.pvs().pvs(null);
        OT.pvs().pvs(null);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.vG(this);
        return;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.icD(this);
        return;
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(@NonNull Bundle r2) {
        super.onSaveInstanceState(r2);
        icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.pvs(this, r2);
        return;
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.pvs(this);
        return;
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        icD r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.Jd(this);
        return;
    }
}
