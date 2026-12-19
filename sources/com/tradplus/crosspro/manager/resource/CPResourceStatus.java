package com.tradplus.crosspro.manager.resource;

import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.base.network.util.ResourceDiskCacheManager;
import com.tradplus.ads.common.util.FileUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CPResourceStatus {
    private static Map<String, Integer> sStateMap;

    static {
        sStateMap = new HashMap();
    }

    public CPResourceStatus() {
    }

    public static boolean isEndCardExist(CPAdResponse r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        List<String> r1 = r6.getUrlList();
        int r2 = r1.size();
        if (r2 <= 0) goto L15;
        int r4 = 0;
    L8:
        if (r4 >= r2) goto L15;
        if (r6.isEndCardUrl(r1.get(r4)) == false) goto L14;
        if (isExist(r1.get(r4)) == true) goto L14;
        return false;
    L14:
        r4 = r4 + 1;
    L15:
        return true;
    }

    public static boolean isExist(CPAdResponse r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        List<String> r6 = r5.getUrlList();
        int r1 = r6.size();
        if (r1 <= 0) goto L13;
        int r3 = 0;
    L8:
        if (r3 >= r1) goto L13;
        if (isExist(r6.get(r3)) == false) goto L11;
        r3 = r3 + 1;
        goto L8
    L11:
        return false;
    L13:
        return true;
    }

    public static boolean isExist(String r2) {
        String r3 = FileUtil.hashKeyForDisk(r2);
        if (GlobalTradPlus.getInstance().getContext() != null) goto L7;
        return false;
    L7:
        return ResourceDiskCacheManager.getInstance(GlobalTradPlus.getInstance().getContext()).isExistFile(1, r3);
    }

    public static boolean isLoading(String r2) {
        Integer r3 = sStateMap.get(r2);
        if (r3 == null) goto L5;
        int r4 = r3.intValue();
    L7:
        if (1 != r4) goto L10;
        return true;
    L10:
        return false;
    L5:
        r4 = 0;
        goto L7
    }

    public static boolean isVideoExist(CPAdResponse r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        List<String> r1 = r6.getUrlList();
        int r2 = r1.size();
        if (r2 <= 0) goto L15;
        int r4 = 0;
    L8:
        if (r4 >= r2) goto L15;
        if (r6.isVideoUrl(r1.get(r4)) == false) goto L14;
        if (isExist(r1.get(r4)) == true) goto L14;
        return false;
    L14:
        r4 = r4 + 1;
    L15:
        return true;
    }

    public static void setState(String r1, int r2) {
        sStateMap.put(r1, Integer.valueOf(r2));
    }
}
