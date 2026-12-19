package com.yy.hiyo.user.profile.online;

import androidx.lifecycle.r;
import androidx.lifecycle.t;
import com.yy.appbase.data.UserOnlineDBBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class OnlineModel$getUserStatus$1 extends Lambda implements Function1<Class<UserOnlineDBBean>, Unit> {
    final /* synthetic */ Function1<t<UserOnlineDBBean>, Unit> $inflateDataAction;
    final /* synthetic */ r<UserOnlineDBBean> $resLiveData;

    /* JADX WARN: Multi-variable type inference failed */
    OnlineModel$getUserStatus$1(Function1<? super t<UserOnlineDBBean>, Unit> r1, r<UserOnlineDBBean> r2) {
        this.$inflateDataAction = r1;
        this.$resLiveData = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Class<UserOnlineDBBean> r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Class<UserOnlineDBBean> r2) {
        this.$inflateDataAction.invoke(this.$resLiveData);
    }
}
