package com.tradplus.ads.base.network.util;

import android.content.Context;
import android.text.TextUtils;
import com.tradplus.ads.base.Const;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.common.DiskLruCache;
import com.tradplus.ads.common.util.FileUtil;
import com.tradplus.ads.common.util.LogUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class ResourceDiskCacheManager {
    private static final String CUSTOM_DIR = null;
    private static final String INTERNAL_DIR = null;
    private static ResourceDiskCacheManager sIntance;
    private final String TAG;
    private Context mContext;
    ConcurrentHashMap<Integer, DiskLruCache> mFileTypeDiskLruCacheMap;
    private File mSaveFileDirection;

    static {
        INTERNAL_DIR = Const.RESOURCE_HEAD + "_internal_resouce";
        CUSTOM_DIR = Const.RESOURCE_HEAD + "_custom_resouce";
    }

    private ResourceDiskCacheManager(Context r2) {
        this.TAG = getClass().getSimpleName();
        this.mFileTypeDiskLruCacheMap = new ConcurrentHashMap();
        Context r3 = r2.getApplicationContext();
        this.mContext = r3;
        this.mSaveFileDirection = FileUtil.getFileSaveFile(r3);
    }

    private long getCacheMaxSize(int r3) {
        return 104857600;
    }

    public static synchronized ResourceDiskCacheManager getInstance(Context r2) {
        monitor-enter(ResourceDiskCacheManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (sIntance != null) goto L7;
        sIntance = new ResourceDiskCacheManager(r2);     // Catch: Throwable -> L10
    L7:
        ResourceDiskCacheManager r3 = sIntance;     // Catch: Throwable -> L10
        monitor-exit(ResourceDiskCacheManager.class);
        return r3;
    }

    public FileInputStream getFileInputStream(int r7, String r8) {
        String r0 = getSaveDirectory(r7);
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return null;
    L5:
        File r1 = new File(r0);
        if (r1.exists() == true) goto L8;
        r1.mkdirs();
    L8:
        DiskLruCache r2 = this.mFileTypeDiskLruCacheMap.get(Integer.valueOf(r7));
        if (r2 == null) goto L23;
    L13:
        if (r2 != null) goto L25;
    L22:
        return null;
    L25:
        DiskLruCache.Snapshot r9 = r2.get(r8);     // Catch: Exception -> L20
        if (r9 == null) goto L22;
        InputStream r10 = r9.getInputStream(0);     // Catch: Exception -> L20
        if (r10 == null) goto L22;
        return (FileInputStream) r10;
    L20:
        e = move-exception;
        e.printStackTrace();
        goto L22
    L23:
        r2 = DiskLruCache.open(r1, 1, 1, getCacheMaxSize(r7));     // Catch: Throwable -> L12
        this.mFileTypeDiskLruCacheMap.put(Integer.valueOf(r7), r2);     // Catch: Throwable -> L12
    L12:
        TPDataManager.getInstance().isDebugMode();
        goto L13
    }

    public String getSaveDirectory(int r3) {
        String r0 = CUSTOM_DIR;
        if (r3 != 1) goto L7;
        r0 = INTERNAL_DIR;
    L7:
        return new File(this.mSaveFileDirection, r0).getAbsolutePath();
    }

    public boolean isExistFile(int r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return false;
    L7:
        return new File(getSaveDirectory(r3) + File.separator + r4 + ".0").exists();
    }

    public boolean saveNetworkInputStreamToFile(int r8, String r9, InputStream r10) {
        boolean r0 = false;
        if (r9 == null) goto L56;
        if (r10 == null) goto L56;
        String r1 = getSaveDirectory(r8);
        if (TextUtils.isEmpty(r1) == false) goto L9;
        return false;
    L9:
        File r2 = new File(r1);
        if (r2.exists() == true) goto L12;
        r2.mkdirs();
    L12:
        DiskLruCache r3 = this.mFileTypeDiskLruCacheMap.get(Integer.valueOf(r8));
        if (r3 == null) goto L64;
    L17:
        if (r3 == null) goto L56;
        OutputStream r11 = null;
        r11 = null;
        r11 = null;
        r11 = null;
        DiskLruCache.Editor r12 = null;
        DiskLruCache.Snapshot r4 = r3.get(r9);     // Catch: Throwable -> L37 Exception -> L39
        if (r4 != null) goto L29;
        DiskLruCache.Editor r13 = r3.edit(r9);     // Catch: Throwable -> L37 Exception -> L39
        if (r13 != null) goto L70;
    L31:
        LogUtil.ownShow("download end = ");     // Catch: Exception -> L35 Throwable -> L37
        r0 = true;
        if (r11 == null) goto L56;
    L62:
        r11.close();     // Catch: IOException -> L58
        goto L56
    L35:
        e = e;
        DiskLruCache.Editor r6 = r13;
        OutputStream r14 = r11;
        r12 = r6;
    L61:
        LogUtil.ownShow("writeToDiskLruCache - " + e);     // Catch: Throwable -> L51
        if (r12 != null) goto L68;
    L47:
        if (r14 == null) goto L56;
        r11 = r14;
        goto L62
    L68:
        r12.abort();     // Catch: Exception -> L45 Throwable -> L51
    L45:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L51
    L51:
        th = move-exception;
        OutputStream r7 = r14;
        th = th;
        r11 = r7;
    L53:
        if (r11 != null) goto L59;
    L55:
        throw th;
    L59:
        r11.close();     // Catch: IOException -> L57
        goto L55
    L70:
        r11 = r13.newOutputStream(0);     // Catch: Exception -> L35 Throwable -> L37
        byte[] r5 = new byte[2048];     // Catch: Exception -> L35 Throwable -> L37
    L24:
        int r15 = r10.read(r5);     // Catch: Exception -> L35 Throwable -> L37
        if (r15 == (-1)) goto L27;
        r11.write(r5, 0, r15);     // Catch: Exception -> L35 Throwable -> L37
        goto L24
    L27:
        r13.commit();     // Catch: Exception -> L35 Throwable -> L37
        r11.close();     // Catch: Exception -> L35 Throwable -> L37
        goto L31
    L29:
        r4.getInputStream(0).close();     // Catch: Throwable -> L37 Exception -> L39
        r13 = null;
    L39:
        e = e;
        r14 = null;
    L37:
        th = th;
        goto L53
    L64:
        r3 = DiskLruCache.open(r2, 1, 1, getCacheMaxSize(r8));     // Catch: Throwable -> L16
        this.mFileTypeDiskLruCacheMap.put(Integer.valueOf(r8), r3);     // Catch: Throwable -> L16
    L16:
        TPDataManager.getInstance().isDebugMode();
    L56:
        return r0;
    }
}
