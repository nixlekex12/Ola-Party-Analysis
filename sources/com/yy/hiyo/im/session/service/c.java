package com.yy.hiyo.im.session.service;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.im.session.base.interfaces.f;
import com.yy.hiyo.im.session.base.service.d;
import com.yy.hiyo.im.session.viewmodel.BizViewModel;
import com.yy.hiyo.im.session.viewmodel.SuggestedFriendViewModel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements d {

    @NotNull
    private final m a;

    public c(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
    }

    @Override // com.yy.hiyo.im.session.base.service.d
    @NotNull
    public f dy() {
        com.yy.hiyo.im.session.viewmodel.mvvm.a r0 = BizViewModel.bf(this.a.getActivity(), SuggestedFriendViewModel.class, ServiceManagerProxy.d(), new h(this.a.getContext()));
        Intrinsics.checkNotNullExpressionValue(r0, "getVM(\n            env.a…er(env.context)\n        )");
        return (f) r0;
    }
}
