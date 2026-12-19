package com.yy.hiyo.mvp.base;

/* JADX INFO: loaded from: classes8.dex */
public interface e extends com.yy.hiyo.mvp.base.callback.a {
    /* JADX INFO: renamed from: getLifeCycleOwner */
    i mo770getLifeCycleOwner();

    h getMvpContext();

    <P extends BasePresenter> P getPresenter(Class<P> r1);

    h getPresenterContext();

    <P extends BasePresenter> P getViewModel(Class<P> r1);
}
