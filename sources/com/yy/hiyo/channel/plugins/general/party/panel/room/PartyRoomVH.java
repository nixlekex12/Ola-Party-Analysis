package com.yy.hiyo.channel.plugins.general.party.panel.room;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.TextSwitcher;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.f1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.im.session.base.data.RoomKtvInfo;
import com.yy.hiyo.im.session.base.view.PartySource;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.PartyStatus;
import net.ihago.channel.srv.share.ShareStatus;
import net.ihago.channel.srv.share.Status;
import net.ihago.room.srv.teamupmatch.ConveneInfo;
import net.ihago.room.srv.teamupmatch.GameInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PartyRoomVH extends BaseItemBinder.ViewHolder<f1> {

    @NotNull
    public static final a B = null;

    @NotNull
    private final Runnable A;

    @NotNull
    private final com.yy.hiyo.channel.plugins.general.databinding.b b;

    @NotNull
    private final String c;

    @NotNull
    private final RoundImageView d;

    @NotNull
    private final RoundImageView f;

    @NotNull
    private final YYImageView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final TextSwitcher i;

    @NotNull
    private final YYTextView j;

    @NotNull
    private final YYImageView k;

    @NotNull
    private final YYTextView l;

    @NotNull
    private final YYImageView m;

    @NotNull
    private final View n;

    @NotNull
    private final YYTextView o;

    @NotNull
    private final YYLinearLayout p;

    @NotNull
    private final YYTextView q;

    @NotNull
    private final YYTextView r;

    @NotNull
    private List<String> s;
    private boolean t;

    @NotNull
    private final kotlin.j u;

    @NotNull
    private final com.yy.base.event.kvo.helper.a v;

    @Nullable
    private LiveData<Map<Long, UserOnlineDBBean>> w;
    private boolean x;

    @NotNull
    private final PartySource y;

    @NotNull
    private final u<Map<Long, UserOnlineDBBean>> z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<List<? extends String>> {
        final /* synthetic */ PartyRoomVH a;

        b(PartyRoomVH r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends String> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            PartyRoomVH.D(this.a);
        }

        public void a(@Nullable List<String> r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            if (ViewExtensionsKt.g(this.a.itemView) == false) goto L6;
            return;
        L6:
            if (r8 == null) goto L16;
            Iterator<T> r10 = r8.iterator();
            String r0 = "";
        L9:
            if (r10.hasNext() == false) goto L15;
            String r1 = (String) r10.next();
            if (TextUtils.isEmpty(r1) == false) goto L13;
            String r2 = "";
        L14:
            r0 = r0 + (r2 + r1);
            goto L9
        L13:
            r2 = "/";
            goto L14
        L15:
            String r3 = r0;
        L18:
            if (TextUtils.isEmpty(r3) == false) goto L20;
        L25:
            PartyRoomVH.D(this.a);
            return;
        L20:
            if (r3.charAt(0) != '/') goto L23;
            r3 = kotlin.text.h.L(r3, "/", "", false, 4, null);
        L23:
            if (TextUtils.isEmpty(r3) == true) goto L25;
            List r11 = PartyRoomVH.A(this.a);
            String r12 = x0.l(R.string.tip_team_up_convene_party_list, new Object[]{r3});
            Intrinsics.checkNotNullExpressionValue(r12, "getString(\n             …                        )");
            r11.add(r12);
            goto L25
        L16:
            r3 = "";
            goto L18
        }
    }

    public static final class c implements com.yy.appbase.service.callback.t {
        final /* synthetic */ PartyRoomVH a;
        final /* synthetic */ UserInfoKS b;

        c(PartyRoomVH r1, UserInfoKS r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            PartyRoomVH.C(this.a, this.b);
            PartyRoomVH.B(this.a);
        }
    }

    static {
        B = new a(null);
    }

    public PartyRoomVH(@NotNull com.yy.hiyo.channel.plugins.general.databinding.b r3, @NotNull String r4, @NotNull final Function1<? super f1, Unit> r5, @NotNull final Function1<? super f1, Unit> r6) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r5, "onClickListener");
        Intrinsics.checkNotNullParameter(r6, "onLongClickListener");
        super(r3.b());
        this.b = r3;
        this.c = r4;
        RoundImageView r7 = r3.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.partyAvatar");
        this.d = r7;
        RoundImageView r8 = r3.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.partyAvatarShade");
        this.f = r8;
        YYImageView r9 = r3.l;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.partyIcon");
        this.g = r9;
        YYTextView r10 = r3.p;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.partyNameTv");
        this.h = r10;
        TextSwitcher r11 = r3.j;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.partyContentTip");
        this.i = r11;
        YYTextView r12 = r3.b;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.onLineNumTv");
        this.j = r12;
        YYImageView r0 = r3.u;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.partyStickyOnTop");
        this.k = r0;
        YYTextView r1 = r3.m;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.partyLabel");
        this.l = r1;
        YYImageView r2 = r3.o;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.partyLabelIcon");
        this.m = r2;
        View r13 = r3.n;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.partyLabelBg");
        this.n = r13;
        YYTextView r14 = r3.r;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.partyStatusTv");
        this.o = r14;
        YYLinearLayout r15 = r3.q;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.partyStatusLayout");
        this.p = r15;
        YYTextView r16 = r3.s;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.partyStatusTvPrefix");
        this.q = r16;
        YYTextView r17 = r3.t;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.partyStatusTvSuffix");
        this.r = r17;
        this.s = new ArrayList();
        this.u = kotlin.k.b(PartyRoomVH$chatPageService$2.INSTANCE);
        this.v = new com.yy.base.event.kvo.helper.a(this);
        this.y = PartySource.CHANNEL;
        this.itemView.setOnClickListener(new p(this, r5));
        this.itemView.setOnLongClickListener(new q(this, r6));
        com.yy.weight.extensions.k.H(r12);
        H();
        this.z = new r(this);
        this.A = new s(this);
    }

    public static final /* synthetic */ List A(PartyRoomVH r0) {
        return r0.s;
    }

    public static final /* synthetic */ void B(PartyRoomVH r0) {
        r0.K();
    }

    public static final /* synthetic */ void C(PartyRoomVH r0, UserInfoKS r1) {
        r0.O(r1);
    }

    public static final /* synthetic */ void D(PartyRoomVH r0) {
        r0.P();
    }

    private final void E() {
        f1 r0 = getData();
        if (r0 == null) goto L25;
        ChannelInfo r1 = r0.a();
        if (r1 == null) goto L7;
        String r2 = r1.getChannelId();
    L8:
        if (r2 == null) goto L26;
        this.s.clear();
        com.yy.hiyo.im.session.base.service.a r3 = G();
        String r4 = r0.a().getChannelId();
        Intrinsics.checkNotNullExpressionValue(r4, "this.channelInfo.channelId");
        if (TextUtils.isEmpty(r3.fl(r4).getKtvInfo().getCurrentSongName()) == true) goto L13;
        List<String> r5 = this.s;
        StringBuilder r6 = new StringBuilder();
        r6.append("[♫]");
        com.yy.hiyo.im.session.base.service.a r7 = G();
        String r8 = r0.a().getChannelId();
        Intrinsics.checkNotNullExpressionValue(r8, "this.channelInfo.channelId");
        r6.append(r7.fl(r8).getKtvInfo().getCurrentSongName());
        r5.add(r6.toString());
    L13:
        if (G().a().getRoomHistoryList().contains(r0.a().getChannelId()) == false) goto L15;
        List<String> r9 = this.s;
        String r10 = x0.k(R.string.im_channel_party_item_history_content);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.im_ch…rty_item_history_content)");
        r9.add(r10);
    L15:
        g0 r11 = (g0) ServiceManagerProxy.c().U(g0.class);
        List<Long> r12 = getData().i();
        if (r12 == null) goto L27;
        LiveData<Map<Long, UserOnlineDBBean>> r13 = this.w;
        if (r13 == null) goto L20;
        r13.o(this.z);
    L20:
        LiveData<Map<Long, UserOnlineDBBean>> r14 = r11.r5(r12, true);
        this.w = r14;
        if (r14 == null) goto L23;
        r14.k(this.z);
    L23:
        com.yy.base.logger.m.l("PartyItemHolderB", "observeForever", new Object[0]);
        return;
    L27:
        return;
    L26:
        return;
    L7:
        r2 = null;
        goto L8
    }

    private final void F() {
        if (getData().e().mode != 400) goto L10;
        ConveneInfo r0 = getData().b();
        if (r0 == null) goto L7;
        GameInfo r1 = r0.info;
    L8:
        if (r1 == null) goto L10;
        m1 r2 = (m1) ServiceManagerProxy.getService(m1.class);
        ConveneInfo r3 = getData().b();
        Intrinsics.e(r3);
        GameInfo r4 = r3.info;
        Intrinsics.checkNotNullExpressionValue(r4, "data.gangupInfo!!.info");
        r2.nI(r4, new b(this));
        return;
    L7:
        r1 = null;
    L10:
        P();
    }

    private final com.yy.hiyo.im.session.base.service.a G() {
        return (com.yy.hiyo.im.session.base.service.a) this.u.getValue();
    }

    private final void H() {
        TextSwitcher r0 = this.i;
        if (r0 == null) goto L6;
        r0.setFactory(new t(this));
        return;
    }

    private static final View I(PartyRoomVH r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        YYTextView r0 = new YYTextView(r2.itemView.getContext());
        r0.setTextColor(x0.b(R.color.common_color_9));
        r0.setTextSize(2, 10.0f);
        r0.setMaxWidth(w0.d(110.0f));
        r0.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        r0.setSingleLine(true);
        return r0;
    }

    private final void J() {
        TextSwitcher r0 = this.i;
        if (r0 == null) goto L6;
        r0.setInAnimation(null);
    L6:
        TextSwitcher r1 = this.i;
        if (r1 == null) goto L11;
        r1.setOutAnimation(null);
    L11:
        if (ViewExtensionsKt.g(this.i) == true) goto L15;
        TextSwitcher r2 = this.i;
        if (r2 == null) goto L15;
        r2.setText("");
    L15:
        this.t = false;
    }

    private final void K() {
        this.s.clear();
        G().Di();
        f1 r0 = getData();
        if (r0 == null) goto L7;
        ChannelInfo r1 = r0.a();
        if (r1 == null) goto L7;
        String r2 = r1.getChannelId();
    L9:
        if (TextUtils.isEmpty(r2) == true) goto L19;
        f1 r3 = getData();
        boolean r4 = false;
        if (r3 == null) goto L17;
        ChannelPluginData r5 = r3.e();
        if (r5 == null) goto L17;
        if (r5.mode != 11) goto L17;
        r4 = true;
    L17:
        if (r4 == false) goto L19;
        com.yy.hiyo.im.session.base.service.a r6 = G();
        String r7 = getData().a().getChannelId();
        Intrinsics.checkNotNullExpressionValue(r7, "data.channelInfo.channelId");
        RoomKtvInfo r8 = r6.fl(r7);
        this.v.d(r8);
        G().OM(r8);
        return;
    L19:
        E();
        return;
    L7:
        r2 = null;
        goto L9
    }

    private final void L() {
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        Boolean r2 = null;
        if (r1 == null) goto L11;
        com.yy.hiyo.channel.base.service.j r3 = r1.tm(getData().a().getChannelId());
        if (r3 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r4 = r3.R2();
        if (r4 == null) goto L11;
        ChannelPluginData r5 = r4.yf();
        if (r5 == null) goto L11;
        String r7 = r5.getPluginId();
    L12:
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L23;
        com.yy.hiyo.channel.base.service.j r6 = r0.tm(getData().a().getChannelId());
        if (r6 == null) goto L23;
        y r8 = r6.x();
        if (r8 == null) goto L23;
        ChannelDetailInfo r9 = r8.a1();
        if (r9 == null) goto L23;
        ChannelInfo r10 = r9.baseInfo;
        if (r10 == null) goto L23;
        r2 = Boolean.valueOf(r10.isFamily());
    L23:
        com.yy.hiyo.channel.plugins.general.party.panel.room.a.a.j(this.y, this.c, getData().a().getChannelId(), r7, getData().j(), getLayoutPosition() + 1, this.x, com.yy.appbase.extension.a.a(r2));
        return;
    L11:
        r7 = null;
        goto L12
    }

    private static final void M(PartyRoomVH r5, Map r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r6 == null) goto L46;
        ArrayList r0 = new ArrayList();
        Iterator r7 = r6.entrySet().iterator();
    L6:
        if (r7.hasNext() == false) goto L17;
        Map.Entry r1 = (Map.Entry) r7.next();
        if (((UserOnlineDBBean) r1.getValue()).isOnline() == false) goto L6;
        String r2 = ((UserOnlineDBBean) r1.getValue()).getChannelId();
        ChannelInfo r3 = r5.getData().a();
        if (r3 == null) goto L12;
        String r4 = r3.getChannelId();
    L14:
        if (Intrinsics.c(r2, r4) == false) goto L6;
        r0.add(r1.getKey());
        goto L6
    L12:
        r4 = null;
        goto L14
    L17:
        if (r0.size() > 0) goto L19;
        return;
    L19:
        ArrayList r8 = new ArrayList(kotlin.collections.r.w(r0, 10));
        Iterator r9 = r0.iterator();
    L21:
        if (r9.hasNext() == false) goto L23;
        r8.add(((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(((Number) r9.next()).longValue()));
        goto L21
    L23:
        Iterator r10 = r8.iterator();
    L25:
        if (r10.hasNext() == false) goto L29;
        RelationInfo r11 = (RelationInfo) r10.next();
        if (r11.isFollow() == false) goto L25;
        long r12 = r11.getUid();
    L31:
        if (r12 == (-1)) goto L33;
        UserInfoKS r13 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r12);
        Intrinsics.checkNotNullExpressionValue(r13, "getService(IUserInfoServ…  .getUserInfo(followUid)");
        List<String> r14 = r5.s;
        String r15 = x0.l(R.string.im_channel_party_follow_in_room, new Object[]{r13.nick});
        Intrinsics.checkNotNullExpressionValue(r15, "getString(\n             …ick\n                    )");
        r14.add(r15);
    L33:
        r5.F();
        return;
    L29:
        r12 = -1;
        goto L31
    }

    private final void O(UserInfoKS r5) {
        com.yy.base.imageloader.g.C(this.d, r5.avatar, 50, 50);
        if (ViewExtensionsKt.g(this.i) == true) goto L8;
        TextSwitcher r0 = this.i;
        if (r0 == null) goto L9;
        r0.setText(x0.l(R.string.im_channel_party_owner, new Object[]{r5.nick}));
        return;
    L9:
        return;
    }

    private final void P() {
        if (this.t == false) goto L5;
        return;
    L5:
        this.t = true;
        TextSwitcher r1 = this.i;
        if (r1 == null) goto L9;
        r1.setInAnimation(AnimationUtils.loadAnimation(this.itemView.getContext(), R.anim.im_channel_party_content_in_animation));
    L9:
        TextSwitcher r2 = this.i;
        if (r2 == null) goto L14;
        r2.setOutAnimation(AnimationUtils.loadAnimation(this.itemView.getContext(), R.anim.im_channel_party_content_out_animation));
    L14:
        if ((true ^ this.s.isEmpty()) == false) goto L17;
        com.yy.base.taskexecutor.u.Z(this.A);
        com.yy.base.taskexecutor.u.X(this.A, 2000);
        return;
    }

    private static final void Q(PartyRoomVH r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if ((!r2.s.isEmpty()) == false) goto L10;
        List<String> r0 = r2.s;
        String r1 = r0.get(kotlin.collections.r.o(r0));
        if (ViewExtensionsKt.g(r2.i) == true) goto L11;
        TextSwitcher r3 = r2.i;
        if (r3 == null) goto L12;
        r3.setText(r1);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void R(long r8) {
        f1 r1 = getData();
        if (r1 == null) goto L5;
        long r4 = r1.d();
    L7:
        if (r4 > 0) goto L14;
        com.yy.base.imageloader.g.P(this.d, R.drawable.icon_default_room_avatar);
        if (ViewExtensionsKt.g(this.i) == true) goto L19;
        TextSwitcher r9 = this.i;
        if (r9 == null) goto L20;
        r9.setText(x0.k(R.string.tip_empty_room_wait_show));
        return;
    L20:
        return;
    L19:
        return;
    L14:
        final UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r8);
        Intrinsics.checkNotNullExpressionValue(r2, "getService(IUserInfoServ…    .getUserInfo(roomUid)");
        if (r2.ver <= 0) goto L17;
        com.yy.base.taskexecutor.u.W(new o(this, r2));
        return;
    L17:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r8, new c(this, r2));
        return;
    L5:
        r4 = 0;
        goto L7
    }

    private static final void S(PartyRoomVH r1, UserInfoKS r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$userInfoKS");
        r1.O(r2);
        r1.K();
    }

    private final void T(int r3) {
        if (r3 != 21) goto L5;
        int r4 = R.drawable.bg_ab40f5_613dfb_cp;
        int r0 = R.drawable.icon_plugin_cp;
    L19:
        com.yy.base.imageloader.g.P(this.f, r4);
        com.yy.base.imageloader.g.P(this.g, r0);
        return;
    L5:
        if (r3 != 200) goto L7;
    L17:
        r4 = R.drawable.bg_ffd76b_ff9c49_game_b;
        r0 = R.drawable.icon_party_type_game;
        goto L19
    L7:
        if (r3 == 300) goto L17;
        if (r3 == 400) goto L17;
        switch(r3) {
            case 11: goto L16;
            case 12: goto L16;
            case 13: goto L15;
            case 14: goto L14;
            case 15: goto L13;
            default: goto L11;
        };
    L11:
        switch(r3) {
            case 100: goto L17;
            case 101: goto L17;
            case 102: goto L17;
            case 103: goto L17;
            case 104: goto L17;
            default: goto L12;
        };
    L12:
        r4 = R.drawable.bg_53f5a9_58eae2_chat_b;
        r0 = R.drawable.icon_party_type_chat;
        goto L19
    L13:
        r4 = R.drawable.bg_bb86ff_f19aff_multivideo_b;
        r0 = R.drawable.icon_party_type_multivideo;
        goto L19
    L14:
        r4 = R.drawable.bg_59c2ff_6754ff_video_b;
        r0 = R.drawable.icon_party_type_video;
        goto L19
    L15:
        r4 = R.drawable.bg_fc7993_ff85c3_pickme_b;
        r0 = R.drawable.icon_party_type_pick;
        goto L19
    L16:
        r4 = R.drawable.bg_b388dfff_b36e99ff_ktv_b;
        r0 = R.drawable.icon_party_type_ktv;
        goto L19
    }

    public static /* synthetic */ void s(PartyRoomVH r0, Map r1) {
        M(r0, r1);
    }

    public static /* synthetic */ View t(PartyRoomVH r0) {
        return I(r0);
    }

    public static /* synthetic */ void u(PartyRoomVH r0, Function1 r1, View r2) {
        y(r0, r1, r2);
    }

    @KvoMethodAnnotation(name = "kvo_room_ktv_info", sourceClass = RoomKtvInfo.class, thread = 1)
    private final void updateRank(com.yy.base.event.kvo.b r1) {
        if (G().a().getHasRequestMark() == false) goto L6;
        E();
        return;
    }

    public static /* synthetic */ void v(PartyRoomVH r0) {
        Q(r0);
    }

    public static /* synthetic */ boolean w(PartyRoomVH r0, Function1 r1, View r2) {
        return z(r0, r1, r2);
    }

    public static /* synthetic */ void x(PartyRoomVH r0, UserInfoKS r1) {
        S(r0, r1);
    }

    private static final void y(PartyRoomVH r0, Function1 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$onClickListener");
        f1 r3 = r0.getData();
        if (r3 != null) goto L5;
        return;
    L5:
        r1.invoke(r3);
        r0.L();
    }

    private static final boolean z(PartyRoomVH r0, Function1 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$onLongClickListener");
        f1 r3 = r0.getData();
        if (r3 != null) goto L6;
        return false;
    L6:
        r1.invoke(r3);
        return true;
    }

    public void N(@NotNull f1 r21) {
        Intrinsics.checkNotNullParameter(r21, RemoteMessageConst.DATA);
        super.setData(r21);
        J();
        if (r21.a().showUid == 0) goto L5;
        long r4 = r21.a().showUid;
    L6:
        R(r4);
        T(r21.e().mode);
        this.h.setText(r21.a().name);
        this.j.setText(String.valueOf(r21.d()));
        YYImageView r2 = this.k;
        if (r21.j() == false) goto L9;
        int r5 = 0;
    L10:
        r2.setVisibility(r5);
        this.x = false;
        com.yy.base.env.l.c r3 = com.yy.base.env.l.p();
        Boolean r6 = null;
        if (r3 == null) goto L13;
        String r7 = r3.u();
    L15:
        if (Intrinsics.c(r7, r21.a().getChannelId()) == true) goto L27;
        com.yy.base.env.l.c r8 = com.yy.base.env.l.o();
        if (r8 == null) goto L19;
        String r9 = r8.u();
    L21:
        if (Intrinsics.c(r9, r21.a().getChannelId()) == true) goto L27;
        if (r21.f() != 10) goto L26;
        this.l.setText(x0.k(R.string.tip_label_channel_party_master_role));
        this.m.setVisibility(8);
        this.l.setVisibility(0);
        this.n.setVisibility(0);
        this.x = true;
    L32:
        ShareStatus r10 = r21.g();
        if (r10 == null) goto L35;
        Integer r11 = r10.status;
    L36:
        if (r11 != null) goto L38;
        int r12 = Status.S_NONE.getValue();
    L40:
        if (r12 != Status.S_PAUSE.getValue()) goto L42;
    L45:
        boolean r18 = true;
    L46:
        if (r18 == false) goto L49;
        this.o.setText(x0.k(R.string.tip_label_screen_living));
        this.o.setCompoundDrawablesRelativeWithIntrinsicBounds(x0.e(R.drawable.icon_party_item_recording_prefix), null, null, null);
        String r13 = "#00C96A";
    L48:
        int r14 = com.yy.base.utils.i.e(r13);
        this.q.setTextColor(r14);
        this.r.setTextColor(r14);
        this.o.setTextColor(r14);
        com.yy.weight.extensions.k.Y(this.p);
    L61:
        com.yy.hiyo.channel.base.l r15 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r15 == null) goto L70;
        com.yy.hiyo.channel.base.service.j r16 = r15.tm(r21.a().getChannelId());
        if (r16 == null) goto L70;
        com.yy.hiyo.channel.base.service.plugin.a r17 = r16.R2();
        if (r17 == null) goto L70;
        ChannelPluginData r19 = r17.yf();
        if (r19 == null) goto L70;
        String r110 = r19.getPluginId();
    L71:
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L82;
        com.yy.hiyo.channel.base.service.j r20 = r1.tm(r21.a().getChannelId());
        if (r20 == null) goto L82;
        y r22 = r20.x();
        if (r22 == null) goto L82;
        ChannelDetailInfo r23 = r22.a1();
        if (r23 == null) goto L82;
        ChannelInfo r24 = r23.baseInfo;
        if (r24 == null) goto L82;
        r6 = Boolean.valueOf(r24.isFamily());
    L82:
        com.yy.hiyo.channel.plugins.general.party.panel.room.a.a.k(this.y, this.c, r21.a().getChannelId(), r110, r21.j(), getLayoutPosition() + 1, this.x, r18, com.yy.appbase.extension.a.a(r6));
        return;
    L70:
        r110 = null;
        goto L71
    L49:
        r13 = "#FFC102";
        if (r21.d() <= 0) goto L56;
        if (r21.c() != PartyStatus.PS_TEAM.getValue()) goto L56;
        YYTextView r25 = this.o;
        int r26 = R.string.tip_label_channel_party_in_team;
    L54:
        r25.setText(x0.k(r26));
        this.o.setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, null, null);
    L56:
        if (r21.d() > 0) goto L58;
    L60:
        com.yy.weight.extensions.k.E(this.p);
        goto L61
    L58:
        if (r21.c() != PartyStatus.PS_TEAM_UP.getValue()) goto L60;
        r25 = this.o;
        r26 = R.string.tip_label_channel_party_in_game;
        goto L54
    L42:
        if (r12 == Status.S_SHARING.getValue()) goto L45;
        r18 = false;
        goto L46
    L38:
        Intrinsics.checkNotNullExpressionValue(r11, "shareStatus?.status ?: n…share.Status.S_NONE.value");
        r12 = r11.intValue();
        goto L40
    L35:
        r11 = null;
        goto L36
    L26:
        this.m.setVisibility(8);
        this.l.setVisibility(8);
        this.n.setVisibility(8);
        goto L32
    L19:
        r9 = null;
    L27:
        this.l.setText(x0.k(R.string.tip_label_channel_party_cur_room));
        this.m.setImageResource(R.drawable.icon_location_channel_party_list);
        ViewGroup.LayoutParams r27 = this.m.getLayoutParams();
        if (r27 == null) goto L31;
        r27.width = w0.d(11);
    L31:
        this.m.setVisibility(0);
        this.l.setVisibility(0);
        this.n.setVisibility(0);
        goto L32
    L13:
        r7 = null;
        goto L15
    L9:
        r5 = 8;
        goto L10
    L5:
        r4 = r21.a().ownerUid;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        LiveData<Map<Long, UserOnlineDBBean>> r0 = this.w;
        if (r0 == null) goto L6;
        r0.o(this.z);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(f1 r1) {
        N(r1);
    }
}
