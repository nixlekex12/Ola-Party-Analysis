package com.yy.hiyo.wallet.ai;

import com.yy.base.logger.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.money.api.aipack.ChatStat;
import net.ihago.money.api.aipack.GetUserChatStatRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class AiCimService$reqUserChatStat$1 extends Lambda implements Function1<GetUserChatStatRes, Unit> {
    final /* synthetic */ com.yy.appbase.callback.b<GetUserChatStatRes> $callback;
    final /* synthetic */ AiCimService this$0;

    AiCimService$reqUserChatStat$1(AiCimService r1, com.yy.appbase.callback.b<GetUserChatStatRes> r2) {
        this.this$0 = r1;
        this.$callback = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GetUserChatStatRes r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull GetUserChatStatRes r5) {
        Intrinsics.checkNotNullParameter(r5, "it");
        ChatStat r0 = r5.chat_info;
        if (r0 == null) goto L5;
        AiCimService.n(this.this$0, r0);
    L5:
        m.l("AiCimService", "reqUserChatStat doOnSuccess " + AiCimService.d(this.this$0), new Object[0]);
        com.yy.appbase.callback.b<GetUserChatStatRes> r1 = this.$callback;
        if (r1 == null) goto L9;
        r1.O1(r5, new Object[0]);
        return;
    }
}
