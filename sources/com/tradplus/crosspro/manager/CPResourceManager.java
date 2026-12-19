package com.tradplus.crosspro.manager;

import android.content.Context;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.base.network.util.ResourceDiskCacheManager;
import com.tradplus.ads.common.util.FileUtil;
import com.tradplus.crosspro.manager.resource.CPLoader;
import com.tradplus.crosspro.manager.resource.CPResourceStatus;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class CPResourceManager {
    private static CPResourceManager sInstance;

    private CPResourceManager() {
    }

    public static synchronized CPResourceManager getInstance() {
        monitor-enter(CPResourceManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (sInstance != null) goto L7;
        sInstance = new CPResourceManager();     // Catch: Throwable -> L10
    L7:
        CPResourceManager r1 = sInstance;     // Catch: Throwable -> L10
        monitor-exit(CPResourceManager.class);
        return r1;
    }

    public FileInputStream getInputStream(String r3) {
        String r4 = FileUtil.hashKeyForDisk(r3);
        if (GlobalTradPlus.getInstance().getContext() != null) goto L7;
        return null;
    L7:
        return ResourceDiskCacheManager.getInstance(GlobalTradPlus.getInstance().getContext()).getFileInputStream(1, r4);
    }

    public boolean isExist(CPAdResponse r1) {
        return CPResourceStatus.isExist(r1);
    }

    public void load(Context r3, String r4, CPAdResponse r5, CPLoader.CPLoaderListener r6, String r7) {
        new CPLoader(r4, 90000, r7).load(r3, r5, r6);
    }

    public boolean writeToDiskLruCache(String r3, InputStream r4) {
        if (r3 == null) goto L7;
        if (r4 == null) goto L9;
        String r5 = FileUtil.hashKeyForDisk(r3);
        return ResourceDiskCacheManager.getInstance(GlobalTradPlus.getInstance().getContext()).saveNetworkInputStreamToFile(1, r5, r4);
    L9:
        return false;
    L7:
        return false;
    }
}
