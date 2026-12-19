package com.yy.game.gamemodule.teamgame.teammatch.module;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.game.gamemodule.teamgame.teammatch.services.h;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.config.GameShareConfig;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.hiyo.game.base.teamgame.InviteFriendData;
import com.yy.hiyo.game.service.j;
import com.yy.hiyo.game.service.s;
import com.yy.hiyo.proto.r;
import com.yy.socialplatformbase.data.ShareData;
import ikxd.apigateway.ApiGateway;
import ikxd.apigateway.GetHFAFriendsReq;
import ikxd.apigateway.Uri;
import ikxd.apigateway.UserInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class TeamInviteServicesController implements h {
    public final List<InviteFriendData> a;
    private final List<WeakReference<com.yy.game.gamemodule.teamgame.teammatch.interfaces.b>> b;
    private InviteFriendContainer c;
    private volatile boolean d;
    private com.yy.game.gamemodule.teamgame.teammatch.model.invite.b e;
    private com.yy.hiyo.share.base.c f;
    private final com.yy.game.gamemodule.teamgame.teammatch.interfaces.a g;
    private String h;
    private c0 i;
    private com.yy.game.gamemodule.teamgame.teammatch.module.panel.d j;
    private com.yy.hiyo.game.service.callback.h.a k;
    private Runnable l;

    public static final class InviteFriendContainer extends com.yy.base.event.kvo.e {

        @KvoFieldAnnotation(name = "friends")
        public final List<InviteFriendData> friends;

        @KvoFieldAnnotation(name = "hasOnlineCanInviteFriends")
        public boolean hasOnlineCanInviteFriends;
        private LinkedHashMap<Long, InviteFriendData> inviteFriendDataMap;
        private Runnable mCheckTask;

        @KvoFieldAnnotation(name = "rawFriends")
        public final List<com.yy.appbase.kvo.a> rawFriends;

        class a implements Runnable {
            final /* synthetic */ InviteFriendContainer a;

            a(InviteFriendContainer r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                u.Y(InviteFriendContainer.access$600(this.a));
                if (InviteFriendContainer.access$700(this.a).isEmpty() == true) goto L15;
                Iterator r0 = new ArrayList(InviteFriendContainer.access$700(this.a).values()).iterator();
            L6:
                if (r0.hasNext() == false) goto L24;
                InviteFriendData r3 = (InviteFriendData) r0.next();
                m.l("TeamInviteServicesContr", "uid:" + r3.mFriends.i() + " cur:" + System.currentTimeMillis() + " record:" + r3.inviteTs, new Object[0]);
                if (InviteFriendContainer.access$800(this.a, r3.inviteTs) == false) goto L9;
                long r8 = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL - (System.currentTimeMillis() - r3.inviteTs);
                if (r8 > 0) goto L12;
                m.l("TeamInviteServicesContr", "next invite timeout:%d,rest time:%d", new Object[]{Long.valueOf(r3.mFriends.i()), Long.valueOf(r8)});
                goto L6
            L12:
                u.X(InviteFriendContainer.access$600(this.a), r8);
                m.l("TeamInviteServicesContr", "start next invite check:%d,rest time:%d", new Object[]{Long.valueOf(r3.mFriends.i()), Long.valueOf(r8)});
                return;
            L9:
                r3.inviteTs = 0;
                r3.setValue("inviteState", 0);
                InviteFriendContainer.access$700(this.a).remove(Long.valueOf(r3.mFriends.i()));
                m.l("TeamInviteServicesContr", "remove timeout invite:%d", new Object[]{Long.valueOf(r3.mFriends.i())});
                goto L6
            L24:
                return;
            L15:
                m.l("TeamInviteServicesContr", "cache timeout task empty", new Object[0]);
            }
        }

        public InviteFriendContainer() {
            this.friends = new ArrayList();
            this.rawFriends = new ArrayList();
            this.hasOnlineCanInviteFriends = false;
            this.inviteFriendDataMap = new LinkedHashMap();
            this.mCheckTask = new a(this);
        }

        static /* synthetic */ void access$100(InviteFriendContainer r0) {
            r0.clear();
        }

        static /* synthetic */ Runnable access$600(InviteFriendContainer r0) {
            return r0.mCheckTask;
        }

        static /* synthetic */ LinkedHashMap access$700(InviteFriendContainer r0) {
            return r0.inviteFriendDataMap;
        }

        static /* synthetic */ boolean access$800(InviteFriendContainer r0, long r1) {
            return r0.isInviteStateValid(r1);
        }

        private void clear() {
            this.inviteFriendDataMap.clear();
            u.Y(this.mCheckTask);
        }

        private boolean isInviteStateValid(long r4) {
            if ((System.currentTimeMillis() - r4) >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean invite(InviteFriendData r5) {
            if (r5 == null) goto L9;
            com.yy.appbase.kvo.a r0 = r5.mFriends;
            if (r0 != null) goto L6;
            return false;
        L6:
            if (r5.inviteState != 0) goto L12;
            this.inviteFriendDataMap.put(Long.valueOf(r0.i()), r5);
            r5.setValue("inviteState", 1);
            r5.inviteTs = System.currentTimeMillis();
            u.Y(this.mCheckTask);
            u.W(this.mCheckTask);
            return true;
        L12:
            return false;
        L9:
            return false;
        }

        public void resetInviteState(Set<Long> r5) {
            Iterator<Long> r6 = r5.iterator();
        L4:
            if (r6.hasNext() == false) goto L8;
            Long r0 = r6.next();
            InviteFriendData r1 = this.inviteFriendDataMap.get(r0);
            if (r1 == null) goto L4;
            r1.inviteTs = 0;
            r1.setValue("inviteState", 0);
            this.inviteFriendDataMap.remove(r0);
            goto L4
        }

        public void setFriends(List<com.yy.appbase.kvo.a> r10) {
            if (r10 != null) goto L4;
            r10 = new ArrayList();
        L4:
            CopyOnWriteArrayList r0 = new CopyOnWriteArrayList(r10);
            ArrayList r11 = new ArrayList();
            LinkedHashMap<Long, InviteFriendData> r1 = new LinkedHashMap();
            boolean r2 = false;
            Iterator r3 = r0.iterator();
        L6:
            if (r3.hasNext() == false) goto L24;
            com.yy.appbase.kvo.a r4 = (com.yy.appbase.kvo.a) r3.next();
            InviteFriendData r5 = new InviteFriendData(r4);
            if (r4.m() == true) goto L10;
        L14:
            long r6 = r4.i();
            if (this.inviteFriendDataMap.isEmpty() == true) goto L23;
            if (this.inviteFriendDataMap.containsKey(Long.valueOf(r6)) == false) goto L23;
            InviteFriendData r7 = this.inviteFriendDataMap.get(Long.valueOf(r6));
            if (r7 == null) goto L23;
            if (isInviteStateValid(r7.inviteTs) == false) goto L23;
            r5.inviteState = r7.inviteState;
            r5.inviteTs = r7.inviteTs;
            r1.put(Long.valueOf(r6), r5);
        L23:
            r11.add(r5);
            goto L6
        L10:
            if (r4.k() == true) goto L14;
            if (r4.l() == true) goto L14;
            r2 = true;
            goto L14
        L24:
            this.inviteFriendDataMap.clear();
            this.inviteFriendDataMap = r1;
            u.Y(this.mCheckTask);
            u.W(this.mCheckTask);
            setValue("friends", r11);
            setValue("hasOnlineCanInviteFriends", Boolean.valueOf(r2));
        }
    }

    class a implements com.yy.hiyo.game.service.callback.h.a {
        final /* synthetic */ TeamInviteServicesController a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.module.TeamInviteServicesController$a$a, reason: collision with other inner class name */
        class RunnableC0938a implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ a b;

            RunnableC0938a(a r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.q(g.b, x0.k(R.string.tips_game_friend_not_support), 1);
                HashSet r0 = new HashSet();
                r0.add(Long.valueOf(this.a));
                TeamInviteServicesController.m(this.b.a).resetInviteState(r0);
            }
        }

        a(TeamInviteServicesController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.callback.h.a
        public void a(long r1, String r3, String r4) {
            u.W(new RunnableC0938a(this, r1));
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<ApiGateway> {
        final /* synthetic */ TeamInviteServicesController d;

        b(TeamInviteServicesController r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((ApiGateway) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            m.l("TeamInviteServicesContr", "on load friends error:%s ,code:%d", new Object[]{r3, Integer.valueOf(r4)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("TeamInviteServicesContr", "on load friends timeout:" + r4, new Object[0]);
            return false;
        }

        public void m(@Nullable ApiGateway r8) {
            if (r8 != null) goto L6;
            m.d("TeamInviteServicesContr", "getFriends error, proto is null", new Object[0]);
            return;
        L6:
            List<UserInfo> r9 = r8.get_hfa_friends_res.users;
            StringBuilder r2 = new StringBuilder();
            r2.append("[");
            ArrayList r3 = new ArrayList();
            Iterator<UserInfo> r10 = r9.iterator();
        L8:
            if (r10.hasNext() == false) goto L10;
            UserInfo r4 = r10.next();
            r3.add(com.yy.appbase.kvo.a.A(r4));
            r2.append("" + r4.uid + ", ");
            goto L8
        L10:
            r2.append("]");
            m.l("TeamInviteServicesContr", "on get friends success,size:%d, uids = %s", new Object[]{Integer.valueOf(r3.size()), r2.toString()});
            TeamInviteServicesController.m(this.d).setValue("rawFriends", r3);
            TeamInviteServicesController.m(this.d).setFriends(r3);
        }
    }

    class c implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ TeamInviteServicesController a;

        c(TeamInviteServicesController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r1, int r2, String r3) {
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r3, String r4) {
            m.l("TeamInviteServicesContr", "input :%s, shortUrl:%s", new Object[]{r3, r4});
            TeamInviteServicesController.n(this.a, r4);
        }
    }

    class d implements Runnable {
        final /* synthetic */ TeamInviteServicesController a;

        d(TeamInviteServicesController r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.Y(TeamInviteServicesController.o(this.a));
            if (TeamInviteServicesController.p(this.a) == true) goto L6;
            TeamInviteServicesController.q(this.a);
            u.X(TeamInviteServicesController.o(this.a), 60000);
            return;
        }
    }

    public TeamInviteServicesController(com.yy.game.gamemodule.teamgame.teammatch.interfaces.a r2, c0 r3) {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new InviteFriendContainer();
        this.d = true;
        this.h = null;
        this.k = new a(this);
        this.l = new d(this);
        this.g = r2;
        this.i = r3;
        if (r2 == null) goto L6;
        this.e = r2.a();
        this.f = r2.b();
        return;
    }

    private void A(String r3, GameInfo r4, int r5) {
        if (v() == false) goto L6;
        ShareData r6 = ShareData.builder().j(2).k(2).h(t(r3, r4, r5)).c(s(this.e.e(), r4, r3, r5)).b();
        this.f.iu(9, r6);
        return;
    }

    private void B(String r4, GameInfo r5, int r6) {
        if (v() == false) goto L6;
        ShareData r7 = ShareData.builder().j(1).k(0).h(t(r4, r5, r6)).g(true).b();
        this.f.iu(2, r7);
        return;
    }

    static /* synthetic */ InviteFriendContainer m(TeamInviteServicesController r0) {
        return r0.c;
    }

    static /* synthetic */ String n(TeamInviteServicesController r0, String r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ Runnable o(TeamInviteServicesController r0) {
        return r0.l;
    }

    static /* synthetic */ boolean p(TeamInviteServicesController r0) {
        return r0.d;
    }

    static /* synthetic */ List q(TeamInviteServicesController r0) {
        return r0.r();
    }

    private List<InviteFriendData> r() {
        m.l("TeamInviteServicesContr", "on load friends data,ts:%d", new Object[]{Long.valueOf(System.currentTimeMillis())});
        r.o().G(new ApiGateway.Builder().header(r.o().l("ikxd_apigateway_d")).get_hfa_friends_req(new GetHFAFriendsReq.Builder().limit(40L).build()).uri(Uri.kUriGetHFAFriendsReq).build(), new b(this));
        return this.c.friends;
    }

    private String s(String r5, GameInfo r6, String r7, int r8) {
        if (p1.E(this.h) == true) goto L7;
        return this.h;
    L7:
        if (TextUtils.isEmpty(r5) == true) goto L16;
        if (r6 != null) goto L10;
        return r5;
    L10:
        if (TextUtils.isEmpty(r7) == false) goto L12;
        return r5;
    L12:
        if (r5.contains("?") == true) goto L14;
        r5 = r5 + "?";
    L14:
        String r9 = r5 + p1.p("&uid=%d&langCode=%s&game_id=%s&team_template=%d&team_id=%s&invite_uid=%d&h=%d", new Object[]{Long.valueOf(com.yy.appbase.account.b.n()), SystemUtils.g(), r6.getGid(), Integer.valueOf(r8), r7, Long.valueOf(com.yy.appbase.account.b.n()), Integer.valueOf(UriProvider.q0())});
        m.l("TeamInviteServicesContr", "parse share link:%s", new Object[]{r9});
        return r9;
    L16:
        return r5;
    }

    private String t(String r6, GameInfo r7, int r8) {
        com.yy.game.gamemodule.teamgame.teammatch.model.invite.b r0 = this.e;
        if (r0 == null) goto L12;
        if (r7 == null) goto L12;
        String r1 = r0.a();
        if (TextUtils.isEmpty(r1) == true) goto L12;
        int r2 = r1.indexOf("##");
        int r3 = r1.lastIndexOf("##");
        if (r2 < 0) goto L12;
        if (r3 <= r2) goto L12;
        String r9 = r1.substring(0, r2) + s(this.e.e(), r7, r6, r8) + " " + r1.substring(r3 + 2);
        m.l("TeamInviteServicesContr", "share content:%s", new Object[]{r9});
        return r9;
    L12:
        com.yy.game.gamemodule.teamgame.teammatch.model.invite.b r10 = this.e;
        if (r10 != null) goto L17;
        return "";
    L17:
        return r10.a();
    }

    private void u(String r2, GameInfo r3, int r4) {
        if (com.yy.base.utils.r.e(this.h) == true) goto L6;
        m.l("TeamInviteServicesContr", "short share url:%s", new Object[]{this.h});
        return;
    L6:
        ShortUrlUtil.getShortUrl(s(this.e.e(), r3, r2, r4), new c(this));
    }

    private boolean v() {
        if (this.e == null) goto L5;
        return true;
    L5:
        com.yy.game.gamemodule.teamgame.teammatch.interfaces.a r0 = this.g;
        if (r0 == null) goto L10;
        com.yy.game.gamemodule.teamgame.teammatch.model.invite.b r1 = r0.a();
        this.e = r1;
        if (r1 == null) goto L10;
        return true;
    L10:
        m.d("TeamInviteServicesContr", "game share data is null", new Object[0]);
        return false;
    }

    private synchronized void w(long r4, String r6, GameInfo r7) {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (this.b.isEmpty() == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Iterator<WeakReference<com.yy.game.gamemodule.teamgame.teammatch.interfaces.b>> r0 = this.b.iterator();     // Catch: Throwable -> L20
    L8:
        if (r0.hasNext() == false) goto L18;
        WeakReference<com.yy.game.gamemodule.teamgame.teammatch.interfaces.b> r1 = r0.next();     // Catch: Throwable -> L20
        if (r1 == null) goto L16;
        if (r1.get() == null) goto L16;
        r1.get().a(r4, r6, r7);     // Catch: Throwable -> L20
    L16:
        r0.remove();     // Catch: Throwable -> L20
        goto L8
    L18:
        monitor-exit(this);
    }

    private void x(String r3, GameInfo r4, int r5) {
        if (v() == false) goto L6;
        ShareData r6 = ShareData.builder().j(2).k(2).h(t(r3, r4, r5)).c(s(this.e.e(), r4, r3, r5)).b();
        this.f.iu(5, r6);
        return;
    }

    private void y(String r3, GameInfo r4, int r5) {
        if (v() == false) goto L6;
        ShareData r6 = ShareData.builder().k(0).j(1).h(t(r3, r4, r5)).g(true).b();
        this.f.iu(1, r6);
        return;
    }

    private void z(String r3, GameInfo r4, int r5) {
        if (v() == false) goto L6;
        ShareData r6 = ShareData.builder().k(2).i(this.e.d()).e(this.e.b()).h(this.e.c()).c(s(this.e.e(), r4, r3, r5)).b();
        this.f.iu(6, r6);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.h
    public GameShareConfig a() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_SHARE_CONFIG);
        if ((r0 instanceof GameShareConfig) == true) goto L5;
        return null;
    L5:
        return (GameShareConfig) r0;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.h
    public com.yy.game.gamemodule.teamgame.teammatch.module.panel.d b(boolean r1, Context r2, String r3, boolean r4) {
        if (r4 == true) goto L6;
        return this.j;
    L6:
        if (this.j != null) goto L9;
        com.yy.game.gamemodule.teamgame.teammatch.module.panel.d r5 = new com.yy.game.gamemodule.teamgame.teammatch.module.panel.d(r2, r1, r3);
        this.j = r5;
        r5.setInviteFriendContainer(this.c);
    L9:
        return this.j;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.h
    public void c(com.yy.game.gamemodule.teamgame.teammatch.model.invite.b r1) {
        this.e = r1;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.h
    public InviteFriendContainer d() {
        return this.c;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.h
    public synchronized void e(com.yy.game.gamemodule.teamgame.teammatch.interfaces.b r4) {
        monitor-enter(this);
        if (r4 != null) goto L7;
        m.l("TeamInviteServicesContr", "register invite notify err,notify null", new Object[0]);     // Catch: Throwable -> L23
        monitor-exit(this);
        return;
    L7:
        Iterator<WeakReference<com.yy.game.gamemodule.teamgame.teammatch.interfaces.b>> r0 = this.b.iterator();     // Catch: Throwable -> L23
    L9:
        if (r0.hasNext() == false) goto L20;
        WeakReference<com.yy.game.gamemodule.teamgame.teammatch.interfaces.b> r1 = r0.next();     // Catch: Throwable -> L23
        if (r1 == null) goto L19;
        if (r1.get() == null) goto L19;
        if (r1.get() != r4) goto L9;
        monitor-exit(this);
        return;
    L19:
        r0.remove();     // Catch: Throwable -> L23
        goto L9
    L20:
        this.b.add(new WeakReference(r4));     // Catch: Throwable -> L23
        monitor-exit(this);
        return;
    L23:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.h
    public void f(s r7, String r8, GameInfo r9, InviteFriendData r10) {
        j(r7, r8, r9, r10, r9.getTeamTemplate());
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.h
    public void g() {
        m.l("TeamInviteServicesContr", "on exit room", new Object[0]);
        this.d = true;
        this.h = null;
        this.j = null;
        InviteFriendContainer.access$100(this.c);
        u.Y(this.l);
        c0 r0 = this.i;
        if (r0 == null) goto L6;
        ((j) r0.U(j.class)).Hk(this.k);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.h
    public void h(String r2, GameInfo r3, int r4) {
        if (p1.E(r2) == true) goto L8;
        if (r3 == null) goto L8;
        this.h = "";
        u(r2, r3, r4);
        return;
    L8:
        m.d("TeamInviteServicesContr", "onTeamDataReady error.teamId:%s, info:%s", new Object[]{r2, r3});
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.h
    public void i(Context r7, int r8, GameInfo r9, String r10) {
        k(r7, r8, r9, r10, r9.getTeamTemplate());
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.h
    public void j(s r8, String r9, GameInfo r10, InviteFriendData r11, int r12) {
        this.c.invite(r11);
        if (r8 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r9) == true) goto L10;
        if (r10 == null) goto L11;
        r8.pc(r10.getGid(), r9, r12, r11.mFriends.i());
        w(r11.mFriends.i(), r9, r10);
        return;
    L11:
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.h
    public void k(Context r1, int r2, GameInfo r3, String r4, int r5) {
        if (r2 != 1) goto L6;
        x(r4, r3, r5);
        return;
    L6:
        if (r2 != 2) goto L9;
        y(r4, r3, r5);
        return;
    L9:
        if (r2 != 4) goto L12;
        z(r4, r3, r5);
        return;
    L12:
        if (r2 != 3) goto L15;
        B(r4, r3, r5);
        return;
    L15:
        if (r2 != 5) goto L22;
        A(r4, r3, r5);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.h
    public void l() {
        m.l("TeamInviteServicesContr", "on enter room", new Object[0]);
        this.d = false;
        u.W(this.l);
        c0 r0 = this.i;
        if (r0 == null) goto L6;
        ((j) r0.U(j.class)).DL(this.k);
        return;
    }
}
