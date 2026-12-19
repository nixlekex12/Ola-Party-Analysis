package com.yy.hiyo.im.session.ui.window.chattab;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.UiThread;
import androidx.lifecycle.LiveData;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.VoiceRoomHistoryDbBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.im.SessionUnread;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.y0;
import com.yy.framework.core.t;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.f1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.s0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.im.q;
import com.yy.hiyo.im.session.ImModuleData;
import com.yy.hiyo.im.session.base.data.BaseTab;
import com.yy.hiyo.im.session.base.data.ChatPageModuleData;
import com.yy.hiyo.im.session.base.data.KtvInfo;
import com.yy.hiyo.im.session.base.data.PartyResResultBean;
import com.yy.hiyo.im.session.base.data.RedPoint;
import com.yy.hiyo.im.session.base.data.RoomKtvInfo;
import com.yy.hiyo.im.session.base.data.WhiteBlackBean;
import com.yy.hiyo.im.session.base.view.PartySource;
import com.yy.hiyo.im.session.ui.window.chattab.page.channel.ImChannelPartyViewB;
import com.yy.hiyo.im.session.ui.window.chattab.tab.ChannelTab;
import com.yy.hiyo.im.session.ui.window.chattab.tab.ChatTab;
import com.yy.hiyo.im.session.ui.window.chattab.tab.DiscoverTab;
import com.yy.hiyo.im.session.ui.window.chattab.tab.RoomTab;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.relation.base.friend.NewFansAndFriend;
import common.Page;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.GetPartyInfosReq;
import net.ihago.channel.srv.edge.GetPartyInfosRes;
import net.ihago.channel.srv.edge.PartyInfo;
import net.ihago.channel.srv.mgr.CheckChannelBlackWhiteListReq;
import net.ihago.channel.srv.mgr.CheckChannelBlackWhiteListRes;
import net.ihago.channel.srv.mgr.PartyInfoChannel;
import net.ihago.channel.srv.share.ShareStatus;
import net.ihago.ktv.api.biz.BatchGetRoomSongReq;
import net.ihago.ktv.api.biz.BatchGetRoomSongRes;
import net.ihago.ktv.api.biz.KaraokeSongInfo;
import net.ihago.room.srv.teamupmatch.ConveneInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ChatPageService implements com.yy.hiyo.im.session.base.service.a, com.yy.hiyo.channel.base.l.c, d1.m, t {

    @NotNull
    public static final a o = null;

    @NotNull
    private String a;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private o c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @NotNull
    private final ChatTab g;

    @NotNull
    private final DiscoverTab h;

    @NotNull
    private final RoomTab i;

    @Nullable
    private NewFansAndFriend j;
    private boolean k;
    private boolean l;
    private int m;
    private boolean n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.proto.callback.d<GetPartyInfosRes> {
        final /* synthetic */ ChatPageService d;
        final /* synthetic */ long f;
        final /* synthetic */ String g;
        final /* synthetic */ boolean h;
        final /* synthetic */ Ref$ObjectRef<PartyResResultBean> i;

        b(ChatPageService r1, long r2, String r4, boolean r5, Ref$ObjectRef<PartyResResultBean> r6) {
            this.d = r1;
            this.f = r2;
            this.g = r4;
            this.h = r5;
            this.i = r6;
        }

        public static /* synthetic */ void m(ChatPageService r0) {
            p(r0);
        }

        public static /* synthetic */ void n(ChatPageService r0) {
            q(r0);
        }

        private static final void p(ChatPageService r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            ChatPageService.n(r1).getChannelPartyList().clear();
        }

        private static final void q(ChatPageService r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            ChatPageService.n(r1).getChannelPartyList().clear();
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r5, @Nullable String r6, int r7) {
            m.d("ChatPageService", "getPartyList netError cid:%s, code:%d, reason:%s!", new Object[]{this.g, Integer.valueOf(r7), r6});
            PartyResResultBean r8 = this.i.element;
            if (r8 == null) goto L6;
            r8.setResult(true);
        L6:
            ChatPageService.n(this.d).setHasRequestPartyListMark(true);
            ChatPageService.n(this.d).setUpdateMoreValue(new Object());
            if (this.h == true) goto L9;
            final ChatPageService r9 = this.d;
            u.W(new com.yy.hiyo.im.session.ui.window.chattab.g(r9));
        L9:
            com.yy.yylite.commonbase.hiido.i.I("channel/getPartyInfos", SystemClock.elapsedRealtime() - this.f, String.valueOf(r7));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r6) {
            m.d("ChatPageService", "getPartyList Timeout cid:%s", new Object[]{this.g});
            PartyResResultBean r0 = this.i.element;
            if (r0 == null) goto L6;
            r0.setResult(true);
        L6:
            ChatPageService.n(this.d).setHasRequestPartyListMark(true);
            ChatPageService.n(this.d).setUpdateMoreValue(new Object());
            if (this.h == true) goto L9;
            final ChatPageService r7 = this.d;
            u.W(new com.yy.hiyo.im.session.ui.window.chattab.h(r7));
        L9:
            com.yy.yylite.commonbase.hiido.i.I("channel/getPartyInfos", SystemClock.elapsedRealtime() - this.f, "99");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 0;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetPartyInfosRes r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        @UiThread
        public void o(@NotNull GetPartyInfosRes r22, long r23, @Nullable String r25) {
            Intrinsics.checkNotNullParameter(r22, CrashHianalyticsData.MESSAGE);
            ChatPageService.n(this.d).setHasRequestPartyListMark(true);
            ChatPageService.n(this.d).setPartyLoadingMore(false);
            if (r.u(r23) == false) goto L26;
            com.yy.yylite.commonbase.hiido.i.I("channel/getPartyInfos", SystemClock.elapsedRealtime() - this.f, "0");
            ChatPageModuleData r2 = ChatPageService.n(this.d);
            Long r5 = r22.page.offset;
            Intrinsics.checkNotNullExpressionValue(r5, "message.page.offset");
            r2.setPartyCurrOffset(r5.longValue());
            ChatPageModuleData r3 = ChatPageService.n(this.d);
            Long r6 = r22.page.snap;
            Intrinsics.checkNotNullExpressionValue(r6, "message.page.snap");
            r3.setPartyCurrSnap(r6.longValue());
            ChatPageModuleData r4 = ChatPageService.n(this.d);
            Long r7 = r22.page.limit;
            Intrinsics.checkNotNullExpressionValue(r7, "message.page.limit");
            r4.setPartyCurrLimit(r7.longValue());
            ChatPageModuleData r8 = ChatPageService.n(this.d);
            Long r9 = r22.page.offset;
            Intrinsics.checkNotNullExpressionValue(r9, "message.page.offset");
            long r10 = r9.longValue();
            Long r11 = r22.page.total;
            Intrinsics.checkNotNullExpressionValue(r11, "message.page.total");
            if (r10 >= r11.longValue()) goto L7;
            boolean r12 = true;
        L8:
            r8.setPartyHasMore(r12);
            ChatPageService.n(this.d).setUpdateMoreValue(new Object());
            ChatPageModuleData r13 = ChatPageService.n(this.d);
            Boolean r14 = r22.party_count_limit;
            Intrinsics.checkNotNullExpressionValue(r14, "message.party_count_limit");
            r13.setChannelPartyListLimit(r14.booleanValue());
            ArrayList r15 = new ArrayList();
            Iterator<PartyInfo> r1 = r22.infos.iterator();
        L10:
            if (r1.hasNext() == false) goto L12;
            PartyInfo r16 = r1.next();
            PartyInfoChannel r17 = r16.channel;
            ChannelInfo r18 = com.yy.hiyo.channel.base.a.m(r17.cinfo);
            Long r19 = r17.room_show_uid;
            Intrinsics.checkNotNullExpressionValue(r19, "partyInfo.room_show_uid");
            r18.showUid = r19.longValue();
            ChannelPluginData r110 = com.yy.hiyo.channel.base.a.f(r17.plugin_info, "", "");
            Integer r20 = r17.onlines;
            List<Long> r111 = r17.show_uids;
            Intrinsics.checkNotNullExpressionValue(r18, "channelInfo");
            Intrinsics.checkNotNullExpressionValue(r110, "pluginInfo");
            long r112 = r20.intValue();
            Intrinsics.checkNotNullExpressionValue(r111, "uidList");
            Boolean r21 = r16.is_front;
            Intrinsics.checkNotNullExpressionValue(r21, "info.is_front");
            boolean r113 = r21.booleanValue();
            ConveneInfo r24 = r16.convene;
            Integer r26 = r16.status;
            Intrinsics.checkNotNullExpressionValue(r26, "info.status");
            int r114 = r26.intValue();
            String r27 = r16.icon;
            Intrinsics.checkNotNullExpressionValue(r27, "info.icon");
            ShareStatus r28 = r16.share_status;
            Integer r29 = r16.role;
            Intrinsics.checkNotNullExpressionValue(r29, "info.role");
            r15.add(new f1(r18, r110, r112, r111, r113, r24, r114, r27, r28, r29.intValue()));
            goto L10
        L12:
            ChatPageService.y(this.d, this.g);
            ArrayList r30 = new ArrayList();
            Iterator r31 = r15.iterator();
        L14:
            if (r31.hasNext() == false) goto L22;
            Object r32 = r31.next();
            f1 r33 = (f1) r32;
            if (r33.a().ownerUid != com.yy.appbase.account.b.n()) goto L18;
            boolean r34 = false;
        L19:
            if (r34 == true) goto L14;
            r30.add(r32);
            goto L14
        L18:
            r34 = r33.a().isPrivate;
            goto L19
        L22:
            if (this.h == false) goto L24;
            ChatPageService.n(this.d).getChannelPartyList().addAll(r30);
        L25:
            m.l("ChatPageService", "getPartyList roomList size=" + r15.size(), new Object[0]);
        L27:
            PartyResResultBean r35 = this.i.element;
            if (r35 == null) goto L38;
            r35.setResult(true);
            return;
        L38:
            return;
        L24:
            ChatPageService.n(this.d).getChannelPartyList().d(r30);
            goto L25
        L7:
            r12 = false;
            goto L8
        L26:
            m.d("ChatPageService", "getPartyList error cid:%s code:%d", new Object[]{this.g, Long.valueOf(r23)});
            com.yy.yylite.commonbase.hiido.i.I("channel/getPartyInfos", SystemClock.elapsedRealtime() - this.f, String.valueOf(r23));
            goto L27
        }
    }

    public static final class c extends com.google.gson.reflect.a<Map<String, ? extends Integer>> {
        c() {
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ ChatPageService a;

        d(ChatPageService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r2, @Nullable Exception r3) {
            m.l("ChatPageService", "requestChannel onError code = " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@NotNull ArrayList<MyJoinChannelItem> r4) {
            Intrinsics.checkNotNullParameter(r4, "groupSummays");
            m.l("ChatPageService", "requestChannel success size = " + r4.size(), new Object[0]);
            ChatPageService.z(this.a, r4);
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.k<BatchGetRoomSongRes> {
        final /* synthetic */ ChatPageService g;
        final /* synthetic */ RoomKtvInfo h;

        e(ChatPageService r1, RoomKtvInfo r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((BatchGetRoomSongRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            m.d("ChatPageService", "requestCurrentKtvInfo onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
            ChatPageService.n(this.g).setHasRequestMark(true);
            this.h.setKtvInfo(new KtvInfo());
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((BatchGetRoomSongRes) r1, r2, r4);
        }

        public void x(@NotNull BatchGetRoomSongRes r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            super.w(r4, r5, r7);
            m.l("ChatPageService", "requestCurrentKtvInfo onResponse code:" + r5 + " msg:" + r7, new Object[0]);
            ChatPageService.n(this.g).setHasRequestMark(true);
            KtvInfo r8 = new KtvInfo();
            if (q(r5) == false) goto L11;
            List<KaraokeSongInfo> r6 = r4.song_infos;
            Intrinsics.checkNotNullExpressionValue(r6, "message.song_infos");
            if ((!r6.isEmpty()) == false) goto L11;
            KTVRoomSongInfo r9 = KTVRoomSongInfo.convertTo(r4.song_infos.get(0));
            if (r9 == null) goto L11;
            if (r9.getSongName() == null) goto L11;
            String r10 = r9.getSongName();
            Intrinsics.checkNotNullExpressionValue(r10, "songInfo.songName");
            r8.setCurrentSongName(r10);
        L11:
            this.h.setKtvInfo(r8);
        }
    }

    public static final class f implements y.c {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j a;
        final /* synthetic */ ChatPageService b;

        f(com.yy.hiyo.channel.base.service.j r1, ChatPageService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            int r6 = this.a.t3().d4();
            m.d("ChatPageService", "fetchChannelDetailInfo onError cid: " + r2 + " , code: " + r3 + " , myRole: " + r6, new Object[0]);
            ChatPageService.A(this.b, r2, r6);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r4, @Nullable ChannelDetailInfo r5) {
            int r6 = this.a.t3().d4();
            m.l("ChatPageService", "fetchChannelDetailInfo onSuccess cid: " + r4 + " , myRole: " + r6, new Object[0]);
            ChatPageService.A(this.b, r4, r6);
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.d<CheckChannelBlackWhiteListRes> {
        final /* synthetic */ ChatPageService d;
        final /* synthetic */ String f;

        g(ChatPageService r1, String r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            m.d("ChatPageService", "requestWhiteBlackPermission netError cid:%s, code:%d, reason:%s!", new Object[]{this.f, Integer.valueOf(r5), r4});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.d("ChatPageService", "requestWhiteBlackPermission Timeout cid:%s", new Object[]{this.f});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(CheckChannelBlackWhiteListRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        @UiThread
        public void m(@NotNull CheckChannelBlackWhiteListRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            int r1 = 0;
            if (r.u(r6) == false) goto L11;
            m.l("ChatPageService", "requestWhiteBlackPermission success per:" + r5.infos.get(Long.valueOf(com.yy.appbase.account.b.n())), new Object[0]);
            Map<String, WhiteBlackBean> r7 = ChatPageService.n(this.d).getChannelWhiteBlackListPermissionMap();
            String r9 = this.f;
            Intrinsics.e(r9);
            WhiteBlackBean r10 = r7.get(r9);
            if (r10 == null) goto L14;
            Integer r11 = r5.infos.get(Long.valueOf(com.yy.appbase.account.b.n()));
            if (r11 == null) goto L10;
            r1 = r11.intValue();
        L10:
            r10.setPermission(r1);
            return;
        L14:
            return;
        L11:
            m.d("ChatPageService", "requestWhiteBlackPermission error cid:%s code:%d", new Object[]{this.f, Long.valueOf(r6)});
        }
    }

    @SourceDebugExtension
    public static final class h<T> implements Comparator {
        public h() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            return kotlin.comparisons.a.d(Long.valueOf(((MyJoinChannelItem) r4).time), Long.valueOf(((MyJoinChannelItem) r3).time));
        }
    }

    static {
        o = new a(null);
    }

    public ChatPageService() {
        this.a = "";
        this.b = kotlin.k.b(ChatPageService$data$2.INSTANCE);
        this.d = kotlin.k.b(ChatPageService$channelService$2.INSTANCE);
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.g = new ChatTab();
        this.h = new DiscoverTab();
        this.i = new RoomTab();
    }

    public static final /* synthetic */ void A(ChatPageService r0, String r1, int r2) {
        r0.n0(r1, r2);
    }

    private final void C(ChannelTab r2) {
        com.yy.base.event.kvo.e r3 = com.yy.appbase.kvomodule.e.k(ImModule.class);
        if ((r3 instanceof ImModuleData) == false) goto L6;
        ImModuleData r4 = (ImModuleData) r3;
        return;
    }

    private static final void D(final ChatPageService r1, y0 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.d(new com.yy.hiyo.im.session.ui.window.chattab.c(r1));
    }

    private static final void E(ChatPageService r1, ChannelPermissionData r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.J().setMaxPartyCount(r2.getGroupPartyMaxCount());
    }

    private final com.yy.hiyo.channel.base.l H() {
        Object r0 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-channelService>(...)");
        return (com.yy.hiyo.channel.base.l) r0;
    }

    private final ChatPageModuleData J() {
        return (ChatPageModuleData) this.b.getValue();
    }

    private static final void K(ChatPageService r3, ArrayList r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ArrayList r0 = new ArrayList();
        Intrinsics.checkNotNullExpressionValue(r4, "roomList");
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r1 = ((VoiceRoomHistoryDbBean) r5.next()).getRoomId();
        Intrinsics.checkNotNullExpressionValue(r1, "it.roomId");
        r0.add(r1);
        goto L4
    L6:
        r3.a().getRoomHistoryList().clear();
        r3.a().getRoomHistoryList().addAll(r0);
    }

    private final boolean N(MyJoinChannelItem r5) {
        ChannelUser r0 = r5.myRoleData;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L19;
        ChannelPluginData r2 = r5.mPluginData;
        if (r2 == null) goto L19;
        if (r2 == null) goto L13;
        String r3 = r2.getPluginId();
    L15:
        if (Intrinsics.c(r3, "base") == true) goto L19;
        if (r5.isGroupParty() == true) goto L19;
        return true;
    L13:
        r3 = null;
    L19:
        if (Intrinsics.c(r5.source, "hago.amongus-user") == true) goto L24;
        return false;
    L24:
        return true;
    L5:
        if (r0.roleType != 15) goto L7;
        r1 = true;
        goto L8
    }

    private final boolean O(MyJoinChannelItem r2) {
        ChannelPluginData r3 = r2.mPluginData;
        if (r3 == null) goto L11;
        if (r3 == null) goto L6;
        String r4 = r3.getPluginId();
    L8:
        if (Intrinsics.c(r4, "base") == true) goto L11;
        return false;
    L6:
        r4 = null;
    L11:
        return true;
    }

    private final boolean R(MyJoinChannelItem r5) {
        ChannelUser r0 = r5.myRoleData;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L14;
        ChannelPluginData r6 = r5.mPluginData;
        if (r6 == null) goto L14;
        Intrinsics.e(r6);
        if (Intrinsics.c(r6.getPluginId(), "base") == true) goto L14;
        return true;
    L14:
        return false;
    L5:
        if (r0.roleType != 15) goto L7;
        r1 = true;
        goto L8
    }

    private final boolean S(MyJoinChannelItem r5) {
        ChannelUser r0 = r5.myRoleData;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L14;
        ChannelPluginData r6 = r5.mPluginData;
        if (r6 == null) goto L14;
        Intrinsics.e(r6);
        if (Intrinsics.c(r6.getPluginId(), "base") == true) goto L14;
        return true;
    L14:
        return false;
    L5:
        if (r0.roleType != 10) goto L7;
        r1 = true;
        goto L8
    }

    private final void W(final Function1<? super Map<String, Integer>, Unit> r2) {
        u.q(new com.yy.hiyo.im.session.ui.window.chattab.e(r2));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
    private static final void X(final Function1 r4) {
        Intrinsics.checkNotNullParameter(r4, "$callback");
        String r0 = com.yy.base.utils.filestorage.b.l().t(true, "channel_tab_sequence" + com.yy.appbase.account.b.n());
        final Ref$ObjectRef r1 = new Ref$ObjectRef();
        if (CommonExtensionsKt.k(r0) == true) goto L13;
    L11:
        u.W(new com.yy.hiyo.im.session.ui.window.chattab.f(r4, r1));
        return;
    L13:
        r1.element = com.yy.base.utils.json.a.l(r0, new c().getType());     // Catch: Exception -> L6
    L6:
        e = move-exception;
        if (com.yy.base.utils.g.e() == true) goto L10;
        m.d("ChatPageService", "readSequence error " + e, new Object[0]);
        goto L11
    L10:
        throw e;
    }

    private static final void Y(Function1 r1, Ref$ObjectRef r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "$map");
        r1.invoke(r2.element);
    }

    public static /* synthetic */ void b(Function1 r0, Ref$ObjectRef r1) {
        Y(r0, r1);
    }

    public static /* synthetic */ void c(ChatPageService r0, ArrayList r1) {
        K(r0, r1);
    }

    public static /* synthetic */ void d(ChatPageService r0, y0 r1) {
        D(r0, r1);
    }

    private final void d0(boolean r6) {
        if (com.yy.appbase.kvomodule.e.o() == true) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() <= 0) goto L23;
        c0 r0 = ServiceManagerProxy.d();
        NewFansAndFriend r1 = null;
        if (r0 == null) goto L12;
        com.yy.hiyo.relation.base.friend.a r2 = (com.yy.hiyo.relation.base.friend.a) r0.U(com.yy.hiyo.relation.base.friend.a.class);
        if (r2 == null) goto L12;
        com.yy.hiyo.relation.base.friend.b r3 = r2.Sz(com.yy.appbase.account.b.n());
    L13:
        if (r3 == null) goto L16;
        r3.c(r6);
    L16:
        if (this.j != null) goto L22;
        if (r3 == null) goto L19;
        r1 = r3.b();
    L19:
        this.j = r1;
        Intrinsics.e(r1);
        com.yy.base.event.kvo.a.c(r1, this);
        return;
    L22:
        return;
    L12:
        r3 = null;
        goto L13
    }

    public static /* synthetic */ void e(Function1 r0) {
        X(r0);
    }

    public static /* synthetic */ void f(Map r0) {
        g0(r0);
    }

    private static final void g0(Map r4) {
        Intrinsics.checkNotNullParameter(r4, "$map");
        com.yy.base.utils.filestorage.b.l().D(true, com.yy.base.utils.json.a.o(r4), "channel_tab_sequence" + com.yy.appbase.account.b.n());
    }

    public static /* synthetic */ void h(ChatPageService r0, ChannelPermissionData r1) {
        E(r0, r1);
    }

    private final void h0() {
        J().setCurSelectedTab(this.g);
    }

    public static final /* synthetic */ void i(ChatPageService r0, ChannelTab r1) {
        r0.C(r1);
    }

    private final void i0(Function0<Unit> r11) {
        com.yy.hiyo.im.session.base.data.a r0 = J().getEnterChannelTabParam();
        if (r0 != null) goto L8;
        if (r11 == null) goto L63;
        r11.invoke();
        return;
    L63:
        return;
    L8:
        if (r0.d() == false) goto L12;
        if (kotlin.text.h.C(r0.b()) == true) goto L12;
    L16:
        BaseTab r4 = null;
        if (r0.e() == false) goto L35;
        Iterator<BaseTab> r1 = J().getTabList().iterator();
    L20:
        if (r1.hasNext() == false) goto L29;
        BaseTab r2 = r1.next();
        BaseTab r5 = r2;
        if ((r5 instanceof ChannelTab) == true) goto L24;
    L26:
        boolean r6 = false;
    L27:
        if (r6 == false) goto L20;
    L30:
        BaseTab r3 = r2;
        if (J().getTabList().size() <= 0) goto L33;
        r4 = J().getTabList().get(0);
    L33:
        if (r3 != null) goto L47;
        r3 = r4;
    L47:
        if (r3 != null) goto L51;
        if (r11 == null) goto L65;
        r11.invoke();
        return;
    L65:
        return;
    L51:
        J().setCurSelectedTab(r3);
        return;
    L24:
        if (((ChannelTab) r5).getChannelItem().unreadMsgNum <= 0) goto L26;
        r6 = true;
        goto L27
    L29:
        r2 = null;
        goto L30
    L35:
        Iterator<BaseTab> r7 = J().getTabList().iterator();
    L37:
        if (r7.hasNext() == false) goto L46;
        BaseTab r8 = r7.next();
        BaseTab r9 = r8;
        if ((r9 instanceof ChannelTab) == true) goto L41;
    L43:
        boolean r10 = false;
    L44:
        if (r10 == false) goto L37;
        r4 = r8;
        goto L46
    L41:
        if (Intrinsics.c(((ChannelTab) r9).getChannelItem().cid, r0.b()) == false) goto L43;
        r10 = true;
    L46:
        r3 = r4;
    L12:
        if (r0.e() == true) goto L16;
        if (r11 == null) goto L64;
        r11.invoke();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void k0(ChatPageService r0, Function0 r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.i0(r1);
    }

    public static final /* synthetic */ ChatTab l(ChatPageService r0) {
        return r0.g;
    }

    private final synchronized void l0(List<? extends MyJoinChannelItem> r4) {
        monitor-enter(this);
        m.l("ChatPageService", "updateChannels size = " + r4.size(), new Object[0]);     // Catch: Throwable -> L6
        final List r5 = kotlin.collections.r.X0(kotlin.collections.r.J0(r4, new h()));     // Catch: Throwable -> L6
        W(new ChatPageService$updateChannels$1(r5, this));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private final void m0() {
        int r0 = this.m;
        if (r0 <= 0) goto L5;
        int r1 = r0 + 0;
    L7:
        if (J().getFriendRedPoint() <= 0) goto L10;
        r1 = r1 + J().getFriendRedPoint();
    L10:
        if (r1 <= 0) goto L15;
        this.g.getRedPoint().setRedCount(r1);
    L12:
        RedPoint r2 = this.g.getRedPoint();
        RedPoint.Type r3 = RedPoint.Type.COUNT;
    L13:
        r2.setType(r3);
        if (com.yy.base.utils.g.e() == false) goto L27;
        m.l("ChatPageService", "chatRedCount:%d, friendRedPoint:%d, showChatRed:%b", new Object[]{Integer.valueOf(this.m), Integer.valueOf(J().getFriendRedPoint()), Boolean.valueOf(this.n)});
        return;
    L27:
        return;
    L15:
        if (J().getFriendRedPoint() != 0) goto L17;
    L22:
        this.g.getRedPoint().setRedCount(1);
        r2 = this.g.getRedPoint();
        r3 = RedPoint.Type.RED_POINT;
        goto L13
    L17:
        if (this.m == 0) goto L19;
    L21:
        this.g.getRedPoint().setRedCount(-1);
        goto L12
    L19:
        if (this.n == false) goto L21;
    L5:
        r1 = 0;
        goto L7
    }

    public static final /* synthetic */ ChatPageModuleData n(ChatPageService r0) {
        return r0.J();
    }

    private final void n0(String r5, int r6) {
        boolean r1 = false;
        m.l("ChatPageService", "updateMyRole cid: " + r5 + " , role: " + r6, new Object[0]);
        if (r5 != null) goto L5;
    L6:
        r1 = true;
    L7:
        if (r1 == true) goto L10;
        J().getMyRoleMap().put(r5, Integer.valueOf(r6));
        return;
    L10:
        return;
    L5:
        if (kotlin.text.h.C(r5) == false) goto L7;
        goto L6
    }

    public static final /* synthetic */ RoomTab p(ChatPageService r0) {
        return r0.i;
    }

    public static final /* synthetic */ boolean q(ChatPageService r0, MyJoinChannelItem r1) {
        return r0.N(r1);
    }

    public static final /* synthetic */ boolean s(ChatPageService r0, MyJoinChannelItem r1) {
        return r0.O(r1);
    }

    public static final /* synthetic */ boolean t(ChatPageService r0, MyJoinChannelItem r1) {
        return r0.R(r1);
    }

    public static final /* synthetic */ boolean u(ChatPageService r0, MyJoinChannelItem r1) {
        return r0.S(r1);
    }

    public static final /* synthetic */ void v(ChatPageService r0) {
        r0.h0();
    }

    public static final /* synthetic */ void x(ChatPageService r0, Function0 r1) {
        r0.i0(r1);
    }

    public static final /* synthetic */ void y(ChatPageService r0, String r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void z(ChatPageService r0, List r1) {
        r0.l0(r1);
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    public void Di() {
        if (this.c != null) goto L5;
        this.c = (o) ServiceManagerProxy.c().U(o.class);
    L5:
        o r0 = this.c;
        if (r0 == null) goto L11;
        com.yy.appbase.data.j r1 = r0.Pk(VoiceRoomHistoryDbBean.class);
        if (r1 == null) goto L12;
        r1.F(new com.yy.hiyo.im.session.ui.window.chattab.d(this));
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void Ej() {
        com.yy.hiyo.channel.base.m.b(this);
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    public void Ir() {
        final LinkedHashMap r0 = new LinkedHashMap();
        Iterator<BaseTab> r1 = J().getTabList().iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L12;
        BaseTab r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        BaseTab r5 = r3;
        if ((r5 instanceof ChannelTab) == false) goto L11;
        String r6 = ((ChannelTab) r5).getChannelItem().cid;
        Intrinsics.checkNotNullExpressionValue(r6, "tab.channelItem.cid");
        r0.put(r6, Integer.valueOf(r2));
    L11:
        r2 = r4;
        goto L4
    L12:
        u.q(new com.yy.hiyo.im.session.ui.window.chattab.a(r0));
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    @NotNull
    public BaseTab JM() {
        return this.h;
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    @NotNull
    public BaseTab Lw() {
        return this.g;
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    public void O7(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        com.yy.hiyo.channel.base.service.j r4 = H().tm(r3);
        if (r4 != null) goto L5;
        return;
    L5:
        r4.t3().Na(this);
        r4.x().zb(new f(r4, this));
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    public void OH() {
        if (J().getDataFetched() == true) goto L5;
        Z();
        return;
    L5:
        k0(this, null, 1, null);
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    public void OM(@NotNull RoomKtvInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "ktvInfo");
        m.l("ChatPageService", "requestCurrentKtvInfo", new Object[0]);
        ArrayList r0 = new ArrayList();
        r0.add(r4.getChannelId());
        BatchGetRoomSongReq r1 = new BatchGetRoomSongReq.Builder().cids(r0).build();
        r.o().H(r1, new e(this, r4));
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    @NotNull
    public PartyResResultBean Pd(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        PartyResResultBean r0 = J().getChannelPartyResultMap().get(r3);
        if (r0 != null) goto L10;
        PartyResResultBean r1 = new PartyResResultBean();
        Map<String, PartyResResultBean> r2 = J().getChannelPartyResultMap();
        Intrinsics.e(r3);
        r2.put(r3, r1);
        return r1;
    L10:
        return r0;
    L5:
        return new PartyResResultBean();
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    public void RI(@NotNull BaseTab r2) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        J().setCurSelectedTab(r2);
    }

    public final void T() {
        m0();
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    public void V2() {
        this.g.onDataClear();
        this.i.onDataClear();
        J().getTabList().clear();
        J().setDataFetched(false);
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    public void VC(@Nullable String r5) {
        m.l("ChatPageService", "requestWhiteBlackPermission cid:" + r5, new Object[0]);
        if (TextUtils.isEmpty(r5) == false) goto L7;
        m.l("ChatPageService", "requestWhiteBlackPermission cid isEmpty", new Object[0]);
        return;
    L7:
        if (J().getChannelWhiteBlackListPermissionMap().get(r5) != null) goto L9;
        Map<String, WhiteBlackBean> r0 = J().getChannelWhiteBlackListPermissionMap();
        Intrinsics.e(r5);
        r0.put(r5, new WhiteBlackBean());
    L9:
        ArrayList r1 = new ArrayList();
        r1.add(Long.valueOf(com.yy.appbase.account.b.n()));
        r.o().N(r5, new CheckChannelBlackWhiteListReq.Builder().cid(r5).uids(r1).build(), new g(this, r5));
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void WH(String r1, s0 r2) {
        com.yy.hiyo.channel.base.m.d(this, r1, r2);
    }

    public void Z() {
        H().s7(new d(this), false);
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    @NotNull
    public ChatPageModuleData a() {
        return J();
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    @NotNull
    public RoomKtvInfo fl(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        RoomKtvInfo r0 = J().getRoomKtvMap().get(r3);
        if (r0 != null) goto L5;
        J().getRoomKtvMap().put(r3, new RoomKtvInfo(r3));
        r0 = J().getRoomKtvMap().get(r3);
    L5:
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    public boolean fy() {
        return J().isShowingTabGuide();
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    public void ia(@NotNull PageMvpContext r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L11;
        LiveData<y0<ChannelPermissionData>> r2 = r1.HI(false, false, false, "");
        if (r2 == null) goto L12;
        r2.j(r4.G2(), new com.yy.hiyo.im.session.ui.window.chattab.b(this));
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void j8(String r1, int r2) {
        com.yy.hiyo.channel.base.m.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    @NotNull
    public WhiteBlackBean km(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        WhiteBlackBean r0 = J().getChannelWhiteBlackListPermissionMap().get(r3);
        if (r0 != null) goto L10;
        WhiteBlackBean r1 = new WhiteBlackBean();
        Map<String, WhiteBlackBean> r2 = J().getChannelWhiteBlackListPermissionMap();
        Intrinsics.e(r3);
        r2.put(r3, r1);
        return r1;
    L10:
        return r0;
    L5:
        return new WhiteBlackBean();
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        int r4 = r3.a;
        if (r4 != com.yy.framework.core.e.q) goto L6;
    L4:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L12;
        d0(true);
        return;
    L12:
        if (r4 != com.yy.framework.core.e.r) goto L19;
        NewFansAndFriend r5 = this.j;
        if (r5 == null) goto L16;
        com.yy.base.event.kvo.a.e(r5, this);
    L16:
        this.j = null;
        return;
    L19:
        return;
    L6:
        if (r4 == q.m) goto L4;
        r0 = false;
        goto L9
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    public void onDestroyView() {
        this.g.onViewDestroy();
        this.i.onViewDestroy();
        this.h.onViewDestroy();
        Iterator<BaseTab> r0 = J().getTabList().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onViewDestroy();
        goto L4
    }

    @Override // com.yy.hiyo.channel.base.service.d1.m
    public /* synthetic */ void onMemberListChanged(String r1, ArrayList r2) {
        com.yy.hiyo.channel.base.service.f1.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r1, int r2) {
        n0(r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.d1.m
    public /* synthetic */ void onRoleChanged(String r1, long r2, int r4) {
        com.yy.hiyo.channel.base.service.f1.c(this, r1, r2, r4);
    }

    @KvoMethodAnnotation(name = "count", sourceClass = SessionUnread.class, thread = 1)
    public final void onSingleChatUnReadChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Object r4 = r3.n(-1);
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(-1)");
        int r5 = ((Number) r4).intValue();
        this.m = r5;
        m.l("ChatPageService", "onSingleChatUnReadChange %s", new Object[]{Integer.valueOf(r5)});
        m0();
    }

    @Override // com.yy.hiyo.channel.base.service.d1.m
    public /* synthetic */ void onSpeakBanned(long r1, boolean r3) {
        com.yy.hiyo.channel.base.service.f1.d(this, r1, r3);
    }

    @KvoMethodAnnotation(name = "total", sourceClass = NewFansAndFriend.class)
    public final void onTotalRedChange$im_session_release(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Integer r4 = (Integer) r3.o();
        int r0 = -1;
        if (r4 != null) goto L5;
        int r5 = -1;
    L7:
        if (this.k == true) goto L10;
        if (r5 > 0) goto L10;
        this.l = true;
        J().setFriendRedPoint(0);
    L14:
        T();
        return;
    L10:
        ChatPageModuleData r1 = J();
        if (r5 <= 0) goto L13;
        r0 = r5;
    L13:
        r1.setFriendRedPoint(r0);
        goto L14
    L5:
        r5 = r4.intValue();
        goto L7
    }

    @KvoMethodAnnotation(name = "redPoints", sourceClass = SessionUnread.class, thread = 1)
    public final void onUnReadTypeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "event.caseNewValue(false)");
        this.n = ((Boolean) r3).booleanValue();
        m0();
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    @NotNull
    public com.yy.hiyo.im.session.base.view.a qi(@NotNull PageMvpContext r2, @NotNull String r3, @NotNull PartySource r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "source");
        return new ImChannelPartyViewB(r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    @NotNull
    public BaseTab sg() {
        return this.i;
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    public boolean t8() {
        if (J().getChannelPartyListLimit() == true) goto L5;
        return false;
    L5:
        if (J().getChannelPartyList().size() <= 0) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.yy.hiyo.im.session.base.service.a
    public void wM() {
        boolean r0 = com.yy.base.utils.d1.g("key_follow_guide", false);
        this.k = r0;
        if (this.l == false) goto L8;
        if (r0 == false) goto L8;
        if (J().getFriendRedPoint() != 0) goto L8;
        J().setFriendRedPoint(-1);
        this.l = false;
        T();
    L8:
        d0(false);
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public void x6() {
        ArrayList<MyJoinChannelItem> r0 = H().s7(null, false);
        Intrinsics.checkNotNullExpressionValue(r0, "myJoinedChannels");
        l0(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Object] */
    @Override // com.yy.hiyo.im.session.base.service.a
    public void yk(@NotNull String r12, boolean r13) {
        Intrinsics.checkNotNullParameter(r12, "cid");
        m.l("ChatPageService", "getPartyList cid:" + r12, new Object[0]);
        if (r13 == false) goto L8;
        if (J().getPartyLoadingMore() == false) goto L8;
        return;
    L8:
        if (J().getChannelPartyResultMap().get(r12) != null) goto L10;
        J().getChannelPartyResultMap().put(r12, new PartyResResultBean());
    L10:
        Ref$ObjectRef r10 = new Ref$ObjectRef();
        ?? r0 = J().getChannelPartyResultMap().get(r12);
        r10.element = r0;
        PartyResResultBean r1 = (PartyResResultBean) r0;
        if (r1 == null) goto L15;
        r1.setResult(false);
    L15:
        if (TextUtils.isEmpty(r12) == false) goto L21;
        m.l("ChatPageService", "getPartyList cid == mLastQueryPartyListCid", new Object[0]);
        PartyResResultBean r14 = (PartyResResultBean) r10.element;
        if (r14 == null) goto L26;
        r14.setResult(true);
        return;
    L26:
        return;
    L21:
        GetPartyInfosReq.Builder r2 = new GetPartyInfosReq.Builder();
        r2.cid(r12);
        if (r13 == false) goto L24;
        r2.page(new Page.Builder().limit(Long.valueOf(J().getPartyCurrLimit())).offset(Long.valueOf(J().getPartyCurrOffset())).snap(Long.valueOf(J().getPartyCurrSnap())).build());
    L24:
        r2.ret_empty(Boolean.TRUE);
        GetPartyInfosReq r3 = r2.build();
        J().setPartyLoadingMore(r13);
        r.o().N(r12, r3, new b(this, SystemClock.elapsedRealtime(), r12, r13, r10));
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void zC(HashMap r1) {
        com.yy.hiyo.channel.base.m.e(this, r1);
    }
}
