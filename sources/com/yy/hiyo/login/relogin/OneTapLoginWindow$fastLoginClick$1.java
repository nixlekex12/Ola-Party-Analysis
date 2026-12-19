package com.yy.hiyo.login.relogin;

import com.yy.hiyo.login.account.AccountInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
/* synthetic */ class OneTapLoginWindow$fastLoginClick$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ AccountInfo $first;
    final /* synthetic */ OneTapLoginWindow this$0;

    OneTapLoginWindow$fastLoginClick$1(AccountInfo r7, OneTapLoginWindow r8) {
        this.$first = r7;
        this.this$0 = r8;
        super(0, Intrinsics.a.class, "startLogin", "fastLoginClick$startLogin(Lcom/yy/hiyo/login/account/AccountInfo;Lcom/yy/hiyo/login/relogin/OneTapLoginWindow;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        OneTapLoginWindow.ad(this.$first, this.this$0);
    }
}
