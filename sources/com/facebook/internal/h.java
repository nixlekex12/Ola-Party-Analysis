package com.facebook.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import androidx.activity.result.ActivityResultRegistry;
import com.facebook.FacebookActivity;
import com.facebook.FacebookException;
import com.huawei.hms.support.api.entity.core.CommonCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class h {

    @NotNull
    public static final h a = null;

    @Metadata
    public interface a {
        @Nullable
        Bundle a();

        @Nullable
        Bundle getParameters();
    }

    @Metadata
    public static final class b extends androidx.activity.result.contract.a<Intent, Pair<Integer, Intent>> {
        b() {
        }

        @Override // androidx.activity.result.contract.a
        public /* bridge */ /* synthetic */ Intent a(Context r1, Intent r2) {
            return d(r1, r2);
        }

        @Override // androidx.activity.result.contract.a
        public /* bridge */ /* synthetic */ Pair<Integer, Intent> c(int r1, Intent r2) {
            return e(r1, r2);
        }

        @NotNull
        public Intent d(@NotNull Context r2, @NotNull Intent r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "input");
            return r3;
        }

        @NotNull
        public Pair<Integer, Intent> e(int r1, @Nullable Intent r2) {
            Pair<Integer, Intent> r3 = Pair.create(Integer.valueOf(r1), r2);
            Intrinsics.checkNotNullExpressionValue(r3, "create(resultCode, intent)");
            return r3;
        }
    }

    static {
        a = new h();
    }

    private h() {
    }

    public static /* synthetic */ void a(com.facebook.i r0, int r1, Ref$ObjectRef r2, Pair r3) {
        n(r0, r1, r2, r3);
    }

    @JvmStatic
    public static final boolean b(@NotNull f r1) {
        Intrinsics.checkNotNullParameter(r1, "feature");
        if (c(r1).d() == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    @JvmStatic
    @NotNull
    public static final q0.f c(@NotNull f r3) {
        Intrinsics.checkNotNullParameter(r3, "feature");
        String r0 = com.facebook.w.m();
        String r1 = r3.getAction();
        return q0.u(r1, a.d(r0, r1, r3));
    }

    private final int[] d(String r3, String r4, f r5) {
        t.b r6 = t.z.a(r3, r4, r5.name());
        if (r6 != null) goto L5;
        int[] r7 = null;
    L6:
        if (r7 == null) goto L8;
        return r7;
    L8:
        return new int[]{r5.getMinVersion()};
    L5:
        r7 = r6.c();
        goto L6
    }

    @JvmStatic
    public static final void e(@NotNull com.facebook.internal.a r2, @NotNull Activity r3) {
        Intrinsics.checkNotNullParameter(r2, "appCall");
        Intrinsics.checkNotNullParameter(r3, "activity");
        r3.startActivityForResult(r2.e(), r2.d());
        r2.f();
    }

    @JvmStatic
    public static final void f(@NotNull com.facebook.internal.a r2, @NotNull ActivityResultRegistry r3, @Nullable com.facebook.i r4) {
        Intrinsics.checkNotNullParameter(r2, "appCall");
        Intrinsics.checkNotNullParameter(r3, "registry");
        Intent r0 = r2.e();
        if (r0 != null) goto L5;
        return;
    L5:
        m(r3, r4, r0, r2.d());
        r2.f();
    }

    @JvmStatic
    public static final void g(@NotNull com.facebook.internal.a r2, @NotNull c0 r3) {
        Intrinsics.checkNotNullParameter(r2, "appCall");
        Intrinsics.checkNotNullParameter(r3, "fragmentWrapper");
        r3.d(r2.e(), r2.d());
        r2.f();
    }

    @JvmStatic
    public static final void h(@NotNull com.facebook.internal.a r2) {
        Intrinsics.checkNotNullParameter(r2, "appCall");
        k(r2, new FacebookException("Unable to show the provided content via the web or the installed version of the Facebook app. Some dialogs are only supported starting API 14."));
    }

    @JvmStatic
    public static final void i(@NotNull com.facebook.internal.a r4, @Nullable FacebookException r5) {
        Intrinsics.checkNotNullParameter(r4, "appCall");
        if (r5 != null) goto L5;
        return;
    L5:
        a1 r0 = a1.a;
        a1.f(com.facebook.w.l());
        Intent r1 = new Intent();
        r1.setClass(com.facebook.w.l(), FacebookActivity.class);
        r1.setAction("PassThrough");
        q0 r2 = q0.a;
        q0.D(r1, r4.c().toString(), null, q0.x(), q0.i(r5));
        r4.g(r1);
    }

    @JvmStatic
    public static final void j(@NotNull com.facebook.internal.a r4, @NotNull a r5, @NotNull f r6) {
        Intrinsics.checkNotNullParameter(r4, "appCall");
        Intrinsics.checkNotNullParameter(r5, "parameterProvider");
        Intrinsics.checkNotNullParameter(r6, "feature");
        Context r0 = com.facebook.w.l();
        String r1 = r6.getAction();
        q0.f r7 = c(r6);
        int r2 = r7.d();
        if (r2 == (-1)) goto L17;
        if (q0.C(r2) == false) goto L7;
        Bundle r8 = r5.getParameters();
    L8:
        if (r8 != null) goto L10;
        r8 = new Bundle();
    L10:
        Intent r9 = q0.l(r0, r4.c().toString(), r1, r7, r8);
        if (r9 == null) goto L15;
        r4.g(r9);
        return;
    L15:
        throw new FacebookException("Unable to create Intent; this likely means theFacebook app is not installed.");
    L7:
        r8 = r5.a();
        goto L8
    L17:
        throw new FacebookException("Cannot present this dialog. This likely means that the Facebook app is not installed.");
    }

    @JvmStatic
    public static final void k(@NotNull com.facebook.internal.a r1, @Nullable FacebookException r2) {
        Intrinsics.checkNotNullParameter(r1, "appCall");
        i(r1, r2);
    }

    @JvmStatic
    public static final void l(@NotNull com.facebook.internal.a r3, @Nullable String r4, @Nullable Bundle r5) {
        Intrinsics.checkNotNullParameter(r3, "appCall");
        a1 r0 = a1.a;
        a1.f(com.facebook.w.l());
        a1.h(com.facebook.w.l());
        Bundle r1 = new Bundle();
        r1.putString("action", r4);
        r1.putBundle("params", r5);
        Intent r6 = new Intent();
        q0 r2 = q0.a;
        q0.D(r6, r3.c().toString(), r4, q0.x(), r1);
        r6.setClass(com.facebook.w.l(), FacebookActivity.class);
        r6.setAction("FacebookDialogFragment");
        r3.g(r6);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, androidx.activity.result.b] */
    @JvmStatic
    public static final void m(@NotNull ActivityResultRegistry r4, @Nullable final com.facebook.i r5, @NotNull Intent r6, final int r7) {
        Intrinsics.checkNotNullParameter(r4, "registry");
        Intrinsics.checkNotNullParameter(r6, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        ?? r8 = r4.i(Intrinsics.o("facebook-dialog-request-", Integer.valueOf(r7)), new b(), new g(r5, r7, r0));
        r0.element = r8;
        if (r8 == 0) goto L7;
        r8.b(r6);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void n(com.facebook.i r2, int r3, Ref$ObjectRef r4, Pair r5) {
        Intrinsics.checkNotNullParameter(r4, "$launcher");
        if (r2 != null) goto L5;
        r2 = new CallbackManagerImpl();
    L5:
        Object r0 = r5.first;
        Intrinsics.checkNotNullExpressionValue(r0, "result.first");
        r2.onActivityResult(r3, ((Number) r0).intValue(), (Intent) r5.second);
        androidx.activity.result.b r6 = (androidx.activity.result.b) r4.element;
        if (r6 == null) goto L17;
        monitor-enter(r6);
        r6.d();     // Catch: Throwable -> L12
        r4.element = null;     // Catch: Throwable -> L12
        Unit r7 = Unit.a;     // Catch: Throwable -> L12
        monitor-exit(r6);
        return;
    L12:
        th = move-exception;
        throw th;
    }
}
