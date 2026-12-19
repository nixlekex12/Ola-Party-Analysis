package com.xiaomi.mipush.sdk;

import com.facebook.ads.AdError;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;

/* JADX INFO: loaded from: classes4.dex */
public class Constants {
    public static final int[] ASSEMBLE_PUSH_RETRY_DELAY = null;

    static {
        ASSEMBLE_PUSH_RETRY_DELAY = new int[]{AdError.SERVER_ERROR_CODE, 4000, JosStatusCodes.RTN_CODE_COMMON_ERROR};
    }

    public Constants() {
    }

    protected static int a() {
        return com.xiaomi.push.j.a();
    }
}
