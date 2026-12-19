package kotlin.io;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class h {
    public h() {
    }

    private static final int a(String r8) {
        int r0 = kotlin.text.h.g0(r8, File.separatorChar, 0, false, 4, null);
        if (r0 != 0) goto L18;
        if (r8.length() <= 1) goto L16;
        char r1 = r8.charAt(1);
        char r3 = File.separatorChar;
        if (r1 != r3) goto L16;
        int r2 = kotlin.text.h.g0(r8, r3, 2, false, 4, null);
        if (r2 < 0) goto L16;
        int r4 = kotlin.text.h.g0(r8, File.separatorChar, r2 + 1, false, 4, null);
        if (r4 < 0) goto L15;
        return r4 + 1;
    L15:
        return r8.length();
    L16:
        return 1;
    L18:
        if (r0 <= 0) goto L24;
        if (r8.charAt(r0 - 1) != ':') goto L24;
        return r0 + 1;
    L24:
        if (r0 == (-1)) goto L26;
    L29:
        return 0;
    L26:
        if (kotlin.text.h.X(r8, ':', false, 2, null) == false) goto L29;
        return r8.length();
    }

    @NotNull
    public static final e b(@NotNull File r10) {
        Intrinsics.checkNotNullParameter(r10, "<this>");
        String r11 = r10.getPath();
        Intrinsics.checkNotNullExpressionValue(r11, "path");
        int r0 = a(r11);
        String r2 = r11.substring(0, r0);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String…ing(startIndex, endIndex)");
        String r4 = r11.substring(r0);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).substring(startIndex)");
        if (r4.length() != 0) goto L5;
        boolean r12 = true;
    L6:
        if (r12 == false) goto L8;
        List r13 = r.m();
    L14:
        return new e(new File(r2), r13);
    L8:
        List r14 = kotlin.text.h.I0(r4, new char[]{File.separatorChar}, false, 0, 6, null);
        ArrayList r1 = new ArrayList(r.w(r14, 10));
        Iterator r15 = r14.iterator();
    L10:
        if (r15.hasNext() == false) goto L12;
        r1.add(new File((String) r15.next()));
        goto L10
    L12:
        r13 = r1;
        goto L14
    L5:
        r12 = false;
        goto L6
    }
}
