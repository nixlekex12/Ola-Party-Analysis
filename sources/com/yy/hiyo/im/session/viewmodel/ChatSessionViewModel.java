package com.yy.hiyo.im.session.viewmodel;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.kvo.CheckStatus;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvo.moduledata.PlatformPermissionModuleData;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.push.tips.PushPermissionTipManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.g1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.im.q;
import com.yy.hiyo.im.session.ImModuleData;
import com.yy.hiyo.im.session.model.ChannelEntranceSession;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.model.SearchFriend;
import com.yy.hiyo.im.session.model.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.bbs.srv.mgr.PostsNotice;
import net.ihago.room.srv.follow.EPath;

/* JADX INFO: loaded from: classes8.dex */
public class ChatSessionViewModel extends BizViewModel {
    public static final int B = 0;
    public static final int C = 0;
    public static long D;
    private com.yy.hiyo.login.base.b A;
    private CheckStatus f;
    private CheckStatus g;
    private n h;
    private PostsNotice i;
    private final t<List<ChatSession>> j;
    private final t<List<ChatSession>> k;
    private t<List<SearchFriend>> l;
    private t<List<SearchFriend>> m;
    private t<Integer> n;
    private t<Integer> o;
    private t<Integer> p;
    private t<Integer> q;
    private r<o> r;
    public ObservableField<Boolean> s;
    public ObservableField<Boolean> t;
    public ObservableBoolean u;
    private long v;
    public ObservableField<String> w;
    private com.yy.base.taskexecutor.j x;
    private boolean y;
    private com.yy.base.taskexecutor.g z;

    class a implements com.yy.hiyo.im.session.base.callback.c {
        final /* synthetic */ ChatSessionViewModel a;

        a(ChatSessionViewModel r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c() {
            d();
        }

        private static /* synthetic */ void d() {
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_get_facebook_friend_error), 0);
        }

        @Override // com.yy.hiyo.im.session.base.callback.b
        public void a(List<UserInfoKS> r7, List<Long> r8) {
            StringBuilder r9 = new StringBuilder();
            r9.append("get facebook friendlist success, size is ");
            if (r7 == null) goto L5;
            int r1 = r7.size();
        L6:
            r9.append(r1);
            com.yy.base.logger.m.l("ChatSessionViewModel", r9.toString(), new Object[0]);
            if (r7 != null) goto L9;
            return;
        L9:
            if (r7.isEmpty() == true) goto L29;
            ArrayList r10 = new ArrayList();
            Iterator<UserInfoKS> r11 = r7.iterator();
        L12:
            if (r11.hasNext() == false) goto L19;
            UserInfoKS r0 = r11.next();
            if (r0 == null) goto L12;
            if (r0.ver == 0) goto L12;
            SearchFriend r2 = new SearchFriend();
            r2.setAvatarUrl(r0.avatar);
            r2.setName(r0.nick);
            r2.setUid(r0.uid);
            r2.setFacebookTag(true);
            r2.setAddress(r0.lastLoginLocation);
            r2.setSex(r0.sex);
            r2.setFromType(3);
            r10.add(r2);
            goto L12
        L19:
            ChatSessionViewModel.qf(this.a).n(r10);
            return;
        L29:
            return;
        L5:
            r1 = 0;
            goto L6
        }

        @Override // com.yy.hiyo.im.session.base.callback.c
        public void b(List<Long> r1) {
        }

