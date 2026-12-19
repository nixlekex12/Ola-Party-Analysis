package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.plugintools.IPlayToolsManager;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.ChannelToolsPresenter;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class g0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    @NotNull
    public static final a e = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public g0() {
    }

    public static /* synthetic */ void s(com.yy.hiyo.mvp.base.h r0, com.yy.appbase.push.pushhiido.a r1, g0 r2, ActivityActionList r3) {
        t(r0, r1, r2, r3);
    }

    private static final void t(com.yy.hiyo.mvp.base.h r1, com.yy.appbase.push.pushhiido.a r2, g0 r3, ActivityActionList r4) {
        Intrinsics.checkNotNullParameter(r1, "$mvpContext");
        Intrinsics.checkNotNullParameter(r2, "$callback");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r1.isDestroy() == false) goto L5;
        return;
    L5:
        if (r4 == null) goto L12;
        List<ActivityAction> r5 = r4.list;
        if (r5 == null) goto L14;
        Iterator<T> r6 = r5.iterator();
    L10:
        if (r6.hasNext() == false) goto L15;
        ActivityAction r7 = (ActivityAction) r6.next();
        Intrinsics.checkNotNullExpressionValue(r7, "action");
        r2.onSuccess(r3.u(r7));
        goto L10
    L15:
        return;
    L14:
        return;
    }

    private final com.yy.hiyo.channel.base.bean.e u(ActivityAction r5) {
        com.yy.hiyo.channel.base.bean.e r0 = new com.yy.hiyo.channel.base.bean.e(this, c(), true);
        String r1 = r5.title;
        Intrinsics.checkNotNullExpressionValue(r1, "action.title");
        r0.C(r1);
        r0.t(r5.iconUrl);
        r0.B((int) r5.id);
        r0.A(r5.roomPluginType);
        r0.r(r5.gameId);
        ActivityAction.LinkShowType r2 = r5.linkType;
        Intrinsics.checkNotNullExpressionValue(r2, "action.linkType");
        r0.u(r2);
        Map<String, Object> r3 = r0.b();
        String r4 = r5.linkUrl;
        Intrinsics.checkNotNullExpressionValue(r4, "action.linkUrl");
        r3.put("key_play_tools_url", r4);
        Map<String, Object> r6 = r0.b();
        List<Integer> r7 = r5.exclusionPlugins;
        Intrinsics.checkNotNullExpressionValue(r7, "action.exclusionPlugins");
        r6.put("key_plugin_tools_item", r7);
        Map<String, Object> r8 = r0.b();
        if (((com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class)).Ph(r5.roomPluginType) == false) goto L5;
        int r9 = R.drawable.icon_tools_close;
    L6:
        r8.put("key_play_tool_playing", Integer.valueOf(r9));
        boolean r10 = ((ChannelToolsPresenter) k(ChannelToolsPresenter.class)).Of(g(r0), r5.hasShowRed);
        if (j().isDestroy() == true) goto L9;
        ((BottomPresenter) k(BottomPresenter.class)).Sh(g(r0), r10);
    L9:
        r0.v(r10);
        return r0;
    L5:
        r9 = -1;
        goto L6
    }

    private final com.yy.hiyo.wallet.base.action.c v() {
        ChannelDetailInfo r0 = i().x().a1();
        if (r0 != null) goto L5;
        r0 = new ChannelDetailInfo();
    L5:
        ChannelTagItem r1 = r0.baseInfo.tag.getFirstTag();
        com.yy.hiyo.wallet.base.action.c r2 = new com.yy.hiyo.wallet.base.action.c("" + r1.getTagId(), r1.getName(), i().T2().Eb(com.yy.appbase.account.b.n()));
        r2.m(i().R2().yf().getMode());
        r2.k(i().R2().yf().getPluginId());
        ChannelPluginData r3 = i().R2().yf();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.pluginService.curPluginData");
        r2.l(com.yy.hiyo.channel.base.bean.plugins.a.a(r3));
        r2.j(i().t3().d4());
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.PluginTools;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull final com.yy.hiyo.mvp.base.h r8, @NotNull final com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r9) {
        Intrinsics.checkNotNullParameter(r8, "mvpContext");
        Intrinsics.checkNotNullParameter(r9, "callback");
        super.e(r8, r9);
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).v4(i().e(), v(), 34, new f0(r8, r9, this), false);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        l();
        ((IPlayToolsManager) k(IPlayToolsManager.class)).kf(r3);
        ((ChannelToolsPresenter) k(ChannelToolsPresenter.class)).Ef(g(r3));
        ((BottomPresenter) k(BottomPresenter.class)).Sh(g(r3), false);
        ((com.yy.hiyo.channel.service.themeroom.e) i().c3(com.yy.hiyo.channel.service.themeroom.e.class)).rj();
    }
}
