package com.yy.hiyo.im.session.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.hiyo.grace.v1;
import com.live.party.R;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.z;
import com.yy.hiyo.im.q;
import com.yy.hiyo.im.session.model.SearchFriend;
import com.yy.hiyo.im.session.model.y;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class SearchFriendViewModel extends BizViewModel {
    private Runnable A;
    private com.yy.appbase.ui.widget.b.a B;
    private PullToRefreshBase.k<ListView> C;
    private int f;
    private List<SearchFriend> g;
    private List<SearchFriend> h;
    private r<List<SearchFriend>> i;
    private t<List<SearchFriend>> j;
    public ObservableField<String> k;
    public ObservableBoolean l;
    public ObservableField<String> m;
    public ObservableField<String> n;
    public ObservableBoolean o;
    public ObservableBoolean p;
    private int q;
    private UserInfoKS r;
    private u<List<SearchFriend>> s;
    private u<List<SearchFriend>> t;
    private ObservableBoolean u;
    private WeakReference<PullToRefreshListView> v;
    private WeakReference<CommonStatusLayout> w;
    private FriendListViewModel x;
    private ChatSessionViewModel y;
    public ObservableBoolean z;

    class a implements INetRespCallback<com.yy.hiyo.im.session.bean.d> {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ SearchFriendViewModel c;

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.viewmodel.SearchFriendViewModel$a$a, reason: collision with other inner class name */
        class RunnableC1975a implements Runnable {
            final /* synthetic */ a a;

            RunnableC1975a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchFriendViewModel.gf(this.a.c);
                this.a.c.o.set(false);
                this.a.c.p.set(false);
            }
        }

        a(SearchFriendViewModel r1, String r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            com.yy.base.taskexecutor.u.Z(SearchFriendViewModel.kf(this.c));
            com.yy.base.taskexecutor.u.W(SearchFriendViewModel.kf(this.c));
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r7, BaseResponseBean<com.yy.hiyo.im.session.bean.d> r8, int r9) {
            com.yy.base.taskexecutor.u.Z(SearchFriendViewModel.kf(this.c));
            com.yy.base.taskexecutor.u.W(new RunnableC1975a(this));
            boolean r1 = false;
            if (r8 != null) goto L5;
        L40:
            com.yy.base.logger.m.l("SearchFriendViewModel", "search friend with nick:" + this.a + " fail! responce :" + r7, new Object[0]);
            return;
        L5:
            if (r8.isSuccess() == false) goto L40;
            if (r8.data == null) goto L40;
            StringBuilder r10 = new StringBuilder();
            r10.append("search friend with nick:");
            r10.append(this.a);
            r10.append(" success!size is ");
            com.yy.hiyo.im.session.bean.d r11 = r8.data;
            if (r11.a == null) goto L11;
            int r12 = r11.a.size();
        L12:
            r10.append(r12);
            com.yy.base.logger.m.l("SearchFriendViewModel", r10.toString(), new Object[0]);
            SearchFriendViewModel.pf(this.c, this.b);
            List r13 = r8.data.a;
            if (r13 != null) goto L15;
            r13 = new ArrayList();
        L15:
            ObservableBoolean r14 = SearchFriendViewModel.rf(this.c);
            if (r13.size() < 10) goto L18;
            r1 = true;
        L18:
            r14.set(r1);
            List r15 = new ArrayList();
            if (SearchFriendViewModel.lf(this.c) == null) goto L21;
            r15 = SearchFriendViewModel.lf(this.c).vf();
        L21:
            Iterator r16 = r13.iterator();
        L23:
            if (r16.hasNext() == false) goto L34;
            SearchFriend r0 = (SearchFriend) r16.next();
            if (r0 == null) goto L32;
            if (r0.getUid() == com.yy.appbase.account.b.n()) goto L32;
            r0.setFrom(String.valueOf(r0.getVid()));
            r0.setFromType(2);
            r0.setRelation(((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r0.getUid()));
            if (r15.contains(Long.valueOf(r0.getUid())) == false) goto L23;
            r0.setViewState(5);
        L32:
            r16.remove();
            goto L23
        L34:
            if (this.b != 0) goto L36;
            SearchFriendViewModel.sf(this.c).n(r13);
            SearchFriendViewModel.mf(this.c);
            return;
        L36:
            List r17 = (List) SearchFriendViewModel.sf(this.c).f();
            if (r17 != null) goto L39;
            r17 = new ArrayList();
        L39:
            r17.addAll(r13);
            SearchFriendViewModel.sf(this.c).n(r17);
            return;
        L11:
            r12 = 0;
            goto L12
        }
    }

    class b implements a0 {
        final /* synthetic */ SearchFriendViewModel a;

        b(SearchFriendViewModel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r5, List<UserInfoKS> r6) {
            StringBuilder r7 = new StringBuilder();
            r7.append("get user info success !:");
            if (r6 != null) goto L5;
        L7:
            String r8 = "null";
        L8:
            r7.append(r8);
            com.yy.base.logger.m.l("SearchFriendViewModel", r7.toString(), new Object[0]);
            return;
        L5:
            if (r6.isEmpty() == true) goto L7;
            r8 = "nick:" + r6.get(0).nick + " vid:" + r6.get(0).vid;
            goto L8
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    class c implements Runnable {
        final /* synthetic */ SearchFriendViewModel a;

        c(SearchFriendViewModel r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.q(this.a.Xe(), x0.k(R.string.check_network_and_retry), 0);
            SearchFriendViewModel.gf(this.a);
        }
    }

    class d implements com.yy.appbase.ui.widget.b.a {
        final /* synthetic */ SearchFriendViewModel a;

        d(SearchFriendViewModel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.widget.b.a
        public void a() {
            if (SearchFriendViewModel.hf(this.a) != 1) goto L6;
            SearchFriendViewModel r0 = this.a;
            SearchFriendViewModel.qf(r0, r0.k.get(), SearchFriendViewModel.nf(this.a) + 10);
            return;
        }

        @Override // com.yy.appbase.ui.widget.b.a
        public boolean b() {
            return SearchFriendViewModel.rf(this.a).get();
        }
    }

    class e implements PullToRefreshBase.k<ListView> {
        final /* synthetic */ SearchFriendViewModel a;

        e(SearchFriendViewModel r1) {
            this.a = r1;
        }

        @Override // com.handmark.pulltorefresh.library.PullToRefreshBase.k
        public void onRefresh(PullToRefreshBase<ListView> r3) {
            SearchFriendViewModel r4 = this.a;
            SearchFriendViewModel.qf(r4, r4.k.get(), 0);
        }
    }

    class f implements u<List<SearchFriend>> {
        final /* synthetic */ SearchFriendViewModel a;

        f(SearchFriendViewModel r1) {
            this.a = r1;
        }

        public void a(@Nullable List<SearchFriend> r3) {
            ObservableBoolean r0 = this.a.l;
            if (r3 != null) goto L5;
        L8:
            boolean r4 = true;
        L9:
            r0.set(r4);
            this.a.o.set(false);
            this.a.p.set(false);
            this.a.m.set(x0.k(R.string.no_result));
            this.a.n.set("");
            return;
        L5:
            if (r3.isEmpty() == true) goto L8;
            r4 = false;
            goto L9
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable List<SearchFriend> r1) {
            a(r1);
        }
    }

    class g extends androidx.databinding.j.a {
        final /* synthetic */ SearchFriendViewModel a;

        g(SearchFriendViewModel r1) {
            this.a = r1;
        }

        @Override // androidx.databinding.j.a
        public void a(androidx.databinding.j r3, int r4) {
            if (SearchFriendViewModel.sf(this.a) == null) goto L9;
            if (SearchFriendViewModel.sf(this.a).f() == 0) goto L9;
            if (((List) SearchFriendViewModel.sf(this.a).f()).isEmpty() == true) goto L9;
            return;
        L9:
            if (TextUtils.isEmpty(this.a.k.get()) == false) goto L24;
            boolean r5 = true;
            this.a.l.set(true);
            this.a.o.set(true);
            if (com.yy.appbase.account.b.r() == false) goto L13;
            ObservableBoolean r6 = this.a.p;
            r5 = false;
        L14:
            r6.set(r5);
            SearchFriendViewModel r7 = this.a;
            ObservableField<String> r8 = r7.m;
            String r0 = "";
            if (SearchFriendViewModel.tf(r7) == null) goto L17;
            String r9 = SearchFriendViewModel.tf(this.a).nick;
        L18:
            r8.set(r9);
            SearchFriendViewModel r10 = this.a;
            ObservableField<String> r11 = r10.n;
            if (SearchFriendViewModel.tf(r10) == null) goto L21;
            r0 = String.valueOf(SearchFriendViewModel.tf(this.a).vid);
        L21:
            r11.set(r0);
            return;
        L17:
            r9 = "";
            goto L18
        L13:
            r6 = this.a.p;
            goto L14
        }
    }

    class h implements u<List<SearchFriend>> {
        final /* synthetic */ SearchFriendViewModel a;

        h(SearchFriendViewModel r1) {
            this.a = r1;
        }

        public void a(@Nullable List<SearchFriend> r2) {
            SearchFriendViewModel.uf(this.a).clear();
            if (r2 == null) goto L5;
            SearchFriendViewModel.uf(this.a).addAll(r2);
        L5:
            SearchFriendViewModel.vf(this.a);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable List<SearchFriend> r1) {
            a(r1);
        }
    }

    class i implements u<List<SearchFriend>> {
        final /* synthetic */ SearchFriendViewModel a;

        i(SearchFriendViewModel r1) {
            this.a = r1;
        }

        public void a(@Nullable List<SearchFriend> r2) {
            SearchFriendViewModel.wf(this.a).clear();
            if (r2 == null) goto L5;
            SearchFriendViewModel.wf(this.a).addAll(r2);
        L5:
            SearchFriendViewModel.vf(this.a);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable List<SearchFriend> r1) {
            a(r1);
        }
    }

    class j implements Runnable {
        final /* synthetic */ SearchFriendViewModel a;

        j(SearchFriendViewModel r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SearchFriendViewModel.m784if(this.a) == null) goto L8;
            if (SearchFriendViewModel.m784if(this.a).get() == null) goto L8;
            ((PullToRefreshListView) SearchFriendViewModel.m784if(this.a).get()).b0();
        L8:
            if (SearchFriendViewModel.jf(this.a) != null) goto L10;
            return;
        L10:
            if (SearchFriendViewModel.jf(this.a).get() == null) goto L14;
            ((CommonStatusLayout) SearchFriendViewModel.jf(this.a).get()).hideLoading();
            return;
        }
    }

    class k implements Runnable {
        final /* synthetic */ SearchFriendViewModel a;

        k(SearchFriendViewModel r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            if (SearchFriendViewModel.m784if(this.a) != null) goto L5;
            return;
        L5:
            if (SearchFriendViewModel.m784if(this.a).get() == null) goto L9;
            ((ListView) ((PullToRefreshListView) SearchFriendViewModel.m784if(this.a).get()).getRefreshableView()).setSelection(0);
            return;
        }
    }

    public SearchFriendViewModel(@NonNull Application r3) {
        super(r3);
        this.f = 1;
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new r();
        this.j = new t();
        this.k = new ObservableField("");
        this.l = new ObservableBoolean(true);
        this.m = new ObservableField("");
        this.n = new ObservableField("");
        this.o = new ObservableBoolean(true);
        this.p = new ObservableBoolean(true);
        this.q = 0;
        this.u = new ObservableBoolean(false);
        this.z = new ObservableBoolean(false);
        this.A = new c(this);
        this.B = new d(this);
        this.C = new e(this);
        z.i().p(com.yy.hiyo.im.session.constant.b.m, this);
        z.i().p(q.l, this);
        this.j.k(new f(this));
        this.k.addOnPropertyChangedCallback(new g(this));
        this.s = new h(this);
        this.t = new i(this);
    }

    private void Cf() {
        FriendListViewModel r0 = this.x;
        if (r0 == null) goto L6;
        r0.wf();
        return;
    }

    private void Df() {
        ArrayList r0 = new ArrayList();
        if (this.g.isEmpty() == true) goto L6;
        r0.add(new y(x0.k(R.string.suggested_friends)));
        r0.addAll(this.g);
    L6:
        if (this.h.isEmpty() == true) goto L8;
        r0.add(new y(x0.k(R.string.add_friend_div)));
        r0.addAll(this.h);
    L8:
        this.i.q(r0);
    }

    private void Hf() {
        com.yy.base.taskexecutor.u.W(new j(this));
    }

    private void If() {
        com.yy.base.taskexecutor.u.W(new k(this));
    }

    private void Jf(String r9) {
        FriendListViewModel r0 = this.x;
        if (r0 != null) goto L5;
    L23:
        this.j.q(new ArrayList());
        return;
    L5:
        if (r0.wf() == null) goto L23;
        if (this.x.wf().isEmpty() == true) goto L23;
        androidx.databinding.k<com.yy.hiyo.relation.base.friend.data.a> r1 = this.x.wf();
        if (r1 != null) goto L11;
        return;
    L11:
        if (r1.isEmpty() == true) goto L35;
        ArrayList r2 = new ArrayList();
        long r3 = com.yy.appbase.account.b.n();
        Iterator<com.yy.hiyo.relation.base.friend.data.a> r4 = r1.iterator();
    L14:
        if (r4.hasNext() == false) goto L22;
        UserInfoKS r5 = r4.next().a();
        if (r5.uid == r3) goto L14;
        if (TextUtils.isEmpty(r5.nick) == true) goto L14;
        if (r5.nick.toLowerCase().contains(r9.toLowerCase()) == false) goto L14;
        SearchFriend r6 = new SearchFriend();
        r6.setUid(r5.uid);
        r6.setName(r5.nick);
        r6.setAvatarUrl(r5.avatar);
        r6.setViewState(6);
        r6.setSex(r5.sex);
        r6.setFrom(String.valueOf(r5.vid));
        r2.add(r6);
        goto L14
    L22:
        this.j.q(r2);
        return;
    }

    private void Kf(String r4, int r5) {
        if (r4 == null) goto L4;
        String r6 = r4.trim();
    L6:
        if (TextUtils.isEmpty(r6) == false) goto L8;
        return;
    L8:
        this.u.set(false);
        if (com.yy.base.utils.network.g.N(Xe()) == true) goto L11;
        ToastUtils.q(Xe(), x0.k(R.string.check_network_and_retry), 0);
    L11:
        WeakReference<CommonStatusLayout> r0 = this.w;
        if (r0 != null) goto L14;
    L16:
        com.yy.base.logger.m.l("SearchFriendViewModel", "search friend with nick:" + r6 + ", from:" + r5, new Object[0]);
        com.yy.base.taskexecutor.u.Z(this.A);
        com.yy.base.taskexecutor.u.X(this.A, 10000);
        com.yy.hiyo.im.session.base.service.e.f(r6, r5, 10, new a(this, r6, r5));
        return;
    L14:
        if (r0.get() == null) goto L16;
        this.w.get().showLoading();
        goto L16
    L4:
        r6 = "";
        goto L6
    }

    static /* synthetic */ void gf(SearchFriendViewModel r0) {
        r0.Hf();
    }

    static /* synthetic */ int hf(SearchFriendViewModel r0) {
        return r0.f;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    static /* synthetic */ WeakReference m784if(SearchFriendViewModel r0) {
        return r0.v;
    }

    static /* synthetic */ WeakReference jf(SearchFriendViewModel r0) {
        return r0.w;
    }

    static /* synthetic */ Runnable kf(SearchFriendViewModel r0) {
        return r0.A;
    }

    static /* synthetic */ FriendListViewModel lf(SearchFriendViewModel r0) {
        return r0.x;
    }

    static /* synthetic */ void mf(SearchFriendViewModel r0) {
        r0.If();
    }

    static /* synthetic */ int nf(SearchFriendViewModel r0) {
        return r0.q;
    }

    static /* synthetic */ int pf(SearchFriendViewModel r0, int r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ void qf(SearchFriendViewModel r0, String r1, int r2) {
        r0.Kf(r1, r2);
    }

    static /* synthetic */ ObservableBoolean rf(SearchFriendViewModel r0) {
        return r0.u;
    }

    static /* synthetic */ t sf(SearchFriendViewModel r0) {
        return r0.j;
    }

    static /* synthetic */ UserInfoKS tf(SearchFriendViewModel r0) {
        return r0.r;
    }

    static /* synthetic */ List uf(SearchFriendViewModel r0) {
        return r0.g;
    }

    static /* synthetic */ void vf(SearchFriendViewModel r0) {
        r0.Df();
    }

    static /* synthetic */ List wf(SearchFriendViewModel r0) {
        return r0.h;
    }

    private void yf() {
        UserInfoKS r0 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(com.yy.appbase.account.b.n(), new b(this));
        this.r = r0;
        if (r0 == null) goto L6;
        com.yy.base.event.kvo.a.c(r0, this);
        return;
    }

    public PullToRefreshBase.k<ListView> Af() {
        return this.C;
    }

    public t<List<SearchFriend>> Bf() {
        return this.j;
    }

    public void Ef(View r2) {
        this.k.set("");
    }

    public void Ff(View r6) {
        String r7 = this.k.get();
        com.yy.base.logger.m.l("SearchFriendViewModel", "searchType %d keyword %s", new Object[]{Integer.valueOf(this.f), r7});
        if (TextUtils.isEmpty(r7) == false) goto L5;
        return;
    L5:
        int r0 = this.f;
        if (r0 != 1) goto L8;
        Kf(r7, 0);
    L10:
        com.yy.base.utils.a0.a(Ze());
        this.z.set(false);
        return;
    L8:
        if (r0 != 0) goto L10;
        Jf(r7);
        goto L10
    }

    public boolean Gf(TextView r4, int r5, KeyEvent r6) {
        if (r5 != 3) goto L13;
        String r7 = r4.getText().toString().trim();
        com.yy.base.logger.m.l("SearchFriendViewModel", "searchType %d keyword %s", new Object[]{Integer.valueOf(this.f), r7});
        if (TextUtils.isEmpty(r7) == false) goto L7;
        return true;
    L7:
        int r8 = this.f;
        if (r8 != 1) goto L10;
        Kf(r7, 0);
    L12:
        com.yy.base.utils.a0.a(Ze());
        this.z.set(false);
        goto L13
    L10:
        if (r8 != 0) goto L12;
        Jf(r7);
    L13:
        return true;
    }

    public void Lf(FriendListViewModel r1) {
        this.x = r1;
    }

    public void Mf(PullToRefreshListView r2) {
        this.v = new WeakReference(r2);
    }

    public void Nf(CommonStatusLayout r2) {
        this.w = new WeakReference(r2);
    }

    @Override // com.yy.hiyo.im.session.viewmodel.BizViewModel, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r3) {
        super.notify(r3);
        int r0 = r3.a;
        int r1 = com.yy.hiyo.im.session.constant.b.m;
        if (r0 == r1) goto L5;
        if (r0 == r1) goto L5;
        return;
    L5:
        boolean r2 = true;
        this.f = 1;
        Object r4 = r3.b;
        if ((r4 instanceof Integer) == false) goto L8;
        this.f = ((Integer) r4).intValue();
    L8:
        ObservableBoolean r5 = this.u;
        if (this.f == 1) goto L12;
        r2 = false;
    L12:
        r5.set(r2);
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class)
    public void onNickEvent(com.yy.base.event.kvo.b r2) {
        UserInfoKS r3 = this.r;
        if (r3 == null) goto L6;
        this.m.set(r3.nick);
        return;
    }

    @KvoMethodAnnotation(name = "vid", sourceClass = UserInfoKS.class)
    public void onVidEvent(com.yy.base.event.kvo.b r4) {
        UserInfoKS r5 = this.r;
        if (r5 == null) goto L6;
        this.n.set(String.valueOf(r5.vid));
        return;
    }

    @Override // com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel
    public void onWindowAttach() {
        super.onWindowAttach();
        this.o.set(true);
        if (com.yy.appbase.account.b.r() == true) goto L5;
        this.p.set(true);
    L6:
        ChatSessionViewModel r0 = this.y;
        if (r0 != null) goto L14;
    L12:
        Cf();
        yf();
        return;
    L14:
        this.i.r(r0.Lf(), this.s);     // Catch: Exception -> L10
        this.i.r(this.y.Gf(), this.t);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.yy.base.logger.m.l("SearchFriendViewModel", "onWindowAttach ex: %s", new Object[]{e});
        goto L12
    L5:
        this.p.set(false);
        goto L6
    }

    @Override // com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel
    public void onWindowDetach() {
        super.onWindowDetach();
        this.k.set("");
        this.j.q(new ArrayList());
        this.i.o(this.t);     // Catch: Exception -> L5
        this.i.o(this.s);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.l("SearchFriendViewModel", "onWindowDetach ex: %s", new Object[]{e});
    }

    public void xf(CharSequence r1, int r2, int r3, int r4) {
        this.k.set(r1.toString());
        this.z.set(!TextUtils.isEmpty(r1));
    }

    public com.yy.appbase.ui.widget.b.a zf() {
        return this.B;
    }
}
