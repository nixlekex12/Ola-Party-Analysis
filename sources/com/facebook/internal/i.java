package com.facebook.internal;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.util.Log;
import androidx.activity.result.ActivityResultRegistry;
import com.facebook.FacebookException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class i<CONTENT, RESULT> {

    @NotNull
    public static final a f = null;

    @JvmField
    @NotNull
    public static final Object g = null;

    @Nullable
    private final Activity a;

    @Nullable
    private final c0 b;

    @Nullable
    private List<? extends i<CONTENT, RESULT>.b> c;
    private int d;

    @Nullable
    private com.facebook.i e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    protected abstract class b {

        @NotNull
        private Object a;
        final /* synthetic */ i<CONTENT, RESULT> b;

        public b(i r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.b = r2;
            this.a = i.g;
        }

        public abstract boolean a(CONTENT r1, boolean r2);

        @Nullable
        public abstract com.facebook.internal.a b(CONTENT r1);

        @NotNull
        public Object c() {
            return this.a;
        }
    }

    static {
        f = new a(null);
        g = new Object();
    }

    protected i(@NotNull Activity r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        this.a = r2;
        this.b = null;
        this.d = r3;
        this.e = null;
    }

    protected i(@NotNull c0 r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "fragmentWrapper");
        this.b = r2;
        this.a = null;
        this.d = r3;
        if (r2.a() == null) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Cannot use a fragment that is not attached to an activity".toString());
    }

    private final List<i<CONTENT, RESULT>.b> a() {
        if (this.c != null) goto L5;
        this.c = g();
    L5:
        List<? extends i<CONTENT, RESULT>.b> r0 = this.c;
        if (r0 == null) goto L9;
        return r0;
    L9:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.facebook.internal.FacebookDialogBase.ModeHandler<CONTENT of com.facebook.internal.FacebookDialogBase, RESULT of com.facebook.internal.FacebookDialogBase>>");
    }

    private final com.facebook.internal.a d(CONTENT r7, Object r8) {
        if (r8 != g) goto L5;
        boolean r0 = true;
    L6:
        com.facebook.internal.a r2 = null;
        Iterator<i<CONTENT, RESULT>.b> r3 = a().iterator();
    L8:
        if (r3.hasNext() == false) goto L21;
        i<CONTENT, RESULT>.b r4 = r3.next();
        if (r0 == true) goto L15;
        z0 r5 = z0.a;
        if (z0.e(r4.c(), r8) == false) goto L8;
    L15:
        if (r4.a(r7, true) == false) goto L8;
        r2 = r4.b(r7);     // Catch: FacebookException -> L19
    L19:
        e = move-exception;
        r2 = e();
        h r9 = h.a;
        h.k(r2, e);
    L21:
        if (r2 != null) goto L32;
        com.facebook.internal.a r6 = e();
        h.h(r6);
        return r6;
    L32:
        return r2;
    L5:
        r0 = false;
        goto L6
    }

    private final void i(com.facebook.i r2) {
        com.facebook.i r0 = this.e;
        if (r0 != null) goto L5;
        this.e = r2;
        return;
    L5:
        if (r0 == r2) goto L9;
        Log.w("FacebookDialog", "You're registering a callback on a Facebook dialog with two different callback managers. It's almost wrong and may cause unexpected results. Only the first callback manager will be used for handling activity result with androidx.");
        return;
    }

    public boolean b(CONTENT r2) {
        return c(r2, g);
    }

    protected boolean c(CONTENT r7, @NotNull Object r8) {
        Intrinsics.checkNotNullParameter(r8, "mode");
        if (r8 != g) goto L5;
        boolean r0 = true;
    L6:
        Iterator<i<CONTENT, RESULT>.b> r3 = a().iterator();
    L8:
        if (r3.hasNext() == false) goto L17;
        i<CONTENT, RESULT>.b r4 = r3.next();
        if (r0 == true) goto L15;
        z0 r5 = z0.a;
        if (z0.e(r4.c(), r8) == false) goto L8;
    L15:
        if (r4.a(r7, false) == false) goto L8;
        return true;
    L17:
        return false;
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    protected abstract com.facebook.internal.a e();

    @Nullable
    protected final Activity f() {
        Activity r0 = this.a;
        if (r0 != null) goto L9;
        c0 r1 = this.b;
        if (r1 != null) goto L8;
        return null;
    L8:
        return r1.a();
    L9:
        return r0;
    }

    @NotNull
    protected abstract List<i<CONTENT, RESULT>.b> g();

    public final int h() {
        return this.d;
    }

    public void j(@NotNull com.facebook.i r2, @NotNull com.facebook.l<RESULT> r3) {
        Intrinsics.checkNotNullParameter(r2, "callbackManager");
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof CallbackManagerImpl) == false) goto L7;
        i(r2);
        l((CallbackManagerImpl) r2, r3);
        return;
    L7:
        throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
    }

    public void k(@NotNull com.facebook.i r2, @NotNull com.facebook.l<RESULT> r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "callbackManager");
        Intrinsics.checkNotNullParameter(r3, "callback");
        i(r2);
        n(r4);
        j(r2, r3);
    }

    protected abstract void l(@NotNull CallbackManagerImpl r1, @NotNull com.facebook.l<RESULT> r2);

    public final void m(@Nullable com.facebook.i r1) {
        this.e = r1;
    }

    public final void n(int r3) {
        if ((!com.facebook.w.F(r3)) == false) goto L7;
        this.d = r3;
        return;
    L7:
        throw new IllegalArgumentException(("Request code " + r3 + " cannot be within the range reserved by the Facebook SDK.").toString());
    }

    public void o(CONTENT r2) {
        p(r2, g);
    }

    protected void p(CONTENT r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r3, "mode");
        com.facebook.internal.a r4 = d(r2, r3);
        if (r4 != null) goto L5;
        Log.e("FacebookDialog", "No code path should ever result in a null appCall");
        if ((!com.facebook.w.E()) == false) goto L21;
        return;
    L21:
        throw new IllegalStateException("No code path should ever result in a null appCall".toString());
    L5:
        if ((f() instanceof androidx.activity.result.c) == false) goto L11;
        ComponentCallbacks2 r5 = f();
        if (r5 == null) goto L10;
        h r0 = h.a;
        ActivityResultRegistry r6 = ((androidx.activity.result.c) r5).getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(r6, "registryOwner.activityResultRegistry");
        h.f(r4, r6, this.e);
        r4.f();
        return;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type androidx.activity.result.ActivityResultRegistryOwner");
    L11:
        c0 r7 = this.b;
        if (r7 == null) goto L14;
        h.g(r4, r7);
        return;
    L14:
        Activity r8 = this.a;
        if (r8 == null) goto L23;
        h.e(r4, r8);
        return;
    }
}
