package kmm.com.hummer.im._internals.shared;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    private final String b(int r2, String r3) {
        StringBuilder r0 = new StringBuilder();
    L3:
        if (r2 <= 0) goto L5;
        r0.append(r3);
        r2 = r2 - 1;
        goto L3
    L5:
        String r4 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r4, "sb.toString()");
        return r4;
    }

    public final void a(int r12, @NotNull String r13, @NotNull String[][] r14) {
        Intrinsics.checkNotNullParameter(r13, "header");
        Intrinsics.checkNotNullParameter(r14, "fields");
        String r0 = b(((r12 - 4) - r13.length()) / 2, "━");
        StringBuilder r2 = new StringBuilder();
        r2.append(9487);
        r2.append(r0);
        r2.append(' ');
        r2.append(r13);
        r2.append(' ');
        r2.append(r0);
        if ((r13.length() % 2) != 0) goto L5;
        String r15 = "";
    L6:
        r2.append(r15);
        r2.append(9491);
        kmm.com.hummer.im._internals.bridge.h.d(null, r2.toString());
        int r16 = r14.length;
        int r3 = 0;
        int r4 = 0;
    L7:
        if (r3 >= r16) goto L9;
        r4 = Math.max(r4, r14[r3][0].length());
        r3 = r3 + 1;
        goto L7
    L9:
        int r17 = r14.length;
        int r5 = 0;
        int r6 = 0;
    L11:
        if (r5 >= r17) goto L13;
        r6 = Math.max(r6, r14[r5][1].length());
        r5 = r5 + 1;
        goto L11
    L13:
        int r18 = r14.length;
        int r7 = 0;
    L14:
        if (r7 >= r18) goto L16;
        String[] r8 = r14[r7];
        kmm.com.hummer.im._internals.bridge.h.d(null, "┃ " + r8[0] + b(r4 - r8[0].length(), " ") + " : " + b(((r12 - 7) - r4) - r8[1].length(), " ") + r8[1] + " ┃");
        r7 = r7 + 1;
        goto L14
    L16:
        kmm.com.hummer.im._internals.bridge.h.d(null, 9495 + b(r12 - 2, "━") + 9499);
        return;
    L5:
        r15 = "━";
        goto L6
    }
}
