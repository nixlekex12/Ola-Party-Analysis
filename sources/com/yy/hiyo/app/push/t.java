package com.yy.hiyo.app.push;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.push.NotificationManager;
import com.yy.appbase.push.NotificationTrack;
import com.yy.appbase.push.PushNotification;
import com.yy.appbase.push.PushNotificationData;
import com.yy.appbase.push.PushShowLimitManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.z;
import com.yy.hiyo.app.ServiceManager;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.IMPKAcceptReqBean;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.base.teamgame.TeamInviteResCodeHelper;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.module.splash.SplashManager;
import com.yy.hiyo.newchannellist.TabType;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.webservice.WebEnvSettings;
import ikxd.msg.PushPayloadType;
import ikxd.msg.PushSourceType;
import java.util.Arrays;
import java.util.List;
import net.ihago.social.api.aiencourage.InvokeType;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class t extends com.yy.framework.core.k {
    private GameMessageModel a;
    private com.yy.framework.core.t b;
    private com.yy.hiyo.game.service.callback.k c;

    class a implements com.yy.base.callback.a<g0> {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ t c;

        /* JADX INFO: renamed from: com.yy.hiyo.app.push.t$a$a, reason: collision with other inner class name */
        class C1037a implements com.yy.appbase.service.callback.t {
            final /* synthetic */ a a;

            /* JADX INFO: renamed from: com.yy.hiyo.app.push.t$a$a$a, reason: collision with other inner class name */
            class RunnableC1038a implements Runnable {
                final /* synthetic */ C1037a a;

                RunnableC1038a(C1037a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (((com.yy.hiyo.game.service.f) this.a.a.c.getServiceManager().U(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L5;
                L8:
                    boolean r0 = true;
                L9:
                    if (r0 == true) goto L11;
                    com.yy.appbase.analogai.b.a().b(InvokeType.AiInviteGame.getValue(), this.a.a.a, null, null);
                L11:
                    com.yy.base.logger.m.l("PushJumpController", "isInGameOrVoiceRoom" + r0, new Object[0]);
                    return;
                L5:
                    if (p1.G(com.yy.base.env.l.l()) == true) goto L8;
                    r0 = false;
                    goto L9
                }
            }

            C1037a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(String r1, long r2) {
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(List<UserInfoKS> r6) {
                if (r6 != null) goto L4;
                return;
            L4:
                if (r6.isEmpty() == true) goto L14;
                UserInfoKS r7 = r6.get(0);
                com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) this.a.c.getServiceManager().U(com.yy.hiyo.game.service.i.class);
                if (r1 != null) goto L8;
                return;
            L8:
                GameInfo r2 = r1.getGameInfoByGid(this.a.b);
                if (r2 != null) goto L11;
                return;
            L11:
                GameMessageModel r3 = new GameMessageModel();
                r3.setToUserId(this.a.a);
                r3.setToUserName(r7.nick);
                r3.setGameId(this.a.b);
                r3.setGameName(r2.getGname());
                r3.setFrom(1);
                r3.setType(0);
                r3.setContent("");
                Message r0 = Message.obtain();
                r0.what = com.yy.hiyo.im.m.r;
                r0.arg1 = 1;
                r0.obj = r3;
                com.yy.framework.core.v.r().v(r0);
                com.yy.base.taskexecutor.u.X(new RunnableC1038a(this), 60000);
                return;
            }
        }

        a(t r1, long r2, String r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        public void a(g0 r4) {
            r4.EB(this.a, new C1037a(this));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(g0 r1) {
            a(r1);
        }
    }

    class b implements com.yy.base.callback.a<i0> {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ t c;

        b(t r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(final i0 r4) {
            String r0 = t.CO(this.c, this.a);
            final String r1 = this.b;
            r4.oe(r0, new com.yy.hiyo.app.push.u(this, r1, r4));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(i0 r1) {
            a(r1);
        }
    }

    class c implements com.yy.base.callback.a<com.yy.hiyo.game.service.f> {
        final /* synthetic */ String a;
        final /* synthetic */ PushSourceType b;
        final /* synthetic */ t c;

        c(t r1, String r2, PushSourceType r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(com.yy.hiyo.game.service.f r4) {
            com.yy.hiyo.game.service.bean.k r0 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_PUSH);
            r0.e(this.a);
            r0.addExtendValue("first_ent_type", 3);
            r0.addExtendValue("comment_field", this.b.toString());
            r4.l6(r0, 2);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.game.service.f r1) {
            a(r1);
        }
    }

    class d implements com.yy.base.callback.a<com.yy.hiyo.game.service.f> {
        final /* synthetic */ String a;
        final /* synthetic */ PushSourceType b;
        final /* synthetic */ t c;

        d(t r1, String r2, PushSourceType r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(com.yy.hiyo.game.service.f r5) {
            com.yy.hiyo.game.service.bean.k r0 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_PUSH);
            r0.e(this.a);
            r0.f("default");
            r0.addExtendValue("first_ent_type", 3);
            r0.addExtendValue("comment_field", this.b.toString());
            r5.l6(r0, 3);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.game.service.f r1) {
            a(r1);
        }
    }

    class e implements com.yy.base.callback.a<h0> {
        final /* synthetic */ String a;
        final /* synthetic */ t b;

        e(t r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(h0 r4) {
            WebEnvSettings r0 = new WebEnvSettings();
            r0.url = UriProvider.c1(this.a, "", "");
            r0.usePageTitle = false;
            r0.isFullScreen = true;
            r0.disablePullRefresh = true;
            r0.backBtnResId = R.drawable.nav_back_white;
            r0.webviewFeature = 1;
            r4.loadUrl(r0);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(h0 r1) {
            a(r1);
        }
    }

    class f implements com.yy.base.callback.a<com.yy.hiyo.game.service.i> {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;
        final /* synthetic */ int c;
        final /* synthetic */ long d;
        final /* synthetic */ PushSourceType f;
        final /* synthetic */ t g;

        class a implements com.yy.base.callback.a<IGameService> {
            final /* synthetic */ GameInfo a;
            final /* synthetic */ f b;

            a(f r1, GameInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            public void a(IGameService r8) {
                if (r8.ry(this.a) == false) goto L5;
                com.yy.hiyo.game.service.bean.i r9 = new com.yy.hiyo.game.service.bean.i(GameContextDef$JoinFrom.FROM_PUSH);
                r9.addExtendValue("isMatchAi", Boolean.valueOf(this.b.b));
                r9.addExtendValue("matchAiSex", Integer.valueOf(this.b.c));
                r9.addExtendValue("matchTargetUid", Long.valueOf(this.b.d));
                r9.addExtendValue("game_from", GameContextDef$GameFrom.PUSH_START_GAME.getId());
                r9.addExtendValue("first_ent_type", 3);
                r9.addExtendValue("comment_field", this.b.f.toString());
                ((com.yy.hiyo.game.service.f) this.b.g.getServiceManager().U(com.yy.hiyo.game.service.f.class)).R6(this.a, r9, null);
                return;
            L5:
                Message r10 = Message.obtain();
                r10.obj = this.b.a;
                Bundle r5 = new Bundle();
                r5.putBoolean("isMatchAi", this.b.b);
                r5.putInt("matchAiSex", this.b.c);
                r5.putLong("matchTargetUid", this.b.d);
                r5.putString("first_ent_type", "3");
                r5.putString("comment_field", this.b.f.toString());
                r10.setData(r5);
                com.yy.hiyo.gamelist.base.service.a r0 = (com.yy.hiyo.gamelist.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.a.class);
                if (r0 == null) goto L10;
                r0.vL(r10);
                return;
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(IGameService r1) {
                a(r1);
            }
        }

        f(t r1, String r2, boolean r3, int r4, long r5, PushSourceType r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r7;
        }

        public void a(com.yy.hiyo.game.service.i r4) {
            GameInfo r5 = r4.getGameInfoByGid(this.a);
            if (r5 != null) goto L5;
            return;
        L5:
            this.g.getServiceManager().d(IGameService.class, new a(this, r5));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.game.service.i r1) {
            a(r1);
        }
    }

    class g implements com.yy.base.callback.a<i0> {
        final /* synthetic */ String a;
        final /* synthetic */ t b;

        g(t r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(i0 r3) {
            r3.nO(t.CO(this.b, this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(i0 r1) {
            a(r1);
        }
    }

    class h implements com.yy.base.callback.a<h0> {
        final /* synthetic */ WebEnvSettings a;
        final /* synthetic */ t b;

        h(t r1, WebEnvSettings r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(h0 r2) {
            r2.loadUrl(this.a);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(h0 r1) {
            a(r1);
        }
    }

    class i implements com.yy.base.callback.a<i0> {
        final /* synthetic */ String a;
        final /* synthetic */ t b;

        i(t r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(i0 r3) {
            r3.nO(t.CO(this.b, this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(i0 r1) {
            a(r1);
        }
    }

    class j implements Runnable {
        final /* synthetic */ t a;

        j(t r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Message r0 = Message.obtain();
            Bundle r1 = new Bundle();
            r1.putLong("target_uid", 10);
            r1.putBoolean("xiaolang_from_push", true);
            r0.setData(r1);
            r0.what = com.yy.appbase.a.m;
            this.a.sendMessage(r0);
        }
    }

    class k implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;
        final /* synthetic */ boolean d;
        final /* synthetic */ boolean f;
        final /* synthetic */ t g;

        k(t r1, String r2, String r3, boolean r4, boolean r5, boolean r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("PushJumpController", "handlePushData payload: %s, msgId: %s, isFcmType: %b, isPushSdkStyle: %b, isOffline: %b", new Object[]{this.a, this.b, Boolean.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.f)});     // Catch: Exception -> L25
            JSONObject r8 = com.yy.base.utils.json.a.f(this.a);     // Catch: Exception -> L25
            String r2 = r8.optString("push_channel");     // Catch: Exception -> L25
            if (p1.E(r2) == true) goto L6;
        L8:
            String r6 = r2;
            String r3 = r8.optString("push_source");     // Catch: Exception -> L25
            NotificationManager r9 = NotificationManager.Instance;     // Catch: Exception -> L25
            PushNotificationData r4 = new PushNotificationData(0, r6, r9.getPushSourceType(r3), r8);     // Catch: Exception -> L25
            r4.X(this.f);     // Catch: Exception -> L25
            r9.cancelNotification(r4);     // Catch: Exception -> L25
            if (r4.y() != (-1)) goto L13;
            com.yy.base.logger.m.w("PushJumpController", "handlePushData ignore, payloadType == -1", new Object[0]);     // Catch: Exception -> L25
            NotificationTrack.k(r4, "1");     // Catch: Exception -> L25
            return;
        L13:
            if (this.c == true) goto L15;
        L23:
            t.BO(this.g, r4);     // Catch: Exception -> L25
            return;
        L15:
            if (this.d == true) goto L23;
            long r5 = 0;
            if (p1.G(this.b) == true) goto L28;
        L22:
            com.yy.hiyo.push.base.g.d().uploadFcmClickEvtToHiido(this.g.getActivity(), r5, r4.z());     // Catch: Exception -> L25
            goto L23
        L28:
            r5 = Long.parseLong(this.b);     // Catch: Exception -> L20
        L20:
            e = move-exception;
            com.yy.base.logger.m.c("PushJumpController", "parsePushMsgId error", e, new Object[0]);     // Catch: Exception -> L25
            goto L22
        L6:
            if (this.c == false) goto L8;
            r2 = "128";
        L25:
            e = move-exception;
            com.yy.base.logger.m.c("PushJumpController", "handlePayload error", e, new Object[0]);
            NotificationTrack.l(this.a, "-1");
        }
    }

    class l implements com.yy.base.callback.a<com.yy.hiyo.game.service.i> {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ PushSourceType d;
        final /* synthetic */ t f;

        class a implements com.yy.base.callback.a<com.yy.hiyo.game.service.j> {
            final /* synthetic */ GameInfo a;
            final /* synthetic */ l b;

            /* JADX INFO: renamed from: com.yy.hiyo.app.push.t$l$a$a, reason: collision with other inner class name */
            class C1039a implements com.yy.hiyo.game.service.callback.l {
                final /* synthetic */ a a;

                C1039a(a r1) {
                    this.a = r1;
                }

                @Override // com.yy.hiyo.game.service.callback.l
                public void a(String r3) {
                    IndieGamePlayContext r4 = new IndieGamePlayContext.Builder(GameContextDef$JoinFrom.FROM_PUSH).roomId(r3).payload(this.a.b.c).build();
                    r4.addExtendValue("game_from", GameContextDef$GameFrom.PUSH_START_GAME.getId());
                    r4.addExtendValue("first_ent_type", 3);
                    r4.addExtendValue("comment_field", this.a.b.d.toString());
                    ((com.yy.hiyo.game.service.f) this.a.b.f.getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(this.a.a, r4);
                    com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("function_id", "4").p("gid", this.a.b.a));
                }

                @Override // com.yy.hiyo.game.service.callback.l
                public void b(long r1, String r3) {
                    TeamInviteResCodeHelper.showToast(r1);
                }
            }

            a(l r1, GameInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            public void a(com.yy.hiyo.game.service.j r3) {
                r3.gl().lz(this.b.b, new C1039a(this));
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.game.service.j r1) {
                a(r1);
            }
        }

        l(t r1, String r2, String r3, String r4, PushSourceType r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public void a(com.yy.hiyo.game.service.i r5) {
            GameInfo r6 = r5.getGameInfoByGid(this.a);
            if (r6 != null) goto L6;
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_game_not_support), 0);
            ((com.yy.hiyo.game.service.i) ServiceManager.v().U(com.yy.hiyo.game.service.i.class)).fetchHomeGameStatics(true);
            return;
        L6:
            IGameService r1 = (IGameService) this.f.getServiceManager().U(IGameService.class);
            if (r1 != null) goto L10;
            return;
        L10:
            if (r1.ry(r6) == false) goto L12;
            this.f.getServiceManager().d(com.yy.hiyo.game.service.j.class, new a(this, r6));
            return;
        L12:
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_game_start_download), 1);
            r1.Jk(r6);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.game.service.i r1) {
            a(r1);
        }
    }

    class m implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ t b;

        m(t r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Message r0 = Message.obtain();
            Bundle r1 = new Bundle();
            long r2 = this.a;
            if (r2 != 10) goto L5;
        L8:
            r1.putLong("target_uid", r2);
            r0.setData(r1);
            int r3 = com.yy.framework.core.d.OFFICIAL_IM_SHOW;
        L9:
            r0.what = r3;
            this.b.sendMessageSync(r0);
            return;
        L5:
            if (r2 == 14) goto L8;
            r1.putLong("target_uid", r2);
            r1.putInt("im_page_source", 9);
            r0.setData(r1);
            r3 = com.yy.framework.core.d.IM_ROOM_SHOW;
            goto L9
        }
    }

    class n implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ boolean b;
        final /* synthetic */ t c;

        n(t r1, long r2, boolean r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Message r0 = Message.obtain();
            ProfileReportBean r1 = new ProfileReportBean();
            r1.setUid(Long.valueOf(this.a));
            r1.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.m()));
            r1.setSource(0);
            r0.what = com.yy.hiyo.user.base.e.z;
            r0.arg1 = 0;
            r0.arg2 = -1;
            r0.obj = r1;
            Bundle r2 = new Bundle();
            r2.putBoolean("like_animation", this.b);
            r0.setData(r2);
            this.c.sendMessage(r0);
        }
    }

    class o implements com.yy.base.callback.a<com.yy.hiyo.game.service.i> {
        final /* synthetic */ t a;

        class a implements com.yy.base.callback.a<g0> {
            final /* synthetic */ GameInfo a;
            final /* synthetic */ o b;

            a(o r1, GameInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            public void a(g0 r11) {
                UserInfoKS r12 = r11.u3(com.yy.appbase.account.b.n());
                if (r12 != null) goto L5;
                return;
            L5:
                IGameService r0 = (IGameService) this.b.a.getServiceManager().U(IGameService.class);
                com.yy.hiyo.game.service.j r1 = (com.yy.hiyo.game.service.j) this.b.a.getServiceManager().U(com.yy.hiyo.game.service.j.class);
                if (r0 != null) goto L8;
                return;
            L8:
                if (r1 != null) goto L11;
                return;
            L11:
                if (r0.ry(this.a) == true) goto L13;
                z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.j, t.EO(this.b.a)));
                this.a.downloadInfo.setFrom(GameDownloadInfo.DownloadFrom.im);
                r0.Jk(this.a);
                return;
            L13:
                if (IMPKAcceptReqBean.checkBean(IMPKAcceptReqBean.newBuilder().pk_id(t.EO(this.b.a).getPkId()).accept(true).my_sex(r12.sex).my_nick(r12.nick).my_pic_url(r12.avatar).build()) == true) goto L16;
                return;
            L16:
                if (t.EO(this.b.a).isFromTeamInvite() == true) goto L18;
            L20:
                r1.KD(t.EO(this.b.a).getPkId());
                return;
            L18:
                if (r1.I0() == null) goto L20;
                r1.I0().y6(this.a.getGid(), t.EO(this.b.a).getGameTemplate(), t.EO(this.b.a).getTeamId(), true, t.EO(this.b.a).getFromUserId(), t.FO(this.b.a));
                goto L20
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(g0 r1) {
                a(r1);
            }
        }

        o(t r1) {
            this.a = r1;
        }

        public void a(com.yy.hiyo.game.service.i r4) {
            GameInfo r5 = r4.getGameInfoByGid(t.EO(this.a).getGameId());
            if (r5 != null) goto L5;
            return;
        L5:
            this.a.getServiceManager().d(g0.class, new a(this, r5));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.game.service.i r1) {
            a(r1);
        }
    }

    class p implements com.yy.hiyo.game.service.callback.k {
        final /* synthetic */ t a;

        class a implements com.yy.base.callback.a<com.yy.hiyo.game.service.i> {
            final /* synthetic */ String a;
            final /* synthetic */ long b;
            final /* synthetic */ p c;

            a(p r1, String r2, long r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            public void a(com.yy.hiyo.game.service.i r4) {
                GameInfo r5 = r4.getGameInfoByGid(this.a);
                if (r5 != null) goto L5;
                return;
            L5:
                TeamInviteResCodeHelper.handleResCode(this.b, t.HO(this.c.a), r5);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.game.service.i r1) {
                a(r1);
            }
        }

        p(t r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void a(String r8, String r9, boolean r10, int r11) {
            t.GO(this.a, r8, true, null, null, r9, r11);
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void b(String r1, long r2) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void c(long r1, String r3) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void d(String r2, String r3, boolean r4, long r5) {
            this.a.getServiceManager().d(com.yy.hiyo.game.service.i.class, new a(this, r2, r5));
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

    class q implements com.yy.base.callback.a<com.yy.hiyo.game.service.i> {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ t f;

        class a implements com.yy.base.callback.a<g0> {
            final /* synthetic */ GameInfo a;
            final /* synthetic */ q b;

            /* JADX INFO: renamed from: com.yy.hiyo.app.push.t$q$a$a, reason: collision with other inner class name */
            class RunnableC1040a implements Runnable {
                final /* synthetic */ a a;

                RunnableC1040a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ToastUtils.q(t.IO(this.a.b.f), x0.k(R.string.game_invalid), CrashConfig.DEFAULT_MAX_NO_OF_LINES);
                }
            }

            a(q r1, GameInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            public void a(g0 r8) {
                UserInfoKS r0 = r8.u3(com.yy.appbase.account.b.n());
                UserInfoKS r1 = r8.u3(t.EO(this.b.f).getFromUserId());
                if (r0.ver != 0) goto L5;
            L6:
                com.yy.base.taskexecutor.u.W(new RunnableC1040a(this));
                if (r0.ver != 0) goto L10;
                r8.EB(com.yy.appbase.account.b.n(), null);
            L10:
                if (r1.ver != 0) goto L13;
                r8.EB(t.EO(this.b.f).getFromUserId(), null);
            L13:
                if (t.EO(this.b.f).isFromTeamInvite() == false) goto L16;
                ((com.yy.hiyo.game.service.j) this.b.f.getServiceManager().U(com.yy.hiyo.game.service.j.class)).DI(t.EO(this.b.f).getPkId());
                com.yy.hiyo.game.service.bean.l r9 = new com.yy.hiyo.game.service.bean.l(GameContextDef$JoinFrom.FROM_NOTIFY);
                r9.setGameInfo(this.a);
                r9.x(this.b.c);
                r9.A(this.b.d);
                r9.w(t.EO(this.b.f).getFromUserId());
                ((com.yy.hiyo.game.service.f) this.b.f.getServiceManager().U(com.yy.hiyo.game.service.f.class)).jf(this.a, r9);
                return;
            L16:
                return;
            L5:
                if (r1.ver != 0) goto L13;
                goto L6
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(g0 r1) {
                a(r1);
            }
        }

        q(t r1, String r2, boolean r3, int r4, String r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public void a(com.yy.hiyo.game.service.i r4) {
            GameInfo r5 = r4.getGameInfoByGid(this.a);
            if (r5 != null) goto L6;
            return;
        L6:
            if (this.b == false) goto L9;
            this.f.getServiceManager().d(g0.class, new a(this, r5));
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.game.service.i r1) {
            a(r1);
        }
    }

    class r implements com.yy.base.callback.a<com.yy.hiyo.bbs.base.service.g> {
        final /* synthetic */ int a;
        final /* synthetic */ t b;

        r(t r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(com.yy.hiyo.bbs.base.service.g r2) {
            if (r2 == null) goto L5;
            r2.Sg(this.a);
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.bbs.base.service.g r1) {
            a(r1);
        }
    }

    class s implements com.yy.base.callback.a<com.yy.hiyo.im.r> {
        final /* synthetic */ long a;
        final /* synthetic */ String b;
        final /* synthetic */ t c;

        class a implements com.yy.hiyo.im.base.e {
            final /* synthetic */ s a;

            /* JADX INFO: renamed from: com.yy.hiyo.app.push.t$s$a$a, reason: collision with other inner class name */
            class RunnableC1041a implements Runnable {
                final /* synthetic */ com.yy.hiyo.im.base.e a;
                final /* synthetic */ a b;

                RunnableC1041a(a r1, com.yy.hiyo.im.base.e r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ((com.yy.hiyo.im.r) this.b.a.c.getServiceManager().U(com.yy.hiyo.im.r.class)).wx().g(this.a);
                }
            }

            a(s r1) {
                this.a = r1;
            }

            public static /* synthetic */ void a(a r0, long r1, String r3) {
                r0.b(r1, r3);
            }

            private /* synthetic */ void b(long r2, String r4) {
                com.yy.hiyo.im.base.m r3 = com.yy.hiyo.im.n.a.o(r2, r4);
                ((com.yy.hiyo.im.r) this.a.c.getServiceManager().U(com.yy.hiyo.im.r.class)).wx().a(r3, null);
            }

            @Override // com.yy.hiyo.im.base.e
            public void ad(com.yy.hiyo.im.base.m r3, ImMessageDBBean r4) {
                com.yy.base.taskexecutor.u.W(new RunnableC1041a(this, this));
                s r5 = this.a;
                final long r0 = r5.a;
                final String r6 = r5.b;
                com.yy.base.taskexecutor.u.q(new com.yy.hiyo.app.push.v(this, r0, r6));
            }

            @Override // com.yy.hiyo.im.base.e
            public void f4(com.yy.hiyo.im.base.data.d r1) {
            }
        }

        s(t r1, long r2, String r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        public void a(com.yy.hiyo.im.r r2) {
            r2.wx().h(new a(this));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.im.r r1) {
            a(r1);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.app.push.t$t, reason: collision with other inner class name */
    class C1042t implements com.yy.base.callback.a<h0> {
        final /* synthetic */ String a;
        final /* synthetic */ t b;

        C1042t(t r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(h0 r3) {
            r3.sw(this.a, "");
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(h0 r1) {
            a(r1);
        }
    }

    class u implements com.yy.base.callback.a<com.yy.hiyo.channel.base.t> {
        final /* synthetic */ EnterParam a;
        final /* synthetic */ t b;

        u(t r1, EnterParam r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(com.yy.hiyo.channel.base.t r2) {
            if (r2 == null) goto L5;
            r2.zd(this.a);
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.channel.base.t r1) {
            a(r1);
        }
    }

    class v implements com.yy.base.callback.a<i0> {
        final /* synthetic */ String a;
        final /* synthetic */ t b;

        v(t r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(i0 r3) {
            r3.nO(t.CO(this.b, this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(i0 r1) {
            a(r1);
        }
    }

    class w implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ t c;

        class a implements com.yy.base.callback.a<h0> {
            final /* synthetic */ WebEnvSettings a;
            final /* synthetic */ w b;

            a(w r1, WebEnvSettings r2) {
                this.b = r1;
                this.a = r2;
            }

            public void a(h0 r2) {
                r2.loadUrl(this.a);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(h0 r1) {
                a(r1);
            }
        }

        w(t r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebEnvSettings r0 = new WebEnvSettings();
            r0.isFullScreen = true;
            r0.isShowBackBtn = false;
            r0.usePageTitle = false;
            r0.url = this.a;
            r0.webViewBackgroundColor = com.yy.base.utils.i.f("#" + this.b, -872415232);
            r0.webWindowAnimator = false;
            r0.hideLastWindow = false;
            this.c.getServiceManager().d(h0.class, new a(this, r0));
        }
    }

    class x implements com.yy.base.callback.a<i0> {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ t c;

        x(t r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(i0 r3) {
            r3.oe(this.a, this.b);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(i0 r1) {
            a(r1);
        }
    }

    class y implements Runnable {
        final /* synthetic */ t a;

        class a implements com.yy.hiyo.login.base.d {
            final /* synthetic */ y a;

            a(y r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.login.base.d
            public void onCancel() {
                t.DO(this.a.a);
            }

            @Override // com.yy.hiyo.login.base.d
            public void onError(String r1, String r2) {
                t.DO(this.a.a);
            }

            @Override // com.yy.hiyo.login.base.d
            public void onSuccess() {
                t.DO(this.a.a);
            }
        }

        y(t r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.framework.core.v.r().m(com.yy.hiyo.main.msg.a.p, new a(this));
        }
    }

    public t(com.yy.framework.core.m r1) {
        super(r1);
        this.c = new p(this);
    }

    public static /* synthetic */ void AO(t r0) {
        r0.AP();
    }

    private /* synthetic */ void AP() {
        this.mDialogLinkManager.x(new m0(x0.k(R.string.logining), false, false, null));
    }

    static /* synthetic */ void BO(t r0, PushNotificationData r1) {
        r0.TO(r1);
    }

    private void BP(String r8, boolean r9, String r10, String r11, String r12, int r13) {
        getServiceManager().d(com.yy.hiyo.game.service.i.class, new q(this, r8, r9, r13, r12));
    }

    static /* synthetic */ String CO(t r0, String r1) {
        return r0.JO(r1);
    }

    private void CP(JSONObject r3, int r4, PushSourceType r5) {
        if (r4 != PushPayloadType.kPushPayloadGamePublic.getValue()) goto L11;
        JSONObject r6 = r3.optJSONObject("jump");
        if (r6 == null) goto L14;
        String r7 = r6.optString("gameid");
        com.yy.base.logger.m.l("PushJumpController", "jumpToGame gameId=%s", new Object[]{r7});
        if (p1.E(r7) == false) goto L9;
        return;
    L9:
        z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.i, com.yy.hiyo.im.v.c(r7)));
        aP(r7, r5);
        return;
    L14:
        return;
    L11:
        if (r4 != PushPayloadType.kPushPayloadGame.getValue()) goto L16;
        dP(r3, r5);
        return;
    }

    static /* synthetic */ void DO(t r0) {
        r0.KO();
    }

    private int DP(int r4) {
        if (r4 == 1) goto L12;
        if (r4 == 2) goto L12;
        if (r4 != 3) goto L8;
        return 2;
    L8:
        if (r4 == 4) goto L12;
        if (r4 == 5) goto L12;
        return 0;
    L12:
        return 1;
    }

    static /* synthetic */ GameMessageModel EO(t r0) {
        return r0.a;
    }

    private void EP() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L7;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.str_network_not_capable), 0);
        return;
    L7:
        if (this.mDialogLinkManager != null) goto L9;
        return;
    L9:
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.app.push.r(this));
    }

    static /* synthetic */ com.yy.hiyo.game.service.callback.k FO(t r0) {
        return r0.c;
    }

    static /* synthetic */ void GO(t r0, String r1, boolean r2, String r3, String r4, String r5, int r6) {
        r0.BP(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ Context HO(t r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context IO(t r0) {
        return r0.mContext;
    }

    private String JO(String r3) {
        return t1.a(r3, "fromPush", "true");
    }

    private void KO() {
        if (this.mDialogLinkManager != null) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.app.push.o(this));
    }

    private void LO(PushNotificationData r3) {
        JSONObject r0 = r3.w().optJSONObject("appjump");
        if (r0 == null) goto L15;
        String r1 = r0.optString(RemoteMessageConst.Notification.URL);
        if (r3.B() == PushSourceType.kPushSourcePlatformFollowBBS) goto L7;
    L13:
        ZO(r1);
        return;
    L7:
        if (r1.contains("backSquare=") == true) goto L13;
        if (r1.contains("?") == false) goto L11;
        StringBuilder r4 = new StringBuilder();
        r4.append(r1);
        String r2 = "&backSquare=true";
    L12:
        r4.append(r2);
        r1 = r4.toString();
        goto L13
    L11:
        r4 = new StringBuilder();
        r4.append(r1);
        r2 = "?backSquare=true";
        goto L12
    }

    private void MO(PushNotificationData r14) {
        JSONObject r0 = r14.w().optJSONObject("post");
        if (r0 != null) goto L5;
        return;
    L5:
        String r4 = r0.optString("ppostid", "");
        String r5 = r0.optString("postid", "");
        int r6 = r0.optInt("type");
        int r7 = r0.optInt("posttype");
        boolean r1 = r0.optBoolean("is_batch");
        int r10 = r0.optInt("ppostsource");
        String r11 = r0.optString("channelid");
        int r2 = r0.optInt("ptype", 0);
        boolean r3 = Arrays.asList(new Integer[]{82, 83, 84, 85, 1009}).contains(Integer.valueOf(r14.B().getValue()));
        PushSourceType r8 = r14.B();
        PushSourceType r9 = PushSourceType.kPushSourceBBSPostLike;
        if (r8 != r9) goto L8;
    L9:
        PushNotification.e.k(r5);
    L11:
        if (r14.B() != PushSourceType.kPushSourceBBSCommentHighQuality) goto L15;
        int r12 = DP(r2);
        int r13 = -1;
    L13:
        lP(r4, r5, r6, r7, r3, r13, r10, r11, r12);
        return;
    L15:
        if (r14.B() != r9) goto L19;
        if (r7 != 1) goto L19;
        r13 = 0;
    L18:
        r12 = 0;
    L19:
        if (r1 == true) goto L23;
        if (r6 == 0) goto L23;
        r13 = -1;
    L23:
        kP(r1, r10, r11);
        return;
    L8:
        if (r14.B() != PushSourceType.kPushSourceBBSCommentLike) goto L11;
        goto L9
    }

    private void NO(PushNotificationData r1) {
        EP();
        com.yy.base.taskexecutor.u.W(new y(this));
    }

    private void OO(PushNotificationData r18) {
        JSONObject r1 = r18.w();
        if (r1.has("im") == false) goto L15;
        JSONObject r2 = r1.optJSONObject("im");
        boolean r3 = r2.optBoolean("is_match", false);
        long r4 = r2.optLong("from_uid");
        if (r3 == false) goto L8;
        GameMessageModel r5 = com.yy.hiyo.im.p.a(r2, 0);
        com.yy.framework.core.v.r().e(com.yy.appbase.growth.l.e0, r5);
    L14:
        String r14 = "push_uid";
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click").p(RemoteMessageConst.MSGTYPE, "im_message").p("location", "6").p(r14, String.valueOf(r4)));
    L17:
        if (r1.has("task") == false) goto L23;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "im_push_click").p("push_source", String.valueOf(r18.B().getValue())));
        JSONObject r6 = r1.optJSONObject("task");
        if (r6 != null) goto L21;
        return;
    L21:
        String r7 = r6.optString("txt");
        getServiceManager().d(com.yy.hiyo.im.r.class, new s(this, r4, r7));
        return;
    L23:
        if (r1.has("msgType") == false) goto L37;
        int r8 = r1.optInt("msgType");
        if (r8 == 0) goto L27;
        if (r8 == 1) goto L33;
        return;
    L33:
        if (r1.has("fromUserId") == false) goto L42;
        long r9 = r1.optLong("fromUserId");
        hP(r9);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click").p(RemoteMessageConst.MSGTYPE, "im_message").p("location", "6").p(r14, String.valueOf(r9)));
        return;
    L42:
        return;
    L27:
        if (r1.has("gameTimeLimitType") == true) goto L29;
        return;
    L29:
        if (r1.optInt("gameTimeLimitType") != 2) goto L39;
        jP(r1.optString("gameId"), r1.optString("roomId"), r1.optString("infoPayload"), r18.B());
        return;
    L39:
        return;
    L37:
        return;
    L8:
        if (com.yy.hiyo.app.push.b.b(r4, r2) == true) goto L14;
        int r10 = r2.optInt("inviteType", 1);
        if (r10 != 2) goto L12;
        pP(r2, r4);
        goto L14
    L12:
        if (r10 != 1) goto L14;
        hP(r4);
        goto L14
    L15:
        r14 = "push_uid";
        r4 = 0;
        goto L17
    }

    private void PO(PushNotificationData r5) {
        JSONObject r6 = r5.w().optJSONObject("info");
        if (r6 != null) goto L5;
        return;
    L5:
        String r0 = r6.optString("said", "");
        String r7 = r6.optString("jump_url", "");
        if (p1.E(r0) == false) goto L8;
        return;
    L8:
        if (p1.E(r7) == true) goto L12;
        getServiceManager().d(i0.class, new x(this, r7, r0));
        z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.i, com.yy.hiyo.im.v.c(r0)));
        return;
    }

    private void RO(PushNotificationData r6) {
        JSONObject r7 = r6.w().optJSONObject("popup");
        if (r7 == null) goto L6;
        String r0 = r7.optString("uri");
        String r1 = r7.optString("web_uri");
        String r8 = r7.optString("bg_color");
        getServiceManager().d(i0.class, new v(this, r0));
        com.yy.base.taskexecutor.u.X(new w(this, r1, r8), 2000);
        return;
    }

    private void SO(PushNotificationData r6) {
        JSONObject r7 = r6.w().optJSONObject("uinfo");
        long r1 = com.yy.appbase.account.b.n();
        if (r7 == null) goto L5;
        r1 = r7.optLong("uid", r1);
        boolean r8 = r7.optBoolean("like");
    L6:
        Object[] r3 = new Object[2];
        r3[0] = String.valueOf(r1);
        if (r8 == false) goto L9;
        String r4 = "1";
    L10:
        r3[1] = r4;
        com.yy.base.logger.m.l("PushJumpController", "jumpToProfile uid:%s,playLikeSvga:%s", r3);
        com.yy.base.taskexecutor.u.W(new n(this, r1, r8));
        return;
    L9:
        r4 = "0";
        goto L10
    L5:
        r8 = false;
        goto L6
    }

    private void TO(PushNotificationData r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        NotificationTrack.x(this.mContext, r5);
        PushShowLimitManager.l();
        com.yy.framework.core.v.r().e(com.yy.appbase.growth.l.I, String.valueOf(r5.z()));
        if (r5.B() == PushSourceType.UNRECOGNIZED) goto L9;
        int r0 = r5.B().getValue();
        ServiceManager.v().d(com.yy.hiyo.bbs.base.service.g.class, new r(this, r0));
        if (r5.B() != PushSourceType.kPushSourceUnregUserSocial) goto L9;
        com.yy.framework.core.v.r().e(com.yy.appbase.growth.l.b, r5.v());
    L9:
        UO(r5);
    }

    private void UO(PushNotificationData r10) {
        if (r10 != null) goto L5;
        return;
    L5:
        if (r10.B() != PushSourceType.kPushSourceChannel) goto L11;
        String r0 = r10.f();
        com.yy.appbase.service.k r1 = (com.yy.appbase.service.k) ServiceManagerProxy.getService(com.yy.appbase.service.k.class);
        if (r1 == null) goto L11;
        if (TextUtils.isEmpty(r0) == true) goto L11;
        r1.Hu(r0);
    L11:
        int r2 = r10.y();
        com.yy.base.logger.m.l("PushJumpController", "handlePushJump payloadType: " + r2, new Object[0]);
        if (r2 != PushPayloadType.kPushPayloadWolf.getValue()) goto L17;
        sP();
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click");
        String r3 = "official_message";
    L14:
        com.yy.yylite.commonbase.hiido.a r12 = r11.p(RemoteMessageConst.MSGTYPE, r3).p("location", "6");
    L15:
        com.yy.yylite.commonbase.hiido.i.O(r12);
        return;
    L17:
        if (r2 != PushPayloadType.kPushPayloadIm.getValue()) goto L20;
        OO(r10);
        return;
    L20:
        if (r2 != PushPayloadType.kPushPayloadWebJump.getValue()) goto L23;
        XO(r10);
        return;
    L23:
        if (r2 != PushPayloadType.kPushPayloadAppJump.getValue()) goto L26;
        LO(r10);
        return;
    L26:
        if (r2 != PushPayloadType.kPushPayloadUInfo.getValue()) goto L29;
        SO(r10);
        r11 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click");
        r3 = "contact_message";
        goto L14
    L29:
        if (r2 != PushPayloadType.kPushPayloadIndependentGame.getValue()) goto L34;
        JSONObject r4 = r10.w().optJSONObject("game");
        if (r4 == null) goto L127;
        bP(r4.optString("gameid"), true, r10.B());
        return;
    L127:
        return;
    L34:
        if (r2 != PushPayloadType.kPushPayloadGame.getValue()) goto L37;
    L35:
        YO(r10.w(), r2, r10.B());
        return;
    L37:
        if (r2 != PushPayloadType.kPushPayloadGameRank.getValue()) goto L42;
        JSONObject r13 = r10.w().optJSONObject("game");
        if (r13 == null) goto L130;
        eP(r13.optString("gameid"));
        return;
    L130:
        return;
    L42:
        if (r2 != PushPayloadType.kPushPayloadMain.getValue()) goto L45;
        fP();
        return;
    L45:
        if (r2 != PushPayloadType.kPushPayloadSingleGame.getValue()) goto L50;
        JSONObject r5 = r10.w().optJSONObject("game");
        if (r5 == null) goto L133;
        String r6 = r5.optString("gameid");
        oP(r6, r10.B());
        r12 = com.yy.yylite.commonbase.hiido.a.o().d("20025737").p("gid", r6).p("function_id", "msg_click").p("page_id", "middle_page");
        goto L15
    L133:
        return;
    L50:
        if (r2 != PushPayloadType.kPushPayloadSScreenGame.getValue()) goto L55;
        JSONObject r7 = r10.w().optJSONObject("game");
        if (r7 == null) goto L134;
        mP(r7.optString("gameid"), r10.B());
        return;
    L134:
        return;
    L55:
        if (r2 != PushPayloadType.kPushPayloadImMain.getValue()) goto L58;
        nP();
        return;
    L58:
        if (r2 != PushPayloadType.kPushPayloadContactsQuizRegisterNotify.getValue()) goto L65;
        JSONObject r14 = r10.w().optJSONObject("RegisterNotify");
        if (r14 == null) goto L137;
        JSONObject r15 = r14.optJSONObject("message_record");
        if (r15 == null) goto L138;
        hP(r15.optLong("contact_hago_uid"));
        return;
    L138:
        return;
    L137:
        return;
    L65:
        if (r2 != PushPayloadType.kPushPayloadContactsQuizOfficialWelcome.getValue()) goto L68;
        sP();
        return;
    L68:
        if (r2 != PushPayloadType.kPushPayloadVoiceChatInvite.getValue()) goto L71;
        VO(r10);
        return;
    L71:
        if (r2 != PushPayloadType.kPushPayloadVoiceChat.getValue()) goto L74;
        qP();
        return;
    L74:
        if (r2 != PushPayloadType.kPushPayloadChannel.getValue()) goto L77;
        WO(r10);
        return;
    L77:
        if (r2 != PushPayloadType.kPushPayloadPopUp.getValue()) goto L80;
        RO(r10);
        return;
    L80:
        if (r2 != PushPayloadType.kPushPayloadJump.getValue()) goto L85;
        JSONObject r16 = r10.w().optJSONObject("jump");
        if (r16 == null) goto L145;
        gP(r16.optString("first_uri"), r16.optString("second_uri"));
        return;
    L145:
        return;
    L85:
        if (r2 == PushPayloadType.kPushPayloadGamePublic.getValue()) goto L35;
        if (r2 != PushPayloadType.kPushPayloadBBS.getValue()) goto L91;
        MO(r10);
        return;
    L91:
        if (r2 != PushPayloadType.kPushPayloadOfficialAccount.getValue()) goto L94;
        PO(r10);
        return;
    L94:
        if (r2 != PushPayloadType.kPushPayloadPKOverdue.getValue()) goto L99;
        JSONObject r17 = r10.w().optJSONObject("pk");
        if (r17 == null) goto L149;
        iP(r17.optString("gameid"), r17.optLong("from_uid"));
        return;
    L149:
        return;
    L99:
        if (r2 != PushPayloadType.kPushPayloadFans.getValue()) goto L103;
        String r18 = "hago://fans/list";
    L101:
        ZO(r18);
        return;
    L103:
        if (r2 != PushPayloadType.kPushPayloadBifollow.getValue()) goto L106;
        r18 = "hago://friend/list";
        goto L101
    L106:
        if (r2 != PushPayloadType.PushPayloadCertificationInvite.getValue()) goto L111;
        JSONObject r19 = r10.w().optJSONObject("certification");
        if (r19 == null) goto L152;
        rP(t1.a(r19.optString("jump_url"), "uid", com.yy.appbase.account.b.n() + ""), false);
        return;
    L152:
        return;
    L111:
        if (r2 != PushPayloadType.kPushPayloadFirstRadioRoom.getValue()) goto L114;
        ServiceManagerProxy.b(new com.yy.hiyo.app.push.l());
        return;
    L114:
        if (r2 != PushPayloadType.kPushPayloadDiscoverPeople.getValue()) goto L117;
        getServiceManager().d(com.yy.hiyo.newhome.v5.d.class, new com.yy.hiyo.app.push.m());
        return;
    L117:
        if (r2 != PushPayloadType.kPushPayloadAutoGuestLogin.getValue()) goto L120;
        NO(r10);
        return;
    L120:
        if (r2 != PushPayloadType.kPushPayloadGroupNotify.getValue()) goto L157;
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.OPEN_CHANNEL_NOTICE_PAGE_NEW);
        return;
    }

    private void VO(PushNotificationData r11) {
        JSONObject r0 = r11.w().optJSONObject("family");
        String r1 = "";
        if (r0 == null) goto L5;
        String r2 = r0.optString("inviteUrl", " ");
    L7:
        if (p1.G(r2) == false) goto L9;
        getServiceManager().d(h0.class, new C1042t(this, r2));
        return;
    L9:
        JSONObject r3 = r11.w().optJSONObject("vchat");
        if (r3 != null) goto L12;
        return;
    L12:
        if (r3.has("roomid") == true) goto L14;
        return;
    L14:
        if (r3.has("goback") == false) goto L16;
        String r4 = r3.optString("goback");
        com.yy.base.logger.m.l("PushJumpController", "goback: " + r4, new Object[0]);
    L17:
        String r5 = r3.optString("roomid");
        EnterParam.b r6 = EnterParam.of(r5).Z(14).a0(new EntryInfo(FirstEntType.PUSH, String.valueOf(r11.B().getValue()), null)).e0(true);
        if (r3.has("room_token") == false) goto L20;
        r1 = r3.optString("room_token");
    L20:
        getServiceManager().d(com.yy.hiyo.channel.base.t.class, new u(this, r6.q0(r1).o0("goback", r4).n0(String.valueOf(r11.B().getValue())).V()));
        if (r3.has("from_uid") == false) goto L27;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "chat_invite_click").p("act_uid", String.valueOf(r3.optLong("from_uid"))).p("room_id", r5));
        return;
    L27:
        return;
    L16:
        r4 = "";
        goto L17
    L5:
        r2 = "";
        goto L7
    }

    private void WO(PushNotificationData r10) {
        JSONObject r0 = r10.w().optJSONObject("channel");
        if (r0 == null) goto L16;
        String r1 = r0.optString("cid");
        String r4 = "";
        if (r0.has("goback") == false) goto L7;
        String r3 = r0.optString("goback");
        com.yy.base.logger.m.l("PushJumpController", "goback: " + r3, new Object[0]);
    L8:
        EnterParam.b r2 = EnterParam.of(r1);
        r2.Z(14);
        r2.a0(new EntryInfo(FirstEntType.PUSH, String.valueOf(r10.B().getValue()), null));
        r2.m0("");
        if (r0.has("token") == false) goto L11;
        r4 = r0.optString("token");
    L11:
        r2.q0(r4);
        r2.o0("goback", r3);
        r2.n0(String.valueOf(r10.B().getValue()));
        EnterParam r5 = r2.V();
        if (r10.B() != PushSourceType.kPushSourceChannelDIYPush) goto L14;
        r5.setExtra("needPushReport", Boolean.TRUE);
        r5.setExtra("pushId", String.valueOf(r10.z()));
        r5.setExtra("pushState", "1");
    L14:
        Message r11 = Message.obtain();
        r11.what = com.yy.appbase.a.d.f;
        r11.obj = r2.V();
        sendMessage(r11);
        return;
    L7:
        r3 = "";
        goto L8
    }

    private void XO(PushNotificationData r4) {
        JSONObject r5 = r4.w().optJSONObject("webjump");
        if (r5 == null) goto L6;
        rP(r5.optString(RemoteMessageConst.Notification.URL), r5.optBoolean("yyjs", false));
        return;
    }

    private void YO(final JSONObject r2, final int r3, final PushSourceType r4) {
        if (SplashManager.INSTANCE.isSplashViewShowIng() == true) goto L5;
        CP(r2, r3, r4);
        return;
    L5:
        if (this.b != null) goto L9;
        this.b = new com.yy.hiyo.app.push.q(this, r2, r3, r4);
        z.i().p(a0.w, this.b);
        return;
    }

    private void ZO(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        getServiceManager().d(i0.class, new g(this, r4));
    }

    private void aP(String r2, PushSourceType r3) {
        bP(r2, false, r3);
    }

    private void bP(String r4, boolean r5, PushSourceType r6) {
        Message r0 = Message.obtain();
        r0.obj = r4;
        Bundle r7 = new Bundle();
        r7.putBoolean("scrollTo", true);
        r7.putBoolean("jumpHome", r5);
        r7.putString("first_ent_type", "3");
        r7.putString("comment_field", r6.toString());
        r0.setData(r7);
        com.yy.hiyo.gamelist.base.service.a r8 = (com.yy.hiyo.gamelist.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.a.class);
        if (r8 == null) goto L6;
        r8.vL(r0);
        return;
    }

    private void cP(String r12, boolean r13, int r14, long r15, PushSourceType r17) {
        getServiceManager().d(com.yy.hiyo.game.service.i.class, new f(this, r12, r13, r14, r15, r17));
    }

    private void dP(JSONObject r9, PushSourceType r10) {
        if (r9.has("game") == false) goto L19;
        JSONObject r11 = r9.optJSONObject("game");
        String r2 = r11.optString("gameid");
        long r0 = 0;
        if (r11.has("target_sex") == false) goto L7;
        int r4 = r11.optInt("target_sex");
    L9:
        if (r11.has("act_uid") == false) goto L11;
        r0 = r11.optLong("act_uid");
    L11:
        long r6 = r0;
        boolean r3 = true;
        if (r11.has("ai") == true) goto L14;
    L16:
        r3 = false;
    L17:
        cP(r2, r3, r4, r6, r10);
        return;
    L14:
        if (r11.optInt("ai") != 1) goto L16;
    L7:
        r4 = 0;
        goto L9
    }

    private void eP(String r4) {
        getServiceManager().d(h0.class, new e(this, r4));
    }

    private void fP() {
        getServiceManager().d(com.yy.hiyo.newhome.v5.d.class, new com.yy.hiyo.app.push.n());
    }

    private void gP(String r4, String r5) {
        getServiceManager().d(i0.class, new b(this, r4, r5));
    }

    private void hP(long r2) {
        com.yy.base.taskexecutor.u.W(new m(this, r2));
    }

    private void iP(String r4, long r5) {
        hP(r5);
        getServiceManager().d(g0.class, new a(this, r5, r4));
    }

    private void jP(String r10, String r11, String r12, PushSourceType r13) {
        if (p1.E(r10) == false) goto L5;
        return;
    L5:
        getServiceManager().d(com.yy.hiyo.game.service.i.class, new l(this, r10, r11, r12, r13));
    }

    private void kP(boolean r4, int r5, String r6) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.OPEN_WINDOW_BBS_NOTICE_LIST;
        Bundle r1 = new Bundle();
        r0.setData(r1);
        r1.putBoolean("needBackToSquare", r4);
        r1.putInt("needBackToChannelPost", r5);
        r1.putString("needBackToChannelid", r6);
        com.yy.framework.core.v.r().v(r0);
    }

    private void lP(String r4, String r5, int r6, int r7, boolean r8, int r9, int r10, String r11, int r12) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.b;
        Bundle r1 = new Bundle();
        if (r12 == 0) goto L5;
        r1.putSerializable("bbs_post_detail_postid", r4);
        r1.putInt("bbs_post_detail_do_action", r12);
    L6:
        r1.putInt("bbs_post_detail_from", 1);
        r1.putInt("bbs_post_detail_type", r7);
        r1.putBoolean("needBackToSquare", r8);
        r1.putInt("needBackToChannelPost", r10);
        r1.putString("needBackToChannelid", r11);
        r1.putInt("pg_source", 24);
        if ((-1) == r9) goto L9;
        r1.putInt("default_tab", r9);
    L9:
        r0.setData(r1);
        sendMessage(r0);
        BbsNoticeDBBean r13 = new BbsNoticeDBBean();
        r13.t0(r4);
        r13.r0(r5);
        r13.G0(r6);
        r13.s0(r7);
        z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.k0, r13));
        return;
    L5:
        r1.putSerializable("bbs_post_detail_postid", r5);
        goto L6
    }

    private void mP(String r4, PushSourceType r5) {
        getServiceManager().d(com.yy.hiyo.game.service.f.class, new c(this, r4, r5));
    }

    private void nP() {
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.app.push.s());
    }

    private void oP(String r4, PushSourceType r5) {
        getServiceManager().d(com.yy.hiyo.game.service.f.class, new d(this, r4, r5));
    }

    private void pP(JSONObject r2, long r3) {
        GameMessageModel r4 = com.yy.hiyo.im.p.a(r2, 0);
        this.a = r4;
        r4.setFromUserId(r3);
        if (this.a != null) goto L5;
        return;
    L5:
        getServiceManager().d(com.yy.hiyo.game.service.i.class, new o(this));
    }

    private void qP() {
        sendMessage(com.yy.appbase.a.g.a);
    }

    private void rP(String r3, boolean r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (r3.startsWith("http") == false) goto L8;
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r3;
        r0.webviewFeature = 1;
        r0.useYYJsInterface = r4;
        getServiceManager().d(h0.class, new h(this, r0));
        return;
    L8:
        getServiceManager().d(i0.class, new i(this, r3));
    }

    private void sP() {
        com.yy.base.taskexecutor.u.W(new j(this));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click").p(RemoteMessageConst.MSGTYPE, "official_message").p("location", "6"));
    }

    public static /* synthetic */ void tO(t r0, JSONObject r1, int r2, PushSourceType r3, com.yy.framework.core.y r4) {
        r0.xP(r1, r2, r3, r4);
    }

    private /* synthetic */ void tP() {
        this.mDialogLinkManager.a();
    }

    public static /* synthetic */ void uO(com.yy.hiyo.newhome.v5.d r0) {
        uP(r0);
    }

    private static /* synthetic */ void uP(com.yy.hiyo.newhome.v5.d r2) {
        r2.m5(TabType.LIVE, null);
    }

    public static /* synthetic */ void vO(c0 r0) {
        vP(r0);
    }

    private static /* synthetic */ void vP(c0 r2) {
        r2.d(com.yy.hiyo.newhome.v5.d.class, new com.yy.hiyo.app.push.p());
    }

    public static /* synthetic */ void wO(com.yy.hiyo.newhome.v5.d r0) {
        wP(r0);
    }

    private static /* synthetic */ void wP(com.yy.hiyo.newhome.v5.d r1) {
        r1.mJ(null);
    }

    public static /* synthetic */ void xO() {
        zP();
    }

    private /* synthetic */ void xP(JSONObject r2, int r3, PushSourceType r4, com.yy.framework.core.y r5) {
        if (r5 != null) goto L4;
    L6:
        z.i().t(a0.w, this.b);
        this.b = null;
        return;
    L4:
        if (r5.a != a0.w) goto L6;
        CP(r2, r3, r4);
        goto L6
    }

    public static /* synthetic */ void yO(com.yy.hiyo.newhome.v5.d r0) {
        yP(r0);
    }

    private static /* synthetic */ void yP(com.yy.hiyo.newhome.v5.d r2) {
        r2.m5(TabType.HOT, null);
    }

    public static /* synthetic */ void zO(t r0) {
        r0.tP();
    }

    private static /* synthetic */ void zP() {
        ((com.yy.hiyo.newhome.v5.d) ServiceManager.v().U(com.yy.hiyo.newhome.v5.d.class)).V4(null);
    }

    public void QO(String r9, String r10, boolean r11, boolean r12, boolean r13) {
        com.yy.base.taskexecutor.u.q(new k(this, r9, r10, r11, r12, r13));
    }
}
