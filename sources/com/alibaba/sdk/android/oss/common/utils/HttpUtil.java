package com.alibaba.sdk.android.oss.common.utils;

import com.huawei.hms.framework.common.ContainerUtils;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class HttpUtil {
    public HttpUtil() {
    }

    public static String paramToQueryString(Map<String, String> r4, String r5) {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (r4.isEmpty() == true) goto L23;
        StringBuilder r0 = new StringBuilder();
        boolean r1 = true;
        Iterator<Map.Entry<String, String>> r6 = r4.entrySet().iterator();
    L8:
        if (r6.hasNext() == false) goto L17;
        Map.Entry<String, String> r2 = r6.next();
        String r3 = r2.getKey();
        String r7 = r2.getValue();
        if (r1 == true) goto L12;
        r0.append(ContainerUtils.FIELD_DELIMITER);
    L12:
        r0.append(urlEncode(r3, r5));
        if (r7 == null) goto L15;
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(urlEncode(r7, r5));
    L15:
        r1 = false;
        goto L8
    L17:
        return r0.toString();
    L23:
        return null;
    }

    public static String urlEncode(String r1, String r2) {
        if (r1 != null) goto L10;
        return "";
    L10:
        return URLEncoder.encode(r1, r2).replace("+", "%20").replace("*", "%2A").replace("%7E", "~").replace("%2F", "/");
    L7:
        e = move-exception;
        throw new IllegalArgumentException("failed to encode url!", e);
    }
}
