package com.yy.pushsvc.log;

import android.content.Context;
import android.util.Log;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.util.StringUtil;
import java.io.File;
import java.io.FileWriter;

/* JADX INFO: loaded from: classes10.dex */
public class LogcatHandler implements ILogHandler {
    public LogcatHandler() {
    }

    private FileWriter getWriter(String r7) {
        File r0 = new File(r7);     // Catch: Exception -> L16
        if (r0.exists() == true) goto L5;
        r0.mkdirs();     // Catch: Exception -> L16
    L5:
        File r8 = new File(r0, "pushsvc_log.txt");     // Catch: Exception -> L16
        if (r8.exists() == true) goto L9;
        r8.createNewFile();     // Catch: Exception -> L16
    L9:
        if (r8.length() <= 2097152) goto L14;
        File r1 = new File(r0, "pushsvc_log_bak.txt");     // Catch: Exception -> L16
        if (r1.exists() == false) goto L13;
        r1.delete();     // Catch: Exception -> L16
    L13:
        r8.renameTo(r1);     // Catch: Exception -> L16
        r8.createNewFile();     // Catch: Exception -> L16
    L14:
        return new FileWriter(r8, true);
    L16:
        e = move-exception;
        Log.e("PUSH_SVC_Default", "getWriter fail", e);
        return null;
    }

    private void logInner(Context r3, String r4) {
        Log.i("PUSH_SVC_Default", r4);
        if (StringUtil.isNullOrEmpty(r4) == false) goto L5;
        return;
    L5:
        FileWriter r0 = null;
        r0 = getWriter(AppPushInfo.getLogPath());     // Catch: Throwable -> L14 Exception -> L16
        if (r0 == null) goto L9;
        r0.write(r4);     // Catch: Throwable -> L14 Exception -> L16
        r0.write("\n");     // Catch: Throwable -> L14 Exception -> L16
        r0.flush();     // Catch: Throwable -> L14 Exception -> L16
    L9:
        if (r0 == null) goto L32;
        r0.close();     // Catch: Exception -> L12
        return;
    L32:
        return;
    L16:
        e = move-exception;
        Log.e("PUSH_SVC_Default", "write log fail", e);     // Catch: Throwable -> L14
        if (r0 == null) goto L34;
        r0.close();     // Catch: Exception -> L12
        return;
    L34:
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
        return;
    L14:
        th = move-exception;
        if (r0 != null) goto L30;
    L26:
        throw th;
    L30:
        r0.close();     // Catch: Exception -> L24
    L24:
        e = move-exception;
        e.printStackTrace();
        goto L26
    }

    @Override // com.yy.pushsvc.log.ILogHandler
    public void i(String r2) {
        logInner(YYPush.getInstance().getContext(), r2);
    }
}
