package tv.athena.live.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class m {
    private static final String a = "athlive";
    public static final a b = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a(@NotNull Context r3, @NotNull String r4, boolean r5) {
            Intrinsics.g(r3, "context");
            Intrinsics.g(r4, "key");
            return r3.getSharedPreferences(m.a(), 0).getBoolean(r4, r5);
        }

        @NotNull
        public final String b(@NotNull Context r3, @NotNull String r4, @NotNull String r5) {
            Intrinsics.g(r3, "context");
            Intrinsics.g(r4, "key");
            Intrinsics.g(r5, "defaultValue");
            String r6 = r3.getSharedPreferences(m.a(), 0).getString(r4, r5);
            if (TextUtils.isEmpty(r6) == true) goto L6;
            if (r6 != null) goto L8;
            Intrinsics.r();
            return r6;
        L8:
            return r6;
        L6:
            return "";
        }

        public final void c(@NotNull Context r3, @NotNull String r4, int r5) {
            Intrinsics.g(r3, "context");
            Intrinsics.g(r4, "key");
            SharedPreferences.Editor r6 = r3.getSharedPreferences(m.a(), 0).edit();
            r6.putInt(r4, r5);
            r6.commit();
        }

        public final void d(@NotNull Context r3, @NotNull String r4, @NotNull String r5) {
            Intrinsics.g(r3, "context");
            Intrinsics.g(r4, "key");
            Intrinsics.g(r5, "value");
            SharedPreferences.Editor r6 = r3.getSharedPreferences(m.a(), 0).edit();
            r6.putString(r4, r5);
            r6.commit();
        }

        public final void e(@NotNull Context r3, @NotNull String r4, boolean r5) {
            Intrinsics.g(r3, "context");
            Intrinsics.g(r4, "key");
            SharedPreferences.Editor r6 = r3.getSharedPreferences(m.a(), 0).edit();
            r6.putBoolean(r4, r5);
            r6.commit();
        }
    }

    static {
        b = new a(null);
        a = "athlive";
    }

    public static final /* synthetic */ String a() {
        return a;
    }
}
