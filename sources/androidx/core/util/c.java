package androidx.core.util;

import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c {

    @RequiresApi
    static class a {
        @DoNotInline
        static boolean a(Object r0, Object r1) {
            return Objects.equals(r0, r1);
        }

        @DoNotInline
        static int b(Object... r0) {
            return Objects.hash(r0);
        }
    }

    public static boolean a(@Nullable Object r0, @Nullable Object r1) {
        return a.a(r0, r1);
    }

    public static int b(@Nullable Object... r0) {
        return a.b(r0);
    }

    @NonNull
    public static <T> T c(@Nullable T r0) {
        r0.getClass();
        return r0;
    }

    @NonNull
    public static <T> T d(@Nullable T r0, @NonNull String r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(r1);
    }

    @Nullable
    public static String e(@Nullable Object r0, @Nullable String r1) {
        if (r0 != null) goto L4;
        return r1;
    L4:
        return r0.toString();
    }
}
