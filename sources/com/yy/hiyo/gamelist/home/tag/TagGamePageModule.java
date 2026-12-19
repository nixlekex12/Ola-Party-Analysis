package com.yy.hiyo.gamelist.home.tag;

import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class TagGamePageModule implements IMvpModule {

    @NotNull
    private final PageMvpContext a;

    @NotNull
    private final com.yy.hiyo.gamelist.base.bean.f b;

    @NotNull
    private final DefaultWindow c;

    @NotNull
    private final kotlin.j d;

    public TagGamePageModule(@NotNull PageMvpContext r2, @NotNull com.yy.hiyo.gamelist.base.bean.f r3, @NotNull DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "window");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = kotlin.k.b(new TagGamePageModule$page$2(this));
        d().jf(r3);
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.base.bean.f a(TagGamePageModule r0) {
        return r0.b;
    }

    public static final /* synthetic */ DefaultWindow b(TagGamePageModule r0) {
        return r0.c;
    }

    private final TagMainPage c() {
        return (TagMainPage) this.d.getValue();
    }

    @NotNull
    public TagPresenter d() {
        return (TagPresenter) this.a.getPresenter(TagPresenter.class);
    }

    public final void e() {
        c().setPresenter(d());
    }

    public final void f() {
        this.a.onDestroy();
    }

    public final void g() {
        c().onShow();
    }

    @Override // com.yy.hiyo.gamelist.home.tag.IMvpModule
    public /* bridge */ /* synthetic */ com.yy.hiyo.mvp.base.e getPresenter() {
        return d();
    }

    @Override // com.yy.hiyo.gamelist.home.tag.IMvpModule
    @NotNull
    public <T extends com.yy.hiyo.mvp.base.g<com.yy.hiyo.mvp.base.e>> T getView(@NotNull FragmentActivity r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        TagMainPage r3 = c();
        Intrinsics.f(r3, "null cannot be cast to non-null type T of com.yy.hiyo.gamelist.home.tag.TagGamePageModule.getView");
        return r3;
    }
}