        @Override // com.yy.hiyo.im.session.base.callback.b
        public void onError(int r3, String r4) {
            if (r3 != 101) goto L5;
            ChatSessionViewModel.rf(this.a).n(4);
            return;
        L5:
            u.W(new com.yy.hiyo.im.session.viewmodel.g());
            com.yy.base.logger.m.l("ChatSessionViewModel", "handleFacebookFriendList error code =%d,msg=%s", new Object[]{Integer.valueOf(r3), r4});
        }
    }

    class b implements Runnable {
        final /* synthetic */ ChatSessionViewModel a;

        b(ChatSessionViewModel r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatSessionViewModel.sf(this.a).q(new ArrayList());
            ChatSessionViewModel.tf(this.a).q(new ArrayList());
            ChatSessionViewModel.qf(this.a).q(new ArrayList());
            ChatSessionViewModel.uf(this.a).q(new ArrayList());
            ChatSessionViewModel.rf(this.a).q(1);
            ChatSessionViewModel.vf(this.a).q(0);
            ChatSessionViewModel.wf(this.a).q(1);
            ChatSessionViewModel.mf(this.a).a();
        }
    }

    class c implements com.yy.hiyo.login.base.b {
        final /* synthetic */ ChatSessionViewModel a;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (ChatSessionViewModel.nf(this.a.a) == null) goto L5;
                ChatSessionViewModel.nf(this.a.a).a();
            L5:
                ToastUtils.m(com.yy.base.g.b, R.string.bind_fb_success, 1);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "fb_guide_success"));
            }
        }

        class b implements Runnable {
            final /* synthetic */ c a;

            b(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                ToastUtils.m(com.yy.base.g.b, R.string.fb_bind_cancel, 1);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel$c$c, reason: collision with other inner class name */
        class RunnableC1974c implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ c b;

            RunnableC1974c(c r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                int r0 = this.a;
                if (r0 != 20410) goto L7;
                Context r1 = com.yy.base.g.b;
                int r2 = R.string.fb_err_no_phone_login;
            L5:
                ToastUtils.q(r1, x0.k(r2), 1);
                return;
            L7:
                if (r0 != 20413) goto L10;
                r1 = com.yy.base.g.b;
                r2 = R.string.fb_err_account_has_bind_other_phone;
                goto L5
            L10:
                if (r0 != 20412) goto L13;
                r1 = com.yy.base.g.b;
                r2 = R.string.fb_err_phone_has_bind_other_account;
                goto L5
            L13:
                if (r0 != 20422) goto L15;
                r1 = com.yy.base.g.b;
                r2 = R.string.bind_fail_fb_has_been_used;
                goto L5
            L15:
                r1 = com.yy.base.g.b;
                r2 = R.string.fb_connect_fail;
                goto L5
            }
        }

        c(ChatSessionViewModel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.base.b
        public void a(int r1, Exception r2) {
            u.W(new RunnableC1974c(this, r1));
        }

        @Override // com.yy.hiyo.login.base.b
        public void onCancel() {
            u.W(new b(this));
        }

        @Override // com.yy.hiyo.login.base.b
        public void onSuccess() {
            u.W(new a(this));
        }
    }

    class d implements com.yy.hiyo.im.session.base.utils.b.d {
        final /* synthetic */ ChatSessionViewModel a;

        class a implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ d b;

            a(d r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (ChatSessionViewModel.pf(this.b.a) == null) goto L10;
                t r0 = ChatSessionViewModel.pf(this.b.a);
                if (this.a == false) goto L7;
                int r1 = 2;
            L8:
                r0.q(Integer.valueOf(r1));
                return;
            L7:
                r1 = 1;
                goto L8
            }
        }

        d(ChatSessionViewModel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.im.session.base.utils.b.d
        public void a(boolean r2) {
            u.W(new a(this, r2));
        }
    }

    class e implements com.yy.appbase.kvomodule.e.a {
        final /* synthetic */ ChatSessionViewModel a;

        e(ChatSessionViewModel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.kvomodule.e.a
        public void a() {
            ChatSessionViewModel.kf(this.a);
        }
    }

    class f implements androidx.lifecycle.u<Integer> {
        final /* synthetic */ ChatSessionViewModel a;

        f(ChatSessionViewModel r1) {
            this.a = r1;
        }

        public void a(@Nullable Integer r1) {
            ChatSessionViewModel.lf(this.a);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Integer r1) {
            a(r1);
        }
    }

    class g implements androidx.lifecycle.u<Integer> {
        final /* synthetic */ ChatSessionViewModel a;

        g(ChatSessionViewModel r1) {
            this.a = r1;
        }

        public void a(@Nullable Integer r1) {
            ChatSessionViewModel.lf(this.a);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Integer r1) {
            a(r1);
        }
    }

    class h implements androidx.lifecycle.u<Integer> {
        final /* synthetic */ ChatSessionViewModel a;

        h(ChatSessionViewModel r1) {
            this.a = r1;
        }

        public void a(@Nullable Integer r1) {
            ChatSessionViewModel.lf(this.a);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Integer r1) {
            a(r1);
        }
    }

    class i implements androidx.lifecycle.u<Integer> {
        final /* synthetic */ ChatSessionViewModel a;

        i(ChatSessionViewModel r1) {
            this.a = r1;
        }

        public void a(@Nullable Integer r3) {
            com.yy.base.logger.m.d("vanda", "mSessionDataState mZaloState = " + r3, new Object[0]);
            ChatSessionViewModel.lf(this.a);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Integer r1) {
            a(r1);
        }
    }

    class j implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ ChatSessionViewModel b;

        j(ChatSessionViewModel r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            t r0 = ChatSessionViewModel.wf(this.b);
            if (com.yy.base.utils.r.f(this.a) == false) goto L5;
            int r1 = 1;
        L6:
            r0.n(Integer.valueOf(r1));
            if (this.a == null) goto L44;
            ArrayList r2 = new ArrayList(this.a.size());
            ArrayList r3 = new ArrayList();
            Iterator r4 = this.a.iterator();
        L10:
            if (r4.hasNext() == false) goto L24;
            ChatSession r5 = (ChatSession) r4.next();
            if (r5.L() == true) goto L10;
            r2.add(r5);
            if ((r5 instanceof e0) == false) goto L20;
            if (SystemUtils.r(r5.getUid()) == true) goto L20;
            r3.add(r5);
        L20:
            if ((r5 instanceof ChannelEntranceSession) == false) goto L10;
            ChannelEntranceSession r6 = (ChannelEntranceSession) r5;
            if (r6.t() == false) goto L10;
            r3.add(0, r6);
            goto L10
        L24:
            ChatSessionViewModel.sf(this.b).n(r2);
            if ((com.yy.base.utils.r.n(r3) instanceof ChannelEntranceSession) == true) goto L29;
            MyJoinChannelItem r7 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).Hy();
            if (r7 == null) goto L29;
            com.yy.hiyo.im.session.model.e r8 = new com.yy.hiyo.im.session.model.e();
            r8.b(r7);
            r3.add(0, new ChannelEntranceSession(r8));
        L29:
            ChatSessionViewModel.tf(this.b).n(r3);
            return;
        L44:
            return;
        L5:
            r1 = 2;
            goto L6
        }
    }

    class k implements com.yy.hiyo.im.session.base.utils.b.d {
        final /* synthetic */ ChatSessionViewModel a;

        class a implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ k b;

            a(k r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (ChatSessionViewModel.pf(this.b.a) == null) goto L10;
                t r0 = ChatSessionViewModel.pf(this.b.a);
                if (this.a == false) goto L7;
                int r1 = 2;
            L8:
                r0.q(Integer.valueOf(r1));
                return;
            L7:
                r1 = 1;
                goto L8
            }
        }

        k(ChatSessionViewModel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.im.session.base.utils.b.d
        public void a(boolean r2) {
            u.W(new a(this, r2));
        }
    }

    class l implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ m a;
        final /* synthetic */ ChatSessionViewModel b;

        l(ChatSessionViewModel r1, m r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r1) {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r2) {
            if (ChatSessionViewModel.pf(this.b) == null) goto L5;
            ChatSessionViewModel.pf(this.b).n(2);
        L5:
            m r3 = this.a;
            if (r3 == null) goto L9;
            r3.a();
            return;
        }
    }

    public interface m {
        void a();
    }

    public interface n {
        void a();
    }

    public static class o {
        public int a;
        public int b;
        public int c;
        public int d;

        public o(int r1, int r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public String toString() {
            return "SessionDataState{mFbState=" + this.a + ", mSessionState=" + this.b + ", mContactState=" + this.c + ", mZaloState=" + this.d + '}';
        }
    }

    static {
        B = CheckStatus.UNAUTH;
        C = CheckStatus.AUTH;
    }

    public ChatSessionViewModel(@NonNull Application r5) {
        super(r5);
        this.j = new t();
        this.k = new t();
        this.l = new t();
        this.m = new t();
        this.n = new t();
        this.o = new t();
        this.p = new r();
        this.q = new r();
        this.r = new r();
        Boolean r0 = Boolean.FALSE;
        this.s = new ObservableField(r0);
        this.t = new ObservableField(r0);
        this.u = new ObservableBoolean(true);
        this.v = 0;
        this.w = new ObservableField(x0.k(R.string.chat_tips2));
        this.x = u.k();
        this.y = false;
        this.z = u.h(2000, true);
        this.A = new c(this);
        z.i().p(q.k, this);
        this.n.q(1);
        this.q.q(0);
        this.o.q(0);
        this.p.q(0);
        if (com.yy.appbase.kvomodule.e.o() == false) goto L5;
        Hf();
    L6:
        this.n.k(new com.yy.hiyo.im.session.viewmodel.b(this));
        this.r.r(this.o, new f(this));
        this.r.r(this.n, new g(this));
        this.r.r(this.p, new h(this));
        this.r.r(this.q, new i(this));
        Tf();
        Sf();
        Zf();
        return;
    L5:
        com.yy.appbase.kvomodule.e.a(new e(this));
        goto L6
    }

    private void Af() {
        com.yy.base.event.kvo.e r0 = com.yy.appbase.kvomodule.e.k(com.yy.appbase.kvomodule.module.b.class);
        if ((r0 instanceof PlatformPermissionModuleData) == false) goto L6;
        CheckStatus r1 = ((PlatformPermissionModuleData) r0).facebookState;
        this.f = r1;
        com.yy.base.event.kvo.a.h(r1, this, "onFacebookPermissionChange");
        com.yy.base.event.kvo.a.a(this.f, this, "onFacebookPermissionChange");
        Bf();
        return;
    }

    private void Bf() {
        if (this.f == null) goto L6;
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).Y(this.f.permissionState);
        return;
    }

    private void Cf() {
        final Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.im.m.z;
        if (com.yy.appbase.account.b.r() == false) goto L6;
        v.r().v(r0);
        return;
    L6:
        final Runnable r1 = new com.yy.hiyo.im.session.viewmodel.c(r0);
        if (com.yy.appbase.kvomodule.e.o() == false) goto L9;
        r1.run();
        return;
    L9:
        com.yy.appbase.kvomodule.e.a(new com.yy.hiyo.im.session.viewmodel.d(r1));
    }

    private void Df() {
        com.yy.base.event.kvo.e r0 = com.yy.appbase.kvomodule.e.k(com.yy.appbase.kvomodule.module.b.class);
        if ((r0 instanceof PlatformPermissionModuleData) == false) goto L6;
        CheckStatus r1 = ((PlatformPermissionModuleData) r0).zaloState;
        this.g = r1;
        com.yy.base.event.kvo.a.h(r1, this, "onZaloPermissionChange");
        com.yy.base.event.kvo.a.a(this.g, this, "onZaloPermissionChange");
        Ef();
        return;
    }

    private void Ef() {
        if (this.g == null) goto L6;
        ((com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class)).Y(this.g.permissionState);
        return;
    }

    private void Hf() {
        ImModule r0 = (ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class);
        if (r0 == null) goto L6;
        r0.f0().k(new com.yy.hiyo.im.session.viewmodel.f(this));
        return;
    }

    private SharedPreferences Kf() {
        return g1.a.e(Xe(), "chats", 0);
    }

    private void Pf(SearchFriend r1) {
    }

    private void Qf() {
        ((com.yy.hiyo.im.session.base.service.b) af().U(com.yy.hiyo.im.session.base.service.b.class)).a5(new a(this));
    }

    private void Sf() {
        boolean r0 = Kf().getBoolean("key_can_show_add_friends", false);
        this.t.set(Boolean.valueOf(r0));
    }

    private void Tf() {
        if (Kf().getLong("contact_close_timemillis", 0) <= (System.currentTimeMillis() - 604800000)) goto L5;
        boolean r0 = true;
    L6:
        this.s.set(Boolean.valueOf(r0));
        return;
    L5:
        r0 = false;
        goto L6
    }

    private static /* synthetic */ void Uf(Message r1) {
        ImModuleData r0 = (ImModuleData) com.yy.appbase.kvomodule.e.k(ImModule.class);
        if (r0 == null) goto L6;
        r1.obj = Integer.valueOf(r0.mNormalSessionUnread.getCount());
        v.r().v(r1);
        return;
    }

    private /* synthetic */ void Vf(List r3) {
        this.z.execute(new j(this, r3));
    }

    private /* synthetic */ void Wf(Integer r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.intValue() != 3) goto L11;
        if (com.yy.base.g.r == false) goto L9;
        Qf();
        return;
    L9:
        u.X(new com.yy.hiyo.im.session.viewmodel.e(this), 10000);
        return;
    L11:
        if (r3.intValue() != 2) goto L13;
    L14:
        this.l.q(new ArrayList());
        return;
    L13:
        if (r3.intValue() == 4) goto L14;
    }

    private void Zf() {
        EmojiManager.INSTANCE.init();
    }

    private boolean ag() {
        long r0 = com.yy.appbase.account.b.f().getLong("suggestedFriend_nextOpenData", 0);
        this.v = r0;
        if (r0 > System.currentTimeMillis()) goto L6;
        return true;
    L6:
        return false;
    }

    private void bg() {
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("add_friend"));
        PushPermissionTipManager r0 = PushPermissionTipManager.a;
        PushPermissionTipManager.e(PushPermissionTipManager.Source.ADD_FRIEND);
    }

    private void cg() {
        if (Ze() != null) goto L5;
        return;
    L5:
        com.yy.hiyo.im.session.base.utils.b.e(Ze(), new k(this));
    }

    private void dg(SearchFriend r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).Bd(r8.getUid(), EPath.PATH_OLD_FRIENDS.getValue(), null, null);
        bg();
    }

    private void eg(com.yy.hiyo.im.session.base.data.h r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).Bd(r8.a.i(), EPath.PATH_OLD_FRIENDS.getValue(), null, null);
        bg();
    }

    public static /* synthetic */ void gf(Message r0) {
        Uf(r0);
    }

    public static /* synthetic */ void hf(ChatSessionViewModel r0, List r1) {
        r0.Vf(r1);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public static /* synthetic */ void m782if(ChatSessionViewModel r0) {
        r0.Qf();
    }

    public static /* synthetic */ void jf(ChatSessionViewModel r0, Integer r1) {
        r0.Wf(r1);
    }

    static /* synthetic */ void kf(ChatSessionViewModel r0) {
        r0.Hf();
    }

    static /* synthetic */ void lf(ChatSessionViewModel r0) {
        r0.yf();
    }

    static /* synthetic */ com.yy.base.taskexecutor.g mf(ChatSessionViewModel r0) {
        return r0.z;
    }

    static /* synthetic */ n nf(ChatSessionViewModel r0) {
        return r0.h;
    }

    static /* synthetic */ t pf(ChatSessionViewModel r0) {
        return r0.p;
    }

    static /* synthetic */ t qf(ChatSessionViewModel r0) {
        return r0.l;
    }

    static /* synthetic */ t rf(ChatSessionViewModel r0) {
        return r0.n;
    }

    static /* synthetic */ t sf(ChatSessionViewModel r0) {
        return r0.j;
    }

    static /* synthetic */ t tf(ChatSessionViewModel r0) {
        return r0.k;
    }

    static /* synthetic */ t uf(ChatSessionViewModel r0) {
        return r0.m;
    }

    static /* synthetic */ t vf(ChatSessionViewModel r0) {
        return r0.q;
    }

    static /* synthetic */ t wf(ChatSessionViewModel r0) {
        return r0.o;
    }

    private void yf() {
        o r0 = this.r.f();
        if (r0 != null) goto L5;
    L12:
        this.w.set(x0.k(R.string.chat_contact_tips2));
        o r1 = new o(this.n.f().intValue(), this.o.f().intValue(), this.p.f().intValue(), this.q.f().intValue());
        com.yy.base.logger.m.l("vanda", "changeState sessionDataState = " + r1, new Object[0]);
        this.r.q(r1);
        return;
    L5:
        if (r0.a != this.n.f().intValue()) goto L12;
        if (r0.b != this.o.f().intValue()) goto L12;
        if (r0.d != this.q.f().intValue()) goto L12;
        if (r0.c != this.p.f().intValue()) goto L12;
    }

    private void zf() {
        if (Ze() == null) goto L6;
        com.yy.hiyo.im.session.base.utils.b.e(Ze(), new d(this));
        return;
    }

    public t<List<ChatSession>> Ff() {
        return this.j;
    }

    public t<List<SearchFriend>> Gf() {
        return this.m;
    }

    public t<List<ChatSession>> If() {
        return this.k;
    }

    public t<o> Jf() {
        return this.r;
    }

    public t<List<SearchFriend>> Lf() {
        return this.l;
    }

    public void Mf(View r2) {
        v.r().a(com.yy.hiyo.relation.base.addfriend.a.b);
    }

    public void Nf(View r2) {
        Of(r2, null);
    }

    public void Of(View r3, m r4) {
        com.yy.base.logger.m.o();
        if (com.yy.hiyo.login.base.utils.a.a(32) == false) goto L6;
        return;
    L6:
        if (Ze() != null) goto L8;
        return;
    L8:
        com.yy.appbase.permission.helper.e.E(Ze(), new l(this, r4));
        if (r3.getId() != R.id.tv_func) goto L11;
        String r5 = "1";
    L12:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024335").p("function_id", "contact_click").p("ent_id", r5));
        return;
    L11:
        r5 = "4";
        goto L12
    }

    public void Rf(SearchFriend r4) {
        if (r4.getViewState() != 0) goto L10;
        if (((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).Wk(r4.getUid()).getBlacked() == false) goto L8;
        ToastUtils.q(Ze(), x0.k(R.string.im_add_black_tips), 0);
        return;
    L8:
        dg(r4);
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("Add_Friend_Request"));
        return;
    L10:
        if (r4.getViewState() != 2) goto L13;
        Pf(r4);
        return;
    L13:
        if (r4.getViewState() != 4) goto L18;
        v.r().a(com.yy.hiyo.relation.base.addfriend.a.b);
        return;
    }

    public void Xf(View r3) {
        SharedPreferences.Editor r4 = Kf().edit();
        r4.putBoolean("key_can_show_add_friends", true);
        r4.apply();
        this.t.set(Boolean.TRUE);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024335").p("function_id", "add_friends_delete_click"));
    }

    @Override // com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel
    public void Ye() {
        super.Ye();
        this.y = false;
        CheckStatus r0 = this.f;
        if (r0 == null) goto L5;
        com.yy.base.event.kvo.a.h(r0, this, "onFacebookPermissionChange");
    L5:
        CheckStatus r1 = this.g;
        if (r1 == null) goto L9;
        com.yy.base.event.kvo.a.h(r1, this, "onZaloPermissionChange");
        return;
    }

    public void Yf(View r4) {
        Kf().getLong("contact_close_timemillis", 0);
        SharedPreferences.Editor r5 = Kf().edit();
        r5.putLong("contact_close_timemillis", System.currentTimeMillis());
        r5.apply();
        this.s.set(Boolean.TRUE);
    }

    @Override // com.yy.hiyo.im.session.viewmodel.BizViewModel
    protected void cf() {
        super.cf();
        com.yy.base.logger.m.l("ChatSessionViewModel", "resetWhenLogout", new Object[0]);
        u.X(new b(this), 100);
    }

    public void fg(PostsNotice r5) {
        this.i = r5;
        o r6 = new o(this.n.f().intValue(), this.o.f().intValue(), this.p.f().intValue(), this.q.f().intValue());
        this.r.q(r6);
    }

    @Override // com.yy.hiyo.im.session.viewmodel.BizViewModel, com.yy.framework.core.t
    public void notify(y r5) {
        super.notify(r5);
        if (r5 != null) goto L5;
        return;
    L5:
        int r0 = r5.a;
        int r1 = q.k;
        if (r0 != r1) goto L10;
        Object r2 = r5.b;
        if ((r2 instanceof SearchFriend) == false) goto L10;
        Rf((SearchFriend) r2);
        return;
    L10:
        if (r0 != r1) goto L16;
        Object r6 = r5.b;
        if ((r6 instanceof com.yy.hiyo.im.session.base.data.h) == false) goto L17;
        eg((com.yy.hiyo.im.session.base.data.h) r6);
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("Add_Friend_Request"));
        return;
    L17:
        return;
    }

    @KvoMethodAnnotation(name = "permissionState", sourceClass = CheckStatus.class, thread = 1)
    public void onFacebookPermissionChange(com.yy.base.event.kvo.b r4) {
        CheckStatus r5 = this.f;
        if (r5 == null) goto L18;
        int r6 = r5.permissionState;
        if (r6 == CheckStatus.UNCHECK) goto L20;
        int r0 = 1;
        com.yy.base.logger.m.l("ChatSessionViewModel", "onFacebookPermissionChange state: %s", new Object[]{Integer.valueOf(r6)});
        int r7 = this.f.permissionState;
        if (r7 != CheckStatus.EXPIRE) goto L12;
        t<Integer> r8 = this.n;
        r0 = 4;
    L10:
        r8.q(Integer.valueOf(r0));
        return;
    L12:
        if (r7 != CheckStatus.UNAUTH) goto L15;
        r8 = this.n;
        r0 = 2;
        goto L10
    L15:
        if (r7 != CheckStatus.AUTH) goto L17;
        r8 = this.n;
        r0 = 3;
        goto L10
    L17:
        r8 = this.n;
        goto L10
    L20:
        return;
    }

    @Override // com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel, com.yy.hiyo.im.session.viewmodel.mvvm.a
    public void onResume() {
        super.onResume();
        if (this.y == false) goto L6;
        cg();
        return;
    }

    @Override // com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel
    public void onWindowAttach() {
        super.onWindowAttach();
        this.u.set(ag());
    }

    @KvoMethodAnnotation(name = "permissionState", sourceClass = CheckStatus.class, thread = 1)
    public void onZaloPermissionChange(com.yy.base.event.kvo.b r4) {
        CheckStatus r5 = this.g;
        if (r5 == null) goto L16;
        int r6 = r5.permissionState;
        if (r6 == CheckStatus.UNCHECK) goto L18;
        com.yy.base.logger.m.l("ChatSessionViewModel", "onZaloPermissionChange state: %s", new Object[]{Integer.valueOf(r6)});
        int r7 = this.g.permissionState;
        if (r7 != CheckStatus.UNAUTH) goto L13;
        t<Integer> r8 = this.q;
        int r0 = B;
    L10:
        int r1 = Integer.valueOf(r0);
    L11:
        r8.q(r1);
        return;
    L13:
        if (r7 != CheckStatus.AUTH) goto L15;
        r8 = this.q;
        r0 = C;
        goto L10
    L15:
        r8 = this.q;
        r1 = 0;
        goto L11
    L18:
        return;
    }

    @Override // com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel
    public void t0() {
        super.t0();
        this.y = true;
        Cf();
        Df();
        Af();
        zf();
    }

    public void xf(View r3) {
        v.r().a(com.yy.hiyo.relation.base.addfriend.a.b);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024335").p("function_id", "add_friends_click"));
    }
}
