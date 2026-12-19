package com.yy.hiyo.channel.plugins.chat;

import android.os.Message;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.base.utils.w0;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.d;
import com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter;
import com.yy.hiyo.channel.cbase.module.chat.IChatModulePresenter;
import com.yy.hiyo.channel.cbase.module.chat.IChatThemeRoomPresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter;
import com.yy.hiyo.channel.component.hat.HatPresenter;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.chat.seat.ChatSeatPresenter;
import com.yy.hiyo.channel.plugins.chat.theme.ThemeRoomPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.normal.EmptyPluginPresenter;
import com.yy.hiyo.channel.service.themeroom.e;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import com.yy.weight.YYPlaceHolderView;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class b extends com.yy.hiyo.channel.plugins.voiceroom.c {
    public b(@NotNull j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a
    @NotNull
    protected Class<? extends AbsPluginPresenter> F0() {
        return EmptyPluginPresenter.class;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public void Q() {
        super.Q();
        ((e) getChannel().c3(e.class)).resetData();
    }

    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.b S0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new a(r2, this);
    }

    @NotNull
    protected ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> T0(@NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        return new ChatRoomContext(getChannel(), p(), r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public t<Map<Long, FacePoint>> U0() {
        t<Map<Long, FacePoint>> r0 = ((SeatPresenter) ((ChannelPageContext) r()).getPresenter(SeatPresenter.class)).Mf();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.getPresenter(…a).realRelSeatMapLocation");
        return r0;
    }

    public boolean V0() {
        return true;
    }

    protected void X0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r4, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.l0(r4, r5);
        r5.getPresenter(HatPresenter.class);
        r5.getPresenter(IChatModulePresenter.class);
        ThemeRoomPresenter r0 = (ThemeRoomPresenter) r5.getPresenter(ThemeRoomPresenter.class);
        View r1 = r4.o().findViewById(R.id.themeRoomBubbleHolder);
        Intrinsics.checkNotNullExpressionValue(r1, "page.pageView.findViewBy…id.themeRoomBubbleHolder)");
        r0.ta(r1);
        IRevenueToolsModulePresenter r6 = (IRevenueToolsModulePresenter) r5.getPresenter(IRevenueToolsModulePresenter.class);
        View r7 = r4.o().findViewById(R.id.quickGiftMenuHolder);
        Intrinsics.checkNotNullExpressionValue(r7, "page.pageView.findViewBy…R.id.quickGiftMenuHolder)");
        r6.Gf((YYPlaceHolderView) r7);
        ((e) getChannel().c3(e.class)).m();
    }

    protected void Z0(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r4, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.m0(r4, r5);
        if (w0.g(r5.getContext()) > 1920) goto L8;
        PublicScreenDragBarPresenter r0 = (PublicScreenDragBarPresenter) r5.getPresenter(PublicScreenDragBarPresenter.class);
        r0.Nf(false);
        View r1 = r4.o().findViewById(R.id.chatCollapsedLayout);
        Intrinsics.checkNotNullExpressionValue(r1, "page.pageView.findViewBy…R.id.chatCollapsedLayout)");
        r0.Of((ConstraintLayout) r1);
        r0.Lf(R.id.guide_line_1);
        r0.Hf(R.id.seat_bottom_line);
        YYPlaceHolderView r6 = r4.l(R.id.dragBarHolder);
        if (r6 == null) goto L8;
        r0.ta(r6);
    L8:
        if (V0() == false) goto L11;
        ((SeatLocationPresenter) r5.getPresenter(SeatLocationPresenter.class)).lf(U0());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return S0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.context.c i(ChannelPluginData r1) {
        return T0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(SeatPresenter.class, ChatSeatPresenter.class), o.a(IChatThemeRoomPresenter.class, ThemeRoomPresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void l0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        X0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        Z0((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    public SceneAudioConfig u() {
        return SceneAudioConfig.Companion.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public void y(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        super.y(r5);
        int r1 = r5.what;
        if (r1 != d.k) goto L8;
        if ((r5.obj instanceof com.yy.hiyo.channel.cbase.module.audiopk.a) == false) goto L13;
        IAudioPkModulePresenter r0 = (IAudioPkModulePresenter) ((ChannelPageContext) r()).getPresenter(IAudioPkModulePresenter.class);
        Object r6 = r5.obj;
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.module.audiopk.OpenAudioPkInviteParam");
        r0.qf((com.yy.hiyo.channel.cbase.module.audiopk.a) r6);
        return;
    L13:
        return;
    L8:
        if (r1 == d.l) goto L10;
        return;
    L10:
        if ((r5.obj instanceof com.yy.hiyo.channel.cbase.module.audiopk.a) == false) goto L16;
        IAudioPkModulePresenter r2 = (IAudioPkModulePresenter) ((ChannelPageContext) r()).getPresenter(IAudioPkModulePresenter.class);
        Object r7 = r5.obj;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.module.audiopk.OpenAudioPkInviteParam");
        r2.rf((com.yy.hiyo.channel.cbase.module.audiopk.a) r7);
        return;
    }
}
