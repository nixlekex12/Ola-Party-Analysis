package com.yy.hiyo.channel.plugins.chat;

import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.chat.IChatModulePresenter;
import com.yy.hiyo.channel.plugins.chat.theme.ThemeRoomPresenter;
import com.yy.hiyo.channel.plugins.chat.theme.g;
import com.yy.hiyo.channel.service.themeroom.e;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.themeroom.UpgradeData;

/* JADX INFO: loaded from: classes7.dex */
public final class ChatModulePresenter extends IChatModulePresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
    public ChatModulePresenter() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.module.chat.IChatModulePresenter
    public int jf() {
        if (((ChannelPageContext) getMvpContext()).Eb(ThemeRoomPresenter.class) == true) goto L5;
        return 0;
    L5:
        return ((ThemeRoomPresenter) ((ChannelPageContext) getMvpContext()).getPresenter(ThemeRoomPresenter.class)).Of();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.module.chat.IChatModulePresenter
    public void kf() {
        if (((ChannelPageContext) getMvpContext()).Eb(ThemeRoomPresenter.class) == false) goto L6;
        ThemeRoomPresenter.Wf((ThemeRoomPresenter) ((ChannelPageContext) getMvpContext()).getPresenter(ThemeRoomPresenter.class), false, false, 0, 0, 14, null);
        g.a.h(e());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.chat.IChatModulePresenter
    public void lf() {
        e r0 = (e) getChannel().c3(e.class);
        UpgradeData r1 = r0.Th().getChatThemeData();
        if (r1 == null) goto L6;
        g r2 = g.a;
        String r3 = e();
        Integer r4 = r1.theme_id;
        Intrinsics.checkNotNullExpressionValue(r4, "it.theme_id");
        int r5 = r4.intValue();
        Integer r6 = r1.theme_id;
        Intrinsics.checkNotNullExpressionValue(r6, "it.theme_id");
        r2.g(r3, r5, r0.si(r6.intValue()));
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.chat.IChatModulePresenter
    public void mf() {
        e r0 = (e) getChannel().c3(e.class);
        UpgradeData r1 = r0.Th().getChatThemeData();
        if (r1 == null) goto L6;
        g r2 = g.a;
        String r3 = e();
        Integer r4 = r1.theme_id;
        Intrinsics.checkNotNullExpressionValue(r4, "it.theme_id");
        int r5 = r4.intValue();
        Integer r6 = r1.theme_id;
        Intrinsics.checkNotNullExpressionValue(r6, "it.theme_id");
        r2.q(r3, r5, r0.si(r6.intValue()));
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.chat.IChatModulePresenter
    public void nf() {
        g.a.r(e());
    }
}
