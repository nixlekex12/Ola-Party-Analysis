package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class dyT {
    public static void pvs(com.bytedance.sdk.openadsdk.core.model.cR r2, Double r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.Wby() == null) goto L25;
        Map<String, Object> r0 = r2.Wby();
        Object r4 = r2.Wby().get("sdk_bidding_type");     // Catch: Throwable -> L17
        if (r4 != null) goto L9;
        return;
    L9:
        if (Integer.parseInt(r4.toString()) != 2) goto L22;
        String r5 = (String) r0.get("nurl");     // Catch: Throwable -> L17
        if (TextUtils.isEmpty(r5) == true) goto L23;
        if (r3 == null) goto L15;
        r5 = r5.replace("${AUCTION_BID_TO_WIN}", String.valueOf(r3));     // Catch: Throwable -> L17
    L15:
        com.bytedance.sdk.openadsdk.core.mnm.vG().pvs(r5);     // Catch: Throwable -> L17
        return;
    L23:
        return;
    L22:
        return;
    L17:
        com.bytedance.sdk.component.utils.Ju.icD("report Win error");
        return;
    }

    public static void pvs(com.bytedance.sdk.openadsdk.core.model.cR r2, Double r3, String r4, String r5) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.Wby() == null) goto L29;
        Map<String, Object> r0 = r2.Wby();
        Object r6 = r2.Wby().get("sdk_bidding_type");     // Catch: Throwable -> L21
        if (r6 != null) goto L9;
        return;
    L9:
        if (Integer.parseInt(r6.toString()) != 2) goto L26;
        String r7 = (String) r0.get("lurl");     // Catch: Throwable -> L21
        if (TextUtils.isEmpty(r7) == true) goto L27;
        if (r3 == null) goto L15;
        r7 = r7.replace("${AUCTION_PRICE}", String.valueOf(r3));     // Catch: Throwable -> L21
    L15:
        if (r4 == null) goto L17;
        r7 = r7.replace("${AUCTION_LOSS}", r4);     // Catch: Throwable -> L21
    L17:
        if (r5 == null) goto L19;
        r7 = r7.replace("${AUCTION_WINNER}", r5);     // Catch: Throwable -> L21
    L19:
        com.bytedance.sdk.openadsdk.core.mnm.vG().pvs(r7);     // Catch: Throwable -> L21
        return;
    L27:
        return;
    L26:
        return;
    L21:
        com.bytedance.sdk.component.utils.Ju.icD("report Loss error");
        return;
    }
}
