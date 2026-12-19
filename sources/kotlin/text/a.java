package kotlin.text;

import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class a extends CharsKt__CharJVMKt {
    public a() {
    }

    @SinceKotlin
    @WasExperimental
    public static int e(char r3) {
        int r0 = CharsKt__CharJVMKt.a(r3, 10);
        if (r0 < 0) goto L6;
        return r0;
    L6:
        throw new IllegalArgumentException("Char " + r3 + " is not a decimal digit");
    }

    public static final boolean f(char r2, char r3, boolean r4) {
        if (r2 != r3) goto L6;
        return true;
    L6:
        if (r4 == true) goto L8;
        return false;
    L8:
        char r5 = Character.toUpperCase(r2);
        char r6 = Character.toUpperCase(r3);
        if (r5 != r6) goto L11;
        return true;
    L11:
        if (Character.toLowerCase(r5) == Character.toLowerCase(r6)) goto L16;
        return false;
    L16:
        return true;
    }

    @SinceKotlin
    @NotNull
    public static String g(char r0) {
        return y.a(r0);
    }
}
