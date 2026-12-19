package com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.IP;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;

/* JADX INFO: loaded from: classes2.dex */
public class PAGFeedExpressBackupView extends BackupView {
    private com.bytedance.sdk.openadsdk.apiImpl.feed.pvs Ju;
    private NativeExpressView pvs;

    public PAGFeedExpressBackupView(@NonNull Context r1) {
        super(r1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    protected void pvs(View r2, int r3, IP r4) {
        NativeExpressView r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.pvs(r2, r3, r4);
        return;
    }

    public void pvs(NativeExpressView r3) {
        this.pvs = r3;
        r3.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }

    public void setExtraFuncationHelper(com.bytedance.sdk.openadsdk.apiImpl.feed.pvs r1) {
        this.Ju = r1;
    }
}
