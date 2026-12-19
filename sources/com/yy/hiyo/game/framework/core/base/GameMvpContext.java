package com.yy.hiyo.game.framework.core.base;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.h0;
import androidx.lifecycle.t;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.mvp.base.e;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.i;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameMvpContext implements h {

    @NotNull
    private final FragmentActivity a;

    @Nullable
    private final a b;

    @NotNull
    private final String c;
    public i d;
    private final boolean f;

    @NotNull
    private final h0 g;

    @NotNull
    private final t<Boolean> h;

    @NotNull
    private final j i;

    @NotNull
    private final com.yy.hiyo.mvp.base.t j;

    public interface a {
        void a(@NotNull BaseGamePresenter r1);
    }

    public GameMvpContext(@NotNull FragmentActivity r2, @Nullable a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = r3;
        this.c = "GameRunningContext";
        this.g = new h0();
        this.h = new t();
        this.i = k.b(GameMvpContext$extra$2.INSTANCE);
        com.yy.hiyo.mvp.base.t r4 = new com.yy.hiyo.mvp.base.t(this, getViewModelStore(), null);
        this.j = r4;
        r4.l(new AnonymousClass1(this));
    }

    @Override // com.yy.hiyo.mvp.base.h
    public void E0(@NotNull Lifecycle.Event r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        G2().E0(r2);
    }

    @Override // com.yy.hiyo.mvp.base.h
    public boolean Eb(@NotNull Class<? extends e> r3) {
        Intrinsics.checkNotNullParameter(r3, "clazz");
        Iterator<e> r0 = this.j.g().iterator();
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
        i r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("lifecycleOwner");
        return null;
    }

    @Override // com.yy.hiyo.mvp.base.h
    public boolean ZB(@NotNull Class<? extends e> r1) {
        return h.a.b(this, r1);
    }

    @Nullable
    public final a a() {
        return this.b;
    }

    @Override // com.yy.hiyo.mvp.base.h
    public /* bridge */ /* synthetic */ Context getContext() {
        return getContext();
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public FragmentActivity getContext() {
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
        m.d(this.c, "getPresenter context is destroy, class %s", new Object[]{r6});
        goto L10
    L7:
        kotlin.jvm.internal.d0 r4 = kotlin.jvm.internal.d0.a;
        String r7 = String.format("getPresenter context is destroy, class %s", Arrays.copyOf(new Object[]{r6}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        throw new IllegalStateException(r7);
    L10:
        return (P) this.j.a(r6);
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public <P extends d0> P getViewModel(@NotNull Class<P> r1) {
        return (P) h.a.a(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public h0 getViewModelStore() {
        return this.g;
    }

    @Override // com.yy.hiyo.mvp.base.h
    public boolean isDestroy() {
        return this.f;
    }

    @Override // com.yy.hiyo.mvp.base.callback.a
    @NotNull
    public LiveData<Boolean> isDestroyData() {
        return this.h;
    }

    @Override // com.yy.hiyo.mvp.base.h
    public void onDestroy() {
        this.j.j();
        this.h.q(Boolean.TRUE);
    }

    @Override // com.yy.hiyo.mvp.base.h
    @NotNull
    public HashMap<String, Object> yr() {
        return (HashMap) this.i.getValue();
    }
}
