package com.yy.hiyo.wallet.ai;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.money.api.aipack.GetUserChatStatRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
final class AiCimService$reqUserChatStat$2 extends Lambda implements n<GetUserChatStatRes, Long, String, Unit> {
    final /* synthetic */ com.yy.appbase.callback.b<GetUserChatStatRes> $callback;

    AiCimService$reqUserChatStat$2(com.yy.appbase.callback.b<GetUserChatStatRes> r1) {
        this.$callback = r1;
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(GetUserChatStatRes r3, Long r4, String r5) {
        invoke(r3, r4.longValue(), r5);
        return Unit.a;
    }

    public final void invoke(@Nullable GetUserChatStatRes r4, long r5, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
        m.l("AiCimService", "reqUserChatStat doOnError code:" + r5 + ", msg:" + r7, new Object[0]);
        com.yy.appbase.callback.b<GetUserChatStatRes> r6 = this.$callback;
        if (r6 == null) goto L6;
        r6.W8((int) r5, r7, new Object[0]);
        return;
    }
}
