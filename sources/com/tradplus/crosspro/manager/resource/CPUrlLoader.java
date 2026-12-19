package com.tradplus.crosspro.manager.resource;

import com.tradplus.ads.base.network.util.ResourceDownloadBaseUrlLoader;
import com.tradplus.ads.common.task.TPTaskManager;
import com.tradplus.ads.common.task.TPWorker;
import com.tradplus.crosspro.manager.CPResourceManager;
import com.tradplus.crosspro.network.base.CPErrorCode;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CPUrlLoader extends ResourceDownloadBaseUrlLoader {
    private String mPlacementId;

    public CPUrlLoader(String r1, String r2) {
        super(r2);
        this.mPlacementId = r1;
    }

    @Override // com.tradplus.ads.base.network.util.ResourceDownloadBaseUrlLoader
    protected void onErrorAgent(String r1, String r2) {
    }

    @Override // com.tradplus.ads.base.network.util.ResourceDownloadBaseUrlLoader
    protected void onLoadFailedCallback(String r3, String r4) {
        CPUrlLoadManager.getInstance().notifyDownloadFailed(this.mURL, CPErrorCode.get(r3, r4));
    }

    @Override // com.tradplus.ads.base.network.util.ResourceDownloadBaseUrlLoader
    protected void onLoadFinishCallback() {
        CPUrlLoadManager.getInstance().notifyDownloadSuccess(this.mURL);
    }

    @Override // com.tradplus.ads.base.network.util.ResourceDownloadBaseUrlLoader
    protected Map<String, String> onPrepareHeaders() {
        return null;
    }

    @Override // com.tradplus.ads.base.network.util.ResourceDownloadBaseUrlLoader
    protected boolean saveHttpResource(InputStream r3) {
        return CPResourceManager.getInstance().writeToDiskLruCache(this.mURL, r3);
    }

    @Override // com.tradplus.ads.base.network.util.ResourceDownloadBaseUrlLoader
    protected void startWorker(TPWorker r3) {
        TPTaskManager.getInstance().run(r3, 5);
    }
}
