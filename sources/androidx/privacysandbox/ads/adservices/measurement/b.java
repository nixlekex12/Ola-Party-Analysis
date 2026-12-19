package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;
import android.adservices.measurement.WebSourceRegistrationRequest;
import android.adservices.measurement.WebTriggerRegistrationRequest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresExtension;
import androidx.annotation.RequiresPermission;
import androidx.appcompat.widget.j0;
import androidx.core.os.l;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    @NotNull
    public static final C0078b a = null;

    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    @RequiresExtension
    @SourceDebugExtension
    private static final class a extends b {

        @NotNull
        private final MeasurementManager b;

        public a(@NotNull MeasurementManager r2) {
            Intrinsics.checkNotNullParameter(r2, "mMeasurementManager");
            this.b = r2;
        }

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Object r3 = j0.a(r2, MeasurementManager.class);
            Intrinsics.checkNotNullExpressionValue(r3, "context.getSystemService…:class.java\n            )");
            this((MeasurementManager) r3);
        }

        public static final /* synthetic */ DeletionRequest g(a r0, androidx.privacysandbox.ads.adservices.measurement.a r1) {
            return r0.k(r1);
        }

        public static final /* synthetic */ WebSourceRegistrationRequest h(a r0, c r1) {
            return r0.l(r1);
        }

        public static final /* synthetic */ WebTriggerRegistrationRequest i(a r0, d r1) {
            return r0.m(r1);
        }

        public static final /* synthetic */ MeasurementManager j(a r0) {
            return r0.b;
        }

        private final DeletionRequest k(androidx.privacysandbox.ads.adservices.measurement.a r1) {
            new DeletionRequest.Builder();
            throw null;
        }

        private final WebSourceRegistrationRequest l(c r1) {
            throw null;
        }

        private final WebTriggerRegistrationRequest m(d r1) {
            throw null;
        }

        @Override // androidx.privacysandbox.ads.adservices.measurement.b
        @DoNotInline
        @Nullable
        public Object a(@NotNull androidx.privacysandbox.ads.adservices.measurement.a r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
            m r0 = new m(kotlin.coroutines.intrinsics.a.c(r6), 1);
            r0.B();
            j(this).deleteRegistrations(g(this, r5), new androidx.privacysandbox.ads.adservices.adid.c(), l.a(r0));
            Object r7 = r0.v();
            if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L6;
            e.c(r6);
        L6:
            if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L9;
            return r7;
        L9:
            return Unit.a;
        }

        @Override // androidx.privacysandbox.ads.adservices.measurement.b
        @RequiresPermission
        @DoNotInline
        @Nullable
        public Object b(@NotNull kotlin.coroutines.c<? super Integer> r5) {
            m r0 = new m(kotlin.coroutines.intrinsics.a.c(r5), 1);
            r0.B();
            j(this).getMeasurementApiStatus(new androidx.privacysandbox.ads.adservices.adid.c(), l.a(r0));
            Object r1 = r0.v();
            if (r1 != kotlin.coroutines.intrinsics.a.d()) goto L5;
            e.c(r5);
        L5:
            return r1;
        }

        @Override // androidx.privacysandbox.ads.adservices.measurement.b
        @RequiresPermission
        @DoNotInline
        @Nullable
        public Object c(@NotNull Uri r5, @Nullable InputEvent r6, @NotNull kotlin.coroutines.c<? super Unit> r7) {
            m r0 = new m(kotlin.coroutines.intrinsics.a.c(r7), 1);
            r0.B();
            j(this).registerSource(r5, r6, new androidx.privacysandbox.ads.adservices.adid.c(), l.a(r0));
            Object r8 = r0.v();
            if (r8 != kotlin.coroutines.intrinsics.a.d()) goto L6;
            e.c(r7);
        L6:
            if (r8 != kotlin.coroutines.intrinsics.a.d()) goto L9;
            return r8;
        L9:
            return Unit.a;
        }

        @Override // androidx.privacysandbox.ads.adservices.measurement.b
        @RequiresPermission
        @DoNotInline
        @Nullable
        public Object d(@NotNull Uri r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
            m r0 = new m(kotlin.coroutines.intrinsics.a.c(r6), 1);
            r0.B();
            j(this).registerTrigger(r5, new androidx.privacysandbox.ads.adservices.adid.c(), l.a(r0));
            Object r7 = r0.v();
            if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L6;
            e.c(r6);
        L6:
            if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L9;
            return r7;
        L9:
            return Unit.a;
        }

        @Override // androidx.privacysandbox.ads.adservices.measurement.b
        @RequiresPermission
        @DoNotInline
        @Nullable
        public Object e(@NotNull c r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
            m r0 = new m(kotlin.coroutines.intrinsics.a.c(r6), 1);
            r0.B();
            j(this).registerWebSource(h(this, r5), new androidx.privacysandbox.ads.adservices.adid.c(), l.a(r0));
            Object r7 = r0.v();
            if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L6;
            e.c(r6);
        L6:
            if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L9;
            return r7;
        L9:
            return Unit.a;
        }

        @Override // androidx.privacysandbox.ads.adservices.measurement.b
        @RequiresPermission
        @DoNotInline
        @Nullable
        public Object f(@NotNull d r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
            m r0 = new m(kotlin.coroutines.intrinsics.a.c(r6), 1);
            r0.B();
            j(this).registerWebTrigger(i(this, r5), new androidx.privacysandbox.ads.adservices.adid.c(), l.a(r0));
            Object r7 = r0.v();
            if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L6;
            e.c(r6);
        L6:
            if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L9;
            return r7;
        L9:
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.b$b, reason: collision with other inner class name */
    public static final class C0078b {
        private C0078b() {
        }

        public /* synthetic */ C0078b(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        @Nullable
        public final b a(@NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r3, "context");
            if (androidx.privacysandbox.ads.adservices.internal.a.a.a() >= 5) goto L7;
            return null;
        L7:
            return new a(r3);
        }
    }

    static {
        a = new C0078b(null);
    }

    public b() {
    }

    @Nullable
    public abstract Object a(@NotNull androidx.privacysandbox.ads.adservices.measurement.a r1, @NotNull kotlin.coroutines.c<? super Unit> r2);

    @RequiresPermission
    @Nullable
    public abstract Object b(@NotNull kotlin.coroutines.c<? super Integer> r1);

    @RequiresPermission
    @Nullable
    public abstract Object c(@NotNull Uri r1, @Nullable InputEvent r2, @NotNull kotlin.coroutines.c<? super Unit> r3);

    @RequiresPermission
    @Nullable
    public abstract Object d(@NotNull Uri r1, @NotNull kotlin.coroutines.c<? super Unit> r2);

    @RequiresPermission
    @Nullable
    public abstract Object e(@NotNull c r1, @NotNull kotlin.coroutines.c<? super Unit> r2);

    @RequiresPermission
    @Nullable
    public abstract Object f(@NotNull d r1, @NotNull kotlin.coroutines.c<? super Unit> r2);
}
