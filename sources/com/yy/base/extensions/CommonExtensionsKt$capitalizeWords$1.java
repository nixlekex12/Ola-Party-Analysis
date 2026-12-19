package com.yy.base.extensions;

import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
final class CommonExtensionsKt$capitalizeWords$1 extends Lambda implements Function1<String, CharSequence> {
    public static final CommonExtensionsKt$capitalizeWords$1 INSTANCE = null;

    static {
        INSTANCE = new CommonExtensionsKt$capitalizeWords$1();
    }

    CommonExtensionsKt$capitalizeWords$1() {
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final CharSequence invoke2(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "it");
        String r7 = r6.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (r7.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L13;
        StringBuilder r1 = new StringBuilder();
        char r2 = r7.charAt(0);
        if (Character.isLowerCase(r2) == false) goto L10;
        Locale r3 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r3, "getDefault()");
        String r4 = CharsKt.c(r2, r3);
    L11:
        r1.append(r4);
        String r8 = r7.substring(1);
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).substring(startIndex)");
        r1.append(r8);
        return r1.toString();
    L10:
        r4 = String.valueOf(r2);
        goto L11
    L13:
        return r7;
    L5:
        r0 = false;
        goto L6
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ CharSequence invoke(String r1) {
        return invoke2(r1);
    }
}
