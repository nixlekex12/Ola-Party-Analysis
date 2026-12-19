package tv.athena.util.pref;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public abstract class c {

    @NotNull
    private final SharedPreferences a;

    public c(@NotNull SharedPreferences r2) {
        Intrinsics.g(r2, "mPref");
        this.a = r2;
    }

    @Nullable
    public final String a(@NotNull String r3) {
        Intrinsics.g(r3, "key");
        return this.a.getString(r3, null);
    }

    @Nullable
    public final String b(@NotNull String r2) {
        Intrinsics.g(r2, "key");
        return a(r2);
    }

    public final void c(@NotNull String r2, @NotNull String r3) {
        Intrinsics.g(r2, "key");
        Intrinsics.g(r3, "value");
        this.a.edit().putString(r2, r3).apply();
    }

    public void d(@NotNull String r2, @NotNull String r3) {
        Intrinsics.g(r2, "key");
        Intrinsics.g(r3, "value");
        c(r2, r3);
    }
}
