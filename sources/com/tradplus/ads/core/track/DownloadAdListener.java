package com.tradplus.ads.core.track;

import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPDownloadAdapterListener;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadAdListener implements TPDownloadAdapterListener {
    private LoadLifecycleCallback callback;
    private TPBaseAdapter mAdapter;

    public DownloadAdListener(LoadLifecycleCallback r1, TPBaseAdapter r2) {
        this.mAdapter = r2;
        this.callback = r1;
    }

    @Override // com.tradplus.ads.base.adapter.TPDownloadAdapterListener
    public void onDownloadFail(long r9, long r11, String r13, String r14) {
        LoadLifecycleCallback r0 = this.callback;
        if (r0 == null) goto L6;
        r0.onDownloadFail(this.mAdapter, r9, r11, r13, r14);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPDownloadAdapterListener
    public void onDownloadFinish(long r9, long r11, String r13, String r14) {
        LoadLifecycleCallback r0 = this.callback;
        if (r0 == null) goto L6;
        r0.onDownloadFinish(this.mAdapter, r9, r11, r13, r14);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPDownloadAdapterListener
    public void onDownloadPause(long r9, long r11, String r13, String r14) {
        LoadLifecycleCallback r0 = this.callback;
        if (r0 == null) goto L6;
        r0.onDownloadPause(this.mAdapter, r9, r11, r13, r14);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPDownloadAdapterListener
    public void onDownloadStart(long r9, long r11, String r13, String r14) {
        LoadLifecycleCallback r0 = this.callback;
        if (r0 == null) goto L6;
        r0.onDownloadStart(this.mAdapter, r9, r11, r13, r14);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPDownloadAdapterListener
    public void onDownloadUpdate(long r11, long r13, String r15, String r16, int r17) {
        LoadLifecycleCallback r1 = this.callback;
        if (r1 == null) goto L6;
        r1.onDownloadUpdate(this.mAdapter, r11, r13, r15, r16, r17);
        return;
    }

    @Override // com.tradplus.ads.base.adapter.TPDownloadAdapterListener
    public void onInstalled(long r9, long r11, String r13, String r14) {
        LoadLifecycleCallback r0 = this.callback;
        if (r0 == null) goto L6;
        r0.onInstalled(this.mAdapter, r9, r11, r13, r14);
        return;
    }
}
