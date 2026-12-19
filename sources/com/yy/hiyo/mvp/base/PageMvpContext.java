package com.yy.hiyo.mvp.base;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.h0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.sword.SwordHelper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class PageMvpContext implements h, androidx.lifecycle.n {

    @NotNull
    public static final b k = null;

    @NotNull
    private final Context a;

    @Nullable
    private final f0.b b;

    @NotNull
    private final String c;

    @NotNull
    private final x d;

    @NotNull
    private final t f;

    @NotNull
    private final androidx.lifecycle.t<Boolean> g;
    private boolean h;

    @NotNull
    private final h0 i;
    private boolean isDestroy;

    @NotNull
    private final HashMap<String, Object> j;

    public static final class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ PageMvpContext a;
        final /* synthetic */ View b;

        a(PageMvpContext r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "v");
            PageMvpContext.a(this.a).E0(Lifecycle.Event.ON_RESUME);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "v");
            PageMvpContext.a(this.a).E0(Lifecycle.Event.ON_DESTROY);
            this.b.removeOnAttachStateChangeListener(this);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ PageMvpContext d(b r0, Context r1, String r2, int r3, Object r4) {
            if ((r3 & 2) == 0) goto L6;
            r2 = "PageMvpContext";
        L6:
            return r0.b(r1, r2);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PageMvpContext a(@NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r3, "activity");
            return d(this, r3, null, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PageMvpContext b(@NotNull Context r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
            return new PageMvpContext(r2, r3);
        }

        @JvmStatic
        @NotNull
        public final PageMvpContext c(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            return new PageMvpContext(r3, true);
        }
    }

    static {
        k = new b(null);
    }

    protected PageMvpContext(@NotNull Context r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        this(r2, r3, null);
    }

    public /* synthetic */ PageMvpContext(Context r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "PageMvpContext";
    L5:
        this(r1, r2);
    }

    public PageMvpContext(@NotNull Context r3, @NotNull String r4, @Nullable f0.b r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        this.a = r3;
        this.b = r5;
        this.c = "PageMvpContext_" + r4;
        this.g = new androidx.lifecycle.t();
        this.h = true;
        h0 r6 = new h0();
        this.i = r6;
        this.j = new HashMap();
        com.yy.base.logger.m.l("PageMvpContext", "new %s", new Object[]{this});
        this.d = new x(toString());
        this.f = new t(this, r6, r5);
        E0(Lifecycle.Event.ON_CREATE);
        E0(Lifecycle.Event.ON_START);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected PageMvpContext(@NotNull View r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "view");
        Context r0 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "view.context");
        this(r0, null, 2, 0 == true ? 1 : 0);
        if (r5 == true) goto L5;
        return;
    L5:
        if (r4.isAttachedToWindow() == false) goto L7;
        this.d.E0(Lifecycle.Event.ON_RESUME);
    L7:
        r4.addOnAttachStateChangeListener(new a(this, r4));
    }

    public static final /* synthetic */ x a(PageMvpContext r0) {
        return r0.d;
    }

    @JvmStatic
    @NotNull
    public static final PageMvpContext f(@NotNull View r1) {
        return k.c(r1);
    }

    @Override // com.yy.hiyo.mvp.base.h
    public final void E0(@NotNull Lifecycle.Event r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (r2 != Lifecycle.Event.ON_DESTROY) goto L5;
        onDestroy();
        return;
    L5:
        this.d.E0(r2);
    }

    @Override // com.yy.hiyo.mvp.base.h
    public boolean Eb(@NotNull Class<? extends e> r3) {
        Intrinsics.checkNotNullParameter(r3, "clazz");
        Iterator<e> r0 = this.f.g().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r3.isInstance(r0.next()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public i G2() {
        return this.d;
    }

    @Override // com.yy.hiyo.mvp.base.h
    public void Mr(@NotNull Map<Class<? extends d0>, ? extends Class<? extends d0>> r2) {
        Intrinsics.checkNotNullParameter(r2, "map");
        this.f.d(r2);
    }

    @Override // com.yy.hiyo.mvp.base.h
    public boolean ZB(@NotNull Class<? extends e> r1) {
        return h.a.b(this, r1);
    }

    @NotNull
    protected final t d() {
        return this.f;
    }

    protected boolean e() {
        return this.h;
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public Context getContext() {
        return this.a;
    }

    @Override // androidx.lifecycle.n
    @NotNull
    public Lifecycle getLifecycle() {
        return this.d.getLifecycle();
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public <T extends d0> T getPresenter(@NotNull Class<T> r6) {
        Intrinsics.checkNotNullParameter(r6, "clazz");
        if (isDestroy() == false) goto L10;
        if (com.yy.base.utils.g.e() == true) goto L7;
        com.yy.base.logger.m.d(this.c, "getPresenter context is destroy, class %s", new Object[]{r6});
        goto L10
    L7:
        kotlin.jvm.internal.d0 r4 = kotlin.jvm.internal.d0.a;
        String r7 = String.format("getPresenter context is destroy, class %s", Arrays.copyOf(new Object[]{r6}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        throw new IllegalStateException(r7);
    L10:
        return (T) this.f.a(r6);
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public <P extends d0> P getViewModel(@NotNull Class<P> r1) {
        return (P) h.a.a(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public final h0 getViewModelStore() {
        return this.i;
    }

    @Override // com.yy.hiyo.mvp.base.h
    public final boolean isDestroy() {
        return Intrinsics.c(this.g.f(), Boolean.TRUE);
    }

    @Override // com.yy.hiyo.mvp.base.callback.a
    @NotNull
    public LiveData<Boolean> isDestroyData() {
        return this.g;
    }

    @Override // com.yy.hiyo.mvp.base.h
    public void of(@NotNull Map<Class<? extends d0>, ? extends Class<? extends d0>> r2) {
        Intrinsics.checkNotNullParameter(r2, "interceptor");
        this.f.n(r2);
    }

    @Override // com.yy.hiyo.mvp.base.h
    public void onDestroy() {
        com.yy.base.logger.m.l(this.c, "onDestroy %s, state %s", new Object[]{this, this.d.getLifecycle().b()});
        this.d.E0(Lifecycle.Event.ON_DESTROY);
        this.f.j();
        this.g.q(Boolean.TRUE);
        this.isDestroy = true;
        if (e() == false) goto L6;
        SwordHelper.leakWatch(this);
        return;
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '_' + this.c + "$@" + Integer.toHexString(hashCode());
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public HashMap<String, Object> yr() {
        return this.j;
    }
}
