package com.yy.hiyo.user.profile;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.data.ViewDimension;
import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.honor.HonorInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.report.base.ReportOpenEvent;
import com.yy.hiyo.user.base.moduledata.UserProfileData;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.hiyo.user.profile.bbs.NewProfileBbsPresenter;
import com.yy.hiyo.user.profile.bean.ModelData;
import com.yy.hiyo.user.profile.leaderboard.bean.NewGameHistoryBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import javax.annotation.Nonnull;
import kotlin.Unit;
import net.ihago.online.srv.online.GetOnlineStatusRes;
import net.ihago.room.srv.follow.GetCommonFollowListRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class o extends com.yy.framework.core.k implements com.yy.hiyo.user.profile.e {
    private static int[] K;
    private NewProfilePresenter A;
    private LinkedList<Long> B;
    private long C;
    private boolean D;
    private final int E;
    private long F;
    private r1 G;
    private com.yy.hiyo.login.base.h H;
    com.yy.hiyo.game.service.protocol.d I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private List<Integer> f998J;
    private NewProfileWindow a;

    @Nullable
    private h0 b;
    private long c;
    private boolean d;
    private UserInfoKS f;
    private UserInfoKS g;
    private com.yy.base.event.kvo.helper.a h;
    private BlacklistInfo i;
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;
    private long n;
    private String o;
    private String p;
    private com.yy.appbase.screenshot.b q;
    private Message r;
    private Message s;
    private NewProfileBbsPresenter t;
    private ProfileMusicPresenterVM u;
    private List<GameHistoryBean> v;
    private List<GameHistoryBean> w;
    private List<TeamUpGameInfoBean> x;
    private int y;
    private ProfileReportBean z;

    class a implements com.yy.appbase.service.callback.n {
        final /* synthetic */ o a;

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.o$a$a, reason: collision with other inner class name */
        class C2415a implements com.yy.appbase.service.callback.n {
            final /* synthetic */ List a;
            final /* synthetic */ a b;

            C2415a(a r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.appbase.service.callback.n
            public void b(List<GameHistoryBean> r2, int r3) {
                if (o.yO(this.b.a) == null) goto L9;
                if (r2 == null) goto L10;
                List r4 = this.a;
                if (r4 == null) goto L11;
                o.IO(this.b.a, com.yy.hiyo.user.profile.utils.b.a(r2, r4));
                return;
            L11:
                return;
            L10:
                return;
            }

            @Override // com.yy.appbase.service.callback.b0
            public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            }
        }

        class b implements Runnable {
            final /* synthetic */ a a;

            b(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (o.yO(this.a.a) == null) goto L6;
                o.yO(this.a.a).xf(new ArrayList());
                o.HO(this.a.a);
                return;
            }
        }

        a(o r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.n
        public void b(List<GameHistoryBean> r5, int r6) {
            if (o.yO(this.a) != null) goto L5;
            return;
        L5:
            if (com.yy.base.utils.e0.i() == false) goto L7;
            Collections.reverse(r5);
        L7:
            o r7 = this.a;
            o.FO(r7, o.GO(r7, o.zO(r7), r5));
            o.HO(this.a);
            if (o.zO(this.a) != com.yy.appbase.account.b.n()) goto L10;
            return;
        L10:
            ((com.yy.appbase.service.g0) this.a.getServiceManager().U(com.yy.appbase.service.g0.class)).V3(new C2415a(this, r5));
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            com.yy.base.taskexecutor.u.W(new b(this));
        }
    }

    class b implements com.yy.base.callback.a<com.yy.hiyo.channel.base.service.m1> {
        final /* synthetic */ o a;

        class a implements com.yy.appbase.callback.b<Boolean> {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, String r2, Object... r3) {
            }

            public void a(Boolean r5, Object... r6) {
                if (o.yO(this.a.a) != null) goto L6;
                return;
            L6:
                if (r5.booleanValue() == true) goto L9;
                o.yO(this.a.a).xf(o.EO(this.a.a));
                return;
            L9:
                List<TeamUpGameInfoBean> r7 = ((com.yy.hiyo.channel.base.service.m1) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.m1.class)).a().getGameInfoMap().get(Long.valueOf(o.zO(this.a.a)));
                if (r7 != null) goto L13;
                o.yO(this.a.a).xf(o.EO(this.a.a));
                return;
            L13:
                ArrayList r8 = new ArrayList(r7);
                boolean r9 = false;
                int r0 = 0;
            L15:
                if (r0 >= r8.size()) goto L18;
                ((TeamUpGameInfoBean) r8.get(r0)).setFromUid(o.JO(this.a.a).uid);
                r0 = r0 + 1;
                goto L15
            L18:
                if (o.KO(this.a.a) != null) goto L20;
            L29:
                if (r9 == false) goto L31;
                return;
            L31:
                o.LO(this.a.a, r8);
                o.yO(this.a.a).xf(o.EO(this.a.a));
                o.yO(this.a.a).Gf(r8);
                return;
            L20:
                if (o.KO(this.a.a).size() != r8.size()) goto L29;
                int r1 = 0;
            L23:
                if (r1 >= o.KO(this.a.a).size()) goto L28;
                if (((TeamUpGameInfoBean) o.KO(this.a.a).get(r1)).equals(r8.get(r1)) == false) goto L29;
                r1 = r1 + 1;
                goto L23
            L28:
                r9 = true;
                goto L29
            }
        }

        b(o r1) {
            this.a = r1;
        }

        public void a(com.yy.hiyo.channel.base.service.m1 r4) {
            r4.qg(o.zO(this.a), new a(this));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(com.yy.hiyo.channel.base.service.m1 r1) {
            a(r1);
        }
    }

    class c implements Runnable {
        final /* synthetic */ o a;

        c(o r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.appbase.service.t) this.a.getServiceManager().U(com.yy.appbase.service.t.class)).Ke();
        }
    }

    class d implements Runnable {
        final /* synthetic */ o a;

        d(o r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.q(o.MO(this.a), com.yy.base.utils.x0.k(R.string.check_network_and_retry), 0);
        }
    }

    class e implements Runnable {
        final /* synthetic */ o a;

        e(o r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bundle r0 = new Bundle();
            Message r1 = Message.obtain();
            r1.what = com.yy.framework.core.d.IM_ROOM_SHOW;
            r0.putLong("target_uid", o.zO(this.a));
            r0.putInt("bundle_im_from", o.AO(this.a));
            r0.putInt("im_page_source", 6);
            if (o.BO(this.a) != null) goto L5;
        L17:
            r1.setData(r0);
            this.a.sendMessageSync(r1);
            if (o.BO(this.a) != null) goto L20;
        L24:
            com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "show").p("last_1_source", "1");
            StringBuilder r3 = new StringBuilder();
        L25:
            r3.append(o.zO(this.a));
            r3.append("");
            com.yy.yylite.commonbase.hiido.i.O(r2.p("act_uid", r3.toString()));
            return;
        L20:
            if (o.BO(this.a).getShowSource() == null) goto L24;
            if (o.BO(this.a).getShowSource().intValue() != ProfileReportBean.ShowSource.c()) goto L24;
            r2 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "show").p("last_1_source", "1").p("last_2_source", "1");
            r3 = new StringBuilder();
            goto L25
        L5:
            if (o.BO(this.a).getPostInfo() == null) goto L8;
            r0.putSerializable("im_post", o.BO(this.a).getPostInfo());
        L8:
            if (o.BO(this.a).fromBBS() == false) goto L12;
            int r4 = 3;
        L10:
            r0.putInt("im_page_scene", r4);
            goto L17
        L12:
            if (o.BO(this.a).fromChannel() == false) goto L15;
            r4 = 2;
            goto L10
        L15:
            if (o.BO(this.a).fromGame() == false) goto L17;
            r4 = 1;
            goto L10
        }
    }

    class f implements com.yy.hiyo.login.base.h {
        final /* synthetic */ o a;

        f(o r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.base.h
        public void a() {
            com.yy.base.logger.m.l("NewProfileController", "loginWindowFinishCallback onSelected", new Object[0]);
            this.a.sendMessage(com.yy.hiyo.user.base.e.A);
        }

        @Override // com.yy.hiyo.login.base.h
        public void b() {
        }

        @Override // com.yy.hiyo.login.base.h
        public /* synthetic */ void c() {
            com.yy.hiyo.login.base.g.b(this);
        }

        @Override // com.yy.hiyo.login.base.h
        public /* synthetic */ void f2() {
            com.yy.hiyo.login.base.g.a(this);
        }
    }

    class g implements com.yy.hiyo.game.service.protocol.d {
        final /* synthetic */ o a;

        g(o r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void e(GameInfo r1, @Nonnull com.yy.hiyo.game.service.bean.i r2, int r3) {
            if (r3 != 0) goto L5;
            o.CO(this.a, r2.n(r1));
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void f(GameInfo r1, @Nonnull com.yy.hiyo.game.service.bean.i r2) {
        }
    }

    class h implements com.yy.appbase.service.callback.t {
        final /* synthetic */ boolean a;
        final /* synthetic */ o b;

        h(o r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r4) {
            if (this.a == false) goto L5;
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.A));
        L5:
            this.b.sendMessage(com.yy.hiyo.login.base.k.d, -1, -1, r4);
        }
    }

    class i implements com.yy.appbase.callback.b<ModelData> {
        final /* synthetic */ o a;

        i(o r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(ModelData r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(ModelData r1, Object... r2) {
        }
    }

    class j implements com.yy.hiyo.wallet.base.revenue.a {
        final /* synthetic */ o a;

        class a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ j b;

            a(j r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (o.yO(this.b.a) == null) goto L6;
                o.yO(this.b.a).Jf(this.a);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ j a;

            b(j r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (o.yO(this.a.a) == null) goto L6;
                o.yO(this.a.a).Jf(0);
                return;
            }
        }

        j(o r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void b(long r1, @NotNull String r3) {
            com.yy.base.taskexecutor.u.W(new b(this));
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void onSuccess(int r2) {
            com.yy.base.taskexecutor.u.W(new a(this, r2));
        }
    }

    class k implements com.yy.appbase.service.callback.b<com.yy.hiyo.user.profile.bean.c> {
        final /* synthetic */ o a;

        class a implements Runnable {
            final /* synthetic */ com.yy.hiyo.user.profile.bean.c a;
            final /* synthetic */ k b;

            a(k r1, com.yy.hiyo.user.profile.bean.c r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (o.yO(this.b.a) == null) goto L6;
                o.yO(this.b.a).vf(this.a);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ k a;

            b(k r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (o.yO(this.a.a) == null) goto L6;
                o.yO(this.a.a).vf(null);
                return;
            }
        }

        k(o r1) {
            this.a = r1;
        }

        public void a(@Nullable com.yy.hiyo.user.profile.bean.c r2) {
            com.yy.base.taskexecutor.u.W(new a(this, r2));
        }

        @Override // com.yy.appbase.service.callback.b
        public /* bridge */ /* synthetic */ void b(@Nullable com.yy.hiyo.user.profile.bean.c r1) {
            a(r1);
        }

        @Override // com.yy.appbase.service.callback.b
        public void onFailed(int r1, String r2) {
            com.yy.base.taskexecutor.u.W(new b(this));
        }
    }

    class l extends com.yy.appbase.callback.a<GetCommonFollowListRes> {
        final /* synthetic */ o a;

        l(o r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((GetCommonFollowListRes) r1, r2);
        }

        public void a(GetCommonFollowListRes r1, Object... r2) {
            if (o.yO(this.a) == null) goto L6;
            o.yO(this.a).wf(r1);
            return;
        }
    }

    class m implements com.yy.appbase.service.callback.o {
        final /* synthetic */ o a;

        class a implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ m b;

            a(m r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "show").p("element_id", "10007 ");
                if (com.yy.base.utils.r.f(this.a) == true) goto L13;
                StringBuilder r1 = new StringBuilder();
                int r2 = 0;
                Iterator r3 = this.a.iterator();
            L6:
                if (r3.hasNext() == false) goto L12;
                HonorInfo r4 = (HonorInfo) r3.next();
                int r5 = r2 + 1;
                if (r2 == 0) goto L11;
                r1.append(";");
            L11:
                r1.append(r4.getId());
                r2 = r5;
                goto L6
            L12:
                r0.p("title_id", r1.toString());
            L13:
                com.yy.yylite.commonbase.hiido.i.O(r0);
            }
        }

        m(o r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.o
        public void e(List<HonorInfo> r2) {
            com.yy.base.taskexecutor.u.W(new a(this, r2));
        }

        @Override // com.yy.appbase.service.callback.b0
        public void k(int r1, String r2, String r3) {
            com.yy.base.logger.m.d("NewProfileController", "getHonorTitles onResponseError : " + r2, new Object[0]);
        }
    }

    class n implements com.yy.appbase.service.callback.p {
        final /* synthetic */ o a;

        n(o r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.p
        public void d(List<String> r8, List<String> r9) {
            if (o.yO(this.a) != null) goto L5;
            return;
        L5:
            long r0 = com.yy.appbase.account.b.n();
            long r2 = o.zO(this.a);
            boolean r4 = true;
            int r5 = 0;
            h0 r1 = o.yO(this.a);
            if (r0 == r2) goto L17;
            if (r8 != null) goto L9;
        L11:
            r4 = false;
        L12:
            r1.qf(r4);
            if (r8 != null) goto L15;
        L18:
            com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "show").p("element_id", "10005");
            if (r9 == null) goto L21;
            r5 = r9.size();
        L21:
            com.yy.yylite.commonbase.hiido.i.O(r10.p("ins_photo_num", String.valueOf(r5)));
            return;
        L15:
            if (r8.isEmpty() == true) goto L18;
            o.yO(this.a).nf(r8, r9, false);
            goto L18
        L9:
            if (r8.isEmpty() == true) goto L11;
        L17:
            r1.nf(r8, r9, true);
            goto L18
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.o$o, reason: collision with other inner class name */
    class C2416o implements com.yy.appbase.service.callback.q {
        final /* synthetic */ o a;

        C2416o(o r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.q
        public void j(String r6, String r7, boolean r8) {
            if (o.yO(this.a) == null) goto L5;
            o.yO(this.a).zf(r8);
        L5:
            if (r8 == true) goto L7;
        L10:
            com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "show");
            if (r8 == false) goto L13;
            String r10 = "1";
        L14:
            com.yy.yylite.commonbase.hiido.i.O(r9.p("bind_ins", r10));
            return;
        L13:
            r10 = "0";
            goto L14
        L7:
            if ((System.currentTimeMillis() - com.yy.base.utils.d1.m("update_instagram_photos_time" + o.zO(this.a))) <= 86400000) goto L9;
            this.a.sendMessage(com.yy.hiyo.user.base.e.w, -1, -1, r6);
            com.yy.base.utils.d1.x("update_instagram_photos_time" + o.zO(this.a), System.currentTimeMillis());
        L9:
            o.DO(this.a);
            goto L10
        }
    }

    class p implements Runnable {
        final /* synthetic */ o a;

        p(o r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o.yO(this.a) == null) goto L6;
            com.yy.base.logger.m.l("NewProfileController", "release profile", new Object[0]);
            o.yO(this.a).onDestroy();
            return;
        }
    }

    public o(com.yy.framework.core.m r4) {
        super(r4);
        this.v = new ArrayList();
        this.y = 0;
        this.B = new LinkedList();
        this.F = 0;
        this.H = new f(this);
        this.I = new g(this);
        ProfileReportBean.a r1 = ProfileReportBean.ShowSource;
        this.f998J = Arrays.asList(new Integer[]{Integer.valueOf(r1.c()), Integer.valueOf(r1.a()), Integer.valueOf(r1.e()), Integer.valueOf(r1.d()), Integer.valueOf(r1.f()), Integer.valueOf(r1.C()), Integer.valueOf(r1.z()), Integer.valueOf(r1.y())});
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.E = com.yy.base.utils.w0.d(90.0f);
    }

    static /* synthetic */ int AO(o r0) {
        return r0.j;
    }

    private void AP(boolean r1) {
    }

    static /* synthetic */ ProfileReportBean BO(o r0) {
        return r0.z;
    }

    private void BP() {
        if (this.c == com.yy.appbase.account.b.n()) goto L6;
        return;
    L6:
        if (com.yy.appbase.account.b.r() == false) goto L10;
        h0 r0 = this.b;
        if (r0 == null) goto L15;
        boolean r1 = true;
    L13:
        r0.If(r1);
        return;
    L15:
        return;
    L10:
        r0 = this.b;
        if (r0 == null) goto L16;
        r1 = false;
        goto L13
    }

    static /* synthetic */ void CO(o r0, Object r1) {
        r0.gP(r1);
    }

    static /* synthetic */ void DO(o r0) {
        r0.SO();
    }

    static /* synthetic */ List EO(o r0) {
        return r0.w;
    }

    static /* synthetic */ List FO(o r0, List r1) {
        r0.w = r1;
        return r1;
    }

    static /* synthetic */ List GO(o r0, long r1, List r3) {
        return r0.QO(r1, r3);
    }

    static /* synthetic */ void HO(o r0) {
        r0.bP();
    }

    static /* synthetic */ List IO(o r0, List r1) {
        r0.v = r1;
        return r1;
    }

    static /* synthetic */ UserInfoKS JO(o r0) {
        return r0.f;
    }

    static /* synthetic */ List KO(o r0) {
        return r0.x;
    }

    static /* synthetic */ List LO(o r0, List r1) {
        r0.x = r1;
        return r1;
    }

    static /* synthetic */ Context MO(o r0) {
        return r0.mContext;
    }

    private void NO() {
        if (this.c == com.yy.appbase.account.b.n()) goto L5;
        return;
    L5:
        ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).vz(new C2416o(this));
    }

    private boolean OO() {
        return com.yy.hiyo.login.base.utils.a.a(0);
    }

    private void PO() {
        Message r0 = this.r;
        if (r0 == null) goto L14;
        Object r1 = r0.obj;
        if ((r1 instanceof ProfileReportBean) == true) goto L7;
        return;
    L7:
        if (((ProfileReportBean) r1).getPostTab() == false) goto L16;
        NewProfileWindow r2 = this.a;
        if (r2 != null) goto L11;
        return;
    L11:
        if (r2.getPager() == null) goto L18;
        this.a.getPager().jf();
        return;
    L18:
        return;
    L16:
        return;
    }

    private List<GameHistoryBean> QO(long r3, List<GameHistoryBean> r5) {
        ArrayList r4 = new ArrayList();
        if (r5 != null) goto L5;
    L13:
        return r4;
    L5:
        if (r5.size() <= 0) goto L13;
        Iterator<GameHistoryBean> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L13;
        GameHistoryBean r7 = r6.next();
        if (((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r7.gameId) == null) goto L8;
        r4.add(r7);
        goto L8
    }

    private void RO() {
        com.yy.base.logger.m.d("NewProfileController", "start to get honor titles", new Object[0]);
        ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).Ec(this.c, new m(this));
    }

    private void SO() {
        com.yy.base.logger.m.d("NewProfileController", "start to get instagram photoes", new Object[0]);
        ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).Tm(this.c, new n(this));
    }

    private String UO() {
        com.yy.hiyo.bbs.base.service.b r0 = (com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class);
        if (r0 == null) goto L8;
        com.yy.hiyo.bbs.base.bean.a0 r1 = r0.Z7();
        if (r1 != null) goto L7;
        return "";
    L7:
        return com.yy.hiyo.bbs.base.d.a.a(r1.a);
    L8:
        return "";
    }

    private String VO() {
        ProfileReportBean r0 = this.z;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.getPostInfo() != null) goto L8;
        return "";
    L8:
        return this.z.getPostInfo().getPostId();
    }

    private String WO() {
        return com.yy.hiyo.bbs.base.d.a.b(10);
    }

    private String XO() {
        ProfileReportBean r0 = this.z;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.getPostInfo() != null) goto L8;
        return "";
    L8:
        return this.z.getPostInfo().getToken();
    }

    private Long YO() {
        ProfileReportBean r0 = this.z;
        if (r0 == null) goto L10;
        if (r0.getPostInfo() == null) goto L10;
        return this.z.getPostInfo().getCreatorUid();
    L10:
        return 0L;
    }

    private NewProfilePresenter ZO() {
        if (this.A != null) goto L6;
        this.A = new NewProfilePresenter();
    L6:
        return this.A;
    }

    private void bP() {
        if (com.yy.base.env.a.e() == false) goto L5;
        return;
    L5:
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L9;
        r0.d(com.yy.hiyo.channel.base.service.m1.class, new b(this));
        return;
    }

    private void cP() {
        r1 r0 = this.G;
        if (r0 == null) goto L8;
        if (r0.f() == this.c) goto L8;
        this.G.d();
        this.G = null;
    L8:
        if (this.G != null) goto L10;
        this.G = r1.e.a(this.c);
    L10:
        ModelData r1 = this.G.h(new i(this));
        this.a.getPager().Wd(r1);
    }

    private void dP() {
        h0 r0 = this.b;
        if (r0 == null) goto L6;
        r0.Xd(this.c);
        return;
    }

    public static int fP(int r1) {
        if (r1 >= 0) goto L4;
        return 0;
    L4:
        if (r1 <= 12) goto L7;
        return 0;
    L7:
        if (K != null) goto L10;
        K = new int[]{R.string.capricorn, R.string.aquarius, R.string.pisces, R.string.aries, R.string.taurus, R.string.gemini, R.string.cancer, R.string.leo, R.string.virgo, R.string.libra, R.string.scorpio, R.string.sagittarius, R.string.capricorn};
    L10:
        return K[r1];
    }

    private void gP(Object r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if ((r4 instanceof GameModel) == false) goto L10;
        GameModel r5 = (GameModel) r4;
        if (r5.getOtherInfo() == null) goto L11;
        ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).u3(r5.getOtherInfo().uid);
        return;
    L11:
        return;
    }

    private void hP() {
        if (getUid() != com.yy.appbase.account.b.n()) goto L5;
    L7:
        getUid();
        com.yy.appbase.account.b.n();
        return;
    L5:
        if (this.mWindowMgr == null) goto L7;
        com.yy.appbase.screenshot.b r0 = new com.yy.appbase.screenshot.b(this.mContext, getUid(), 1, "");
        this.q = r0;
        r0.B(this.mWindowMgr);
    }

    private /* synthetic */ Unit iP(BlacklistInfo r3) {
        ToastUtils.q(this.mContext, com.yy.base.utils.x0.k(R.string.toast_block_successful), 0);
        return Unit.a;
    }

    private void initPresenter() {
        BM();
    }

    private /* synthetic */ Unit jP(Long r1, String r2) {
        wP();
        return Unit.a;
    }

    private /* synthetic */ Unit kP(BlacklistInfo r3) {
        ToastUtils.q(this.mContext, com.yy.base.utils.x0.k(R.string.toast_unblock_successful), 0);
        return Unit.a;
    }

    private /* synthetic */ Unit lP(Long r1, String r2) {
        wP();
        return Unit.a;
    }

    private /* synthetic */ void mP(GetOnlineStatusRes r2) {
        h0 r0 = this.b;
        if (r0 == null) goto L6;
        r0.Df(r2);
        return;
    }

    private void nP(boolean r1) {
        qP(r1);
    }

    private void oP() {
        h0 r0 = this.b;
        if (r0 == null) goto L6;
        r0.m806if();
        return;
    }

    private void pP() {
        h0 r0 = this.b;
        if (r0 == null) goto L6;
        r0.onShown();
        cP();
        return;
    }

    private void qP(boolean r6) {
        h0 r0 = this.b;
        if (r0 == null) goto L6;
        r0.onBack();
    L6:
        if (this.B.size() <= 0) goto L9;
        this.B.removeLast();
    L9:
        if (this.B.size() <= 0) goto L11;
        ProfileReportBean r7 = new ProfileReportBean();
        r7.setUid(this.B.removeLast());
        r7.setHadShowTip(Boolean.TRUE);
        r7.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.m()));
        r7.setSource(0);
        com.yy.base.logger.m.l("NewProfileController", "openPreviousWindow uid:%d", new Object[]{r7.getUid()});
        sendMessage(com.yy.hiyo.user.base.e.z, 0, -1, r7);
        return;
    L11:
        if (r6 == false) goto L15;
        sendMessage(com.yy.hiyo.user.base.e.A, -1, -1, new Boolean(true));
        return;
    }

    private void rP(Message r10) {
        this.C = this.c;
        Object r0 = r10.obj;
        if ((r0 instanceof ProfileReportBean) == false) goto L9;
        ProfileReportBean r1 = (ProfileReportBean) r0;
        boolean r2 = r1.getHadShowTip().booleanValue();
        this.c = r1.getUid().longValue();
        this.n = r1.getHidLocation().longValue();
        this.y = r1.getSource();
        if (r1.getShowSource().intValue() == ProfileReportBean.ShowSource.y()) goto L11;
        if (this.B.contains(Long.valueOf(this.c)) == true) goto L11;
        this.B.add(Long.valueOf(this.c));
    L11:
        if (r10.getData() == null) goto L13;
        boolean r3 = r10.getData().getBoolean("like_animation", false);
    L15:
        if (this.c <= 0) goto L17;
        sP();
        com.yy.hiyo.user.profile.utils.c.a.a();
        this.j = r10.arg1;
        if (r10.arg2 != (-1)) goto L28;
        this.k = false;
    L28:
        NewProfileWindow r4 = new NewProfileWindow(this.mContext, this);
        this.a = r4;
        r4.setFrom(this.j);
        h0 r5 = this.a.getPager();
        this.b = r5;
        r5.setHadShowCompleteTip(r2);
        this.b.kf(r3);
        com.yy.base.logger.m.l("NewProfileController", "openWindow mLastUid=%d", new Object[]{Long.valueOf(this.C)});
        initPresenter();
        BP();
        eP();
        cP();
        TO();
        if (r10.arg1 != 13) goto L40;
        Object r6 = r10.obj;
        if ((r6 instanceof Long) == false) goto L40;
        long r7 = ((Long) r6).longValue();
        if (this.b == null) goto L40;
        if (r7 == com.yy.appbase.account.b.n()) goto L40;
        this.b.pf();
        Bundle r11 = r10.getData();
        if (r11 == null) goto L40;
        this.o = r11.getString("room_id");
    L40:
        if (this.j != 15) goto L42;
        this.mWindowMgr.s(this.a, false, true);
        this.a.scrollTo(-com.yy.base.utils.a1.f().m(), 0);
    L43:
        AbstractWindow r12 = this.mWindowMgr.h(this.a);
        if (r12 != null) goto L46;
    L48:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "show").p("act_uid", String.valueOf(this.c)));
        if (this.c != com.yy.appbase.account.b.n()) goto L51;
        com.yy.appbase.thirdreport.h r13 = com.yy.appbase.thirdreport.h.a;
        ThirdTrackEvent r8 = new ThirdTrackEvent();
        String r9 = "Visit_My_Profile";
    L52:
        r13.f(r8.a(r9));
        this.b.Bf();
        return;
    L51:
        r13 = com.yy.appbase.thirdreport.h.a;
        r8 = new ThirdTrackEvent();
        r9 = "Visit_Other_Profile";
        goto L52
    L46:
        if (TextUtils.equals(r12.getName(), "ChannelWindow") == false) goto L48;
        this.a.uc();
        goto L48
    L42:
        this.mWindowMgr.r(this.a, true ^ r2);
        goto L43
    L17:
        if (com.yy.base.g.f == true) goto L19;
    L23:
        com.yy.base.logger.m.d("NewProfileController", "uid is illegal can not open profile", new Object[0]);
        return;
    L19:
        if (com.yy.base.env.l.T == true) goto L23;
        throw new IllegalArgumentException("uid is illegal can not open profile");
    L13:
        r3 = false;
        goto L15
    L9:
        r2 = false;
        goto L11
    }

    private void sP() {
        sr();
        NewProfileBbsPresenter r0 = this.t;
        if (r0 == null) goto L5;
        r0.l(this.c);
    L5:
        this.f = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(this.c, null);
        ((com.yy.hiyo.user.base.service.a) getServiceManager().U(com.yy.hiyo.user.base.service.a.class)).bg(this.c);
        String r1 = this.f.avatar;
        if (com.yy.base.utils.p1.G(r1) == false) goto L9;
        com.yy.base.imageloader.g.f0(com.yy.base.g.b, r1 + com.yy.base.utils.x1.s(this.E));
        return;
    }

    public static /* synthetic */ Unit tO(o r0, BlacklistInfo r1) {
        return r0.iP(r1);
    }

    private void tP() {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).gr(this.c, 0, 3, new k(this));
    }

    public static /* synthetic */ Unit uO(o r0, Long r1, String r2) {
        return r0.lP(r1, r2);
    }

    private void uP() {
        ((com.yy.hiyo.wallet.base.l) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.l.class)).Rj(this.c, new j(this));
    }

    public static /* synthetic */ Unit vO(o r0, Long r1, String r2) {
        return r0.jP(r1, r2);
    }

    private void vP() {
        ProfileReportBean r0 = this.z;
        if (r0 != null) goto L5;
        return;
    L5:
        Integer r1 = r0.getShowSource();
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.intValue() != ProfileReportBean.ShowSource.w()) goto L33;
        Integer r2 = this.z.getDiscoverTabBlockType();
        if (r2 != null) goto L13;
        return;
    L13:
        if (r2.intValue() == 0) goto L34;
        Integer r3 = this.z.getDiscoverTabBlockItemIndex();
        if (r3 != null) goto L18;
        return;
    L18:
        if (r3.intValue() == 0) goto L35;
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("60131006").p("master_id", r3 + "").p("duration", (System.currentTimeMillis() - this.F) + "");
        if (r2.intValue() != 1) goto L25;
        String r5 = "front_pg_game_distribute_profile_info_pg_show";
    L23:
        r4.p("function_id", r5);
        com.yy.yylite.commonbase.hiido.i.O(r4);
        return;
    L25:
        if (r2.intValue() != 2) goto L27;
        r5 = "front_pg_party_distribute_profile_info_pg_show";
        goto L23
    L27:
        r5 = "front_pg_karaok_distribute_profile_info_pg_show";
        goto L23
    L35:
        return;
    L34:
        return;
    }

    public static /* synthetic */ Unit wO(o r0, BlacklistInfo r1) {
        return r0.kP(r1);
    }

    private void wP() {
        com.yy.base.taskexecutor.u.W(new d(this));
    }

    public static /* synthetic */ void xO(o r0, GetOnlineStatusRes r1) {
        r0.mP(r1);
    }

    private void xP() {
        if (com.yy.base.utils.d1.g("instagram", false) == false) goto L7;
        NO();
        if (com.yy.appbase.account.b.n() == this.c) goto L11;
        SO();
        return;
    L11:
        return;
    L7:
        h0 r0 = this.b;
        if (r0 == null) goto L13;
        r0.qf(false);
        return;
    }

    static /* synthetic */ h0 yO(o r0) {
        return r0.b;
    }

    private void yP() {
        com.yy.base.taskexecutor.u.W(new e(this));
    }

    static /* synthetic */ long zO(o r2) {
        return r2.c;
    }

    private void zP(boolean r8) {
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).TM(com.yy.appbase.account.b.n(), 0, new h(this, r8));
        return;
    }

    @Override // com.yy.hiyo.user.profile.e
    public void AE() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "click").p("element_id", "10008"));
        if (this.b == null) goto L15;
        NewGameHistoryBean r0 = new NewGameHistoryBean();
        r0.likeGame = this.v;
        if (this.b.getGameHistoryList() == null) goto L7;
        List<GameHistoryBean> r1 = this.b.getGameHistoryList();
        r1.removeAll(this.v);
        r0.otherGame = r1;
    L7:
        List<TeamUpGameInfoBean> r2 = ((com.yy.hiyo.channel.base.service.m1) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.m1.class)).a().getGameInfoMap().get(Long.valueOf(this.c));
        if (r2 == null) goto L14;
        ArrayList r3 = new ArrayList(r2);
        int r4 = 0;
    L11:
        if (r4 >= r3.size()) goto L13;
        ((TeamUpGameInfoBean) r3.get(r4)).setFromUid(this.f.uid);
        r4 = r4 + 1;
        goto L11
    L13:
        r0.teamUpGame = r3;
    L14:
        r0.fromUid = this.c;
        sendMessage(com.yy.hiyo.user.base.e.x, -1, -1, r0);
    L15:
        k2.f("often_play_more_click");
    }

    @Override // com.yy.hiyo.user.profile.e
    public void Az() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "click").p("element_id", "10009"));
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "chat_click").p("other_uid", this.c + "").p("show_source", this.z.getShowSource() + "");
        Integer r1 = this.z.getShowSource();
        String r2 = this.z.getChannelId();
        if (r1 != null) goto L5;
    L11:
        com.yy.yylite.commonbase.hiido.i.O(r0);
        if (this.i.getBlacked() == false) goto L14;
        ToastUtils.q(this.mContext, com.yy.base.utils.x0.k(R.string.toast_block_already), 0);
        return;
    L14:
        yP();
        return;
    L5:
        if (com.yy.base.utils.r.e(r2) == true) goto L11;
        if (com.yy.base.utils.r.k(r1, Integer.valueOf(ProfileReportBean.ShowSource.h())) == false) goto L11;
        ChannelPluginData r3 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(r2).R2().yf();
        if (r3 == null) goto L11;
        r0.p("plugin_id", r3.getPluginId()).p("channel_id", r2);
        goto L11
    }

    @Override // com.yy.hiyo.user.profile.e
    public void BM() {
        if (getUid() == com.yy.appbase.account.b.n()) goto L5;
        ZO().d(com.yy.appbase.account.b.n(), getUid());
        ZO().c(com.yy.appbase.account.b.n(), getUid(), new l(this));
    L5:
        ZO().b(this.c).j(PageMvpContext.f(this.b).G2(), new com.yy.hiyo.user.profile.j(this));
    }

    @Override // com.yy.hiyo.user.profile.e
    public void Bo(List<com.yy.framework.core.ui.dialog.popmenu.a> r3) {
        this.mDialogLinkManager.v(r3, true, true);
    }

    @Override // com.yy.hiyo.user.profile.e
    public boolean En() {
        ProfileReportBean r0 = this.z;
        if (r0 == null) goto L6;
        Integer r1 = r0.getShowSource();
        boolean r3 = this.f998J.contains(r1);
        com.yy.base.logger.m.l("NewProfileController", "isBBsEntry showSource:%s", new Object[]{r1, Boolean.valueOf(r3)});
        return r3;
    L6:
        com.yy.base.logger.m.d("NewProfileController", "isBBsEntry without mProfileReportBean!!!!", new Object[0]);
        return false;
    }

    @Override // com.yy.hiyo.user.profile.e
    public void Eu() {
        if (com.yy.base.env.a.e() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("NewProfileController", "start to get game history", new Object[0]);
        ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).yx(this.c, new a(this));
    }

    @Override // com.yy.hiyo.user.profile.e
    public void O0() {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_SHOW_PROFILE_SHARE;
        r0.arg1 = 11;
        r0.arg2 = -1;
        r0.obj = "profile";
        if (this.f == null) goto L5;
        Bundle r1 = new Bundle();
        r1.putLong("uid", this.f.uid);
        r0.setData(r1);
    L5:
        sendMessage(r0);
    }

    @Override // com.yy.hiyo.user.profile.e
    public void OF() {
        if (com.yy.base.utils.r.e(this.p) == false) goto L5;
        return;
    L5:
        EnterParam r0 = EnterParam.of(this.p).Z(13).h0("68").e0(false).n0(this.z.getShowSource().toString()).a0(new EntryInfo(FirstEntType.BIG_PROFILE_CARD, "1", "")).V();
        r0.setExtra("follow_uid", String.valueOf(this.c));
        r0.enterUid = this.c;
        ((com.yy.hiyo.channel.base.t) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.t.class)).zd(r0);
        com.yy.hiyo.channel.base.hiido.a.a.n();
    }

    public void TO() {
    }

    @Override // com.yy.hiyo.user.profile.e
    public void Uj() {
        ((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).Gf(this.c, new com.yy.hiyo.user.profile.m(this), new com.yy.hiyo.user.profile.n(this));
    }

    @Override // com.yy.hiyo.user.profile.e
    public void Uq(boolean r5, int r6, View r7) {
        if (Build.VERSION.SDK_INT >= 23) goto L7;
        com.yy.base.logger.m.d("NewProfileController", "setDarkBar android < 6.0", new Object[0]);
        return;
    L7:
        if (this.m == false) goto L12;
        com.yy.base.logger.m.l("NewProfileController", "setDarkBar color:%d", new Object[]{Integer.valueOf(r6)});
        StatusBarManager.INSTANCE.setTranslucent(getActivity(), r5, r6, r7);
        NewProfileWindow r8 = this.a;
        if (r8 == null) goto L13;
        r8.hideNavBar(getActivity());
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.user.profile.e
    public void VA() {
        if (this.f == null) goto L5;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023793").p("function_id", "block").p("act_uid", String.valueOf(this.f.uid)));
    L5:
        ((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).l3(this.f.uid, new com.yy.hiyo.user.profile.k(this), new com.yy.hiyo.user.profile.l(this));
    }

    @Override // com.yy.hiyo.user.profile.e
    public ProfileMusicPresenterVM Vi() {
        if (this.u != null) goto L6;
        this.u = new ProfileMusicPresenterVM(this.mContext, this.c);
    L6:
        return this.u;
    }

    @Override // com.yy.hiyo.user.profile.e
    public void Zw(String r1) {
        this.p = r1;
    }

    public int aP() {
        return this.y;
    }

    @Override // com.yy.hiyo.user.profile.e
    public void d2(com.yy.hiyo.user.profile.bean.b r5) {
        if (r5 != null) goto L6;
        com.yy.base.logger.m.d("NewProfileController", "enterChannelPage error", new Object[0]);
        return;
    L6:
        EnterParam r6 = EnterParam.obtain(r5.a(), 0);
        r6.forceShowHomePage = true;
        r6.entryInfo = new EntryInfo(FirstEntType.BIG_PROFILE_CARD, "2", "");
        r6.setExtra("follow_uid", String.valueOf(this.c));
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r6;
        com.yy.framework.core.v.r().v(r0);
    }

    @Override // com.yy.hiyo.user.profile.e
    public boolean dr() {
        return this.k;
    }

    public void eP() {
        UserInfoKS r0 = this.f;
        if (r0 != null) goto L6;
        String r1 = "";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "show").p("element_id", "10006").p("gender", r1));
        this.h.a();
        this.h.d(this.f);
        this.h.d(((com.yy.hiyo.user.base.service.a) getServiceManager().U(com.yy.hiyo.user.base.service.a.class)).YL(this.c));
        UserInfoKS r2 = this.f;
        if (r2 == null) goto L14;
        h0 r3 = this.b;
        if (r3 == null) goto L14;
        r3.Hf(r2);
    L16:
        if (this.c != com.yy.appbase.account.b.n()) goto L18;
        return;
    L18:
        if (this.b == null) goto L22;
        BlacklistInfo r4 = ((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).Wk(this.c);
        this.i = r4;
        this.b.Cf(r4);
        return;
    L22:
        return;
    L14:
        com.yy.base.logger.m.w("NewProfileController", "UserInfo %s, mPage %s", new Object[]{r2, this.b});
        goto L16
    L6:
        if (r0.sex != 0) goto L8;
        r1 = "F";
        goto L9
    L8:
        r1 = "M";
        goto L9
    }

    @Override // com.yy.hiyo.user.profile.e
    public void gE() {
        sendMessage(com.yy.hiyo.user.base.e.K, -1, -1, new com.yy.hiyo.user.profile.b(this.G, this.c));
    }

    @Override // com.yy.hiyo.user.profile.e
    public long getUid() {
        return this.c;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r11) {
        super.handleMessage(r11);
        this.r = r11;
        int r0 = r11.what;
        if (r0 != com.yy.hiyo.user.base.e.z) goto L5;
    L23:
        this.s = r11;
        Object r1 = r11.obj;
        if ((r1 instanceof ProfileReportBean) == false) goto L34;
        ProfileReportBean r2 = (ProfileReportBean) r1;
        this.z = r2;
        String r3 = "1";
        if (r2.isVideoMode() == false) goto L28;
        String r4 = "1";
    L29:
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "show").p("show_source", this.z.getShowSource() + "").p("other_uid", this.z.getUid() + "").p("gid", this.z.getGid()).p("act_id", this.z.getActId()).p("room_model", r4);
        if (com.yy.appbase.account.b.n() == this.z.getUid().longValue()) goto L33;
        r3 = "2";
    L33:
        com.yy.yylite.commonbase.hiido.i.O(r5.p("subject_object_status", r3));
        com.yy.hiyo.user.base.c.a.c(this.z.getSource(), this.z.getUid().longValue());
        goto L34
    L28:
        r4 = "2";
    L34:
        this.D = false;
        if (this.a == null) goto L37;
        this.D = true;
        this.v.clear();
        this.mWindowMgr.p(false, this.a);
    L37:
        rP(r11);
        return;
    L5:
        if (r0 == com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW) goto L23;
        if (r0 != com.yy.hiyo.user.base.e.A) goto L16;
        com.yy.base.logger.m.l("NewProfileController", "close window new profile", new Object[0]);
        this.v.clear();
        Object r12 = r11.obj;
        if ((r12 instanceof Boolean) == true) goto L12;
    L14:
        this.v.clear();
        this.mWindowMgr.p(false, this.a);
        return;
    L12:
        if (((Boolean) r12).booleanValue() == false) goto L14;
        this.mWindowMgr.p(true, this.a);
        return;
    L16:
        if (r0 != com.yy.hiyo.user.base.e.B) goto L41;
        NewProfileBbsPresenter r13 = this.t;
        if (r13 == null) goto L20;
        r13.i();
    L20:
        ProfileMusicPresenterVM r14 = this.u;
        if (r14 == null) goto L42;
        r14.i(r14.e());
        return;
    L42:
        return;
    }

    @Override // com.yy.hiyo.user.profile.e
    public int kD() {
        return this.j;
    }

    @Override // com.yy.hiyo.user.profile.e
    public void lf(View r7, List<String> r8, int r9, int r10) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.size() < 1) goto L12;
        Message r0 = Message.obtain();
        Bundle r2 = new Bundle();
        r2.putLong("uid", this.c);
        r2.putInt("index", r9);
        r2.putStringArrayList("photo_list", new ArrayList(r8));
        if (r7 == null) goto L9;
        com.yy.hiyo.camera.base.b.a.e(r7);
        r2.putParcelable("view_dimension", new ViewDimension(r7));
    L9:
        r2.putBoolean("add_water_mark", true);
        r2.putInt("from_entrance", r10);
        r2.putString("watermark_nick", this.f.nick);
        r0.what = com.yy.framework.core.d.OPEN_WINDOW_PHOTO;
        r0.setData(r2);
        sendMessage(r0);
        return;
    }

    @Override // com.yy.hiyo.user.profile.e
    public void mz() {
        sendMessage(com.yy.hiyo.user.base.e.r, -1, -1, Long.valueOf(this.c));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r7) {
        super.notify(r7);
        int r0 = r7.a;
        if (r0 != com.yy.framework.core.e.s) goto L6;
    L4:
        zP(true);
        return;
    L6:
        if (r0 != com.yy.framework.core.e.i) goto L9;
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).sx(this.I);
        goto L4
    L9:
        if (r0 != com.yy.framework.core.a0.G) goto L19;
        Object r1 = r7.b;
        if (r1 != null) goto L13;
    L17:
        NO();
        return;
    L13:
        if ((r1 instanceof Boolean) == false) goto L17;
        NewProfileWindow r2 = this.a;
        if (r2 == null) goto L17;
        r2.getPager().zf(((Boolean) r7.b).booleanValue());
        goto L17
    L19:
        if (r0 != com.yy.framework.core.a0.H) goto L22;
        SO();
        return;
    L22:
        if (r0 != com.yy.framework.core.a0.R) goto L30;
        int r3 = 0;
        this.k = false;
        Object r4 = r7.b;
        if ((r4 instanceof ProfileReportBean) == false) goto L63;
        com.yy.hiyo.im.t r5 = ((com.yy.hiyo.im.r) ServiceManagerProxy.getService(com.yy.hiyo.im.r.class)).Gb(((ProfileReportBean) r4).getExtObject());
        if (r5 == null) goto L28;
        this.k = r5.c;
        r3 = r5.a;
    L28:
        sendMessage(com.yy.hiyo.user.base.e.z, r3, 1, r7.b);
        return;
    L63:
        return;
    L30:
        if (r0 != com.yy.framework.core.a0.C) goto L34;
        List<ProfileLabel> r8 = (List) r7.b;
        h0 r6 = this.b;
        if (r6 == null) goto L65;
        r6.yf(r8);
        return;
    L65:
        return;
    L34:
        int r9 = com.yy.framework.core.a0.S;
        if (r0 != r9) goto L48;
        Object r10 = r7.b;
        if ((r10 instanceof Boolean) == false) goto L46;
        boolean r11 = ((Boolean) r10).booleanValue();
        NewProfileWindow r12 = this.a;
        if (r12 == null) goto L46;
        if (r12.getPager() == null) goto L46;
        if (com.yy.appbase.account.b.n() == this.c) goto L46;
        if (r11 == false) goto L46;
        this.a.getPager().jf();
    L46:
        com.yy.framework.core.z.i().t(r9, this);
        return;
    L48:
        if (r0 != com.yy.framework.core.a0.b0) goto L55;
        Object r13 = r7.b;
        if ((r13 instanceof Integer) == false) goto L68;
        h0 r14 = this.b;
        if (r14 == null) goto L69;
        r14.Ff(((Integer) r13).intValue());
        return;
    L69:
        return;
    L68:
        return;
    L55:
        if (r0 != com.yy.hiyo.bbs.a1.a.i()) goto L71;
        h0 r15 = this.b;
        if (r15 == null) goto L72;
        r15.a--;
        r15.Af();
        return;
    L72:
        return;
    }

    @Override // com.yy.hiyo.user.profile.e
    public void onBack() {
        com.yy.base.logger.m.l("NewProfileController", "onBack", new Object[0]);
        nP(true);
    }

    @KvoMethodAnnotation(name = "postInfo", sourceClass = UserProfileData.class, thread = 1)
    public void onPostInfoUpdate(com.yy.base.event.kvo.b r2) {
        com.yy.hiyo.user.base.moduledata.a r3 = (com.yy.hiyo.user.base.moduledata.a) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.t != null) goto L8;
        return;
    L8:
        if (r3.b() == false) goto L10;
    L13:
        this.t.j();
        return;
    L10:
        if (r3.a() == null) goto L13;
        this.t.n(r3.a());
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r2) {
        super.onWindowAttach(r2);
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.G, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.H, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.C, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.S, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.b0, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.bbs.a1.a.i(), this);
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        nP(false);
        return super.onWindowBackKeyEvent();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r6) {
        super.onWindowDetach(r6);
        if (this.a != r6) goto L15;
        p r7 = new p(this);
        NewProfileWindow r0 = this.a;
        this.a = null;
        if (r0 != null) goto L7;
    L13:
        r7.run();
    L14:
        this.p = null;
        goto L15
    L7:
        if (r0.getPager() != this.b) goto L13;
        if (com.yy.base.utils.d1.l("profileWindowrecycle", 1) != 1) goto L11;
        com.yy.appbase.util.u.a.x("Profile", r7, this.b, true);
    L12:
        this.b = null;
        goto L14
    L11:
        r7.run();
    L15:
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).Zq();
        this.h.a();
        this.d = false;
        this.t = null;
        this.u = null;
        this.A = null;
        this.w = null;
        this.x = null;
        com.yy.framework.core.z.i().t(com.yy.framework.core.a0.G, this);
        com.yy.framework.core.z.i().t(com.yy.framework.core.a0.H, this);
        com.yy.framework.core.z.i().t(com.yy.framework.core.a0.C, this);
        com.yy.framework.core.z.i().t(com.yy.framework.core.a0.S, this);
        com.yy.framework.core.z.i().t(com.yy.framework.core.a0.b0, this);
        com.yy.framework.core.z.i().t(com.yy.hiyo.bbs.a1.a.i(), this);
        com.yy.hiyo.bbs.base.service.b r8 = (com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class);
        if (r8 == null) goto L18;
        r8.f3(null);
    L18:
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.user.base.f.a.b()));
        if (this.D == true) goto L22;
        this.B.clear();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r2) {
        super.onWindowHidden(r2);
        this.m = false;
        com.yy.appbase.screenshot.b r3 = this.q;
        if (r3 == null) goto L5;
        r3.C();
        this.q.z(null);
    L5:
        oP();
        vP();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r3) {
        super.onWindowShown(r3);
        this.m = true;
        this.g = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        if (this.l == false) goto L7;
        h0 r4 = this.b;
        if (r4 == null) goto L7;
        r4.rf();
        this.l = false;
    L7:
        com.yy.base.taskexecutor.u.X(new c(this), 500);
        hP();
        pP();
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.user.base.f.a.a()));
        this.F = System.currentTimeMillis();
    }

    @Override // com.yy.hiyo.user.profile.e
    public void p() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023793").p("function_id", "report").p("act_uid", String.valueOf(this.f.uid)));
        if (this.f != null) goto L5;
        return;
    L5:
        if (this.g == null) goto L10;
        com.yy.base.event.kvo.list.a<String> r0 = ((com.yy.hiyo.user.base.service.a) getServiceManager().U(com.yy.hiyo.user.base.service.a.class)).YL(this.c).getAlbumList();
        ReportOpenEvent r1 = new ReportOpenEvent(this.g.nick, r0, this.f);
        Bundle r2 = new Bundle();
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.report.base.h.b;
        r2.putSerializable(RemoteMessageConst.DATA, r1);
        r3.setData(r2);
        sendMessage(r3);
        return;
    }

    @Override // com.yy.hiyo.user.profile.e
    public void pF(RelationInfo r7) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "follow_click").p("other_uid", this.c + "").p("profile_pg_source", aP() + "").p("show_source", this.z.getShowSource() + ""));
        if (r7.isFollow() == true) goto L9;
        h0 r0 = this.b;
        if (r0 == null) goto L7;
        r0.fe(com.yy.hiyo.relation.base.follow.c.a.b("2"));
    L7:
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("profile_pg_source", aP() + "");
        r1.put("token", XO());
        r1.put("post_pg_source", WO());
        r1.put("send_post_uid", YO() + "");
        r1.put("post_id", VO());
        r1.put("post_detail_pg_source", UO());
        com.yy.hiyo.channel.base.hiido.b.h(this.c, this.o, 2, r1);
        return;
    L9:
        if (this.f == null) goto L16;
        com.yy.hiyo.channel.base.hiido.b.n(this.c, this.o, 2, XO(), WO());
        h0 r8 = this.b;
        if (r8 == null) goto L13;
        r8.uf();
    L13:
        com.yy.hiyo.channel.base.hiido.b.o(this.c, this.o, 2, XO(), WO());
        return;
    }

    @Override // com.yy.hiyo.user.profile.e
    public void q8() {
        PO();
        xP();
        Eu();
        RO();
        AP(this.d);
        dP();
        tP();
        uP();
    }

    @Override // com.yy.hiyo.user.profile.e
    public void si() {
        if (OO() == false) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "edit_click").p("other_uid", this.c + ""));
        sendMessage(com.yy.hiyo.user.base.e.f);
    }

    @Override // com.yy.hiyo.user.profile.e
    public NewProfileBbsPresenter sr() {
        if (this.t != null) goto L6;
        this.t = new NewProfileBbsPresenter(this.mContext, this.c);
    L6:
        return this.t;
    }

    @Override // com.yy.hiyo.user.profile.e
    public void wj() {
        if (OO() == false) goto L5;
        return;
    L5:
        sendMessage(com.yy.hiyo.user.base.e.t);
    }

    @Override // com.yy.hiyo.user.profile.e
    public List<GameHistoryBean> yd(List<GameHistoryBean> r8) {
        if (com.yy.base.utils.r.f(r8) == false) goto L6;
        return null;
    L6:
        ArrayList r0 = new ArrayList();
        HashMap r1 = new HashMap();
        int r3 = 0;
    L19:
        if (r3 >= r8.size()) goto L18;
        GameHistoryBean r4 = r8.get(r3);     // Catch: Exception -> L16
        if (r4 == null) goto L15;
        if (r1.containsKey(r4.gameId) == false) goto L14;
        ((GameHistoryBean) r0.get(((Integer) r1.get(r4.gameId)).intValue())).totalCount += r4.totalCount;     // Catch: Exception -> L16
        goto L15
    L14:
        r1.put(r4.gameId, Integer.valueOf(r3));     // Catch: Exception -> L16
        r0.add((GameHistoryBean) r4.clone());     // Catch: Exception -> L16
    L15:
        r3 = r3 + 1;
    L18:
        return r0;
    L16:
        e = move-exception;
        com.yy.base.logger.m.c("NewProfileController", "deduplicate error", e, new Object[0]);
        goto L18
    }
}
