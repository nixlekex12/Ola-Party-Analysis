package androidx.privacysandbox.ads.adservices.java.adselection;

import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresPermission;
import androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager;
import androidx.privacysandbox.ads.adservices.adselection.c;
import androidx.privacysandbox.ads.adservices.adselection.d;
import androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt;
import com.google.common.util.concurrent.m;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class AdSelectionManagerFutures {

    @NotNull
    public static final a a = null;

    private static final class Api33Ext4JavaImpl extends AdSelectionManagerFutures {

        @Nullable
        private final AdSelectionManager b;

        public static final /* synthetic */ AdSelectionManager a(Api33Ext4JavaImpl r0) {
            return r0.b;
        }

        @RequiresPermission
        @DoNotInline
        @NotNull
        public m<Unit> b(@NotNull d r8) {
            Intrinsics.checkNotNullParameter(r8, "reportImpressionRequest");
            return CoroutineAdapterKt.c(g.b(h0.a(s0.a()), null, null, new AdSelectionManagerFutures$Api33Ext4JavaImpl$reportImpressionAsync$1(this, r8, null), 3, null), null, 1, null);
        }

        @RequiresPermission
        @DoNotInline
        @NotNull
        public m<c> c(@NotNull androidx.privacysandbox.ads.adservices.adselection.a r8) {
            Intrinsics.checkNotNullParameter(r8, "adSelectionConfig");
            return CoroutineAdapterKt.c(g.b(h0.a(s0.a()), null, null, new AdSelectionManagerFutures$Api33Ext4JavaImpl$selectAdsAsync$1(this, r8, null), 3, null), null, 1, null);
        }
    }

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }
}
