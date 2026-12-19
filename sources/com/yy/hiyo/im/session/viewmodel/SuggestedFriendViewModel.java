package com.yy.hiyo.im.session.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.appbase.kvo.CheckStatus;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.model.NetCheckUpload;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.relation.base.RelationModuleData;
import common.Header;
import ikxd.apigateway.ApiGateway;
import ikxd.apigateway.GetSuggestFriendsReq;
import ikxd.apigateway.Uri;
import ikxd.apigateway.UserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class SuggestedFriendViewModel extends BizViewModel implements com.yy.hiyo.im.session.base.interfaces.f {
    private boolean f;
    private boolean g;
    private t<Integer> h;
    private t<Integer> i;
    private t<Integer> j;
    private t<List<com.yy.hiyo.im.session.base.data.h>> k;
    private l l;
    private Runnable m;
    private com.yy.location.a n;
    private final com.yy.base.event.kvo.helper.a o;

    class a implements Runnable {
        final /* synthetic */ SuggestedFriendViewModel a;

        a(SuggestedFriendViewModel r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.pf();
        }
    }

    class b implements com.yy.location.a {
        final /* synthetic */ SuggestedFriendViewModel a;

        b(SuggestedFriendViewModel r1) {
            this.a = r1;
        }

        @Override // com.yy.location.a
        public void onLocationChanged(com.yy.location.e r2, boolean r3) {
            if (r2 == null) goto L5;
            com.yy.base.logger.m.l("SuggestedFriendViewModel", "on location change", new Object[0]);
            SuggestedFriendViewModel.gf(this.a).n(1);
            return;
        }
    }

    class c implements com.yy.hiyo.im.session.interfaces.i {
        final /* synthetic */ SuggestedFriendViewModel a;

        c(SuggestedFriendViewModel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.im.session.interfaces.i
        public void a(int r3, NetCheckUpload r4) {
            com.yy.base.logger.m.l("SuggestedFriendViewModel", "onNeedUpload ,platform:%d, upload:%s", new Object[]{Integer.valueOf(r3), r4});
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.im.session.interfaces.i
        public void b(int r7, int r8) {
            if (r7 == 1) goto L5;
            if (r7 == 0) goto L44;
            if (r7 == 2) goto L22;
            if (r7 != 3) goto L44;
            if (SuggestedFriendViewModel.m785if(this.a) == null) goto L44;
            int r4 = CheckStatus.AUTH;
            if (r8 != r4) goto L37;
            boolean r5 = true;
        L38:
            if (r5 == true) goto L42;
            r4 = CheckStatus.UNAUTH;
        L42:
            if (r4 == ((Integer) SuggestedFriendViewModel.m785if(this.a).f()).intValue()) goto L44;
            SuggestedFriendViewModel.m785if(this.a).q(Integer.valueOf(r4));
            u.W(SuggestedFriendViewModel.jf(this.a));
            goto L44
        L37:
            r5 = false;
            goto L38
        L22:
            if (r8 != CheckStatus.AUTH) goto L24;
            int r6 = 1;
        L26:
            if (r6 == ((Integer) SuggestedFriendViewModel.gf(this.a).f()).intValue()) goto L44;
            if (r6 != 1) goto L44;
            if (r.o().v() == false) goto L44;
            t r9 = SuggestedFriendViewModel.gf(this.a);
        L17:
            r9.q(Integer.valueOf(r6));
            goto L44
        L24:
            r6 = 2;
        L44:
            com.yy.base.logger.m.l("SuggestedFriendViewModel", "onPermissionChange load suggested friend Data,ready:%b, hasLoadBefore:%b, plat:%d, state:%d", new Object[]{Boolean.valueOf(SuggestedFriendViewModel.kf(this.a).e()), Boolean.valueOf(SuggestedFriendViewModel.lf(this.a)), Integer.valueOf(r7), Integer.valueOf(r8)});
            if (SuggestedFriendViewModel.kf(this.a).e() == false) goto L50;
            if (SuggestedFriendViewModel.lf(this.a) == true) goto L50;
            u.W(SuggestedFriendViewModel.jf(this.a));
        L52:
            SuggestedFriendViewModel.mf(this.a, true);
            return;
        L50:
            if (SuggestedFriendViewModel.kf(this.a).g() == false) goto L54;
            com.yy.base.logger.m.l("SuggestedFriendViewModel", "all permission deny", new Object[0]);
            goto L52
        L54:
            return;
        L5:
            if (SuggestedFriendViewModel.hf(this.a) == null) goto L44;
            if (r8 != CheckStatus.AUTH) goto L9;
            boolean r10 = true;
        L10:
            if (r10 == false) goto L12;
            r6 = 1;
        L14:
            if (r6 == ((Integer) SuggestedFriendViewModel.hf(this.a).f()).intValue()) goto L44;
            if (r6 != 1) goto L44;
            r9 = SuggestedFriendViewModel.hf(this.a);
            goto L17
        L12:
            r6 = 2;
            goto L14
        L9:
            r10 = false;
            goto L10
        }

        @Override // com.yy.hiyo.im.session.interfaces.i
        public void c(int r3, boolean r4) {
            com.yy.base.logger.m.l("SuggestedFriendViewModel", "onUploadFinish:platform:%d,success:%b", new Object[]{Integer.valueOf(r3), Boolean.valueOf(r4)});
            if (r4 == false) goto L6;
            u.Y(SuggestedFriendViewModel.jf(this.a));
            u.X(SuggestedFriendViewModel.jf(this.a), 3000);
            return;
        }
    }

    class d extends com.yy.hiyo.proto.callback.d<ApiGateway> {
        final /* synthetic */ SuggestedFriendViewModel d;

        d(SuggestedFriendViewModel r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((ApiGateway) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.logger.m.l("SuggestedFriendViewModel", "requestNearby retryWhenError: " + r2 + ", reason: " + r3, new Object[0]);
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            com.yy.base.logger.m.l("SuggestedFriendViewModel", "requestNearby retryWhenTimeout: " + r3, new Object[0]);
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void m(@Nullable ApiGateway r8) {
            ArrayList r0 = new ArrayList();
            if (r8 != null) goto L5;
            return;
        L5:
            if (r8.uri != Uri.kUriGetSuggestFriendsRes) goto L31;
            List<UserInfo> r9 = r8.get_suggest_friends_res.users;
            StringBuilder r1 = new StringBuilder();
            r1.append("get find friend data from server,size:");
            if (r9 == null) goto L9;
            int r3 = r9.size();
        L10:
            r1.append(r3);
            com.yy.base.logger.m.l("SuggestedFriendViewModel", r1.toString(), new Object[0]);
            if (r9 != null) goto L13;
        L22:
            SuggestedFriendViewModel.nf(this.d).q(r0);
            return;
        L13:
            if (r9.isEmpty() == true) goto L22;
            Iterator<UserInfo> r10 = r9.iterator();
        L16:
            if (r10.hasNext() == false) goto L22;
            UserInfo r2 = r10.next();
            com.yy.appbase.kvo.a r4 = new com.yy.appbase.kvo.a();
            r4.x(r2.uid.longValue());
            r4.o(r2.avatar);
            r4.r(r2.nick);
            r4.w(r2.type.longValue());
            r4.p(r2.dist.floatValue());
            r4.s(r2.online_status.longValue());
            r4.y(r2.bHagoFriend.longValue());
            r4.n(r2.alias);
            r4.u(com.yy.base.utils.r.p(r2.sex));
            com.yy.hiyo.im.session.base.data.h r5 = new com.yy.hiyo.im.session.base.data.h(r4, ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r4.i()));
            if (r4.h() != 1) goto L21;
            if (((Integer) SuggestedFriendViewModel.hf(this.d).f()).intValue() != 1) goto L16;
        L21:
            r0.add(r5);
            goto L16
        L9:
            r3 = 0;
            goto L10
        }
    }

    public SuggestedFriendViewModel(@NonNull Application r2) {
        super(r2);
        this.h = new t();
        this.i = new t();
        this.j = new t();
        this.k = new t();
        this.m = new a(this);
        this.n = new b(this);
        this.o = new com.yy.base.event.kvo.helper.a(this);
        z.i().p(com.yy.framework.core.e.i, this);
        z.i().p(a0.D, this);
        this.h.q(2);
        this.i.q(2);
        this.j.q(Integer.valueOf(CheckStatus.UNCHECK));
    }

    static /* synthetic */ t gf(SuggestedFriendViewModel r0) {
        return r0.i;
    }

    static /* synthetic */ t hf(SuggestedFriendViewModel r0) {
        return r0.h;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    static /* synthetic */ t m785if(SuggestedFriendViewModel r0) {
        return r0.j;
    }

    static /* synthetic */ Runnable jf(SuggestedFriendViewModel r0) {
        return r0.m;
    }

    static /* synthetic */ l kf(SuggestedFriendViewModel r0) {
        return r0.l;
    }

    static /* synthetic */ boolean lf(SuggestedFriendViewModel r0) {
        return r0.f;
    }

    static /* synthetic */ boolean mf(SuggestedFriendViewModel r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ t nf(SuggestedFriendViewModel r0) {
        return r0.k;
    }

    private void qf(long r7) {
        t<List<com.yy.hiyo.im.session.base.data.h>> r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.f() == null) goto L21;
        List<com.yy.hiyo.im.session.base.data.h> r1 = this.k.f();
        if (r1.isEmpty() == true) goto L22;
        Iterator<com.yy.hiyo.im.session.base.data.h> r2 = r1.iterator();
        boolean r3 = false;
    L10:
        if (r2.hasNext() == false) goto L14;
        if (r2.next().a.i() != r7) goto L10;
        r3 = true;
        r2.remove();
    L14:
        if (r3 == false) goto L23;
        this.k.q(r1);
        return;
    L23:
        return;
    L22:
        return;
    }

    @Override // com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel
    public void Ye() {
        super.Ye();
    }

    @Override // com.yy.hiyo.im.session.viewmodel.BizViewModel
    protected void cf() {
        t<List<com.yy.hiyo.im.session.base.data.h>> r0 = this.k;
        if (r0 != null) goto L5;
    L7:
        com.yy.base.logger.m.l("SuggestedFriendViewModel", "resetWhenLogout value is clear", new Object[0]);
        this.f = false;
        this.g = false;
        this.h.q(2);
        this.i.q(2);
        com.yy.location.d.i(this.n);
        return;
    L5:
        if (r0.f() == null) goto L7;
        this.k.f().clear();
        goto L7
    }

    @Override // com.yy.hiyo.im.session.viewmodel.BizViewModel, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        if (r2.a != com.yy.framework.core.e.s) goto L8;
        l r3 = this.l;
        if (r3 == null) goto L9;
        r3.h();
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "blacklist", sourceClass = RelationModuleData.class)
    public void onBlacklistUpdate(com.yy.base.event.kvo.b r8) {
        if (KvoListHelper.b(r8) != KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert) goto L18;
        KvoListHelper.a r0 = KvoListHelper.a(r8);
        com.yy.base.event.kvo.list.a r9 = (com.yy.base.event.kvo.list.a) r8.o();
        if (com.yy.base.utils.r.f(r9) == true) goto L22;
        int r1 = r9.size();
        int r2 = r0.a;
        if (r1 >= (r0.b + r2)) goto L9;
        return;
    L9:
        if (r2 >= (r0.a + r0.b)) goto L24;
        BlacklistInfo r3 = (BlacklistInfo) r9.get(r2);
        if (r3 != null) goto L13;
        long r5 = 0;
    L15:
        if (r5 <= 0) goto L17;
        qf(r5);
    L17:
        r2 = r2 + 1;
        goto L9
    L13:
        r5 = r3.getUid();
        goto L15
    L24:
        return;
    L22:
        return;
    }

    @Override // com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel, com.yy.hiyo.im.session.viewmodel.mvvm.a
    public void onResume() {
        super.onResume();
        l r0 = this.l;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }

    @Override // com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel
    public void onWindowAttach() {
        super.onWindowAttach();
        RelationModuleData r0 = ((com.yy.hiyo.relation.base.a) af().U(com.yy.hiyo.relation.base.a.class)).M();
        this.o.d(r0);
    }

    @Override // com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel
    public void onWindowDetach() {
        u.Y(this.m);
        com.yy.location.d.i(this.n);
        this.o.a();
    }

    public void pf() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
        ArrayList r0 = new ArrayList();
        com.yy.base.logger.m.l("SuggestedFriendViewModel", "handleSuggestFriendList netWork unavailable", new Object[0]);
        this.k.q(r0);
        return;
    L6:
        this.f = true;
        com.yy.location.e r1 = com.yy.location.d.f(true);
        com.yy.location.d.i(this.n);
        float r3 = 0.0f;
        if (r1 != null) goto L9;
        com.yy.base.logger.m.l("SuggestedFriendViewModel", "nearby location null,do not load near by friends,add a lisener to watch location change", new Object[0]);
        com.yy.location.d.c(this.n);
        float r2 = 0.0f;
    L10:
        GetSuggestFriendsReq r4 = new GetSuggestFriendsReq.Builder().longitude(Float.valueOf(r3)).latitude(Float.valueOf(r2)).sex(2L).limit(30L).build();
        Header r5 = r.o().l("ikxd_apigateway_d");
        ApiGateway r6 = new ApiGateway.Builder().get_suggest_friends_req(r4).uri(Uri.kUriGetSuggestFriendsReq).header(r5).build();
        com.yy.base.logger.m.l("SuggestedFriendViewModel", "Start request suggest friends data!!!", new Object[0]);
        r.o().G(r6, new d(this));
        return;
    L9:
        r3 = (float) r1.f();
        r2 = (float) r1.e();
        goto L10
    }

    @Override // com.yy.hiyo.im.session.viewmodel.mvvm.AbstractAndroidViewModel
    public void t0() {
        super.t0();
        if (this.l != null) goto L5;
        l r0 = new l(Ze(), new c(this));
        this.l = r0;
        r0.f();
    L5:
        this.l.i();
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.f
    public t<List<com.yy.hiyo.im.session.base.data.h>> z6() {
        return this.k;
    }
}
