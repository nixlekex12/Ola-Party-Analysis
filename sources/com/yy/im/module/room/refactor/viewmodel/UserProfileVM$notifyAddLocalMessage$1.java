package com.yy.im.module.room.refactor.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class UserProfileVM$notifyAddLocalMessage$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ com.yy.hiyo.im.base.data.e $imMsgScreenData;
    final /* synthetic */ UserProfileVM this$0;

    UserProfileVM$notifyAddLocalMessage$1(UserProfileVM r1, com.yy.hiyo.im.base.data.e r2) {
        this.this$0 = r1;
        this.$imMsgScreenData = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.this$0.getMvpContext().A().Df(this.$imMsgScreenData);
    }
}
