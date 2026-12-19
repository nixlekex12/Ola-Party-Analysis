package kotlin.text;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class StringsKt__IndentKt extends i {
    public StringsKt__IndentKt() {
    }

    private static final Function1<String, String> b(final String r1) {
        if (r1.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return StringsKt__IndentKt$getIndentFunction$1.INSTANCE;
    L9:
        return new StringsKt__IndentKt$getIndentFunction$2(r1);
    L5:
        r0 = false;
        goto L6
    }

    private static final int c(String r4) {
        int r0 = r4.length();
        int r1 = 0;
    L4:
        if (r1 >= r0) goto L9;
        if ((!CharsKt__CharJVMKt.b(r4.charAt(r1))) == true) goto L10;
        r1 = r1 + 1;
    L10:
        if (r1 == (-1)) goto L12;
        return r1;
    L12:
        return r4.length();
    L9:
        r1 = -1;
        goto L10
    }

    @NotNull
    public static final String d(@NotNull String r14, @NotNull String r15) {
        Intrinsics.checkNotNullParameter(r14, "<this>");
        Intrinsics.checkNotNullParameter(r15, "newIndent");
        List<String> r0 = StringsKt__StringsKt.q0(r14);
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((!h.C((String) r3)) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        ArrayList r4 = new ArrayList(kotlin.collections.r.w(r1, 10));
        Iterator r5 = r1.iterator();
    L10:
        if (r5.hasNext() == false) goto L12;
        r4.add(Integer.valueOf(c((String) r5.next())));
        goto L10
    L12:
        Integer r6 = (Integer) kotlin.collections.r.x0(r4);
        int r7 = 0;
        if (r6 == null) goto L15;
        int r8 = r6.intValue();
    L16:
        int r16 = r14.length() + (r15.length() * r0.size());
        Function1<String, String> r17 = b(r15);
        int r9 = kotlin.collections.r.o(r0);
        ArrayList r10 = new ArrayList();
        Iterator<T> r11 = r0.iterator();
    L18:
        if (r11.hasNext() == false) goto L37;
        Object r12 = r11.next();
        int r13 = r7 + 1;
        if (r7 >= 0) goto L22;
        kotlin.collections.r.v();
    L22:
        String r18 = (String) r12;
        if (r7 == 0) goto L26;
        if (r7 == r9) goto L26;
    L28:
        String r19 = h.l1(r18, r8);
        if (r19 == null) goto L34;
        String r20 = r17.invoke(r19);
        if (r20 == null) goto L34;
        r18 = r20;
    L34:
        if (r18 == null) goto L36;
        r10.add(r18);
    L36:
        r7 = r13;
    L26:
        if (h.C(r18) == false) goto L28;
        r18 = null;
        goto L34
    L37:
        String r110 = ((StringBuilder) kotlin.collections.r.p0(r10, new StringBuilder(r16), "\n", null, null, 0, null, null, 124, null)).toString();
        Intrinsics.checkNotNullExpressionValue(r110, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return r110;
    L15:
        r8 = 0;
        goto L16
    }

    @NotNull
    public static final String e(@NotNull String r21, @NotNull String r22, @NotNull String r23) {
        Intrinsics.checkNotNullParameter(r21, "<this>");
        Intrinsics.checkNotNullParameter(r22, "newIndent");
        Intrinsics.checkNotNullParameter(r23, "marginPrefix");
        if ((!h.C(r23)) == false) goto L40;
        List<String> r0 = StringsKt__StringsKt.q0(r21);
        int r8 = r21.length() + (r22.length() * r0.size());
        Function1<String, String> r9 = b(r22);
        int r10 = kotlin.collections.r.o(r0);
        ArrayList r11 = new ArrayList();
        Iterator<T> r1 = r0.iterator();
        int r2 = 0;
    L6:
        if (r1.hasNext() == false) goto L37;
        Object r3 = r1.next();
        int r13 = r2 + 1;
        if (r2 >= 0) goto L10;
        kotlin.collections.r.v();
    L10:
        String r14 = (String) r3;
        String r15 = null;
        if (r2 == 0) goto L14;
        if (r2 == r10) goto L14;
    L16:
        int r4 = r14.length();
        int r5 = 0;
    L18:
        if (r5 >= r4) goto L23;
        if ((!CharsKt__CharJVMKt.b(r14.charAt(r5))) == true) goto L21;
        r5 = r5 + 1;
        goto L18
    L21:
        int r6 = r5;
    L24:
        if (r6 == (-1)) goto L29;
        int r17 = r6;
        if (h.O(r14, r23, r6, false, 4, null) == false) goto L29;
        int r7 = r17 + r23.length();
        Intrinsics.f(r14, "null cannot be cast to non-null type java.lang.String");
        r15 = r14.substring(r7);
        Intrinsics.checkNotNullExpressionValue(r15, "this as java.lang.String).substring(startIndex)");
    L29:
        if (r15 == null) goto L34;
        String r12 = r9.invoke(r15);
        if (r12 == null) goto L34;
        r14 = r12;
    L34:
        if (r14 == null) goto L36;
        r11.add(r14);
    L36:
        r2 = r13;
        goto L6
    L23:
        r6 = -1;
    L14:
        if (h.C(r14) == false) goto L16;
        r14 = null;
        goto L34
    L37:
        String r16 = ((StringBuilder) kotlin.collections.r.p0(r11, new StringBuilder(r8), "\n", null, null, 0, null, null, 124, null)).toString();
        Intrinsics.checkNotNullExpressionValue(r16, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return r16;
    L40:
        throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
    }

    @IntrinsicConstEvaluation
    @NotNull
    public static String f(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return d(r1, "");
    }

    @IntrinsicConstEvaluation
    @NotNull
    public static final String g(@NotNull String r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "marginPrefix");
        return e(r1, "", r2);
    }

    public static /* synthetic */ String h(String r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
    L6:
        return g(r0, r1);
    }
}
