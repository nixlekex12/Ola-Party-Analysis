package com.yy.hiyo.channel.component.familygroup.setting.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.helper.m;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.component.familygroup.setting.ui.search.FamilySearchView;
import com.yy.hiyo.channel.databinding.b3;
import com.yy.hiyo.channel.family.FamilyMemberItemData;
import com.yy.hiyo.channel.family.FamilyModuleData;
import com.yy.hiyo.channel.family.MemberPageData;
import com.yy.hiyo.channel.plugins.family.base.GuideFeature;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.o;
import com.yy.hiyo.channel.plugins.family.base.p;
import com.yy.hiyo.channel.plugins.family.base.q;
import com.yy.hiyo.channel.plugins.family.base.t;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.family.GetFamilyInfoReq;
import net.ihago.money.api.family.GetFamilyInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyMemberListPage extends YYConstraintLayout implements com.yy.hiyo.channel.component.familygroup.setting.callback.b {

    @NotNull
    public static final d r = null;
    private final boolean d;
    private final int f;

    @NotNull
    private final com.yy.hiyo.channel.component.familygroup.setting.callback.a g;

    @NotNull
    private final DefaultWindow h;

    @NotNull
    private final b3 i;

    @NotNull
    private final com.yy.appbase.ui.adapter.d j;

    @NotNull
    private final com.yy.base.event.kvo.helper.a k;

    @NotNull
    private final com.yy.hiyo.channel.family.b l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final com.yy.appbase.common.helper.f o;

    @NotNull
    private final Runnable p;
    private boolean q;

    public static final class a extends RecyclerView.q {
        final /* synthetic */ Context a;

        a(Context r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r1, int r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "recyclerView");
            int r4 = ViewConfiguration.get(this.a).getScaledTouchSlop();
            if (r3 > 0) goto L5;
            return;
        L5:
            if (Math.abs(r3) <= r4) goto L9;
            a0.b(this.a, r1);
            return;
        }
    }

    public static final class b implements com.scwang.smartrefresh.layout.listener.e {
        final /* synthetic */ FamilyMemberListPage a;

        b(FamilyMemberListPage r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NotNull com.scwang.smartrefresh.layout.api.i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
            this.a.P3();
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NotNull com.scwang.smartrefresh.layout.api.i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
            this.a.R3();
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.common.helper.d {
        final /* synthetic */ FamilyMemberListPage a;

        c(FamilyMemberListPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.helper.d
        public void f(int r4, @NotNull m r5) {
            Intrinsics.checkNotNullParameter(r5, "state");
            if ((r5 instanceof com.yy.appbase.common.helper.b) == true) goto L5;
            return;
        L5:
            if ((FamilyMemberListPage.B3(this.a).s().get(r4) instanceof FamilyMemberItemData) == false) goto L9;
            Object r6 = FamilyMemberListPage.B3(this.a).s().get(r4);
            Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.channel.family.FamilyMemberItemData");
            FamilyMemberItemData r7 = (FamilyMemberItemData) r6;
            FamilyMemberListPage r8 = this.a;
            com.yy.hiyo.relation.base.a r0 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
            Long r1 = r7.getUser().uid;
            Intrinsics.checkNotNullExpressionValue(r1, "data.user.uid");
            RelationInfo r2 = r0.zE(r1.longValue());
            com.yy.hiyo.channel.component.familygroup.setting.d.a.e(String.valueOf(r7.getUser().uid), String.valueOf(r2.getRelation().getValue()), String.valueOf(r7.getRoleType()), String.valueOf(r8.getSelectStatus()));
            return;
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ FamilyMemberListPage a;

        public e(FamilyMemberListPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            p0.a r0 = p0.a;
            Object r1 = net.ihago.money.api.family.d.class.newInstance();
            Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
            GetFamilyInfoReq r2 = new GetFamilyInfoReq.Builder().fid(this.a.getCallback().x()).build();
            Intrinsics.checkNotNullExpressionValue(r2, "Builder().fid(callback.getCid()).build()");
            GetFamilyInfoRes r3 = (GetFamilyInfoRes) ((net.ihago.money.api.family.d) ((l) r1)).b(r2).e().getRes();
            if (r3 == null) goto L18;
            q r4 = ((n) ServiceManagerProxy.getService(n.class)).p8();
            if (r4 == null) goto L15;
            com.yy.hiyo.channel.plugins.family.base.c r5 = r4.a();
            if (r5 == null) goto L19;
            boolean r6 = Intrinsics.c(r3.cinfo.cid, r5.b());
            boolean r7 = com.yy.appbase.extension.a.a(r3.new_version);
            com.yy.base.logger.m.l("FamilyMemberListPage", "checkFamilyAndShowGuide isJoin:" + r6 + " isNewFamily:" + r7, new Object[0]);
            if (r6 == false) goto L16;
            if (r7 == false) goto L17;
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r5.b()).t3().wd(new f(this.a));
            return;
        L17:
            return;
        L16:
            return;
        L19:
            return;
        L15:
            return;
        }
    }

    public static final class f implements d1.f {
        final /* synthetic */ FamilyMemberListPage a;

        f(FamilyMemberListPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r3, int r4) {
            com.yy.base.logger.m.l("FamilyMemberListPage", "checkFamilyAndShowGuide roleType:" + r4, new Object[0]);
            if (r4 != 10) goto L5;
        L7:
            FamilyMemberListPage.K3(this.a);
            return;
        L5:
            if (r4 == 15) goto L7;
        }
    }

    public static final class g implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ FamilyMemberListPage a;

        g(FamilyMemberListPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            this.a.R3();
        }
    }

    @SourceDebugExtension
    public static final class h implements Runnable {
        final /* synthetic */ FamilyMemberListPage a;

        public h(FamilyMemberListPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (FamilyMemberListPage.H3(this.a) == true) goto L22;
            FamilyMemberListPage.J3(this.a, true);
            boolean r1 = com.yy.hiyo.channel.c.a().e().getBoolean("family_member_guide", true);
            com.yy.base.logger.m.l("FamilyMemberListPage", "showGuide needShow=" + r1, new Object[0]);
            if (r1 == false) goto L23;
            o r2 = ((n) ServiceManagerProxy.getService(n.class)).eq();
            Context r4 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r4, "context");
            com.yy.hiyo.channel.plugins.family.base.m r3 = r2.a(r4);
            int r10 = -70;
            if ((!FamilyMemberListPage.C3(this.a).getData().getInActivityPageData().getTotalList().isEmpty()) == false) goto L15;
            DefaultWindow r5 = FamilyMemberListPage.D3(this.a);
            FamilyMemberListPage r13 = this.a;
            Pair[] r6 = new Pair[2];
            Integer r7 = Integer.valueOf(R.id.familySortGuide);
            String r11 = x0.k(R.string.family_member_sort_guide_title);
            Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.family_member_sort_guide_title)");
            String r8 = x0.k(R.string.family_member_sort_guide_content);
            Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.famil…ember_sort_guide_content)");
            String r14 = x0.k(R.string.btn_next);
            Intrinsics.checkNotNullExpressionValue(r14, "getString(R.string.btn_next)");
            com.yy.hiyo.channel.plugins.family.base.j r9 = new com.yy.hiyo.channel.plugins.family.base.j(r11, r8, r14, false);
            if (e0.f() == true) goto L14;
            r10 = 86;
        L14:
            int r12 = w0.d(r10);
            float r15 = 10;
            float r16 = 5;
            float r17 = 4;
            r6[0] = kotlin.o.a(r7, new GuideFeature(r9, new p(r12, w0.d(r15), w0.d(r16), w0.d(140), new t(w0.d(r17), 0, w0.d(r17), 0)), null, null, 12, null));
            Integer r0 = Integer.valueOf(R.id.inactiveGuide);
            String r18 = x0.k(R.string.family_member_inactive_guide_title);
            Intrinsics.checkNotNullExpressionValue(r18, "getString(R.string.famil…ber_inactive_guide_title)");
            String r19 = x0.k(R.string.family_member_inactive_guide_content);
            Intrinsics.checkNotNullExpressionValue(r19, "getString(R.string.famil…r_inactive_guide_content)");
            String r20 = x0.k(R.string.hg_done);
            Intrinsics.checkNotNullExpressionValue(r20, "getString(R.string.hg_done)");
            r6[1] = kotlin.o.a(r0, new GuideFeature(new com.yy.hiyo.channel.plugins.family.base.j(r18, r19, r20, true), new p(0, w0.d(r15), w0.d(r16), w0.d(30), null, 16, null), null, null, 12, null));
            r3.a(r5, r13, r.p(r6));
        L20:
            com.yy.hiyo.channel.c.a().e().putBoolean("family_member_guide", false);
            return;
        L15:
            DefaultWindow r21 = FamilyMemberListPage.D3(this.a);
            FamilyMemberListPage r22 = this.a;
            Integer r23 = Integer.valueOf(R.id.familySortGuide);
            String r24 = x0.k(R.string.family_member_sort_guide_title);
            Intrinsics.checkNotNullExpressionValue(r24, "getString(R.string.family_member_sort_guide_title)");
            String r25 = x0.k(R.string.family_member_sort_guide_content);
            Intrinsics.checkNotNullExpressionValue(r25, "getString(R.string.famil…ember_sort_guide_content)");
            String r26 = x0.k(R.string.hg_done);
            Intrinsics.checkNotNullExpressionValue(r26, "getString(R.string.hg_done)");
            com.yy.hiyo.channel.plugins.family.base.j r27 = new com.yy.hiyo.channel.plugins.family.base.j(r24, r25, r26, true);
            if (e0.f() == false) goto L18;
            float r28 = -70;
        L19:
            float r29 = 4;
            r3.a(r21, r22, r.e(kotlin.o.a(r23, new GuideFeature(r27, new p(w0.d(r28), w0.d(10), w0.d(5), w0.d(140), new t(w0.d(r29), 0, w0.d(r29), 0)), null, null, 12, null))));
            goto L20
        L18:
            r28 = 86;
            goto L19
        L23:
            return;
        }
    }

    static {
        r = new d(null);
    }

    public FamilyMemberListPage(@NotNull Context r6, boolean r7, int r8, @NotNull com.yy.hiyo.channel.component.familygroup.setting.callback.a r9, @NotNull DefaultWindow r10) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r9, "callback");
        Intrinsics.checkNotNullParameter(r10, "window");
        super(r6);
        this.d = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r12 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        b3 r13 = b3.c(r12, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(this, Lay…mberPageBinding::inflate)");
        this.i = r13;
        com.yy.appbase.ui.adapter.d r14 = new com.yy.appbase.ui.adapter.d();
        this.j = r14;
        com.yy.base.event.kvo.helper.a r15 = new com.yy.base.event.kvo.helper.a(this);
        this.k = r15;
        com.yy.hiyo.channel.family.b r0 = (com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class);
        this.l = r0;
        this.m = k.b(FamilyMemberListPage$page$2.INSTANCE);
        this.n = k.b(FamilyMemberListPage$inActPage$2.INSTANCE);
        com.yy.appbase.common.helper.f r1 = new com.yy.appbase.common.helper.f(0, 1, null);
        this.o = r1;
        this.p = new com.yy.hiyo.channel.component.familygroup.setting.ui.d(this);
        if (this.d == false) goto L17;
        int r2 = this.f;
        if (r2 != 1) goto L12;
        FamilySearchView r16 = r13.b;
        String r3 = x0.k(R.string.tips_family_set_manager);
        String r4 = "getString(R.string.tips_family_set_manager)";
    L16:
        Intrinsics.checkNotNullExpressionValue(r3, r4);
        r16.setLeftTitle(r3);
        r13.b.setData(r0.getData().getMemberPageData());
    L18:
        r13.b.setCallback(this);
        r13.b.S3(this.f);
        r13.g.setOnClickListener(new com.yy.hiyo.channel.component.familygroup.setting.ui.e());
        r13.d.addOnScrollListener(new a(r6));
        r13.f.U(new b(this));
        r13.c.setOnStatusClickListener(new com.yy.hiyo.channel.component.familygroup.setting.ui.f(this));
        r13.f.L(false);
        r13.d.setLayoutManager(new LinearLayoutManager(r6));
        r14.w(FamilyMemberItemData.class, com.yy.hiyo.channel.component.familygroup.setting.ui.holder.g.m.a(this.g, this.f));
        r14.w(com.yy.hiyo.channel.family.d.class, com.yy.hiyo.channel.component.familygroup.setting.ui.holder.c.l.a(this.g));
        r14.w(com.yy.hiyo.channel.family.e.class, com.yy.hiyo.channel.component.familygroup.setting.ui.holder.j.i.a(this.g));
        r14.w(com.yy.hiyo.channel.family.c.class, com.yy.hiyo.channel.component.familygroup.setting.ui.holder.a.f.a(this.g));
        if (this.d == false) goto L21;
        MemberPageData r17 = r0.getData().getMemberPageData();
    L22:
        r15.d(r17);
        r13.d.setAdapter(r14);
        r15.d(r0.getData());
        R3();
        YYRecyclerView r18 = r13.d;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.memberRecyclerView");
        r1.m(r18);
        r1.e(new c(this));
        return;
    L21:
        r17 = r0.getData().getInActivityPageData();
        goto L22
    L12:
        if (r2 == 2) goto L14;
        r16 = r13.b;
        r3 = x0.k(R.string.tips_family_title);
        r4 = "getString(R.string.tips_family_title)";
        goto L16
    L14:
        r16 = r13.b;
        r3 = x0.k(R.string.tips_family_remove_member);
        r4 = "getString(R.string.tips_family_remove_member)";
        goto L16
    L17:
        r13.b.setData(r0.getData().getInActivityPageData());
        FamilySearchView r19 = r13.b;
        String r5 = x0.k(R.string.tips_family_in_activity_title);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_family_in_activity_title)");
        r19.setLeftTitle(r5);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r20 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r20, "from(context)");
        r13 = b3.c(r20, this, true);
        goto L7
    }

    public static final /* synthetic */ com.yy.appbase.ui.adapter.d B3(FamilyMemberListPage r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.family.b C3(FamilyMemberListPage r0) {
        return r0.l;
    }

    public static final /* synthetic */ DefaultWindow D3(FamilyMemberListPage r0) {
        return r0.h;
    }

    public static final /* synthetic */ boolean H3(FamilyMemberListPage r0) {
        return r0.q;
    }

    public static final /* synthetic */ void J3(FamilyMemberListPage r0, boolean r1) {
        r0.q = r1;
    }

    public static final /* synthetic */ void K3(FamilyMemberListPage r0) {
        r0.X3();
    }

    private final void L3() {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new e(this), 0, r0.a());
    }

    private final void M3() {
        this.i.f.w();
        this.i.f.r();
        hideLoading();
    }

    private final void O3(com.yy.hiyo.proto.r.d r5) {
        r5.a = 0;
        r5.b = 0;
        r5.c = 20;
        r5.d = 0;
    }

    private static final void Q3(FamilyMemberListPage r1, com.yy.appbase.data.n r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i.f.K(r2.e());
        r1.M3();
    }

    private static final void S3(FamilyMemberListPage r1, com.yy.appbase.data.n r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i.f.K(r2.e());
        r1.M3();
    }

    private final void T3() {
        R3();
    }

    private static final void V3(FamilyMemberListPage r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        String r0 = x0.k(R.string.no_search_result);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.no_search_result)");
        r2.W3(r3, r0);
    }

    private final void X3() {
        u.X(new h(this), 1000);
    }

    public static /* synthetic */ void a4(FamilyMemberListPage r0, String r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = null;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = R.drawable.default_no_data;
    L8:
        r0.Y3(r1, r2);
    }

    private static final void c4(FamilyMemberListPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.M3();
    }

    private final void e4() {
        com.yy.hiyo.channel.family.b r0 = (com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class);
        ArrayList r1 = new ArrayList();
        boolean r2 = this.d;
        if (r2 == true) goto L5;
    L7:
        FamilyModuleData r3 = r0.getData();
        if (r2 == false) goto L10;
    L9:
        MemberPageData r4 = r3.getMemberPageData();
    L11:
        r1.addAll(r4.getTotalList());
        String r5 = x0.k(R.string.title_no_channel_member);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.title_no_channel_member)");
        W3(r1, r5);
        return;
    L10:
        r4 = r3.getInActivityPageData();
        goto L11
    L5:
        if (this.f != 0) goto L7;
        r1.add(r0.getData().getInActivityMemberItemData());
        r1.add(r0.getData().getSortItemData());
        r3 = r0.getData();
        goto L9
    }

    private final com.yy.hiyo.proto.r.d getInActPage() {
        return (com.yy.hiyo.proto.r.d) this.n.getValue();
    }

    private final com.yy.hiyo.proto.r.d getPage() {
        return (com.yy.hiyo.proto.r.d) this.m.getValue();
    }

    public static /* synthetic */ void r3(FamilyMemberListPage r0, com.yy.appbase.data.n r1) {
        Q3(r0, r1);
    }

    public static /* synthetic */ void s3(View r0) {
        y3(r0);
    }

    public static /* synthetic */ void t3(FamilyMemberListPage r0, List r1) {
        V3(r0, r1);
    }

    public static /* synthetic */ void u3(FamilyMemberListPage r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void v3(FamilyMemberListPage r0, com.yy.appbase.data.n r1) {
        S3(r0, r1);
    }

    public static /* synthetic */ void w3(FamilyMemberListPage r0) {
        c4(r0);
    }

    private static final void y3(View r0) {
    }

    private static final void z3(FamilyMemberListPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.T3();
    }

    public final boolean N3() {
        if (this.i.b.getMode() == 0) goto L6;
        this.i.b.L3(0);
        return true;
    L6:
        return false;
    }

    public final void P3() {
        u.Z(this.p);
        u.X(this.p, 2000);
        this.g.lM(!this.d, getPage(), this.f, new i(this));
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.b
    public void R() {
        YYView r0 = this.i.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.searchShadowView");
        com.yy.weight.extensions.k.E(r0);
    }

    public final void R3() {
        u.Z(this.p);
        u.X(this.p, 2000);
        O3(getPage());
        O3(getInActPage());
        if (this.d == true) goto L5;
    L7:
        this.g.Om(!this.d, getPage(), this.f, new com.yy.hiyo.channel.component.familygroup.setting.ui.h(this));
        return;
    L5:
        if (this.f != 0) goto L7;
        com.yy.hiyo.channel.component.familygroup.setting.callback.a.C1285a.a(this.g, true, getInActPage(), this.f, null, 8, null);
        goto L7
    }

    public final void W3(@NotNull List<? extends Object> r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "list");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        this.j.A(r4);
        if (r4.isEmpty() == false) goto L5;
    L16:
        a4(this, r5, 0, 2, null);
        return;
    L5:
        if (this.f != 1) goto L9;
        if (r4.size() == 1) goto L16;
    L9:
        if (this.f == 2) goto L11;
    L15:
        hideNoData();
        return;
    L11:
        if (this.d == false) goto L15;
        if (r4.size() != 1) goto L15;
        goto L15
    }

    public final void Y3(@Nullable String r3, int r4) {
        if (r3 == null) goto L5;
        this.i.c.showNoData(r4, r3, null);
        return;
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.b
    public void Z() {
        this.g.Z();
    }

    @NotNull
    public final View d4() {
        FamilySearchView r0 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.channelTopbar");
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.b
    public void f0() {
        YYView r0 = this.i.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.searchShadowView");
        com.yy.weight.extensions.k.Y(r0);
    }

    @NotNull
    public final com.yy.hiyo.channel.component.familygroup.setting.callback.a getCallback() {
        return this.g;
    }

    public final boolean getMemberPage() {
        return this.d;
    }

    public final int getSelectStatus() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hideLoading() {
        this.i.c.hideLoading();
    }

    public final void hideNoData() {
        this.i.c.hideNoData();
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.b
    public void j() {
        e4();
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.b
    public void o2(int r1) {
        if (r1 != 0) goto L5;
        e4();
        return;
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.b
    public void onBack() {
        this.g.onBack();
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.b
    public void r0(int r4) {
        this.g.aw(r4, this.d, new g(this));
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.b
    public void search(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        if (this.i.b.getMode() != 0) goto L6;
        return;
    L6:
        if (r4.length() != 0) goto L8;
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        return;
    L11:
        this.l.RN(r4, this.d, new com.yy.hiyo.channel.component.familygroup.setting.ui.g(this));
        return;
    L8:
        r0 = false;
        goto L9
    }

    @KvoMethodAnnotation(name = "kvo_family_list", sourceClass = MemberPageData.class)
    public final void updateList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        e4();
        if (this.d == true) goto L5;
        return;
    L5:
        if (this.f == 0) goto L7;
        return;
    L7:
        if ((!this.l.getData().getMemberPageData().getTotalList().isEmpty()) == false) goto L12;
        L3();
        return;
    }
}
