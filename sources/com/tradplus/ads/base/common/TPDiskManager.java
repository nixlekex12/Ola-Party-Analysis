package com.tradplus.ads.base.common;

import android.os.Environment;
import android.os.StatFs;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.db.StoreManager;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.pushcenter.reqeust.DBStatusRequest;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class TPDiskManager {
    private static TPDiskManager instance;
    private final String TAG;
    private long maxDatabaseSize;

    public TPDiskManager() {
        this.TAG = "TPDiskManager";
        this.maxDatabaseSize = 20971520;
    }

    private void deleteDBFile() {
        File r1 = new File(GlobalTradPlus.getInstance().getContext().getDatabasePath("tradplus.db").getPath());     // Catch: Throwable -> L9
        if (r1.exists() == true) goto L6;
        return;
    L6:
        if (r1.isFile() == false) goto L15;
        r1.delete();     // Catch: Throwable -> L9
        return;
    L15:
        return;
    L9:
        th = move-exception;
        th.printStackTrace();
    }

    public static TPDiskManager getInstance() {
        if (instance != null) goto L15;
        monitor-enter(TPDiskManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new TPDiskManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(TPDiskManager.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    public int checkDatabaseSizeWillDelete(boolean r5) {
        if (checkStorageSize() == false) goto L13;
        if (r5 == false) goto L6;
        StoreManager.clearAll();     // Catch: Throwable -> L8
    L22:
    L10:
        DBStatusRequest r6 = new DBStatusRequest("1");
        TPPushCenter.getInstance().saveEvent(r6);
        return 1;
    L6:
        deleteDBFile();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        th.printStackTrace();
        goto L10
    L13:
        if (getDBSize() > this.maxDatabaseSize) goto L25;
        return 0;
    L25:
        StoreManager.clearAll();     // Catch: Throwable -> L16
    L18:
        DBStatusRequest r7 = new DBStatusRequest("2");
        TPPushCenter.getInstance().saveEvent(r7);
        return 2;
    L16:
        th = move-exception;
        th.printStackTrace();
        goto L18
    }

    public boolean checkStorageSize() {
        long r0 = getStorageAvailableSize() / 5;
        if (r0 > this.maxDatabaseSize) goto L9;
        this.maxDatabaseSize = r0;
        if (10485760 < r0) goto L9;
        TPPushCenter.getInstance().setEnable(false);
        return true;
    L9:
        return false;
    }

    public long getDBSize() {
        File r1 = new File(GlobalTradPlus.getInstance().getContext().getDatabasePath("tradplus.db").getPath());     // Catch: Throwable -> L9
        if (r1.exists() == true) goto L6;
        return 0;
    L6:
        if (r1.isFile() == false) goto L16;
        return r1.length();
    L16:
        return 0;
    L9:
        th = move-exception;
        th.printStackTrace();
        return 0;
    }

    public long getMaxDatabaseSize() {
        return this.maxDatabaseSize;
    }

    public long getStorageAvailableSize() {
        StatFs r0 = new StatFs(Environment.getExternalStorageDirectory().getPath());     // Catch: Throwable -> L5
        return r0.getBlockSize() * ((long) r0.getAvailableBlocks());
    L5:
        th = move-exception;
        th.printStackTrace();
        return 0;
    }

    public void setMaxDatabaseSize(long r4) {
        if (r4 <= this.maxDatabaseSize) goto L5;
        return;
    L5:
        this.maxDatabaseSize = r4;
    }
}
