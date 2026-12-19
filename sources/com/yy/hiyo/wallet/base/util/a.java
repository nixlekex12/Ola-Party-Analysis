package com.yy.hiyo.wallet.base.util;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.resource.file.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a implements b {
    public a() {
    }

    @Override // com.yy.appbase.resource.file.b
    @Nullable
    public String a(@NotNull String r12) {
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.Notification.URL);
        int r1 = -1;
        int r0 = r12.length() - 1;
        boolean r3 = true;
        if (r0 < 0) goto L13;
    L4:
        int r5 = r0 - 1;
        if (r12.charAt(r0) != '/') goto L7;
        boolean r6 = true;
    L8:
        if (r6 == true) goto L15;
        if (r5 < 0) goto L13;
        r0 = r5;
    L15:
        if (r0 > 0) goto L17;
        return "";
    L17:
        String r7 = r12.substring(0, r0);
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String…ing(startIndex, endIndex)");
        int r8 = r7.length() - 1;
        if (r8 < 0) goto L28;
    L19:
        int r9 = r8 - 1;
        if (r7.charAt(r8) != '/') goto L22;
        boolean r10 = true;
    L23:
        if (r10 == true) goto L24;
        if (r9 < 0) goto L28;
        r8 = r9;
        goto L19
    L24:
        r1 = r8;
        goto L28
    L22:
        r10 = false;
    L28:
        if (r1 > 0) goto L30;
        return "";
    L30:
        String r13 = r12.substring(r1 + 1, r0);
        Intrinsics.checkNotNullExpressionValue(r13, "this as java.lang.String…ing(startIndex, endIndex)");
        if (r13.length() == 0) goto L34;
        r3 = false;
    L34:
        if (r3 == false) goto L36;
    L41:
        return "";
    L36:
        if (r13.length() != 32) goto L41;
        if (CommonExtensionsKt.j(r13) == false) goto L41;
        return r13;
    L7:
        r6 = false;
    L13:
        r0 = -1;
        goto L15
    }
}
