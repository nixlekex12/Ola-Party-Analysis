package com.zing.zalo.zalosdk.auth.internal;

import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class f {
    public static HashMap<String, String> a;

    static {
        a = new HashMap();
    }

    public static String a(Object r2) {
        String r0 = (String) r2;
        if (r0.equals("zalosdk_transaction_timeOut_mess") == false) goto L9;
        String r3 = a.get(r2);
        if (r3 != null) goto L46;
        return "Giao dịch đã quá thời gian cho phép";
    L46:
        return r3;
    L9:
        if (r0.equals("get_status_timeOut") == false) goto L15;
        String r4 = a.get(r2);
        if (r4 != null) goto L47;
        return "30000";
    L47:
        return r4;
    L15:
        if (r0.equals("OAuthCodeParam") == false) goto L21;
        String r5 = a.get(r2);
        if (r5 != null) goto L48;
        return "code";
    L48:
        return r5;
    L21:
        if (r0.equals("zalosdk_no_internet") == false) goto L27;
        String r6 = a.get(r2);
        if (r6 != null) goto L49;
        return "Mạng không ổn định, vui lòng thử lại sau";
    L49:
        return r6;
    L27:
        if (r0.equals("durationTimeForAsync") == false) goto L33;
        String r7 = a.get(r2);
        if (r7 != null) goto L50;
        return "1800000";
    L50:
        return r7;
    L33:
        if (r0.equals("zalosdk_maintance") == false) goto L39;
        String r8 = a.get(r2);
        if (r8 != null) goto L51;
        return "Hệ thống đang bảo trì, bạn vui lòng thử lại sau";
    L51:
        return r8;
    L39:
        if (r0.equals("zalosdk_processing") == false) goto L44;
        String r9 = a.get(r2);
        if (r9 != null) goto L52;
        return "Đang xử lý";
    L52:
        return r9;
    L44:
        return null;
    }
}
