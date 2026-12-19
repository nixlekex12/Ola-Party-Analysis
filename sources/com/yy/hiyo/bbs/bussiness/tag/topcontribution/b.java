package com.yy.hiyo.bbs.bussiness.tag.topcontribution;

import android.os.Message;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.TabId;
import com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.o;
import com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.v;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.r;
import com.yy.webservice.WebEnvSettings;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends r implements com.yy.hiyo.bbs.bussiness.tag.topcontribution.a {

    @Nullable
    private TopContributionWindow b;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a c;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a d;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a f;

    @NotNull
    private String g;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c h;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c i;

    @NotNull
    private String j;

    public static final class a implements com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b
        public void a(@NotNull com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "bean");
            b.AO(this.a, r2);
            TopContributionWindow r0 = b.xO(this.a);
            if (r0 == null) goto L8;
            e r1 = r0.getPage();
            if (r1 == null) goto L9;
            r1.Ac(r2, r3);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b
        public void b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            b.yO(this.a, r2);
            TopContributionWindow r0 = b.xO(this.a);
            if (r0 == null) goto L8;
            e r1 = r0.getPage();
            if (r1 == null) goto L9;
            r1.setJumpUrl(CommonExtensionsKt.k(r2));
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b
        public void c(@NotNull List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a> r4) {
            Intrinsics.checkNotNullParameter(r4, "list");
            ArrayList r0 = new ArrayList(3);
            if (r4.size() <= 3) goto L5;
            r4 = r4.subList(0, 3);
        L5:
            r0.addAll(r4);
            TopContributionWindow r5 = b.xO(this.a);
            if (r5 == null) goto L11;
            e r6 = r5.getPage();
            if (r6 == null) goto L12;
            r6.setData(r0);
            return;
        L12:
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.topcontribution.b$b, reason: collision with other inner class name */
    public static final class C1133b implements com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b {
        final /* synthetic */ b a;

        C1133b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b
        public void a(@NotNull com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "bean");
            b.zO(this.a, r1);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b
        public void b(@NotNull String r1) {
            com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b.a.a(this, r1);
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b
        public void c(@NotNull List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a> r2) {
            Intrinsics.checkNotNullParameter(r2, "list");
        }
    }

    public b(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.g = "";
        this.j = "";
    }

    public static final /* synthetic */ void AO(b r0, com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ TopContributionWindow xO(b r0) {
        return r0.b;
    }

    public static final /* synthetic */ void yO(b r0, String r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void zO(b r0, com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c r1) {
        r0.i = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.a
    public void d0() {
        if (CommonExtensionsKt.k(this.j) == false) goto L6;
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = this.j;
        r0.usePageTitle = true;
        r0.disablePullRefresh = true;
        ((h0) ServiceManagerProxy.getService(h0.class)).loadUrl(r0);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r13) {
        super.handleMessage(r13);
        if (r13 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L25;
        TopContributionWindow r3 = this.b;
        if (r3 == null) goto L12;
        this.mWindowMgr.p(false, r3);
    L12:
        Object r14 = r13.obj;
        AppCompatActivity r4 = null;
        if ((r14 instanceof String) == false) goto L15;
        String r15 = (String) r14;
    L16:
        if (r15 != null) goto L18;
        r15 = "";
    L18:
        this.g = r15;
        h r1 = vO();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        o r16 = new o(r1, this.g, 1);
        this.c = r16;
        Intrinsics.f(r16, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.InfluenceTabPresenter");
        r16.A(new a(this));
        h r5 = vO();
        Intrinsics.checkNotNullExpressionValue(r5, "mvpContext");
        o r17 = new o(r5, this.g, 2);
        this.d = r17;
        Intrinsics.f(r17, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.InfluenceTabPresenter");
        r17.A(new C1133b(this));
        h r6 = vO();
        Intrinsics.checkNotNullExpressionValue(r6, "mvpContext");
        this.f = new v(r6, this.g);
        FragmentActivity r18 = getContext();
        if ((r18 instanceof AppCompatActivity) == false) goto L21;
        r4 = (AppCompatActivity) r18;
    L21:
        AppCompatActivity r7 = r4;
        if (r7 == null) goto L26;
        h r8 = vO();
        Intrinsics.checkNotNullExpressionValue(r8, "mvpContext");
        TopContributionWindow r19 = new TopContributionWindow(r7, this, r8, this.g, null, 16, null);
        this.b = r19;
        this.mWindowMgr.r(r19, true);
        return;
    L26:
        return;
    L15:
        r15 = null;
        goto L16
    L25:
        return;
    L5:
        if (r13.what != com.yy.hiyo.bbs.base.c.c) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.a
    public void onPageSelected(int r3) {
        if (r3 != TabId.INFLUENCE.ordinal()) goto L13;
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c r4 = this.h;
        if (r4 == null) goto L27;
        TopContributionWindow r0 = this.b;
        if (r0 == null) goto L28;
        e r1 = r0.getPage();
        if (r1 == null) goto L29;
        int r2 = 1;
    L11:
        r1.Ac(r4, r2);
        return;
    L29:
        return;
    L28:
        return;
    L27:
        return;
    L13:
        if (r3 != TabId.ACTIVE.ordinal()) goto L21;
        r4 = this.i;
        if (r4 == null) goto L31;
        TopContributionWindow r5 = this.b;
        if (r5 == null) goto L32;
        r1 = r5.getPage();
        if (r1 == null) goto L33;
        r2 = 2;
        goto L11
    L33:
        return;
    L32:
        return;
    L31:
        return;
    L21:
        TopContributionWindow r6 = this.b;
        if (r6 == null) goto L34;
        e r7 = r6.getPage();
        if (r7 == null) goto L35;
        r7.wc();
        return;
    L35:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r1) {
        super.onWindowAttach(r1);
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a r2 = this.c;
        if (r2 == null) goto L5;
        r2.l();
    L5:
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a r3 = this.d;
        if (r3 == null) goto L8;
        r3.l();
    L8:
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a r4 = this.f;
        if (r4 == null) goto L12;
        r4.l();
        return;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a r2 = this.c;
        if (r2 == null) goto L5;
        r2.onDetached();
    L5:
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a r3 = this.d;
        if (r3 == null) goto L8;
        r3.onDetached();
    L8:
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a r4 = this.f;
        if (r4 == null) goto L11;
        r4.onDetached();
    L11:
        this.b = null;
        this.g = "";
        this.j = "";
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r1) {
        super.onWindowHidden(r1);
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a r2 = this.c;
        if (r2 == null) goto L5;
        r2.onPageHide();
    L5:
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a r3 = this.d;
        if (r3 == null) goto L8;
        r3.onPageHide();
    L8:
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a r4 = this.f;
        if (r4 == null) goto L12;
        r4.onPageHide();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r3) {
        super.onWindowShown(r3);
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a r4 = this.c;
        if (r4 == null) goto L5;
        r4.onPageShow();
    L5:
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a r5 = this.d;
        if (r5 == null) goto L8;
        r5.onPageShow();
    L8:
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a r6 = this.f;
        if (r6 == null) goto L11;
        r6.onPageShow();
    L11:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_detail_list_pg_show").p("tag_id", this.g));
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.a
    @Nullable
    public com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.b pa(int r3) {
        if (r3 != TabId.INFLUENCE.ordinal()) goto L8;
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a r4 = this.c;
        if (r4 != null) goto L16;
        return null;
    L16:
        return r4.a();
    L8:
        if (r3 != TabId.ACTIVE.ordinal()) goto L12;
        r4 = this.d;
        if (r4 != null) goto L16;
        return null;
    L12:
        r4 = this.f;
        if (r4 != null) goto L16;
        return null;
    }
}
