package tv.athena.util;

import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
@SuppressLint({"StaticFieldLeak"})
public final class g {

    @JvmField
    @Nullable
    public static String a;

    @JvmField
    @NotNull
    public static String b;

    @NotNull
    public static Context c;

    @JvmField
    public static boolean d;

    @JvmField
    public static boolean e;

    @JvmField
    @Nullable
    public static String f;
    public static final g g = null;

    static {
        g = new g();
        a = "";
        b = "";
        e = true;
        f = "";
    }

    private g() {
    }

    @NotNull
    public static final Context b() {
        Context r0 = c;
        if (r0 != null) goto L5;
        Intrinsics.x("sAppContext");
    L5:
        return r0;
    }

    public static final void g(@NotNull Context r1) {
        Intrinsics.g(r1, "<set-?>");
        c = r1;
    }

    @NotNull
    public final g a(@NotNull Context r2) {
        Intrinsics.g(r2, "context");
        c = r2;
        return this;
    }

    @NotNull
    public final g c(boolean r1) {
        d = r1;
        return this;
    }

    @NotNull
    public final g d(boolean r1) {
        e = r1;
        return this;
    }

    @NotNull
    public final g e(@NotNull String r2) {
        Intrinsics.g(r2, "packageName");
        b = r2;
        return this;
    }

    @NotNull
    public final g f(@NotNull String r2) {
        Intrinsics.g(r2, "processName");
        a = r2;
        return this;
    }
}
