package com.yy.hiyo.channel.component.common;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.yy.appbase.callback.b;
import com.yy.weight.extensions.k;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class WeakCommonCallback<T> implements b<T>, u<Boolean> {

    @NotNull
    public static final a d = null;

    @NotNull
    private com.yy.hiyo.mvp.base.callback.a a;

    @Nullable
    private b<T> b;

    @NotNull
    private WeakReference<com.yy.hiyo.mvp.base.callback.a> c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final <T> WeakCommonCallback<T> a(@NotNull com.yy.hiyo.mvp.base.callback.a r3, @Nullable b<T> r4) {
            Intrinsics.checkNotNullParameter(r3, "destroyable");
            return new WeakCommonCallback(r3, r4, null);
        }
    }

    static {
        d = new a(null);
    }

    private WeakCommonCallback(com.yy.hiyo.mvp.base.callback.a r1, b<T> r2) {
        this.a = r1;
        this.b = r2;
        this.c = new WeakReference(this.a);
        k.w(this, new AnonymousClass1(this));
    }

    public /* synthetic */ WeakCommonCallback(com.yy.hiyo.mvp.base.callback.a r1, b r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    private final boolean b() {
        com.yy.hiyo.mvp.base.callback.a r0 = this.c.get();
        if (r0 == null) goto L9;
        LiveData<Boolean> r1 = r0.isDestroyData();
        if (r1 == null) goto L7;
        boolean r2 = Intrinsics.c(r1.f(), Boolean.TRUE);
    L8:
        if (r2 == true) goto L9;
        return false;
    L7:
        r2 = false;
    L9:
        return true;
    }

    private final void d() {
        com.yy.hiyo.mvp.base.callback.a r0 = this.c.get();
        if (r0 == null) goto L7;
        LiveData<Boolean> r1 = r0.isDestroyData();
        if (r1 == null) goto L7;
        r1.o(this);
    L7:
        this.b = null;
        this.c.clear();
    }

    @Override // com.yy.appbase.callback.b
    public void O1(T r4, @NotNull Object... r5) {
        Intrinsics.checkNotNullParameter(r5, "ext");
        if (b() == true) goto L7;
        b<T> r0 = this.b;
        if (r0 == null) goto L7;
        r0.O1(r4, new Object[]{r5});
    L7:
        d();
    }

    @Override // com.yy.appbase.callback.b
    public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
        Intrinsics.checkNotNullParameter(r6, "ext");
        if (b() == true) goto L7;
        b<T> r0 = this.b;
        if (r0 == null) goto L7;
        r0.W8(r4, r5, new Object[]{r6});
    L7:
        d();
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.callback.a a() {
        return this.a;
    }

    public void c(@Nullable Boolean r1) {
        if (com.yy.appbase.extension.a.a(r1) == false) goto L6;
        d();
        return;
    }

    @Override // androidx.lifecycle.u
    public /* bridge */ /* synthetic */ void onChanged(Boolean r1) {
        c(r1);
    }
}
