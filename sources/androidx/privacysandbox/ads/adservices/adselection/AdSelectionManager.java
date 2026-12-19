package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.AdSelectionConfig;
import android.adservices.adselection.AdSelectionOutcome;
import android.adservices.adselection.ReportImpressionRequest;
import android.annotation.SuppressLint;
import android.net.Uri;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresExtension;
import androidx.annotation.RequiresPermission;
import androidx.core.os.l;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class AdSelectionManager {

    @NotNull
    public static final a a = null;

    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    @RequiresExtension
    @SourceDebugExtension
    private static final class Api33Ext4Impl extends AdSelectionManager {

        @NotNull
        private final android.adservices.adselection.AdSelectionManager b;

        public static final /* synthetic */ ReportImpressionRequest c(Api33Ext4Impl r0, d r1) {
            return r0.f(r1);
        }

        public static final /* synthetic */ android.adservices.adselection.AdSelectionManager d(Api33Ext4Impl r0) {
            return r0.b;
        }

        private final AdSelectionConfig e(androidx.privacysandbox.ads.adservices.adselection.a r1) {
            new AdSelectionConfig.Builder();
            throw null;
        }

        private final ReportImpressionRequest f(d r1) {
            throw null;
        }

        private final c g(AdSelectionOutcome r5) {
            long r1 = r5.getAdSelectionId();
            Uri r6 = r5.getRenderUri();
            Intrinsics.checkNotNullExpressionValue(r6, "response.renderUri");
            return new c(r1, r6);
        }

        @RequiresPermission
        private final Object h(AdSelectionConfig r5, kotlin.coroutines.c<? super AdSelectionOutcome> r6) {
            m r0 = new m(kotlin.coroutines.intrinsics.a.c(r6), 1);
            r0.B();
            d(this).selectAds(r5, new androidx.privacysandbox.ads.adservices.adid.c(), l.a(r0));
            Object r7 = r0.v();
            if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L5;
            e.c(r6);
        L5:
            return r7;
        }

        @Override // androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager
        @RequiresPermission
        @DoNotInline
        @Nullable
        public Object a(@NotNull d r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
            m r0 = new m(kotlin.coroutines.intrinsics.a.c(r6), 1);
            r0.B();
            d(this).reportImpression(c(this, r5), new androidx.privacysandbox.ads.adservices.adid.c(), l.a(r0));
            Object r7 = r0.v();
            if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L6;
            e.c(r6);
        L6:
            if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L9;
            return r7;
        L9:
            return Unit.a;
        }

        @Override // androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager
        @RequiresPermission
        @DoNotInline
        @Nullable
        public Object b(@NotNull androidx.privacysandbox.ads.adservices.adselection.a r5, @NotNull kotlin.coroutines.c<? super c> r6) {
            if ((r6 instanceof AdSelectionManager$Api33Ext4Impl$selectAds$1) == false) goto L7;
            AdSelectionManager$Api33Ext4Impl$selectAds$1 r0 = (AdSelectionManager$Api33Ext4Impl$selectAds$1) r6;
            int r1 = r0.label;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.label = r1 - Integer.MIN_VALUE;
        L8:
            Object r7 = r0.result;
            Object r2 = kotlin.coroutines.intrinsics.a.d();
            int r3 = r0.label;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            Api33Ext4Impl r8 = (Api33Ext4Impl) r0.L$0;
            n.b(r7);
        L19:
            return r8.g((AdSelectionOutcome) r7);
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            n.b(r7);
            AdSelectionConfig r9 = e(r5);
            r0.L$0 = this;
            r0.label = 1;
            r7 = h(r9, r0);
            if (r7 != r2) goto L17;
            return r2;
        L17:
            r8 = this;
        L7:
            r0 = new AdSelectionManager$Api33Ext4Impl$selectAds$1(this, r6);
            goto L8
        }
    }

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

    @RequiresPermission
    @Nullable
    public abstract Object a(@NotNull d r1, @NotNull kotlin.coroutines.c<? super Unit> r2);

    @RequiresPermission
    @Nullable
    public abstract Object b(@NotNull androidx.privacysandbox.ads.adservices.adselection.a r1, @NotNull kotlin.coroutines.c<? super c> r2);
}
