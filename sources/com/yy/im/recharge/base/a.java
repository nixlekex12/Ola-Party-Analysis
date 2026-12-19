package com.yy.im.recharge.base;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a implements com.yy.hiyo.mvp.base.callback.a {

    @NotNull
    private Context a;

    @Nullable
    private YYPlaceHolderView b;

    @NotNull
    private c c;
    private boolean d;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> f;

    @NotNull
    private final b g;

    /* JADX INFO: renamed from: com.yy.im.recharge.base.a$a, reason: collision with other inner class name */
    public static final class C2632a implements b {
        final /* synthetic */ a a;

        C2632a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.im.recharge.base.b
        public void onWindowAttach(@NotNull AbstractWindow r2) {
            Intrinsics.checkNotNullParameter(r2, "window");
            this.a.i(false);
        }

        @Override // com.yy.im.recharge.base.b
        public void onWindowDetach(@NotNull AbstractWindow r2) {
            Intrinsics.checkNotNullParameter(r2, "window");
            this.a.i(true);
            a.a(this.a).q(Boolean.TRUE);
            this.a.g();
        }

        @Override // com.yy.im.recharge.base.b
        public void onWindowHidden(@NotNull AbstractWindow r2) {
            Intrinsics.checkNotNullParameter(r2, "window");
        }

        @Override // com.yy.im.recharge.base.b
        public void onWindowShown(@NotNull AbstractWindow r2) {
            Intrinsics.checkNotNullParameter(r2, "window");
            this.a.h();
        }
    }

    public a(@NotNull Context r2, @Nullable YYPlaceHolderView r3, @NotNull c r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "dispatcher");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.f = new com.yy.appbase.safelivedata.a();
        C2632a r5 = new C2632a(this);
        this.g = r5;
        this.c.a(r5);
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a a(a r0) {
        return r0.f;
    }

    @NotNull
    protected final Context d() {
        return this.a;
    }

    @Nullable
    protected final YYPlaceHolderView e() {
        return this.b;
    }

    protected final boolean f() {
        return this.d;
    }

    public void g() {
    }

    public void h() {
    }

    protected final void i(boolean r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.mvp.base.callback.a
    @NotNull
    public LiveData<Boolean> isDestroyData() {
        return this.f;
    }
}
