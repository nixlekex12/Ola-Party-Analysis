package androidx.privacysandbox.ads.adservices.topics;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.RequiresPermission;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        @Nullable
        public final d a(@NotNull Context r4) {
            Intrinsics.checkNotNullParameter(r4, "context");
            androidx.privacysandbox.ads.adservices.internal.a r0 = androidx.privacysandbox.ads.adservices.internal.a.a;
            if (r0.a() < 5) goto L6;
            return new f(r4);
        L6:
            if (r0.a() == 4) goto L11;
            return null;
        L11:
            return new e(r4);
        }
    }

    static {
        a = new a(null);
    }

    public d() {
    }

    @RequiresPermission
    @Nullable
    public abstract Object a(@NotNull androidx.privacysandbox.ads.adservices.topics.a r1, @NotNull kotlin.coroutines.c<? super b> r2);
}
