package com.yy.hiyo.mvp.base;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d {
    public static i a(e r0) {
        return r0.getMvpContext().G2();
    }

    public static BasePresenter b(e r0, Class r1) {
        return (BasePresenter) r0.getPresenterContext().getPresenter(r1);
    }

    public static h c(e r0) {
        return r0.getMvpContext();
    }

    public static BasePresenter d(e r0, Class r1) {
        return (BasePresenter) r0.getMvpContext().getPresenter(r1);
    }
}
