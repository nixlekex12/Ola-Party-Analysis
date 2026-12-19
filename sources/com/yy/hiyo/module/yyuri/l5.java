package com.yy.hiyo.module.yyuri;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.deeplink.DeepLinkReportManager;
import com.yy.appbase.deeplink.InnerDLSource;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import com.yy.appbase.deeplink.data.DeepLinkChannelParam;
import com.yy.appbase.deeplink.data.DeepLinkParam;
import com.yy.appbase.deeplink.data.SingleGameLinkParam;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.home.DiscoverPageType;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.service.home.PlayTabType;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.app.ServiceManager;
import com.yy.hiyo.bbs.base.PostDefine$PublishType;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.service.RecommendChannel;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.channelgame.IRoomGameListCallback;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.base.teamgame.TeamInviteResCodeHelper;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.home.base.startup.StartUpBridgeHelper;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.newchannellist.TabType;
import com.yy.hiyo.teamup.list.bean.Game;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.hiyo.wallet.base.floatplay.FloatPlayType;
import com.yy.hiyo.wallet.base.floatplay.FromSource;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.webwindow.WebDialogStyleParam;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import net.ihago.channel.srv.edge.GetInviteLinkValidReq;
import net.ihago.channel.srv.edge.GetInviteLinkValidRes;
import net.ihago.channel.srv.mgr.ChannelStatus;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes8.dex */
public class l5 extends UriMatcherDelegate implements com.yy.appbase.deeplink.g {
    private Pair<Uri, Object> c;
    private int d;
    private final Runnable e;
    private final com.yy.hiyo.game.service.callback.u f;

    class a implements com.yy.appbase.callback.b<ChannelStatus> {
        final /* synthetic */ Uri a;
        final /* synthetic */ Object b;
        final /* synthetic */ String c;
        final /* synthetic */ long d;
        final /* synthetic */ l5 f;

        a(l5 r1, Uri r2, Object r3, String r4, long r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(ChannelStatus r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            l5.s2(this.f, this.a, "", this.b);
        }

        public void a(ChannelStatus r6, Object... r7) {
            com.yy.base.logger.m.l("UriHandleDelegate", "toAnchorLiveChannel: " + r6, new Object[0]);
            l5 r8 = this.f;
            Uri r1 = this.a;
            if (r6 != null) goto L5;
            String r3 = "";
        L6:
            l5.s2(r8, r1, r3, this.b);
            if (r6 != null) goto L9;
            return;
        L9:
            String r9 = r6.cid;
            if (TextUtils.isEmpty(r9) == false) goto L12;
            com.yy.base.logger.m.l("UriHandleDelegate", "toAnchorLiveChannel: uid  = $s not in his room! to profile", new Object[]{this.c});
            l5.t2(this.f, this.a, null);
            l5.w2(this.f, this.d);
            return;
        L12:
            Message r10 = Message.obtain();
            r10.what = com.yy.framework.core.d.OPEN_VOICE_ROOM_BY_DEEPLINK;
            String r0 = this.a.getQueryParameter("ddl_source");
            Bundle r2 = new Bundle();
            if (r0 == null) goto L15;
            r2.putString("ddl_source", r0);
        L15:
            r2.putString("roomId", r9);
            r2.putParcelable("uri", this.a);
            r10.setData(r2);
            l5.x2(this.f, r10);
            return;
        L5:
            r3 = r6.cid;
            goto L6
        }
    }

    class a0 implements Runnable {
        final /* synthetic */ DiscoverPageType a;
        final /* synthetic */ String b;
        final /* synthetic */ l5 c;

        a0(l5 r1, DiscoverPageType r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void a(com.yy.hiyo.newhome.v5.d r0) {
            b(r0);
        }

        private static /* synthetic */ void b(com.yy.hiyo.newhome.v5.d r1) {
            r1.mJ(null);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != DiscoverPageType.SQUARE) goto L5;
            Message r0 = Message.obtain();
            r0.what = com.yy.framework.core.d.OPEN_ME_SQUARE_PAGE;
            r0.arg1 = "1".equals(this.b) ? 1 : 0;
            com.yy.framework.core.v.r().v(r0);
            return;
        L5:
            ServiceManagerProxy.d().d(com.yy.hiyo.newhome.v5.d.class, new n5());
        }
    }

    class b implements IRoomGameListCallback {
        final /* synthetic */ com.yy.hiyo.game.service.i a;
        final /* synthetic */ String b;
        final /* synthetic */ Uri c;
        final /* synthetic */ int d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;
        final /* synthetic */ String j;
        final /* synthetic */ l5 k;

        b(l5 r1, com.yy.hiyo.game.service.i r2, String r3, Uri r4, int r5, String r6, String r7, String r8, String r9, String r10, String r11) {
            this.k = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
            this.h = r9;
            this.i = r10;
            this.j = r11;
        }

        @Override // com.yy.hiyo.game.base.channelgame.IRoomGameListCallback
        public void onSuccess(int r11) {
            GameInfo r12 = this.a.getGameInfoByIdWithType(this.b, GameInfoSource.VOICE_ROOM);
            if (r12 != null) goto L5;
            r12 = this.a.getGameInfoByIdWithType(this.b, GameInfoSource.IN_VOICE_ROOM);
        L5:
            GameInfo r2 = r12;
            if (r2 == null) goto L8;
            l5.y2(this.k, this.c, r2, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
            return;
        L8:
            com.yy.base.logger.m.d("UriHandleDelegate", "callback can not find game: %s", new Object[]{this.b});
        }
    }

    class b0 implements Runnable {
        final /* synthetic */ l5 a;

        b0(l5 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.newhome.v5.d r0 = (com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
            if (r0 == null) goto L5;
            r0.mJ(null);
            return;
        L5:
            com.yy.base.logger.m.d("UriHandleDelegate", "openBbsSquare service is null", new Object[0]);
        }
    }

    class c implements com.yy.hiyo.game.service.callback.m {
        final /* synthetic */ Uri a;
        final /* synthetic */ String b;
        final /* synthetic */ l5 c;

        c(l5 r1, Uri r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.game.service.callback.m
        public void a(GameInfo r2, com.yy.hiyo.game.service.bean.j r3) {
            l5.z2(this.c, this.a, this.b);
        }
    }

    class c0 implements com.yy.hiyo.bbs.base.callback.g {
        final /* synthetic */ HashMap a;
        final /* synthetic */ Message b;
        final /* synthetic */ l5 c;

        c0(l5 r1, HashMap r2, Message r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void a(@NotNull TagBean r3) {
            this.a.put(RemoteMessageConst.Notification.TAG, r3);
            l5.x2(this.c, this.b);
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void onError() {
            l5.x2(this.c, this.b);
        }
    }

    class d implements Runnable {
        final /* synthetic */ l5 a;

        d(l5 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("UriHandleDelegate", "timeout mPendingJumpGameUri： %s, retryJumpGameCount: %d", new Object[]{l5.A2(this.a), Integer.valueOf(l5.B2(this.a))});
            if (l5.B2(this.a) >= 3) goto L6;
            l5.C2(this.a);
            l5.D2(this.a);
            return;
        }
    }

    class e implements com.yy.hiyo.game.service.callback.u {
        final /* synthetic */ l5 a;

        e(l5 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.callback.u
        public void j2(GameInfoSource r1, List<GameInfo> r2) {
            l5.D2(this.a);
        }
    }

    class f implements Runnable {
        final /* synthetic */ com.yy.hiyo.gamelist.base.service.b a;
        final /* synthetic */ String b;
        final /* synthetic */ Uri c;
        final /* synthetic */ l5 d;

        f(l5 r1, com.yy.hiyo.gamelist.base.service.b r2, String r3, Uri r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        private void a() {
            com.yy.base.logger.m.l("UriHandleDelegate", "homeGameTab: switchTab", new Object[0]);
            Iterator<com.yy.hiyo.gamelist.base.service.e> r1 = this.a.M().getTabs().iterator();
        L4:
            if (r1.hasNext() == false) goto L8;
            com.yy.hiyo.gamelist.base.service.e r3 = r1.next();
            if (r3.d().equals(this.b) == false) goto L4;
        L9:
            com.yy.hiyo.gamelist.base.service.e r5 = r3;
            com.yy.base.logger.m.l("UriHandleDelegate", "homeGameTab: " + r5, new Object[0]);
            if (r5 == null) goto L16;
            this.a.M().setSwitchToTab(new com.yy.hiyo.gamelist.base.service.c(r5, false, this.c.getQueryParameter("h5_param"), System.currentTimeMillis()));
            return;
        L16:
            return;
        L8:
            r3 = null;
            goto L9
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.base.utils.r.f(this.a.M().getTabs()) == true) goto L5;
            a();
            return;
        L5:
            com.yy.base.logger.m.w("UriHandleDelegate", "homeGameTab: tabs is empty, delay check 1s ...", new Object[0]);
            com.yy.base.taskexecutor.u.X(this, 500);
        }
    }

    class g implements Runnable {
        final /* synthetic */ l5 a;

        g(l5 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.q(com.yy.base.g.b, com.yy.base.utils.x0.k(R.string.game_invalid), CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        }
    }

    class h implements com.yy.hiyo.game.service.callback.k {
        final /* synthetic */ GameMessageModel a;
        final /* synthetic */ com.yy.hiyo.game.service.j b;
        final /* synthetic */ int c;
        final /* synthetic */ l5 d;

        h(l5 r1, GameMessageModel r2, com.yy.hiyo.game.service.j r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void a(String r2, String r3, boolean r4, int r5) {
            com.yy.base.logger.m.l("UriHandleDelegate", "onTeamGameImInviteAcceptRes", new Object[0]);
            l5.E2(this.d, r2, true, r3, this.a);
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void b(String r1, long r2) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void c(long r1, String r3) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void d(String r2, String r3, boolean r4, long r5) {
            GameInfo r6 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r2);
            if (r6 != null) goto L6;
            return;
        L6:
            if (r5 != 10000) goto L8;
            l5.u2(this.d, this.b, r6.getGid(), this.a, this.c + 1);
            return;
        L8:
            TeamInviteResCodeHelper.handleResCode(r5, com.yy.base.g.b, r6);
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void e(String r1, String r2, int r3, boolean r4) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void f(String r1, String r2, int r3) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void g(long r1) {
        }
    }

    class i implements Runnable {
        final /* synthetic */ l5 a;

        i(l5 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.q(com.yy.base.g.b, com.yy.base.utils.x0.k(R.string.game_invalid), CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        }
    }

    class j implements com.yy.hiyo.game.service.callback.l {
        final /* synthetic */ String a;
        final /* synthetic */ GameInfo b;
        final /* synthetic */ l5 c;

        j(l5 r1, String r2, GameInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.game.service.callback.l
        public void a(String r4) {
            IndieGamePlayContext r5 = new IndieGamePlayContext.Builder(GameContextDef$JoinFrom.FROM_H5).payload(this.a).roomId(r4).build();
            if (ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class) == null) goto L6;
            ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).Yx(this.b, r5);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.l
        public void b(long r1, String r3) {
            TeamInviteResCodeHelper.showToast(r1);
        }
    }

    class k implements com.yy.base.callback.a<com.yy.hiyo.channel.base.service.c0> {
        final /* synthetic */ DeepLinkBundle a;
        final /* synthetic */ l5 b;

        k(l5 r1, DeepLinkBundle r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(com.yy.hiyo.channel.base.service.c0 r2) {
            r2.e6(this.a.getUri().toString());
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.channel.base.service.c0 r1) {
            a(r1);
        }
    }

    class l implements com.yy.hiyo.amongus.base.f {
        final /* synthetic */ Uri a;
        final /* synthetic */ String b;
        final /* synthetic */ l5 c;

        l(l5 r1, Uri r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.amongus.base.f
        public void a(boolean r3) {
            if (r3 == false) goto L4;
            l5.v2(this.c, this.a, this.b);
            return;
        L4:
            com.yy.hiyo.amongus.base.c.c(this.a);
        }
    }

    class m implements com.yy.hiyo.game.service.callback.u {
        private boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ Uri c;
        final /* synthetic */ boolean d;
        final /* synthetic */ l5 f;

        m(l5 r1, String r2, Uri r3, boolean r4) {
            this.f = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.game.service.callback.u
        public void j2(GameInfoSource r12, List<GameInfo> r13) {
            boolean r0 = this.a;
            if (r0 == false) goto L5;
            return;
        L5:
            com.yy.base.logger.m.l("UriHandleDelegate", "openVoiceRoomNoMatchGame onGameInfoChanged %s, type %s, hasRun %s", new Object[]{this, r12, Boolean.valueOf(r0)});
            GameInfo r14 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.b);
            if (r14 != null) goto L8;
            return;
        L8:
            this.a = true;
            Message r1 = Message.obtain();
            r1.what = com.yy.framework.core.d.SHOW_VOICE_ROOM_NO_MATCH_FROM_LINK;
            r1.obj = r14;
            String r15 = this.c.getQueryParameter("in_ddl_source");
            String r2 = this.c.getQueryParameter("ddl_source");
            String r4 = this.c.getQueryParameter("dl_param_1");
            String r6 = this.c.getQueryParameter("dl_param_2");
            this.c.getQueryParameter("backRoomId");
            Bundle r8 = new Bundle();
            r8.putBoolean("show_guide", this.d);
            r8.putString("in_ddl_source", r15);
            r8.putString("ddl_source", r2);
            r8.putString("dl_param_1", r4);
            r8.putString("dl_param_2", r6);
            r8.putParcelable("uri", this.c);
            r1.setData(r8);
            l5.x2(this.f, r1);
            ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).removeGameInfoListener(this);
        }
    }

    class n implements Runnable {
        final /* synthetic */ Uri a;
        final /* synthetic */ l5 b;

        n(l5 r1, Uri r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).Ny(this.a);
        }
    }

    class o implements com.yy.appbase.callback.b<RecommendChannel> {
        final /* synthetic */ Uri a;
        final /* synthetic */ int b;
        final /* synthetic */ Object c;
        final /* synthetic */ l5 d;

        o(l5 r1, Uri r2, int r3, Object r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(RecommendChannel r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            com.yy.base.logger.m.d("UriHandleDelegate", "errorCode:%d,msg:%s", new Object[]{Integer.valueOf(r2), r3});
            ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).F8();
            l5.s2(this.d, this.a, "", this.c);
        }

        public void a(RecommendChannel r4, Object... r5) {
            if (r4 != null) goto L5;
        L8:
            ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).H3();
        L9:
            l5 r6 = this.d;
            Uri r0 = this.a;
            if (r4 != null) goto L12;
            String r7 = "";
        L13:
            l5.s2(r6, r0, r7, this.c);
            return;
        L12:
            r7 = r4.getChannelId();
            goto L13
        L5:
            if (com.yy.base.utils.r.e(r4.getChannelId()) == true) goto L8;
            ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).v5(this.a, r4, this.b, 0);
            goto L9
        }
    }

    class p implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ String a;
        final /* synthetic */ Uri b;
        final /* synthetic */ l5 c;

        class a implements com.yy.hiyo.channel.base.service.d1.f {
            final /* synthetic */ ChannelDetailInfo a;
            final /* synthetic */ p b;

            a(p r1, ChannelDetailInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void a(String r2, int r3, String r4, Exception r5) {
                com.yy.base.logger.m.d("UriHandleDelegate", "getRoleService error : " + r3 + ", msg: " + r4 + ", channelId: " + r2, new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void onSuccess(String r3, int r4) {
                Message r5 = Message.obtain();
                r5.what = com.yy.appbase.a.d.s;
                r5.obj = this.a;
                r5.arg1 = r4;
                String r6 = this.b.b.getQueryParameter("source");
                if (TextUtils.isEmpty(r6) == true) goto L5;
                r5.getData().putString("source", r6);
            L5:
                com.yy.framework.core.v.r().v(r5);
            }
        }

        p(l5 r1, String r2, Uri r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(String r2, int r3, String r4, Exception r5) {
            com.yy.base.logger.m.d("UriHandleDelegate", "getChannelDetailInfo error : " + r3 + ", msg: " + r4 + ", channelId: " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(String r3, ChannelDetailInfo r4) {
            com.yy.base.logger.m.l("UriHandleDelegate", "getChannelDetailInfo: " + r4.toString(), new Object[0]);
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(this.a).t3().wd(new a(this, r4));
        }
    }

    class q implements Runnable {
        final /* synthetic */ com.yy.hiyo.newhome.v5.d a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ l5 d;

        q(l5 r1, com.yy.hiyo.newhome.v5.d r2, String r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.kI(this.b, 1, this.c);
        }
    }

    class r implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ l5 a;

        r(l5 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            com.yy.base.logger.m.l("UriHandleDelegate", "toTeamUpChannel fail code = " + r1, new Object[0]);
        }

        public void a(String r2, Object... r3) {
            com.yy.base.logger.m.l("UriHandleDelegate", "toTeamUpChannel success cid = " + r2, new Object[0]);
        }
    }

    class s implements com.yy.base.callback.a<com.yy.hiyo.channel.secretcall.a> {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ int d;
        final /* synthetic */ int f;
        final /* synthetic */ l5 g;

        s(l5 r1, String r2, String r3, long r4, int r6, int r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
            this.f = r7;
        }

        public void a(com.yy.hiyo.channel.secretcall.a r8) {
            if (r8 == null) goto L5;
            r8.bx(this.a, this.b, Long.valueOf(this.c), null, Integer.valueOf(this.d), Integer.valueOf(this.f));
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.channel.secretcall.a r1) {
            a(r1);
        }
    }

    class t implements Runnable {
        final /* synthetic */ l5 a;

        t(l5 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.p.a;
            com.yy.framework.core.v.r().v(r0);
        }
    }

    class u extends com.yy.hiyo.proto.callback.k<GetInviteLinkValidRes> {
        final /* synthetic */ com.yy.base.taskexecutor.job.e g;
        final /* synthetic */ l5 h;

        u(l5 r1, String r2, com.yy.base.taskexecutor.job.e r3) {
            this.h = r1;
            this.g = r3;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetInviteLinkValidRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r1, int r2) {
            super.u(r1, r2);
            this.g.onResult(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetInviteLinkValidRes) r1, r2, r4);
        }

        public void x(@NonNull GetInviteLinkValidRes r1, long r2, String r4) {
            super.w(r1, r2, r4);
            if (q(r2) == false) goto L5;
            com.yy.base.taskexecutor.job.e r3 = this.g;
            Boolean r5 = Boolean.TRUE;
        L6:
            r3.onResult(r5);
            return;
        L5:
            r3 = this.g;
            r5 = Boolean.FALSE;
            goto L6
        }
    }

    class v implements Runnable {
        final /* synthetic */ l5 a;

        v(l5 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.duowan.hiyo.dress.base.b r0 = (com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.Yc() == false) goto L9;
            r0.y0();
            return;
        }
    }

    class w implements Runnable {
        final /* synthetic */ l5 a;

        w(l5 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.duowan.hiyo.dress.base.b r0 = (com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.Yc() == false) goto L9;
            r0.y0();
            return;
        }
    }

    class x implements Runnable {
        final /* synthetic */ Uri a;
        final /* synthetic */ l5 b;

        x(l5 r1, Uri r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L6;
            ((com.yy.appbase.service.h0) r0.U(com.yy.appbase.service.h0.class)).sw(this.a.toString(), "");
            return;
        }
    }

    class y implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ String a;
        final /* synthetic */ Uri b;
        final /* synthetic */ l5 c;

        class a implements com.yy.hiyo.channel.base.service.d1.f {
            final /* synthetic */ ChannelDetailInfo a;
            final /* synthetic */ y b;

            a(y r1, ChannelDetailInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void a(String r2, int r3, String r4, Exception r5) {
                com.yy.base.logger.m.d("UriHandleDelegate", "getRoleService error : " + r3 + ", msg: " + r4 + ", channelId: " + r2, new Object[0]);
                ToastUtils.l(com.yy.base.g.b, R.string.get_my_family_failed);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.f
            public void onSuccess(String r3, int r4) {
                Message r5 = Message.obtain();
                r5.what = com.yy.appbase.a.d.s;
                r5.obj = this.a;
                r5.arg1 = r4;
                String r6 = this.b.b.getQueryParameter("source");
                if (TextUtils.isEmpty(r6) == true) goto L5;
                r5.getData().putString("source", r6);
            L5:
                com.yy.framework.core.v.r().v(r5);
            }
        }

        y(l5 r1, String r2, Uri r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(String r2, int r3, String r4, Exception r5) {
            com.yy.base.logger.m.d("UriHandleDelegate", "getChannelDetailInfo error : " + r3 + ", msg: " + r4 + ", channelId: " + r2, new Object[0]);
            ToastUtils.l(com.yy.base.g.b, R.string.get_my_family_failed);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(String r3, ChannelDetailInfo r4) {
            com.yy.base.logger.m.l("UriHandleDelegate", "getChannelDetailInfo: " + r4.toString(), new Object[0]);
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(this.a).t3().wd(new a(this, r4));
        }
    }

    class z implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ UserInfoKS a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ l5 d;

        z(l5 r1, UserInfoKS r2, String r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public static /* synthetic */ void c(Long r0) {
            d(r0);
        }

        private static /* synthetic */ void d(Long r2) {
            com.yy.base.logger.m.l("UriHandleDelegate", "sendFamilyCall code:%s", new Object[]{r2});
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(String r1, int r2, String r3, Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(String r9, ChannelDetailInfo r10) {
            if (r10 != null) goto L4;
            return;
        L4:
            if (this.a == null) goto L12;
            UserInfoKS r11 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r10.baseInfo.ownerUid);
            if (r11 == null) goto L13;
            String r1 = this.b;
            String r2 = this.c;
            String r3 = r11.avatar;
            String r4 = r11.nick;
            UserInfoKS r12 = this.a;
            com.yy.hiyo.channel.base.bean.family.a r13 = new com.yy.hiyo.channel.base.bean.family.a(r1, r2, r3, r4, "", r12.avatar, r12.nick);
            com.yy.hiyo.channel.base.service.j r14 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).T0();
            if (r14 == null) goto L14;
            r14.E3().ja(r13, new m5());
            return;
        L14:
            return;
        L13:
            return;
        }
    }

    public l5() {
        this.e = new d(this);
        this.f = new e(this);
    }

    public static /* synthetic */ void A(Uri r0, com.yy.hiyo.channel.base.service.c0 r1) {
        J5(r0, r1);
    }

    public static /* synthetic */ void A0(l5 r0, Uri r1) {
        r0.I3(r1);
    }

    public static /* synthetic */ void A1(l5 r0) {
        r0.s3();
    }

    static /* synthetic */ Pair A2(l5 r0) {
        return r0.c;
    }

    private /* synthetic */ void A3() {
        k7(com.yy.framework.core.d.MSG_SHARE_LIST);
    }

    private /* synthetic */ void A4(Uri r1) {
        W6(r1);
    }

    private /* synthetic */ void A5(Uri r5) {
        String r0 = r5.getQueryParameter("fid");
        String r6 = r5.getQueryParameter("cid");
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r6) == true) goto L9;
        UserInfoKS r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(r6).x().zb(new z(this, r1, r0, r6));
        return;
    }

    private void A6(final Uri r5, Object r6) {
        ServiceManager.v().d(com.yy.hiyo.channel.base.service.c0.class, new com.yy.hiyo.module.yyuri.c(r5));
        int r1 = com.yy.base.utils.p1.W(r5.getQueryParameter("anchor_type_id"), -1);
        int r2 = com.yy.base.utils.p1.W(r5.getQueryParameter("channel_entry"), -1);
        ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).nv(Integer.valueOf(r1), new o(this, r5, r2, r6));
    }

    private void A7() {
        W7(15);
    }

    public static /* synthetic */ void B(l5 r0, Uri r1) {
        r0.n4(r1);
    }

    public static /* synthetic */ void B0(com.yy.hiyo.newhome.v5.b r0) {
        h4(r0);
    }

    public static /* synthetic */ void B1(l5 r0, Uri r1) {
        r0.H3(r1);
    }

    static /* synthetic */ int B2(l5 r0) {
        return r0.d;
    }

    private /* synthetic */ void B3(Uri r1, Object r2) {
        G6(r1, r2);
    }

    private /* synthetic */ void B4(Uri r1) {
        S6(r1);
    }

    private static /* synthetic */ void B5(Uri r3, com.yy.hiyo.cactivity.base.service.d r4) {
        com.yy.hiyo.cactivity.base.param.a r0 = new com.yy.hiyo.cactivity.base.param.a("");
        r0.e(1);
        r0.d(r3.getBooleanQueryParameter("createdGotoRoom", false));
        r4.Ht().a(r0);
    }

    private void B6(Uri r14, Object r15) {
        List<String> r16 = r14.getPathSegments();
        if (r16 != null) goto L5;
        return;
    L5:
        if (r16.size() < 2) goto L20;
        String r17 = Uri.decode(r16.get(1));
        if (TextUtils.isEmpty(r17) == false) goto L11;
        return;
    L11:
        if (r17.startsWith("http") == true) goto L13;
        return;
    L13:
        WebEnvSettings r1 = WebEnvSettings.obtain();
        String r2 = r14.getQueryParameter("payload");
        String r4 = r14.getQueryParameter("showStrategy");
        String r6 = r14.getQueryParameter("userType");
        String r8 = r14.getQueryParameter("activityId");
        String r10 = r14.getQueryParameter("extraUrl");
        r1.isDelayShow = r14.getBooleanQueryParameter("isDelayShow", false);
        if (r17.contains("?") == false) goto L16;
        StringBuilder r18 = new StringBuilder();
        r18.append(r17);
        String r19 = "&payload=";
    L17:
        r18.append(r19);
        r18.append(r2);
        r1.url = r18.toString();
        r1.webViewBackgroundColor = 0;
        r1.isShowBackBtn = false;
        r1.webWindowAnimator = false;
        r1.isFullScreen = true;
        r1.usePageTitle = false;
        r1.hideLastWindow = false;
        final Message r110 = Message.obtain();
        r110.obj = r1;
        Bundle r111 = new Bundle();
        r111.putString("showStrategy", r4);
        r111.putString("userType", r6);
        r111.putString("activityId", r8);
        r111.putString("extraUrl", r10);
        r110.setData(r111);
        ServiceManagerProxy.c().d(com.yy.hiyo.newhome.v5.dialog.d.class, new v0(r110));
        return;
    L16:
        r18 = new StringBuilder();
        r18.append(r17);
        r19 = "?payload=";
        goto L17
    }

    private void B7(Uri r3) {
        String r4 = r3.getQueryParameter("cid");
        if (com.yy.base.utils.p1.E(r4) == true) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.j1;
        r0.obj = r4;
        com.yy.framework.core.v.r().v(r0);
        return;
    }

    public static /* synthetic */ void C(Long r0, com.yy.hiyo.relation.base.a r1) {
        l5(r0, r1);
    }

    public static /* synthetic */ void C0(l5 r0, Uri r1) {
        r0.S4(r1);
    }

    public static /* synthetic */ void C1(l5 r0, Uri r1) {
        r0.k5(r1);
    }

    static /* synthetic */ int C2(l5 r2) {
        int r0 = r2.d;
        r2.d = r0 + 1;
        return r0;
    }

    private /* synthetic */ void C3(Uri r1, Object r2) {
        X2(r1, r2);
    }

    private /* synthetic */ void C4(Uri r1) {
        D6(r1);
    }

    private static /* synthetic */ void C5(final Uri r3) {
        ServiceManagerProxy.d().d(com.yy.hiyo.cactivity.base.service.d.class, new h1(r3));
    }

    private void C6(Uri r2) {
        Message r3 = new Message();
        r3.what = com.yy.framework.core.d.OPEN_IM_GIFT_PANEL;
        com.yy.framework.core.v.r().v(r3);
    }

    private void C7(Uri r2) {
        com.yy.hiyo.newhome.v5.d r3 = (com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        if (r3 == null) goto L6;
        r3.mJ(null);
        return;
    }

    public static /* synthetic */ void D(Uri r0) {
        a3(r0);
    }

    public static /* synthetic */ void D0(Long r0) {
        m5(r0);
    }

    public static /* synthetic */ com.yy.base.taskexecutor.job.f D1(String r0) {
        return u5(r0);
    }

    static /* synthetic */ void D2(l5 r0) {
        r0.G2();
    }

    private /* synthetic */ void D3(Uri r1, Object r2) {
        f6(r1, r2);
    }

    private /* synthetic */ void D4(Uri r1) {
        l8(r1);
    }

    private static /* synthetic */ void D5(Uri r1, com.yy.hiyo.cactivity.base.service.d r2) {
        r2.VG().e(r1, 0);
    }

    private void D6(Uri r3) {
        com.yy.base.logger.m.l("UriHandleDelegate", "openPaidLivePanel " + r3, new Object[0]);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.appbase.notify.a.e1));
    }

    private void D7(Uri r13, Object r14) {
        String r15 = r13.getQueryParameter("playId");
        String r0 = r13.getQueryParameter("type");
        String r1 = r13.getQueryParameter(RemoteMessageConst.FROM);
        boolean r2 = r13.getBooleanQueryParameter("mini", false);
        boolean r4 = r13.getBooleanQueryParameter("close", false);
        boolean r5 = r13.getBooleanQueryParameter("supportWindowMini", false);
        if (r1 != null) goto L6;
        r1 = "";
    L6:
        if (TextUtils.isEmpty(r15) == false) goto L8;
    L22:
        com.yy.base.logger.m.d("UriHandleDelegate", "toFloatPlay illegal param playId: %s, type: %s", new Object[]{r15, r0});
        return;
    L8:
        if (TextUtils.isEmpty(r0) == true) goto L22;
        FloatPlayType r7 = FloatPlayType.from(com.yy.base.utils.p1.V(r0));
        if (r7 != FloatPlayType.UNKNOWN) goto L14;
        com.yy.base.logger.m.d("UriHandleDelegate", "toFloatPlay illegal type playId: %s, type: %s", new Object[]{r15, r0});
        return;
    L14:
        com.yy.hiyo.wallet.base.floatplay.e r3 = new com.yy.hiyo.wallet.base.floatplay.e(r7, r15, "", FromSource.H5_URL);
        r3.r(r1);
        r3.q(r4);
        r3.z(r2);
        r3.B(r5);
        r3.u(com.yy.base.utils.p1.V(r13.getQueryParameter("first_ent_type")));
        r3.v(com.yy.base.utils.p1.V(r13.getQueryParameter("second_ent_type")));
        r3.w(com.yy.base.utils.p1.V(r13.getQueryParameter("third_ent_type")));
        String r16 = r13.getQueryParameter("comment_field");
        if (r16 != null) goto L17;
        r16 = "";
    L17:
        r3.s(r16);
        r3.t(r13.toString());
        if (r7 != FloatPlayType.GAME_WINDOW) goto L20;
        r3.x(80);
        r3.y(0);
    L20:
        ((com.yy.hiyo.wallet.base.floatplay.c) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.floatplay.c.class)).nC(r3, new com.yy.hiyo.module.yyuri.c0(), "");
    }

    public static /* synthetic */ void E(l5 r0, Uri r1) {
        r0.x4(r1);
    }

    public static /* synthetic */ void E0(Uri r0) {
        I5(r0);
    }

    public static /* synthetic */ void E1(l5 r0, Uri r1) {
        r0.M3(r1);
    }

    static /* synthetic */ void E2(l5 r0, String r1, boolean r2, String r3, GameMessageModel r4) {
        r0.g6(r1, r2, r3, r4);
    }

    private /* synthetic */ void E3(Uri r1) {
        q6(r1);
    }

    private /* synthetic */ void E4(Uri r1) {
        C7(r1);
    }

    private static /* synthetic */ void E5(final Uri r3) {
        ServiceManagerProxy.d().d(com.yy.hiyo.cactivity.base.service.d.class, new s1(r3));
    }

    private com.yy.appbase.deeplink.data.b E6(final Uri r8, int r9, Object r10) {
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, new l0(r8));
    }

    private void E7(Uri r11) {
        String r0 = r11.getQueryParameter("gid");
        String r12 = r11.getQueryParameter("tid");
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.m.a;
        r1.obj = new com.yy.hiyo.gamelist.base.bean.f(com.yy.base.utils.p1.I(r12), com.yy.base.utils.p1.I(r0), "", null, 0);
        com.yy.framework.core.v.r().v(r1);
    }

    public static /* synthetic */ void F(l5 r0) {
        r0.j3();
    }

    public static /* synthetic */ void F0(com.yy.hiyo.newhome.v5.b r0) {
        b3(r0);
    }

    public static /* synthetic */ void F1(l5 r0, Uri r1) {
        r0.z4(r1);
    }

    private void F2(Uri r9) {
        String r0 = r9.getQueryParameter("gameExtend");
        String r1 = r9.getQueryParameter(RemoteMessageConst.Notification.CHANNEL_ID);
        String r2 = com.yy.base.env.l.l();
        if (com.yy.base.utils.r.e(r1) == false) goto L5;
    L9:
        boolean r3 = false;
    L10:
        com.yy.base.logger.m.l("UriHandleDelegate", "checkOpenDressUp targetCid %s, currentCid %s", new Object[]{r1, r2});
        if (r3 == false) goto L21;
    L16:
        e = move-exception;
        com.yy.base.logger.m.c("UriHandleDelegate", "uri %s", e, new Object[]{r9});
        return;
    L13:
        if ("openDressUp".equals(new JSONObject(r0).optString("action")) == false) goto L22;
        ((com.yy.hiyo.channel.base.l) ServiceManager.v().U(com.yy.hiyo.channel.base.l.class)).tm(r1).M2().a().setOpenVirtual(true);     // Catch: Exception -> L16
        return;
    L22:
        return;
    L21:
        return;
    L5:
        if (com.yy.base.utils.r.e(r2) == true) goto L9;
        if (r1.equals(r2) == false) goto L9;
        r3 = true;
        goto L10
    }

    private /* synthetic */ void F3(Uri r1) {
        L6(r1);
    }

    private /* synthetic */ void F4(Uri r1, Object r2) {
        T2(r1, r2);
    }

    private static /* synthetic */ void F5(com.yy.hiyo.cactivity.base.service.d r1) {
        r1.kk().d(null);
    }

    private void F6() {
        com.yy.framework.core.v.r().i(com.yy.hiyo.main.msg.a.A);
    }

    private void F7(Uri r3) {
        String r4 = r3.getQueryParameter("gid");
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.SHOW_HOME_COIN_GAME;
        r0.obj = r4;
        com.yy.framework.core.v.r().v(r0);
    }

    public static /* synthetic */ void G(l5 r0, Uri r1, Object r2) {
        r0.Q3(r1, r2);
    }

    public static /* synthetic */ com.yy.base.taskexecutor.job.f G0(l5 r0, Long r1) {
        return r0.q5(r1);
    }

    public static /* synthetic */ void G1(com.yy.hiyo.gamelist.base.bean.b r0, com.yy.hiyo.gamelist.base.service.a r1) {
        O5(r0, r1);
    }

    private void G2() {
        Pair<Uri, Object> r0 = this.c;
        if (r0 == null) goto L8;
        Object r1 = r0.first;
        if (r1 == null) goto L9;
        X2((Uri) r1, r0.second);
        return;
    L9:
        return;
    }

    private /* synthetic */ void G3(Uri r2) {
        c8(r2.getQueryParameter("gameid"), false);
    }

    private /* synthetic */ void G4(Uri r1, Object r2) {
        q7(r1, r2);
    }

    private static /* synthetic */ void G5() {
        ServiceManagerProxy.d().d(com.yy.hiyo.cactivity.base.service.d.class, new r1());
    }

    private void G6(Uri r5, Object r6) {
        long r7 = com.yy.base.utils.p1.X(r5.getQueryParameter("uid"));
        if (r7 <= 0) goto L6;
        com.yy.base.logger.m.l("UriHandleDelegate", "open profile window:%s", new Object[]{String.valueOf(r7)});
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r7));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.a()));
        r0.setSource(0);
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
        return;
    }

