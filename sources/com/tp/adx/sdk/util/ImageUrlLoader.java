package com.tp.adx.sdk.util;

import com.tp.adx.sdk.common.GlobalInner;
import com.tp.adx.sdk.common.task.InnerWorkTaskManager;
import com.tp.adx.sdk.common.task.InnerWorker;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ImageUrlLoader extends ResourceDownloadBaseUrlLoader {
    public ResourceEntry a;
    public HttpLoadListener b;

    public interface HttpLoadListener {
        void onLoadFail(ResourceEntry r1, String r2);

        void onLoadSuccess(ResourceEntry r1);
    }

    public ImageUrlLoader(ResourceEntry r2) {
        super(r2.resourceUrl);
        this.a = r2;
    }

    @Override // com.tp.adx.sdk.util.ResourceDownloadBaseUrlLoader
    public void onErrorAgent(String r1, String r2) {
    }

    @Override // com.tp.adx.sdk.util.ResourceDownloadBaseUrlLoader
    public void onLoadFailedCallback(String r2, String r3) {
        HttpLoadListener r4 = this.b;
        if (r4 == null) goto L6;
        r4.onLoadFail(this.a, r3);
        return;
    }

    @Override // com.tp.adx.sdk.util.ResourceDownloadBaseUrlLoader
    public void onLoadFinishCallback() {
        HttpLoadListener r0 = this.b;
        if (r0 == null) goto L6;
        r0.onLoadSuccess(this.a);
        return;
    }

    @Override // com.tp.adx.sdk.util.ResourceDownloadBaseUrlLoader
    public Map<String, String> onPrepareHeaders() {
        return null;
    }

    @Override // com.tp.adx.sdk.util.ResourceDownloadBaseUrlLoader
    public boolean saveHttpResource(InputStream r4) {
        ResourceDiskCacheManager r0 = ResourceDiskCacheManager.getInstance(GlobalInner.getInstance().getContext());
        ResourceEntry r1 = this.a;
        return r0.saveNetworkInputStreamToFile(r1.resourceType, FileUtil.hashKeyForDisk(r1.resourceUrl), r4);
    }

    public void setListener(HttpLoadListener r1) {
        this.b = r1;
    }

    @Override // com.tp.adx.sdk.util.ResourceDownloadBaseUrlLoader
    public void startWorker(InnerWorker r3) {
        InnerWorkTaskManager.getInstance().run(r3, 5);
    }
}
