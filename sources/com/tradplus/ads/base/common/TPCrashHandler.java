package com.tradplus.ads.base.common;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.db.StoreManager;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.pushcenter.utils.SendMessageUtil;
import com.yy.base.taskexecutor.hook.f;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class TPCrashHandler implements Thread.UncaughtExceptionHandler {
    private static TPCrashHandler INSTANCE;
    public CrashHandlerCallback callback;
    private volatile boolean hasInit;
    private Context mContext;
    private Thread.UncaughtExceptionHandler mDefaultHandler;

    public interface CrashHandlerCallback {
        void crashMsg(String r1);
    }

    static {
        INSTANCE = new TPCrashHandler();
    }

    private TPCrashHandler() {
        this.hasInit = false;
    }

    static /* synthetic */ Context access$000(TPCrashHandler r0) {
        return r0.mContext;
    }

    private void clearDB() {
        f.h(new f(new AnonymousClass1(this), "\u200bcom.tradplus.ads.base.common.TPCrashHandler", "com.tradplus.ads.base.common.TPCrashHandler#clearDB"), "\u200bcom.tradplus.ads.base.common.TPCrashHandler").start();
    }

    public static TPCrashHandler getInstance() {
        return INSTANCE;
    }

    private void saveExMessage(String r2) {
        Log.i("CrashHandlerPrint", r2);
        StoreManager.saveKeyEntity("crash_message", r2);
    }

    private void sendEx(final Throwable r4) {
        f.h(new f(new AnonymousClass2(this, r4), "\u200bcom.tradplus.ads.base.common.TPCrashHandler", "com.tradplus.ads.base.common.TPCrashHandler#sendEx"), "\u200bcom.tradplus.ads.base.common.TPCrashHandler").start();
    }

    public String getExMessage() {
        String r1 = StoreManager.getLocalKeyEntity("crash_message");     // Catch: Throwable -> L8
        saveExMessage("");     // Catch: Throwable -> L6
    L11:
        return r1;
    L6:
        Throwable th = th;
    L10:
        th.printStackTrace();
    L8:
        th = move-exception;
        r1 = "";
        th = th;
        goto L10
    }

    public void init(Context r2) {
        if (this.hasInit == false) goto L5;
        return;
    L5:
        this.hasInit = true;
        this.mContext = r2;
        this.mDefaultHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public void pushExMessage() {
        String r0 = getExMessage();     // Catch: Throwable -> L16
        if (TextUtils.isEmpty(r0) == false) goto L6;
        return;
    L6:
        if (r0.toLowerCase(Locale.ENGLISH).contains("tradplus") == true) goto L8;
        return;
    L8:
        if (PrivacyDataInfo.getInstance().getOSVersion() < 19) goto L10;
        byte[] r1 = r0.getBytes(StandardCharsets.UTF_8);     // Catch: Throwable -> L16
    L12:
        if (r1.length < 100000) goto L14;
        r0 = r0.substring(0, 100000);     // Catch: Throwable -> L16
    L14:
        SendMessageUtil.getInstance().sendCrashMessage(this.mContext, r0);     // Catch: Throwable -> L16
        return;
    L10:
        r1 = r0.getBytes("utf-8");     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        Log.i("CrashHandler", "pushExMessage Throwable: " + th.getLocalizedMessage());
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread r6, Throwable r7) {
        JSONArray r0 = new JSONArray();     // Catch: Throwable -> L7
        r0.put(r7.toString());     // Catch: Throwable -> L7
        StackTraceElement[] r1 = r7.getStackTrace();     // Catch: Throwable -> L7
        int r2 = r1.length;     // Catch: Throwable -> L7
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        r0.put(r1[r3].toString());     // Catch: Throwable -> L7
        r3 = r3 + 1;     // Catch: Throwable -> L7
        goto L3
    L5:
        saveExMessage(r0.toString());     // Catch: Throwable -> L7
    L9:
        clearDB();
        sendEx(r7);
        Thread.UncaughtExceptionHandler r4 = this.mDefaultHandler;
        if (r4 == null) goto L12;
        r4.uncaughtException(r6, r7);
        return;
    L12:
        Process.killProcess(Process.myPid());
        System.exit(1);
        return;
    L7:
        th = move-exception;
        th.printStackTrace();
        goto L9
    }
}
