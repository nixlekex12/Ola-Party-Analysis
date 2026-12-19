package com.yy.hiyo.im;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    @NotNull
    public static final g a = null;

    static {
        a = new g();
    }

    private g() {
    }

    private final void b(String r8, String r9, String r10, SpannableStringBuilder r11) {
        if (TextUtils.isEmpty(r8) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r9) == true) goto L13;
        String r1 = r11.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "spannableString.toString()");
        int r0 = kotlin.text.h.h0(r1, r8, 0, false, 6, null);
        if (r0 >= 0) goto L10;
        return;
    L10:
        r11.replace(r0, r8.length() + r0, r9);
        r11.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.f(r10, -16126)), r0, r9.length() + r0, 17);
        return;
    }

    @NotNull
    public final SpannableStringBuilder a(@NotNull ImMessageDBBean r6) {
        Intrinsics.checkNotNullParameter(r6, "it");
        SpannableStringBuilder r0 = new SpannableStringBuilder(r6.getContent());
        if (CommonExtensionsKt.k(r6.getReserve4()) == false) goto L8;
        if (CommonExtensionsKt.k(r6.getReserve5()) == false) goto L8;
        String r1 = r6.getReserve4();
        Intrinsics.checkNotNullExpressionValue(r1, "it.reserve4");
        String r2 = r6.getReserve5();
        Intrinsics.checkNotNullExpressionValue(r2, "it.reserve5");
        String r3 = r6.getToUserName();
        Intrinsics.checkNotNullExpressionValue(r3, "it.toUserName");
        b(r1, r2, r3, r0);
    L8:
        if (CommonExtensionsKt.k(r6.getToUserHeader()) == false) goto L13;
        if (CommonExtensionsKt.k(r6.getTag()) == false) goto L13;
        String r4 = r6.getToUserHeader();
        Intrinsics.checkNotNullExpressionValue(r4, "it.toUserHeader");
        String r5 = r6.getTag();
        Intrinsics.checkNotNullExpressionValue(r5, "it.tag");
        String r7 = r6.getReportTitle();
        Intrinsics.checkNotNullExpressionValue(r7, "it.reportTitle");
        b(r4, r5, r7, r0);
    L13:
        if (CommonExtensionsKt.k(r6.getReportContent()) == true) goto L15;
    L17:
        return r0;
    L15:
        if (CommonExtensionsKt.k(r6.getReportNick()) == false) goto L17;
        String r8 = r6.getReportContent();
        Intrinsics.checkNotNullExpressionValue(r8, "it.reportContent");
        String r9 = r6.getReportNick();
        Intrinsics.checkNotNullExpressionValue(r9, "it.reportNick");
        String r10 = r6.getReportReason();
        Intrinsics.checkNotNullExpressionValue(r10, "it.reportReason");
        b(r8, r9, r10, r0);
        goto L17
    }
}
