package com.joyy.hagorpc.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class r {

    @NotNull
    public static final r a = null;

    static {
        a = new r();
    }

    private r() {
    }

    @NotNull
    public final String a(@Nullable String r6) {
        if (r6 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == true) goto L23;
        StringBuilder r1 = new StringBuilder(r6);
        int r2 = r1.indexOf("/ikxd_cproxy");
        if (r2 <= 0) goto L12;
        Intrinsics.checkNotNullExpressionValue(r1.delete(r2, r6.length()), "this.delete(startIndex, endIndex)");
    L12:
        int r3 = r1.indexOf("/ymicro/api");
        if (r3 <= 0) goto L15;
        Intrinsics.checkNotNullExpressionValue(r1.delete(r3, r1.length()), "this.delete(startIndex, endIndex)");
    L15:
        int r4 = r1.indexOf("ws:");
        if (r4 != 0) goto L18;
        Intrinsics.checkNotNullExpressionValue(r1.replace(r4, 3, "http:"), "this.replace(startIndex, endIndex, value)");
    L18:
        int r5 = r1.indexOf("wss:");
        if (r5 != 0) goto L21;
        Intrinsics.checkNotNullExpressionValue(r1.replace(r5, 4, "https:"), "this.replace(startIndex, endIndex, value)");
    L21:
        r1.append("/ymicro/api");
        String r7 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "urlBuilder.toString()");
        return r7;
    L23:
        return "";
    L4:
        if (r6.length() == 0) goto L7;
        r0 = false;
        goto L8
    }

    @NotNull
    public final String b(@Nullable String r4, @Nullable String r5) {
        if (r4 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L11;
        return "";
    L11:
        StringBuilder r1 = new StringBuilder(r4);
        int r6 = r1.indexOf("/ikxd_cproxy");
        if (r6 <= 0) goto L14;
        Intrinsics.checkNotNullExpressionValue(r1.delete(r6, r1.length()), "this.delete(startIndex, endIndex)");
    L14:
        int r7 = r1.indexOf("/ymicro/api");
        if (r7 <= 0) goto L17;
        Intrinsics.checkNotNullExpressionValue(r1.delete(r7, r1.length()), "this.delete(startIndex, endIndex)");
    L17:
        r1.append("/ikxd_cproxy?token=" + r5);
        String r8 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "urlBuilder.toString()");
        return r8;
    L4:
        if (r4.length() == 0) goto L7;
        r0 = false;
        goto L8
    }
}
