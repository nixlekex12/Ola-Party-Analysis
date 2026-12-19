package com.yy.pushsvc.util;

import android.text.TextUtils;
import android.util.Log;
import com.yy.pushsvc.BuildConfig;
import com.yy.pushsvc.log.ILogHandler;
import com.yy.pushsvc.log.LogcatHandler;
import com.yy.pushsvc.simplify.AppPushInfo;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: classes10.dex */
public class PushLog implements Runnable {
    private static volatile PushLog inst;
    private volatile ILogHandler defaultHandler;
    private volatile ILogHandler logHandler;
    private final SimpleDateFormat mDateFormat;
    private String mLastIgnoreMsg;
    public BlockingDeque<String> mPending;

    static {
    }

    private PushLog() {
        this.mPending = new LinkedBlockingDeque();
        this.logHandler = null;
        this.defaultHandler = null;
        this.mDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH);
        PushThreadPool.getPool().execute(this);
    }

    private ILogHandler getDefault() {
        if (this.defaultHandler != null) goto L8;
        if (StringUtil.isNullOrEmpty(AppPushInfo.getLogPath()) == true) goto L8;
        this.defaultHandler = new LogcatHandler();
    L8:
        return this.defaultHandler;
    }

    public static PushLog inst() {
        if (inst != null) goto L15;
        monitor-enter(PushLog.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (inst != null) goto L9;
        inst = new PushLog();     // Catch: Throwable -> L11
    L9:
        monitor-exit(PushLog.class);     // Catch: Throwable -> L11
    L15:
        return inst;
    }

    private void log(String r12, String r13) {
    L9:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        if (StringUtil.isNullOrEmpty(r12) == false) goto L6;
        String r14 = String.format("%s [%s-%s] %s", new Object[]{this.mDateFormat.format(new Date()), "PUSH_SVC", BuildConfig.VERSION_NAME, r13});     // Catch: Exception -> L9
    L7:
        this.mPending.offer(r14);     // Catch: Exception -> L9
        return;
    L6:
        r14 = String.format("%s [%s-%s][%s] %s", new Object[]{this.mDateFormat.format(new Date()), "PUSH_SVC", BuildConfig.VERSION_NAME, r12, r13});     // Catch: Exception -> L9
        goto L7
    }

    private boolean logDispatch(String r3) {
        ILogHandler r0 = this.logHandler;
        if (r0 != null) goto L5;
        r0 = getDefault();
    L5:
        if (r0 == null) goto L7;
        r0.i(r3);
        return true;
    L7:
        if (TextUtils.equals(this.mLastIgnoreMsg, r3) == true) goto L9;
        this.mLastIgnoreMsg = r3;
        Log.e("PUSH_SVC", r3);
    L9:
        Log.e("PUSH_SVC", "call log no handler");
        return false;
    }

    public void e(String r2, String r3, Throwable r4) {
        log(r2, r3 + ":" + Log.getStackTraceString(r4));
    }

    public void i(String r1, String r2) {
        log(r1, r2);
    }

    public void log(String r2) {
        log("", r2);
    }

    @Override // java.lang.Runnable
    public void run() {
    L7:
        String r0 = this.mPending.take();     // Catch: Throwable -> L6
        if (logDispatch(r0) == true) goto L7;
        this.mPending.offerFirst(r0);     // Catch: Throwable -> L6
        Thread.sleep(1000);     // Catch: Throwable -> L6
    }

    public void setLogHandler(ILogHandler r1) {
        this.logHandler = r1;
    }
}
