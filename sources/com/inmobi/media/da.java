package com.inmobi.media;

import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class da {
    @NotNull
    public static final String a(@Nullable Map<String, String> r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.URL);
        if (r9 != null) goto L5;
        return r10;
    L5:
        ha r0 = ha.a;
        r0.a(r9);
        String r11 = r0.a(r9, ContainerUtils.FIELD_DELIMITER);
        StringBuilder r1 = new StringBuilder(r10);
        boolean r3 = true;
        int r2 = r11.length() - 1;
        int r5 = 0;
        boolean r6 = false;
    L6:
        if (r5 > r2) goto L22;
        if (r6 == true) goto L9;
        int r7 = r5;
    L11:
        if (Intrinsics.h(r11.charAt(r7), 32) > 0) goto L13;
        boolean r8 = true;
    L14:
        if (r6 == false) goto L15;
        if (r8 == false) goto L22;
        r2 = r2 - 1;
        goto L6
    L15:
        if (r8 == false) goto L16;
        r5 = r5 + 1;
        goto L6
    L16:
        r6 = true;
        goto L6
    L13:
        r8 = false;
        goto L14
    L9:
        r7 = r2;
    L22:
        if (r11.subSequence(r5, r2 + 1).toString().length() > 0) goto L25;
        r3 = false;
    L25:
        if (r3 == true) goto L27;
    L35:
        String r12 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r12, "finalUrl.toString()");
        return r12;
    L27:
        if (kotlin.text.h.U(r10, "?", false, 2, null) == true) goto L30;
        r1.append("?");
    L30:
        if (kotlin.text.h.y(r10, ContainerUtils.FIELD_DELIMITER, false, 2, null) == false) goto L32;
    L34:
        r1.append(r11);
        goto L35
    L32:
        if (kotlin.text.h.y(r10, "?", false, 2, null) == true) goto L34;
        r1.append(ContainerUtils.FIELD_DELIMITER);
        goto L34
    }

    @NotNull
    public static final String a(@Nullable byte[] r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.length != 0) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == true) goto L17;
        return new String(r3, kotlin.text.b.b);
    L18:
        return "";
    L17:
        return "";
    L7:
        r1 = false;
        goto L8
    }

    public static final boolean a(@NotNull cc<?> r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Map<String, String> r6 = r5.c;
        if (r6 == null) goto L11;
        String r7 = r6.get("Content-Encoding");
        if (r7 == null) goto L11;
        if (kotlin.text.h.U(r7, "gzip", false, 2, null) != true) goto L11;
        return true;
    L11:
        return false;
    }
}
