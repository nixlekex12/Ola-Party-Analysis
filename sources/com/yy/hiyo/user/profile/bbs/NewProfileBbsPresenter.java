package com.yy.hiyo.user.profile.bbs;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.base.callback.q;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.GetUserPostInfoRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class NewProfileBbsPresenter implements q {

    @NotNull
    private final Context a;
    private final long b;

    @NotNull
    private final kotlin.j c;

    public NewProfileBbsPresenter(@NotNull Context r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.b = r3;
        this.c = kotlin.k.a(LazyThreadSafetyMode.NONE, new NewProfileBbsPresenter$userPostListVM$2(this));
    }

    public static /* synthetic */ void a(NewProfileBbsPresenter r0, GetUserPostInfoRes r1) {
        m(r0, r1);
    }

    private final NewUserPostListVM k() {
        return (NewUserPostListVM) this.c.getValue();
    }

    private static final void m(NewProfileBbsPresenter r2, GetUserPostInfoRes r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.k().x(r3, false, new e());
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void C() {
        q.a.b(this);
        NewUserPostListVM.u(k(), this.b, false, 2, null);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void T() {
        q.a.d(this);
        NewUserPostListVM.u(k(), this.b, false, 2, null);
    }

    @NotNull
    public final t<Boolean> b() {
        return k().m();
    }

    @NotNull
    public final t<com.yy.hiyo.user.profile.bbs.data.a> c() {
        return k().n();
    }

    @NotNull
    public final LiveData<d<e0>> d() {
        return k().o();
    }

    @NotNull
    public final t<com.yy.hiyo.bbs.base.bean.d> e() {
        return k().p();
    }

    @NotNull
    public final LiveData<d<e0>> f() {
        return k().q();
    }

    public final long g() {
        return this.b;
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void h() {
        q.a.a(this);
        k().A(this.b);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void i() {
        q.a.c(this);
        k().t(this.b, true);
    }

    public final void j() {
        NewUserPostListVM.u(k(), this.b, false, 2, null);
    }

    public final void l(long r2) {
        ((c) ServiceManagerProxy.getService(c.class)).Hs(Long.valueOf(r2), new f(this));
    }

    public final void n(@NotNull GetUserPostInfoRes r4) {
        Intrinsics.checkNotNullParameter(r4, "userPostInfoRes");
        k().x(r4, false, new e());
    }
}
