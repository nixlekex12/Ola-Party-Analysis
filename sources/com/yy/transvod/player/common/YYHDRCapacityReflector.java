package com.yy.transvod.player.common;

import com.thunder.livesdk.video.ThunderVideoPublishEngineImp;
import com.yy.transvod.player.log.TLog;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes10.dex */
public class YYHDRCapacityReflector {
    public static int ReflectorError = -2;
    private static YYHDRCapacityReflector mInstance;
    private int mCachesDrtPlayEnabled;

    static {
    }

    private YYHDRCapacityReflector() {
        this.mCachesDrtPlayEnabled = -1;
    }

    public static YYHDRCapacityReflector Instance() {
        monitor-enter(YYHDRCapacityReflector.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L7;
        mInstance = new YYHDRCapacityReflector();     // Catch: Throwable -> L10
    L7:
        YYHDRCapacityReflector r1 = mInstance;     // Catch: Throwable -> L10
        monitor-exit(YYHDRCapacityReflector.class);     // Catch: Throwable -> L10
        return r1;
    }

    public int isSupportHDRDecode() {
        int r0 = this.mCachesDrtPlayEnabled;
        int r1 = ReflectorError;
        if (r0 != r1) goto L5;
        return r1;
    L5:
        if (r0 < 0) goto L13;
        return r0;
    L13:
        int r2 = ThunderVideoPublishEngineImp.a;     // Catch: Exception -> L9
        Field r3 = ThunderVideoPublishEngineImp.class.getDeclaredField("sDrtPlayEnabled");     // Catch: Exception -> L9
        r3.setAccessible(true);     // Catch: Exception -> L9
        int r4 = ((Integer) r3.get(null)).intValue();     // Catch: Exception -> L9
        TLog.info(this, "isSupportHDRDecode : " + r4);     // Catch: Exception -> L9
        this.mCachesDrtPlayEnabled = r4;     // Catch: Exception -> L9
    L12:
        return this.mCachesDrtPlayEnabled;
    L9:
        e = move-exception;
        TLog.error(this, "isSupportHDRDecode fail " + e.getMessage());
        this.mCachesDrtPlayEnabled = ReflectorError;
        goto L12
    }
}
