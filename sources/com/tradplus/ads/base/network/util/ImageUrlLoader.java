package com.tradplus.ads.base.network.util;

import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.common.task.TPTaskManager;
import com.tradplus.ads.common.task.TPWorker;
import com.tradplus.ads.common.util.FileUtil;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ImageUrlLoader extends ResourceDownloadBaseUrlLoader {
    ResourceEntry entry;
    HttpLoadListener listener;

    public interface HttpLoadListener {
        void onLoadFail(ResourceEntry r1, String r2);

        void onLoadSuccess(ResourceEntry r1);
    }

    public ImageUrlLoader(ResourceEntry r2) {
        super(r2.resourceUrl);
        this.entry = r2;
    }

    @Override // com.tradplus.ads.base.network.util.ResourceDownloadBaseUrlLoader
    protected void onErrorAgent(String r1, String r2) {
    }

    @Override // com.tradplus.ads.base.network.util.ResourceDownloadBaseUrlLoader
    protected void onLoadFailedCallback(String r2, String r3) {
        HttpLoadListener r4 = this.listener;
        if (r4 == null) goto L6;
        r4.onLoadFail(this.entry, r3);
        return;
    }

    @Override // com.tradplus.ads.base.network.util.ResourceDownloadBaseUrlLoader
    protected void onLoadFinishCallback() {
        HttpLoadListener r0 = this.listener;
        if (r0 == null) goto L6;
        r0.onLoadSuccess(this.entry);
        return;
    }

    @Override // com.tradplus.ads.base.network.util.ResourceDownloadBaseUrlLoader
    protected Map<String, String> onPrepareHeaders() {
        return null;
    }

    @Override // com.tradplus.ads.base.network.util.ResourceDownloadBaseUrlLoader
    protected boolean saveHttpResource(InputStream r4) {
        ResourceDiskCacheManager r0 = ResourceDiskCacheManager.getInstance(GlobalTradPlus.getInstance().getContext());
        ResourceEntry r1 = this.entry;
        return r0.saveNetworkInputStreamToFile(r1.resourceType, FileUtil.hashKeyForDisk(r1.resourceUrl), r4);
    }

    public void setListener(HttpLoadListener r1) {
        this.listener = r1;
    }

    @Override // com.tradplus.ads.base.network.util.ResourceDownloadBaseUrlLoader
    protected void startWorker(TPWorker r3) {
        TPTaskManager.getInstance().run(r3, 5);
    }
}
