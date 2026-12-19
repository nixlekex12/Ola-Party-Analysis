package com.yy.hiyo.channel.component.yycode;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.cactivity.base.service.d;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.ChannelToolsPresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class YYCodeExpandParamPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a h = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public YYCodeExpandParamPresenter() {
    }

    public final void jf(@Nullable Object r9) {
        m.l("YYCodeRoomPresenter", "expandParam obj " + r9, new Object[0]);
        if ((r9 instanceof String) == true) goto L5;
        return;
    L5:
        if (Intrinsics.c(r9, "openInputDialog") == false) goto L10;
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == true) goto L10;
        ((BottomPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(BottomPresenter.class)).ti();
    L10:
        if (Intrinsics.c(r9, "openActPanel") == false) goto L15;
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == true) goto L15;
        ((BottomPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(BottomPresenter.class)).xi(true);
    L15:
        if (Intrinsics.c(r9, "channelActGuide") == false) goto L20;
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == true) goto L20;
        ((ChannelToolsPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(ChannelToolsPresenter.class)).b4(-1, -1, -1, ToolsID.CHANNEL_ACTIVITY.getId());
    L20:
        if (Intrinsics.c(r9, "openChannelAct") == false) goto L25;
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == true) goto L25;
        com.yy.hiyo.channel.component.bottombar.add.a.C1262a.a((com.yy.hiyo.channel.component.bottombar.add.a) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(ChannelToolsPresenter.class), ToolsID.CHANNEL_ACTIVITY.getId(), 0, 0, 0, 14, null);
    L25:
        if (Intrinsics.c(r9, "channelActCreate") == true) goto L27;
        return;
    L27:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == true) goto L32;
        ((d) ServiceManagerProxy.getService(d.class)).Ht().a(new com.yy.hiyo.cactivity.base.param.a(e()));
        return;
    }
}
