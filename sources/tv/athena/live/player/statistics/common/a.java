package tv.athena.live.player.statistics.common;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {

    @NotNull
    private static String a;

    @NotNull
    private static String b;

    @Nullable
    private static Context c;
    public static final a d = null;

    static {
        d = new a();
        a = "-1";
        b = "-1";
    }

    private a() {
    }

    @NotNull
    public final String a() {
        return a;
    }

    @Nullable
    public final Context b() {
        return c;
    }

    @NotNull
    public final String c() {
        return b;
    }

    public final void d(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        a = r2;
    }

    public final void e(@Nullable Context r1) {
        c = r1;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        b = r2;
    }
}