    private void G7(final Uri r4) {
        ServiceManager.v().d(com.yy.hiyo.newhome.v5.d.class, new com.yy.hiyo.module.yyuri.b0(this, r4));
    }

    public static /* synthetic */ void H(Uri r0, Object r1) {
        V5(r0, r1);
    }

    public static /* synthetic */ GameInfo H0(String r0, com.yy.hiyo.game.service.i r1) {
        return v5(r0, r1);
    }

    public static /* synthetic */ void H1(l5 r0, Uri r1, Object r2) {
        r0.f3(r1, r2);
    }

    private com.yy.appbase.deeplink.data.b H2(final Uri r8, int r9, Object r10) {
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, new com.yy.hiyo.module.yyuri.u(r8));
    }

    private /* synthetic */ void H3(Uri r1) {
        T6(r1);
    }

    private /* synthetic */ void H4() {
        l6();
    }

    private static /* synthetic */ void H5(Uri r1, com.yy.hiyo.cactivity.base.service.d r2) {
        com.yy.hiyo.cactivity.base.param.e r3 = com.yy.hiyo.cactivity.base.param.e.c.a(r1);
        r2.VG().m(r3);
    }

    private void H6(Uri r5) {
        com.duowan.hiyo.soloshow.base.g r6 = new com.duowan.hiyo.soloshow.base.g(SoloShowType.OpenDressPvp, com.yy.appbase.account.b.n(), "Deeplink_OpenPvp");
        r6.u(0);
        r6.y(false);
        HashMap r0 = new HashMap();
        r0.put("category", 0);
        r0.put("dressId", 0);
        r0.put("source", 0);
        r0.put("nearbyExpire", Boolean.FALSE);
        r6.w(r0);
        r6.s(SoloShowEntrance.Unspecified);
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).Rm(r6);
        com.yy.base.taskexecutor.u.X(new v(this), 500);
    }

    private void H7(Uri r3) {
        String r4 = r3.getQueryParameter("gid");
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.SHOW_HOME_TOP_CHART;
        r0.obj = r4;
        com.yy.framework.core.v.r().v(r0);
    }

    public static /* synthetic */ void I(l5 r0, Uri r1) {
        r0.b4(r1);
    }

    public static /* synthetic */ void I0(l5 r0) {
        r0.S7();
    }

    public static /* synthetic */ void I1(Message r0, com.yy.hiyo.newhome.v5.dialog.d r1) {
        h5(r0, r1);
    }

    private com.yy.appbase.deeplink.data.b I2(final Uri r8, int r9, Object r10) {
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, new d1(r8));
    }

    private /* synthetic */ void I3(Uri r1) {
        h8(r1);
    }

    private /* synthetic */ void I4() {
        X6();
    }

    private static /* synthetic */ void I5(final Uri r3) {
        ServiceManager.v().d(com.yy.hiyo.cactivity.base.service.d.class, new l1(r3));
    }

    private void I6(Uri r3) {
        com.yy.framework.core.v.r().a(com.yy.appbase.a.d.c);
        com.yy.base.taskexecutor.u.X(new w(this), 500);
    }

    private com.yy.appbase.deeplink.data.b I7(final Uri r8, int r9, Object r10) {
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, new n0(r8));
    }

    public static /* synthetic */ void J(l5 r0, Uri r1) {
        r0.w4(r1);
    }

    public static /* synthetic */ void J0(com.yy.hiyo.cactivity.base.service.d r0) {
        F5(r0);
    }

    public static /* synthetic */ void J1() {
        G5();
    }

    private void J2(Uri r34, String r35) {
        String r2 = r34.getQueryParameter("channel_token");
        String r4 = r34.getQueryParameter("prop_id");
        Boolean r7 = Boolean.valueOf(r34.getBooleanQueryParameter("priority_packet", false));
        String r9 = r34.getQueryParameter("extend");
        boolean r11 = r34.getBooleanQueryParameter("show_guide", false);
        boolean r13 = r34.getBooleanQueryParameter("isBackToList", true);
        boolean r15 = r34.getBooleanQueryParameter("fromH5", false);
        String r8 = r34.getQueryParameter("invitationCode");
        String r10 = r34.getQueryParameter("activity_id");
        String r12 = r34.getQueryParameter("in_ddl_source");
        String r14 = r34.getQueryParameter("ddl_source");
        String r16 = r34.getQueryParameter("dl_param_1");
        String r17 = r34.getQueryParameter("dl_param_2");
        String r18 = r34.getQueryParameter("backRoomId");
        String r19 = r34.getQueryParameter("selectedUid");
        Message r6 = Message.obtain();
        r6.what = com.yy.framework.core.d.OPEN_VOICE_ROOM_BY_DEEPLINK;
        Bundle r20 = new Bundle();
        e7(r34, r20);
        r20.putBoolean("fromH5", r15);
        r20.putString("roomId", r35);
        r20.putString("room_token", r2);
        r20.putParcelable("uri", r34);
        r20.putBoolean("show_guide", r11);
        r20.putBoolean("isBackToList", r13);
        r20.putString("prop_id", r4);
        r20.putBoolean("openInputDialog", r34.getBooleanQueryParameter("openInputDialog", false));
        r20.putBoolean("openActPanel", r34.getBooleanQueryParameter("openActPanel", false));
        r20.putBoolean("openGiftPanel", r34.getBooleanQueryParameter("openGiftPanel", false));
        r20.putString("webPage", r34.getQueryParameter("webPage"));
        r20.putString("expandParam", r34.getQueryParameter("expandParam"));
        r20.putBoolean("priority_packet", r7.booleanValue());
        if (TextUtils.isEmpty(r19) == true) goto L5;
        r20.putLong("selectedUid", com.yy.base.utils.p1.Q(r19, 0));
    L5:
        r20.putString("activity_id", r34.getQueryParameter("activity_id"));
        r20.putString("activity_extend", r34.getQueryParameter("activity_extend"));
        r20.putString("backRoomId", r18);
        r20.putString("extend", r9);
        r20.putString("in_ddl_source", r12);
        r20.putString("ddl_source", r14);
        r20.putString("dl_param_1", r16);
        r20.putString("dl_param_2", r17);
        r20.putString("activity_id", r10);
        r20.putString("invitationCode", r8);
        String r3 = r34.getQueryParameter("back_handle_uri");
        if (TextUtils.isEmpty(r3) == true) goto L8;
        ServiceManager.v().d(com.yy.hiyo.newhome.v5.b.class, new com.yy.hiyo.module.yyuri.j());
    L8:
        r20.putString("back_handle_uri", r3);
        r20.putString("firstEntType", r34.getQueryParameter("firstEntType"));
        r20.putString("secondEntType", r34.getQueryParameter("secondEntType"));
        r20.putString("thirdEntType", r34.getQueryParameter("thirdEntType"));
        r6.setData(r20);
        l7(r6);
    }

