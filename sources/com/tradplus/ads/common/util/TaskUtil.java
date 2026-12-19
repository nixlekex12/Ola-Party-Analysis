package com.tradplus.ads.common.util;

import com.tradplus.ads.base.Const;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.common.SPCacheUtil;

/* JADX INFO: loaded from: classes4.dex */
public class TaskUtil {
    public TaskUtil() {
    }

    public static int getCPUProcessors(int r4) {
        int r0 = SPCacheUtil.getInt(GlobalTradPlus.getInstance().getContext(), Const.SPU_NAME, "pool_core_size", 0);
        if (r0 == 0) goto L11;
    L8:
        if (r0 > 0) goto L10;
        return r4;
    L10:
        return r0;
    L11:
        r0 = DeviceUtils.getCPUProcessors();     // Catch: Exception -> L6
    L7:
        SPCacheUtil.putInt(GlobalTradPlus.getInstance().getContext(), Const.SPU_NAME, "pool_core_size", r0);
    L6:
        r0 = r4;
        goto L7
    }
}
