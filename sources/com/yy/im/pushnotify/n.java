package com.yy.im.pushnotify;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.data.oas.OfficialAccountsDb;
import com.yy.appbase.data.oas.OfficialAccountsMsgDb;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.notify.NotifyPushToastInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.util.a0;
import com.yy.appbase.util.b0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.k1;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.recommend.ChannelInviteMgr;
import com.yy.hiyo.game.base.BaseGameReqBean;
import com.yy.hiyo.game.base.IMGamePkAcceptNotifyBean;
import com.yy.hiyo.game.base.IMGamePkCancelNotifyBean;
import com.yy.hiyo.game.base.IMGamePkNotifyBean;
import com.yy.hiyo.game.base.IMGameResBean;
import com.yy.hiyo.game.base.IMPKAcceptReqBean;
import com.yy.hiyo.game.base.IMPKAcceptResBean;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.base.teamgame.TeamInviteResCodeHelper;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.im.v;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.im.floatnotice.FloatNoticeView;
import common.ERet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.money.api.comnotify.OutSideMsg;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class n extends com.yy.framework.core.k implements MessageToastView.c, com.yy.appbase.notify.c {
    private q a;
    private final LinkedList<q> b;
    private boolean c;
    private final com.yy.im.a d;
    private final Runnable f;
    private final Runnable g;
    private final Runnable h;
    com.yy.hiyo.game.service.protocol.a i;
    com.yy.hiyo.game.service.protocol.d j;

    class a implements Runnable {
        final /* synthetic */ Message a;
        final /* synthetic */ q b;
        final /* synthetic */ n c;

        /* JADX INFO: renamed from: com.yy.im.pushnotify.n$a$a, reason: collision with other inner class name */
        class RunnableC2629a implements Runnable {
            final /* synthetic */ a a;

            RunnableC2629a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.a;
                n.yO(r0.c, r0.b);
            }
        }

        a(n r1, Message r2, q r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r1 = this.a.obj;
            if ((r1 instanceof com.yy.hiyo.im.session.base.data.b) == false) goto L13;
            com.yy.hiyo.im.session.base.data.b r2 = (com.yy.hiyo.im.session.base.data.b) r1;
            OfficialAccountsDb r3 = r2.b();
            OfficialAccountsMsgDb r4 = r3.d().get(0);
            JSONObject r5 = com.yy.base.utils.json.a.f(r4.g());     // Catch: Exception -> L7
            this.b.e.put("uid", Long.valueOf(r2.a()));     // Catch: Exception -> L7
            this.b.e.put("title", r5.optString("title"));     // Catch: Exception -> L7
            this.b.e.put("avatar", r3.b());     // Catch: Exception -> L7
            this.b.e.put(RemoteMessageConst.Notification.CONTENT, r4.i());     // Catch: Exception -> L7
            this.b.e.put(RemoteMessageConst.Notification.URL, r4.b());     // Catch: Exception -> L7
            this.b.e.put(RemoteMessageConst.DATA, r2);     // Catch: Exception -> L7
            q r0 = this.b;     // Catch: Exception -> L7
            r0.o = r2.c();     // Catch: Exception -> L7
        L9:
            u.W(new RunnableC2629a(this));
            return;
        L7:
            e = move-exception;
            e.printStackTrace();
            goto L9
        }
    }

    class b implements com.yy.appbase.growth.n {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ GameMessageModel b;
        final /* synthetic */ UserInfoKS c;
        final /* synthetic */ com.yy.hiyo.game.service.j d;
        final /* synthetic */ n e;

        b(n r1, GameInfo r2, GameMessageModel r3, UserInfoKS r4, com.yy.hiyo.game.service.j r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.growth.n
        public void onResult(String r4, boolean r5) {
            if (r5 == true) goto L4;
            return;
        L4:
            if (p1.k(r4, this.a.gid) == false) goto L8;
            n.JO(this.e, this.b, this.c, this.d, this.a);
            return;
        }
    }

    class c implements com.yy.hiyo.game.service.callback.l {
        final /* synthetic */ GameMessageModel a;
        final /* synthetic */ GameInfo b;
        final /* synthetic */ n c;

        c(n r1, GameMessageModel r2, GameInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.game.service.callback.l
        public void a(String r4) {
            IndieGamePlayContext r5 = new IndieGamePlayContext.Builder(GameContextDef$JoinFrom.FROM_NOTIFY).roomId(this.a.getRoomId()).payload(this.a.getInfoPayload()).build();
            r5.addExtendValue("first_ent_type", 4);
            Pair r0 = n.KO(this.c);
            r5.addExtendValue("second_ent_type", r0.first);
            r5.addExtendValue("comment_field", r0.second);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("function_id", "4").p("gid", this.a.getGameId()));
            ((com.yy.hiyo.game.service.f) this.c.getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(this.b, r5);
            ((com.yy.hiyo.game.service.j) this.c.getServiceManager().U(com.yy.hiyo.game.service.j.class)).KD(this.a.getPkId());
        }

        @Override // com.yy.hiyo.game.service.callback.l
        public void b(long r1, String r3) {
            TeamInviteResCodeHelper.showToast(r1);
        }
    }

    class d implements Runnable {
        final /* synthetic */ n a;

        d(n r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.q(n.LO(this.a), x0.k(R.string.game_invalid), CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        }
    }

    class e implements com.yy.hiyo.amongus.base.f {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ String d;
        final /* synthetic */ n e;

        e(n r1, String r2, String r3, long r4, String r6) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        @Override // com.yy.hiyo.amongus.base.f
        public void a(boolean r7) {
            if (r7 == false) goto L4;
            n.AO(this.e, this.a, this.b, this.c, this.d);
            return;
        L4:
            com.yy.hiyo.amongus.base.c.c(null);
        }
    }

    class f implements t {
        final /* synthetic */ long a;
        final /* synthetic */ g0 b;
        final /* synthetic */ UserInfoKS c;
        final /* synthetic */ n d;

        f(n r1, long r2, g0 r4, UserInfoKS r5) {
            this.d = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r7) {
            if (r7 != null) goto L4;
            return;
        L4:
            Iterator<UserInfoKS> r8 = r7.iterator();
        L6:
            if (r8.hasNext() == false) goto L14;
            UserInfoKS r0 = r8.next();
            if (r0.uid != this.a) goto L6;
            this.b.tr(r0, this.c);
            return;
        }
    }

    class g extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ n a;

        g(n r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(com.yy.hiyo.game.service.bean.j r1, int r2) {
            super.onGameExited(r1, r2);
            n.EO(this.a);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPreloadGame(com.yy.hiyo.game.service.bean.j r1) {
            super.onPreloadGame(r1);
            n.EO(this.a);
        }
    }

    class h implements com.yy.hiyo.game.service.protocol.d {
        final /* synthetic */ n a;

        h(n r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void e(GameInfo r1, com.yy.hiyo.game.service.bean.i r2, int r3) {
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void f(GameInfo r1, com.yy.hiyo.game.service.bean.i r2) {
            n.EO(this.a);
        }
    }

    class i implements Runnable {
        final /* synthetic */ n a;

        i(n r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (n.zO(this.a) == null) goto L8;
            View r0 = n.zO(this.a).g;
            if ((r0 instanceof com.yy.im.pushnotify.f) == false) goto L9;
            ((com.yy.im.pushnotify.f) r0).Bc(true);
            return;
        L9:
            return;
        }
    }

    class j implements com.yy.im.floatnotice.h {
        final /* synthetic */ n a;

        j(n r1) {
            this.a = r1;
        }

        @Override // com.yy.im.floatnotice.h
        public void onDismiss(@NotNull View r1) {
            n.EO(this.a);
        }
    }

    class k implements t {
        final /* synthetic */ long a;
        final /* synthetic */ g0 b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ SpannableStringBuilder e;
        final /* synthetic */ long f;
        final /* synthetic */ n g;

        k(n r1, long r2, g0 r4, String r5, int r6, SpannableStringBuilder r7, long r8) {
            this.g = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
            this.d = r6;
            this.e = r7;
            this.f = r8;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull List<UserInfoKS> r15) {
            if (r15 != null) goto L4;
            return;
        L4:
            if (r15.size() <= 0) goto L11;
            UserInfoKS r16 = r15.get(0);
            long r0 = this.a;
            if (r0 == 0) goto L8;
            UserInfoKS r1 = this.b.u3(r0);
            this.b.tr(r16, r1);
            r1.setValue("shadowUid", Long.valueOf(r16.uid));
        L8:
            n.FO(this.g, this.c, this.d, this.e, r16.avatar, r16.sex, r16.nick, r16.uid, this.f);
            return;
        }
    }

    class l implements t {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ SpannableStringBuilder c;
        final /* synthetic */ long d;
        final /* synthetic */ n e;

        l(n r1, String r2, int r3, SpannableStringBuilder r4, long r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r23) {
            if (r23 != null) goto L5;
            return;
        L5:
            if (r23.size() > 0) goto L7;
            return;
        L7:
            if (n.zO(this.e) != null) goto L9;
            return;
        L9:
            if (n.zO(this.e).e == null) goto L24;
            UserInfoKS r2 = r23.get(0);
            if ((n.zO(this.e).e.get("pluginMode") instanceof Integer) == true) goto L19;
        L16:
            int r18 = -1;
        L17:
            n r0 = this.e;
            n.GO(r0, this.a, this.b, this.c, r2.avatar, r2.sex, r2.nick, r2.uid, (String) n.zO(r0).e.get("roomId"), (String) n.zO(this.e).e.get("roomToken"), (String) n.zO(this.e).e.get("inviteUrl"), (String) n.zO(this.e).e.get("roomSource"), (String) n.zO(this.e).e.get("pluginId"), r18, this.d, (String) n.zO(this.e).e.get("invitationCode"));
            return;
        L19:
            r18 = Integer.parseInt(n.zO(this.e).e.get("pluginMode").toString());     // Catch: Exception -> L14
        L14:
            e = move-exception;
            e.printStackTrace();
            goto L16
        }
    }

    class m implements t {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ SpannableStringBuilder c;
        final /* synthetic */ long d;
        final /* synthetic */ n e;

        m(n r1, String r2, int r3, SpannableStringBuilder r4, long r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r12) {
            if (r12 != null) goto L4;
            return;
        L4:
            if (r12.size() <= 0) goto L8;
            UserInfoKS r13 = r12.get(0);
            n.FO(this.e, this.a, this.b, this.c, r13.avatar, r13.sex, r13.nick, r13.uid, this.d);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.im.pushnotify.n$n, reason: collision with other inner class name */
    class C2630n implements Function1<Integer, Unit> {
        final /* synthetic */ int a;
        final /* synthetic */ n b;

        C2630n(n r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        public Unit a(Integer r2) {
            n.HO(this.b, this.a);
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1) {
            return a(r1);
        }
    }

    class o implements Function1<Integer, Unit> {
        final /* synthetic */ int a;
        final /* synthetic */ n b;

        o(n r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        public Unit a(Integer r2) {
            n.HO(this.b, this.a);
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1) {
            return a(r1);
        }
    }

    class p implements com.yy.hiyo.im.session.base.interfaces.c {
        final /* synthetic */ Function1 a;
        final /* synthetic */ n b;

        class a implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ p b;

            a(p r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                n.IO(this.b.b, ((Integer) this.a.get(0)).intValue(), this.b.a);
            }
        }

        p(n r1, Function1 r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.im.session.base.interfaces.c
        public void a(List<Long> r2, List<Integer> r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.size() != 0) goto L7;
            return;
        L7:
            if (u.O() == false) goto L9;
            n.IO(this.b, r3.get(0).intValue(), this.a);
            return;
        L9:
            u.W(new a(this, r3));
        }

        @Override // com.yy.hiyo.im.session.base.interfaces.c
        public void b(List<Long> r1, int r2) {
        }
    }

    private static class q {
        public final String a;
        public int b;
        public long c;

        @Nullable
        public GameMessageModel d;

        @Nullable
        public Map<String, Object> e;

        @Nullable
        public Object f;

        @Nullable
        public View g;
        public String h;
        public NotifyPushToastInfo i;
        public int j;
        public long k;
        public int l;
        public int m;
        public long n;
        public String o;
        public long p;
        public long q;
        public boolean r;

        public q() {
            this.k = 3000;
            this.q = 2000;
            this.a = "uuid_" + System.currentTimeMillis();
        }
    }

    private class r implements com.yy.hiyo.game.service.callback.j {
        private final GameMessageModel a;
        final /* synthetic */ n b;

        class a implements Runnable {
            final /* synthetic */ r a;

            a(r r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.q(n.BO(this.a.b), x0.k(R.string.im_invitation_canceled_tips), 0);
            }
        }

        public r(n r1, GameMessageModel r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void a(IMGamePkCancelNotifyBean r1) {
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void b(IMPKAcceptResBean r13) {
            if (r13 != null) goto L4;
            return;
        L4:
            if (this.a != null) goto L7;
            return;
        L7:
            if (r13.getCode() != ERet.kRetErrImPkInviteOutOfDate.getValue()) goto L10;
            com.yy.base.logger.m.l("NotifyPushToastController", "onPkAcceptRes outOfDate", new Object[0]);
            n.EO(this.b);
            u.W(new a(this));
            return;
        L10:
            n.CO(this.b, this.a, r13.getGameId(), r13.isAccept(), r13.getResource().getUrl(), r13.getResource().getRoomid(), null, r13.getCoinGradeType(), 0, r13.getPkId(), r13.isGoldGame(), r13.getResource().getPayload());
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void c(IMGamePkAcceptNotifyBean r1) {
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void d(IMGamePkNotifyBean r1) {
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void e(IMGameResBean r1, boolean r2, Map r3) {
            com.yy.hiyo.game.service.callback.i.h(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void f() {
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void g(BaseGameReqBean r1) {
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void h(IMGameResBean r1) {
        }
    }

    private class s implements com.yy.hiyo.game.service.callback.k {
        private final GameMessageModel a;
        final /* synthetic */ n b;

        public s(n r1, GameMessageModel r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void a(String r14, String r15, boolean r16, int r17) {
            n.CO(this.b, this.a, r14, true, null, null, r15, 0, r17, r15, false, "");
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void b(String r1, long r2) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void c(long r1, String r3) {
        }

        @Override // com.yy.hiyo.game.service.callback.k
        public void d(String r1, String r2, boolean r3, long r4) {
            GameInfo r5 = ((com.yy.hiyo.game.service.i) this.b.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r1);
            if (r5 != null) goto L5;
            return;
        L5:
            TeamInviteResCodeHelper.handleResCode(r4, n.DO(this.b), r5);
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

    public n(com.yy.framework.core.m r3) {
        super(r3);
        this.b = new LinkedList();
        this.f = new i(this);
        this.g = new com.yy.im.pushnotify.l(this);
        this.h = new com.yy.im.pushnotify.m(this);
        this.i = new g(this);
        this.j = new h(this);
        registerMessage(com.yy.framework.core.d.NOTIFY_CANCEL_PK);
        registerMessage(com.yy.framework.core.d.MSG_HIDE_NOTIFY_TOAST);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.i);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).sx(this.j);
        this.d = new com.yy.im.a();
    }

    static /* synthetic */ void AO(n r0, String r1, String r2, long r3, String r5) {
        r0.TO(r1, r2, r3, r5);
    }

    private void AP() {
        Vibrator r0 = q1.p(this.mContext);     // Catch: Exception -> L9
        if (r0 != null) goto L5;
    L12:
        return;
    L5:
        if (Build.VERSION.SDK_INT < 26) goto L7;
        b0.a(r0, a0.a(CrashConfig.DEFAULT_MAX_NO_OF_LINES, -1));     // Catch: Exception -> L9
        goto L12
    L7:
        r0.vibrate(CrashConfig.DEFAULT_MAX_NO_OF_LINES);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        com.yy.base.logger.m.e("NotifyPushToastController", e);
    }

    static /* synthetic */ Context BO(n r0) {
        return r0.mContext;
    }

    private void BP(com.yy.appbase.floatnotice.a r6) {
        q r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        View r1 = r0.g;
        if ((r1 instanceof FloatNoticeView) == true) goto L8;
        return;
    L8:
        if (PO(r6.i(), false) == false) goto L12;
        com.yy.base.logger.m.l("NotifyPushToastController", "updateFloatNotice in black window", new Object[0]);
        return;
    L12:
        if (PO(r6.t(), true) == true) goto L15;
        com.yy.base.logger.m.l("NotifyPushToastController", "updateFloatNotice no in white window", new Object[0]);
        return;
    L15:
        ((FloatNoticeView) r1).Yc(r6);
    }

    static /* synthetic */ void CO(n r0, GameMessageModel r1, String r2, boolean r3, String r4, String r5, String r6, int r7, int r8, String r9, boolean r10, String r11) {
        r0.oP(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    static /* synthetic */ Context DO(n r0) {
        return r0.mContext;
    }

    static /* synthetic */ void EO(n r0) {
        r0.fP();
    }

    static /* synthetic */ boolean FO(n r0, String r1, int r2, SpannableStringBuilder r3, String r4, int r5, String r6, long r7, long r9) {
        return r0.ZO(r1, r2, r3, r4, r5, r6, r7, r9);
    }

    static /* synthetic */ boolean GO(n r1, String r2, int r3, SpannableStringBuilder r4, String r5, int r6, String r7, long r8, String r10, String r11, String r12, String r13, String r14, int r15, long r16, String r18) {
        return r1.aP(r2, r3, r4, r5, r6, r7, r8, r10, r11, r12, r13, r14, r15, r16, r18);
    }

    static /* synthetic */ void HO(n r0, int r1) {
        r0.sP(r1);
    }

    static /* synthetic */ void IO(n r0, int r1, Function1 r2) {
        r0.vP(r1, r2);
    }

    static /* synthetic */ void JO(n r0, GameMessageModel r1, UserInfoKS r2, com.yy.hiyo.game.service.j r3, GameInfo r4) {
        r0.xO(r1, r2, r3, r4);
    }

    static /* synthetic */ Pair KO(n r0) {
        return r0.SO();
    }

    static /* synthetic */ Context LO(n r0) {
        return r0.mContext;
    }

    private boolean MO(View r5, String r6, String r7) {
        if (d1.g("key_team_up_recommend_win_show", false) == false) goto L6;
        return false;
    L6:
        if (this.mWindowMgr.f().getName().equals("RoomCreateWindow") == false) goto L9;
        return false;
    L9:
        if (ServiceManagerProxy.d() != null) goto L11;
    L13:
        this.mWindowMgr.a(r5);
        com.yy.appbase.useractionstat.b.i(r6, r7);
        return true;
    L11:
        if (ServiceManagerProxy.d().U(com.yy.hiyo.newhome.v5.b.class) == null) goto L13;
        ((com.yy.hiyo.newhome.v5.b) ServiceManagerProxy.d().U(com.yy.hiyo.newhome.v5.b.class)).Ls();
        goto L13
    }

    private void NO(q r5, Object r6) {
        if ((r6 instanceof NotifyPushToastInfo) == false) goto L8;
        NotifyPushToastInfo r7 = (NotifyPushToastInfo) r6;
        r5.j = r7.getPriority();
        long r0 = r7.minShowTime;
        if (r0 == (-1)) goto L9;
        r5.q = r0;
        return;
    L9:
        return;
    }

    private boolean OO(int r1) {
        if (r1 != 0) goto L4;
        return true;
    L4:
        return false;
    }

    private boolean PO(List<String> r2, boolean r3) {
        if (com.yy.base.utils.r.f(r2) == false) goto L5;
        return r3;
    L5:
        String r4 = getCurrentWindow().getName();
        String r0 = com.yy.appbase.constant.b.b(r4);
        if (r2.contains(r4) == false) goto L8;
    L11:
        return true;
    L8:
        if (r2.contains(r0) == true) goto L11;
        return false;
    }

    private void QO(long r3, Function1<Integer, Unit> r5) {
        ArrayList r0 = new ArrayList(1);
        r0.add(Long.valueOf(r3));
        com.yy.hiyo.im.session.base.data.f r4 = new com.yy.hiyo.im.session.base.data.f(new p(this, r5), r0);
        z.i().l(y.b(com.yy.hiyo.im.q.t, r4));
    }

    @Nullable
    private q RO(@NonNull q r13) {
        com.yy.base.logger.m.l("NotifyPushToastController", "checkTaskQueue start uuid = " + r13.a, new Object[0]);
        int r0 = 0;
    L4:
        if (r0 >= this.b.size()) goto L9;
        if (r13.j > this.b.get(r0).j) goto L10;
        r0 = r0 + 1;
    L10:
        if (r0 != (-1)) goto L12;
        this.b.addLast(r13);
        com.yy.base.logger.m.l("NotifyPushToastController", "插在最后一位", new Object[0]);
    L13:
        com.yy.base.logger.m.l("NotifyPushToastController", "当前队列size = " + this.b.size(), new Object[0]);
        if (this.b.size() <= 1) goto L16;
        com.yy.base.logger.m.l("NotifyPushToastController", "当前等候数量(%s)>maxSize(%s), 移除最早那个", new Object[]{Integer.valueOf(this.b.size()), 1});
        this.b.removeFirst();
    L16:
        q r14 = this.a;
        if (r14 == null) goto L29;
        if (r14.r == false) goto L22;
        return null;
    L22:
        if (r14.p == 0) goto L27;
        long r6 = SystemClock.elapsedRealtime();
        q r15 = this.a;
        long r7 = r6 - r15.p;
        long r10 = r15.q;
        long r8 = r10 - r7;
        if (r8 <= 0) goto L27;
        com.yy.base.logger.m.l("NotifyPushToastController", "最小展示时间不足%s, %s后隐藏", new Object[]{Long.valueOf(r10), Long.valueOf(r8)});
        u.Z(this.g);
        u.X(this.g, r8);
        return null;
    L27:
        gP(false);
    L29:
        return this.b.poll();
    L12:
        com.yy.base.logger.m.l("NotifyPushToastController", "插在index = " + r0, new Object[0]);
        this.b.add(r0, r13);
        goto L13
    L9:
        r0 = -1;
        goto L10
    }

    private Pair<Integer, String> SO() {
        AbstractWindow r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f();
        if (r0 != null) goto L7;
        return new Pair(7, "");
    L7:
        if (p1.k("MessagePage", r0.getName()) == false) goto L11;
        return new Pair(6, "");
    L11:
        if (p1.k("HomePageNew", r0.getName()) == false) goto L23;
        com.yy.hiyo.newhome.v5.d r3 = (com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        if (r3 != null) goto L17;
        com.yy.base.logger.m.d("NotifyPushToastController", "onImInviteAcceptRes service is null ", new Object[0]);
        return new Pair(7, r0.getName());
    L17:
        if (r3.M().getSelectedItem() != null) goto L19;
        com.yy.base.logger.m.d("NotifyPushToastController", "onImInviteAcceptRes getSelectedItem is null ", new Object[0]);
        return new Pair(7, r0.getName());
    L19:
        return new Pair(Integer.valueOf(r3.M().getSelectedItem().getType().ordinal() + 1), "");
    L23:
        return new Pair(7, r0.getName());
    }

    private void TO(String r4, String r5, long r6, String r8) {
        EnterParam r7 = EnterParam.of(r4).q0(r5).Z(6).a0(new EntryInfo(FirstEntType.SUB_WINDOW, "2", "6")).y0(r6).f0(true).o0("invitationCode", r8).V();
        q r9 = this.a;
        if (r9 == null) goto L9;
        Map<String, Object> r10 = r9.e;
        if (r10 == null) goto L9;
        Object r11 = r10.get("push_source");
        if ((r11 instanceof String) == false) goto L9;
        r7.preSource = (String) r11;
    L9:
        ((com.yy.hiyo.channel.base.t) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.t.class)).zd(r7);
    }

    private String VO(NotifyPushToastInfo r3) {
        if (r3 != null) goto L4;
        return "";
    L4:
        return String.valueOf(r3.getExt("pushId", 0L));
    }

    private void WO(String r5) {
        q r0 = this.a;
        if (r0 == null) goto L10;
        View r1 = r0.g;
        if ((r1 instanceof FloatNoticeView) == false) goto L10;
        if (((FloatNoticeView) r1).Fc(r5) == false) goto L10;
        fP();
        return;
    L10:
        int r2 = -1;
        int r3 = 0;
    L12:
        if (r3 >= this.b.size()) goto L19;
        Object r4 = this.b.get(r3).f;
        if ((r4 instanceof com.yy.appbase.floatnotice.a) == false) goto L18;
        if (p1.k(((com.yy.appbase.floatnotice.a) r4).q(), r5) == false) goto L18;
        r2 = r3;
    L18:
        r3 = r3 + 1;
    L19:
        if (r2 >= 0) goto L21;
        return;
    L21:
        if (r2 >= this.b.size()) goto L29;
        this.b.remove(r2);
        return;
    }

    private void XO(@NonNull q r7) {
        this.a = r7;
        r7.p = SystemClock.elapsedRealtime();
        Object r0 = r7.f;
        boolean r2 = false;
        if (this.c == false) goto L6;
        com.yy.base.logger.m.l("NotifyPushToastController", "disable show toastView", new Object[0]);
    L27:
        if (r2 == true) goto L29;
        this.a = null;
        zP();
        return;
    L29:
        uP();
        return;
    L6:
        if ((r0 instanceof com.yy.appbase.notify.b) == false) goto L9;
        com.yy.appbase.notify.b r1 = (com.yy.appbase.notify.b) r0;
        r2 = cP(r7.a, r1, r7.k);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "guide_goto_channel_show").p("remind_type", Integer.toString(2)).p("gid", r1.c()));
        goto L27
    L9:
        if ((r0 instanceof NotifyPushToastInfo) == false) goto L21;
        NotifyPushToastInfo r3 = (NotifyPushToastInfo) r0;
        long r4 = r7.k;
        if (this.b.size() <= 0) goto L17;
        r4 = r3.minShowTime;
        if (r4 > 0) goto L19;
        r4 = r7.q;
    L19:
        r2 = dP(r7.a, r3, r4);
        goto L27
    L17:
        if (r3.getDuration() <= 0) goto L19;
        r4 = r3.getDuration();
        goto L19
    L21:
        if ((r0 instanceof com.yy.appbase.floatnotice.a) == false) goto L24;
        r2 = bP(r7.a, (com.yy.appbase.floatnotice.a) r0);
        goto L27
    L24:
        if ((r0 instanceof OutSideMsg) == false) goto L26;
        r2 = eP(r7.a, (OutSideMsg) r0);
        goto L27
    L26:
        r2 = YO(r7.a, r7.b, r7.k);
        goto L27
    }

    private boolean YO(String r27, int r28, long r29) {
        q r1 = this.a;
        if (r1 != null) goto L5;
        return false;
    L5:
        if (p1.k(r27, r1.a) == true) goto L8;
        return false;
    L8:
        if (getCurrentWindow() != null) goto L12;
        com.yy.base.logger.m.d("NotifyPushToastController", "getCurrentWindow null", new Object[0]);
        return false;
    L12:
        if ("RoomCreateWindow".equals(getCurrentWindow().getName()) == false) goto L16;
        com.yy.base.logger.m.l("NotifyPushToastController", "currentWindow name is roomCreate, not show toast", new Object[0]);
        return false;
    L16:
        if ((getCurrentWindow() instanceof com.yy.framework.core.ui.b0) == true) goto L18;
    L21:
        int r2 = getCurrentWindow().getWindowType();
        com.yy.base.logger.m.l("NotifyPushToastController", "notifyType: %d, 当前Window的类型: %d", new Object[]{Integer.valueOf(r28), Integer.valueOf(r2)});
        if (jP() == false) goto L31;
        GameMessageModel r0 = this.a.d;
        if (r28 != 0) goto L29;
        if (r0 == null) goto L29;
        if (SystemUtils.r(r0.getFromUserId()) == false) goto L29;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "receive_ai_invite").p("scence", "4"));
    L29:
        return false;
    L31:
        if (r2 != 101) goto L33;
    L251:
        com.yy.base.logger.m.l("NotifyPushToastController", "show notify toast block because window not match!!!", new Object[0]);
        return false;
    L33:
        if (r2 == 105) goto L251;
        if (r2 == 109) goto L251;
        if (r2 == 115) goto L251;
        if (r2 == 117) goto L251;
        if (r2 == 119) goto L251;
        if (r2 == 112) goto L251;
        if (r2 == 122) goto L251;
        if (r2 != 103) goto L56;
        if (r28 == 0) goto L50;
    L52:
        if (r28 != 6) goto L54;
        com.yy.im.a r3 = this.d;
        q r4 = this.a;
        r3.b(r4.c, r4.e);
    L54:
        return false;
    L50:
        if (this.a.d == null) goto L52;
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).pA(this.a.d);
        goto L52
    L56:
        if (r28 != 13) goto L62;
        if (r2 == 114) goto L62;
        if (r2 == 100) goto L62;
        return ZO(r27, r28, new SpannableStringBuilder((String) this.a.e.get(RemoteMessageConst.Notification.CONTENT)), (String) this.a.e.get("avatar"), ((Integer) this.a.e.get("sex")).intValue(), (String) this.a.e.get("title"), ((Long) this.a.e.get("uid")).longValue(), r29);
    L62:
        String r5 = "";
        long r20 = 0;
        if (r28 != 16) goto L86;
        Map<String, Object> r6 = this.a.e;
        if (r6 != null) goto L69;
        return false;
    L69:
        if ((r6.get(RemoteMessageConst.Notification.CONTENT) instanceof String) == false) goto L71;
        String r7 = (String) this.a.e.get(RemoteMessageConst.Notification.CONTENT);
    L73:
        if ((this.a.e.get("avatar") instanceof String) == false) goto L75;
        String r8 = (String) this.a.e.get("avatar");
    L77:
        if ((this.a.e.get("title") instanceof String) == false) goto L79;
        String r9 = (String) this.a.e.get("title");
    L81:
        if ((this.a.e.get("uid") instanceof Long) == false) goto L84;
        r20 = ((Long) this.a.e.get("uid")).longValue();
    L84:
        return ZO(r27, r28, new SpannableStringBuilder(r7), r8, 0, r9, r20, r29);
    L79:
        r9 = "";
        goto L81
    L75:
        r8 = "";
        goto L77
    L71:
        r7 = "";
        goto L73
    L86:
        if (r28 != 17) goto L90;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "push_show").p("push_source", "20210325"));
        return ZO(r27, r28, null, "", 0, "", 0, r29);
    L90:
        if (r28 == 14) goto L250;
        if (r28 == 15) goto L250;
        if (r28 != 2) goto L102;
        if (r2 != 102) goto L99;
        return false;
    L99:
        long r10 = this.a.c;
        SpannableStringBuilder r11 = new SpannableStringBuilder("");
    L100:
        long r12 = r10;
    L208:
        g0 r13 = (g0) getServiceManager().U(g0.class);
        if (r13 != null) goto L211;
        return false;
    L211:
        if (r28 == 0) goto L213;
        long r14 = r12;
        if (r28 == 6) goto L240;
        if (r28 == 9) goto L240;
        if (r28 != 11) goto L238;
        GameInfo r15 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.a.h);
        if (r15 == null) goto L237;
        com.yy.base.logger.m.l("NotifyPushToastController", "TYPE_DEEPLINK_GAME_MSG gameInfo showMessageToastView", new Object[0]);
        return ZO(r27, r28, r11, r15.getIconUrl(), 0, r15.getGname(), 0, r29);
    L237:
        com.yy.base.logger.m.l("NotifyPushToastController", "TYPE_DEEPLINK_GAME_MSG gameInfo null", new Object[0]);
    L247:
        u.Y(this.f);
        u.X(this.f, r29);
        return true;
    L238:
        t r16 = new m(this, r27, r28, r11, r29);
    L246:
        r13.EB(r14, r16);
    L240:
        if (com.yy.appbase.constant.b.c(getCurrentWindow().getName()) == true) goto L242;
    L245:
        r16 = new l(this, r27, r28, r11, r29);
        goto L246
    L242:
        if (((com.yy.hiyo.newhome.v5.d) getServiceManager().U(com.yy.hiyo.newhome.v5.d.class)).M().getCurrentNaviType() != HomeNaviType.DISCOVER) goto L245;
        return false;
    L213:
        if (r2 != 114) goto L216;
        return false;
    L216:
        if (TextUtils.isEmpty(this.a.d.getFromUserAvatar()) == false) goto L218;
    L221:
        r13.EB(r12, new k(this, r20, r13, r27, r28, r11, r29));
        if (com.yy.appbase.constant.b.c(getCurrentWindow().getName()) == false) goto L247;
        if (SystemUtils.r(this.a.d.getFromUserId()) == false) goto L247;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "receive_ai_invite").p("scence", "1"));
        goto L247
    L218:
        if (TextUtils.isEmpty(this.a.d.getFromUserName()) == true) goto L221;
        return ZO(r27, r28, r11, this.a.d.getFromUserAvatar(), this.a.d.getFromUserSex(), this.a.d.getFromUserName(), this.a.d.getFromUserId(), r29);
    L102:
        if (r28 != 5) goto L113;
        if (r2 != 102) goto L105;
        return false;
    L105:
        q r17 = this.a;
        long r18 = r17.c;
        Map<String, Object> r19 = r17.e;
        if (r19 == null) goto L110;
        Object r21 = r19.get("quiz_content");
        if ((r21 instanceof String) == false) goto L110;
        r5 = (String) r21;
    L110:
        SpannableStringBuilder r22 = new SpannableStringBuilder(r5);
    L111:
        r11 = r22;
        r12 = r18;
        goto L208
    L113:
        if (r28 != 6) goto L122;
        if (r2 != 102) goto L116;
    L119:
        com.yy.im.a r23 = this.d;
        q r24 = this.a;
        r23.b(r24.c, r24.e);
        return false;
    L116:
        if (r2 == 114) goto L119;
        r10 = this.a.c;
        r11 = new SpannableStringBuilder(x0.k(R.string.tips_channel_invite_toast));
        goto L100
    L122:
        if (r28 != 10) goto L135;
        Map<String, Object> r25 = this.a.e;
        if (r25 == null) goto L133;
        Object r26 = r25.get("channel_toast_msg");
        if ((r26 instanceof com.yy.hiyo.channel.base.bean.u) == false) goto L131;
        com.yy.hiyo.channel.base.bean.u r30 = (com.yy.hiyo.channel.base.bean.u) r26;
        BaseImMsg r31 = r30.b;
        if (r31 != null) goto L130;
        return false;
    L130:
        r18 = r31.getFrom();
        r22 = new SpannableStringBuilder(r30.c);
        goto L111
    L131:
        return false;
    L133:
        r12 = 0;
    L134:
        r11 = null;
        goto L208
    L135:
        if (r28 != 9) goto L150;
        if (r2 != 102) goto L138;
        return false;
    L138:
        if (r2 == 114) goto L255;
        q r32 = this.a;
        r18 = r32.c;
        Map<String, Object> r33 = r32.e;
        if (r33 == null) goto L146;
        Object r34 = r33.get(RemoteMessageConst.Notification.CONTENT);
        String r35 = x0.k(R.string.tips_channel_invite_toast);
        if ((r34 instanceof String) == false) goto L145;
        r35 = (String) r34;
    L145:
        r22 = new SpannableStringBuilder(r35);
        goto L111
    L146:
        r12 = r18;
        goto L134
    L255:
        return false;
    L150:
        if (r28 == 11) goto L152;
        if (r2 != 102) goto L159;
        return false;
    L159:
        if (r2 != 107) goto L161;
        return false;
    L161:
        GameMessageModel r36 = this.a.d;
        if (r36 != null) goto L165;
        return false;
    L165:
        if (r2 == 106) goto L167;
    L179:
        long r37 = this.a.d.getFromUserId();
        long r38 = this.a.d.getShadowUid();
        if (r38 == 0) goto L182;
        int r39 = 2;
        r37 = r38;
        r38 = r37;
    L183:
        Object[] r40 = new Object[r39];
        r40[0] = Long.valueOf(r37);
        r40[1] = Long.valueOf(r38);
        com.yy.base.logger.m.l("NotifyPushToastController", "浮层展示时候对方的影子uid:%d, 来源uid: %d", r40);
        com.yy.hiyo.im.r r41 = (com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class);
        if (r41 != null) goto L187;
        return false;
    L187:
        if (r2 != 106) goto L189;
    L196:
        com.yy.hiyo.game.service.i r42 = (com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class);
        if (r42 != null) goto L199;
        return false;
    L199:
        String r43 = this.a.d.getGameId();
        GameInfo r44 = r42.getGameInfoByGid(r43);
        if (TextUtils.isEmpty(r43) == false) goto L204;
        com.yy.base.logger.m.l("PushNotify", "gameId为空", new Object[0]);
    L204:
        if (r44 != null) goto L207;
        com.yy.base.logger.m.l("PushNotify", "获取到的gameInfo为空", new Object[0]);
        return false;
    L207:
        r11 = k1.a(new k1.b[]{new k1.c(x0.k(R.string.im_push_game_accept_content), -16055035), new k1.c(r44.getGname(), -46483)});
        r12 = r37;
        r20 = r38;
        goto L208
    L189:
        if (r37 != r41.Sh()) goto L196;
        if (r37 == 0) goto L196;
        if (r2 != 100) goto L196;
        com.yy.base.logger.m.l("NotifyPushToastController", "current window im", new Object[0]);
        return false;
    L182:
        r39 = 2;
        goto L183
    L167:
        if (r36.getInviteType() != 1) goto L169;
        return false;
    L169:
        if (this.a.d.getInviteType() != 0) goto L172;
        return false;
    L172:
        if (p1.E(this.a.d.getPkId()) == true) goto L179;
        if (this.a.d.getPkId().equals(((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).h3()) == false) goto L179;
        return false;
    L152:
        if (p1.E(this.a.h) == false) goto L155;
        com.yy.base.logger.m.l("NotifyPushToastController", "mDeepLinkGameId null!!!", new Object[0]);
        return false;
    L155:
        r11 = new SpannableStringBuilder(x0.k(R.string.tips_game_download_finish));
        r12 = 0;
    L250:
        return ZO(r27, r28, new SpannableStringBuilder((String) this.a.e.get(RemoteMessageConst.Notification.CONTENT)), (String) this.a.e.get("avatar"), 0, (String) this.a.e.get("title"), com.yy.appbase.account.b.n(), r29);
    L18:
        if (((com.yy.framework.core.ui.b0) getCurrentWindow()).isHidePushToast() == false) goto L21;
        com.yy.base.logger.m.l("NotifyPushToastController", "currentWindow need hide", new Object[0]);
        return false;
    }

    private boolean ZO(String r14, int r15, SpannableStringBuilder r16, String r17, int r18, String r19, long r20, long r22) {
        q r1 = this.a;
        if (r1 != null) goto L5;
    L63:
        return false;
    L5:
        if (p1.k(r14, r1.a) == false) goto L63;
        q r2 = this.a;
        r2.n = r20;
        r2.l = r18;
        com.yy.im.model.f r3 = null;
        Map<String, Object> r4 = r2.e;
        if (r4 == null) goto L12;
        Object r5 = r4.get("jump_bbs_detail");
        if ((r5 instanceof com.yy.im.model.f) == false) goto L12;
        r3 = (com.yy.im.model.f) r5;
    L12:
        MessageToastView r12 = new MessageToastView(this.mContext, this, this.a.d);
        this.a.g = r12;
        if (r3 == null) goto L15;
        r12.setJumpBBSDetailsData(r3);
    L15:
        r12.setOnNotifyPushClickListener(this);
        if (r15 != 2) goto L19;
        UserInfoKS r6 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        r12.od(r15, r19, r6.avatar, r17, r6.sex, r18);
    L48:
        if (r16 == null) goto L50;
        String r7 = r16.toString();
    L52:
        if (MO(r12, "", r7) == true) goto L54;
        return false;
    L54:
        com.yy.framework.core.ui.t.j(getEnvironment().getActivity(), r12);
        if (r20 != 0) goto L57;
    L60:
        sP(r15);
    L61:
        qP();
        u.Y(this.f);
        u.X(this.f, r22);
        return true;
    L57:
        if (r20 == com.yy.appbase.account.b.n()) goto L60;
        QO(r20, new C2630n(this, r15));
        goto L61
    L50:
        r7 = "";
        goto L52
    L19:
        if (r15 != 6) goto L21;
    L45:
        r12.setExtParam(this.a.e);
    L46:
        r12.kd(r15, r16, r19, r17, r18);
        goto L48
    L21:
        if (r15 == 9) goto L45;
        if (r15 != 10) goto L35;
        Map<String, Object> r8 = this.a.e;
        if (r8 == null) goto L33;
        Object r9 = r8.get("channel_toast_msg");
        if ((r9 instanceof com.yy.hiyo.channel.base.bean.u) == false) goto L33;
        com.yy.hiyo.channel.base.bean.u r10 = (com.yy.hiyo.channel.base.bean.u) r9;
        EnterParam r11 = r10.a;
        if (r11 != null) goto L32;
        return false;
    L32:
        this.a.e.put("roomId", r11.roomId);
        this.a.e.put("roomToken", r10.a.password);
    L33:
        return false;
    L35:
        if (r15 == 13) goto L46;
        if (r15 != 14) goto L40;
    L44:
        r12.kd(r15, r16, r19, r17, r18);
        r12.setExtParam(this.a.e);
        goto L48
    L40:
        if (r15 == 15) goto L44;
        if (r15 != 16) goto L46;
        goto L44
    }

    private boolean aP(String r11, int r12, SpannableStringBuilder r13, String r14, int r15, String r16, long r17, String r19, String r20, String r21, String r22, String r23, int r24, long r25, String r27) {
        q r4 = this.a;
        if (r4 != null) goto L5;
    L28:
        return false;
    L5:
        if (p1.k(r11, r4.a) == false) goto L28;
        q r5 = this.a;
        r5.n = r17;
        r5.l = r15;
        MessageToastView r6 = new MessageToastView(this.mContext, this, this.a.d);
        this.a.g = r6;
        r6.setOnNotifyPushClickListener(this);
        if (r12 != 6) goto L10;
    L11:
        HashMap r7 = new HashMap();
        r7.put("roomId", r19);
        r7.put("roomToken", r20);
        r7.put("inviteUrl", r21);
        r7.put("fromUid", Long.valueOf(r17));
        r7.put("roomSource", r22);
        r7.put("pluginId", r23);
        r7.put("pluginMode", Integer.valueOf(r24));
        r7.put("invitationCode", r27);
        r6.setExtParam(r7);
        r6.kd(r12, r13, r16, r14, r15);
    L13:
        if (r13 == null) goto L15;
        String r8 = r13.toString();
    L17:
        if (MO(r6, "", r8) == true) goto L19;
        return false;
    L19:
        com.yy.framework.core.ui.t.j(getEnvironment().getActivity(), r6);
        if (r17 != 0) goto L22;
    L25:
        sP(r12);
    L26:
        qP();
        u.Y(this.f);
        u.X(this.f, r25);
        return true;
    L22:
        if (r17 == com.yy.appbase.account.b.n()) goto L25;
        QO(r17, new o(this, r12));
        goto L26
    L15:
        r8 = "";
        goto L17
    L10:
        if (r12 != 9) goto L13;
        goto L11
    }

    private boolean bP(String r5, com.yy.appbase.floatnotice.a r6) {
        q r0 = this.a;
        if (r0 != null) goto L5;
    L35:
        return false;
    L5:
        if (p1.k(r5, r0.a) == false) goto L35;
        if (PO(r6.i(), false) == false) goto L12;
        com.yy.base.logger.m.l("NotifyPushToastController", "showFloatNotice in black window", new Object[0]);
        return false;
    L12:
        if (PO(r6.t(), true) == true) goto L15;
        com.yy.base.logger.m.l("NotifyPushToastController", "showFloatNotice no in white window", new Object[0]);
        return false;
    L15:
        FloatNoticeView r7 = new FloatNoticeView(this.mContext);
        this.a.g = r7;
        r7.setCallback(new j(this));
        if (r6.s() == null) goto L25;
        if (r6.s().a() == null) goto L25;
        String r1 = r6.s().a().toString();
        if (r6.k() == null) goto L31;
        if (r6.k().a() == null) goto L31;
        r1 = r1 + r6.k().a();
    L31:
        if (MO(r7, r6.q(), r1) == true) goto L33;
        return false;
    L33:
        r7.setNotice(r6);
        return true;
    L25:
        if (r6.k() != null) goto L27;
    L29:
        r1 = "";
        goto L31
    L27:
        if (r6.k().a() == null) goto L29;
        r1 = r6.k().a().toString();
        goto L31
    }

    private boolean cP(String r9, @NonNull com.yy.appbase.notify.b r10, long r11) {
        q r0 = this.a;
        if (r0 != null) goto L5;
    L20:
        return false;
    L5:
        if (p1.k(r9, r0.a) == false) goto L20;
        MessageToastView r12 = new MessageToastView(this.mContext, this, this.a.d);
        this.a.g = r12;
        r12.kd(12, new SpannableStringBuilder(r10.b()), r10.d(), "", 0);
        r12.setOnNotifyPushClickListener(this);
        StringBuilder r1 = new StringBuilder();
        if (r10.d() != null) goto L10;
        String r2 = "";
    L11:
        r1.append(r2);
        if (r10.b() != null) goto L14;
        String r13 = "";
    L15:
        r1.append(r13);
        if (MO(r12, "", r1.toString()) == true) goto L18;
        return false;
    L18:
        com.yy.framework.core.ui.t.j(getEnvironment().getActivity(), r12);
        u.Y(this.f);
        u.X(this.f, r11);
        return true;
    L14:
        r13 = r10.b();
        goto L15
    L10:
        r2 = r10.d();
        goto L11
    }

    private boolean dP(String r5, @NonNull NotifyPushToastInfo r6, long r7) {
        q r1 = this.a;
        if (r1 != null) goto L5;
    L43:
        return false;
    L5:
        if (p1.k(r5, r1.a) == false) goto L43;
        if (jP() == false) goto L11;
        return false;
    L11:
        if (getServiceManager() == null) goto L18;
        if (getServiceManager().U(com.yy.hiyo.game.service.f.class) == null) goto L18;
        if (((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L18;
        return false;
    L18:
        if (getCurrentWindow() != null) goto L21;
        com.yy.base.logger.m.d("NotifyPushToastController", "getCurrentWindow null", new Object[0]);
        return false;
    L21:
        String r8 = getCurrentWindow().getName();
        if (r6.shield(r8) == false) goto L26;
        com.yy.base.logger.m.l("NotifyPushToastController", "shield window: %s", new Object[]{r8});
        return false;
    L26:
        if ((getCurrentWindow() instanceof com.yy.framework.core.ui.b0) == true) goto L28;
    L31:
        MessageToastView r9 = new MessageToastView(this.mContext, this, this.a.d);
        this.a.g = r9;
        r9.rd(r6);
        r9.qc(r6.getOnPushLayoutListener());
        r9.setOnNotifyPushClickListener(this);
        if (r6.getPushTittle() != null) goto L34;
        String r0 = "";
    L36:
        if (MO(r9, "", r0) == true) goto L38;
        return false;
    L38:
        com.yy.framework.core.ui.t.j(getEnvironment().getActivity(), r9);
        if (r6.getPushType() != 3) goto L41;
        this.a.i = r6;
    L41:
        u.Y(this.f);
        u.X(this.f, r7);
        tP("notify_push_show", r6);
        return true;
    L34:
        r0 = r6.getPushTittle();
        goto L36
    L28:
        if (((com.yy.framework.core.ui.b0) getCurrentWindow()).isHidePushToast() == false) goto L31;
        com.yy.base.logger.m.l("NotifyPushToastController", "currentWindow need hide", new Object[0]);
        return false;
    }

    private boolean eP(String r4, @NonNull OutSideMsg r5) {
        String r0 = getCurrentWindow().getName();
        q r1 = this.a;
        if (r1 != null) goto L5;
    L17:
        return false;
    L5:
        if (p1.k(r4, r1.a) == false) goto L17;
        if (r5.shield_windows.contains(r0) == true) goto L17;
        View r6 = com.yy.im.pushnotify.i.a.a(this.mContext, r5, this, this);
        if (r6 != null) goto L12;
        return false;
    L12:
        this.a.g = r6;
        if (MO(r6, "", "") == true) goto L15;
        return false;
    L15:
        com.yy.framework.core.ui.t.j(getEnvironment().getActivity(), r6);
        u.Y(this.f);
        u.X(this.f, 5000);
        return true;
    }

    private void fP() {
        gP(true);
    }

    private void gP(boolean r3) {
        hP(r3, 1000);
    }

    private void hP(boolean r4, long r5) {
        q r0 = this.a;
        if (r0 == null) goto L11;
        View r1 = r0.g;
        if (r1 == null) goto L8;
        this.mWindowMgr.t(r1);
        this.a.g = null;
    L8:
        if (com.yy.appbase.abtest.newab.a.d.equals(com.yy.appbase.abtest.newab.d.v.getTest()) == false) goto L10;
        this.a.i = null;
    L10:
        this.a = null;
    L11:
        if (r4 == false) goto L14;
        u.X(this.h, r5);
        return;
    }

    private boolean iP(NotifyPushToastInfo r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        return ((Boolean) r3.getExt("isDiyPush", Boolean.FALSE)).booleanValue();
    }

    private boolean jP() {
        Object r0 = sendMessageSync(com.yy.framework.core.d.CHANNEL_NEED_FORBID_TOAST);
        if ((r0 instanceof Boolean) == true) goto L5;
    L8:
        return false;
    L5:
        if (((Boolean) r0).booleanValue() == false) goto L8;
        com.yy.base.logger.m.d("NotifyPushToastController", "channel is playing game,block float bar", new Object[0]);
        return true;
    }

    private /* synthetic */ Unit kP(q r3, Boolean r4) {
        if (r4.booleanValue() == false) goto L6;
        com.yy.base.logger.m.l("NotifyPushToastController", "receive voice room invite msg", new Object[0]);
        wP(r3);
    L6:
        return Unit.a;
    }

    private /* synthetic */ void lP() {
        this.c = false;
    }

    private /* synthetic */ void mP() {
        gP(true);
    }

    private /* synthetic */ void nP() {
        zP();
    }

    private void oP(GameMessageModel r17, String r18, boolean r19, String r20, String r21, String r22, int r23, int r24, String r25, boolean r26, String r27) {
        com.yy.base.logger.m.l("NotifyPushToastController", "onImInviteAcceptRes gameId=%s, isAccept=%b", new Object[]{r18, Boolean.valueOf(r19)});
        if (r17 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class);
        if (r2 != null) goto L8;
        return;
    L8:
        GameInfo r0 = r2.getGameInfoByGid(r18);
        if (r19 == false) goto L52;
        g0 r3 = (g0) getServiceManager().U(g0.class);
        if (r3 != null) goto L13;
        return;
    L13:
        long r5 = r17.getFromUserId();
        long r11 = r17.getShadowUid();
        com.yy.base.logger.m.l("NotifyPushToastController", "onImInviteAcceptRes otherUserInfoUid: " + r5 + ", otherShadowUid: " + r11, new Object[0]);
        UserInfoKS r4 = r3.u3(r5);
        r4.setValue("shadowUid", Long.valueOf(r11));
        UserInfoKS r13 = r3.u3(com.yy.appbase.account.b.n());
        if (r11 == 0) goto L20;
        UserInfoKS r6 = r3.u3(r11);
        if (r6.ver <= 0) goto L18;
        r3.tr(r6, r4);
    L22:
        String r7 = "";
        if (p1.E(r4.nick) == false) goto L30;
        if (r17.getFromUserName() != null) goto L27;
        String r8 = "";
    L28:
        r4.setValue("nick", r8);
        goto L30
    L27:
        r8 = r17.getFromUserName();
    L30:
        if (p1.E(r4.avatar) == false) goto L37;
        if (r17.getFromUserAvatar() == null) goto L35;
        r7 = r17.getFromUserAvatar();
    L35:
        r4.setValue("avatar", r7);
    L37:
        if (getCurrentWindow().getWindowType() != 100) goto L42;
        com.yy.hiyo.im.r r9 = (com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class);
        if (r9 == null) goto L42;
        com.yy.base.logger.m.l("JoinRoom", "浮窗跳转离开Room:" + v.e(com.yy.appbase.account.b.n(), r9.Sh()), new Object[0]);
    L42:
        if (r17.isFromTeamInvite() == false) goto L45;
        com.yy.hiyo.game.service.bean.l r10 = new com.yy.hiyo.game.service.bean.l(GameContextDef$JoinFrom.FROM_NOTIFY);
        r10.setGameInfo(r0);
        r10.x(r24);
        r10.A(r22);
        r10.w(r17.getFromUserId());
        r10.addExtendValue("coins_game_from_invite", Boolean.TRUE);
        r10.addExtendValue("first_ent_type", 4);
        Pair<Integer, String> r12 = SO();
        r10.addExtendValue("second_ent_type", r12.first);
        r10.addExtendValue("comment_field", r12.second);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).jf(r0, r10);
        return;
    L45:
        if (r0.getGameMode() != 7) goto L50;
        com.yy.hiyo.game.service.bean.d r14 = new com.yy.hiyo.game.service.bean.d(GameContextDef$JoinFrom.FROM_NOTIFY);
        if (r0.getExt() == null) goto L49;
        r14.addAllKV(r0.getExt());
    L49:
        r14.w(r25);
        r14.t(r4);
        r14.addExtendValue("first_ent_type", 4);
        Pair<Integer, String> r15 = SO();
        r14.addExtendValue("second_ent_type", r15.first);
        r14.addExtendValue("comment_field", r15.second);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).R6(r0, r14, null);
        return;
    L50:
        com.yy.hiyo.game.service.bean.pkgame.a r16 = new com.yy.hiyo.game.service.bean.pkgame.a(GameContextDef$JoinFrom.FROM_NOTIFY);
        r16.setGameUrl(r20);
        r16.setGameInfo(r0);
        r16.setPlayerSessionId(r21);
        r16.addExtendValue("coin_grade", ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).EF(r23));
        r16.updateUserInfo(r4.uid, r4);
        r16.updateUserInfo(r13.uid, r13);
        r16.addExtendValue("isGoldGame", Boolean.valueOf(r26));
        r16.addExtendValue("game_from", GameContextDef$GameFrom.GAME_ACCEPT_GAME.getId());
        r16.addExtendValue("extend_from_h5", r27);
        r16.addExtendValue("first_ent_type", 4);
        Pair<Integer, String> r28 = SO();
        r16.addExtendValue("second_ent_type", r28.first);
        r16.addExtendValue("comment_field", r28.second);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r0, r16);
        return;
    L18:
        r3.EB(r11, new f(this, r11, r3, r4));
        goto L22
    L20:
        if (r4.ver > 0) goto L22;
        r3.EB(r5, null);
        goto L22
    }

    private void qP() {
        ((com.yy.hiyo.game.service.e) getServiceManager().U(com.yy.hiyo.game.service.e.class)).play("notifyToastVoice");
    }

    private void rP(String r6, NotifyPushToastInfo r7) {
        String r0 = (String) r7.getExt(RemoteMessageConst.FROM, "1");
        String r1 = (String) r7.getExt("fromUid", "");
        String r8 = (String) r7.getExt("push_type", "-1");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r6).p("push_type", r8).p("notification_bar_type", r0).p("other_uid", r1));
    }

    private void sP(int r17) {
        q r2 = this.a;
        if (r2 != null) goto L5;
        return;
    L5:
        GameMessageModel r3 = r2.d;
        String r4 = "";
        if (r3 != null) goto L8;
        String r5 = "";
    L10:
        if (r17 != 0) goto L30;
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "home_game_invite_show").p("gid", r5);
        if (SystemUtils.r(this.a.n) == false) goto L14;
        String r6 = "1";
    L15:
        com.yy.yylite.commonbase.hiido.i.O(r1.p("is_ai", r6));
        GameMessageModel r7 = this.a.d;
        if (r7 == null) goto L18;
        String r8 = String.valueOf(r7.getFrom());
    L19:
        int r9 = this.a.m;
        if (r9 != 0) goto L26;
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "show").p("location", "1").p(RemoteMessageConst.MSGTYPE, "im_pk_game").p("user_type", "2").p("push_uid", String.valueOf(this.a.n));
        GameMessageModel r11 = this.a.d;
        if (r11 == null) goto L24;
    L23:
        int r12 = r11.getSource();
    L25:
        com.yy.yylite.commonbase.hiido.a r13 = r10.p("source", String.valueOf(r12)).p(RemoteMessageConst.FROM, r8);
    L36:
        com.yy.yylite.commonbase.hiido.i.O(r13);
        return;
    L24:
        r12 = -1;
        goto L25
    L26:
        if (r9 != 1) goto L63;
        r10 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "show").p("location", "1").p(RemoteMessageConst.MSGTYPE, "im_pk_game").p("user_type", "1").p("push_uid", String.valueOf(this.a.n));
        r11 = this.a.d;
        if (r11 == null) goto L24;
    L63:
        return;
    L18:
        r8 = "0";
        goto L19
    L14:
        r6 = "2";
        goto L15
    L30:
        if (r17 != 1) goto L38;
        com.yy.yylite.commonbase.hiido.a r14 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "show").p("location", "1").p(RemoteMessageConst.MSGTYPE, "friend").p("location", "1").p("push_uid", String.valueOf(this.a.n));
        GameMessageModel r15 = this.a.d;
        if (r15 == null) goto L34;
    L33:
        int r16 = r15.getSource();
    L35:
        r13 = r14.p("source", String.valueOf(r16));
    L34:
        r16 = -1;
        goto L35
    L38:
        if (r17 != 6) goto L45;
        Map<String, Object> r18 = this.a.e;
        com.yy.yylite.commonbase.hiido.a r19 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "show").p(RemoteMessageConst.MSGTYPE, "chatroom_message").p("location", "1").p("push_uid", String.valueOf(this.a.n));
        if (r18 == null) goto L43;
    L42:
        r4 = String.valueOf(r18.get("source"));
    L43:
        r13 = r19.p("source", r4);
        goto L36
    L45:
        if (r17 != 9) goto L50;
        r18 = this.a.e;
        r19 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "show").p(RemoteMessageConst.MSGTYPE, "channel_message").p("location", "1").p("push_uid", String.valueOf(this.a.n));
        if (r18 != null) goto L42;
    L50:
        if (r17 != 10) goto L59;
        Map<String, Object> r20 = this.a.e;
        int r21 = 0;
        if (r20 == null) goto L56;
        Object r22 = r20.get("channel_toast_from");
        if ((r22 instanceof Integer) == false) goto L56;
        r21 = ((Integer) r22).intValue();
    L56:
        if (r21 != 1) goto L65;
        r13 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channelpg_invite_guide_show");
        goto L36
    L65:
        return;
    L59:
        if (r17 != 11) goto L66;
        r14 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "show").p(RemoteMessageConst.MSGTYPE, "load_success").p("location", "1").p("gid", this.a.h).p("push_uid", String.valueOf(this.a.n));
        r15 = this.a.d;
        if (r15 == null) goto L34;
    L66:
        return;
    L8:
        r5 = r3.getGameId();
        goto L10
    }

    public static /* synthetic */ void tO(n r0) {
        r0.mP();
    }

    private void tP(String r4, NotifyPushToastInfo r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.getPushType() != 1) goto L8;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", r4).p("push_source", r5.getExtraString1());
        String r0 = r5.getExtraString2();
        String r1 = "business_order_no";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r6.p(r1, r0));
    L16:
        if (iP(r5) == false) goto L20;
        com.yy.hiyo.channel.base.hiido.a.a.t("push_show", VO(r5), "2", (String) r5.getExt("cid", ""));
        return;
    L20:
        return;
    L8:
        if (r5.getPushType() != 2) goto L11;
        r6 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", r4).p(RemoteMessageConst.MSGTYPE, r5.getExtraString1());
        r0 = String.valueOf(r5.getSource());
        r1 = "source";
        goto L6
    L11:
        if (r5.getPushType() != 3) goto L13;
    L14:
        rP("channel_notification_bar_show", r5);
        goto L16
    L13:
        if (r5.getPushType() != 4) goto L16;
        goto L14
    }

    public static /* synthetic */ void uO(n r0) {
        r0.nP();
    }

    private void uP() {
        q r0 = this.a;
        if (r0 == null) goto L9;
        long r1 = r0.c;
        long r3 = r0.n;
        if (r3 == 0) goto L7;
        r1 = r3;
    L7:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "show").p("push_source", this.a.o).p("act_uid", String.valueOf(r1)).p("push_position", "3"));
        return;
    }

    public static /* synthetic */ void vO(n r0) {
        r0.lP();
    }

    private void vP(int r4, Function1<Integer, Unit> r5) {
        q r0 = this.a;
        if (r0 == null) goto L14;
        View r1 = r0.g;
        if (r1 != null) goto L7;
        return;
    L7:
        if ((r1 instanceof MessageToastView) == false) goto L16;
        MessageToastView r2 = (MessageToastView) r1;
        if (1 != r4) goto L11;
        r0.m = 1;
        r2.pd();
        int r6 = 1;
    L12:
        r5.invoke(r6);
        return;
    L11:
        r0.m = 0;
        r2.cd();
        r6 = 0;
        goto L12
    L16:
        return;
    }

    public static /* synthetic */ Unit wO(n r0, q r1, Boolean r2) {
        return r0.kP(r1, r2);
    }

    private void wP(q r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        u.Z(this.h);
        q r3 = RO(r2);
        if (r3 == null) goto L8;
        XO(r3);
        return;
    }

    private void xO(GameMessageModel r9, UserInfoKS r10, com.yy.hiyo.game.service.j r11, GameInfo r12) {
        IMPKAcceptReqBean r13 = IMPKAcceptReqBean.newBuilder().pk_id(r9.getPkId()).accept(true).isGoldGame(r9.isGoldGame()).my_sex(r10.sex).my_nick(r10.nick).my_pic_url(r10.avatar).coinGradeType(r9.getCoinGradeType()).gameVersion(r12.getModulerVer()).build();
        if (IMPKAcceptReqBean.checkBean(r13) == true) goto L7;
        yP();
        return;
    L7:
        if (r9.isFromTeamInvite() == false) goto L12;
        if (r11.I0() == null) goto L14;
        r11.I0().y6(r12.getGid(), r9.getGameTemplate(), r9.getTeamId(), true, r9.getFromUserId(), new s(this, r9));
    L14:
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).KD(r9.getPkId());
        return;
    L12:
        if (r11.yn() == null) goto L14;
        r11.yn().mO(r13, new r(this, r9));
        goto L14
    }

    private void xP(Message r9) {
        com.yy.base.logger.m.l("NotifyPushToastController", "showFollowMostActiveRoomNotify", new Object[0]);
        String r1 = getCurrentWindow().getName();
        if (p1.n(r1, "HomePageNew") == true) goto L6;
        com.yy.base.logger.m.l("NotifyPushToastController", "showFollowMostActiveRoomNotify is not HomePageWindow: " + r1, new Object[0]);
        return;
    L6:
        q r0 = new q();
        r0.b = 9;
        r0.e = new HashMap();
        Bundle r10 = (Bundle) r9.obj;
        r0.c = r10.getLong("uid", 0);
        r0.e.put("title", r10.getString("title", ""));
        r0.e.put("avatar", r10.getString("avatar", ""));
        r0.e.put("roomId", r10.getString("roomId", ""));
        r0.e.put(RemoteMessageConst.Notification.CONTENT, r10.getString(RemoteMessageConst.Notification.CONTENT, ""));
        r0.e.put("gid", r10.getString("gid", ""));
        r0.e.put("channel_toast_from", Integer.valueOf(r10.getInt("channel_toast_from", -1)));
        r0.e.put("token", r10.getString("token", ""));
        r0.e.put("channel_enter_from", 155);
        wP(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "emain_active_notify_show").p("gid", r10.getString("gid", "")).p("room_id", r10.getString("roomId", "")).p("token", r10.getString("token", "")));
    }

    static /* synthetic */ void yO(n r0, q r1) {
        r0.wP(r1);
    }

    private void yP() {
        u.W(new d(this));
    }

    static /* synthetic */ q zO(n r0) {
        return r0.a;
    }

    private void zP() {
        q r0 = this.b.poll();
        if (r0 == null) goto L6;
        XO(r0);
        return;
    }

    @Override // com.yy.im.pushnotify.MessageToastView.c
    public void Bi(String r3) {
        ((h0) getServiceManager().U(h0.class)).sw(r3, "");
    }

    @Override // com.yy.im.pushnotify.MessageToastView.c
    public void Bm(GameMessageModel r25) {
        com.yy.base.logger.m.l("NotifyPushToastController", "startGame", new Object[0]);
        q r2 = this.a;
        if (r2 == null) goto L37;
        GameMessageModel r3 = r2.d;
        if (r3 == null) goto L7;
        String r4 = String.valueOf(r3.getFrom());
    L8:
        q r9 = this.a;
        long r10 = r9.n;
        String r13 = "2";
        String r21 = r4;
        if (r10 == 0) goto L20;
        if (r9.m != 0) goto L20;
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click_ok").p(RemoteMessageConst.MSGTYPE, "im_pk_game").p("location", "1").p("user_type", "2").p("push_uid", String.valueOf(this.a.n));
        GameMessageModel r1 = this.a.d;
        if (r1 == null) goto L15;
        int r16 = r1.getSource();
    L16:
        com.yy.yylite.commonbase.hiido.a r5 = r0.p("source", String.valueOf(r16));
    L17:
        com.yy.yylite.commonbase.hiido.i.O(r5.p(RemoteMessageConst.FROM, r21));
    L28:
        GameMessageModel r6 = this.a.d;
        if (r6 != null) goto L31;
        String r7 = "";
    L32:
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "home_game_invite_click").p("gid", r7);
        if (SystemUtils.r(this.a.n) == false) goto L35;
        r13 = "1";
    L35:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("is_ai", r13));
        goto L37
    L31:
        r7 = r6.getGameId();
        goto L32
    L15:
        r16 = -1;
    L20:
        if (r10 == 0) goto L28;
        if (r9.m != 1) goto L28;
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click_ok").p(RemoteMessageConst.MSGTYPE, "im_pk_game").p("location", "1").p("user_type", "1").p("push_uid", String.valueOf(this.a.n));
        GameMessageModel r12 = this.a.d;
        if (r12 == null) goto L26;
        int r17 = r12.getSource();
    L27:
        r5 = r11.p("source", String.valueOf(r17));
        goto L17
    L26:
        r17 = -1;
        goto L27
    L7:
        r4 = "0";
    L37:
        fP();
        if (r25 != null) goto L41;
        return;
    L41:
        if (r25.getGameTimeLimitType() != 1) goto L46;
        Object r14 = com.yy.hiyo.game.service.j.class;
        if (((com.yy.hiyo.game.service.j) getServiceManager().U(r14)).Ei(r25.getPkId()) == true) goto L47;
        ToastUtils.q(this.mContext, x0.k(R.string.im_invitation_canceled_tips), 1);
        return;
    L47:
        com.yy.hiyo.game.service.i r15 = (com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class);
        if (r15 != null) goto L50;
        return;
    L50:
        GameInfo r18 = r15.getGameInfoByGid(r25.getGameId());
        if (r18 != null) goto L54;
        yP();
        return;
    L54:
        g0 r19 = (g0) getServiceManager().U(g0.class);
        if (r19 != null) goto L57;
        return;
    L57:
        UserInfoKS r20 = r19.u3(com.yy.appbase.account.b.n());
        if (r20 != null) goto L60;
    L85:
        yP();
        return;
    L60:
        if (r20.ver <= 0) goto L85;
        IGameService r22 = (IGameService) getServiceManager().U(IGameService.class);
        com.yy.hiyo.game.service.j r23 = (com.yy.hiyo.game.service.j) getServiceManager().U(r14);
        if (r22 != null) goto L65;
        return;
    L65:
        if (r23 != null) goto L67;
        return;
    L67:
        boolean r24 = r22.ry(r18);
        if (r25.getGameTimeLimitType() != 1) goto L79;
        int r26 = getCurrentWindow().getWindowType();
        if (r24 == false) goto L72;
    L77:
        xO(r25, r20, r23, r18);
        return;
    L72:
        if (r26 == 106) goto L77;
        com.yy.base.logger.m.l("NotifyPushToastController", "startGame download gameId=%s", new Object[]{r18.getGid()});
        if (r25.getShadowUid() == 0) goto L83;
        Bundle r27 = new Bundle();
        r27.putString("game_id", r18.gid);
        Message r28 = new Message();
        r28.setData(r27);
        r28.what = com.yy.appbase.growth.l.f0;
        r28.obj = new b(this, r18, r25, r20, r23);
        com.yy.framework.core.v.r().v(r28);
        return;
    L83:
        z.i().l(y.b(com.yy.hiyo.im.q.j, r25));
        r18.downloadInfo.setFrom(GameDownloadInfo.DownloadFrom.im);
        r22.Jk(r18);
        return;
    L79:
        if (r25.getGameTimeLimitType() != 2) goto L89;
        if (r24 == false) goto L82;
        ((com.yy.hiyo.game.service.j) getServiceManager().U(r14)).gl().lz(r25.getRoomId(), new c(this, r25, r18));
        return;
    L82:
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_game_start_download), 1);
        goto L83
    L89:
        return;
    L46:
        r14 = r0;
        goto L47
    }

    @Override // com.yy.im.pushnotify.MessageToastView.c
    public void C8() {
        ((com.yy.hiyo.user.interest.a) ServiceManagerProxy.getService(com.yy.hiyo.user.interest.a.class)).jb(1, null);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "push_click").p("push_source", "20210325"));
    }

    @Override // com.yy.appbase.notify.c
    public void F2() {
    }

    @Override // com.yy.im.pushnotify.MessageToastView.c
    public void NM(int r5) {
        if (this.a != null) goto L5;
        return;
    L5:
        Message r6 = Message.obtain();
        Bundle r0 = new Bundle();
        r0.putLong("target_uid", this.a.c);
        r0.putInt("im_page_source", 8);
        r6.setData(r0);
        r6.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        sendMessageSync(r6);
        fP();
    }

    @Override // com.yy.appbase.notify.c
    public void OD(View r1) {
        u.Y(this.f);
    }

    @Override // com.yy.im.pushnotify.MessageToastView.c
    public void Oc(NotifyPushToastInfo r11, int r12) {
        if (r11 != null) goto L6;
        return;
    L6:
        if (r12 != R.id.tv_im_toast_action) goto L23;
        if (r11.getJumpType() != 2) goto L12;
        Message r13 = Message.obtain();
        Bundle r0 = new Bundle();
        r0.putLong("target_uid", r11.getTargetUid());
        r0.putInt("im_page_source", 8);
        r13.setData(r0);
        r13.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        sendMessageSync(r13);
    L10:
        fP();
        tP("click", r11);
    L52:
        if (iP(r11) == false) goto L55;
        com.yy.hiyo.channel.base.hiido.a.a.t("push_click", VO(r11), "2", (String) r11.getExt("cid", ""));
        return;
    L55:
        return;
    L12:
        if (r11.getJumpType() != 10000) goto L16;
        ((i0) getServiceManager().U(i0.class)).nO(r11.getJumpUri());
        fP();
    L14:
        com.yy.im.module.room.utils.f.a.b("push_message_click", r11.getJumpUri());
        goto L52
    L16:
        if (r11.getJumpType() != 4) goto L20;
        MsgJumpHelper.a();
    L18:
        fP();
        goto L52
    L20:
        if (r11.getJumpType() != 5) goto L52;
    L23:
        if (r12 != R.id.toast_action_container) goto L39;
        if (r11.getJumpType() != 1) goto L52;
        q r14 = this.a;
        if (r14 == null) goto L29;
        r14.i = null;
    L29:
        String r15 = (String) r11.getExt("cid", "");
        if (p1.G(r15) == false) goto L52;
        String r4 = (String) r11.getExt("goback", "");
        com.yy.base.logger.m.l("NotifyPushToastController", "goback: " + r4, new Object[0]);
        EnterParam.b r16 = EnterParam.of(r15).Z(40).o0("goback", r4);
        EntryInfo r1 = (EntryInfo) r11.getExt("entryInfo", null);
        if (r1 == null) goto L35;
        r16.a0(r1);
    L35:
        if (iP(r11) == false) goto L37;
        r16.o0("needPushReport", Boolean.TRUE);
        r16.o0("pushId", VO(r11));
        r16.o0("pushState", "2");
    L37:
        ((com.yy.hiyo.channel.base.t) getServiceManager().U(com.yy.hiyo.channel.base.t.class)).zd(r16.V());
        fP();
        rP("channel_notification_bar_click", r11);
        goto L52
    L39:
        if (r12 != R.id.layout_normal) goto L44;
        if (r11.getJumpType() != 0) goto L52;
        Message r17 = Message.obtain();
        Bundle r2 = new Bundle();
        r2.putLong("target_uid", 10);
        r17.setData(r2);
        r17.what = com.yy.appbase.a.m;
        sendMessage(r17);
        goto L10
    L44:
        if (r12 != R.id.content_layout) goto L52;
        if (r11.getJumpType() != 10000) goto L49;
        ((i0) getServiceManager().U(i0.class)).nO(r11.getJumpUri());
        goto L14
    L49:
        if (r11.getJumpType() != 4) goto L52;
        MsgJumpHelper.a();
        goto L52
    }

    @Override // com.yy.appbase.notify.c
    public void Qd(View r3) {
        u.Y(this.f);
        u.X(this.f, 5000);
    }

    public String UO(com.yy.hiyo.channel.base.service.j r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.R2() == null) goto L16;
        ChannelPluginData r4 = r3.R2().yf();
        if (r4 != null) goto L11;
        return "";
    L11:
        if (r4.getPluginId() != null) goto L14;
        return "";
    L14:
        return r4.getPluginId();
    L16:
        return "";
    }

    @Override // com.yy.im.pushnotify.MessageToastView.c
    public void Xu() {
        q r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        Object r1 = r0.f;
        if ((r1 instanceof com.yy.appbase.notify.b) == false) goto L9;
        com.yy.appbase.notify.b r2 = (com.yy.appbase.notify.b) r1;
        EnterParam r3 = EnterParam.obtain(r2.a(), 39);
        r3.setExtra("key_guide_game_id", r2.c());
        r3.entryInfo = new EntryInfo(FirstEntType.SUB_WINDOW, "2", "8");
        com.yy.framework.core.v.r().d(com.yy.appbase.a.d.U, 2, -1, r3);
        return;
    }

    @Override // com.yy.appbase.notify.c
    public void Y() {
        q r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (OO(r0.b) == false) goto L9;
        AP();
        return;
    }

    @Override // com.yy.im.pushnotify.MessageToastView.c
    public void eF(String r3) {
        ((i0) getServiceManager().U(i0.class)).nO(r3);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r24) {
        super.handleMessage(r24);
        int r2 = r24.what;
        boolean r7 = false;
        if (r2 != com.yy.framework.core.d.NOTIFY_RECEIVE_PK) goto L19;
        GameMessageModel r1 = (GameMessageModel) r24.obj;
        if (r1 != null) goto L7;
        return;
    L7:
        com.yy.base.logger.m.l("NotifyPushToastController", "NOTIFY_RECEIVE_PK gameId=%s", new Object[]{r1.getGameId()});
        g0 r3 = (g0) getServiceManager().U(g0.class);
        if (r3 != null) goto L10;
        return;
    L10:
        UserInfoKS r4 = r3.u3(r1.getToUserId());
        if (r4 != null) goto L13;
        return;
    L13:
        if (r4.ver <= 0) goto L130;
        q r5 = new q();
        r5.k = 10000;
        r5.d = r1;
        r5.b = 0;
        if (SystemUtils.r(r1.getFromUserId()) == false) goto L17;
        r5.j = 1;
    L17:
        String r6 = "2";
    L83:
        r5.o = r6;
    L45:
        wP(r5);
        return;
    L130:
        return;
    L19:
        if (r2 != com.yy.framework.core.d.NOTIFY_CANCEL_PK) goto L31;
        String r8 = (String) r24.obj;
        if (TextUtils.isEmpty(r8) == false) goto L23;
        return;
    L23:
        q r9 = this.a;
        if (r9 == null) goto L131;
        GameMessageModel r10 = r9.d;
        if (r10 != null) goto L28;
        return;
    L28:
        if (r10.getPkId().equals(r8) == false) goto L133;
    L29:
        fP();
        return;
    L133:
        return;
    L131:
        return;
    L31:
        if (r2 != com.yy.framework.core.d.MSG_HIDE_NOTIFY_TOAST) goto L38;
        q r11 = this.a;
        if (r11 != null) goto L35;
        return;
    L35:
        if (r11.d != null) goto L29;
        return;
    L38:
        if (r2 != com.yy.hiyo.im.m.d) goto L42;
        long r12 = ((Long) r24.obj).longValue();
        q r13 = new q();
        r13.c = r12;
        r13.b = 2;
    L40:
        wP(r13);
        return;
    L42:
        if (r2 != com.yy.hiyo.im.m.e) goto L47;
        Bundle r14 = (Bundle) r24.obj;
        r5 = new q();
        r5.c = r14.getLong("uid");
        HashMap r15 = new HashMap();
        r5.e = r15;
        r15.put("quiz_content", r14.getString("text", ""));
        r5.o = r14.getString("push_source", "");
        int r16 = 5;
    L44:
        r5.b = r16;
        goto L45
    L47:
        if (r2 != com.yy.framework.core.d.VOICE_ROOM_INVITE_TOAST) goto L50;
        Bundle r17 = (Bundle) r24.obj;
        String r18 = r17.getString("push_source", "");
        final q r19 = new q();
        r19.c = r17.getLong("fromUid");
        r19.j = 1;
        HashMap r20 = new HashMap();
        r19.e = r20;
        r20.put("pluginId", r17.getString("pluginId", ""));
        r19.e.put("pluginMode", Integer.valueOf(r17.getInt("pluginMode", -1)));
        r19.e.put("roomId", r17.getString("roomId", ""));
        r19.e.put("roomToken", r17.getString("roomPwdToken", ""));
        r19.e.put("source", r17.getString("source", ""));
        r19.e.put("inviteUrl", r17.getString("inviteUrl", ""));
        r19.e.put("fromUid", Long.valueOf(r19.c));
        r19.e.put("roomSource", r17.getString("room_source", ""));
        r19.e.put("push_source", r18);
        r19.e.put("invitationCode", r17.getString("invitationCode", ""));
        r19.b = 6;
        r19.o = r18;
        this.d.a(r19.c, new com.yy.im.pushnotify.j(this, r19));
        return;
    L50:
        if (r2 != com.yy.framework.core.d.CHANNEL_INVITE_TOAST) goto L56;
        Bundle r21 = (Bundle) r24.obj;
        String r22 = r21.getString("push_source", "");
        r13 = new q();
        r13.c = r21.getLong("fromUid");
        HashMap r23 = new HashMap();
        r13.e = r23;
        r23.put("roomId", r21.getString("roomId", ""));
        r13.e.put("roomToken", r21.getString("roomPwdToken", ""));
        r13.e.put("source", r21.getString("source", ""));
        r13.e.put("push_source", r22);
        String r25 = r21.getString(RemoteMessageConst.Notification.CONTENT, "");
        Map<String, Object> r26 = r13.e;
        if (TextUtils.isEmpty(r25) == false) goto L54;
        r25 = x0.k(R.string.tips_channel_invite_toast);
    L54:
        r26.put(RemoteMessageConst.Notification.CONTENT, r25);
        r13.b = 9;
        r13.o = r22;
        goto L40
    L56:
        if (r2 != com.yy.framework.core.d.SHOW_CHANNEL_TOAST_MSG) goto L66;
        if ((r24.obj instanceof com.yy.hiyo.channel.base.bean.u) == false) goto L140;
        r5 = new q();
        HashMap r27 = new HashMap();
        r5.e = r27;
        r5.b = 10;
        r27.put("channel_toast_msg", r24.obj);
        r5.e.put("channel_toast_from", Integer.valueOf(r24.arg1));
        HashMap<String, Object> r28 = ((com.yy.hiyo.channel.base.bean.u) r24.obj).a();
        if (r28 == null) goto L45;
        Iterator<Map.Entry<String, Object>> r29 = r28.entrySet().iterator();
    L63:
        if (r29.hasNext() == false) goto L45;
        Map.Entry<String, Object> r30 = r29.next();
        r5.e.put(r30.getKey(), r30.getValue());
        goto L63
    L140:
        return;
    L66:
        if (r2 != com.yy.framework.core.d.SHOW_DEEPLINK_GAME_TOAST) goto L71;
        com.yy.base.logger.m.l("NotifyPushToastController", "SHOW_DEEPLINK_GAME_TOAST obj:%s", new Object[]{r24.obj});
        if ((r24.obj instanceof String) == false) goto L141;
        r5 = new q();
        r5.h = (String) r24.obj;
        r16 = 11;
        goto L44
    L141:
        return;
    L71:
        if (r2 != com.yy.framework.core.d.OFFICIAL_GAME_TO_CHANNEL) goto L76;
        if ((r24.obj instanceof com.yy.appbase.notify.b) == false) goto L142;
        r5 = new q();
        r5.f = r24.obj;
        goto L45
    L142:
        return;
    L76:
        if (r2 != com.yy.framework.core.d.MSG_BBS_TYPE) goto L85;
        r5 = new q();
        r5.b = 13;
        HashMap r31 = new HashMap();
        r5.e = r31;
        Bundle r32 = (Bundle) r24.obj;
        r31.put("title", r32.getString("title", ""));
        r5.e.put("avatar", r32.getString("avatar", ""));
        r5.e.put(RemoteMessageConst.Notification.CONTENT, r32.getString(RemoteMessageConst.Notification.CONTENT, ""));
        r5.e.put("uid", Long.valueOf(r32.getLong("uid", 0)));
        r5.e.put("sex", Integer.valueOf(r32.getInt("sex", 1)));
        Map<String, Object> r33 = r5.e;
        int r110 = r32.getInt("bbsType");
        String r111 = r32.getString("ppostid");
        String r112 = r32.getString("postid");
        int r113 = r32.getInt("posttype");
        int r114 = r32.getInt("jumpType");
        int r115 = r32.getInt("ppostsource");
        String r210 = r32.getString("channelid");
        if (r32.getInt("notice_type", 0) != 1) goto L80;
        boolean r211 = true;
    L81:
        r33.put("jump_bbs_detail", new com.yy.im.model.f(r110, r111, r112, r113, true, r114, r115, r210, r211, r32.getInt("ptype", 0)));
    L82:
        r6 = r32.getString("push_source", "");
        goto L83
    L80:
        r211 = false;
        goto L81
    L85:
        if (r2 != com.yy.framework.core.d.MSG_DISABLE_SHOW_NOTIFY_TOAST) goto L91;
        if (r24.arg1 > 0) goto L89;
        r7 = true;
    L89:
        this.c = r7;
        u.X(new com.yy.im.pushnotify.k(this), 20000);
        return;
    L91:
        if (r2 != com.yy.framework.core.d.MSG_SHOW_NOTIFY_TOAST) goto L96;
        r32 = r24.getData();
        if (r32 == null) goto L144;
        r5 = new q();
        r5.f = r32.get("base_toast_info_type");
        r5.j = r32.getInt("base_toast_priority", 0);
        goto L82
    L144:
        return;
    L96:
        if (r2 != com.yy.hiyo.im.m.s) goto L101;
        if ((r24.obj instanceof com.yy.appbase.floatnotice.a) == false) goto L145;
        r5 = new q();
        r5.f = r24.obj;
        r5.j = r24.arg1;
        goto L45
    L145:
        return;
    L101:
        if (r2 != com.yy.hiyo.im.m.t) goto L106;
        Object r34 = r24.obj;
        if ((r34 instanceof String) == false) goto L146;
        WO((String) r34);
        return;
    L146:
        return;
    L106:
        if (r2 != com.yy.hiyo.im.m.u) goto L111;
        Object r35 = r24.obj;
        if ((r35 instanceof com.yy.appbase.floatnotice.a) == false) goto L148;
        BP((com.yy.appbase.floatnotice.a) r35);
        return;
    L148:
        return;
    L111:
        if (r2 != com.yy.hiyo.im.m.v) goto L114;
        r5 = new q();
        r5.b = 14;
        HashMap r36 = new HashMap();
        r5.e = r36;
        r32 = (Bundle) r24.obj;
        r36.put("title", r32.getString("title", ""));
        r5.e.put("avatar", r32.getString("avatar", ""));
        r5.e.put(RemoteMessageConst.Notification.CONTENT, r32.getString(RemoteMessageConst.Notification.CONTENT, ""));
        r5.e.put(RemoteMessageConst.Notification.URL, r32.getString(RemoteMessageConst.Notification.URL, ""));
        goto L82
    L114:
        if (r2 != com.yy.hiyo.im.m.w) goto L117;
        r5 = new q();
        r5.b = 15;
        HashMap r37 = new HashMap();
        r5.e = r37;
        Bundle r38 = (Bundle) r24.obj;
        r37.put("title", r38.getString("title", ""));
        r5.e.put("avatar", r38.getString("avatar", ""));
        r5.e.put(RemoteMessageConst.Notification.CONTENT, r38.getString(RemoteMessageConst.Notification.CONTENT, ""));
        r5.e.put(RemoteMessageConst.Notification.URL, r38.getString(RemoteMessageConst.Notification.URL, ""));
        r6 = r38.getString("push_source");
        goto L83
    L117:
        if (r2 != com.yy.hiyo.im.m.x) goto L120;
        q r39 = new q();
        r39.b = 16;
        r39.e = new HashMap();
        u.q(new a(this, r24, r39));
        return;
    L120:
        if (r2 != com.yy.framework.core.d.SHOW_INTEREST_LABEL_NOTIFY_TOAST) goto L123;
        q r40 = new q();
        r40.b = 17;
        wP(r40);
        return;
    L123:
        if (com.yy.framework.core.d.MSG_SHOW_FOLLOW_MOST_ACTIVE_ROOM != r2) goto L126;
        xP(r24);
        return;
    L126:
        if (r2 != com.yy.framework.core.d.SHOW_MESSAGE_TOAST) goto L153;
        r5 = new q();
        Object r41 = r24.obj;
        r5.f = r41;
        NO(r5, r41);
        goto L45
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r3) {
        if (r3.what != com.yy.framework.core.d.IS_SHOW_MESSAGE_TOAST) goto L13;
        q r4 = this.a;
        if (r4 != null) goto L7;
    L9:
        boolean r5 = false;
    L11:
        return Boolean.valueOf(r5);
    L7:
        if (r4.g == null) goto L9;
        r5 = true;
        goto L11
    L13:
        return super.handleMessageSync(r3);
    }

    @Override // com.yy.im.pushnotify.MessageToastView.c
    public void lo(String r9, String r10, long r11, String r13, String r14) {
        if (this.a != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r14) == false) goto L9;
        com.yy.base.logger.m.l("NotifyPushToastController", "invitationCode is Empty", new Object[0]);
    L9:
        if ("hago.amongus".equals(r13) == false) goto L11;
        ((com.yy.hiyo.amongus.base.d) getServiceManager().U(com.yy.hiyo.amongus.base.d.class)).A4(r9, new e(this, r9, r10, r11, r14));
    L12:
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click_ok").p(RemoteMessageConst.MSGTYPE, "chatroom_message").p("location", "1").p("push_uid", String.valueOf(this.a.n));
        GameMessageModel r15 = this.a.d;
        if (r15 == null) goto L15;
        int r16 = r15.getSource();
    L16:
        com.yy.yylite.commonbase.hiido.i.O(r12.p("source", String.valueOf(r16)));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "chat_invite_click").p("act_uid", String.valueOf(this.a.c)).p("room_id", r9));
        fP();
        return;
    L15:
        r16 = -1;
        goto L16
    L11:
        TO(r9, r10, r11, r14);
        goto L12
    }

    @Override // com.yy.im.pushnotify.MessageToastView.c
    public void nl(String r5, String r6, int r7) {
        EnterParam.b r8 = EnterParam.of(r5).q0(r6);
        q r0 = this.a;
        int r1 = 6;
        if (r0 == null) goto L20;
        Map<String, Object> r2 = r0.e;
        if (r2 == null) goto L20;
        Object r3 = r2.get("token");
        if ((r3 instanceof String) == true) goto L9;
    L11:
        Object r4 = this.a.e.get("channel_enter_from");
        if ((r4 instanceof Integer) == false) goto L14;
        r1 = ((Integer) r4).intValue();
    L14:
        Object r9 = this.a.e.get("push_source");
        if ((r9 instanceof String) == false) goto L17;
        r8.n0((String) r9);
    L17:
        Object r10 = this.a.e.get("back_to_module");
        if ((r10 instanceof String) == false) goto L20;
        r8.o0("back_to_module", r10);
        goto L20
    L9:
        if (TextUtils.isEmpty((String) r3) == true) goto L11;
        r8.o0("token", r3);
    L20:
        r8.Z(r1);
        r8.a0(new EntryInfo(FirstEntType.SUB_WINDOW, "2", "7"));
        EnterParam r11 = r8.V();
        ((com.yy.hiyo.channel.base.t) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.t.class)).zd(r11);
        pP(r5, r7);
        fP();
    }

    public void pP(String r8, int r9) {
        q r0 = this.a;
        if (r0 == null) goto L30;
        Map<String, Object> r1 = r0.e;
        if (r1 == null) goto L34;
        Object r2 = r1.get("channel_toast_from");
        if ((r2 instanceof Integer) == false) goto L31;
        int r3 = ((Integer) r2).intValue();
        if (r9 != 10) goto L16;
        if (r3 != 1) goto L16;
        ChannelInviteMgr.e();
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channelpg_invite_guide_click");
    L14:
        com.yy.yylite.commonbase.hiido.i.O(r10);
        return;
    L16:
        if (r9 == 9) goto L18;
        if (r9 == 10) goto L22;
    L25:
        com.yy.hiyo.channel.base.service.j r11 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(r8);
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "room_invite_success").p("room_id", r8).p("invite_friend_enter", "9").p("invite_id", com.yy.appbase.account.b.n() + "").p("app_type", "8");
        if (com.yy.base.env.l.v0() == false) goto L28;
        String r4 = "1";
    L29:
        com.yy.yylite.commonbase.hiido.a r13 = r12.p("mode_key", r4);
        String r14 = UO(r11);
    L24:
        r10 = r13.p("gid", r14);
        goto L14
    L28:
        r4 = "2";
        goto L29
    L22:
        if (this.a.e.get("statistic_enter_type") != "room") goto L25;
        r13 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "top_enterroom_window_click").p("room_id", r8);
        r14 = (String) this.a.e.get("gid");
        goto L24
    L18:
        if (r3 != 2) goto L33;
        r10 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "emain_active_notify_click").p("gid", (String) this.a.e.get("gid")).p("room_id", (String) this.a.e.get("room_id")).p("token", (String) this.a.e.get("token"));
        goto L14
    L33:
        return;
    L31:
        return;
    L34:
        return;
    }

    @Override // com.yy.im.pushnotify.MessageToastView.c
    public void tL(GameContextDef$JoinFrom r3) {
        q r4 = this.a;
        if (r4 != null) goto L6;
        return;
    L6:
        if (p1.G(r4.h) == false) goto L16;
        GameInfo r5 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.a.h);
        if (r5 == null) goto L10;
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).rq(r5, GameContextDef$JoinFrom.FROM_DEEP_LINK);
    L10:
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "click_ok").p(RemoteMessageConst.MSGTYPE, "load_success").p("location", "1").p("gid", this.a.h).p("push_uid", "0");
        GameMessageModel r0 = this.a.d;
        if (r0 == null) goto L13;
        int r1 = r0.getSource();
    L14:
        com.yy.yylite.commonbase.hiido.i.O(r6.p("source", String.valueOf(r1)));
        this.a.h = null;
        fP();
        return;
    L13:
        r1 = -1;
        goto L14
    }

    @Override // com.yy.appbase.notify.c
    public void tk(View r3) {
        u.Y(this.f);
        u.X(this.f, 5000);
    }

    @Override // com.yy.appbase.notify.c
    public void u9(View r1, boolean r2, boolean r3) {
        fP();
    }

    @Override // com.yy.im.pushnotify.MessageToastView.c
    public void uu() {
        q r0 = this.a;
        if (r0 == null) goto L9;
        long r1 = r0.c;
        long r3 = r0.n;
        if (r3 == 0) goto L7;
        r1 = r3;
    L7:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "push_click").p("push_source", this.a.o).p("act_uid", String.valueOf(r1)).p("push_position", "3"));
        return;
    }

    @Override // com.yy.appbase.notify.c
    public void wf(boolean r2) {
        q r0 = this.a;
        if (r0 == null) goto L6;
        r0.r = r2;
        return;
    }
}
