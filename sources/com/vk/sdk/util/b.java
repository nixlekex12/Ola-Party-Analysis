package com.vk.sdk.util;

import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.vk.sdk.api.model.VKAttachments;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static String a(Collection<?> r0, String r1) {
        return TextUtils.join(r1, r0);
    }

    public static String b(Map<String, ?> r1) {
        return c(r1, false);
    }

    public static String c(Map<String, ?> r5, boolean r6) {
        ArrayList r0 = new ArrayList(r5.size());
        Iterator<Map.Entry<String, ?>> r7 = r5.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L13;
        Map.Entry<String, ?> r1 = r7.next();
        Object r2 = r1.getValue();
        if ((r2 instanceof VKAttachments) == false) goto L8;
        r2 = ((VKAttachments) r2).toAttachmentsString();
    L8:
        Object[] r3 = new Object[2];
        r3[0] = r1.getKey();
        String r4 = String.valueOf(r2);
        if (r6 == false) goto L11;
        r4 = Uri.encode(r4);
    L11:
        r3[1] = r4;
        r0.add(String.format("%s=%s", r3));
        goto L4
    L13:
        return a(r0, ContainerUtils.FIELD_DELIMITER);
    }
}
