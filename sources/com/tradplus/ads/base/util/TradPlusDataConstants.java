package com.tradplus.ads.base.util;

import com.tradplus.ads.pushcenter.utils.PushMessageUtils;

/* JADX INFO: loaded from: classes4.dex */
public class TradPlusDataConstants {
    public static final int CACHEADXTYPE = 0;
    public static final int CACHETRADPLUSCONFIGTYPE = 0;
    public static final int CACHETRADPLUSTYPE = 0;
    public static final int CACHETYPE = 0;
    public static final Integer DEFAULT_REFRESHTIME = null;
    public static final int TRACKTYPE = 0;

    static {
        DEFAULT_REFRESHTIME = -1;
        CACHETRADPLUSTYPE = PushMessageUtils.Type.EV_TRADPLUS.getValue();
        CACHETRADPLUSCONFIGTYPE = PushMessageUtils.Type.EV_TRADPLUS_CONFIG.getValue();
        CACHETYPE = PushMessageUtils.Type.EV_CROSSPRO.getValue();
        TRACKTYPE = PushMessageUtils.Type.EV_TRACK.getValue();
        CACHEADXTYPE = PushMessageUtils.Type.EV_ADX.getValue();
    }

    private TradPlusDataConstants() {
    }
}
