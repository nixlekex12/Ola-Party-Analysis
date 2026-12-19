package com.yy.hiyo.channel.plugins.general.party.panel.room;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.f1;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.im.session.base.data.ChatPageModuleData;
import com.yy.hiyo.im.session.base.data.PartyResResultBean;
import com.yy.hiyo.im.session.base.data.WhiteBlackBean;
import com.yy.hiyo.im.session.base.view.PartySource;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ShowInfo;
import net.ihago.channel.srv.share.ShareStatus;
import net.ihago.channel.srv.share.Status;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PartyRoomPage extends YYFrameLayout implements com.yy.hiyo.channel.plugins.general.party.panel.a {

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.general.databinding.q b;

    @NotNull
    private final kotlin.j c;

    @Nullable
    private me.drakeet.multitype.f d;
    private boolean f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;
    private boolean h;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            r2.set(0, 0, 0, w0.d(10.0f));
        }
    }

    @JvmOverloads
    public PartyRoomPage(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super(r4.getContext(), r5);
        this.a = r4;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.general.databinding.q r7 = com.yy.hiyo.channel.plugins.general.databinding.q.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…RoomPageBinding::inflate)");
        this.b = r7;
        this.c = kotlin.k.b(PartyRoomPage$channelPageService$2.INSTANCE);
        this.g = new com.yy.base.event.kvo.helper.a(this);
        Yc();
        Sc();
        Fc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.general.databinding.q.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ PartyRoomPage(com.yy.hiyo.channel.cbase.context.c r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ Unit Ac(PartyRoomPage r0, Unit r1) {
        return Jc(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.context.c Bc(PartyRoomPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ void Cc(PartyRoomPage r0, f1 r1) {
        r0.ad(r1);
    }

    public static final /* synthetic */ void Ec(PartyRoomPage r0, f1 r1) {
        r0.bd(r1);
    }

    private final void Fc() {
        String r0 = this.a.getChannel().e();
        PartyResResultBean r1 = getChannelPageService().Pd(r0);
        this.g.d(r1);
        WhiteBlackBean r2 = getChannelPageService().km(r0);
        this.g.d(r2);
        this.g.d(getChannelPageService().a());
    }

    private final void Ic(final f1 r4) {
        com.yy.base.logger.m.l("PartyRoomPage", "cancelStickOnTop " + r4.a().getChannelId(), new Object[0]);
        com.yy.base.taskexecutor.job.a r0 = com.yy.base.taskexecutor.job.a.e(ServiceManagerProxy.c());
        Intrinsics.checkNotNullExpressionValue(r0, "just(ServiceManagerProxy.getInstance())");
        com.yy.base.taskexecutor.job.d.c(com.yy.base.taskexecutor.job.d.c(r0, PartyRoomPage$cancelStickOnTop$1.INSTANCE), new PartyRoomPage$cancelStickOnTop$2(r4)).f(new k(this)).h(new l(), new c());
    }

    private static final Unit Jc(PartyRoomPage r0, Unit r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.ed();
        return Unit.a;
    }

    private static final void Kc(Unit r2) {
        com.yy.base.logger.m.l("PartyRoomPage", "im cancel sticky on top success", new Object[0]);
    }

    private static final void Mc(Throwable r2) {
        com.yy.base.logger.m.l("PartyRoomPage", "im cancel sticky on top error " + r2, new Object[0]);
    }

    private final void Nc() {
        String r0 = this.a.getChannel().e();
        ShowInfo r1 = new ShowInfo.Builder().channel_cid(r0).show_type(2).build();
        if (com.yy.base.g.f == true) goto L5;
    L9:
        com.yy.hiyo.channel.base.bean.create.a r2 = new com.yy.hiyo.channel.base.bean.create.a.C1206a().h(com.yy.hiyo.channel.base.bean.create.a.b.c).l(true).g("2").j(r1.channel_cid).f(29).c();
        r2.g = r0;
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.d.V;
        r3.obj = r2;
        e0 r4 = this.a.getChannel();
        if (r4 == null) goto L14;
        d1 r5 = r4.t3();
        if (r5 == null) goto L14;
        r3.arg2 = Integer.valueOf(r5.d4()).intValue();
    L14:
        v.r().v(r3);
        e0 r6 = this.a.getChannel();
        if (r6 == null) goto L23;
        y r7 = r6.x();
        if (r7 == null) goto L23;
        ChannelDetailInfo r8 = r7.a1();
        if (r8 == null) goto L23;
        ChannelInfo r9 = r8.baseInfo;
        if (r9 == null) goto L23;
        Boolean r10 = Boolean.valueOf(r9.isFamily());
    L24:
        boolean r11 = com.yy.appbase.extension.a.a(r10);
        com.yy.hiyo.channel.plugins.general.party.panel.room.a.a.h(PartySource.CHANNEL, r0, r11);
        if (r11 == false) goto L35;
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "family_open_subchannel_click");
        e0 r13 = this.a.getChannel();
        if (r13 == null) goto L32;
        d1 r14 = r13.t3();
        if (r14 == null) goto L32;
        String r15 = Integer.valueOf(r14.d4()).toString();
        if (r15 == null) goto L32;
    L33:
        r12.p("user_identity", r15);
        return;
    L32:
        r15 = "";
        goto L33
    L35:
        return;
    L23:
        r10 = null;
        goto L24
    L5:
        if (TextUtils.isEmpty(r1.channel_cid) == false) goto L9;
        throw new IllegalStateException("startRoomFromGroup room_cid is null");
    }

    private final boolean Oc() {
        if (getChannelPageService().km(this.a.getChannel().e()).getPermission() != 2) goto L5;
        return true;
    L5:
        e0 r0 = this.a.getChannel();
        if (r0 == null) goto L12;
        d1 r1 = r0.t3();
        if (r1 == null) goto L12;
        if (r1.O(com.yy.appbase.account.b.n()) != true) goto L12;
        boolean r2 = true;
    L13:
        if (r2 == false) goto L15;
        return true;
    L15:
        e0 r3 = this.a.getChannel();
        if (r3 == null) goto L22;
        d1 r4 = r3.t3();
        if (r4 == null) goto L22;
        if (r4.d4() != 5) goto L22;
        boolean r5 = true;
    L23:
        if (r5 == false) goto L38;
        e0 r6 = this.a.getChannel();
        if (r6 == null) goto L35;
        y r7 = r6.x();
        if (r7 == null) goto L35;
        ChannelDetailInfo r8 = r7.a1();
        if (r8 == null) goto L35;
        ChannelInfo r9 = r8.baseInfo;
        if (r9 == null) goto L35;
        if (r9.channelShowPermit != 1) goto L35;
        boolean r10 = true;
    L36:
        if (r10 == false) goto L38;
        return true;
    L35:
        r10 = false;
    L38:
        return false;
    L22:
        r5 = false;
    L12:
        r2 = false;
        goto L13
    }

    private final void Sc() {
        this.b.g.getBinding().c.setOnClickListener(new e(this));
        this.b.d.setOnClickListener(new f(this));
        this.b.h.R(new g(this));
        this.b.h.L(false);
    }

    private static final void Tc(PartyRoomPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Nc();
    }

    private static final void Uc(PartyRoomPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Nc();
    }

    private static final void Vc(PartyRoomPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        com.yy.hiyo.im.session.base.service.a r3 = r1.getChannelPageService();
        String r4 = r1.a.getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r4, "mvpContext.channel.channelId");
        r3.yk(r4, true);
    }

    private final void Yc() {
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.d = r0;
        r0.w(f1.class, new PartyRoomPage$initPartyListView$1(this));
        this.b.i.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.b.i.addItemDecoration(new a());
        this.b.i.setAdapter(this.d);
    }

    private final void ad(f1 r6) {
        boolean r1 = false;
        com.yy.base.logger.m.l("PartyRoomPage", "openRoom cid:" + r6.a().getChannelId(), new Object[0]);
        EnterParam r0 = EnterParam.of(r6.a().getChannelId()).Z(45).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "2", "1")).V();
        ShareStatus r7 = r6.g();
        Boolean r2 = null;
        if (r7 == null) goto L5;
        Integer r8 = r7.status;
    L6:
        if (r8 != null) goto L8;
        int r9 = Status.S_NONE.getValue();
    L10:
        if (r9 != Status.S_PAUSE.getValue()) goto L12;
    L13:
        r1 = true;
    L14:
        r0.setExtra("key_if_screen", Boolean.valueOf(r1));
        Message r10 = Message.obtain();
        r10.what = com.yy.appbase.a.d.f;
        r10.obj = r0;
        v.r().v(r10);
        e0 r11 = this.a.getChannel();
        if (r11 == null) goto L24;
        y r12 = r11.x();
        if (r12 == null) goto L24;
        ChannelDetailInfo r13 = r12.a1();
        if (r13 == null) goto L24;
        ChannelInfo r14 = r13.baseInfo;
        if (r14 == null) goto L24;
        r2 = Boolean.valueOf(r14.isFamily());
    L24:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L27;
        com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "family_subchannel_click");
        return;
    L27:
        return;
    L12:
        if (r9 != Status.S_SHARING.getValue()) goto L14;
    L8:
        r9 = r8.intValue();
        goto L10
    L5:
        r8 = null;
        goto L6
    }

    private final void bd(final f1 r6) {
        e0 r0 = this.a.getChannel();
        boolean r1 = false;
        if (r0 == null) goto L9;
        d1 r2 = r0.t3();
        if (r2 == null) goto L9;
        if (r2.O(com.yy.appbase.account.b.n()) != true) goto L9;
        r1 = true;
    L9:
        if (r1 == false) goto L31;
        ArrayList r3 = new ArrayList();
        if (r6.j() == false) goto L13;
        com.yy.framework.core.ui.dialog.popmenu.a r4 = new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.title_channel_room_cancel_sticky_to_top), new b(this, r6));
    L14:
        r3.add(r4);
        new com.yy.framework.core.ui.dialog.frame.h(this.a.getContext()).t(com.yy.framework.core.ui.dialog.frame.g.c1, r3, true, true);
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_top_pop_show");
        e0 r5 = this.a.getChannel();
        String r8 = null;
        if (r5 == null) goto L23;
        y r9 = r5.x();
        if (r9 == null) goto L23;
        ChannelDetailInfo r10 = r9.a1();
        if (r10 == null) goto L23;
        ChannelInfo r11 = r10.baseInfo;
        if (r11 == null) goto L23;
        String r12 = r11.getChannelId();
    L24:
        com.yy.yylite.commonbase.hiido.a r13 = r7.p("room_id", r12);
        e0 r14 = this.a.getChannel();
        if (r14 == null) goto L29;
        d1 r15 = r14.t3();
        if (r15 == null) goto L29;
        r8 = Integer.valueOf(r15.d4()).toString();
    L29:
        com.yy.yylite.commonbase.hiido.a r16 = r13.p("user_role", r8).p("party_top_pop_source", "1");
        Intrinsics.checkNotNullExpressionValue(r16, "obtain()\n               …rty_top_pop_source\", \"1\")");
        com.yy.appbase.extensions.e.b(r16);
        return;
    L23:
        r12 = null;
        goto L24
    L13:
        r4 = new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.title_channel_room_sticky_to_top), new d(this, r6));
        goto L14
    }

    private static final void cd(PartyRoomPage r3, f1 r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$bean");
        r3.Ic(r4);
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_top_pop_box");
        e0 r0 = r3.a.getChannel();
        String r1 = null;
        if (r0 == null) goto L11;
        y r2 = r0.x();
        if (r2 == null) goto L11;
        ChannelDetailInfo r6 = r2.a1();
        if (r6 == null) goto L11;
        ChannelInfo r7 = r6.baseInfo;
        if (r7 == null) goto L11;
        String r8 = r7.getChannelId();
    L12:
        com.yy.yylite.commonbase.hiido.a r9 = r5.p("room_id", r8);
        e0 r10 = r3.a.getChannel();
        if (r10 == null) goto L17;
        d1 r11 = r10.t3();
        if (r11 == null) goto L17;
        r1 = Integer.valueOf(r11.d4()).toString();
    L17:
        com.yy.yylite.commonbase.hiido.a r12 = r9.p("user_role", r1).p("party_top_pop_source", "1");
        Intrinsics.checkNotNullExpressionValue(r12, "obtain()\n               …rty_top_pop_source\", \"1\")");
        com.yy.appbase.extensions.e.b(r12);
        return;
    L11:
        r8 = null;
        goto L12
    }

    private static final void dd(PartyRoomPage r3, f1 r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$bean");
        r3.gd(r4);
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_top_pop_box");
        e0 r0 = r3.a.getChannel();
        String r1 = null;
        if (r0 == null) goto L11;
        y r2 = r0.x();
        if (r2 == null) goto L11;
        ChannelDetailInfo r6 = r2.a1();
        if (r6 == null) goto L11;
        ChannelInfo r7 = r6.baseInfo;
        if (r7 == null) goto L11;
        String r8 = r7.getChannelId();
    L12:
        com.yy.yylite.commonbase.hiido.a r9 = r5.p("room_id", r8);
        e0 r10 = r3.a.getChannel();
        if (r10 == null) goto L17;
        d1 r11 = r10.t3();
        if (r11 == null) goto L17;
        r1 = Integer.valueOf(r11.d4()).toString();
    L17:
        com.yy.yylite.commonbase.hiido.a r12 = r9.p("user_role", r1).p("party_top_pop_source", "1");
        Intrinsics.checkNotNullExpressionValue(r12, "obtain()\n               …rty_top_pop_source\", \"1\")");
        com.yy.appbase.extensions.e.b(r12);
        return;
    L11:
        r8 = null;
        goto L12
    }

    private final void ed() {
        com.yy.hiyo.im.session.base.service.a r0 = getChannelPageService();
        String r1 = this.a.getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.channel.channelId");
        r0.yk(r1, false);
    }

    public static /* synthetic */ void gc(Throwable r0) {
        id(r0);
    }

    private final void gd(final f1 r4) {
        com.yy.base.logger.m.l("PartyRoomPage", "stickOnTop " + r4.a().getChannelId(), new Object[0]);
        com.yy.base.taskexecutor.job.a r0 = com.yy.base.taskexecutor.job.a.e(ServiceManagerProxy.c());
        Intrinsics.checkNotNullExpressionValue(r0, "just(ServiceManagerProxy.getInstance())");
        com.yy.base.taskexecutor.job.d.c(com.yy.base.taskexecutor.job.d.c(r0, PartyRoomPage$stickOnTop$1.INSTANCE), new PartyRoomPage$stickOnTop$2(r4)).f(new h(this)).h(new i(), new j());
    }

    private final com.yy.hiyo.im.session.base.service.a getChannelPageService() {
        return (com.yy.hiyo.im.session.base.service.a) this.c.getValue();
    }

    public static /* synthetic */ void hc(PartyRoomPage r0, f1 r1) {
        dd(r0, r1);
    }

    private static final void hd(Unit r2) {
        com.yy.base.logger.m.l("PartyRoomPage", "im sticky on top success", new Object[0]);
    }

    private static final void id(Throwable r2) {
        com.yy.base.logger.m.l("PartyRoomPage", "im sticky on top error " + r2, new Object[0]);
    }

    public static /* synthetic */ void jc(PartyRoomPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        Vc(r0, r1);
    }

    private static final Unit kd(PartyRoomPage r0, Unit r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.ed();
        return Unit.a;
    }

    public static /* synthetic */ Unit lc(PartyRoomPage r0, Unit r1) {
        return kd(r0, r1);
    }

    public static /* synthetic */ void mc(PartyRoomPage r0, f1 r1) {
        cd(r0, r1);
    }

    private final void od() {
        boolean r0 = Oc();
        boolean r1 = getChannelPageService().t8();
        boolean r3 = false;
        com.yy.base.logger.m.l("PartyRoomPage", "updateCreateJoinBtnStatus hasPermission:" + r0 + " limit:" + r1, new Object[0]);
        if (r0 == false) goto L6;
        if (r1 == true) goto L6;
        boolean r2 = true;
    L7:
        this.b.g.r3(r2);
        if (r2 == false) goto L15;
        EmptyPartyView r4 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.emptyLayout");
        if (r4.getVisibility() != 0) goto L12;
        r3 = true;
    L12:
        if (r3 == true) goto L15;
        YYFrameLayout r5 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.createLayout");
        com.yy.weight.extensions.k.Y(r5);
    L15:
        if (this.f == true) goto L18;
        com.yy.hiyo.channel.plugins.general.party.panel.room.a.a.i(PartySource.CHANNEL, this.a.getChannel().e());
        this.f = true;
        return;
    L18:
        return;
    L6:
        r2 = false;
        goto L7
    }

    public static /* synthetic */ void pc(Throwable r0) {
        Mc(r0);
    }

    private final void pd() {
        boolean r1 = true;
        if (getChannelPageService().a().getChannelPartyList().size() > 0) goto L5;
        boolean r0 = true;
    L6:
        SmartRefreshLayout r3 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.lyRefresh");
        int r5 = 8;
        if ((!r0) == false) goto L9;
        int r4 = 0;
    L10:
        r3.setVisibility(r4);
        boolean r6 = getChannelPageService().a().getHasRequestPartyListMark();
        EmptyPartyView r7 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.emptyLayout");
        if (r0 == false) goto L14;
        if (r6 == false) goto L14;
        boolean r2 = true;
    L15:
        if (r2 == false) goto L17;
        r5 = 0;
    L17:
        r7.setVisibility(r5);
        EmptyPartyView r8 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.emptyLayout");
        if (r8.getVisibility() == 0) goto L21;
        r1 = false;
    L21:
        if (r1 == false) goto L23;
        YYFrameLayout r9 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.createLayout");
        com.yy.weight.extensions.k.E(r9);
    L23:
        ArrayList r10 = new ArrayList();
        r10.addAll(getChannelPageService().a().getChannelPartyList());
        me.drakeet.multitype.f r11 = this.d;
        if (r11 == null) goto L27;
        r11.y(r10);
    L27:
        me.drakeet.multitype.f r12 = this.d;
        if (r12 == null) goto L31;
        r12.notifyDataSetChanged();
        return;
    L31:
        return;
    L14:
        r2 = false;
        goto L15
    L9:
        r4 = 8;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    public static /* synthetic */ void qc(Unit r0) {
        hd(r0);
    }

    public static /* synthetic */ void uc(PartyRoomPage r0, View r1) {
        Uc(r0, r1);
    }

    public static /* synthetic */ void wc(PartyRoomPage r0, View r1) {
        Tc(r0, r1);
    }

    public static /* synthetic */ void xc(Unit r0) {
        Kc(r0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_channel_tab_party_list", sourceClass = ChatPageModuleData.class)
    public final void notifyPartyListUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        od();
        pd();
    }

    @KvoMethodAnnotation(name = "kvo_channel_while_black_permission", sourceClass = WhiteBlackBean.class)
    public final void notifyWhiteBlackListResult(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        od();
    }

    @Override // com.yy.hiyo.channel.plugins.general.party.panel.a
    public void onShow() {
        String r0 = this.a.getChannel().e();
        if (this.h == true) goto L5;
        ed();
        this.b.b.lc(r0);
        this.h = true;
    L5:
        getChannelPageService().VC(r0);
        e0 r1 = this.a.getChannel();
        if (r1 == null) goto L14;
        y r2 = r1.x();
        if (r2 == null) goto L14;
        ChannelDetailInfo r3 = r2.a1();
        if (r3 == null) goto L14;
        ChannelInfo r4 = r3.baseInfo;
        if (r4 == null) goto L14;
        Boolean r5 = Boolean.valueOf(r4.isFamily());
    L16:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L25;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "family_open_subchannel_show");
        e0 r7 = this.a.getChannel();
        if (r7 == null) goto L23;
        d1 r8 = r7.t3();
        if (r8 == null) goto L23;
        String r9 = Integer.valueOf(r8.d4()).toString();
        if (r9 == null) goto L23;
    L24:
        r6.p("user_identity", r9);
    L23:
        r9 = "";
    L25:
        com.yy.hiyo.channel.plugins.general.party.panel.room.a r10 = com.yy.hiyo.channel.plugins.general.party.panel.room.a.a;
        Intrinsics.checkNotNullExpressionValue(r0, "cid");
        r10.l(r0);
        return;
    L14:
        r5 = null;
        goto L16
    }

    @KvoMethodAnnotation(name = "kvo_party_has_more", sourceClass = ChatPageModuleData.class)
    public final void updateLoadMore(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        boolean r3 = getChannelPageService().a().getPartyHasMore();
        this.b.h.r();
        this.b.h.K(r3);
    }
}
