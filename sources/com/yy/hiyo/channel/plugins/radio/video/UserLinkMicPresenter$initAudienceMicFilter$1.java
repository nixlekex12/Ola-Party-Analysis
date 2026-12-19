package com.yy.hiyo.channel.plugins.radio.video;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.plugins.radio.RadioToolsHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
final class UserLinkMicPresenter$initAudienceMicFilter$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ UserLinkMicPresenter this$0;

    UserLinkMicPresenter$initAudienceMicFilter$1(UserLinkMicPresenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(UserLinkMicPresenter r0, com.yy.hiyo.channel.plugins.radio.base.a r1, Integer r2) {
        invoke$lambda$0(r0, r1, r2);
    }

    private static final void invoke$lambda$0(UserLinkMicPresenter r1, com.yy.hiyo.channel.plugins.radio.base.a r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == true) goto L7;
        if (r2 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        r2.p8(r3.intValue());
        return;
    L8:
        return;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Object r0 = ((ChannelPageContext) this.this$0.getMvpContext()).getPresenter(RadioToolsHelper.class);
        if ((r0 instanceof com.yy.hiyo.channel.plugins.radio.base.a) == false) goto L5;
        final com.yy.hiyo.channel.plugins.radio.base.a r1 = (com.yy.hiyo.channel.plugins.radio.base.a) r0;
    L6:
        com.yy.hiyo.channel.cbase.module.radio.config.c r2 = (com.yy.hiyo.channel.cbase.module.radio.config.c) ((ChannelPageContext) this.this$0.getMvpContext()).getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class);
        final UserLinkMicPresenter r3 = this.this$0;
        r2.af(new k(r3, r1));
        return;
    L5:
        r1 = null;
        goto L6
    }
}
