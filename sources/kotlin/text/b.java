package kotlin.text;

import java.nio.charset.Charset;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    @NotNull
    public static final b a = null;

    @JvmField
    @NotNull
    public static final Charset b = null;

    @JvmField
    @NotNull
    public static final Charset c = null;

    @JvmField
    @NotNull
    public static final Charset d = null;

    @JvmField
    @NotNull
    public static final Charset e = null;

    @JvmField
    @NotNull
    public static final Charset f = null;

    @JvmField
    @NotNull
    public static final Charset g = null;

    @Nullable
    private static volatile Charset h;

    @Nullable
    private static volatile Charset i;

    static {
        a = new b();
        Charset r0 = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(r0, "forName(\"UTF-8\")");
        b = r0;
        Charset r1 = Charset.forName("UTF-16");
        Intrinsics.checkNotNullExpressionValue(r1, "forName(\"UTF-16\")");
        c = r1;
        Charset r2 = Charset.forName("UTF-16BE");
        Intrinsics.checkNotNullExpressionValue(r2, "forName(\"UTF-16BE\")");
        d = r2;
        Charset r3 = Charset.forName("UTF-16LE");
        Intrinsics.checkNotNullExpressionValue(r3, "forName(\"UTF-16LE\")");
        e = r3;
        Charset r4 = Charset.forName("US-ASCII");
        Intrinsics.checkNotNullExpressionValue(r4, "forName(\"US-ASCII\")");
        f = r4;
        Charset r5 = Charset.forName("ISO-8859-1");
        Intrinsics.checkNotNullExpressionValue(r5, "forName(\"ISO-8859-1\")");
        g = r5;
    }

    private b() {
    }

    @JvmName
    @NotNull
    public final Charset a() {
        Charset r0 = i;
        if (r0 != null) goto L6;
        Charset r1 = Charset.forName("UTF-32BE");
        Intrinsics.checkNotNullExpressionValue(r1, "forName(\"UTF-32BE\")");
        i = r1;
        return r1;
    L6:
        return r0;
    }

    @JvmName
    @NotNull
    public final Charset b() {
        Charset r0 = h;
        if (r0 != null) goto L6;
        Charset r1 = Charset.forName("UTF-32LE");
        Intrinsics.checkNotNullExpressionValue(r1, "forName(\"UTF-32LE\")");
        h = r1;
        return r1;
    L6:
        return r0;
    }
}
