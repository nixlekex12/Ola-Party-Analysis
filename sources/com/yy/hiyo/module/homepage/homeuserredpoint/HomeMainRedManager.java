package com.yy.hiyo.module.homepage.homeuserredpoint;

import android.text.TextUtils;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.d0;
import com.yy.appbase.service.g0;
import com.yy.appbase.socialmdeia.SocialMediaInfo;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.user.interest.InterestLabelSP;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class HomeMainRedManager extends RedManager implements t {
    private com.yy.hiyo.module.homepage.homeuserredpoint.a mCoinsMallRedPointHandler;
    private com.yy.hiyo.module.homepage.homeuserredpoint.a mInterestLabelRedPointHandler;
    private com.yy.hiyo.module.homepage.homeuserredpoint.a mRecommendDiscoverHandler;
    private com.yy.hiyo.module.homepage.homeuserredpoint.a mSocialMediaHandler;
    private com.yy.hiyo.module.homepage.homeuserredpoint.a mUpdateProfileHandler;
    private com.yy.hiyo.module.homepage.homeuserredpoint.a mUserLevelHandler;

    class a extends com.yy.hiyo.module.homepage.homeuserredpoint.a {
        final /* synthetic */ HomeMainRedManager c;

        a(HomeMainRedManager r1) {
            this.c = r1;
        }

        @Override // com.yy.hiyo.module.homepage.homeuserredpoint.a
        public void b() {
            HomeMainRedManager.access$000(this.c);
        }
    }

    class b extends com.yy.hiyo.module.homepage.homeuserredpoint.a {
        final /* synthetic */ HomeMainRedManager c;

        b(HomeMainRedManager r1) {
            this.c = r1;
        }

        @Override // com.yy.hiyo.module.homepage.homeuserredpoint.a
        public void b() {
            boolean r0 = d1.g("key_user_tab_red_point", false);
            HomeMainRedManager.access$100(this.c).d(r0);
        }
    }

    class c extends com.yy.hiyo.module.homepage.homeuserredpoint.a {
        final /* synthetic */ HomeMainRedManager c;

        c(HomeMainRedManager r1) {
            this.c = r1;
        }

        @Override // com.yy.hiyo.module.homepage.homeuserredpoint.a
        public void b() {
            HomeMainRedManager.access$200(this.c).d(d1.g("social_media_home_red_point" + com.yy.appbase.account.b.n(), false));
        }
    }

    class d extends com.yy.hiyo.module.homepage.homeuserredpoint.a {
        final /* synthetic */ HomeMainRedManager c;

        d(HomeMainRedManager r1) {
            this.c = r1;
        }

        @Override // com.yy.hiyo.module.homepage.homeuserredpoint.a
        public void b() {
            com.yy.hiyo.module.homepage.homeuserredpoint.a r0 = HomeMainRedManager.access$300(this.c);
            if (((com.yy.hiyo.user.interest.a) ServiceManagerProxy.getService(com.yy.hiyo.user.interest.a.class)).Ek() == true) goto L5;
        L7:
            boolean r1 = false;
        L8:
            r0.d(r1);
            return;
        L5:
            if (InterestLabelSP.a.d() == true) goto L7;
            r1 = true;
            goto L8
        }
    }

    class e extends com.yy.hiyo.module.homepage.homeuserredpoint.a {
        final /* synthetic */ HomeMainRedManager c;

        e(HomeMainRedManager r1) {
            this.c = r1;
        }

        @Override // com.yy.hiyo.module.homepage.homeuserredpoint.a
        public void b() {
            this.c.updateCoinsMallRedPoint();
        }
    }

    class f extends com.yy.hiyo.module.homepage.homeuserredpoint.a {
        final /* synthetic */ HomeMainRedManager c;

        f(HomeMainRedManager r1) {
            this.c = r1;
        }

        @Override // com.yy.hiyo.module.homepage.homeuserredpoint.a
        public void b() {
            HomeMainRedManager.access$400(this.c);
        }
    }

    class g implements com.yy.appbase.callback.b<com.yy.hiyo.coins.base.b> {
        final /* synthetic */ HomeMainRedManager a;

        g(HomeMainRedManager r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.coins.base.b r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            m.d("HomeMainRedManager", "HomeMainController showDrawerCoinsMallRedPoint onFail: %s", new Object[]{Integer.valueOf(r2)});
            if (HomeMainRedManager.access$500(this.a) == null) goto L6;
            HomeMainRedManager.access$500(this.a).d(false);
            return;
        }

        public void a(com.yy.hiyo.coins.base.b r5, Object... r6) {
            long r0 = d1.m("key_coinsmall_new_tag_show_version");
            long r2 = r5.a;
            if (r5.b == true) goto L5;
            return;
        L5:
            if (r2 <= r0) goto L7;
            com.yy.hiyo.module.homepage.homeuserredpoint.a r7 = HomeMainRedManager.access$500(this.a);
            boolean r8 = true;
        L8:
            r7.d(r8);
            return;
        L7:
            r7 = HomeMainRedManager.access$500(this.a);
            r8 = false;
            goto L8
        }
    }

    class h implements com.yy.appbase.callback.b<SocialMediaInfo> {
        final /* synthetic */ HomeMainRedManager a;

        h(HomeMainRedManager r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(SocialMediaInfo r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            HomeMainRedManager.access$200(this.a).b();
        }

        public void a(SocialMediaInfo r1, Object... r2) {
            HomeMainRedManager.access$200(this.a).b();
        }
    }

    public HomeMainRedManager() {
        this.mRecommendDiscoverHandler = new a(this);
        this.mUserLevelHandler = new b(this);
        this.mSocialMediaHandler = new c(this);
        this.mInterestLabelRedPointHandler = new d(this);
        this.mCoinsMallRedPointHandler = new e(this);
        this.mUpdateProfileHandler = new f(this);
        addRedHandler(this.mRecommendDiscoverHandler);
        addRedHandler(this.mCoinsMallRedPointHandler);
        addRedHandler(this.mUpdateProfileHandler);
        addRedHandler(this.mSocialMediaHandler);
        addRedHandler(this.mInterestLabelRedPointHandler);
        addRedHandler(this.mUserLevelHandler);
        if (com.yy.base.g.o == false) goto L5;
        checkoutPersonRed();
    L6:
        z.i().p(a0.o0, this);
        z.i().p(a0.h0, this);
        return;
    L5:
        z.i().p(com.yy.framework.core.e.h, this);
        goto L6
    }

    static /* synthetic */ void access$000(HomeMainRedManager r0) {
        r0.updateRecommendDiscoverRed();
    }

    static /* synthetic */ com.yy.hiyo.module.homepage.homeuserredpoint.a access$100(HomeMainRedManager r0) {
        return r0.mUserLevelHandler;
    }

    static /* synthetic */ com.yy.hiyo.module.homepage.homeuserredpoint.a access$200(HomeMainRedManager r0) {
        return r0.mSocialMediaHandler;
    }

    static /* synthetic */ com.yy.hiyo.module.homepage.homeuserredpoint.a access$300(HomeMainRedManager r0) {
        return r0.mInterestLabelRedPointHandler;
    }

    static /* synthetic */ void access$400(HomeMainRedManager r0) {
        r0.updateProfileRedPoint();
    }

    static /* synthetic */ com.yy.hiyo.module.homepage.homeuserredpoint.a access$500(HomeMainRedManager r0) {
        return r0.mCoinsMallRedPointHandler;
    }

    public static /* synthetic */ void b(HomeMainRedManager r0, com.yy.hiyo.coins.base.g r1) {
        r0.lambda$updateCoinsMallRedPoint$0(r1);
    }

    private void checkoutPersonRed() {
        ((d0) ServiceManagerProxy.d().U(d0.class)).pm(new h(this));
    }

    private /* synthetic */ void lambda$updateCoinsMallRedPoint$0(com.yy.hiyo.coins.base.g r2) {
        r2.Q4(new g(this));
    }

    private void updateProfileRedPoint() {
        boolean r1 = true;
        boolean r0 = d1.g("update_profile_red_point_show", true);
        if (com.yy.appbase.account.b.r() == true) goto L14;
        if (r0 == false) goto L14;
        if (l.G() == true) goto L14;
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r2 != null) goto L10;
        return;
    L10:
        if (TextUtils.isEmpty(r2.job) == false) goto L12;
    L13:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("element_id", "10001").p("event", "pv"));
        com.yy.hiyo.module.homepage.homeuserredpoint.a r3 = this.mUpdateProfileHandler;
    L15:
        r3.d(r1);
        return;
    L12:
        if (TextUtils.isEmpty(r2.hometown) == true) goto L13;
        return;
    L14:
        r3 = this.mUpdateProfileHandler;
        r1 = false;
        goto L15
    }

    private void updateRecommendDiscoverRed() {
        if (l.G() == false) goto L5;
        return;
    L5:
        boolean r0 = d1.g("privacy_recommend_discover", true);
        if (r0 == true) goto L8;
        return;
    L8:
        if (com.yy.hiyo.login.account.m.q().y() == false) goto L12;
        this.mRecommendDiscoverHandler.d(r0);
        return;
    }

    public com.yy.hiyo.module.homepage.homeuserredpoint.a getInterestLabelRedPointHandler() {
        return this.mInterestLabelRedPointHandler;
    }

    public com.yy.hiyo.module.homepage.homeuserredpoint.a getRecommendDiscoverHandler() {
        return this.mRecommendDiscoverHandler;
    }

    public com.yy.hiyo.module.homepage.homeuserredpoint.a getSocialHandler() {
        return this.mSocialMediaHandler;
    }

    public com.yy.hiyo.module.homepage.homeuserredpoint.a getUpdateProfileHandler() {
        return this.mUpdateProfileHandler;
    }

    @Override // com.yy.framework.core.t
    public void notify(y r2) {
        int r3 = r2.a;
        if (r3 != com.yy.framework.core.e.h) goto L6;
        checkoutPersonRed();
        return;
    L6:
        if (r3 != com.yy.framework.core.e.i) goto L8;
    L13:
        com.yy.hiyo.module.homepage.homeuserredpoint.a r4 = this.mInterestLabelRedPointHandler;
    L14:
        r4.b();
        return;
    L8:
        if (r3 == a0.h0) goto L13;
        if (r3 != a0.o0) goto L17;
        r4 = this.mUserLevelHandler;
        goto L14
    }

    public void updateCoinsMallRedPoint() {
        ServiceManagerProxy.d().d(com.yy.hiyo.coins.base.g.class, new com.yy.hiyo.module.homepage.homeuserredpoint.b(this));
    }
}