    private /* synthetic */ void J3(Uri r1) {
        J7(r1);
    }

    private /* synthetic */ void J4(Uri r1) {
        S2(r1);
    }

    private static /* synthetic */ void J5(Uri r0, com.yy.hiyo.channel.base.service.c0 r1) {
        r1.Ny(r0);
    }

    private void J6(Uri r26) {
        String r13 = r26.getQueryParameter("game_id");
        String r0 = r26.getQueryParameter("activity_type");
        String r14 = r26.getQueryParameter("source");
        String r15 = r26.getQueryParameter("skip_tab");
        String r16 = r26.getQueryParameter("ddl_source");
        String r17 = r26.getQueryParameter("dl_param_1");
        String r18 = r26.getQueryParameter("dl_param_2");
        String r19 = N2(r26);
        if (com.yy.base.utils.r.e(r0) == false) goto L21;
    L7:
        int r20 = 0;
    L8:
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L23;
        GameInfo r1 = r2.getGameInfoByIdWithType(r13, GameInfoSource.VOICE_ROOM);
        if (r1 != null) goto L13;
        r1 = r2.getGameInfoByIdWithType(r13, GameInfoSource.IN_VOICE_ROOM);
    L13:
        GameInfo r21 = r1;
        if (r21 != null) goto L16;
        char r23 = 0;
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj().requestGameList(new b(this, r2, r13, r26, r20, r14, r15, r19, r16, r17, r18));
    L17:
        if (r21 == null) goto L19;
        g7(r26, r21, r20, r14, r15, r19, r16, r17, r18);
        return;
    L19:
        Object[] r3 = new Object[1];
        r3[r23] = r13;
        com.yy.base.logger.m.d("UriHandleDelegate", "can not find game: %s", r3);
        return;
    L16:
        r23 = 0;
        goto L17
    L23:
        return;
    L21:
        r20 = Integer.parseInt(r0);     // Catch: Exception -> L6
    L6:
        com.yy.base.logger.m.d("UriHandleDelegate", "openQuickJoinRoom parse activity_type error", new Object[0]);
        goto L7
    }

    private void J7(Uri r6) {
        if (r6 == null) goto L14;
        com.yy.base.logger.m.l("UriHandleDelegate", "toHomePage uri = %s", new Object[]{r6});
        final DeepLinkParam r0 = new DeepLinkParam();
        r0.activityId = r6.getQueryParameter("activity_id");
        r0.coverImg = r6.getQueryParameter("cover_img");
        r0.gameId = r6.getQueryParameter("game_id");
        r0.gameType = com.yy.base.utils.p1.N(r6.getQueryParameter("game_type"));
        if (TextUtils.isEmpty(r0.gameId) == false) goto L6;
    L12:
        r0.inviteCode = r6.getQueryParameter("invite_code");
        r0.pageUrl = r6.getQueryParameter("page_url");
        r0.type = r6.getQueryParameter("type");
        r0.uid = com.yy.base.utils.p1.P(r6.getQueryParameter("invite_uid"));
        r0.uri = r6;
        DeepLinkReportManager.a.h(r0.inviteCode);
        ServiceManager.v().d(com.yy.hiyo.newhome.v5.dialog.d.class, new p0(r0));
        return;
    L6:
        if (TextUtils.isEmpty(r0.coverImg) == true) goto L12;
        com.yy.hiyo.gamelist.base.b r1 = StartUpBridgeHelper.a.b().getHomeMainModel();
        if (TextUtils.isEmpty(r0.gameId) == false) goto L10;
        String r2 = r0.activityId;
    L11:
        r1.setDeeplinkId(r2);
        final com.yy.hiyo.gamelist.base.bean.b r3 = new com.yy.hiyo.gamelist.base.bean.b();
        r3.b(r0.gameId);
        ServiceManagerProxy.c().d(com.yy.hiyo.gamelist.base.service.a.class, new o0(r3));
        goto L12
    L10:
        r2 = r0.gameId;
        goto L11
    }

    public static /* synthetic */ void K(l5 r0) {
        r0.c4();
    }

    public static /* synthetic */ void K0(l5 r0) {
        r0.H4();
    }

    public static /* synthetic */ void K1(l5 r0, Uri r1, Object r2) {
        r0.D3(r1, r2);
    }

    private void K2(long r8) {
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).Bd(r8, EPath.PATH_OTHER.getValue(), null, null);
    }

    private /* synthetic */ void K3(Uri r1) {
        b8(r1);
    }

    private static /* synthetic */ void K4(Uri r0) {
        com.yy.hiyo.amongus.base.c.c(r0);
    }

    private static /* synthetic */ void K5(Uri r0, com.yy.hiyo.cactivity.base.service.d r1) {
        r1.VG().c(r0);
    }

