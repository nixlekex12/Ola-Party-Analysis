package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.notify.NotifyPushToastInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.ymicro.api.interactivegamematch.AcceptInvitationReq;
import net.ihago.ymicro.api.interactivegamematch.CancelRandomMatchReq;
import net.ihago.ymicro.api.interactivegamematch.GetFriendsReq;
import net.ihago.ymicro.api.interactivegamematch.GetGiftConfReq;
import net.ihago.ymicro.api.interactivegamematch.GetMyRoomStateReq;
import net.ihago.ymicro.api.interactivegamematch.GetUserReadyInfoReq;
import net.ihago.ymicro.api.interactivegamematch.InviteFriendReq;
import net.ihago.ymicro.api.interactivegamematch.InviteNotify;
import net.ihago.ymicro.api.interactivegamematch.MatchNotify;
import net.ihago.ymicro.api.interactivegamematch.NotifyUri;
import net.ihago.ymicro.api.interactivegamematch.RandomMatchReq;
import net.ihago.ymicro.api.interactivegamematch.RejectInvitationReq;
import net.ihago.ymicro.api.interactivegamematch.UserInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class WorldFightingService implements com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b {

    @NotNull
    private final j a;

    @NotNull
    private final WorldFightingData b;

    @NotNull
    private final com.yy.hiyo.mvp.base.b<MatchNotify> c;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[NotifyUri.values().length];
            r0[NotifyUri.ENU_INVITE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    public static final class b extends com.yy.hiyo.mvp.base.b<MatchNotify> {
        b() {
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.ymicro.api.interactivegamematch";
        }

        @Override // com.yy.hiyo.mvp.base.b
        public /* bridge */ /* synthetic */ boolean i(MatchNotify r1) {
            return j(r1);
        }

        protected boolean j(@Nullable MatchNotify r1) {
            return true;
        }
    }

    public static final class c implements t {
        final /* synthetic */ WorldFightingService a;
        final /* synthetic */ InviteNotify b;
        final /* synthetic */ Function2<InviteNotify, GameInfo, Unit> c;

        /* JADX WARN: Multi-variable type inference failed */
        c(WorldFightingService r1, InviteNotify r2, Function2<? super InviteNotify, ? super GameInfo, Unit> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            m.d("WorldFightingService", "requestUserInfoFromServer onError code: " + r4 + " , msg: " + r3, new Object[0]);
            UtilsKt.k(this.a, this.b, 3);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            UserInfoKS r5 = (UserInfoKS) r.k0(r4, 0);
            if (r5 != null) goto L5;
            m.d("WorldFightingService", "request inviter user info failed.", new Object[0]);
            UtilsKt.k(this.a, this.b, 3);
            return;
        L5:
            WorldFightingService.d(this.a, r5, this.b, this.c);
        }
    }

    public WorldFightingService() {
        this.a = k.a(LazyThreadSafetyMode.NONE, WorldFightingService$rpcService$2.INSTANCE);
        this.b = new WorldFightingData();
        this.c = new b();
        com.yy.hiyo.proto.r.o().B(h());
        h().a(new f(this));
    }

    public static /* synthetic */ void b(WorldFightingService r0, MatchNotify r1) {
        r0.n(r1);
    }

    public static final /* synthetic */ void c(WorldFightingService r0, String r1, long r2, String r4, String r5) {
        r0.q(r1, r2, r4, r5);
    }

    public static final /* synthetic */ void d(WorldFightingService r0, UserInfoKS r1, InviteNotify r2, Function2 r3) {
        r0.s(r1, r2, r3);
    }

    private final String e() {
        String r0 = l.l();
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    private final net.ihago.ymicro.api.interactivegamematch.a i() {
        return (net.ihago.ymicro.api.interactivegamematch.a) this.a.getValue();
    }

    private final void l(final InviteNotify r11) {
        m.l("WorldFightingService", "onReceiveInvite invite: " + UtilsKt.g(r11), new Object[0]);
        final com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r0 != null) goto L8;
        boolean r1 = ((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).isPlaying();
        m.l("WorldFightingService", "i am not in the room but in the game: " + r1, new Object[0]);
        if (r1 == false) goto L7;
    L6:
        UtilsKt.k(this, r11, 3);
        return;
    L7:
        t(r11, new WorldFightingService$onReceiveInvite$1(this));
        return;
    L8:
        boolean r4 = r0.T2().W8();
        ChannelDetailInfo r5 = r0.x().a1();
        if (r5 == null) goto L15;
        ChannelInfo r6 = r5.baseInfo;
        if (r6 == null) goto L15;
        if (r6.ownerUid != com.yy.appbase.account.b.n()) goto L15;
        boolean r7 = true;
    L16:
        if (r7 == true) goto L18;
        if (r4 == true) goto L49;
        Function2<InviteNotify, GameInfo, Unit> r2 = new WorldFightingService$onReceiveInvite$8(this, r0);
    L58:
        t(r11, r2);
        return;
    L49:
        if (UtilsKt.m(this, r0) == false) goto L51;
    L56:
        r2 = new WorldFightingService$onReceiveInvite$7(this, r0);
        goto L58
    L51:
        if (UtilsKt.o(this, r0) == true) goto L56;
        if (UtilsKt.i(this, r0) == true) goto L56;
        m.l("WorldFightingService", "in other's room but game started.", new Object[0]);
        goto L6
    L18:
        if (UtilsKt.m(this, r0) == false) goto L21;
        r2 = new WorldFightingService$onReceiveInvite$2(this, r0);
        goto L58
    L21:
        if (UtilsKt.o(this, r0) == false) goto L32;
        if (r4 == false) goto L28;
        if (UtilsKt.h(this, r0) == false) goto L26;
        r2 = new WorldFightingService$onReceiveInvite$3(this, r0);
        goto L58
    L26:
        m.l("WorldFightingService", "in my room but do not have permission to start the game.", new Object[0]);
        goto L6
    L28:
        if (UtilsKt.l(this, r0) == false) goto L30;
        m.l("WorldFightingService", "in my room but there is one on the first seat.", new Object[0]);
        goto L6
    L30:
        r2 = new WorldFightingService$onReceiveInvite$4(this, r0);
        goto L58
    L32:
        if (UtilsKt.n(this, r0) == true) goto L34;
        m.l("WorldFightingService", "in my other plugin room.", new Object[0]);
        int r3 = 5;
    L46:
        UtilsKt.k(this, r11, r3);
        return;
    L34:
        if (UtilsKt.i(this, r0) == false) goto L36;
        m.l("WorldFightingService", "in my world fighting room but the game is started.", new Object[0]);
        r3 = 6;
        goto L46
    L36:
        if (r4 == false) goto L42;
        if (UtilsKt.h(this, r0) == false) goto L40;
        r2 = new WorldFightingService$onReceiveInvite$5(this, r11, r0);
        goto L58
    L40:
        m.l("WorldFightingService", "in my world fighting room but do not have permission to start the game.", new Object[0]);
        goto L6
    L42:
        if (UtilsKt.l(this, r0) == true) goto L6;
        r2 = new WorldFightingService$onReceiveInvite$6(this, r0);
    L15:
        r7 = false;
        goto L16
    }

    private final void n(MatchNotify r14) {
        List<Integer> r0 = r14.uris;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.uris");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L13;
        Integer r2 = (Integer) r1.next();
        Intrinsics.checkNotNullExpressionValue(r2, "uri");
        NotifyUri r3 = NotifyUri.fromValue(r2.intValue());
        if (r3 != null) goto L8;
        int r4 = -1;
    L10:
        if (r4 == 1) goto L11;
        StringBuilder r5 = new StringBuilder();
        r5.append("onReceiveMatchNotify 不处理 uri: ");
        r5.append(r14.uri);
        r5.append(", (");
        List<Integer> r6 = r14.uris;
        Intrinsics.checkNotNullExpressionValue(r6, "notify.uris");
        r5.append(r.r0(r6, ",", null, null, 0, null, null, 62, null));
        r5.append(")}");
        m.w("WorldFightingService", r5.toString(), new Object[0]);
        goto L4
    L11:
        InviteNotify r7 = r14.invite;
        Intrinsics.checkNotNullExpressionValue(r7, "notify.invite");
        l(r7);
        goto L4
    L8:
        r4 = a.a[r3.ordinal()];
        goto L10
    }

    private final void q(String r7, long r8, String r10, String r11) {
        NotifyPushToastInfo r9 = new NotifyPushToastInfo();
        r9.setPushType(4);
        r9.setImgUrl(r10);
        r9.setJumpType(1);
        r9.setPushContent(x0.k(R.string.tips_recommend_world_fighting_room));
        r9.setExt("cid", r7);
        r9.setExt("entryInfo", new EntryInfo(FirstEntType.SUB_WINDOW, null, null, 6, null));
        Message r12 = Message.obtain();
        r12.what = com.yy.framework.core.d.SHOW_MESSAGE_TOAST;
        r12.obj = r9;
        v.r().v(r12);
    }

    private final void s(UserInfoKS r12, final InviteNotify r13, final Function2<? super InviteNotify, ? super GameInfo, Unit> r14) {
        final GameInfo r0 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r13.gid);
        if (r0 != null) goto L5;
        return;
    L5:
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r1, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        Context r3 = g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.invite.f r2 = new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.invite.f(r3);
        String r4 = r1.avatar;
        if (r4 != null) goto L8;
        String r7 = "";
    L9:
        String r5 = r12.avatar;
        if (r5 != null) goto L12;
        String r8 = "";
    L13:
        String r9 = r12.nick;
        Intrinsics.checkNotNullExpressionValue(r9, "inviterInfo.nick");
        String r10 = r0.getGname();
        Intrinsics.checkNotNullExpressionValue(r10, "gameInfo.gname");
        r2.c0(new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.invite.a(r13, r7, r8, r9, r10), new WorldFightingService$showInvitePanel$1(r14, r13, r0), new WorldFightingService$showInvitePanel$2(this, r13), new WorldFightingService$showInvitePanel$3(this, r13));
        return;
    L12:
        r8 = r5;
        goto L13
    L8:
        r7 = r4;
        goto L9
    }

    private final void t(InviteNotify r5, Function2<? super InviteNotify, ? super GameInfo, Unit> r6) {
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        Long r1 = r5.inviter;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.inviter");
        r0.EB(r1.longValue(), new c(this, r5, r6));
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return f();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b
    public void Oe(long r3, @Nullable final Function2<? super Boolean, ? super String, Unit> r5) {
        InviteFriendReq r4 = new InviteFriendReq.Builder().cid(e()).invitee_uid(Long.valueOf(r3)).gid(f().getGid()).build();
        net.ihago.ymicro.api.interactivegamematch.a r6 = i();
        Intrinsics.checkNotNullExpressionValue(r4, HiAnalyticsConstant.Direction.REQUEST);
        r6.g(r4).d(e()).a().a(new WorldFightingService$requestInviteFriend$1(this, r5)).a(new WorldFightingService$requestInviteFriend$2(r5, this));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b
    public void VD(@NotNull String r3, @NotNull String r4, @Nullable final Function1<? super com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.a, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "gid");
        i().f(new GetUserReadyInfoReq(r4)).d(r3).a().a(new WorldFightingService$requestPlayInfo$1(this, r5)).a(WorldFightingService$requestPlayInfo$2.INSTANCE);
    }

    @NotNull
    public WorldFightingData f() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b
    public /* bridge */ /* synthetic */ com.yy.hiyo.mvp.base.j gL() {
        return h();
    }

    @NotNull
    public com.yy.hiyo.mvp.base.b<MatchNotify> h() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b
    public void im(@NotNull String r3, @Nullable final Function1<? super List<Triple<Long, Integer, Boolean>>, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        GetGiftConfReq r5 = new GetGiftConfReq.Builder().gid(r3).build();
        net.ihago.ymicro.api.interactivegamematch.a r0 = i();
        Intrinsics.checkNotNullExpressionValue(r5, HiAnalyticsConstant.Direction.REQUEST);
        r0.d(r5).d(e()).a().a(new WorldFightingService$requestGiftConfig$1(r4)).a(new WorldFightingService$requestGiftConfig$2(r4));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b
    public void k7(@Nullable final Function2<? super Boolean, ? super Integer, Unit> r5) {
        i().h(new RandomMatchReq(f().getGid(), e())).d(e()).a().a(new WorldFightingService$requestRandomMatch$1(this, r5)).a(new WorldFightingService$requestRandomMatch$2(this, r5));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b
    public void nw(@NotNull final Function1<? super List<UserInfo>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        i().c(new GetFriendsReq()).d(e()).a().a(new WorldFightingService$requestFriendList$1(r3)).a(WorldFightingService$requestFriendList$2.INSTANCE);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b
    public void oL(long r4, @NotNull String r6, @NotNull String r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "inviteId");
        Intrinsics.checkNotNullParameter(r7, "gid");
        m.l("WorldFightingService", "rejectInvite inviter: " + r4 + ", inviteId: " + r6 + ", gid: " + r7 + ", rejectCode: " + r8, new Object[0]);
        i().i(new RejectInvitationReq(Long.valueOf(r4), r6, r7, Integer.valueOf(r8))).d(e()).a().a(new WorldFightingService$requestRejectInvite$1(this)).a(WorldFightingService$requestRejectInvite$2.INSTANCE);
    }

    public void p(@NotNull final Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        i().e(new GetMyRoomStateReq()).d(e()).a().a(new WorldFightingService$requestMyRoomState$1(r3)).a(new WorldFightingService$requestMyRoomState$2(r3));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b
    public void vl(@Nullable final Function1<? super Integer, Unit> r5) {
        i().b(new CancelRandomMatchReq(f().getGid(), e())).d(e()).a().a(new WorldFightingService$requestCancelMatch$1(this, r5)).a(new WorldFightingService$requestCancelMatch$2(r5));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b
    public void wF(long r4, @NotNull String r6, @NotNull String r7, @NotNull String r8, @Nullable final Function1<? super Boolean, Unit> r9) {
        Intrinsics.checkNotNullParameter(r6, "inviteId");
        Intrinsics.checkNotNullParameter(r7, "gid");
        Intrinsics.checkNotNullParameter(r8, "cid");
        m.l("WorldFightingService", "requestAcceptInvite inviter: " + r4 + ", inviteId: " + r6 + ", gid: " + r7 + ", cid: " + r8, new Object[0]);
        i().a(new AcceptInvitationReq(Long.valueOf(r4), r6, r7, r8)).d(e()).a().a(new WorldFightingService$requestAcceptInvite$1(this, r9)).a(new WorldFightingService$requestAcceptInvite$2(r9, this));
    }
}
