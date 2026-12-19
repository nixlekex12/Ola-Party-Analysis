package com.duowan.hiyo.virtualscene.core;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.h0;
import androidx.lifecycle.t;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.mvp.base.e;
import com.yy.hiyo.mvp.base.i;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class VirtualSceneMvpContext implements com.duowan.hiyo.virtualscene.core.a {

    @NotNull
    private final Context a;

    @NotNull
    private final String b;
    public i c;
    private final boolean d;

    @NotNull
    private final h0 f;

    @NotNull
    private final t<Boolean> g;

    @NotNull
    private final j h;

    @NotNull
    private final com.yy.hiyo.mvp.base.t i;

    public interface a {
        void a(@NotNull BaseVirtualScenePresent r1);
    }

    public VirtualSceneMvpContext(@NotNull Context r3, @Nullable final a r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this.a = r3;
        this.b = "VirtualSceneMvpContext";
        this.f = new h0();
        this.g = new t();
        this.h = k.b(VirtualSceneMvpContext$extra$2.INSTANCE);
        com.yy.hiyo.mvp.base.t r5 = new com.yy.hiyo.mvp.base.t(this, getViewModelStore(), null);
        this.i = r5;
        r5.l(new AnonymousClass1(r4));
    }

    @Override // com.yy.hiyo.mvp.base.h
    public void E0(@NotNull Lifecycle.Event r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        G2().E0(r2);
    }

    @Override // com.yy.hiyo.mvp.base.h
    public boolean Eb(@NotNull Class<? extends e> r3) {
        Intrinsics.checkNotNullParameter(r3, "clazz");
        Iterator<e> r0 = this.i.g().iterator();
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
        i r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("lifecycleOwner");
        return null;
    }

    @Override // com.yy.hiyo.mvp.base.h
    public boolean ZB(@NotNull Class<? extends e> r1) {
        return com.duowan.hiyo.virtualscene.core.a.C0284a.b(this, r1);
    }

    public void a(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public Context getContext() {
        return this.a;
    }

    @Override // androidx.lifecycle.n
    @NotNull
    public Lifecycle getLifecycle() {
        Lifecycle r0 = G2().getLifecycle();
        Intrinsics.checkNotNullExpressionValue(r0, "lifecycleOwner.lifecycle");
        return r0;
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public <P extends d0> P getPresenter(@NotNull Class<P> r6) {
        Intrinsics.checkNotNullParameter(r6, "clazz");
        if (isDestroy() == false) goto L10;
        if (g.f == true) goto L7;
        m.d(this.b, "getPresenter context is destroy, class %s", new Object[]{r6});
        goto L10
    L7:
        kotlin.jvm.internal.d0 r4 = kotlin.jvm.internal.d0.a;
        String r7 = String.format("getPresenter context is destroy, class %s", Arrays.copyOf(new Object[]{r6}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        throw new IllegalStateException(r7);
    L10:
        return (P) this.i.a(r6);
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public <P extends d0> P getViewModel(@NotNull Class<P> r1) {
        return (P) com.duowan.hiyo.virtualscene.core.a.C0284a.a(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public h0 getViewModelStore() {
        return this.f;
    }

    @Override // com.yy.hiyo.mvp.base.h
    public boolean isDestroy() {
        return this.d;
    }

    @Override // com.yy.hiyo.mvp.base.callback.a
    @NotNull
    public LiveData<Boolean> isDestroyData() {
        return this.g;
    }

    @Override // com.yy.hiyo.mvp.base.h
    public void of(@NotNull Map<Class<? extends d0>, ? extends Class<? extends d0>> r2) {
        Intrinsics.checkNotNullParameter(r2, "interceptor");
        this.i.n(r2);
    }

    @Override // com.yy.hiyo.mvp.base.h
    public void onDestroy() {
        this.i.j();
        this.g.q(Boolean.TRUE);
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public HashMap<String, Object> yr() {
        return (HashMap) this.h.getValue();
    }
}
