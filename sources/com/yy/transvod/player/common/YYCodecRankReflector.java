package com.yy.transvod.player.common;

import com.yy.transvod.player.log.TLog;
import com.yy.videoplayer.codecrank.YYCodecRank;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
public class YYCodecRankReflector {
    private static YYCodecRankReflector mInstance;
    private boolean isLoadYYCodecRank;
    private int mCachesSupportHW264Decode;
    private int mCachesSupportHW265Decode;
    private int mCachesSupportSW265Decode;
    private Object mYYCodecRankInstance;
    private Method methodIsSupportHW264Decode;
    private Method methodIsSupportHW265Decode;
    private Method methodIsSupportSW265Decode;

    static {
    }

    private YYCodecRankReflector() {
        this.mCachesSupportHW265Decode = -1;
        this.mCachesSupportSW265Decode = -1;
        this.mCachesSupportHW264Decode = -1;
        int r1 = YYCodecRank.d;     // Catch: Exception -> L5
        this.isLoadYYCodecRank = true;     // Catch: Exception -> L5
        Method r2 = YYCodecRank.class.getMethod("Instance", new Class[0]);     // Catch: Exception -> L5
        this.methodIsSupportHW265Decode = YYCodecRank.class.getMethod("isSupportHW265Decode", new Class[0]);     // Catch: Exception -> L5
        this.methodIsSupportSW265Decode = YYCodecRank.class.getMethod("isSupportSW265Decode", new Class[]{Integer.TYPE});     // Catch: Exception -> L5
        this.methodIsSupportHW264Decode = YYCodecRank.class.getMethod("isSupportHW264Decode", new Class[0]);     // Catch: Exception -> L5
        this.mYYCodecRankInstance = r2.invoke(null, new Object[0]);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        TLog.error(this, "YYCodecRankReflector : fail " + e.toString());
    }

    public static YYCodecRankReflector Instance() {
        monitor-enter(YYCodecRankReflector.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L7;
        mInstance = new YYCodecRankReflector();     // Catch: Throwable -> L10
    L7:
        YYCodecRankReflector r1 = mInstance;     // Catch: Throwable -> L10
        monitor-exit(YYCodecRankReflector.class);     // Catch: Throwable -> L10
        return r1;
    }

    public boolean isSupportHW264Decode() {
        int r0 = this.mCachesSupportHW264Decode;
        int r1 = 1;
        if (r0 < 0) goto L9;
        if (r0 == 1) goto L28;
        return false;
    L28:
        return true;
    L9:
        if (this.isLoadYYCodecRank == false) goto L24;
        Object r2 = this.mYYCodecRankInstance;
        if (r2 == null) goto L24;
        Method r3 = this.methodIsSupportHW264Decode;
        if (r3 == null) goto L24;
        boolean r4 = Boolean.parseBoolean(String.valueOf(r3.invoke(r2, new Object[0])));     // Catch: Exception -> L21
        TLog.info(this, "isSupportHW264Decode : autoPresetConfig = " + r4);     // Catch: Exception -> L21
        if (r4 == true) goto L19;
        r1 = 0;
    L19:
        this.mCachesSupportHW264Decode = r1;     // Catch: Exception -> L21
        return r4;
    L21:
        e = move-exception;
        TLog.error(this, "isSupportHW264Decode :" + e.toString());
        return false;
    L24:
        boolean r5 = MediaCodecCheckUtil.yyCheckIsSupportHWDecode("video/avc");
        TLog.info(this, "isSupportHW264Decode : defaultConfig = " + r5);
        this.mCachesSupportHW264Decode = r5 ? 1 : 0;
        return r5;
    }

    public boolean isSupportHW265Decode() {
        int r0 = this.mCachesSupportHW265Decode;
        int r1 = 1;
        if (r0 < 0) goto L9;
        if (r0 == 1) goto L28;
        return false;
    L28:
        return true;
    L9:
        if (this.isLoadYYCodecRank == false) goto L24;
        Object r2 = this.mYYCodecRankInstance;
        if (r2 == null) goto L24;
        Method r3 = this.methodIsSupportHW265Decode;
        if (r3 == null) goto L24;
        boolean r4 = Boolean.parseBoolean(String.valueOf(r3.invoke(r2, new Object[0])));     // Catch: Exception -> L21
        TLog.info(this, "isSupportHW265Decode : autoPresetConfig = " + r4);     // Catch: Exception -> L21
        if (r4 == true) goto L19;
        r1 = 0;
    L19:
        this.mCachesSupportHW265Decode = r1;     // Catch: Exception -> L21
        return r4;
    L21:
        e = move-exception;
        TLog.error(this, "isSupportHW265Decode :" + e.toString());
        return false;
    L24:
        boolean r5 = MediaCodecCheckUtil.yyCheckIsSupportHWDecode("video/hevc");
        TLog.info(this, "isSupportHW265Decode : defaultConfig = " + r5);
        this.mCachesSupportHW265Decode = r5 ? 1 : 0;
        return r5;
    }

    public boolean isSupportSW265Decode() {
        int r0 = this.mCachesSupportSW265Decode;
        int r2 = 1;
        if (r0 < 0) goto L8;
        if (r0 != 1) goto L27;
        return true;
    L27:
        return false;
    L8:
        if (this.isLoadYYCodecRank == false) goto L23;
        Object r1 = this.mYYCodecRankInstance;
        if (r1 == null) goto L23;
        Method r3 = this.methodIsSupportSW265Decode;
        if (r3 == null) goto L23;
        boolean r4 = Boolean.parseBoolean(String.valueOf(r3.invoke(r1, new Object[]{1})));     // Catch: Exception -> L20
        TLog.info(this, "isSupportSW265Decode : autoPresetConfig = " + r4);     // Catch: Exception -> L20
        if (r4 == true) goto L18;
        r2 = 0;
    L18:
        this.mCachesSupportSW265Decode = r2;     // Catch: Exception -> L20
        return r4;
    L20:
        e = move-exception;
        TLog.error(this, "isSupportSW265Decode :" + e.toString());
        return false;
    L23:
        this.mCachesSupportSW265Decode = 1;
        return true;
    }
}
