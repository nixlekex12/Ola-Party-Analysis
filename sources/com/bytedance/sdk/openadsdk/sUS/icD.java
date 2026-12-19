package com.bytedance.sdk.openadsdk.sUS;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.NB.mnm;
import com.bytedance.sdk.component.NB.qh;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.jlb;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public class icD<T> implements mnm<T> {
    private final cR Jd;
    private final String icD;
    private final long pvs;
    private final mnm<T> vG;

    public icD(cR r3, String r4, mnm<T> r5) {
        this.pvs = SystemClock.elapsedRealtime();
        this.vG = r5;
        this.Jd = r3;
        this.icD = r4;
    }

    static /* synthetic */ cR icD(icD r0) {
        return r0.Jd;
    }

    static /* synthetic */ String pvs(icD r0) {
        return r0.icD;
    }

    @Override // com.bytedance.sdk.component.NB.mnm
    public void pvs(final int r11, final String r12, @Nullable Throwable r13) {
        mnm<T> r0 = this.vG;
        if (r0 == null) goto L5;
        r0.pvs(r11, r12, r13);
    L5:
        cR r14 = this.Jd;
        if (r14 != null) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(jlb.pvs(r14)) == true) goto L12;
        final long r6 = SystemClock.elapsedRealtime() - this.pvs;
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("load_image_error", false, new AnonymousClass2(this, r6, r11, r12));
        return;
    }

    @Override // com.bytedance.sdk.component.NB.mnm
    public void pvs(qh<T> r11) {
        mnm<T> r0 = this.vG;
        if (r0 == null) goto L6;
        r0.pvs(r11);
    L6:
        if (this.Jd == null) goto L9;
        final long r6 = SystemClock.elapsedRealtime() - this.pvs;
        final int r8 = r11.yiw() / Segment.SHARE_MINIMUM;
        final int r9 = r11.sUS() ? 1 : 0;
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("load_image_success", false, new AnonymousClass1(this, r6, r8, r9));
        return;
    }
}
