package androidx.privacysandbox.ads.adservices.java.topics;

import android.content.Context;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresPermission;
import androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt;
import androidx.privacysandbox.ads.adservices.topics.b;
import androidx.privacysandbox.ads.adservices.topics.d;
import com.google.common.util.concurrent.m;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class TopicsManagerFutures {

    @NotNull
    public static final a a = null;

    private static final class Api33Ext4JavaImpl extends TopicsManagerFutures {

        @NotNull
        private final d b;

        public Api33Ext4JavaImpl(@NotNull d r2) {
            Intrinsics.checkNotNullParameter(r2, "mTopicsManager");
            this.b = r2;
        }

        public static final /* synthetic */ d c(Api33Ext4JavaImpl r0) {
            return r0.b;
        }

        @Override // androidx.privacysandbox.ads.adservices.java.topics.TopicsManagerFutures
        @RequiresPermission
        @DoNotInline
        @NotNull
        public m<b> b(@NotNull androidx.privacysandbox.ads.adservices.topics.a r8) {
            Intrinsics.checkNotNullParameter(r8, "request");
            return CoroutineAdapterKt.c(g.b(h0.a(s0.c()), null, null, new TopicsManagerFutures$Api33Ext4JavaImpl$getTopicsAsync$1(this, r8, null), 3, null), null, 1, null);
        }
    }

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @Nullable
        public final TopicsManagerFutures a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            d r3 = d.a.a(r2);
            if (r3 != null) goto L7;
            return null;
        L7:
            return new Api33Ext4JavaImpl(r3);
        }
    }

    static {
        a = new a(null);
    }

    public TopicsManagerFutures() {
    }

    @JvmStatic
    @Nullable
    public static final TopicsManagerFutures a(@NotNull Context r1) {
        return a.a(r1);
    }

    @RequiresPermission
    @NotNull
    public abstract m<b> b(@NotNull androidx.privacysandbox.ads.adservices.topics.a r1);
}
