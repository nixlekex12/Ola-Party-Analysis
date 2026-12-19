package com.yy.hiyo.bbs.home;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.yy.appbase.pagechange.PageStateReportService;
import com.yy.hiyo.mvp.base.BasePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class BBSPresenter extends BasePresenter<BBSHomeContext> implements i {

    @NotNull
    private final kotlin.j a;

    public BBSPresenter() {
        this.a = kotlin.k.b(new BBSPresenter$noticePresenter$2(this));
    }

    @Override // com.yy.hiyo.bbs.home.i
    public void F1(boolean r1) {
    }

    @Override // com.yy.hiyo.bbs.home.i
    @NotNull
    public com.yy.hiyo.bbs.home.ui.g j3() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-noticePresenter>(...)");
        return (com.yy.hiyo.bbs.home.ui.g) r0;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onHide() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onShow() {
        PageStateReportService.a.j("BBSHomeWindow");
        j3().L();
    }
}