    private com.yy.appbase.deeplink.data.b K6(final Uri r8, int r9, Object r10) {
        if (com.yy.base.utils.p1.G(r8.getQueryParameter("type")) == false) goto L5;
        com.yy.appbase.deeplink.data.a r0 = new com.yy.appbase.deeplink.data.a(PlayTabType.LIVE, PageType.PLAY);
    L7:
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, r0, new q0(r8));
    L5:
        r0 = null;
        goto L7
    }

    private void K7(Uri r4, Object r5) {
        long r6 = com.yy.base.utils.p1.Q(r4.getQueryParameter("officialUid"), 10);
        if (r6 != 13) goto L5;
        X7();
        return;
    L5:
        W7(r6);
    }

    public static /* synthetic */ void L(Uri r0, com.yy.hiyo.cactivity.base.service.d r1) {
        B5(r0, r1);
    }

    public static /* synthetic */ void L0(com.yy.hiyo.wallet.base.floatplay.f r0) {
        L5(r0);
    }

    public static /* synthetic */ void L1(l5 r0) {
        r0.k3();
    }

    private void L2(final Uri r3, Object r4) {
        com.yy.base.logger.m.l("UriHandleDelegate", "toGameListPage: " + r3, new Object[0]);
        ServiceManager.v().d(com.yy.hiyo.gamelist.base.service.a.class, new g0(r3));
    }

    private /* synthetic */ void L3(Uri r1) {
        M7(r1);
    }

    private /* synthetic */ void L4(Uri r1, Object r2) {
        p7(r1, r2);
    }

    private static /* synthetic */ void L5(com.yy.hiyo.wallet.base.floatplay.f r2) {
        com.yy.base.logger.m.l("UriHandleDelegate", "toFloatPlay result: %s", new Object[]{r2});
    }

    private void L6(Uri r9) {
        boolean r0 = com.yy.base.utils.p1.S(r9.getQueryParameter("crystalTab"));
        int r2 = com.yy.base.utils.p1.N(r9.getQueryParameter("fromType"));
        String r4 = r9.getQueryParameter("actId");
        String r10 = r9.getQueryParameter("gid");
        Message r5 = Message.obtain();
        r5.what = com.yy.appbase.a.a;
        Bundle r6 = new Bundle();
        r6.putBoolean("crystal_tab", r0);
        if (r2 > 0) goto L5;
        r2 = 1002;
    L5:
        r6.putInt("fromType", r2);
        r6.putString("actId", r4);
        String r1 = com.yy.base.env.l.l();
        if (TextUtils.isEmpty(r10) == false) goto L9;
        r10 = com.yy.base.env.l.q();
    L9:
        if (TextUtils.isEmpty(r1) == true) goto L16;
        r6.putString("roomId", r1);
        com.yy.hiyo.channel.base.l r3 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r3 == null) goto L16;
        com.yy.hiyo.channel.base.service.j r7 = r3.tm(r1);
        if (r7 == null) goto L16;
        r10 = r7.R2().yf().getPluginId();
        r6.putInt("plugin_type", r7.R2().yf().mode);
        r6.putBoolean("is_on_seat", r7.T2().W8());
    L16:
        if (TextUtils.isEmpty(r10) == true) goto L18;
        r6.putString("gameId", r10);
    L18:
        r5.setData(r6);
        com.yy.framework.core.v.r().v(r5);
    }

    private void L7() {
        W7(14);
    }

    public static /* synthetic */ void M(l5 r0, Uri r1, Object r2) {
        r0.F4(r1, r2);
    }

    public static /* synthetic */ void M0(l5 r0, Uri r1) {
        r0.L3(r1);
    }

    public static /* synthetic */ void M1(Uri r0) {
        e3(r0);
    }

    private Runnable M2(final Uri r3, final String r4) {
        return new com.yy.appbase.common.o("UriHandleDelegate", new com.yy.hiyo.module.yyuri.k(this, r4, r3));
    }

    private /* synthetic */ void M3(Uri r1) {
        n6(r1);
    }

    private /* synthetic */ void M4(Uri r1) {
        r7(r1);
    }

    private /* synthetic */ void M5(Uri r3, com.yy.hiyo.newhome.v5.d r4) {
        r4.ZK(null);
        String r0 = r3.getQueryParameter("popup_image");
        String r5 = r3.getQueryParameter("popup_click");
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L9;
        com.yy.base.taskexecutor.u.X(new q(this, r4, r0, r5), 1000);
        return;
    }

    private void M6(Uri r6) {
        Message r0 = new Message();
        Bundle r1 = new Bundle();
        r1.putLong("commodity_id", com.yy.base.utils.p1.P(r6.getQueryParameter("commodity_id")));
        r1.putInt("commodity_type", com.yy.base.utils.p1.N(r6.getQueryParameter("commodity_type")));
        r0.what = com.yy.appbase.a.d.e;
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
    }

    private void M7(Uri r5) {
        if (r5 == null) goto L14;
        String r0 = r5.getQueryParameter("game_id");
        String r1 = r5.getQueryParameter("room_id");
        String r6 = r5.getQueryParameter("payload");
        GameInfo r2 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r0);
        if (r2 != null) goto L6;
        return;
    L6:
        IGameService r3 = (IGameService) ServiceManagerProxy.d().U(IGameService.class);
        if (r3 != null) goto L10;
        return;
    L10:
        if (r3.ry(r2) == false) goto L12;
        ((com.yy.hiyo.game.service.j) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.j.class)).gl().lz(r1, new j(this, r6, r2));
        return;
    L12:
        ToastUtils.q(com.yy.base.g.b, com.yy.base.utils.x0.k(R.string.tips_game_start_download), 1);
        r3.Jk(r2);
        return;
    }

    public static /* synthetic */ void N(l5 r0, String r1, Uri r2, com.yy.hiyo.newhome.v5.d r3) {
        r0.Z4(r1, r2, r3);
    }

    public static /* synthetic */ void N0(l5 r0, Uri r1, Object r2) {
        r0.k4(r1, r2);
    }

    public static /* synthetic */ void N1(l5 r0, Uri r1, Object r2) {
        r0.Q4(r1, r2);
    }

    private String N2(Uri r2) {
        String r3 = r2.getQueryParameter("in_ddl_source");
        if (TextUtils.isEmpty(r3) == true) goto L5;
        return r3;
    L5:
        return InnerDLSource.DDL.getValue();
    }

    private /* synthetic */ void N3(Uri r1, Object r2) {
        m7(r1, r2);
    }

    private /* synthetic */ void N4(Uri r1, Object r2) {
        R6(r1, r2);
    }

    private static /* synthetic */ void N5(Uri r2) {
        ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).Uc(r2);
    }

    private void N6(Uri r5) {
        Message r0 = new Message();
        Bundle r1 = new Bundle();
        e7(r5, r1);
        r1.putString("ddlUri", r5.toString());
        r1.putBoolean("needRecommend", r5.getBooleanQueryParameter("needRecommend", false));
        r1.putInt("delaySyncAvatar", com.yy.base.utils.p1.V(r5.getQueryParameter("delaySyncAvatar")));
        r0.what = com.yy.appbase.a.d.b;
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
    }

    private void N7(Uri r8) {
        String r0 = r8.getQueryParameter("index");
        String r1 = r8.getQueryParameter("tab_id");
        String r3 = r8.getQueryParameter("channel_entry");
        String r9 = r8.getQueryParameter("prop_id");
        String r5 = "hago://channel/exactlyChannel";
        if (TextUtils.isEmpty(r9) == true) goto L6;
        r5 = com.yy.base.utils.t1.a("hago://channel/exactlyChannel", "prop_id", r9);     // Catch: Exception -> L16
    L6:
        String r10 = com.yy.base.utils.t1.a(r5, "channel_entry", r3);     // Catch: Exception -> L16
        if (r0 != null) goto L9;
        int r2 = 0;
    L10:
        DeepLinkChannelParam r4 = new DeepLinkChannelParam();     // Catch: Exception -> L16
        r4.setOperationType("room");     // Catch: Exception -> L16
        r4.setTargetChannelTopBar(1);     // Catch: Exception -> L16
        r4.setTargetChannelTab(5);     // Catch: Exception -> L16
        r4.setRoomIndex(r2);     // Catch: Exception -> L16
        r4.setRecommendUid(null);     // Catch: Exception -> L16
        r4.setJumpUrl(r10);     // Catch: Exception -> L16
        r4.setNeedRefreshData(true);     // Catch: Exception -> L16
        if (TextUtils.isEmpty(r1) == true) goto L13;
        r4.setTargetChannelTabId(Integer.valueOf(r1).intValue());     // Catch: Exception -> L16
    L14:
        ServiceManagerProxy.d().d(com.yy.hiyo.newhome.v5.d.class, new f0());     // Catch: Exception -> L16
        return;
    L13:
        r4.setSubTabIndex(0);     // Catch: Exception -> L16
        goto L14
    L9:
        r2 = Integer.valueOf(r0).intValue();     // Catch: Exception -> L16
    L16:
        e = move-exception;
        e.printStackTrace();
    }

    public static /* synthetic */ void O(l5 r0, Uri r1) {
        r0.W4(r1);
    }

    public static /* synthetic */ void O0(Uri r0, com.yy.hiyo.cactivity.base.service.d r1) {
        K5(r0, r1);
    }

    public static /* synthetic */ void O1() {
        a6();
    }

    private Runnable O2(final Uri r3) {
        return new com.yy.appbase.common.o("UriHandleDelegate", new u0(r3));
    }

    private /* synthetic */ void O3(Uri r1, Object r2) {
        w7(r1, r2);
    }

    private /* synthetic */ void O4(Uri r1, Object r2) {
        o6(r1, r2);
    }

    private static /* synthetic */ void O5(com.yy.hiyo.gamelist.base.bean.b r0, com.yy.hiyo.gamelist.base.service.a r1) {
        r1.nx(r0);
    }

    private void O6() {
        com.yy.framework.core.v.r().a(com.yy.hiyo.channel.b.C);
    }

    private void O7(Uri r3) {
        com.yy.base.logger.m.l("UriHandleDelegate", "toLoginChangeBind %s", new Object[]{r3});
        ServiceManager.v().d(com.yy.hiyo.login.security.route.a.class, new b1());
    }

    public static /* synthetic */ void P(l5 r0, Uri r1, Object r2) {
        r0.C3(r1, r2);
    }

    public static /* synthetic */ void P0(l5 r0, Uri r1) {
        r0.s4(r1);
    }

    public static /* synthetic */ void P1(Uri r0) {
        i5(r0);
    }

    private PlayTabType P2(Uri r4) {
        if (r4 == null) goto L4;
        String r0 = r4.getQueryParameter("top_type");
        int r2 = 0;
        if (com.yy.base.utils.p1.G(r0) == false) goto L8;
        r2 = com.yy.base.utils.p1.O(r0, 0);
    L8:
        String r5 = r4.getQueryParameter("focus_tab");
        if (com.yy.appbase.recommend.bean.p.r.a(com.yy.base.utils.p1.I(r5), 1) == 5) goto L15;
        if (r2 == 1) goto L15;
        return PlayTabType.PARTY;
    L15:
        return PlayTabType.LIVE;
    L4:
        return PlayTabType.NONE;
    }

    private /* synthetic */ void P3(Uri r1) {
        x7(r1);
    }

    private /* synthetic */ void P4(Uri r1) {
        m6(r1);
    }

    private static /* synthetic */ void P5(DeepLinkParam r0, com.yy.hiyo.newhome.v5.dialog.d r1) {
        r1.Jb(r0);
    }

    private com.yy.appbase.deeplink.data.b P6(final Uri r8, int r9, Object r10) {
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, new com.yy.hiyo.module.yyuri.d(this, r8));
    }

    private void P7(Uri r8) {
        com.yy.base.logger.m.l("UriHandleDelegate", "toLoginPage uid %d, isGuest %b", new Object[]{Long.valueOf(com.yy.appbase.account.b.n()), Boolean.valueOf(com.yy.appbase.account.b.r())});
        String r0 = r8.getQueryParameter("game_id");
        String r9 = r8.getQueryParameter("loginPageType");
        if (com.yy.appbase.account.b.n() > 0) goto L5;
    L6:
        Message r1 = Message.obtain();
        r1.what = com.yy.hiyo.login.s0.a;
        Bundle r3 = new Bundle();
        r3.putInt("key_login_source", 0);
        r3.putString("key_guest_gameID", r0);
        r3.putString("key_guest_page_type", r9);
        r1.setData(r3);
        l7(r1);
        return;
    L5:
        if (com.yy.appbase.account.b.r() == true) goto L6;
    }

    public static /* synthetic */ void Q(l5 r0, Uri r1) {
        r0.U4(r1);
    }

    public static /* synthetic */ void Q0(androidx.core.util.a r0, long r1, GameInfo r3, androidx.core.util.a r4, Boolean r5) {
        r5(r0, r1, r3, r4, r5);
    }

    public static /* synthetic */ void Q1(Uri r0) {
        C5(r0);
    }

    private Runnable Q2(Uri r2) {
        return new x(this, r2);
    }

    private /* synthetic */ void Q3(Uri r1, Object r2) {
        Y6(r1, r2);
    }

    private /* synthetic */ void Q4(Uri r1, Object r2) {
        V2(r1, r2);
    }

    private static /* synthetic */ void Q5(com.yy.hiyo.newhome.v5.d r2) {
        r2.m5(TabType.LIVE, null);
    }

    private void Q6() {
        Bundle r0 = new Bundle();
        r0.putBoolean("enter_self_channel", true);
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.g.a;
        r1.setData(r0);
        com.yy.framework.core.v.r().v(r1);
    }

    private void Q7(Uri r5) {
        r5.getQueryParameter("gid");
        EnterParam r6 = EnterParam.of(new com.yy.hiyo.channel.base.c("multivideo", 0, "")).Z(66).V();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r6;
        com.yy.framework.core.v.r().v(r0);
    }

    public static /* synthetic */ void R(l5 r0, Uri r1) {
        r0.v4(r1);
    }

    public static /* synthetic */ void R0(l5 r0, Uri r1, Object r2) {
        r0.N3(r1, r2);
    }

    public static /* synthetic */ void R1(l5 r0, Uri r1) {
        r0.T4(r1);
    }

    private void R2(Object r2) {
        if ((r2 instanceof com.yy.hiyo.channel.base.js.a) == false) goto L6;
        ((com.yy.hiyo.channel.base.js.a) r2).a(null);
        return;
    }

    private /* synthetic */ void R3(Uri r1) {
        c7(r1);
    }

    private /* synthetic */ void R4(Uri r1) {
        V6(r1);
    }

    private static /* synthetic */ void R5(com.yy.hiyo.login.security.route.a r0) {
        r0.Kg();
    }

    private void R6(final Uri r10, Object r11) {
        final String r0 = r10.getQueryParameter("gid");
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        String r1 = r10.getQueryParameter("senderUid");
        if (TextUtils.isEmpty(r1) == false) goto L18;
        return;
    L18:
        final long r5 = Long.parseLong(r1);     // Catch: Exception -> L16
        if (r5 > 0) goto L14;
        com.yy.base.logger.m.l("UriHandleDelegate", "senderUid " + r5 + " less or eq than 0.", new Object[0]);
        return;
    L14:
        final androidx.core.util.a r7 = new com.yy.hiyo.module.yyuri.l();
        final androidx.core.util.a r12 = new com.yy.hiyo.module.yyuri.n(r10);
        final androidx.core.util.a r13 = new com.yy.hiyo.module.yyuri.o(this, r5, r7, r12);
        com.yy.base.taskexecutor.job.a.e(r0).d(new com.yy.hiyo.module.yyuri.p()).f(new com.yy.hiyo.module.yyuri.q(r0)).h(new com.yy.hiyo.module.yyuri.r(r13, r12), new com.yy.hiyo.module.yyuri.s());
        return;
    L16:
        com.yy.base.logger.m.l("UriHandleDelegate", "parse senderUid " + r1 + " error.", new Object[0]);
    }

    private void R7(Uri r11) {
        long r3 = Long.parseLong(r11.getQueryParameter("likeCount"));     // Catch: Exception -> L5
        long r5 = Long.parseLong(r11.getQueryParameter("songCount"));     // Catch: Exception -> L5
        long r7 = Long.parseLong(r11.getQueryParameter("uid"));     // Catch: Exception -> L5
        Message r12 = Message.obtain();     // Catch: Exception -> L5
        r12.what = com.yy.appbase.a.C0726a.h;     // Catch: Exception -> L5
        Bundle r9 = new Bundle();     // Catch: Exception -> L5
        r9.putLong("likeCount", r3);     // Catch: Exception -> L5
        r9.putLong("songCount", r5);     // Catch: Exception -> L5
        r9.putLong("uid", r7);     // Catch: Exception -> L5
        r12.setData(r9);     // Catch: Exception -> L5
        com.yy.framework.core.v.r().v(r12);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("UriHandleDelegate", "toMusicMaster error:%s", new Object[]{e.toString()});
    }

    public static /* synthetic */ void S(l5 r0, Uri r1) {
        r0.P4(r1);
    }

    public static /* synthetic */ void S0(l5 r0, Uri r1) {
        r0.r4(r1);
    }

    public static /* synthetic */ void S1(l5 r0, Uri r1) {
        r0.W3(r1);
    }

    private /* synthetic */ void S3(Uri r1) {
        Z6(r1);
    }

    private /* synthetic */ void S4(Uri r1) {
        U6(r1);
    }

    private static /* synthetic */ void S5(com.yy.hiyo.channel.plugins.family.base.n r0) {
        if (r0 == null) goto L5;
        r0.uw();
        return;
    }

    private void S6(Uri r2) {
        Message r3 = new Message();
        r3.what = com.yy.hiyo.channel.b.z;
        com.yy.framework.core.v.r().v(r3);
    }

    private void S7() {
        ServiceManagerProxy.c().d(com.yy.hiyo.channel.plugins.family.base.n.class, new com.yy.hiyo.module.yyuri.t());
    }

    public static /* synthetic */ void T(com.yy.hiyo.channel.plugins.family.base.n r0) {
        S5(r0);
    }

    public static /* synthetic */ void T0(l5 r0, Uri r1, Object r2) {
        r0.O4(r1, r2);
    }

    public static /* synthetic */ void T1(l5 r0) {
        r0.x3();
    }

    private void T2(final Uri r4, Object r5) {
        com.yy.base.logger.m.l("UriHandleDelegate", "homeGameTab: " + r4, new Object[0]);
        final String r6 = r4.getQueryParameter("tab_id");
        ServiceManager.v().d(com.yy.hiyo.newhome.v5.d.class, new a1(this, r6, r4));
    }

    private /* synthetic */ void T3() {
        Q6();
    }

    private /* synthetic */ void T4(Uri r1) {
        b7(r1);
    }

    private /* synthetic */ void T5() {
        k7(com.yy.framework.core.d.OPEN_MY_GAME_LIST_WINDOW);
    }

    private void T6(Uri r5) {
        if (com.yy.base.logger.m.o() == true) goto L6;
        if (r5 == null) goto L6;
        com.yy.base.logger.m.l("UriHandleDelegate", "open single game list from shortcut uri: %s", new Object[]{r5});
    L6:
        String r6 = r5.getQueryParameter("gameid");
        c8(r6, false);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024337").p("function_id", "desk_ent_click").p("page_id", "1").p("gid", r6).p("token", ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getAlgorithmTokenUrlencode()));
    }

    private com.yy.appbase.deeplink.data.b T7(Uri r8, int r9, Object r10) {
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, new d0(this));
    }

    public static /* synthetic */ void U(l5 r0, Uri r1) {
        r0.J4(r1);
    }

    public static /* synthetic */ void U0(Uri r0) {
        j5(r0);
    }

    public static /* synthetic */ void U1(com.yy.base.taskexecutor.job.e r0) {
        t5(r0);
    }

    private void U2(Uri r2, Object r3) {
        ServiceManager.v().d(com.yy.hiyo.newhome.v5.d.class, new com.yy.hiyo.module.yyuri.v());
    }

    private /* synthetic */ void U3(Uri r1) {
        J6(r1);
    }

    private /* synthetic */ void U4(Uri r1) {
        y7(r1);
    }

    private static /* synthetic */ void U5() {
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.OPEN_NOTICE_START_SHOW_LIST);
    }

    private void U6(Uri r2) {
        ((com.yy.hiyo.matchlistbase.b) ServiceManager.v().U(com.yy.hiyo.matchlistbase.b.class)).xz("4");
    }

    private com.yy.appbase.deeplink.data.b U7(Uri r8, int r9, Object r10) {
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, new c1());
    }

    public static /* synthetic */ void V(Uri r0, com.yy.hiyo.cactivity.base.service.d r1) {
        H5(r0, r1);
    }

    public static /* synthetic */ void V0(l5 r0, Uri r1, Object r2) {
        r0.f4(r1, r2);
    }

    public static /* synthetic */ void V1(Message r0, com.yy.hiyo.gamelist.base.service.a r1) {
        b5(r0, r1);
    }

    private void V2(Uri r5, Object r6) {
        long r0 = com.yy.base.utils.p1.X(r5.getQueryParameter("otherUid"));
        if (r0 > 0) goto L5;
        return;
    L5:
        String r7 = r5.getQueryParameter("gameId");
        Message r8 = Message.obtain();
        r8.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r2 = new Bundle();
        r2.putLong("target_uid", r0);
        if (TextUtils.isEmpty(r7) == true) goto L8;
        r2.putString("im_game_id", r7);
    L8:
        r8.setData(r2);
        com.yy.framework.core.v.r().n(r8);
    }

    private /* synthetic */ void V3(Uri r1) {
        a7(r1);
    }

    private /* synthetic */ void V4(Uri r1) {
        k8(r1);
    }

    private static /* synthetic */ void V5(Uri r1, Object r2) {
        String r3 = r1.getQueryParameter("said");
        if (TextUtils.isEmpty(r3) == true) goto L5;
    L7:
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.im.m.p;
        r4.obj = r3;
        com.yy.framework.core.v.r().v(r4);
        return;
    L5:
        if ((r2 instanceof String) == false) goto L7;
        r3 = (String) r2;
        goto L7
    }

    private void V6(Uri r3) {
        ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).j3(r3);
    }

    private void V7(final Uri r4, final Object r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        ServiceManager.v().d(com.yy.hiyo.newhome.v5.d.class, new s0(r4, r5));
    }

    public static /* synthetic */ void W(l5 r0, Uri r1) {
        r0.E4(r1);
    }

    public static /* synthetic */ void W0(Uri r0) {
        Z2(r0);
    }

    public static /* synthetic */ void W1(androidx.core.util.a r0, androidx.core.util.a r1, GameInfo r2) {
        w5(r0, r1, r2);
    }

    private boolean W2(Uri r3, String r4) {
        if ("1".equals(r3.getQueryParameter("isamongus")) == false) goto L6;
        ((com.yy.hiyo.amongus.base.d) ServiceManager.v().U(com.yy.hiyo.amongus.base.d.class)).A4(r4, new l(this, r3, r4));
        return true;
    L6:
        return false;
    }

    private /* synthetic */ void W3(Uri r1) {
        P7(r1);
    }

    private /* synthetic */ void W4(Uri r1) {
        B7(r1);
    }

    private static /* synthetic */ void W5(final Uri r1, final Object r2, com.yy.hiyo.newhome.v5.d r3) {
        r3.V4(null);
        com.yy.base.taskexecutor.u.X(new k1(r1, r2), 200);
    }

    private void W6(Uri r8) {
        int r1 = com.yy.base.utils.p1.N(r8.getQueryParameter("id"));
        int r3 = com.yy.base.utils.p1.N(r8.getQueryParameter("sub_id"));
        boolean r9 = r8.getBooleanQueryParameter("hide_panel", false);
        Message r5 = new Message();
        r5.what = com.yy.hiyo.channel.b.F;
        Bundle r6 = new Bundle();
        r6.putInt("id", r1);
        r6.putInt("sub_id", r3);
        r6.putBoolean("hide_panel", r9);
        r5.setData(r6);
        com.yy.framework.core.v.r().v(r5);
    }

    private void W7(long r4) {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", r4);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.m;
        r1.putBoolean("xiaolang_from_push", false);
        l7(r0);
    }

    public static /* synthetic */ void X(l5 r0, Uri r1, Object r2) {
        r0.O3(r1, r2);
    }

    public static /* synthetic */ void X0(l5 r0, Uri r1) {
        r0.t4(r1);
    }

    public static /* synthetic */ void X1(l5 r0) {
        r0.y3();
    }

    private void X2(Uri r7, Object r8) {
        String r2 = r7.getQueryParameter("gameId");
        String r3 = r7.getQueryParameter("shortcut");
    L9:
        e = move-exception;
        e.printStackTrace();
    L12:
        if (((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r2) == null) goto L14;
        boolean r9 = r7.getBooleanQueryParameter("ignoreGaming", true);
        GameInfo r1 = ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).qw();
        if (r1 == null) goto L32;
        if (r9 == true) goto L30;
        return;
    L30:
        if (com.yy.base.utils.p1.k(r1.gid, r2) == true) goto L37;
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).eM(new c(this, r7, r2));
        return;
    L37:
        return;
    L32:
        Y2(r7, r2);
        return;
    L14:
        if (((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).isAllGameListReady() == false) goto L16;
        String r10 = r7.getQueryParameter("tipsNotFound");
        if (TextUtils.isEmpty(r10) == true) goto L23;
        com.yy.appbase.ui.toast.h.c(r10, 0);
    L24:
        this.c = null;
        ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).removeGameInfoListener(this.f);
        com.yy.base.taskexecutor.u.Z(this.e);
        return;
    L23:
        ToastUtils.l(com.yy.base.g.b, R.string.tips_game_not_found);
        goto L24
    L16:
        if (this.c != null) goto L18;
        this.c = new Pair(r7, r8);
        ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).addGameInfoListener(this.f, false);
        com.yy.base.taskexecutor.u.X(this.e, 2000);
    L18:
        com.yy.base.logger.m.l("UriHandleDelegate", "jumpGame return ,gameInfo == null", new Object[0]);
        return;
    L4:
        if (com.yy.base.utils.p1.G(r3) == false) goto L12;
        if (Boolean.parseBoolean(r3) == false) goto L12;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20037895").p("function_id", "shortcut_icon_click").p("gid", r2));     // Catch: Exception -> L9
        goto L12
    }

    private /* synthetic */ void X3(Uri r1) {
        O7(r1);
    }

    private /* synthetic */ void X4(Uri r1) {
        z7(r1);
    }

    private static /* synthetic */ void X5() {
        com.yy.framework.core.v.r().a(com.yy.hiyo.login.s0.t);
    }

    private void X6() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.r1();
        r0.isShowBackBtn = true;
        r0.isFullScreen = false;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        r0.title = com.yy.base.utils.x0.k(R.string.user_level_page_title);
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 != null) goto L5;
        return;
    L5:
        com.yy.appbase.service.h0 r2 = (com.yy.appbase.service.h0) r1.U(com.yy.appbase.service.h0.class);
        if (r2 != null) goto L8;
        return;
    L8:
        r2.loadUrl(r0);
    }

    private void X7() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.n;
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", 13);
        r0.setData(r1);
        l7(r0);
    }

    public static /* synthetic */ void Y(l5 r0, Uri r1, Object r2) {
        r0.l4(r1, r2);
    }

    public static /* synthetic */ void Y0(l5 r0, Uri r1) {
        r0.R4(r1);
    }

    public static /* synthetic */ void Y1(l5 r0, HashMap r1, boolean r2, String r3) {
        r0.e5(r1, r2, r3);
    }

    private void Y2(Uri r36, String r37) {
        boolean r4 = r36.getBooleanQueryParameter("scrollTo", true);
        boolean r7 = r36.getBooleanQueryParameter("autoMatch", false);
        boolean r9 = r36.getBooleanQueryParameter("show_guide", false);
        boolean r11 = r36.getBooleanQueryParameter("createNewIfNoRoom", false);
        boolean r13 = r36.getBooleanQueryParameter("jumpHome", true);
        String r15 = r36.getQueryParameter("openGameSource");
        String r3 = r36.getQueryParameter("roomId");
        String r14 = r36.getQueryParameter("extend");
        String r16 = r36.getQueryParameter("sourceGameId");
        String r17 = r36.getQueryParameter("game_extra_from");
        String r18 = r36.getQueryParameter("in_ddl_source");
        String r19 = r36.getQueryParameter("ddl_source");
        String r110 = r36.getQueryParameter("dl_param_1");
        String r111 = r36.getQueryParameter("dl_param_2");
        String r112 = r36.getQueryParameter("back_handle_uri");
        String r113 = r36.getQueryParameter("coinGrade");
        if (TextUtils.isEmpty(r112) == true) goto L6;
        ServiceManager.v().d(com.yy.hiyo.newhome.v5.b.class, new com.yy.hiyo.module.yyuri.b());
    L6:
        final Message r0 = Message.obtain();
        r0.obj = r37;
        Bundle r1 = new Bundle();
        r1.putBoolean("scrollTo", r4);
        r1.putBoolean("autoStart", true);
        r1.putBoolean("jumpHome", r13);
        r1.putBoolean("show_guide", r9);
        r1.putBoolean("autoMatch", r7);
        r1.putBoolean("createNewIfNoRoom", r11);
        r1.putString("roomId", r3);
        r1.putString("openGameSource", r15);
        r1.putString("extend", r14);
        r1.putString("sourceGameId", r16);
        r1.putString("coinGrade", r113);
        r1.putString("game_extra_from", r17);
        r1.putString("in_ddl_source", r18);
        r1.putString("ddl_source", r19);
        r1.putString("dl_param_1", r110);
        r1.putString("dl_param_2", r111);
        r1.putString("back_handle_uri", r112);
        r1.putString("first_ent_type", r36.getQueryParameter("first_ent_type"));
        r1.putString("second_ent_type", r36.getQueryParameter("second_ent_type"));
        r1.putString("third_ent_type", r36.getQueryParameter("third_ent_type"));
        r1.putString("comment_field", r36.getQueryParameter("comment_field"));
        r1.putString("game_ent_deep_uri", r36.toString());
        if (com.yy.base.utils.r.e(r36.getQueryParameter("back_to_channel_list")) == true) goto L9;
        r1.putBoolean("back_to_channel_list", r36.getBooleanQueryParameter("back_to_channel_list", false));
    L9:
        r0.setData(r1);
        ServiceManagerProxy.c().d(com.yy.hiyo.gamelist.base.service.a.class, new a2(r0));
        this.c = null;
        ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).removeGameInfoListener(this.f);
        com.yy.base.taskexecutor.u.Z(this.e);
        if (r13 == false) goto L13;
        ServiceManager.v().d(com.yy.hiyo.newhome.v5.d.class, new l2());
        return;
    }

    private /* synthetic */ void Y3(Uri r1, Object r2) {
        i7(r1, r2);
    }

    private /* synthetic */ void Y4(String r2, Uri r3, com.yy.hiyo.gamelist.base.service.b r4) {
        com.yy.base.taskexecutor.u.V(500, new f(this, r4, r2, r3));
    }

    private static /* synthetic */ void Y5() {
        com.yy.framework.core.v.r().a(com.yy.hiyo.login.s0.u);
    }

    private void Y6(Uri r5, Object r6) {
        boolean r0 = true;
        com.yy.base.logger.m.l("UriHandleDelegate", "openVoiceRoomList %s", new Object[]{r5});
        if (r5 == null) goto L5;
        r0 = r5.getBooleanQueryParameter("show_invite", true);
    L5:
        StartUpBridgeHelper.a.b().getHomeMainModel();
        com.yy.base.utils.d1.u("channel_show_invite", r0);
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.g.b;
        Bundle r2 = new Bundle();
        r2.putParcelable("uri", r5);
        if ((r6 instanceof Integer) == false) goto L8;
        r2.putInt("home_page_from", ((Integer) r6).intValue());
    L8:
        r1.setData(r2);
        com.yy.framework.core.v.r().v(r1);
    }

    private com.yy.appbase.deeplink.data.b Y7(Uri r11, int r12, Object r13) {
        com.yy.base.logger.m.l("UriHandleDelegate", "toPhonePwdManage uri: " + r11, new Object[0]);
        AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        if (r0 != null) goto L5;
    L25:
        com.yy.base.logger.m.w("UriHandleDelegate", "toPhonePwdManage ignore, 当前不支持处理手机密码", new Object[0]);
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, null);
    L5:
        if (r0.showPwdManage() == false) goto L25;
        String r2 = r11.getQueryParameter("type");
        if (com.yy.base.utils.p1.k(r2, "setPwd") == false) goto L15;
        if (r0.hasPhonePwd == false) goto L12;
        com.yy.base.logger.m.w("UriHandleDelegate", "toPhonePwdManage setPwd ignore, 已经设置过密码", new Object[0]);
    L22:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, null);
    L12:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, new com.yy.appbase.deeplink.data.a(false), new x0());
    L15:
        if (com.yy.base.utils.p1.k(r2, "resetPwd") == false) goto L24;
        if (r0.hasPhonePwd == true) goto L19;
        com.yy.base.logger.m.w("UriHandleDelegate", "toPhonePwdManage resetPwd ignore, 没有设置过密码，不能重置", new Object[0]);
        goto L22
    L19:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, new com.yy.appbase.deeplink.data.a(false), new y0());
    L24:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, new com.yy.appbase.deeplink.data.a(false), new z0());
    }

    public static /* synthetic */ void Z(DeepLinkParam r0, com.yy.hiyo.newhome.v5.dialog.d r1) {
        P5(r0, r1);
    }

    public static /* synthetic */ void Z0(l5 r0, Uri r1) {
        r0.S3(r1);
    }

    public static /* synthetic */ void Z1() {
        Z5();
    }

    private static /* synthetic */ void Z2(Uri r10) {
        String r1 = r10.getQueryParameter("gid");
        String r3 = r10.getQueryParameter("name");
        String r5 = r10.getQueryParameter("cover");
        Boolean r7 = Boolean.valueOf(r10.getBooleanQueryParameter("usedGid", false));
        if (TextUtils.isEmpty(r1) == true) goto L6;
        Message r8 = Message.obtain();
        r8.what = com.yy.appbase.a.d.M0;
        Bundle r9 = new Bundle();
        r9.putString("gid", r1);
        r9.putString("name", r3);
        r9.putString("cover", r5);
        r9.putBoolean("usedGid", r7.booleanValue());
        r9.putParcelable("uri", r10);
        r8.setData(r9);
        com.yy.framework.core.v.r().v(r8);
        return;
    }

    private /* synthetic */ void Z3(Uri r1, Object r2) {
        Y6(r1, r2);
    }

    private /* synthetic */ void Z4(final String r3, final Uri r4, com.yy.hiyo.newhome.v5.d r5) {
        r5.ZK(null);
        if (com.yy.base.utils.p1.E(r3) == false) goto L5;
        return;
    L5:
        ServiceManager.v().d(com.yy.hiyo.gamelist.base.service.b.class, new g1(this, r3, r4));
    }

    private static /* synthetic */ void Z5() {
        com.yy.framework.core.v.r().a(com.yy.hiyo.main.msg.a.C);
    }

    private void Z6(Uri r7) {
        com.yy.base.logger.m.l("UriHandleDelegate", "openVoiceRoomNoMatchGame %s", new Object[]{r7});
        if (r7 == null) goto L8;
        String r2 = r7.getQueryParameter("id");
        boolean r3 = r7.getBooleanQueryParameter("show_guide", false);
        if (ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class) == null) goto L9;
        ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).addGameInfoListener(new m(this, r2, r7, r3), true);
        return;
    L9:
        return;
    }

    private com.yy.appbase.deeplink.data.b Z7(Uri r9, int r10, Object r11) {
        String r0 = r9.getQueryParameter("tab");
        com.yy.base.logger.m.l("UriHandleDelegate", "toPlaySubTab " + r0, new Object[0]);
        if (com.yy.base.utils.p1.E(r0) == false) goto L7;
        return new com.yy.appbase.deeplink.data.b(r9, r10, r11, null, null);
    L7:
        return new com.yy.appbase.deeplink.data.b(r9, r10, r11, new com.yy.appbase.deeplink.data.a(PlayTabType.Companion.a(r0), PageType.PLAY), new m0());
    }

    public static /* synthetic */ void a0(Uri r0, com.yy.hiyo.newchannellist.h r1) {
        c6(r0, r1);
    }

    public static /* synthetic */ void a1(l5 r0, Uri r1) {
        r0.X3(r1);
    }

    public static /* synthetic */ void a2(l5 r0, Uri r1) {
        r0.d4(r1);
    }

    private static /* synthetic */ void a3(Uri r14) {
        long r1 = com.yy.base.utils.p1.X(r14.getQueryParameter("imTargetUid"));
        String r4 = r14.getQueryParameter("gid");
        String r6 = r14.getQueryParameter("roomName");
        boolean r9 = r14.getBooleanQueryParameter("mini", false);
        boolean r11 = r14.getBooleanQueryParameter("gameCardList", false);
        boolean r15 = r14.getBooleanQueryParameter("openShare", false);
        if (TextUtils.isEmpty(r4) == true) goto L6;
        Message r8 = Message.obtain();
        r8.what = com.yy.appbase.a.d.L0;
        Bundle r13 = new Bundle();
        r13.putString("gid", r4);
        r13.putBoolean("mini", r9);
        r13.putBoolean("gameCardList", r11);
        r13.putLong("imTargetUid", r1);
        r13.putString("roomName", r6);
        r13.putBoolean("openShare", r15);
        r8.setData(r13);
        com.yy.framework.core.v.r().v(r8);
        return;
    }

    private /* synthetic */ void a4(Uri r1) {
        a7(r1);
    }

    private static /* synthetic */ void a5(com.yy.hiyo.newhome.v5.b r1) {
        r1.lK(false);
    }

    private static /* synthetic */ void a6() {
        ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).m5(null, null);
    }

    private void a7(Uri r4) {
        final com.yy.hiyo.newchannellist.f0 r0 = new com.yy.hiyo.newchannellist.f0(r4);
        ServiceManager.v().d(com.yy.hiyo.newhome.v5.d.class, new e0(r0));
    }

    private void a8() {
        W7(16);
    }

    public static /* synthetic */ void b0(Uri r0, com.yy.hiyo.channel.base.service.c0 r1) {
        g5(r0, r1);
    }

    public static /* synthetic */ void b1(l5 r0) {
        r0.A3();
    }

    public static /* synthetic */ void b2(l5 r0, Uri r1) {
        r0.A4(r1);
    }

    private static /* synthetic */ void b3(com.yy.hiyo.newhome.v5.b r1) {
        r1.lK(false);
    }

    private /* synthetic */ void b4(Uri r1) {
        N7(r1);
    }

    private static /* synthetic */ void b5(Message r0, com.yy.hiyo.gamelist.base.service.a r1) {
        r1.vL(r0);
    }

    private /* synthetic */ void b6(Uri r3) {
        ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).e8(r3, new r(this));
    }

    private void b7(Uri r2) {
        ((com.yy.hiyo.plugintools.base.voter.b) ((com.yy.hiyo.channel.base.l) ServiceManager.v().U(com.yy.hiyo.channel.base.l.class)).T0().c3(com.yy.hiyo.plugintools.base.voter.b.class)).Yd();
    }

    private void b8(Uri r3) {
        if (r3 == null) goto L8;
        SingleGameLinkParam r0 = new SingleGameLinkParam();
        r0.businessId = r3.getQueryParameter("business_id");
        r0.gameId = r3.getQueryParameter("game_id");
        if (com.yy.base.utils.p1.k(r3.getQueryParameter("is_first_launch"), "true") == false) goto L6;
        r0.isFirstLaunch = true;
    L6:
        com.yy.hiyo.game.service.bean.k r4 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_URI);
        r4.d(r0);
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).l6(r4, 3);
        return;
    }

    public static /* synthetic */ void c0(Throwable r0) {
        x5(r0);
    }

    public static /* synthetic */ void c1(Uri r0) {
        E5(r0);
    }

    public static /* synthetic */ void c2(l5 r0) {
        r0.i3();
    }

    private static /* synthetic */ void c3(Uri r16, com.yy.hiyo.gamelist.base.service.a r17) {
        String r4 = r16.getQueryParameter("gid");     // Catch: Exception -> L5
        boolean r8 = r16.getBooleanQueryParameter("top", false);     // Catch: Exception -> L5
        boolean r7 = r16.getBooleanQueryParameter("start", false);     // Catch: Exception -> L5
        boolean r2 = r16.getBooleanQueryParameter("ddl", false);     // Catch: Exception -> L5
        boolean r9 = r16.getBooleanQueryParameter("scroll", false);     // Catch: Exception -> L5
        r17.uo(new com.yy.hiyo.gamelist.base.bean.e(r2, com.yy.base.utils.p1.W(r16.getQueryParameter("index"), -1), r4, com.yy.base.utils.p1.W(r16.getQueryParameter("tid"), -1), r7, r8, r9, r16, com.yy.base.utils.p1.R(new Object[]{r16.getQueryParameter("tType"), ""}), com.yy.base.utils.p1.R(new Object[]{r16.getQueryParameter("cType"), ""})));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("UriHandleDelegate", "toGameListPage: " + e, new Object[0]);
    }

    private /* synthetic */ void c4() {
        Q6();
    }

    private static /* synthetic */ void c5(com.yy.hiyo.newhome.v5.d r1) {
        r1.ZK(null);
    }

    private static /* synthetic */ void c6(Uri r2, com.yy.hiyo.newchannellist.h r3) {
        String r4 = r2.getQueryParameter("defaultSelectGame");
        if (com.yy.base.utils.r.e(r4) == false) goto L5;
        r3.ow(null);
        return;
    L5:
        r3.ow(new Game(r4, ""));
    }

    private void c7(Uri r14) {
        if (r14 == null) goto L21;
        int r1 = com.yy.base.utils.p1.N(r14.getQueryParameter("tab"));
        int r3 = com.yy.base.utils.p1.N(r14.getQueryParameter("fromType"));
        boolean r4 = r14.getBooleanQueryParameter("crystalTab", false);
        boolean r5 = r14.getBooleanQueryParameter("onlyNativeRecharge", false);
        String r8 = r14.getQueryParameter("actId");
        String r10 = r14.getQueryParameter("pageId");
        String r15 = r14.getQueryParameter("gid");
        Message r11 = Message.obtain();
        Bundle r12 = new Bundle();
        r12.putInt("tab", r1);
        r12.putBoolean("onlyNativeRecharge", r5);
        r12.putBoolean("crystal_tab", r4);
        if (r3 > 0) goto L6;
        r3 = 1001;
    L6:
        r12.putInt("fromType", r3);
        r12.putString("actId", r8);
        r12.putString("pageId", r10);
        String r0 = com.yy.base.env.l.l();
        if (TextUtils.isEmpty(r15) == false) goto L10;
        r15 = com.yy.base.env.l.q();
    L10:
        if (TextUtils.isEmpty(r0) == true) goto L17;
        r12.putString("roomId", r0);
        com.yy.hiyo.channel.base.l r2 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r2 == null) goto L17;
        com.yy.hiyo.channel.base.service.j r6 = r2.tm(r0);
        if (r6 == null) goto L17;
        r15 = r6.R2().yf().getPluginId();
        r12.putInt("plugin_type", r6.R2().yf().mode);
        r12.putBoolean("is_on_seat", r6.T2().W8());
    L17:
        if (TextUtils.isEmpty(r15) == true) goto L19;
        r12.putString("gameId", r15);
    L19:
        r11.setData(r12);
        r11.what = com.yy.appbase.a.f;
        l7(r11);
        return;
    }

    private void c8(String r3, boolean r4) {
        com.yy.hiyo.game.service.bean.k r0 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_URI);
        r0.e(r3);
        if (r4 == false) goto L5;
        r0.f("selectDownloadGame");
    L5:
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).l6(r0, 3);
    }

    public static /* synthetic */ void d0() {
        o3();
    }

    public static /* synthetic */ void d1(l5 r0, Uri r1) {
        r0.C4(r1);
    }

    public static /* synthetic */ void d2(l5 r0, Uri r1, Object r2) {
        r0.Y3(r1, r2);
    }

    private /* synthetic */ void d3(String r3, Uri r4) {
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(r3).x().zb(new y(this, r3, r4));
    }

    private /* synthetic */ void d4(Uri r1) {
        n6(r1);
        F2(r1);
    }

    private /* synthetic */ void d5(Uri r9, String r10) {
        String r0 = r9.getQueryParameter("namespace");
        boolean r1 = r9.getBooleanQueryParameter("backSquare", false);
        boolean r4 = r9.getBooleanQueryParameter("showSquareEntry", false);
        String r5 = r9.getQueryParameter("backTagId");
        int r11 = com.yy.base.utils.p1.W(r9.getQueryParameter("doAction"), 0);
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.C0726a.a;
        Bundle r6 = new Bundle();
        r6.putSerializable("bbs_post_detail_postid", r10);
        r6.putBoolean("needBackToSquare", r1);
        r6.putInt("bbs_post_detail_from", 7);
        r6.putBoolean("showSquareEntry", r4);
        r6.putString("bbs_post_detail_back_tagId", r5);
        if (com.yy.base.utils.p1.E(r0) == true) goto L5;
        r6.putString("bbs_post_detail_aid", r0);
    L5:
        r6.putInt("bbs_post_detail_do_action", r11);
        if (r11 == 0) goto L8;
        r6.putInt("bbs_post_detail_from", 27);
    L8:
        r2.setData(r6);
        l7(r2);
    }

    private static /* synthetic */ void d6(ServiceManager r2, final Uri r3, com.yy.hiyo.newhome.v5.d r4) {
        r4.m5(TabType.GANG_UP, null);
        r2.d(com.yy.hiyo.newchannellist.h.class, new v1(r3));
    }

    private void d7(Uri r8, Object r9) {
        List<String> r0 = r8.getPathSegments();
        if (r0 == null) goto L47;
        int r2 = 2;
        if (r0.size() < 2) goto L49;
        String r1 = r0.get(1);
        if (com.yy.base.utils.d1.g("web_uri_need_decode", false) == false) goto L11;
        r1 = Uri.decode(r1);
    L11:
        if (TextUtils.isEmpty(r1) == false) goto L15;
        R2(r9);
        return;
    L15:
        if (com.yy.base.utils.p1.J(r8.getQueryParameter("startIntent")) == false) goto L18;
        n7(r1, r8.getQueryParameter("packageName"));
        R2(r9);
        return;
    L18:
        WebEnvSettings r3 = WebEnvSettings.obtain();
        r3.url = r1;
        r3.usePageTitle = r8.getBooleanQueryParameter("usePageTitle", true);
        r3.title = r8.getQueryParameter("title");
        r3.isFullScreen = r8.getBooleanQueryParameter("isFullScreen", false);
        r3.isShowBackBtn = r8.getBooleanQueryParameter("isShowBackBtn", true);
        r3.isDialogLayer = r8.getBooleanQueryParameter("isDialogLayer", false);
        r3.isExpandTopNotch = r8.getBooleanQueryParameter("isExpandTopNotch", false);
        r3.disablePullRefresh = r8.getBooleanQueryParameter("disablePullRefresh", false);
        r3.isShowNavigationBar = r8.getBooleanQueryParameter("isShowNavigationBar", true);
        r3.isShowStatusBar = r8.getBooleanQueryParameter("isShowStatusBar", true);
        r3.isBackToSquare = r8.getBooleanQueryParameter("backToSquare", false);
        r3.isBackTeamUp = r8.getBooleanQueryParameter("backListOrTeamUpTest", false);
        r3.currentCloseIsNoAnimateAndDelayPop = r8.getBooleanQueryParameter("backNoAnimaAndDelayPop", false);
        if (r8.getBooleanQueryParameter("forbidDownloadLoading", false) == false) goto L23;
        Boolean r5 = Boolean.TRUE;
    L21:
        r3.setBussinessTag("forbidDownloadLoading", r5);
    L26:
        if (r3.isBackTeamUp == false) goto L28;
        r3.currentCloseIsNoAnimateAndDelayPop = true;
    L28:
        r3.useYYJsInterface = r8.getBooleanQueryParameter("useYyJsInterface", false);
        String r6 = r8.getQueryParameter("backUrl");
        if (TextUtils.isEmpty(r6) == true) goto L31;
        r3.setBussinessTag("backUrl", r6);
        ServiceManager.v().d(com.yy.hiyo.newhome.v5.b.class, new w0());
    L31:
        int r4 = com.yy.base.utils.p1.N(r8.getQueryParameter("backStyle"));
        if (r4 == 0) goto L35;
        r2 = r4;
    L35:
        r3.backStyle = r2;
        String r7 = r8.getQueryParameter("backgroundColor");
        int r10 = -1;
        if (com.yy.base.utils.r.e(r7) == true) goto L39;
        r10 = com.yy.base.utils.i.f("#" + r7, -1);
    L39:
        r3.webViewBackgroundColor = r10;
        if (com.yy.base.utils.p1.N(r8.getQueryParameter("coverStyle")) != 1) goto L43;
        r3.webWindowAnimator = false;
        r3.hideLastWindow = false;
        r3.isFullScreen = true;
        r3.disablePullRefresh = true;
        r3.usePageTitle = false;
    L43:
        if ((r9 instanceof com.yy.hiyo.channel.base.js.a) == false) goto L45;
        ((com.yy.hiyo.channel.base.js.a) r9).a(r3);
        return;
    L45:
        r3.isFromDeepLink = r9 instanceof DeepLinkBundle;
        ((com.yy.appbase.service.h0) ServiceManagerProxy.d().U(com.yy.appbase.service.h0.class)).loadUrl(r3);
        return;
    L23:
        if ((r9 instanceof Boolean) == false) goto L26;
        r5 = (Boolean) r9;
        goto L21
    L49:
        return;
    }

    private void d8(Uri r3, Object r4) {
        ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).cK(r3, r4);
    }

    public static /* synthetic */ void e0(l5 r0, Uri r1) {
        r0.F3(r1);
    }

    public static /* synthetic */ void e1() {
        U5();
    }

    public static /* synthetic */ void e2() {
        X5();
    }

    private static /* synthetic */ void e3(Uri r7) {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        String r2 = r7.getQueryParameter("gameId");
        if (TextUtils.isEmpty(r2) == false) goto L8;
        r2 = r7.getQueryParameter("gameid");
    L8:
        List<GameInfo> r8 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getHomeGameInfoList();
        if (r8 != null) goto L12;
        com.yy.base.logger.m.o();
        return;
    L12:
        int r3 = 0;
    L14:
        if (r3 >= r8.size()) goto L20;
        if (r2 == null) goto L19;
        if (r2.equals(r8.get(r3).getGid()) == false) goto L19;
        GameInfo r9 = r8.get(r3);
    L21:
        if (r9 != null) goto L24;
        return;
    L24:
        if (((IGameService) ServiceManagerProxy.d().U(IGameService.class)).ry(r9) == false) goto L26;
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).R6(((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r2), new com.yy.hiyo.game.service.bean.i(GameContextDef$JoinFrom.FROM_HOME), null);
        return;
    L26:
        r9.downloadInfo.setFrom(GameDownloadInfo.DownloadFrom.web);
        ((IGameService) ServiceManagerProxy.d().U(IGameService.class)).Jk(r9);
        return;
    L19:
        r3 = r3 + 1;
        goto L14
    L20:
        r9 = null;
        goto L21
    }

    private static /* synthetic */ void e4() {
        ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).mJ(null);
    }

    private /* synthetic */ void e5(HashMap r3, boolean r4, String r5) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.v;
        r0.arg1 = 2;
        r0.obj = r3;
        if (r4 == false) goto L7;
        ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.d().U(com.yy.hiyo.newhome.v5.d.class)).mJ(null);
        com.yy.base.logger.m.l("UriHandleDelegate", "openBbsPublishPost", new Object[0]);
    L5:
        l7(r0);
        return;
    L7:
        if (com.yy.base.utils.r.e(r5) == true) goto L5;
        ((com.yy.hiyo.bbs.base.service.j) ServiceManagerProxy.d().U(com.yy.hiyo.bbs.base.service.j.class)).tD(r5, new c0(this, r3, r0));
    }

    private static /* synthetic */ void e6(final Uri r3) {
        final ServiceManager r0 = ServiceManager.v();
        r0.d(com.yy.hiyo.newhome.v5.d.class, new n1(r0, r3));
        com.yy.base.utils.d1.x("KEY_TIME_TO_ENTER_MBLL_FROM_DEEPLINK", System.currentTimeMillis());
    }

    private void e7(Uri r32, Bundle r33) {
        int r3 = com.yy.base.utils.p1.N(r32.getQueryParameter("category"));
        long r5 = com.yy.base.utils.p1.P(r32.getQueryParameter("tabId"));
        long r8 = com.yy.base.utils.p1.P(r32.getQueryParameter("secondTabId"));
        long r11 = com.yy.base.utils.p1.P(r32.getQueryParameter("dressId"));
        boolean r15 = r32.getBooleanQueryParameter("isMeTab", false);
        boolean r10 = r32.getBooleanQueryParameter("isAllTab", false);
        boolean r12 = r32.getBooleanQueryParameter("openDress", false);
        boolean r9 = r32.getBooleanQueryParameter("isWear", false);
        long r23 = com.yy.base.utils.p1.P(r32.getQueryParameter("ownerUid"));
        int r4 = com.yy.base.utils.p1.O(r32.getQueryParameter("source"), 0);
        String r6 = r32.getQueryParameter("actId");
        String r0 = r32.getQueryParameter("suitList");
        if (r23 != com.yy.appbase.account.b.n()) goto L5;
        boolean r14 = true;
    L6:
        r33.putBoolean("isMeTab", r14);
        r33.putBoolean("isAllTab", r10);
        r33.putBoolean("openDress", r12);
        r33.putBoolean("isWear", r9);
        r33.putInt("category", r3);
        r33.putLong("tabId", r5);
        r33.putLong("secondTabId", r8);
        r33.putLong("dressId", r11);
        r33.putInt("source", r4);
        if (TextUtils.isEmpty(r6) == true) goto L10;
        r33.putString("actId", r6);
    L10:
        if (TextUtils.isEmpty(r0) == true) goto L13;
        r33.putString("suitList", r0);
        return;
    L13:
        return;
    L5:
        r14 = r15;
        goto L6
    }

    private void e8(Uri r3) {
        ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).mG(r3);
    }

    public static /* synthetic */ void f0(Uri r0, GameInfo r1) {
        o5(r0, r1);
    }

    public static /* synthetic */ void f1(l5 r0, Uri r1) {
        r0.V3(r1);
    }

    public static /* synthetic */ void f2(l5 r0, Uri r1) {
        r0.J3(r1);
    }

    private /* synthetic */ void f3(Uri r1, Object r2) {
        B6(r1, r2);
    }

    private /* synthetic */ void f4(Uri r1, Object r2) {
        A6(r1, r2);
    }

    private static /* synthetic */ void f5(Uri r4, String r5) {
        boolean r1 = false;
        if (r4.getBooleanQueryParameter("backSquare", false) == false) goto L5;
    L6:
        r1 = true;
    L7:
        com.yy.framework.core.v.r().d(com.yy.appbase.a.s.a, -1, -1, new com.yy.hiyo.bbs.base.bean.w0(r5, 6, r1));
        return;
    L5:
        if (r4.getBooleanQueryParameter("backToSquare", false) == false) goto L7;
        goto L6
    }

    private void f6(Uri r4, Object r5) {
        com.yy.base.logger.m.l("UriHandleDelegate", "open profile window:%s", new Object[]{String.valueOf(com.yy.appbase.account.b.n())});
        ProfileReportBean r6 = new ProfileReportBean();
        r6.setUid(Long.valueOf(com.yy.appbase.account.b.n()));
        r6.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.a()));
        Boolean r7 = Boolean.TRUE;
        r6.setHadShowTip(r7);
        r6.setSource(0);
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r6);
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.f, -1, -1, r7);
    }

    private HashMap<String, String> f7(Uri r6) {
        HashMap<String, String> r0 = new HashMap();
        String r7 = r6.getEncodedQuery();
        if (com.yy.base.utils.r.e(r7) == false) goto L5;
        return r0;
    L5:
        int r1 = 0;
    L6:
        int r2 = r7.indexOf(38, r1);
        if (r2 != (-1)) goto L9;
        r2 = r7.length();
    L9:
        int r4 = r7.indexOf(61, r1);
        if (r4 > r2) goto L12;
        if (r4 == (-1)) goto L12;
    L13:
        String r3 = r7.substring(r1, r4);
        if (r4 >= r2) goto L16;
        String r5 = r7.substring(r4 + 1, r2);
    L17:
        r0.put(Uri.decode(r3), Uri.decode(r5));
        r1 = r2 + 1;
        if (r1 < r7.length()) goto L6;
        return r0;
    L16:
        r5 = "";
    L12:
        r4 = r2;
        goto L13
    }

    private void f8(Uri r3) {
        ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).qK(r3);
    }

    public static /* synthetic */ void g0(l5 r0, Uri r1) {
        r0.z3(r1);
    }

    public static /* synthetic */ void g1(l5 r0) {
        r0.m3();
    }

    public static /* synthetic */ void g2(com.yy.hiyo.newhome.v5.b r0) {
        a5(r0);
    }

    private /* synthetic */ void g3(Uri r1, Object r2) {
        d7(r1, r2);
    }

    private /* synthetic */ void g4(Uri r1) {
        f8(r1);
    }

    private static /* synthetic */ void g5(Uri r0, com.yy.hiyo.channel.base.service.c0 r1) {
        r1.e6(r0.toString());
    }

    private void g6(String r6, boolean r7, String r8, GameMessageModel r9) {
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class);
        if (r0 == null) goto L21;
        if (r9 == null) goto L23;
        GameInfo r10 = r0.getGameInfoByGid(r6);
        if (r7 == false) goto L22;
        com.yy.appbase.service.g0 r11 = (com.yy.appbase.service.g0) ServiceManagerProxy.d().U(com.yy.appbase.service.g0.class);
        if (r11 != null) goto L11;
        return;
    L11:
        UserInfoKS r1 = r11.u3(com.yy.appbase.account.b.n());
        UserInfoKS r12 = r11.u3(r9.getFromUserId());
        if (r1 == null) goto L18;
        if (r12 == null) goto L18;
        if (r1.ver < 0) goto L18;
        if (r12.ver <= 0) goto L18;
    L19:
        com.yy.hiyo.game.service.bean.l r13 = new com.yy.hiyo.game.service.bean.l(GameContextDef$JoinFrom.FROM_GAME);
        r13.setGameInfo(r10);
        r13.x(r9.getGameTemplate());
        r13.A(r8);
        r13.w(r9.getFromUserId());
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).jf(r10, r13);
        return;
    L18:
        com.yy.base.taskexecutor.u.W(new i(this));
        goto L19
    L22:
        return;
    L23:
        return;
    }

    private void g7(Uri r3, GameInfo r4, int r5, String r6, String r7, String r8, String r9, String r10, String r11) {
        Message r0 = new Message();
        r0.what = com.yy.appbase.a.g.g;
        r0.obj = r4;
        Bundle r12 = new Bundle();
        r12.putInt("activity_type", r5);
        r12.putString("source", r6);
        r12.putString("skip_tab", r7);
        r12.putString("in_ddl_source", r8);
        r12.putString("ddl_source", r9);
        r12.putString("dl_param_1", r10);
        r12.putString("dl_param_2", r11);
        r12.putParcelable("uri", r3);
        r0.setData(r12);
        com.yy.framework.core.v.r().v(r0);
    }

    private void g8(Uri r10) {
        String r0 = r10.getQueryParameter("roomType");
        String r1 = r10.getQueryParameter("activity_id");
        String r6 = r10.getQueryParameter("expandParam");
        String r7 = r10.getQueryParameter("groupCid");
        int r3 = 0;
        Boolean r11 = Boolean.valueOf(r10.getBooleanQueryParameter("isFromGroup", false));
    L8:
        e = move-exception;
        e.printStackTrace();
        int r5 = 0;
    L11:
        if (ServiceManagerProxy.d() == null) goto L19;
        com.yy.hiyo.channel.module.recommend.base.i r2 = (com.yy.hiyo.channel.module.recommend.base.i) ServiceManagerProxy.d().U(com.yy.hiyo.channel.module.recommend.base.i.class);
        com.yy.hiyo.channel.module.recommend.base.e r4 = (com.yy.hiyo.channel.module.recommend.base.e) ServiceManagerProxy.d().U(com.yy.hiyo.channel.module.recommend.base.e.class);
        if (r2 == null) goto L20;
        if (r4 == null) goto L21;
        r4.CG(r2.sG().f(), r5, r6, r7, r11.booleanValue());
        com.yy.base.utils.d1.y("key_h5_to_start_page_activity_id" + com.yy.appbase.account.b.n(), r1);
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L4:
        if (TextUtils.isEmpty(r0) == true) goto L7;
        r3 = Integer.parseInt(r0);     // Catch: NumberFormatException -> L8
    L7:
        r5 = r3;
        goto L11
    }

    public static /* synthetic */ void h0(l5 r0, Uri r1) {
        r0.X4(r1);
    }

    public static /* synthetic */ void h1(l5 r0, Uri r1) {
        r0.K3(r1);
    }

    public static /* synthetic */ void h2(l5 r0, Uri r1, String r2) {
        r0.d5(r1, r2);
    }

    private /* synthetic */ void h3(Uri r6, Object r7) {
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        K7(r6, r7);
        return;
    }

    private static /* synthetic */ void h4(com.yy.hiyo.newhome.v5.b r1) {
        r1.lK(false);
    }

    private static /* synthetic */ void h5(Message r0, com.yy.hiyo.newhome.v5.dialog.d r1) {
        r1.ni(r0);
    }

    private com.yy.appbase.deeplink.data.b h6(final Uri r8, int r9, Object r10) {
        final String r0 = r8.getQueryParameter("postId");
        if (com.yy.base.utils.r.e(r0) == false) goto L7;
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, null);
    L7:
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, new com.yy.appbase.deeplink.data.a(false), new com.yy.hiyo.module.yyuri.g(this, r8, r0));
    }

    private void h7(Uri r3, String r4, Object r5) {
        DeepLinkBundle r0 = null;
    L8:
        e = move-exception;
        com.yy.base.logger.m.c("UriHandleDelegate", "reportConsumeDeeplinkRoom failed", e, new Object[0]);
        return;
    L4:
        if ((r5 instanceof DeepLinkBundle) == false) goto L6;
        r0 = (DeepLinkBundle) r5;     // Catch: Exception -> L8
    L6:
        com.yy.appbase.deeplink.f.e(r3, r4, r0);     // Catch: Exception -> L8
    }

    private void h8(Uri r20) {
        String r3 = r20.getQueryParameter("game_id");
        String r4 = r20.getQueryParameter("team_template");
        String r5 = r20.getQueryParameter("team_id");
        String r1 = r20.getQueryParameter("invite_uid");
        GameMessageModel r6 = new GameMessageModel();
        r6.setFromUserId(com.yy.base.utils.p1.P(r1));
        r6.setGameTemplate(com.yy.base.utils.p1.N(r4));
        r6.setTeamId(r5);
        r6.setGameId(r3);
        r6.setInviteType(2);
        com.yy.base.logger.m.l("UriHandleDelegate", "handleTeamGameData, GameMessageModel : " + r6, new Object[0]);
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class);
        if (r2 != null) goto L5;
        return;
    L5:
        GameInfo r7 = r2.getGameInfoByGid(r6.getGameId());
        if (r7 != null) goto L9;
        com.yy.base.taskexecutor.u.W(new g(this));
        return;
    L9:
        IGameService r8 = (IGameService) ServiceManagerProxy.d().U(IGameService.class);
        com.yy.hiyo.game.service.j r9 = (com.yy.hiyo.game.service.j) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.j.class);
        if (r8 != null) goto L12;
        return;
    L12:
        if (r9 != null) goto L15;
        return;
    L15:
        if (r8.ry(r7) == false) goto L17;
        o7(r9, r7.getGid(), r6, 0);
        return;
    L17:
        ((com.yy.hiyo.game.service.j) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.j.class)).ZF(r7, com.yy.appbase.account.b.n(), r6.getFromUserId(), r6.getPkId(), 2, System.currentTimeMillis(), r6.getGameTemplate(), false);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.j, r6));
        r7.downloadInfo.setFrom(GameDownloadInfo.DownloadFrom.im);
        r8.Jk(r7);
    }

    public static /* synthetic */ void i0(l5 r0, Uri r1, com.yy.hiyo.newhome.v5.d r2) {
        r0.M5(r1, r2);
    }

    public static /* synthetic */ void i1(l5 r0) {
        r0.t3();
    }

    public static /* synthetic */ void i2() {
        Y5();
    }

    private /* synthetic */ void i3() {
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        L7();
        return;
    }

    private /* synthetic */ void i4(Uri r4) {
        if (TextUtils.isEmpty(r4.getQueryParameter("back_handle_uri")) == true) goto L5;
        ServiceManager.v().d(com.yy.hiyo.newhome.v5.b.class, new f1());
    L5:
        e8(r4);
    }

    private static /* synthetic */ void i5(Uri r3) {
        String r0 = r3.getQueryParameter("platform");
        boolean r4 = r3.getBooleanQueryParameter("backToAddFriend", true);
        int r1 = Integer.parseInt(r0);
        if (r4 == false) goto L5;
        com.yy.framework.core.v.r().b(com.yy.hiyo.relation.base.addfriend.a.b, 3);
    L5:
        com.yy.framework.core.v.r().b(com.yy.hiyo.relation.base.addfriend.a.c, r1);
    }

    private com.yy.appbase.deeplink.data.b i6(Uri r14, int r15, Object r16) {
        final String r1 = r14.getQueryParameter("tagId");
        List<String> r3 = r14.getQueryParameters("types");
        String r4 = r14.getQueryParameter("namespace");
        final boolean r5 = r14.getBooleanQueryParameter("backSquare", false);
        String r6 = r14.getQueryParameter("shareText");
        String r7 = r14.getQueryParameter("shareMedia");
        final HashMap r8 = new HashMap();
        if (r5 == false) goto L5;
        com.yy.appbase.deeplink.data.a r9 = new com.yy.appbase.deeplink.data.a(DiscoverPageType.SQUARE, PageType.DISCOVERY);
    L6:
        ArrayList r10 = new ArrayList(r3.size());
        Iterator<String> r11 = r3.iterator();
    L8:
        if (r11.hasNext() == false) goto L10;
        String r12 = r11.next();
        r10.add(PostDefine$PublishType.Companion.a(r12));
        goto L8
    L10:
        r8.put("types", r10);
        r8.put("activityId", com.yy.base.utils.p1.I(r4));
        r8.put("deeplinkToPublish", Boolean.TRUE);
        if (com.yy.base.utils.r.e(r6) == true) goto L13;
    L14:
        JSONStringer r13 = new JSONStringer();
        r13.object();     // Catch: JSONException -> L29
        if (com.yy.base.utils.r.e(r6) == true) goto L22;
        r13.key("text");     // Catch: UnsupportedEncodingException -> L19 JSONException -> L29
        r13.value(URLDecoder.decode(r6, "utf-8"));     // Catch: UnsupportedEncodingException -> L19 JSONException -> L29
    L19:
        e = move-exception;
        e.printStackTrace();     // Catch: JSONException -> L29
    L22:
        if (com.yy.base.utils.r.e(r7) == false) goto L40;
    L27:
        r13.endObject();     // Catch: JSONException -> L29
    L32:
        if (r13.toString().length() <= 2) goto L34;
        r8.put(RemoteMessageConst.Notification.CONTENT, r13.toString());
    L34:
        Runnable r17 = new com.yy.hiyo.module.yyuri.z(this, r8, r5, r1);
        return new com.yy.appbase.deeplink.data.b(r14, r15, r16, r9, r17);
    L40:
        r13.key("mediaUri");     // Catch: Exception -> L25
        r13.value(r7);     // Catch: Exception -> L25
    L25:
        e = move-exception;
        e.printStackTrace();     // Catch: JSONException -> L29
    L29:
        e = move-exception;
        e.printStackTrace();
        goto L32
    L13:
        if (com.yy.base.utils.r.e(r7) == true) goto L34;
    L5:
        r9 = null;
        goto L6
    }

    private void i7(Uri r3, Object r4) {
        String r5 = r3.getQueryParameter("gameId");
        boolean r6 = r3.getBooleanQueryParameter("autoDownload", false);
        com.yy.hiyo.game.service.bean.k r0 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_URI);
        r0.e(r5);
        if (r6 == false) goto L5;
        r0.f("selectDownloadGame");
    L5:
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).l6(r0, 2);
    }

    private com.yy.appbase.deeplink.data.b i8(final Uri r8, int r9, Object r10) {
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, new h0(this, r8));
    }

    public static /* synthetic */ void j0(Uri r0, com.yy.hiyo.cactivity.base.service.d r1) {
        D5(r0, r1);
    }

    public static /* synthetic */ void j1(l5 r0, Uri r1) {
        r0.M4(r1);
    }

    public static /* synthetic */ void j2(l5 r0, Uri r1, Object r2) {
        r0.B3(r1, r2);
    }

    private /* synthetic */ void j3() {
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        A7();
        return;
    }

    private /* synthetic */ void j4(Uri r1, Object r2) {
        U2(r1, r2);
    }

    private static /* synthetic */ void j5(Uri r2) {
        ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).Ti(r2);
    }

    private com.yy.appbase.deeplink.data.b j6(Uri r11, int r12, Object r13) {
        String r0 = r11.getQueryParameter("discover");
        String r1 = r11.getQueryParameter("nearby");
        if (TextUtils.isEmpty(r0) == false) goto L5;
        com.yy.appbase.deeplink.data.a r2 = new com.yy.appbase.deeplink.data.a(DiscoverPageType.SQUARE, PageType.DISCOVERY);
        Runnable r3 = new b0(this);
    L14:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, r2, r3);
    L5:
        if ("0".equals(r0) == false) goto L8;
        DiscoverPageType r4 = DiscoverPageType.FOLLOW;
    L11:
        r2 = new com.yy.appbase.deeplink.data.a(r4, PageType.DISCOVERY);
        r3 = new a0(this, r4, r1);
        goto L14
    L8:
        if ("2".equals(r0) == false) goto L10;
        r4 = DiscoverPageType.PEOPLE;
        goto L11
    L10:
        r4 = DiscoverPageType.SQUARE;
        goto L11
    }

    private com.yy.appbase.deeplink.data.b j7(final Uri r10, int r11, Object r12) {
        com.yy.base.logger.m.l("UriHandleDelegate", "sendFamilyCall uri: " + r10, new Object[0]);
        return new com.yy.appbase.deeplink.data.b(r10, r11, r12, null, new com.yy.hiyo.module.yyuri.i(this, r10));
    }

    private com.yy.appbase.deeplink.data.b j8(final Uri r9, int r10, Object r11) {
        com.yy.base.utils.d1.y("key_default_home_page_tab", "teamup");
        return new com.yy.appbase.deeplink.data.b(r9, r10, r11, null, new com.yy.hiyo.module.yyuri.w(r9));
    }

    public static /* synthetic */ void k(l5 r0, Uri r1, Object r2) {
        r0.G4(r1, r2);
    }

    public static /* synthetic */ void k0(Uri r0, Object r1, com.yy.hiyo.newhome.v5.d r2) {
        W5(r0, r1, r2);
    }

    public static /* synthetic */ void k1(com.yy.hiyo.newhome.v5.d r0) {
        Q5(r0);
    }

    public static /* synthetic */ void k2(l5 r0, Uri r1) {
        r0.B4(r1);
    }

    private /* synthetic */ void k3() {
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        a8();
        return;
    }

    private /* synthetic */ void k4(Uri r1, Object r2) {
        d8(r1, r2);
    }

    private /* synthetic */ void k5(Uri r11) {
        String r0 = r11.getQueryParameter("operate");
        String r4 = r11.getQueryParameter("inviteMatchId");
        String r5 = r11.getQueryParameter("matchId");
        long r6 = com.yy.base.utils.p1.X(r11.getQueryParameter("inviteUid"));
        int r8 = com.yy.base.utils.p1.V(r11.getQueryParameter("inviteType"));
        int r9 = com.yy.base.utils.p1.V(r11.getQueryParameter("sex"));
        if ("matching".equals(r0) == false) goto L5;
        ServiceManager.v().d(com.yy.hiyo.channel.secretcall.a.class, new s(this, r4, r5, r6, r8, r9));
        return;
    L5:
        Message r12 = Message.obtain();
        r12.what = com.yy.appbase.a.p.e;
        Object r13 = com.yy.framework.core.v.r().n(r12);
        if ((r13 instanceof Boolean) == true) goto L8;
        return;
    L8:
        if (((Boolean) r13).booleanValue() == false) goto L16;
        com.yy.hiyo.newhome.v5.d r14 = (com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        if (r14 == null) goto L12;
        r14.mJ(null);
    L12:
        com.yy.base.taskexecutor.u.W(new t(this));
        return;
    }

    private com.yy.appbase.deeplink.data.b k6(final Uri r8, int r9, Object r10) {
        final String r0 = r8.getQueryParameter("tagId");
        if (com.yy.base.utils.r.e(r0) == true) goto L7;
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, new com.yy.appbase.deeplink.data.a(false), new com.yy.hiyo.module.yyuri.a0(r8, r0));
    L7:
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, null);
    }

    private void k8(Uri r3) {
        String r4 = r3.getQueryParameter("cid");
        if (com.yy.base.utils.p1.E(r4) == true) goto L8;
        com.yy.hiyo.cactivity.base.service.d r0 = (com.yy.hiyo.cactivity.base.service.d) ServiceManager.v().U(com.yy.hiyo.cactivity.base.service.d.class);
        if (r0 == null) goto L9;
        r0.F3().b(new com.yy.hiyo.cactivity.base.param.d(r4));
        return;
    L9:
        return;
    }

    public static /* synthetic */ void l(l5 r0, Long r1, com.yy.base.taskexecutor.job.e r2) {
        r0.p5(r1, r2);
    }

    public static /* synthetic */ void l0(l5 r0, Uri r1) {
        r0.m4(r1);
    }

    public static /* synthetic */ void l1(l5 r0, String r1, Uri r2) {
        r0.d3(r1, r2);
    }

    public static /* synthetic */ void l2(l5 r0, Uri r1, Object r2) {
        r0.j4(r1, r2);
    }

    private /* synthetic */ void l3(Uri r1, Object r2) {
        V7(r1, r2);
    }

    private /* synthetic */ void l4(Uri r1, Object r2) {
        D7(r1, r2);
    }

    private static /* synthetic */ void l5(Long r8, com.yy.hiyo.relation.base.a r9) {
        RelationInfo r0 = r9.zE(r8.longValue());
        if (r0.isFollow() == false) goto L5;
        return;
    L5:
        if (r0.isFriend() == true) goto L10;
        r9.Bd(r8.longValue(), r0.getPath(), null, null);
        return;
    }

    private void l6() {
        Message r0 = Message.obtain();
        com.yy.hiyo.bbs.base.bean.b1 r8 = new com.yy.hiyo.bbs.base.bean.b1(FromType.TAG_MODULE, null, false, null, "", null);
        r0.what = com.yy.appbase.a.s.l;
        r0.obj = r8;
        com.yy.framework.core.v.r().v(r0);
    }

    private void l7(Message r2) {
        com.yy.framework.core.v.r().v(r2);
    }

    private void l8(Uri r5) {
        long r0 = com.yy.base.utils.p1.P(r5.getQueryParameter("uid"));
        int r2 = com.yy.base.utils.p1.N(r5.getQueryParameter("type"));
        String r6 = r5.getQueryParameter("gid");
        if (r6 != null) goto L5;
        r6 = "";
    L5:
        com.yy.hiyo.bbs.base.bean.p r3 = new com.yy.hiyo.bbs.base.bean.p(r0, r2, r6);
        com.yy.framework.core.v.r().d(com.yy.appbase.a.C0726a.n, -1, -1, r3);
    }

    public static /* synthetic */ void m(l5 r0, String r1, Uri r2, com.yy.hiyo.gamelist.base.service.b r3) {
        r0.Y4(r1, r2, r3);
    }

    public static /* synthetic */ void m0() {
        e4();
    }

    public static /* synthetic */ void m1(l5 r0, Uri r1) {
        r0.o4(r1);
    }

    public static /* synthetic */ void m2(l5 r0) {
        r0.u3();
    }

    private /* synthetic */ void m3() {
        X7();
    }

    private /* synthetic */ void m4(Uri r1) {
        R7(r1);
    }

    private static /* synthetic */ void m5(final Long r5) {
        if (r5.longValue() != com.yy.appbase.account.b.n()) goto L5;
        return;
    L5:
        ServiceManagerProxy.c().d(com.yy.hiyo.relation.base.a.class, new m1(r5));
    }

    private void m6(Uri r3) {
        ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).MM(r3);
    }

    private void m7(Uri r3, Object r4) {
        c8(r3.getQueryParameter("gameId"), r3.getBooleanQueryParameter("autoDownload", false));
    }

    public static /* synthetic */ void n(l5 r0, Uri r1) {
        r0.G3(r1);
    }

    public static /* synthetic */ void n0(l5 r0, Uri r1) {
        r0.D4(r1);
    }

    public static /* synthetic */ void n1(l5 r0, long r1, androidx.core.util.a r3, androidx.core.util.a r4, GameInfo r5) {
        r0.s5(r1, r3, r4, r5);
    }

    public static /* synthetic */ void n2(l5 r0, Uri r1) {
        r0.g4(r1);
    }

    private static /* synthetic */ void n3(com.yy.hiyo.newhome.v5.d r1) {
        r1.V4(null);
    }

    private /* synthetic */ void n4(Uri r1) {
        E7(r1);
    }

    private static /* synthetic */ void n5(Message r0, com.yy.hiyo.gamelist.base.service.a r1) {
        r1.vL(r0);
    }

    private void n6(Uri r3) {
        if (r3 == null) goto L11;
        String r0 = r3.getQueryParameter(RemoteMessageConst.Notification.CHANNEL_ID);
        if (com.yy.base.utils.r.e(r0) == false) goto L7;
        r0 = r3.getQueryParameter("roomId");
    L7:
        if (W2(r3, r0) == false) goto L9;
        return;
    L9:
        J2(r3, r0);
        return;
    }

    private void n7(String r6, String r7) {
        Context r0 = com.yy.base.g.b;
        if (TextUtils.isEmpty(r7) == true) goto L7;
        boolean r1 = com.yy.framework.core.x.f(r0, r7, r6);
        com.yy.base.logger.m.l("UriHandleDelegate", "startIntent success: %s, packageName: %s, url: %s", new Object[]{Boolean.valueOf(r1), r6, r7});
        if (r1 == true) goto L9;
        ToastUtils.l(r0, R.string.tips_app_uninstalled);
        return;
    L9:
        return;
    L7:
        com.yy.framework.core.x.e(r0, r6);
    }

    public static /* synthetic */ void o(Message r0, com.yy.hiyo.gamelist.base.service.a r1) {
        n5(r0, r1);
    }

    public static /* synthetic */ void o0(l5 r0) {
        r0.T5();
    }

    public static /* synthetic */ void o1(com.yy.hiyo.login.security.route.a r0) {
        R5(r0);
    }

    public static /* synthetic */ void o2(l5 r0, Uri r1) {
        r0.V4(r1);
    }

    private static /* synthetic */ void o3() {
        ServiceManager.v().d(com.yy.hiyo.newhome.v5.d.class, new com.yy.hiyo.module.yyuri.h());
    }

    private /* synthetic */ void o4(Uri r1) {
        F7(r1);
    }

    private static /* synthetic */ void o5(Uri r4, GameInfo r5) {
        Bundle r0 = new Bundle();
        r0.putBoolean("scrollTo", true);
        r0.putBoolean("autoStart", true);
        r0.putBoolean("jumpHome", true);
        r0.putBoolean("show_guide", false);
        r0.putBoolean("autoMatch", true);
        r0.putBoolean("createNewIfNoRoom", false);
        r0.putString("first_ent_type", r4.getQueryParameter("first_ent_type"));
        r0.putString("second_ent_type", r4.getQueryParameter("second_ent_type"));
        r0.putString("third_ent_type", r4.getQueryParameter("third_ent_type"));
        r0.putString("comment_field", r4.getQueryParameter("comment_field"));
        r0.putString("game_ent_deep_uri", r4.toString());
        final Message r6 = Message.obtain();
        r6.obj = r5.gid;
        r6.setData(r0);
        ServiceManagerProxy.c().d(com.yy.hiyo.gamelist.base.service.a.class, new q1(r6));
    }

    private void o6(Uri r5, Object r6) {
        if (((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0() == null) goto L9;
        long r2 = com.yy.base.utils.p1.X(r5.getQueryParameter("uid"));
        if ((r6 instanceof Integer) == false) goto L7;
        int r7 = ((Integer) r6).intValue();
    L8:
        com.yy.framework.core.v.r().d(com.yy.hiyo.channel.b.G, r7, 0, Long.valueOf(r2));
        return;
    L7:
        r7 = 0;
        goto L8
    L9:
        com.yy.base.logger.m.d("UriHandleDelegate", "openChannelProfileCard: is not in channel", new Object[0]);
    }

    private void o7(com.yy.hiyo.game.service.j r12, String r13, GameMessageModel r14, int r15) {
        if (r15 <= 1) goto L6;
        return;
    L6:
        if (r12.I0() == null) goto L9;
        com.yy.base.logger.m.l("UriHandleDelegate", "team invitation accepted", new Object[0]);
        r12.I0().y6(r13, r14.getGameTemplate(), r14.getTeamId(), true, r14.getFromUserId(), new h(this, r14, r12, r15));
        return;
    }

    public static /* synthetic */ void p(l5 r0, Uri r1, Object r2) {
        r0.g3(r1, r2);
    }

    public static /* synthetic */ void p0(l5 r0, Uri r1) {
        r0.P3(r1);
    }

    public static /* synthetic */ void p1(l5 r0, Uri r1) {
        r0.y4(r1);
    }

    public static /* synthetic */ void p2(l5 r0) {
        r0.p3();
    }

    private /* synthetic */ void p3() {
        y6(0);
    }

    private /* synthetic */ void p4(Uri r1) {
        H7(r1);
    }

    private /* synthetic */ void p5(Long r6, com.yy.base.taskexecutor.job.e r7) {
        if (r6.longValue() != com.yy.appbase.account.b.n()) goto L6;
        com.yy.base.logger.m.l("UriHandleDelegate", "invited from self", new Object[0]);
        r7.onResult(Boolean.FALSE);
        return;
    L6:
        com.yy.hiyo.proto.r.o().H(new GetInviteLinkValidReq.Builder().invite_uid(r6).build(), new u(this, "share game get invite link valid", r7));
    }

    private void p6(Uri r18, Object r19) {
        List<String> r1 = r18.getPathSegments();
        if (r1 == null) goto L27;
        int r3 = 2;
        if (r1.size() < 2) goto L28;
        String r2 = r1.get(1);
        if (TextUtils.isEmpty(r2) == false) goto L11;
        return;
    L11:
        if (r2.startsWith("http") == true) goto L13;
        return;
    L13:
        WebEnvSettings r4 = WebEnvSettings.obtain();
        r4.url = r2;
        r4.usePageTitle = false;
        r4.title = "";
        r4.isFullScreen = r18.getBooleanQueryParameter("isFullScreen", false);
        r4.isShowBackBtn = false;
        r4.webWindowAnimator = false;
        r4.hideTitleBar = true;
        r4.hideLastWindow = false;
        r4.disablePullRefresh = true;
        r4.isShowStatusBar = r18.getBooleanQueryParameter("isShowStatusBar", true);
        r4.isBackToSquare = r18.getBooleanQueryParameter("backToSquare", false);
        r4.useYYJsInterface = r18.getBooleanQueryParameter("useYyJsInterface", false);
        int r5 = com.yy.base.utils.p1.N(r18.getQueryParameter("backStyle"));
        if (r5 == 0) goto L17;
        r3 = r5;
    L17:
        r4.backStyle = r3;
        String r6 = r18.getQueryParameter("backgroundColor");
        if (com.yy.base.utils.r.e(r6) == false) goto L20;
        int r7 = 0;
    L21:
        r4.webViewBackgroundColor = r7;
        float r10 = com.yy.base.utils.p1.U(r18.getQueryParameter("widthPercent"));
        float r11 = com.yy.base.utils.p1.U(r18.getQueryParameter("wiHeRatio"));
        int r8 = com.yy.base.utils.p1.N(r18.getQueryParameter("style"));
        int r9 = com.yy.base.utils.p1.N(r18.getQueryParameter("radius"));
        boolean r13 = r18.getBooleanQueryParameter("showAnimate", false);
        boolean r14 = r18.getBooleanQueryParameter("hideAnimate", false);
        boolean r15 = r18.getBooleanQueryParameter("closeByBack", true);
        boolean r16 = r18.getBooleanQueryParameter("closeByOutside", true);
        String r0 = r18.getQueryParameter("webviewColor");
        if (com.yy.base.utils.r.e(r6) == false) goto L24;
        int r12 = -1;
    L25:
        r4.dialogStyle = new WebDialogStyleParam(WebDialogStyleParam.Style.from(r8), r9, r10, r11, r12, r13, r14, r15, r16);
        ((com.yy.appbase.service.h0) ServiceManagerProxy.d().U(com.yy.appbase.service.h0.class)).loadUrl(r4);
        return;
    L24:
        r12 = com.yy.base.utils.i.f("#" + r0, -1);
        goto L25
    L20:
        r7 = com.yy.base.utils.i.f("#" + r6, 0);
        goto L21
    L28:
        return;
    }

    private void p7(Uri r12, Object r13) {
        String r5 = r12.getQueryParameter("uid");
        long r8 = com.yy.base.utils.p1.X(r5);     // Catch: NumberFormatException -> L11
        if (r8 != 0) goto L6;
        return;
    L6:
        if (r8 == com.yy.appbase.account.b.n()) goto L16;
        ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).oz(r8, new a(this, r12, r13, r5, r8));     // Catch: NumberFormatException -> L11
        return;
    L16:
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
    }

    public static /* synthetic */ void q(Uri r0) {
        K4(r0);
    }

    public static /* synthetic */ void q0(l5 r0, Uri r1, Object r2) {
        r0.L4(r1, r2);
    }

    public static /* synthetic */ void q1(l5 r0, Uri r1, Object r2) {
        r0.l3(r1, r2);
    }

    public static /* synthetic */ void q2(Uri r0) {
        e6(r0);
    }

    private /* synthetic */ void q3() {
        y6(2);
    }

    private /* synthetic */ void q4(Uri r1) {
        G7(r1);
    }

    private /* synthetic */ com.yy.base.taskexecutor.job.f q5(final Long r2) {
        return new u1(this, r2);
    }

    private void q6(Uri r3) {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.main.msg.a.D;
        r0.obj = r3;
        l7(r0);
    }

    private void q7(Uri r5, Object r6) {
        HashMap<String, String> r7 = f7(r5);
        if (r7.containsKey("focus_tab") == false) goto L5;
        r7.put("FocusTab", r7.get("focus_tab"));
        r7.remove("focus_tab");
    L5:
        HashMap r0 = new HashMap();
        r0.put("ExtraPublishTool", r7);
        if ((r6 instanceof TagBean) == false) goto L9;
        r0.put(RemoteMessageConst.Notification.TAG, r6);
    L9:
        if ((r6 instanceof Function1) == false) goto L13;
        com.yy.base.logger.m.l("UriHandleDelegate", "goto publishTool need callback", new Object[0]);
        r0.put("callback", r6);
        if (r7.containsKey("tagId") == false) goto L13;
        com.yy.hiyo.bbs.base.a.a.t("24", r7.get("tagId"));
    L13:
        Message r8 = Message.obtain();
        r8.what = com.yy.appbase.a.v;
        r8.arg1 = 5;
        r8.obj = r0;
        l7(r8);
    }

    public static /* synthetic */ void r(l5 r0) {
        r0.w3();
    }

    public static /* synthetic */ void r0(l5 r0, Uri r1) {
        r0.q4(r1);
    }

    public static /* synthetic */ void r1(l5 r0) {
        r0.v3();
    }

    public static /* synthetic */ void r2(l5 r0, Uri r1) {
        r0.i4(r1);
    }

    private /* synthetic */ void r3(Uri r1, Object r2) {
        p6(r1, r2);
    }

    private /* synthetic */ void r4(Uri r1) {
        Q7(r1);
    }

    private static /* synthetic */ void r5(androidx.core.util.a r0, long r1, GameInfo r3, androidx.core.util.a r4, Boolean r5) {
        if (r5.booleanValue() == false) goto L5;
        r0.accept(Long.valueOf(r1));
        Bundle r2 = new Bundle();
        r2.putLong("target_uid", r1);
        r2.putString("im_game_id", r3.gid);
        r2.putInt("im_page_source", 20);
        Message r6 = Message.obtain();
        r6.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        r6.setData(r2);
        com.yy.framework.core.v.r().n(r6);
        return;
    L5:
        r4.accept(r3);
    }

    private void r6(Uri r8) {
        e7(r8, new Bundle());
        com.duowan.hiyo.soloshow.base.g r0 = new com.duowan.hiyo.soloshow.base.g(SoloShowType.OpenDiyPage, com.yy.appbase.account.b.n(), "DiyPage");
        HashMap r1 = new HashMap();
        int r3 = com.yy.base.utils.p1.O(r8.getQueryParameter("commodity_type"), 0);
        r1.put("commodity_id", Long.valueOf(com.yy.base.utils.p1.Q(r8.getQueryParameter("commodity_id"), 0)));
        r1.put("commodity_type", Integer.valueOf(r3));
        r0.r(r1);
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.c().U(com.duowan.hiyo.soloshow.base.e.class)).Rm(r0);
    }

    private void r7(Uri r4) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.l.a;
        r0.getData().putString("source", r4.getQueryParameter("source"));
        com.yy.framework.core.v.r().v(r0);
    }

    public static /* synthetic */ void s(l5 r0, Uri r1) {
        r0.b6(r1);
    }

    public static /* synthetic */ void s0(l5 r0, Uri r1, Object r2) {
        r0.Z3(r1, r2);
    }

    public static /* synthetic */ void s1(l5 r0) {
        r0.T3();
    }

    static /* synthetic */ void s2(l5 r0, Uri r1, String r2, Object r3) {
        r0.h7(r1, r2, r3);
    }

    private /* synthetic */ void s3() {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.relation.base.addfriend.a.b;
        r0.arg1 = 5;
        l7(r0);
    }

    private /* synthetic */ void s4(Uri r1) {
        g8(r1);
    }

    private /* synthetic */ void s5(final long r9, final androidx.core.util.a r11, final androidx.core.util.a r12, final GameInfo r13) {
        com.yy.base.taskexecutor.job.a.e(Long.valueOf(r9)).d(new i1(this)).h(new j1(r11, r9, r13, r12), null);
    }

    private void s6(Uri r4) {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class)).T0();
        boolean r1 = false;
        if (r0 == null) goto L5;
        int r2 = r0.R2().yf().mode;
    L6:
        if (r0 != null) goto L8;
    L16:
        r6(r4);
        return;
    L8:
        if (r2 != 19) goto L16;
        Object r3 = com.yy.framework.core.v.r().i(com.yy.hiyo.channel.b.t);
        if ((r3 instanceof Boolean) == true) goto L12;
    L14:
        if (r1 == true) goto L16;
        M6(r4);
        return;
    L12:
        if (((Boolean) r3).booleanValue() == false) goto L14;
        r1 = true;
        goto L14
    L5:
        r2 = 0;
        goto L6
    }

    private com.yy.appbase.deeplink.data.b s7(final Uri r8, int r9, Object r10) {
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, new k0(r8));
    }

    public static /* synthetic */ void t(l5 r0, Uri r1, Object r2) {
        r0.h3(r1, r2);
    }

    public static /* synthetic */ void t0(com.yy.hiyo.newchannellist.f0 r0, com.yy.hiyo.newhome.v5.d r1) {
        y5(r0, r1);
    }

    public static /* synthetic */ void t1(l5 r0) {
        r0.q3();
    }

    static /* synthetic */ void t2(l5 r0, Uri r1, Object r2) {
        r0.G6(r1, r2);
    }

    private /* synthetic */ void t3() {
        k7(com.yy.hiyo.im.m.j);
    }

    private /* synthetic */ void t4(Uri r1) {
        z6(r1);
    }

    private static /* synthetic */ void t5(final com.yy.base.taskexecutor.job.e r3) {
        ServiceManager r0 = ServiceManager.v();
        Objects.requireNonNull(r3);
        r0.d(com.yy.hiyo.game.service.i.class, new t1(r3));
    }

    private void t6(Uri r11) {
        Bundle r0 = new Bundle();
        e7(r11, r0);
        com.duowan.hiyo.soloshow.base.g r1 = new com.duowan.hiyo.soloshow.base.g(SoloShowType.OpenDressUp, com.yy.appbase.account.b.n(), "DressPage");
        HashMap r2 = new HashMap();
        r2.put("category", Integer.valueOf(r0.getInt("category", 0)));
        r2.put("tabId", Long.valueOf(r0.getLong("tabId", 0)));
        r2.put("secondTabId", Long.valueOf(r0.getLong("secondTabId", 0)));
        r2.put("isAllTab", Boolean.valueOf(r0.getBoolean("isAllTab", false)));
        r2.put("dressId", Long.valueOf(r0.getLong("dressId", 0)));
        r2.put("isMeTab", Boolean.valueOf(r0.getBoolean("isMeTab", false)));
        r2.put("isWear", Boolean.valueOf(r0.getBoolean("isWear", false)));
        r2.put("source", Integer.valueOf(r0.getInt("source", 0)));
        r2.put("actId", r0.getString("actId", ""));
        r2.put("ddlUri", r11.toString());
        r2.put("needRecommend", Boolean.valueOf(r11.getBooleanQueryParameter("needRecommend", false)));
        r2.put("delaySyncAvatar", Integer.valueOf(com.yy.base.utils.p1.V(r11.getQueryParameter("delaySyncAvatar"))));
        r2.put("suitList", r0.getString("suitList", ""));
        r1.w(r2);
        r1.u(r0.getLong("dressId", 0));
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.c().U(com.duowan.hiyo.soloshow.base.e.class)).Rm(r1);
    }

    private com.yy.appbase.deeplink.data.b t7(final Uri r8, int r9, Object r10) {
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, new com.yy.hiyo.module.yyuri.e(r8));
    }

    public static /* synthetic */ void u(l5 r0, Uri r1) {
        r0.A5(r1);
    }

    public static /* synthetic */ void u0(l5 r0, Uri r1) {
        r0.U3(r1);
    }

    public static /* synthetic */ void u1(l5 r0, Uri r1, Object r2) {
        r0.r3(r1, r2);
    }

    static /* synthetic */ void u2(l5 r0, com.yy.hiyo.game.service.j r1, String r2, GameMessageModel r3, int r4) {
        r0.o7(r1, r2, r3, r4);
    }

    private /* synthetic */ void u3() {
        k7(com.yy.hiyo.user.base.e.a);
    }

    private /* synthetic */ void u4(Uri r1, Object r2) {
        L2(r1, r2);
    }

    private static /* synthetic */ com.yy.base.taskexecutor.job.f u5(String r0) {
        return new o1();
    }

    private void u6(Uri r4) {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class)).T0();
        boolean r1 = false;
        if (r0 == null) goto L5;
        int r2 = r0.R2().yf().mode;
    L6:
        if (r0 != null) goto L8;
    L16:
        t6(r4);
        return;
    L8:
        if (r2 != 19) goto L16;
        Object r3 = com.yy.framework.core.v.r().i(com.yy.hiyo.channel.b.t);
        if ((r3 instanceof Boolean) == true) goto L12;
    L14:
        if (r1 == true) goto L16;
        N6(r4);
        return;
    L12:
        if (((Boolean) r3).booleanValue() == false) goto L14;
        r1 = true;
        goto L14
    L5:
        r2 = 0;
        goto L6
    }

    private com.yy.appbase.deeplink.data.b u7(Uri r8, int r9, Object r10) {
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, new com.yy.hiyo.module.yyuri.f());
    }

    public static /* synthetic */ void v(l5 r0, Uri r1) {
        r0.R3(r1);
    }

    public static /* synthetic */ void v0(l5 r0, Uri r1) {
        r0.E3(r1);
    }

    public static /* synthetic */ void v1(com.yy.hiyo.newhome.v5.d r0) {
        n3(r0);
    }

    static /* synthetic */ void v2(l5 r0, Uri r1, String r2) {
        r0.J2(r1, r2);
    }

    private /* synthetic */ void v3() {
        F6();
    }

    private /* synthetic */ void v4(Uri r1) {
        C6(r1);
    }

    private static /* synthetic */ GameInfo v5(String r0, com.yy.hiyo.game.service.i r1) {
        GameInfo r2 = r1.getGameInfoByGid(r0);
        if (r2 == null) goto L6;
        return r2;
    L6:
        throw new IllegalArgumentException("gameInfo is null");
    }

    private void v6(Uri r6) {
        boolean r1 = false;
        com.yy.base.logger.m.l("UriHandleDelegate", "openDressPvp uri: " + r6, new Object[0]);
        int r2 = com.yy.base.utils.p1.V(r6.getQueryParameter("source"));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131931").e("pvp_show").p("source", r2 + ""));
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class)).T0();
        if (r0 == null) goto L5;
        int r3 = r0.R2().yf().mode;
    L6:
        if (r0 != null) goto L8;
    L16:
        H6(r6);
        return;
    L8:
        if (r3 != 19) goto L16;
        Object r4 = com.yy.framework.core.v.r().i(com.yy.hiyo.channel.b.t);
        if ((r4 instanceof Boolean) == true) goto L12;
    L14:
        if (r1 == true) goto L16;
        I6(r6);
        return;
    L12:
        if (((Boolean) r4).booleanValue() == false) goto L14;
        r1 = true;
        goto L14
    L5:
        r3 = 0;
        goto L6
    }

    private com.yy.appbase.deeplink.data.b v7(final Uri r8, int r9, Object r10) {
        return new com.yy.appbase.deeplink.data.b(r8, r9, r10, null, new j0(r8));
    }

    public static /* synthetic */ void w(l5 r0, Uri r1, Object r2) {
        r0.u4(r1, r2);
    }

    public static /* synthetic */ void w0(ServiceManager r0, Uri r1, com.yy.hiyo.newhome.v5.d r2) {
        d6(r0, r1, r2);
    }

    public static /* synthetic */ void w1(com.yy.hiyo.newhome.v5.b r0) {
        z5(r0);
    }

    static /* synthetic */ void w2(l5 r0, long r1) {
        r0.K2(r1);
    }

    private /* synthetic */ void w3() {
        k7(com.yy.framework.core.d.SHOW_WINDOW_SETTING);
    }

    private /* synthetic */ void w4(Uri r1) {
        w6(r1);
    }

    private static /* synthetic */ void w5(androidx.core.util.a r2, androidx.core.util.a r3, GameInfo r4) {
        if (r4.getGameMode() != 1) goto L5;
        r2.accept(r4);
        return;
    L5:
        r3.accept(r4);
    }

    private void w6(Uri r4) {
        long r0 = com.yy.base.utils.p1.P(r4.getQueryParameter("emoji_tab_id"));
        Message r5 = new Message();
        r5.what = com.yy.hiyo.channel.b.E;
        com.yy.hiyo.channel.base.bean.m r2 = new com.yy.hiyo.channel.base.bean.m();
        r2.b(r0);
        r5.obj = r2;
        com.yy.framework.core.v.r().v(r5);
    }

    private void w7(Uri r3, Object r4) {
        boolean r5 = com.yy.appbase.account.b.r();
        if (com.yy.base.utils.p1.W(r3.getQueryParameter("allowGuest"), 1) == 1) goto L6;
        if (r5 == false) goto L6;
        com.yy.framework.core.v.r().e(com.yy.hiyo.channel.b.a, new n(this, r3));
        return;
    L6:
        ((com.yy.hiyo.channel.base.service.c0) ServiceManager.v().U(com.yy.hiyo.channel.base.service.c0.class)).Ny(r3);
    }

    public static /* synthetic */ void x(Uri r0, String r1) {
        f5(r0, r1);
    }

    public static /* synthetic */ void x0(com.yy.hiyo.newhome.v5.d r0) {
        c5(r0);
    }

    public static /* synthetic */ void x1(l5 r0, Uri r1) {
        r0.p4(r1);
    }

    static /* synthetic */ void x2(l5 r0, Message r1) {
        r0.l7(r1);
    }

    private /* synthetic */ void x3() {
        k7(com.yy.hiyo.main.msg.a.y);
    }

    private /* synthetic */ void x4(Uri r1) {
        u6(r1);
    }

    private static /* synthetic */ void x5(Throwable r2) {
        com.yy.base.logger.m.l("UriHandleDelegate", "open Share game landing page failed " + r2.toString(), new Object[0]);
    }

    private void x6(Uri r4) {
        int r5 = com.yy.base.utils.p1.O(r4.getQueryParameter("type"), 0);
        com.yy.framework.core.v.r().c(com.yy.hiyo.main.msg.a.z, r5, 6);
    }

    private void x7(final Uri r4) {
        com.yy.base.logger.m.l("UriHandleDelegate", "toChannelListV5 " + r4, new Object[0]);
        ServiceManager.v().d(com.yy.hiyo.channel.base.service.c0.class, new com.yy.hiyo.module.yyuri.y(r4));
    }

    public static /* synthetic */ void y(Uri r0, com.yy.hiyo.gamelist.base.service.a r1) {
        c3(r0, r1);
    }

    public static /* synthetic */ void y0(l5 r0) {
        r0.O6();
    }

    public static /* synthetic */ void y1(Uri r0) {
        N5(r0);
    }

    static /* synthetic */ void y2(l5 r0, Uri r1, GameInfo r2, int r3, String r4, String r5, String r6, String r7, String r8, String r9) {
        r0.g7(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    private /* synthetic */ void y3() {
        k7(com.yy.appbase.a.E);
    }

    private /* synthetic */ void y4(Uri r1) {
        v6(r1);
    }

    private static /* synthetic */ void y5(com.yy.hiyo.newchannellist.f0 r1, com.yy.hiyo.newhome.v5.d r2) {
        r2.m5(TabType.HOT, r1);
    }

    private void y6(int r4) {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putInt("tab_type", r4);
        r0.obj = r1;
        r0.what = com.yy.hiyo.im.m.h;
        com.yy.framework.core.v.r().v(r0);
    }

    private void y7(Uri r3) {
        String r4 = r3.getQueryParameter("cid");
        if (com.yy.base.utils.p1.E(r4) == true) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.L;
        r0.obj = r4;
        com.yy.framework.core.v.r().v(r0);
        return;
    }

    public static /* synthetic */ void z(l5 r0, Uri r1, Object r2) {
        r0.N4(r1, r2);
    }

    public static /* synthetic */ void z0(l5 r0, Uri r1) {
        r0.a4(r1);
    }

    public static /* synthetic */ void z1(l5 r0) {
        r0.I4();
    }

    static /* synthetic */ void z2(l5 r0, Uri r1, String r2) {
        r0.Y2(r1, r2);
    }

    private /* synthetic */ void z3(Uri r1) {
        x6(r1);
    }

    private /* synthetic */ void z4(Uri r1) {
        s6(r1);
    }

    private static /* synthetic */ void z5(com.yy.hiyo.newhome.v5.b r1) {
        r1.lK(false);
    }

    private void z6(Uri r7) {
        int r0 = com.yy.base.utils.p1.N(r7.getQueryParameter("prop_id"));
        long r1 = com.yy.base.utils.p1.P(r7.getQueryParameter("selectedUid"));
        Boolean r8 = Boolean.valueOf(r7.getBooleanQueryParameter("priority_packet", false));
        Message r3 = new Message();
        if (com.yy.base.env.l.v0() == false) goto L5;
        int r4 = com.yy.hiyo.voice.base.roomvoice.g.j;
    L6:
        r3.what = r4;
        ShowGiftPanelParam r5 = new ShowGiftPanelParam(26);
        r5.setPropId(r0);
        r5.setSelectPropPacketTab(r8.booleanValue());
        r5.setSelectedUid(Collections.singletonList(Long.valueOf(r1)));
        r3.obj = r5;
        com.yy.framework.core.v.r().v(r3);
        return;
    L5:
        r4 = com.yy.hiyo.channel.b.y;
        goto L6
    }

    private void z7(final Uri r4) {
        ServiceManager.v().d(com.yy.hiyo.cactivity.base.service.d.class, new r0(r4));
    }

    public void S2(Uri r4) {
        String r0 = r4.getQueryParameter("gid");
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(r0).x().zb(new p(this, r0, r4));
    }

    @Override // com.yy.appbase.deeplink.h
    public com.yy.appbase.deeplink.data.b b(final Uri r11, int r12, final Object r13) {
        Runnable r5 = null;
        if (r11 != null) goto L5;
    L521:
        com.yy.base.logger.m.d("UriHandleDelegate", "handle fail, uri: " + r11, new Object[0]);
        return null;
    L5:
        if (r11.isOpaque() == true) goto L521;
        int r6 = com.yy.appbase.yyuri.a.o;
        if (r12 == r6) goto L11;
        R2(null);
    L11:
        if (r12 != com.yy.appbase.yyuri.a.b) goto L15;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, new com.yy.appbase.deeplink.data.a(false).d(true), Q2(r11));
    L15:
        if (r12 != com.yy.appbase.yyuri.a.C0) goto L19;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, M2(r11, r11.getQueryParameter("familyId")));
    L19:
        if (r12 == com.yy.appbase.yyuri.a.q) goto L21;
        if (r12 != r6) goto L26;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new e1(this, r11, r13));
    L26:
        if (r12 != com.yy.appbase.yyuri.a.p) goto L30;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new g2(this, r11, r13));
    L30:
        if (r12 != com.yy.appbase.yyuri.a.r) goto L34;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new s2(this, r11, r13));
    L34:
        if (r12 != com.yy.appbase.yyuri.a.s) goto L38;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new e3(this, r11, r13));
    L38:
        if (r12 != com.yy.appbase.yyuri.a.t) goto L42;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new q3(this, r11, r13));
    L42:
        if (r12 != com.yy.appbase.yyuri.a.A) goto L46;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new c4(this, r11, r13));
    L46:
        if (r12 != com.yy.appbase.yyuri.a.y) goto L50;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new p4(this, r11, r13));
    L50:
        if (r12 != com.yy.appbase.yyuri.a.z) goto L54;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new b5(this, r11, r13));
    L54:
        if (r12 != com.yy.appbase.yyuri.a.B) goto L58;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new j5(this, r11, r13));
    L58:
        if (r12 == com.yy.appbase.yyuri.a.d) goto L520;
        if (r12 == com.yy.appbase.yyuri.a.C) goto L520;
        if (r12 != com.yy.appbase.yyuri.a.e) goto L67;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new s3(this));
    L67:
        if (r12 != com.yy.appbase.yyuri.a.f) goto L71;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new d4(this));
    L71:
        if (r12 != com.yy.appbase.yyuri.a.g) goto L75;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new o4(this));
    L75:
        if (r12 != com.yy.appbase.yyuri.a.D) goto L79;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new z4(this, r11, r13));
    L79:
        if (r12 != com.yy.appbase.yyuri.a.E) goto L83;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new k5(this));
    L83:
        if (r12 != com.yy.appbase.yyuri.a.F) goto L87;
        com.yy.base.logger.m.l("UriHandleDelegate", "to chat session page!", new Object[0]);
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new com.yy.hiyo.module.yyuri.m());
    L87:
        if (r12 != com.yy.appbase.yyuri.a.G) goto L91;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new com.yy.hiyo.module.yyuri.x(this));
    L91:
        if (r12 != com.yy.appbase.yyuri.a.H) goto L95;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new i0(this));
    L95:
        if (r12 != com.yy.appbase.yyuri.a.I) goto L99;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new t0(this));
    L99:
        if (r12 != com.yy.appbase.yyuri.a.f888J) goto L103;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new p1(this));
    L103:
        if (r12 != com.yy.appbase.yyuri.a.K) goto L107;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new w1(this));
    L107:
        if (r12 != com.yy.appbase.yyuri.a.L) goto L111;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new x1(this));
    L111:
        if (r12 != com.yy.appbase.yyuri.a.M) goto L115;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new y1(this));
    L115:
        if (r12 != com.yy.appbase.yyuri.a.N) goto L119;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new z1(this));
    L119:
        if (r12 != com.yy.appbase.yyuri.a.O) goto L123;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new b2(this));
    L123:
        if (r12 != com.yy.appbase.yyuri.a.P) goto L127;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new c2(this, r11));
    L127:
        if (r12 != com.yy.appbase.yyuri.a.Q) goto L131;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new d2(this));
    L131:
        if (r12 != com.yy.appbase.yyuri.a.R) goto L139;
        if (com.yy.base.utils.p1.X(r11.getQueryParameter("uid")) <= 0) goto L135;
        com.yy.appbase.deeplink.data.a r4 = new com.yy.appbase.deeplink.data.a(false);
    L137:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, r4, new e2(this, r11, r13));
    L135:
        r4 = null;
        goto L137
    L139:
        if (r12 != com.yy.appbase.yyuri.a.S) goto L143;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new f2(this, r11, r13));
    L143:
        if (r12 != com.yy.appbase.yyuri.a.T) goto L147;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new h2(this, r11));
    L147:
        if (r12 != com.yy.appbase.yyuri.a.H0) goto L151;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new i2(this, r11));
    L151:
        if (r12 != com.yy.appbase.yyuri.a.c) goto L155;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, O2(r11));
    L155:
        if (r12 != com.yy.appbase.yyuri.a.h) goto L159;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new j2(this, r11));
    L159:
        if (r12 == com.yy.appbase.yyuri.a.i) goto L518;
        if (r12 == com.yy.appbase.yyuri.a.j) goto L518;
        if (r12 != com.yy.appbase.yyuri.a.k) goto L168;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new m2(this, r11));
    L168:
        if (r12 != com.yy.appbase.yyuri.a.l) goto L172;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new n2(this, r11));
    L172:
        if (r12 != com.yy.appbase.yyuri.a.m) goto L176;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new o2(this, r11));
    L176:
        if (r12 != com.yy.appbase.yyuri.a.n) goto L180;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new p2(this, r11));
    L180:
        if (r12 != com.yy.appbase.yyuri.a.V) goto L184;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new q2(this, r11));
    L184:
        if (r12 != com.yy.appbase.yyuri.a.i0) goto L188;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new r2(this, r11, r13));
    L188:
        if (r12 != com.yy.appbase.yyuri.a.j0) goto L192;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new t2(this, r11));
    L192:
        if (r12 != com.yy.appbase.yyuri.a.U) goto L196;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, new com.yy.appbase.deeplink.data.a(P2(r11), PageType.PLAY), new u2(this, r11, r13));
    L196:
        if (r12 != com.yy.appbase.yyuri.a.W) goto L200;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new v2(this, r11));
    L200:
        if (r12 != com.yy.appbase.yyuri.a.X) goto L204;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new x2(this, r11));
    L204:
        if (r12 != com.yy.appbase.yyuri.a.Y) goto L208;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new y2(this));
    L208:
        if (r12 != com.yy.appbase.yyuri.a.Z) goto L212;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new z2(this, r11));
    L212:
        if (r12 != com.yy.appbase.yyuri.a.a0) goto L216;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new a3(this, r11));
    L216:
        if (r12 != com.yy.appbase.yyuri.a.b0) goto L220;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new b3(this, r11));
    L220:
        if (r12 != com.yy.appbase.yyuri.a.c0) goto L224;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new c3(this, r11));
    L224:
        if (r12 != com.yy.appbase.yyuri.a.h0) goto L232;
        if (com.yy.base.env.l.v0() == true) goto L228;
        com.yy.appbase.deeplink.data.a r0 = new com.yy.appbase.deeplink.data.a(P2(r11), PageType.PLAY);
        r5 = new d3(this, r11, r13);
        com.yy.appbase.deeplink.data.a r7 = r0;
    L230:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, r7, r5);
    L228:
        r7 = null;
        goto L230
    L232:
        if (r12 != com.yy.appbase.yyuri.a.d0) goto L239;
        if (com.yy.base.env.l.v0() == true) goto L237;
        r5 = new f3(this, r11);
    L237:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, r5);
    L239:
        if (r12 != com.yy.appbase.yyuri.a.e0) goto L246;
        if (com.yy.base.env.l.v0() == true) goto L244;
        r5 = new g3(this, r11);
    L244:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, r5);
    L246:
        if (r12 != com.yy.appbase.yyuri.a.f0) goto L253;
        if (com.yy.base.env.l.v0() == true) goto L251;
        r5 = new i3(this);
    L251:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, r5);
    L253:
        if (r12 != com.yy.appbase.yyuri.a.g0) goto L260;
        if (com.yy.base.env.l.v0() == true) goto L258;
        r5 = new j3(this, r11);
    L258:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, r5);
    L260:
        if (r12 != com.yy.appbase.yyuri.a.k0) goto L264;
        return i6(r11, r12, r13);
    L264:
        if (r12 != com.yy.appbase.yyuri.a.l0) goto L268;
        return h6(r11, r12, r13);
    L268:
        if (r12 != com.yy.appbase.yyuri.a.m0) goto L272;
        return k6(r11, r12, r13);
    L272:
        if (r12 != com.yy.appbase.yyuri.a.n0) goto L276;
        return j6(r11, r12, r13);
    L276:
        if (r12 != com.yy.appbase.yyuri.a.o0) goto L280;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new k3());
    L280:
        if (r12 != com.yy.appbase.yyuri.a.p0) goto L284;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new l3(this, r11, r13));
    L284:
        if (r12 != com.yy.appbase.yyuri.a.r0) goto L288;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new m3(this, r11));
    L288:
        if (r12 != com.yy.appbase.yyuri.a.s0) goto L292;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new n3(this, r11));
    L292:
        if (r12 != com.yy.appbase.yyuri.a.t0) goto L296;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new o3(this, r11, r13));
    L296:
        if (r12 != com.yy.appbase.yyuri.a.q0) goto L300;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new p3(this, r11, r13));
    L300:
        if (r12 != com.yy.appbase.yyuri.a.u0) goto L304;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new r3(this, r11));
    L304:
        if (r12 != com.yy.appbase.yyuri.a.u) goto L308;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new t3(this, r11));
    L308:
        if (r12 != com.yy.appbase.yyuri.a.v) goto L312;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new u3(this, r11));
    L312:
        if (r12 != com.yy.appbase.yyuri.a.w) goto L316;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new v3(this, r11));
    L316:
        if (r12 != com.yy.appbase.yyuri.a.x) goto L320;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new w3(this, r11));
    L320:
        if (r12 != com.yy.appbase.yyuri.a.v0) goto L324;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new x3(this, r11));
    L324:
        if (r12 != com.yy.appbase.yyuri.a.F0) goto L328;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new y3(this, r11));
    L328:
        if (r12 != com.yy.appbase.yyuri.a.Z0) goto L332;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new z3(this, r11));
    L332:
        if (r12 != com.yy.appbase.yyuri.a.a1) goto L336;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new a4(this, r11));
    L336:
        if (r12 != com.yy.appbase.yyuri.a.e1) goto L340;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new b4(this, r11));
    L340:
        if (r12 != com.yy.appbase.yyuri.a.i1) goto L344;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new e4(this, r11));
    L344:
        if (r12 != com.yy.appbase.yyuri.a.n1) goto L348;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new f4(this, r11));
    L348:
        if (r12 != com.yy.appbase.yyuri.a.j1) goto L352;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new g4(this, r11));
    L352:
        if (r12 != com.yy.appbase.yyuri.a.f1) goto L356;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new h4(this, r11));
    L356:
        if (r12 != com.yy.appbase.yyuri.a.b1) goto L360;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new i4(this, r11));
    L360:
        if (r12 != com.yy.appbase.yyuri.a.c1) goto L364;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new j4(this, r11));
    L364:
        if (r12 != com.yy.appbase.yyuri.a.w0) goto L368;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new k4(this, r11));
    L368:
        if (r12 != com.yy.appbase.yyuri.a.x0) goto L372;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new l4(this, r11));
    L372:
        if (r12 != com.yy.appbase.yyuri.a.y0) goto L376;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new m4(this, r11, r13));
    L376:
        if (r12 != com.yy.appbase.yyuri.a.z0) goto L380;
        return K6(r11, r12, r13);
    L380:
        if (r12 != com.yy.appbase.yyuri.a.A0) goto L384;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new n4(this));
    L384:
        if (r12 != com.yy.appbase.yyuri.a.B0) goto L388;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new q4(this));
    L388:
        if (r12 != com.yy.appbase.yyuri.a.D0) goto L392;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new r4(this, r11));
    L392:
        if (r12 != com.yy.appbase.yyuri.a.E0) goto L396;
        return E6(r11, r12, r13);
    L396:
        if (r12 != com.yy.appbase.yyuri.a.G0) goto L400;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new s4(r11));
    L400:
        if (r12 != com.yy.appbase.yyuri.a.I0) goto L404;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new t4(this, r11, r13));
    L404:
        if (r12 != com.yy.appbase.yyuri.a.J0) goto L408;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new u4(this, r11));
    L408:
        if (r12 != com.yy.appbase.yyuri.a.K0) goto L412;
        return Y7(r11, r12, r13);
    L412:
        if (r12 != com.yy.appbase.yyuri.a.L0) goto L416;
        return j7(r11, r12, r13);
    L416:
        if (r12 != com.yy.appbase.yyuri.a.M0) goto L420;
        return i8(r11, r12, r13);
    L420:
        if (r12 != com.yy.appbase.yyuri.a.N0) goto L424;
        return I7(r11, r12, r13);
    L424:
        if (r12 != com.yy.appbase.yyuri.a.P0) goto L428;
        return T7(r11, r12, r13);
    L428:
        if (r12 != com.yy.appbase.yyuri.a.O0) goto L432;
        return j8(r11, r12, r13);
    L432:
        if (r12 != com.yy.appbase.yyuri.a.Q0) goto L436;
        return t7(r11, r12, r13);
    L436:
        if (r12 != com.yy.appbase.yyuri.a.R0) goto L440;
        return u7(r11, r12, r13);
    L440:
        if (r12 != com.yy.appbase.yyuri.a.S0) goto L444;
        return s7(r11, r12, r13);
    L444:
        if (r12 != com.yy.appbase.yyuri.a.T0) goto L448;
        return v7(r11, r12, r13);
    L448:
        if (r12 != com.yy.appbase.yyuri.a.U0) goto L452;
        return Z7(r11, r12, r13);
    L452:
        if (r12 != com.yy.appbase.yyuri.a.V0) goto L456;
        return U7(r11, r12, r13);
    L456:
        if (r12 != com.yy.appbase.yyuri.a.W0) goto L460;
        return I2(r11, r12, r13);
    L460:
        if (r12 != com.yy.appbase.yyuri.a.X0) goto L464;
        return H2(r11, r12, r13);
    L464:
        if (r12 != com.yy.appbase.yyuri.a.Y0) goto L468;
        return P6(r11, r12, r13);
    L468:
        if (r12 != com.yy.appbase.yyuri.a.d1) goto L472;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new v4(this, r11, r13));
    L472:
        if (r12 != com.yy.appbase.yyuri.a.g1) goto L476;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new w4(this, r11, r13));
    L476:
        if (r12 != com.yy.appbase.yyuri.a.h1) goto L480;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new x4(this));
    L480:
        if (r12 != com.yy.appbase.yyuri.a.k1) goto L484;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new y4(this, r11));
    L484:
        if (r12 != com.yy.appbase.yyuri.a.l1) goto L488;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new a5(this, r11));
    L488:
        if (r12 != com.yy.appbase.yyuri.a.m1) goto L492;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new c5(this, r11));
    L492:
        if (r12 != com.yy.appbase.yyuri.a.o1) goto L496;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new d5(this, r11));
    L496:
        if (r12 != com.yy.appbase.yyuri.a.p1) goto L500;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new e5(this, r11));
    L500:
        if (r12 != com.yy.appbase.yyuri.a.q1) goto L504;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new f5(this, r11));
    L504:
        if (r12 != com.yy.appbase.yyuri.a.r1) goto L508;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new g5(this, r11));
    L508:
        if (r12 != com.yy.appbase.yyuri.a.s1) goto L512;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new h5(this, r11));
    L512:
        if (r12 != com.yy.appbase.yyuri.a.t1) goto L516;
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new i5(this));
    L516:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, null);
    L518:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new k2(this, r11));
    L520:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new h3(this, r11, r13));
    L21:
        return new com.yy.appbase.deeplink.data.b(r11, r12, r13, null, new w2(this, r11, r13));
    }

    @Override // com.yy.appbase.deeplink.h
    public void c(@Nullable DeepLinkBundle r4) {
        com.yy.base.logger.m.l("UriHandleDelegate", "notify bundle: " + r4, new Object[0]);
        if (r4 == null) goto L6;
        com.yy.framework.core.v.r().e(com.yy.appbase.growth.l.l0, r4.getUri());
        ServiceManagerProxy.c().d(com.yy.hiyo.channel.base.service.c0.class, new k(this, r4));
        return;
    }

    public void k7(int r2) {
        com.yy.framework.core.v.r().a(r2);
    }
}
