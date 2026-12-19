package com.bykv.vk.openvk.preload.geckox.utils;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class CloseableUtils {
    public CloseableUtils() {
    }

    public static boolean close(Cursor r2) {
        if (r2 != null) goto L10;
        return true;
    L10:
        r2.close();     // Catch: Exception -> L7
        return true;
    L7:
        e = move-exception;
        GeckoLogger.e("gecko-debug-tag", "close:", e);
        return false;
    }

    public static boolean close(SQLiteDatabase r2) {
        if (r2 != null) goto L10;
        return true;
    L10:
        r2.close();     // Catch: Exception -> L7
        return true;
    L7:
        e = move-exception;
        GeckoLogger.e("gecko-debug-tag", "close:", e);
        return false;
    }

    public static boolean close(Closeable r2) {
        if (r2 != null) goto L10;
        return true;
    L10:
        r2.close();     // Catch: IOException -> L7
        return true;
    L7:
        e = move-exception;
        GeckoLogger.e("gecko-debug-tag", "close:", e);
        return false;
    }
}
