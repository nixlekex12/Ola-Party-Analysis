package com.tradplus.crosspro.manager.resource;

import com.tradplus.crosspro.network.base.CPError;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class CPUrlLoadManager {
    public static final String TAG = "CPUrlLoadManager";
    private static CPUrlLoadManager sInstance;
    private List<CPResourceLoadResult> mResourceLoadResultList;

    public interface CPResourceLoadResult {
        void onResourceLoadFailed(String r1, CPError r2);

        void onResourceLoadSuccess(String r1);
    }

    static {
    }

    private CPUrlLoadManager() {
        this.mResourceLoadResultList = new CopyOnWriteArrayList();
    }

    public static synchronized CPUrlLoadManager getInstance() {
        monitor-enter(CPUrlLoadManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (sInstance != null) goto L7;
        sInstance = new CPUrlLoadManager();     // Catch: Throwable -> L10
    L7:
        CPUrlLoadManager r1 = sInstance;     // Catch: Throwable -> L10
        monitor-exit(CPUrlLoadManager.class);
        return r1;
    }

    public void notifyDownloadFailed(String r3, CPError r4) {
        List<CPResourceLoadResult> r0 = this.mResourceLoadResultList;
        if (r0 == null) goto L8;
        Iterator<CPResourceLoadResult> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        r1.next().onResourceLoadFailed(r3, r4);
        goto L6
    L10:
        return;
    }

    public void notifyDownloadSuccess(String r3) {
        List<CPResourceLoadResult> r0 = this.mResourceLoadResultList;
        if (r0 == null) goto L8;
        Iterator<CPResourceLoadResult> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        r1.next().onResourceLoadSuccess(r3);
        goto L6
    L10:
        return;
    }

    public synchronized void register(CPResourceLoadResult r2) {
        monitor-enter(this);
        this.mResourceLoadResultList.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void unRegister(CPResourceLoadResult r5) {
        monitor-enter(this);
        int r0 = this.mResourceLoadResultList.size();     // Catch: Throwable -> L15
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L10;
        if (r5 == this.mResourceLoadResultList.get(r1)) goto L11;
        r1 = r1 + 1;     // Catch: Throwable -> L15
    L11:
        if (r1 == (-1)) goto L13;
        this.mResourceLoadResultList.remove(r1);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L10:
        r1 = -1;
    L15:
        th = move-exception;
        throw th;
    }
}
