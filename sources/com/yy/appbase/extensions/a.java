package com.yy.appbase.extensions;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    @NotNull
    public static final String a() {
        com.yy.base.env.l.c r0 = com.yy.base.env.l.p();
        if (r0 != null) goto L5;
    L9:
        com.yy.base.env.l.c r1 = com.yy.base.env.l.o();
        if (r1 != null) goto L12;
        return "";
    L12:
        if (Intrinsics.c("base", r1.j()) == true) goto L16;
        String r2 = r1.u();
        String r3 = "coex.roomId";
    L7:
        Intrinsics.checkNotNullExpressionValue(r2, r3);
        return r2;
    L16:
        return "";
    L5:
        if (Intrinsics.c("base", r0.j()) == true) goto L9;
        r2 = r0.u();
        r3 = "cur.roomId";
        goto L7
    }

    public static final boolean b() {
        if (com.yy.base.utils.g.e() == false) goto L5;
    L8:
        return true;
    L5:
        if (com.yy.base.g.f == true) goto L8;
        return false;
    }

    @NotNull
    public static final String c(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.COLOR);
        if (r6.length() >= 4) goto L5;
        return r6;
    L5:
        int r0 = r6.length();
        if (r0 != 4) goto L8;
        StringBuilder r1 = new StringBuilder();
        String r3 = r6.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String…ing(startIndex, endIndex)");
        r1.append(r3);
        r1.append('0');
        String r7 = r6.substring(1, 4);
    L15:
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String…ing(startIndex, endIndex)");
        r1.append(r7);
        return r1.toString();
    L8:
        if (r0 != 5) goto L10;
        r1 = new StringBuilder();
        String r4 = r6.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String…ing(startIndex, endIndex)");
        r1.append(r4);
        r1.append('0');
        r7 = r6.substring(2, 5);
        goto L15
    L10:
        if (r0 != 7) goto L12;
        r1 = new StringBuilder();
        String r5 = r6.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String…ing(startIndex, endIndex)");
        r1.append(r5);
        r1.append("00");
        r7 = r6.substring(1, 7);
        goto L15
    L12:
        if (r0 == 9) goto L14;
        return r6;
    L14:
        r1 = new StringBuilder();
        String r8 = r6.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String…ing(startIndex, endIndex)");
        r1.append(r8);
        r1.append("00");
        r7 = r6.substring(3, 9);
        goto L15
    }
}
