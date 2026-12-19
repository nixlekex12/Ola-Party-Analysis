package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.icD.pvs;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.vG;

/* JADX INFO: loaded from: classes2.dex */
public class PAGVideoMediaView extends PAGMediaView implements pvs.InterfaceC0238pvs {
    private cR Jd;
    private NativeVideoTsView icD;
    private final com.bytedance.sdk.openadsdk.apiImpl.feed.pvs vG;

    public PAGVideoMediaView(Context r1, @Nullable View r2, @Nullable com.bytedance.sdk.openadsdk.apiImpl.feed.pvs r3) {
        super(r1);
        pvs(r2);
        this.vG = r3;
    }

    private boolean icD() {
        NativeVideoTsView r0 = this.icD;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.kj();
    }

    private void pvs() {
        NativeVideoTsView r0 = this.icD;
        if (r0 == null) goto L6;
        r0.IP();
        return;
    }

    private void pvs(View r2) {
        if ((r2 instanceof NativeVideoTsView) == false) goto L6;
        NativeVideoTsView r3 = (NativeVideoTsView) r2;
        this.icD = r3;
        addView(r3, -1, -1);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void close() {
        NativeVideoTsView r0 = this.icD;
        if (r0 == null) goto L6;
        r0.bNS();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.icD.pvs.InterfaceC0238pvs
    public long getVideoProgress() {
        NativeVideoTsView r0 = this.icD;
        if (r0 != null) goto L5;
        return 0;
    L5:
        if (r0.getNativeVideoController() != null) goto L7;
        return 0;
    L7:
        return this.icD.getNativeVideoController().NB();
    }

    public void handleInterruptVideo() {
        if (icD() == true) goto L6;
        pvs();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        vG.pvs(this, this.Jd);
    }

    public void setMaterialMeta(cR r1) {
        this.Jd = r1;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener r2) {
        super.setOnClickListener(r2);
        if ((r2 instanceof pvs) == false) goto L6;
        ((pvs) r2).pvs(this);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void setVideoAdListener(final PAGVideoAdListener r3) {
        com.bytedance.sdk.openadsdk.apiImpl.feed.pvs r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs(new AnonymousClass1(this, r3));
    }
}
