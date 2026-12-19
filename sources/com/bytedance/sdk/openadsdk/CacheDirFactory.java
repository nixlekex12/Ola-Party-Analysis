package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.pvs.icD;
import com.bykv.vk.openvk.component.video.pvs.pvs.pvs.pvs;
import com.bytedance.sdk.component.utils.sUS;
import com.bytedance.sdk.openadsdk.core.mnm;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class CacheDirFactory {
    public static volatile icD MEDIA_CACHE_DIR;
    public static String ROOT_DIR;
    private static String pvs;

    static {
    }

    public CacheDirFactory() {
    }

    public static int getCacheType() {
        return 1;
    }

    public static String getDiskCacheDirPath(String r2) {
        return getRootDir() + File.separator + r2;
    }

    public static icD getICacheDir(int r0) {
        return pvs();
    }

    public static String getImageCacheDir() {
        if (pvs != null) goto L6;
        pvs = getDiskCacheDirPath("image");
    L6:
        return pvs;
    }

    public static String getRootDir() {
        if (TextUtils.isEmpty(ROOT_DIR) == false) goto L5;
        File r0 = sUS.pvs(mnm.pvs(), com.bytedance.sdk.openadsdk.multipro.icD.vG(), "tt_ad");
        if (r0.isFile() == false) goto L10;
        r0.delete();
    L10:
        if (r0.exists() == true) goto L12;
        r0.mkdirs();
    L12:
        String r1 = r0.getAbsolutePath();
        ROOT_DIR = r1;
        return r1;
    L5:
        return ROOT_DIR;
    }

    private static icD pvs() {
        if (MEDIA_CACHE_DIR != null) goto L15;
        monitor-enter(CacheDirFactory.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (MEDIA_CACHE_DIR != null) goto L9;
        pvs r1 = new pvs();     // Catch: Throwable -> L11
        MEDIA_CACHE_DIR = r1;     // Catch: Throwable -> L11
        r1.pvs(getRootDir());     // Catch: Throwable -> L11
        MEDIA_CACHE_DIR.Jd();     // Catch: Throwable -> L11
    L9:
        monitor-exit(CacheDirFactory.class);     // Catch: Throwable -> L11
    L15:
        return MEDIA_CACHE_DIR;
    }
}
