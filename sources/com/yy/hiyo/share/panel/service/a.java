package com.yy.hiyo.share.panel.service;

import biz.UserInfo;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.share.panel.SharePanelPageId;
import common.Page;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.GetRecentRecUserReq;
import net.ihago.channel.srv.edge.GetRecentRecUserRes;
import net.ihago.channel.srv.edge.RecentUser;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a implements n {

    @NotNull
    private final c0 a;

    @NotNull
    private final SharePanelData b;

    @NotNull
    private final SharePanelRecentPageData c;
    private long d;
    private long e;

    @NotNull
    private final SharePanelFriendPageData f;

    @NotNull
    private final SharePanelGroupPageData g;
    private long h;

    /* JADX INFO: renamed from: com.yy.hiyo.share.panel.service.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC2343a implements Runnable {
        final /* synthetic */ a a;

        public RunnableC2343a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator<com.yy.hiyo.share.panel.recent.a> r0 = this.a.i().getRecentList().iterator();
            int r2 = 0;
        L4:
            if (r0.hasNext() == false) goto L9;
            int r3 = r2 + 1;
            com.yy.hiyo.share.panel.recent.a r4 = r0.next();
            if (r4.e() == false) goto L8;
            r4.g(false);
            this.a.i().getRecentList().set(r2, r4);
        L8:
            r2 = r3;
            goto L4
        L9:
            Iterator<com.yy.hiyo.share.panel.friend.a> r1 = this.a.g().getFriendList().iterator();
            int r5 = 0;
        L11:
            if (r1.hasNext() == false) goto L16;
            int r6 = r5 + 1;
            com.yy.hiyo.share.panel.friend.a r7 = r1.next();
            if (r7.f() == false) goto L15;
            r7.g(false);
            this.a.g().getFriendList().set(r5, r7);
        L15:
            r5 = r6;
            goto L11
        L16:
            Iterator<com.yy.hiyo.share.panel.group.a> r8 = this.a.p().getGroupList().iterator();
            int r9 = 0;
        L18:
            if (r8.hasNext() == false) goto L23;
            int r10 = r9 + 1;
            com.yy.hiyo.share.panel.group.a r11 = r8.next();
            if (r11.d() == false) goto L22;
            r11.e(false);
            this.a.p().getGroupList().set(r9, r11);
        L22:
            r9 = r10;
            goto L18
        L23:
            this.a.l(SharePanelPageId.RECENT);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ a a;

        public b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.i().getRecentRequestStatus() != RequestStatus.IDLE) goto L6;
            this.a.i().setRecentRequestStatus(RequestStatus.LOADING_MORE);
            r.o().M(new GetRecentRecUserReq.Builder().page(new Page.Builder().snap(Long.valueOf(this.a.i().getRecentDataSnapshot())).offset(Long.valueOf(this.a.i().getRecentDataListOffset())).limit(20L).build()).build(), new c(this.a));
            return;
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.hiyo.proto.callback.k<GetRecentRecUserRes> {
        final /* synthetic */ a g;

        c(a r1) {
            this.g = r1;
            super("DefaultSharePanelInnerS");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRecentRecUserRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            if (this.g.i().getRecentRequestStatus() == RequestStatus.LOADING_MORE) goto L5;
            return;
        L5:
            this.g.i().setRecentRequestStatus(RequestStatus.IDLE);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRecentRecUserRes) r1, r2, r4);
        }

        public void x(@NotNull GetRecentRecUserRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            super.w(r10, r11, r13);
            if (this.g.i().getRecentRequestStatus() == RequestStatus.LOADING_MORE) goto L6;
            return;
        L6:
            if (q(r11) == false) goto L51;
            List<RecentUser> r12 = r10.users;
            boolean r14 = false;
            if (r12 == null) goto L46;
            Collection<? extends com.yy.hiyo.share.panel.recent.a> r15 = new ArrayList();
            Iterator<T> r16 = r12.iterator();
        L11:
            if (r16.hasNext() == false) goto L47;
            RecentUser r0 = (RecentUser) r16.next();
            String r1 = null;
            if (r0 == null) goto L17;
            UserInfo r2 = r0.user;
            if (r2 == null) goto L17;
            Long r3 = r2.uid;
        L18:
            if (r3 != null) goto L20;
            long r4 = 0;
        L21:
            if (r0 == null) goto L25;
            UserInfo r5 = r0.user;
            if (r5 == null) goto L25;
            String r6 = r5.avatar;
        L27:
            if (r6 != null) goto L29;
            r6 = "";
        L30:
            if (r0 == null) goto L34;
            UserInfo r7 = r0.user;
            if (r7 == null) goto L34;
            r1 = r7.nick;
        L34:
            if (r1 != null) goto L36;
            String r8 = "";
        L37:
            String r9 = r0.reason;
            if (r9 != null) goto L40;
            String r17 = "";
        L41:
            Boolean r18 = r0.online;
            if (r18 != null) goto L44;
            boolean r19 = false;
        L45:
            r15.add(new com.yy.hiyo.share.panel.recent.a(r4, r6, r8, r17, r19));
            goto L11
        L44:
            Intrinsics.checkNotNullExpressionValue(r18, "recentUser.online ?: false");
            r19 = r18.booleanValue();
            goto L45
        L40:
            Intrinsics.checkNotNullExpressionValue(r9, "recentUser.reason ?: \"\"");
            r17 = r9;
            goto L41
        L36:
            Intrinsics.checkNotNullExpressionValue(r1, "recentUser?.user?.nick ?: \"\"");
            r8 = r1;
            goto L37
        L29:
            Intrinsics.checkNotNullExpressionValue(r6, "recentUser?.user?.avatar ?: \"\"");
        L25:
            r6 = null;
            goto L27
        L20:
            Intrinsics.checkNotNullExpressionValue(r3, "recentUser?.user?.uid ?: 0");
            r4 = r3.longValue();
        L17:
            r3 = null;
        L47:
            SharePanelRecentPageData r110 = this.g.i();
            r110.getRecentList().addAll(r15);
            Long r111 = r10.page.offset;
            Intrinsics.checkNotNullExpressionValue(r111, "res.page.offset");
            r110.setRecentDataListOffset(r111.longValue());
            Long r112 = r10.page.total;
            Intrinsics.checkNotNullExpressionValue(r112, "res.page.total");
            r110.setRecentDataListTotal(r112.longValue());
            Long r113 = r10.page.offset;
            Intrinsics.checkNotNullExpressionValue(r113, "res.page.offset");
            long r20 = r113.longValue();
            Long r114 = r10.page.total;
            Intrinsics.checkNotNullExpressionValue(r114, "res.page.total");
            if (r20 >= r114.longValue()) goto L50;
            r14 = true;
        L50:
            r110.setRecentListHasMore(r14);
            r110.setRecentRequestStatus(RequestStatus.IDLE);
            return;
        L46:
            r15 = kotlin.collections.r.m();
            goto L47
        L51:
            this.g.i().setRecentRequestStatus(RequestStatus.IDLE);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ a a;

        public d(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RequestStatus r0 = this.a.g().getFriendRequestStatus();
            RequestStatus r1 = RequestStatus.LOADING;
            if (r0 != r1) goto L6;
            return;
        L6:
            if (this.a.g().getFriendRequestStatus() == RequestStatus.IDLE) goto L8;
        L12:
            com.yy.base.logger.m.l("DefaultSharePanelInnerS", "refreshFriendList", new Object[0]);
            a.u(this.a, System.currentTimeMillis());
            this.a.g().setFriendRequestStatus(r1);
            ((u) a.t(this.a).U(u.class)).c9(new e(this.a), "");
            return;
        L8:
            if ((!this.a.g().getFriendList().isEmpty()) == false) goto L12;
            if ((a.q(this.a) + ((long) 300000)) <= System.currentTimeMillis()) goto L12;
        }
    }

    @SourceDebugExtension
    public static final class e implements u.a {
        final /* synthetic */ a a;

        e(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.u.a
        public void a(@Nullable List<com.yy.appbase.invite.a> r19) {
            if (r19 == null) goto L35;
            Collection<? extends com.yy.hiyo.share.panel.friend.a> r2 = new ArrayList(kotlin.collections.r.w(r19, 10));
            Iterator<T> r1 = r19.iterator();
        L6:
            if (r1.hasNext() == false) goto L36;
            com.yy.appbase.invite.a r3 = (com.yy.appbase.invite.a) r1.next();
            String r4 = r3.a.a();
            String r5 = "";
            if (r4 == null) goto L13;
            Intrinsics.checkNotNullExpressionValue(r4, "alias");
            if (r4.length() <= 12) goto L12;
            r4 = r4.substring(0, 12);
            Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String…ing(startIndex, endIndex)");
        L12:
            if (r4 == null) goto L13;
        L14:
            long r8 = r3.a.i();
            String r10 = r3.a.b();
            Intrinsics.checkNotNullExpressionValue(r10, "inviteFriendData.mFriend.avatar");
            String r11 = r3.a.c();
            Intrinsics.checkNotNullExpressionValue(r11, "inviteFriendData.mFriend.nick");
            long r12 = r3.a.h();
            if (r12 != 0) goto L19;
            r5 = x0.l(R.string.xx_on_fb, new Object[]{r4});
        L17:
            String r13 = r5;
            Intrinsics.checkNotNullExpressionValue(r13, "when (inviteFriendData.m…                        }");
            if (r3.a.m() == true) goto L27;
            com.yy.hiyo.share.panel.friend.a.AbstractC2338a r6 = com.yy.hiyo.share.panel.friend.a.AbstractC2338a.C2339a.a;
        L34:
            r2.add(new com.yy.hiyo.share.panel.friend.a(r8, r10, r11, r13, r6));
            goto L6
        L27:
            if (r3.a.k() == false) goto L30;
            r6 = com.yy.hiyo.share.panel.friend.a.AbstractC2338a.b.a;
            goto L34
        L30:
            if (r3.a.l() == false) goto L32;
            r6 = com.yy.hiyo.share.panel.friend.a.AbstractC2338a.c.a;
            goto L34
        L32:
            r6 = com.yy.hiyo.share.panel.friend.a.AbstractC2338a.d.a;
            goto L34
        L19:
            if (r12 != 1) goto L22;
            r5 = x0.l(R.string.xx_on_contact, new Object[]{r4});
            goto L17
        L22:
            if (r12 != 7) goto L17;
            r5 = x0.k(R.string.short_tips_follow_each_people);
        L13:
            r4 = "";
        L36:
            this.a.g().getFriendList().d(r2);
            this.a.g().setFriendRequestStatus(RequestStatus.IDLE);
            return;
        L35:
            r2 = kotlin.collections.r.m();
            goto L36
        }

        @Override // com.yy.appbase.service.u.a
        public void b() {
            com.yy.base.logger.m.d("DefaultSharePanelInnerS", "refreshFriendList onError", new Object[0]);
            this.a.g().getFriendList().d(kotlin.collections.r.m());
            this.a.g().setFriendRequestStatus(RequestStatus.ERROR);
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ a a;

        public f(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RequestStatus r0 = this.a.p().getGroupRequestStatus();
            RequestStatus r1 = RequestStatus.LOADING;
            if (r0 != r1) goto L6;
            return;
        L6:
            if (this.a.p().getGroupRequestStatus() == RequestStatus.IDLE) goto L8;
        L12:
            a.v(this.a, System.currentTimeMillis());
            this.a.p().setGroupRequestStatus(r1);
            ((com.yy.hiyo.channel.base.l) a.t(this.a).U(com.yy.hiyo.channel.base.l.class)).s7(new g(this.a), true);
            return;
        L8:
            if ((!this.a.p().getGroupList().isEmpty()) == false) goto L12;
            if ((a.r(this.a) + ((long) 300000)) <= System.currentTimeMillis()) goto L12;
        }
    }

    @SourceDebugExtension
    public static final class g implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ a a;

        g(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r3, @Nullable Exception r4) {
            com.yy.base.logger.m.d("DefaultSharePanelInnerS", "refreshGroupList onError code: " + r3 + ",error: " + r4, new Object[0]);
            this.a.p().getGroupList().d(kotlin.collections.r.m());
            this.a.p().setGroupRequestStatus(RequestStatus.ERROR);
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r12) {
            if (r12 == null) goto L17;
            Collection<? extends com.yy.hiyo.share.panel.group.a> r0 = new ArrayList();
            Iterator<T> r13 = r12.iterator();
        L5:
            if (r13.hasNext() == false) goto L18;
            MyJoinChannelItem r1 = (MyJoinChannelItem) r13.next();
            ChannelPluginData r2 = r1.mPluginData;
            boolean r3 = true;
            if (r2 != null) goto L9;
        L11:
            r3 = false;
        L12:
            if (r3 == false) goto L14;
            String r5 = r1.cid;
            Intrinsics.checkNotNullExpressionValue(r5, "channelItem.cid");
            String r6 = r1.cvid;
            Intrinsics.checkNotNullExpressionValue(r6, "channelItem.cvid");
            String r7 = r1.channelAvatar;
            Intrinsics.checkNotNullExpressionValue(r7, "channelItem.channelAvatar");
            String r8 = r1.name;
            Intrinsics.checkNotNullExpressionValue(r8, "channelItem.name");
            com.yy.hiyo.share.panel.group.a r4 = new com.yy.hiyo.share.panel.group.a(r5, r6, r7, r8, r1.ownerUid);
        L15:
            if (r4 == null) goto L5;
            r0.add(r4);
            goto L5
        L14:
            r4 = null;
            goto L15
        L9:
            if (1 != r2.mode) goto L11;
        L18:
            this.a.p().getGroupList().d(r0);
            this.a.p().setGroupRequestStatus(RequestStatus.IDLE);
            return;
        L17:
            r0 = kotlin.collections.r.m();
            goto L18
        }
    }

    @SourceDebugExtension
    public static final class h implements Runnable {
        final /* synthetic */ a a;

        public h(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RequestStatus r0 = this.a.i().getRecentRequestStatus();
            RequestStatus r1 = RequestStatus.IDLE;
            if (r0 != r1) goto L5;
        L8:
            long r2 = System.currentTimeMillis();
            if (this.a.i().getRecentRequestStatus() == r1) goto L11;
        L15:
            a.w(this.a, r2);
            this.a.i().setRecentRequestStatus(RequestStatus.LOADING);
            com.yy.base.logger.m.l("DefaultSharePanelInnerS", "loading recent list", new Object[0]);
            r.o().M(new GetRecentRecUserReq.Builder().page(new Page.Builder().snap(0L).offset(0L).limit(20L).build()).build(), new i(this.a));
            return;
        L11:
            if ((!this.a.i().getRecentList().isEmpty()) == false) goto L15;
            if ((a.s(this.a) + ((long) 300000)) <= r2) goto L15;
            return;
        L5:
            if (this.a.i().getRecentRequestStatus() == RequestStatus.LOADING_MORE) goto L8;
            if (this.a.i().getRecentRequestStatus() == RequestStatus.ERROR) goto L8;
        }
    }

    @SourceDebugExtension
    public static final class i extends com.yy.hiyo.proto.callback.k<GetRecentRecUserRes> {
        final /* synthetic */ a g;

        i(a r1) {
            this.g = r1;
            super("DefaultSharePanelInnerS");
        }

        private final void y() {
            SharePanelRecentPageData r0 = this.g.i();
            r0.getRecentList().clear();
            r0.setRecentDataSnapshot(0);
            r0.setRecentDataListOffset(0);
            r0.setRecentDataListTotal(0);
            r0.setRecentListHasMore(false);
            r0.setRecentRequestStatus(RequestStatus.ERROR);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRecentRecUserRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
            if (this.g.i().getRecentRequestStatus() == RequestStatus.LOADING) goto L5;
            return;
        L5:
            y();
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRecentRecUserRes) r1, r2, r4);
        }

        public void x(@NotNull GetRecentRecUserRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            super.w(r10, r11, r13);
            if (this.g.i().getRecentRequestStatus() == RequestStatus.LOADING) goto L6;
            return;
        L6:
            if (q(r11) == false) goto L51;
            List<RecentUser> r12 = r10.users;
            boolean r14 = false;
            if (r12 == null) goto L46;
            Collection<? extends com.yy.hiyo.share.panel.recent.a> r15 = new ArrayList();
            Iterator<T> r16 = r12.iterator();
        L11:
            if (r16.hasNext() == false) goto L47;
            RecentUser r0 = (RecentUser) r16.next();
            String r1 = null;
            if (r0 == null) goto L17;
            UserInfo r2 = r0.user;
            if (r2 == null) goto L17;
            Long r3 = r2.uid;
        L18:
            if (r3 != null) goto L20;
            long r4 = 0;
        L21:
            if (r0 == null) goto L25;
            UserInfo r5 = r0.user;
            if (r5 == null) goto L25;
            String r6 = r5.avatar;
        L27:
            if (r6 != null) goto L29;
            r6 = "";
        L30:
            if (r0 == null) goto L34;
            UserInfo r7 = r0.user;
            if (r7 == null) goto L34;
            r1 = r7.nick;
        L34:
            if (r1 != null) goto L36;
            String r8 = "";
        L37:
            String r9 = r0.reason;
            if (r9 != null) goto L40;
            String r17 = "";
        L41:
            Boolean r18 = r0.online;
            if (r18 != null) goto L44;
            boolean r19 = false;
        L45:
            r15.add(new com.yy.hiyo.share.panel.recent.a(r4, r6, r8, r17, r19));
            goto L11
        L44:
            Intrinsics.checkNotNullExpressionValue(r18, "recentUser.online ?: false");
            r19 = r18.booleanValue();
            goto L45
        L40:
            Intrinsics.checkNotNullExpressionValue(r9, "recentUser.reason ?: \"\"");
            r17 = r9;
            goto L41
        L36:
            Intrinsics.checkNotNullExpressionValue(r1, "recentUser?.user?.nick ?: \"\"");
            r8 = r1;
            goto L37
        L29:
            Intrinsics.checkNotNullExpressionValue(r6, "recentUser?.user?.avatar ?: \"\"");
        L25:
            r6 = null;
            goto L27
        L20:
            Intrinsics.checkNotNullExpressionValue(r3, "recentUser?.user?.uid ?: 0");
            r4 = r3.longValue();
        L17:
            r3 = null;
        L47:
            SharePanelRecentPageData r110 = this.g.i();
            r110.getRecentList().d(r15);
            Long r111 = r10.page.snap;
            Intrinsics.checkNotNullExpressionValue(r111, "res.page.snap");
            r110.setRecentDataSnapshot(r111.longValue());
            Long r112 = r10.page.offset;
            Intrinsics.checkNotNullExpressionValue(r112, "res.page.offset");
            r110.setRecentDataListOffset(r112.longValue());
            Long r113 = r10.page.total;
            Intrinsics.checkNotNullExpressionValue(r113, "res.page.total");
            r110.setRecentDataListTotal(r113.longValue());
            Long r114 = r10.page.offset;
            Intrinsics.checkNotNullExpressionValue(r114, "res.page.offset");
            long r20 = r114.longValue();
            Long r115 = r10.page.total;
            Intrinsics.checkNotNullExpressionValue(r115, "res.page.total");
            if (r20 >= r115.longValue()) goto L50;
            r14 = true;
        L50:
            r110.setRecentListHasMore(r14);
            r110.setRecentRequestStatus(RequestStatus.IDLE);
            return;
        L46:
            r15 = kotlin.collections.r.m();
            goto L47
        L51:
            y();
        }
    }

    @SourceDebugExtension
    public static final class j implements Runnable {
        final /* synthetic */ a a;

        public j(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if ((!this.a.c().getPanelPageIdList().isEmpty()) == true) goto L6;
            com.yy.base.event.kvo.list.a<SharePanelPageId> r0 = this.a.c().getPanelPageIdList();
            SharePanelPageId r4 = SharePanelPageId.RECENT;
            r0.addAll(kotlin.collections.r.p(new SharePanelPageId[]{r4, SharePanelPageId.FRIEND, SharePanelPageId.GROUP}));
            this.a.l(r4);
            return;
        }
    }

    @SourceDebugExtension
    public static final class k implements Runnable {
        final /* synthetic */ a a;

        public k(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.c().getPanelSharePlatformList().d(kotlin.collections.r.m());
        }
    }

    @SourceDebugExtension
    public static final class l implements Runnable {
        final /* synthetic */ a a;
        final /* synthetic */ SharePanelPageId b;

        public l(a r1, SharePanelPageId r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.c().setPanelCurrentPageId(this.b);
        }
    }

    @SourceDebugExtension
    public static final class m implements Runnable {
        final /* synthetic */ a a;
        final /* synthetic */ String b;

        public m(a r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator<com.yy.hiyo.share.panel.group.a> r0 = this.a.p().getGroupList().iterator();
            int r1 = 0;
        L4:
            if (r0.hasNext() == false) goto L9;
            int r2 = r1 + 1;
            com.yy.hiyo.share.panel.group.a r3 = r0.next();
            if (Intrinsics.c(r3.b(), this.b) == false) goto L8;
            r3.e(true);
            this.a.p().getGroupList().set(r1, r3);
        L8:
            r1 = r2;
            goto L4
        }
    }

    public a(@NotNull c0 r2) {
        Intrinsics.checkNotNullParameter(r2, "manager");
        this.a = r2;
        this.b = new SharePanelData();
        this.c = new SharePanelRecentPageData();
        this.f = new SharePanelFriendPageData();
        this.g = new SharePanelGroupPageData();
    }

    public static final /* synthetic */ long q(a r2) {
        return r2.e;
    }

    public static final /* synthetic */ long r(a r2) {
        return r2.h;
    }

    public static final /* synthetic */ long s(a r2) {
        return r2.d;
    }

    public static final /* synthetic */ c0 t(a r0) {
        return r0.a;
    }

    public static final /* synthetic */ void u(a r0, long r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void v(a r0, long r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void w(a r0, long r1) {
        r0.d = r1;
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void a(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "groupId");
        if (com.yy.base.taskexecutor.u.O() == false) goto L11;
        Iterator<com.yy.hiyo.share.panel.group.a> r0 = p().getGroupList().iterator();
        int r1 = 0;
    L6:
        if (r0.hasNext() == false) goto L16;
        int r2 = r1 + 1;
        com.yy.hiyo.share.panel.group.a r3 = r0.next();
        if (Intrinsics.c(r3.b(), r6) == false) goto L10;
        r3.e(true);
        p().getGroupList().set(r1, r3);
    L10:
        r1 = r2;
        goto L6
    L16:
        return;
    L11:
        com.yy.base.taskexecutor.u.W(new m(this, r6));
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void b() {
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        c().getPanelSharePlatformList().d(kotlin.collections.r.m());
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new k(this));
    }

    @Override // com.yy.hiyo.share.panel.service.n
    @NotNull
    public SharePanelData c() {
        return this.b;
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void d() {
        if (com.yy.base.taskexecutor.u.O() == false) goto L26;
        Iterator<com.yy.hiyo.share.panel.recent.a> r0 = i().getRecentList().iterator();
        int r2 = 0;
    L6:
        if (r0.hasNext() == false) goto L11;
        int r3 = r2 + 1;
        com.yy.hiyo.share.panel.recent.a r4 = r0.next();
        if (r4.e() == false) goto L10;
        r4.g(false);
        i().getRecentList().set(r2, r4);
    L10:
        r2 = r3;
        goto L6
    L11:
        Iterator<com.yy.hiyo.share.panel.friend.a> r1 = g().getFriendList().iterator();
        int r5 = 0;
    L13:
        if (r1.hasNext() == false) goto L18;
        int r6 = r5 + 1;
        com.yy.hiyo.share.panel.friend.a r7 = r1.next();
        if (r7.f() == false) goto L17;
        r7.g(false);
        g().getFriendList().set(r5, r7);
    L17:
        r5 = r6;
        goto L13
    L18:
        Iterator<com.yy.hiyo.share.panel.group.a> r8 = p().getGroupList().iterator();
        int r9 = 0;
    L20:
        if (r8.hasNext() == false) goto L25;
        int r10 = r9 + 1;
        com.yy.hiyo.share.panel.group.a r11 = r8.next();
        if (r11.d() == false) goto L24;
        r11.e(false);
        p().getGroupList().set(r9, r11);
    L24:
        r9 = r10;
        goto L20
    L25:
        l(SharePanelPageId.RECENT);
        return;
    L26:
        com.yy.base.taskexecutor.u.W(new RunnableC2343a(this));
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void e() {
        if (com.yy.base.taskexecutor.u.O() == false) goto L15;
        RequestStatus r0 = g().getFriendRequestStatus();
        RequestStatus r1 = RequestStatus.LOADING;
        if (r0 != r1) goto L8;
        return;
    L8:
        if (g().getFriendRequestStatus() == RequestStatus.IDLE) goto L10;
    L14:
        com.yy.base.logger.m.l("DefaultSharePanelInnerS", "refreshFriendList", new Object[0]);
        u(this, System.currentTimeMillis());
        g().setFriendRequestStatus(r1);
        ((u) t(this).U(u.class)).c9(new e(this), "");
        return;
    L10:
        if ((!g().getFriendList().isEmpty()) == false) goto L14;
        if ((q(this) + ((long) 300000)) <= System.currentTimeMillis()) goto L14;
        return;
    L15:
        com.yy.base.taskexecutor.u.W(new d(this));
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void f() {
        if (com.yy.base.taskexecutor.u.O() == true) goto L5;
        com.yy.base.taskexecutor.u.W(new b(this));
        return;
    L5:
        if (i().getRecentRequestStatus() != RequestStatus.IDLE) goto L9;
        i().setRecentRequestStatus(RequestStatus.LOADING_MORE);
        r.o().M(new GetRecentRecUserReq.Builder().page(new Page.Builder().snap(Long.valueOf(i().getRecentDataSnapshot())).offset(Long.valueOf(i().getRecentDataListOffset())).limit(20L).build()).build(), new c(this));
        return;
    }

    @Override // com.yy.hiyo.share.panel.service.n
    @NotNull
    public SharePanelFriendPageData g() {
        return this.f;
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void h(long r8) {
        Iterator<com.yy.hiyo.share.panel.friend.a> r0 = g().getFriendList().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        int r2 = r1 + 1;
        com.yy.hiyo.share.panel.friend.a r3 = r0.next();
        if (r3.e() != r8) goto L8;
        r3.g(true);
        g().getFriendList().set(r1, r3);
    L8:
        r1 = r2;
        goto L4
    }

    @Override // com.yy.hiyo.share.panel.service.n
    @NotNull
    public SharePanelRecentPageData i() {
        return this.c;
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void j(int r1) {
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void k() {
        if (com.yy.base.taskexecutor.u.O() == false) goto L18;
        RequestStatus r0 = i().getRecentRequestStatus();
        RequestStatus r1 = RequestStatus.IDLE;
        if (r0 != r1) goto L7;
    L10:
        long r2 = System.currentTimeMillis();
        if (i().getRecentRequestStatus() == r1) goto L13;
    L17:
        w(this, r2);
        i().setRecentRequestStatus(RequestStatus.LOADING);
        com.yy.base.logger.m.l("DefaultSharePanelInnerS", "loading recent list", new Object[0]);
        r.o().M(new GetRecentRecUserReq.Builder().page(new Page.Builder().snap(0L).offset(0L).limit(20L).build()).build(), new i(this));
        return;
    L13:
        if ((!i().getRecentList().isEmpty()) == false) goto L17;
        if ((s(this) + ((long) 300000)) <= r2) goto L17;
        return;
    L7:
        if (i().getRecentRequestStatus() == RequestStatus.LOADING_MORE) goto L10;
        if (i().getRecentRequestStatus() == RequestStatus.ERROR) goto L10;
        return;
    L18:
        com.yy.base.taskexecutor.u.W(new h(this));
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void l(@NotNull SharePanelPageId r2) {
        Intrinsics.checkNotNullParameter(r2, "pageId");
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        c().setPanelCurrentPageId(r2);
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new l(this, r2));
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void m() {
        if (com.yy.base.taskexecutor.u.O() == true) goto L5;
        com.yy.base.taskexecutor.u.W(new j(this));
        return;
    L5:
        if ((!c().getPanelPageIdList().isEmpty()) == true) goto L9;
        com.yy.base.event.kvo.list.a<SharePanelPageId> r0 = c().getPanelPageIdList();
        SharePanelPageId r4 = SharePanelPageId.RECENT;
        r0.addAll(kotlin.collections.r.p(new SharePanelPageId[]{r4, SharePanelPageId.FRIEND, SharePanelPageId.GROUP}));
        l(r4);
        return;
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void n() {
        if (com.yy.base.taskexecutor.u.O() == false) goto L15;
        RequestStatus r0 = p().getGroupRequestStatus();
        RequestStatus r1 = RequestStatus.LOADING;
        if (r0 != r1) goto L8;
        return;
    L8:
        if (p().getGroupRequestStatus() == RequestStatus.IDLE) goto L10;
    L14:
        v(this, System.currentTimeMillis());
        p().setGroupRequestStatus(r1);
        ((com.yy.hiyo.channel.base.l) t(this).U(com.yy.hiyo.channel.base.l.class)).s7(new g(this), true);
        return;
    L10:
        if ((!p().getGroupList().isEmpty()) == false) goto L14;
        if ((r(this) + ((long) 300000)) <= System.currentTimeMillis()) goto L14;
        return;
    L15:
        com.yy.base.taskexecutor.u.W(new f(this));
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void o(long r8) {
        Iterator<com.yy.hiyo.share.panel.recent.a> r0 = i().getRecentList().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        int r2 = r1 + 1;
        com.yy.hiyo.share.panel.recent.a r3 = r0.next();
        if (r3.d() != r8) goto L8;
        r3.g(true);
        i().getRecentList().set(r1, r3);
    L8:
        r1 = r2;
        goto L4
    }

    @Override // com.yy.hiyo.share.panel.service.n
    @NotNull
    public SharePanelGroupPageData p() {
        return this.g;
    }
}
