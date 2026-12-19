package com.yy.hiyo.user.profile.online;

import com.yy.appbase.data.UserOnlineDBBean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class OnlineModel$requestUpdateUidInner$1$1$requestUid$checkUidIndex$1 extends Lambda implements Function1<UserOnlineDBBean, Integer> {
    final /* synthetic */ long $checkUid;

    OnlineModel$requestUpdateUidInner$1$1$requestUid$checkUidIndex$1(long r1) {
        this.$checkUid = r1;
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Integer invoke2(UserOnlineDBBean r5) {
        return Integer.valueOf(Intrinsics.i(r5.uid, this.$checkUid));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(UserOnlineDBBean r1) {
        return invoke2(r1);
    }
}
