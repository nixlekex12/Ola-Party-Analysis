package com.huawei.hms.framework.common.hianalytics;

import com.huawei.hms.framework.common.Logger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public class InitReport {
    private static final int EVENT_LIMIT = 10;
    private static final String TAG = "HaReport";
    private static List<Runnable> eventsToReport;
    private static boolean hasConnectNet;

    static {
        eventsToReport = new CopyOnWriteArrayList();
    }

    public InitReport() {
    }

    static /* synthetic */ void access$000() {
        submitAllEvents();
    }

    public static void enableConnectNet() {
        hasConnectNet = true;
        HianalyticsHelper.getInstance().getReportExecutor().submit(new AnonymousClass1());     // Catch: Throwable -> L5 RejectedExecutionException -> L6
    L11:
        return;
    L6:
        String r1 = "the thread submit has rejectedExecutionException!";
    L7:
        Logger.e(TAG, r1);
        return;
    L5:
        r1 = "the thread submit has fatal error!";
        goto L7
    }

    public static void reportWhenInit(Runnable r2) {
        if (hasConnectNet == false) goto L11;
        HianalyticsHelper.getInstance().getReportExecutor().execute(r2);     // Catch: Throwable -> L6 RejectedExecutionException -> L7
    L18:
        return;
    L7:
        String r3 = "the thread submit has rejectedExecutionException!";
    L8:
        Logger.e(TAG, r3);
        return;
    L6:
        r3 = "the thread submit has fatal error!";
        goto L8
    L11:
        if (eventsToReport.size() <= 10) goto L14;
        Logger.e("TAG", "the event to be report when init exceed the limit!");
        return;
    L14:
        eventsToReport.add(r2);
    }

    private static void submitAllEvents() {
        Iterator<Runnable> r1 = eventsToReport.iterator();     // Catch: Exception -> L9 NullPointerException -> L10 RejectedExecutionException -> L11
    L5:
        if (r1.hasNext() == false) goto L7;
        Runnable r2 = r1.next();     // Catch: Exception -> L9 NullPointerException -> L10 RejectedExecutionException -> L11
        HianalyticsHelper.getInstance().getReportExecutor().submit(r2);     // Catch: Exception -> L9 NullPointerException -> L10 RejectedExecutionException -> L11
        goto L5
    L7:
        eventsToReport.clear();     // Catch: Exception -> L9 NullPointerException -> L10 RejectedExecutionException -> L11
    L17:
        return;
    L10:
        String r3 = "event is null occured";
    L12:
        Logger.e(TAG, r3);
        return;
    L11:
        r3 = "submit failed of rejected execution exception";
    L9:
        r3 = "submit failed because of some exception";
        goto L12
    }
}
