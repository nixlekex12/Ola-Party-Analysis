package com.yy.hiyo.component.publicscreen.model;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiyo.component.publicscreen.callback.c;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.money.api.newcomerguide.NewComerEnterRoomRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class SimpleMsgModel$getNewUser$2 extends Lambda implements n<NewComerEnterRoomRes, Long, String, Unit> {
    final /* synthetic */ c $callback;

    SimpleMsgModel$getNewUser$2(c r1) {
        this.$callback = r1;
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(NewComerEnterRoomRes r3, Long r4, String r5) {
        invoke(r3, r4.longValue(), r5);
        return Unit.a;
    }

    public final void invoke(@Nullable NewComerEnterRoomRes r3, long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        m.l("SimpleMsgModel", "getNewUser, onError, code=" + r4 + ", msg=" + r6, new Object[0]);
        c r5 = this.$callback;
        if (r5 == null) goto L6;
        r5.onError((int) r4, r6);
        return;
    }
}
