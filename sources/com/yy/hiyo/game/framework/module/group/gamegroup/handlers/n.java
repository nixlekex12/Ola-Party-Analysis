package com.yy.hiyo.game.framework.module.group.gamegroup.handlers;

import android.os.Message;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.ProtoAdapter;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GameGroupThemeMapData;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.appbase.unifyconfig.config.c5;
import com.yy.appbase.unifyconfig.config.j4;
import com.yy.base.utils.p1;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.NoticeResp;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.Channels;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.ClearNotice;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.CommonResp;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.CreateChannel;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.GameType;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.GroupApplyList;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.GroupIds;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.GroupInviteList;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.MyChannelList;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.MyJoinChannel;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.PullParams;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ClearNoticeReq;
import net.ihago.channel.srv.mgr.ClearNoticeRes;
import net.ihago.channel.srv.mgr.GetNoticeReq;
import net.ihago.channel.srv.mgr.GetNoticeRes;
import net.ihago.channel.srv.mgr.NoticeInviteType;
import net.ihago.channel.srv.mgr.NoticeItem;
import net.ihago.channel.srv.mgr.Notify;
import net.ihago.channel.srv.mgr.SetGameMsgEntryReq;
import net.ihago.channel.srv.mgr.SetGameMsgEntryRes;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import net.ihago.room.api.relationchainrrec.RecGroup4GamePageReq;
import net.ihago.room.api.relationchainrrec.RecGroup4GamePageRes;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c {

    public static final class a extends com.yy.hiyo.proto.callback.d<SetGameMsgEntryRes> {
        final /* synthetic */ n d;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e f;
        final /* synthetic */ boolean g;

        a(n r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2, boolean r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            this.d.l(this.f, r4, "clientTransToggle retryWhenError");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            this.d.l(this.f, 99999, "clientTransToggle retryWhenTimeout");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SetGameMsgEntryRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull SetGameMsgEntryRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            if (r.u(r5) == false) goto L17;
            String r1 = null;
            this.d.o(this.f, new CommonResp(0, null, 3, null));
            if (this.g == false) goto L11;
            com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "groups_passthrough_open");
            com.yy.hiyo.game.framework.module.group.g r8 = this.d.g();
            if (r8 == null) goto L16;
            GameInfo r9 = r8.l();
            if (r9 == null) goto L16;
        L15:
            r1 = r9.gid;
        L16:
            com.yy.yylite.commonbase.hiido.i.O(r6.p("gameid", r1));
            z.i().l(new y(com.yy.appbase.notify.a.I0));
            return;
        L11:
            r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "groups_passthrough_close");
            com.yy.hiyo.game.framework.module.group.g r10 = this.d.g();
            if (r10 == null) goto L16;
            r9 = r10.l();
            if (r9 == null) goto L16;
        L17:
            n r11 = this.d;
            com.yy.hiyo.game.framework.module.group.gamegroup.e r0 = this.f;
            int r2 = (int) r5;
            if (r7 != null) goto L20;
            r7 = "clientTransToggle code:" + r5;
        L20:
            r11.l(r0, r2, r7);
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.j.a {
        final /* synthetic */ n a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        b(n r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void a(int r5, @Nullable String r6, @Nullable Exception r7) {
            this.a.l(this.b, 10004, "onExtError,code:" + r5 + ", tips:" + r6 + ", exception:" + r7);
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void b(@Nullable Long r4) {
            this.a.l(this.b, 10004, "tips:onFamilyCreateFroze");
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void c(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "msgTip");
            this.a.l(this.b, 10001, "onFailByGroupNumLimit");
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void d(@Nullable com.yy.hiyo.channel.base.bean.create.a r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "msgTip");
            this.a.l(this.b, 10002, "onContainSensitiveWord");
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void e(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "msgTip");
            this.a.l(this.b, 10003, "onNoPermission");
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void f(@Nullable String r4) {
            this.a.l(this.b, 10007, "onVerify");
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void g(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "msgTip");
            this.a.l(this.b, 10005, "onNoUseOldVersion");
        }

        @Override // com.yy.hiyo.channel.base.service.j.a
        public void h(@Nullable ChannelDetailInfo r3) {
            this.a.o(this.b, r3);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<ClearNoticeRes> {
        final /* synthetic */ n d;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e f;

        c(n r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            this.d.l(this.f, r6, "retryWhenError " + r5);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            this.d.l(this.f, 99999, "retryWhenTimeout");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ClearNoticeRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ClearNoticeRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (r.u(r4) == false) goto L5;
            this.d.o(this.f, new CommonResp(0, null, 3, null));
            return;
        L5:
            n r5 = this.d;
            com.yy.hiyo.game.framework.module.group.gamegroup.e r0 = this.f;
            int r7 = (int) r4;
            if (r6 != null) goto L8;
            r6 = "deleteChannelNotice error";
        L8:
            r5.l(r0, r7, r6);
        }
    }

    public static final class d implements com.yy.appbase.callback.b<NoticeResp> {
        final /* synthetic */ n a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        d(n r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(NoticeResp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            this.a.l(this.b, 10120, "getChannelNotice onFail, code:" + r4 + ", msg:" + r5);
        }

        public void a(@Nullable NoticeResp r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.o(this.b, r2);
        }
    }

    @SourceDebugExtension
    public static final class e extends com.yy.hiyo.proto.callback.d<GetNoticeRes> {
        final /* synthetic */ n d;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e f;

        @SourceDebugExtension
        public static final class a implements com.yy.appbase.callback.b<List<? extends com.yy.hiyo.channel.base.bean.q>> {
            final /* synthetic */ GetNoticeRes a;
            final /* synthetic */ n b;
            final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e c;

            a(GetNoticeRes r1, n r2, com.yy.hiyo.game.framework.module.group.gamegroup.e r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(List<? extends com.yy.hiyo.channel.base.bean.q> r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
                Intrinsics.checkNotNullParameter(r4, "ext");
                n r5 = this.b;
                com.yy.hiyo.game.framework.module.group.gamegroup.e r0 = this.c;
                if (r3 != null) goto L5;
                r3 = "";
            L5:
                r5.l(r0, r2, r3);
            }

            public void a(@Nullable List<? extends com.yy.hiyo.channel.base.bean.q> r11, @NotNull Object... r12) {
                Intrinsics.checkNotNullParameter(r12, "ext");
                PullParams r13 = new PullParams(0, 0, 0, 7, null);
                Page r0 = this.a.page;
                Long r1 = r0.total;
                Intrinsics.checkNotNullExpressionValue(r1, "total");
                r13.setTotal(r1.longValue());
                Long r2 = r0.snap;
                Intrinsics.checkNotNullExpressionValue(r2, "snap");
                r13.setSnap(r2.longValue());
                Long r3 = r0.offset;
                Intrinsics.checkNotNullExpressionValue(r3, "offset");
                r13.setOffset(r3.longValue());
                n r4 = this.b;
                com.yy.hiyo.game.framework.module.group.gamegroup.e r5 = this.c;
                ArrayList r6 = null;
                if (r11 == null) goto L14;
                ArrayList r7 = new ArrayList();
                Iterator<T> r14 = r11.iterator();
            L6:
                if (r14.hasNext() == false) goto L13;
                com.yy.hiyo.channel.base.bean.q.a r8 = ((com.yy.hiyo.channel.base.bean.q) r14.next()).c;
                if (r8 == null) goto L10;
                NotifyDataDefine.JoinApply r9 = r8.H;
            L11:
                if (r9 == null) goto L6;
                r7.add(r9);
                goto L6
            L10:
                r9 = null;
                goto L11
            L13:
                r6 = r7;
            L14:
                r4.o(r5, new GroupApplyList(r6, r13));
            }
        }

        e(n r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            n r5 = this.d;
            com.yy.hiyo.game.framework.module.group.gamegroup.e r0 = this.f;
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            r5.l(r0, r4, r3);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            this.d.l(this.f, 99999, "getGameTypeChannelApplyList retryWhenError");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetNoticeRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetNoticeRes r11, long r12, @Nullable String r14) {
            Intrinsics.checkNotNullParameter(r11, CrashHianalyticsData.MESSAGE);
            super.l(r11, r12, r14);
            if (r.u(r12) == false) goto L17;
            List<NoticeItem> r13 = r11.items;
            ArrayList<Notify> r15 = new ArrayList();
            if (com.yy.base.utils.r.f(r13) == false) goto L19;
            this.d.o(this.f, new GroupApplyList(new ArrayList(), new PullParams(0, 0, 0, 7, null)));
            return;
        L19:
            Intrinsics.checkNotNullExpressionValue(r13, "noticeItem");     // Catch: Exception -> L14
            ArrayList r16 = new ArrayList(kotlin.collections.r.w(r13, 10));     // Catch: Exception -> L14
            Iterator<T> r17 = r13.iterator();     // Catch: Exception -> L14
        L10:
            if (r17.hasNext() == false) goto L12;
            NoticeItem r0 = (NoticeItem) r17.next();     // Catch: Exception -> L14
            ProtoAdapter<Notify> r1 = Notify.ADAPTER;     // Catch: Exception -> L14
            ByteString r2 = r0.payload;     // Catch: Exception -> L14
            Intrinsics.checkNotNullExpressionValue(r2, "it.payload");     // Catch: Exception -> L14
            r16.add(r1.decode(r2));     // Catch: Exception -> L14
            goto L10
        L12:
            r15.addAll(r16);     // Catch: Exception -> L14
        L16:
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).op(r15, new a(r11, this.d, this.f));
            return;
        L14:
            e = move-exception;
            com.yy.base.featurelog.d.b("FTChannelNotice", "getGameTypeChannelApplyList error:%s", new Object[]{e.toString()});
            goto L16
        L17:
            this.d.l(this.f, (int) r12, "getGameTypeChannelApplyList resp error");
        }
    }

    @SourceDebugExtension
    public static final class f extends com.yy.hiyo.proto.callback.d<GetNoticeRes> {
        final /* synthetic */ n d;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e f;

        @SourceDebugExtension
        public static final class a implements com.yy.appbase.callback.b<List<? extends com.yy.hiyo.channel.base.bean.q>> {
            final /* synthetic */ GetNoticeRes a;
            final /* synthetic */ n b;
            final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e c;

            a(GetNoticeRes r1, n r2, com.yy.hiyo.game.framework.module.group.gamegroup.e r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(List<? extends com.yy.hiyo.channel.base.bean.q> r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
                Intrinsics.checkNotNullParameter(r4, "ext");
                n r5 = this.b;
                com.yy.hiyo.game.framework.module.group.gamegroup.e r0 = this.c;
                if (r3 != null) goto L5;
                r3 = "";
            L5:
                r5.l(r0, r2, r3);
            }

            public void a(@Nullable List<? extends com.yy.hiyo.channel.base.bean.q> r11, @NotNull Object... r12) {
                Intrinsics.checkNotNullParameter(r12, "ext");
                PullParams r13 = new PullParams(0, 0, 0, 7, null);
                Page r0 = this.a.page;
                Long r1 = r0.total;
                Intrinsics.checkNotNullExpressionValue(r1, "total");
                r13.setTotal(r1.longValue());
                Long r2 = r0.snap;
                Intrinsics.checkNotNullExpressionValue(r2, "snap");
                r13.setSnap(r2.longValue());
                Long r3 = r0.offset;
                Intrinsics.checkNotNullExpressionValue(r3, "offset");
                r13.setOffset(r3.longValue());
                n r4 = this.b;
                com.yy.hiyo.game.framework.module.group.gamegroup.e r5 = this.c;
                ArrayList r6 = null;
                if (r11 == null) goto L14;
                ArrayList r7 = new ArrayList();
                Iterator<T> r14 = r11.iterator();
            L6:
                if (r14.hasNext() == false) goto L13;
                com.yy.hiyo.channel.base.bean.q.a r8 = ((com.yy.hiyo.channel.base.bean.q) r14.next()).c;
                if (r8 == null) goto L10;
                NotifyDataDefine.SetRole r9 = r8.f928J;
            L11:
                if (r9 == null) goto L6;
                r7.add(r9);
                goto L6
            L10:
                r9 = null;
                goto L11
            L13:
                r6 = r7;
            L14:
                r4.o(r5, new GroupInviteList(r6, r13));
            }
        }

        f(n r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            n r5 = this.d;
            com.yy.hiyo.game.framework.module.group.gamegroup.e r0 = this.f;
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            r5.l(r0, r4, r3);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            this.d.l(this.f, 99999, "getGameTypeChannelInviteList retryWhenError");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetNoticeRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetNoticeRes r11, long r12, @Nullable String r14) {
            Intrinsics.checkNotNullParameter(r11, CrashHianalyticsData.MESSAGE);
            super.l(r11, r12, r14);
            if (r.u(r12) == false) goto L17;
            List<NoticeItem> r13 = r11.items;
            ArrayList<Notify> r15 = new ArrayList();
            if (com.yy.base.utils.r.f(r13) == false) goto L19;
            this.d.o(this.f, new GroupInviteList(new ArrayList(), new PullParams(0, 0, 0, 7, null)));
            return;
        L19:
            Intrinsics.checkNotNullExpressionValue(r13, "noticeItem");     // Catch: Exception -> L14
            ArrayList r16 = new ArrayList(kotlin.collections.r.w(r13, 10));     // Catch: Exception -> L14
            Iterator<T> r17 = r13.iterator();     // Catch: Exception -> L14
        L10:
            if (r17.hasNext() == false) goto L12;
            NoticeItem r0 = (NoticeItem) r17.next();     // Catch: Exception -> L14
            ProtoAdapter<Notify> r1 = Notify.ADAPTER;     // Catch: Exception -> L14
            ByteString r2 = r0.payload;     // Catch: Exception -> L14
            Intrinsics.checkNotNullExpressionValue(r2, "it.payload");     // Catch: Exception -> L14
            r16.add(r1.decode(r2));     // Catch: Exception -> L14
            goto L10
        L12:
            r15.addAll(r16);     // Catch: Exception -> L14
        L16:
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).op(r15, new a(r11, this.d, this.f));
            return;
        L14:
            e = move-exception;
            com.yy.base.featurelog.d.b("FTChannelNotice", "getGameTypeChannelInviteList error:%s", new Object[]{e.toString()});
            goto L16
        L17:
            this.d.l(this.f, (int) r12, "getGameTypeChannelInviteList resp error");
        }
    }

    @SourceDebugExtension
    public static final class g implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ n a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        g(n r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r5, @Nullable Exception r6) {
            this.a.l(this.b, 10041, "getMyJoinChannel onError code:" + r5 + ", e:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r12) {
            ArrayList r0 = new ArrayList();
            if (r12 == null) goto L8;
            Iterator<T> r13 = r12.iterator();
        L6:
            if (r13.hasNext() == false) goto L8;
            MyJoinChannelItem r1 = (MyJoinChannelItem) r13.next();
            String r3 = r1.cid;
            Intrinsics.checkNotNullExpressionValue(r3, "it.cid");
            String r4 = r1.name;
            Intrinsics.checkNotNullExpressionValue(r4, "it.name");
            String r5 = r1.channelAvatar;
            Intrinsics.checkNotNullExpressionValue(r5, "it.channelAvatar");
            r0.add(new MyJoinChannel(r3, r4, r5, r1.transClient, 0, 16, null));
        L8:
            this.a.o(this.b, new MyChannelList(r0));
        }
    }

    @SourceDebugExtension
    public static final class h implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ n a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;
        final /* synthetic */ String c;

        h(n r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r5, @Nullable Exception r6) {
            this.a.l(this.b, 10041, "getMyJoinChannel onError code:" + r5 + ", e:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r10) {
            ArrayList r0 = new ArrayList();
            ArrayList r1 = null;
            if (r10 == null) goto L14;
            String r2 = this.c;
            ArrayList r3 = new ArrayList();
            Iterator<T> r11 = r10.iterator();
        L6:
            if (r11.hasNext() == false) goto L13;
            MyJoinChannelItem r4 = (MyJoinChannelItem) r11.next();
            if (p1.m(r2, r4.indieGameId) == true) goto L11;
            r4 = null;
        L11:
            if (r4 == null) goto L6;
            r3.add(r4);
            goto L6
        L13:
            r1 = r3;
        L14:
            if (r1 == null) goto L19;
            Iterator r12 = r1.iterator();
        L17:
            if (r12.hasNext() == false) goto L19;
            MyJoinChannelItem r5 = (MyJoinChannelItem) r12.next();
            String r6 = r5.cid;
            Intrinsics.checkNotNullExpressionValue(r6, "it.cid");
            String r7 = r5.name;
            Intrinsics.checkNotNullExpressionValue(r7, "it.name");
            String r8 = r5.channelAvatar;
            Intrinsics.checkNotNullExpressionValue(r8, "it.channelAvatar");
            r0.add(new MyJoinChannel(r6, r7, r8, r5.transClient, (int) r5.roleCount));
        L19:
            this.a.o(this.b, new MyChannelList(r0));
        }
    }

    @SourceDebugExtension
    public static final class i extends com.yy.hiyo.proto.callback.d<RecGroup4GamePageRes> {
        final /* synthetic */ n d;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e f;

        i(n r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            com.yy.base.logger.m.l("GGTAG_BaseGroupHandler", "retryWhenError canRetry = " + r3 + " , reason = " + r4 + " , code = " + r5, new Object[0]);
            this.d.l(this.f, r5, "getSuggestedGameTypeChannels retryWhenError");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("GGTAG_BaseGroupHandler", "retryWhenTimeout canRetry = " + r5, new Object[0]);
            this.d.l(this.f, 99999, "getSuggestedGameTypeChannels retryWhenError");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(RecGroup4GamePageRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull RecGroup4GamePageRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            if (r.u(r5) == false) goto L9;
            List<GroupInfo> r6 = r4.groups;
            Intrinsics.checkNotNullExpressionValue(r6, "message.groups");
            ArrayList r8 = new ArrayList(kotlin.collections.r.w(r6, 10));
            Iterator<T> r9 = r6.iterator();
        L6:
            if (r9.hasNext() == false) goto L8;
            GroupInfo r10 = (GroupInfo) r9.next();
            com.yy.hiyo.channel.base.utils.b r11 = com.yy.hiyo.channel.base.utils.b.a;
            Intrinsics.checkNotNullExpressionValue(r10, "it");
            r8.add(r11.b(r10));
            goto L6
        L8:
            this.d.o(this.f, new Channels(r8));
            return;
        L9:
            n r12 = this.d;
            com.yy.hiyo.game.framework.module.group.gamegroup.e r0 = this.f;
            int r1 = (int) r5;
            if (r7 != null) goto L12;
            r7 = "getSuggestedGameTypeChannels code:" + r5;
        L12:
            r12.l(r0, r1, r7);
        }
    }

    public n() {
    }

    private final void A(String r3, com.yy.hiyo.game.framework.module.group.gamegroup.e r4) {
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).zu(new g(this, r4), true, new m(this));
    }

    private static final Boolean B(n r3, MyJoinChannelItem r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (Intrinsics.c(r4.source, "hago.game") == false) goto L22;
        String r0 = r4.indieGameId;
        com.yy.hiyo.game.framework.module.group.g r1 = r3.g();
        String r2 = null;
        if (r1 == null) goto L9;
        GameInfo r5 = r1.l();
        if (r5 == null) goto L9;
        String r6 = r5.gid;
    L11:
        if (Intrinsics.c(r0, r6) == false) goto L13;
    L21:
        boolean r7 = true;
    L24:
        return Boolean.valueOf(r7);
    L13:
        if (p1.E(r4.indieGameId) == false) goto L22;
        com.yy.hiyo.game.framework.module.group.g r8 = r3.g();
        if (r8 == null) goto L20;
        GameInfo r9 = r8.l();
        if (r9 == null) goto L20;
        r2 = r9.gid;
    L20:
        if (Intrinsics.c("diaoyu_dl", r2) == false) goto L22;
    L9:
        r6 = null;
    L22:
        r7 = false;
        goto L24
    }

    private final void C(String r4, com.yy.hiyo.game.framework.module.group.gamegroup.e r5) {
        com.yy.hiyo.game.framework.module.group.g r6 = g();
        if (r6 == null) goto L7;
        GameInfo r7 = r6.l();
        if (r7 == null) goto L7;
        String r8 = r7.getGid();
    L8:
        if (r8 != null) goto L10;
        r8 = "";
    L10:
        com.yy.base.logger.m.l("GGTAG_BaseGroupHandler", "getMyJoinedGameTypeChannels gid:" + r8, new Object[0]);
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).zu(new h(this, r5, r8), true, new l());
        return;
    L7:
        r8 = null;
        goto L8
    }

    private static final Boolean D(MyJoinChannelItem r1) {
        return Boolean.valueOf(Intrinsics.c(r1.source, "hago.indiegame"));
    }

    private final void E(String r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
        F(r2);
    }

    private final void F(com.yy.hiyo.game.framework.module.group.gamegroup.e r11) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROUP_CHAT_CLASSIFICATION);
        int r3 = 0;
        if ((r0 instanceof c5) == false) goto L25;
        List<GroupChatClassificationData> r1 = ((c5) r0).a();
        if (com.yy.base.utils.r.f(r1) == true) goto L25;
        Intrinsics.e(r1);
        Iterator<GroupChatClassificationData> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L25;
        GroupChatClassificationData r4 = r2.next();
        Intrinsics.e(r4);
        if (r4.getId() != 3) goto L8;
        List<GroupChatClassificationData> r5 = r4.getSubClassification();
        if (com.yy.base.utils.r.f(r5) == true) goto L25;
        Intrinsics.e(r5);
        Iterator<GroupChatClassificationData> r6 = r5.iterator();
    L15:
        if (r6.hasNext() == false) goto L25;
        GroupChatClassificationData r7 = r6.next();
        com.yy.hiyo.game.framework.module.group.g r8 = g();
        if (r8 == null) goto L21;
        GameInfo r9 = r8.l();
        if (r9 == null) goto L21;
        String r10 = r9.gid;
    L22:
        Intrinsics.e(r7);
        if (Intrinsics.c(r10, r7.getGameId()) == false) goto L15;
        r3 = r7.getId();
    L21:
        r10 = null;
    L25:
        RecGroup4GamePageReq.Builder r12 = new RecGroup4GamePageReq.Builder();
        r12.page = new Page(0L, 0L, 100L, 0L);
        r12.first_type = 3;
        r12.second_type = r3;
        com.yy.hiyo.game.framework.module.group.g r13 = g();
        if (r13 == null) goto L31;
        GameInfo r14 = r13.l();
        if (r14 == null) goto L31;
        String r15 = r14.gid;
        if (r15 == null) goto L31;
    L32:
        r12.game_id = r15;
        r.o().M(r12.build(), new i(this, r11));
        return;
    L31:
        r15 = "";
        goto L32
    }

    private final void G(String r2, com.yy.hiyo.game.framework.module.group.gamegroup.e r3) {
        ArrayList r4 = new ArrayList();
        com.yy.hiyo.game.framework.module.group.g r0 = g();
        if (r0 == null) goto L6;
        String r1 = r0.a();
        if (r1 == null) goto L6;
    L7:
        r4.add(r1);
        o(r3, new GroupIds(r4));
        return;
    L6:
        r1 = "";
        goto L7
    }

    private final void H(String r4, com.yy.hiyo.game.framework.module.group.gamegroup.e r5) {
        Message r6 = Message.obtain();
        r6.what = com.yy.appbase.a.d.G;
        com.yy.hiyo.channel.base.bean.create.a r0 = com.yy.hiyo.channel.base.bean.create.a.b("", 19);
        r0.t = 15;
        String r7 = ((GameType) com.yy.base.utils.json.a.j(r4, GameType.class)).getGameType();
        com.yy.hiyo.game.framework.module.group.g r1 = g();
        if (r1 == null) goto L7;
        GameInfo r2 = r1.l();
        if (r2 == null) goto L7;
        String r3 = r2.getGid();
    L9:
        if (p1.G(r3) == false) goto L11;
        r7 = r3;
    L11:
        r0.L = r7;
        r0.v = "hago.indiegame";
        r6.obj = r0;
        v.r().v(r6);
        return;
    L7:
        r3 = null;
        goto L9
    }

    public static /* synthetic */ Boolean s(n r0, MyJoinChannelItem r1) {
        return B(r0, r1);
    }

    public static /* synthetic */ Boolean t(MyJoinChannelItem r0) {
        return D(r0);
    }

    private final void u(String r4, com.yy.hiyo.game.framework.module.group.gamegroup.e r5) {
        boolean r6 = com.yy.base.utils.json.a.f(r4).optBoolean("toggle", false);
        SetGameMsgEntryReq r0 = new SetGameMsgEntryReq.Builder().cid(r5.b()).open(Boolean.valueOf(r6)).build();
        r.o().M(r0, new a(this, r5, r6));
    }

    private final void v(String r8, com.yy.hiyo.game.framework.module.group.gamegroup.e r9) {
        CreateChannel r10 = (CreateChannel) com.yy.base.utils.json.a.j(r8, CreateChannel.class);
        com.yy.hiyo.channel.base.bean.create.a r11 = new com.yy.hiyo.channel.base.bean.create.a.C1206a().p(1).m(r10.getName()).a(r10.getAvatarUrl()).o("hago.game").b(r10.getBeRoleMode()).c();
        com.yy.hiyo.game.framework.module.group.g r0 = g();
        if (r0 == null) goto L8;
        GameInfo r1 = r0.l();
        if (r1 == null) goto L8;
        String r2 = r1.getGid();
        if (r2 == null) goto L8;
    L9:
        r11.L = r2;
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_GROUP_THEME_MAP);
        Object r4 = null;
        if ((r3 instanceof j4) == false) goto L12;
        j4 r5 = (j4) r3;
    L13:
        if (r5 == null) goto L38;
        List<GameGroupThemeMapData> r6 = r5.a();
        if (r6 == null) goto L38;
        Iterator<T> r7 = r6.iterator();
    L18:
        if (r7.hasNext() == false) goto L35;
        Object r12 = r7.next();
        GameGroupThemeMapData r13 = (GameGroupThemeMapData) r12;
        if (r13.isValid() == false) goto L32;
        com.yy.hiyo.game.framework.module.group.g r14 = g();
        if (r14 == null) goto L26;
        GameInfo r15 = r14.l();
        if (r15 == null) goto L26;
        String r16 = r15.getGid();
    L27:
        if (r16 != null) goto L30;
        r16 = "";
    L30:
        if (Intrinsics.c(r16, r13.getGameId()) == false) goto L32;
        boolean r17 = true;
    L33:
        if (r17 == false) goto L18;
        r4 = r12;
    L26:
        r16 = null;
    L32:
        r17 = false;
    L35:
        GameGroupThemeMapData r18 = (GameGroupThemeMapData) r4;
        if (r18 == null) goto L38;
        r11.C = r18.getFirstThemeId();
        r11.D = r18.getSecondThemeId();
    L38:
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).Pj(r11, new b(this, r9));
        return;
    L12:
        r5 = null;
    L8:
        r2 = "";
        goto L9
    }

    private final void w(String r4, com.yy.hiyo.game.framework.module.group.gamegroup.e r5) {
        ClearNotice r6 = (ClearNotice) com.yy.base.utils.json.a.j(r4, ClearNotice.class);
        ClearNoticeReq r7 = new ClearNoticeReq.Builder().min_seqid(Long.valueOf(r6.getMinSeqId())).max_seqid(Long.valueOf(r6.getMaxSeqId())).build();
        r.o().M(r7, new c(this, r5));
    }

    private final void x(String r10, com.yy.hiyo.game.framework.module.group.gamegroup.e r11) {
        PullParams r12 = (PullParams) com.yy.base.utils.json.a.j(r10, PullParams.class);
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L6;
        r1.pJ(r12.getOffset(), r12.getNum(), r12.getSnap(), new d(this, r11));
        return;
    }

    private final void y(String r5, com.yy.hiyo.game.framework.module.group.gamegroup.e r6) {
        com.yy.hiyo.game.framework.module.group.g r0 = g();
        if (r0 == null) goto L7;
        GameInfo r1 = r0.l();
        if (r1 == null) goto L7;
        String r2 = r1.gid;
    L8:
        if (r2 != null) goto L10;
        r2 = "";
    L10:
        PullParams r7 = (PullParams) com.yy.base.utils.json.a.j(r5, PullParams.class);
        com.yy.base.logger.m.l("GGTAG_BaseGroupHandler", "getGameTypeChannelApplyList gid:" + r2 + ", parseJson:" + r7, new Object[0]);
        r.o().M(new GetNoticeReq.Builder().gameid(r2).source("hago.indiegame").page(new Page.Builder().limit(Long.valueOf(r7.getNum())).offset(Long.valueOf(r7.getOffset())).snap(Long.valueOf(r7.getSnap())).build()).invite_type(Integer.valueOf(NoticeInviteType.NIT_SELF_APPLY.getValue())).build(), new e(this, r6));
        return;
    L7:
        r2 = null;
        goto L8
    }

    private final void z(String r5, com.yy.hiyo.game.framework.module.group.gamegroup.e r6) {
        com.yy.hiyo.game.framework.module.group.g r0 = g();
        if (r0 == null) goto L7;
        GameInfo r1 = r0.l();
        if (r1 == null) goto L7;
        String r2 = r1.gid;
    L8:
        if (r2 != null) goto L10;
        r2 = "";
    L10:
        PullParams r7 = (PullParams) com.yy.base.utils.json.a.j(r5, PullParams.class);
        com.yy.base.logger.m.l("GGTAG_BaseGroupHandler", "getGameTypeChannelApplyList gid:" + r2 + ", parseJson:" + r7, new Object[0]);
        r.o().M(new GetNoticeReq.Builder().gameid(r2).source("hago.indiegame").page(new Page.Builder().limit(Long.valueOf(r7.getNum())).offset(Long.valueOf(r7.getOffset())).snap(Long.valueOf(r7.getSnap())).build()).invite_type(Integer.valueOf(NoticeInviteType.NIT_INVITED.getValue())).build(), new f(this, r6));
        return;
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void k(@NotNull HashSet<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "mHandlerUris");
        r2.add("createChannel");
        r2.add("getMyJoinedChannel");
        r2.add("getWorldGroupId");
        r2.add("getChannelApplyList");
        r2.add("openCreateChannelPage");
        r2.add("getSuggestedGameTypeChannels");
        r2.add("getMyJoinedGameTypeChannels");
        r2.add("getGameTypeChannelApplyList");
        r2.add("getGameTypeChannelInviteList");
        r2.add("deleteChannelNotice");
        r2.add("clientTransToggle");
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void r(@Nullable String r2, @Nullable String r3, @NotNull com.yy.hiyo.game.framework.module.group.gamegroup.e r4) {
        Intrinsics.checkNotNullParameter(r4, "groupRequestHandler");
        if (r2 != null) goto L5;
        return;
    L5:
        switch(r2.hashCode()) {
            case -1929625889: goto L48;
            case -1874845076: goto L44;
            case -1390175413: goto L40;
            case -1309499289: goto L36;
            case -685974041: goto L32;
            case -601996040: goto L28;
            case -504454530: goto L24;
            case 419689297: goto L20;
            case 542468297: goto L16;
            case 980521224: goto L12;
            case 985098704: goto L8;
            default: goto L63;
        };
    L63:
        return;
    L8:
        if (r2.equals("deleteChannelNotice") == false) goto L64;
        w(r3, r4);
        return;
    L64:
        return;
    L12:
        if (r2.equals("getGameTypeChannelInviteList") == false) goto L65;
        z(r3, r4);
        return;
    L65:
        return;
    L16:
        if (r2.equals("getSuggestedGameTypeChannels") == false) goto L66;
        E(r3, r4);
        return;
    L66:
        return;
    L20:
        if (r2.equals("clientTransToggle") == false) goto L67;
        u(r3, r4);
        return;
    L67:
        return;
    L24:
        if (r2.equals("getWorldGroupId") == false) goto L68;
        G(r3, r4);
        return;
    L68:
        return;
    L28:
        if (r2.equals("getMyJoinedChannel") == false) goto L69;
        A(r3, r4);
        return;
    L69:
        return;
    L32:
        if (r2.equals("getMyJoinedGameTypeChannels") == false) goto L70;
        C(r3, r4);
        return;
    L70:
        return;
    L36:
        if (r2.equals("createChannel") == false) goto L71;
        v(r3, r4);
        return;
    L71:
        return;
    L40:
        if (r2.equals("getGameTypeChannelApplyList") == false) goto L72;
        y(r3, r4);
        return;
    L72:
        return;
    L44:
        if (r2.equals("openCreateChannelPage") == false) goto L73;
        H(r3, r4);
        return;
    L73:
        return;
    L48:
        if (r2.equals("getChannelApplyList") == false) goto L74;
        x(r3, r4);
        return;
    }
}
