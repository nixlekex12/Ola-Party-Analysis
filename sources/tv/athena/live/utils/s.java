package tv.athena.live.utils;

import android.os.Looper;

/* JADX INFO: loaded from: classes12.dex */
public class s {
    public static boolean a() {
        if (Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId()) goto L12;
        return false;
    L12:
        return true;
    L13:
        return true;
    }
}
