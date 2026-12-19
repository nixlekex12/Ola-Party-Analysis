package androidx.privacysandbox.ads.adservices.java.measurement;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresPermission;
import androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt;
import androidx.privacysandbox.ads.adservices.measurement.b;
import androidx.privacysandbox.ads.adservices.measurement.c;
import androidx.privacysandbox.ads.adservices.measurement.d;
import com.google.common.util.concurrent.m;
import kotlin.Unit;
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
public abstract class MeasurementManagerFutures {

    @NotNull
    public static final a a = null;

    private static final class Api33Ext5JavaImpl extends MeasurementManagerFutures {

        @NotNull
        private final b b;

        public Api33Ext5JavaImpl(@NotNull b r2) {
            Intrinsics.checkNotNullParameter(r2, "mMeasurementManager");
            this.b = r2;
        }

        public static final /* synthetic */ b d(Api33Ext5JavaImpl r0) {
            return r0.b;
        }

        @Override // androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures
        @RequiresPermission
        @DoNotInline
        @NotNull
        public m<Integer> b() {
            return CoroutineAdapterKt.c(g.b(h0.a(s0.a()), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1(this, null), 3, null), null, 1, null);
        }

        @Override // androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures
        @RequiresPermission
        @DoNotInline
        @NotNull
        public m<Unit> c(@NotNull Uri r8, @Nullable InputEvent r9) {
            Intrinsics.checkNotNullParameter(r8, "attributionSource");
            return CoroutineAdapterKt.c(g.b(h0.a(s0.a()), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1(this, r8, r9, null), 3, null), null, 1, null);
        }

        @RequiresPermission
        @DoNotInline
        @NotNull
        public m<Unit> e(@NotNull androidx.privacysandbox.ads.adservices.measurement.a r8) {
            Intrinsics.checkNotNullParameter(r8, "deletionRequest");
            return CoroutineAdapterKt.c(g.b(h0.a(s0.a()), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$deleteRegistrationsAsync$1(this, r8, null), 3, null), null, 1, null);
        }

        @RequiresPermission
        @DoNotInline
        @NotNull
        public m<Unit> f(@NotNull Uri r8) {
            Intrinsics.checkNotNullParameter(r8, "trigger");
            return CoroutineAdapterKt.c(g.b(h0.a(s0.a()), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1(this, r8, null), 3, null), null, 1, null);
        }

        @RequiresPermission
        @DoNotInline
        @NotNull
        public m<Unit> g(@NotNull c r8) {
            Intrinsics.checkNotNullParameter(r8, "request");
            return CoroutineAdapterKt.c(g.b(h0.a(s0.a()), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebSourceAsync$1(this, r8, null), 3, null), null, 1, null);
        }

        @RequiresPermission
        @DoNotInline
        @NotNull
        public m<Unit> h(@NotNull d r8) {
            Intrinsics.checkNotNullParameter(r8, "request");
            return CoroutineAdapterKt.c(g.b(h0.a(s0.a()), null, null, new MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebTriggerAsync$1(this, r8, null), 3, null), null, 1, null);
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
        public final MeasurementManagerFutures a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            b r3 = b.a.a(r2);
            if (r3 != null) goto L7;
            return null;
        L7:
            return new Api33Ext5JavaImpl(r3);
        }
    }

    static {
        a = new a(null);
    }

    public MeasurementManagerFutures() {
    }

    @JvmStatic
    @Nullable
    public static final MeasurementManagerFutures a(@NotNull Context r1) {
        return a.a(r1);
    }

    @RequiresPermission
    @NotNull
    public abstract m<Integer> b();

    @RequiresPermission
    @NotNull
    public abstract m<Unit> c(@NotNull Uri r1, @Nullable InputEvent r2);
}
