package com.yy.hiyo.ktvtool.level.popularity.demotion;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.p0;
import com.yy.hiyo.ktvtool.base.widget.KtvMedalView;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import net.ihago.ktv.srv.popularity.PopLevelInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c extends l {

    @Nullable
    private final e0 a;

    @NotNull
    private final String b;

    @NotNull
    private final View c;

    @NotNull
    private final CircleImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYButton g;

    @NotNull
    private final ViewGroup h;

    @NotNull
    private final YYRecyclerView i;

    @NotNull
    private final YYImageView j;

    @NotNull
    private final YYTextView k;

    @NotNull
    private final f l;

    @NotNull
    private final List<p0> m;

    @Nullable
    private PopLevelInfo n;

    @Nullable
    private PopLevelInfo o;
    private boolean p;

    @NotNull
    private final KtvMedalView q;

    public static final class a implements t {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            m.d("KTVDemotionPanel", "code:" + r4 + ", reason:" + r3, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            if (r3.isEmpty() == true) goto L6;
            c r0 = this.a;
            String r4 = r3.get(0).avatar;
            Intrinsics.checkNotNullExpressionValue(r4, "userInfo[0].avatar");
            c.Y(r0, r4);
            return;
        }
    }

    public c(@NotNull Context r2, @Nullable e0 r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "cid");
        super(r2);
        this.a = r3;
        this.b = r4;
        View r5 = View.inflate(r2, R.layout.panel_ktv_demotion, null);
        Intrinsics.checkNotNullExpressionValue(r5, "inflate(context, R.layou…panel_ktv_demotion, null)");
        this.c = r5;
        this.l = new f();
        this.m = new ArrayList();
        this.p = true;
        setContent(r5);
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) r6;
        r7.width = w0.d(300.0f);
        r7.height = w0.d(315.0f);
        r7.addRule(13);
        r5.setLayoutParams(r7);
        r5.setBackgroundResource(R.drawable.shape_white_10dp);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        View r8 = findViewById(R.id.panel_ktv_demotion_avatar_iv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.panel_ktv_demotion_avatar_iv)");
        this.d = (CircleImageView) r8;
        View r9 = findViewById(R.id.panel_ktv_demotion_sub_value_tv);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.panel_ktv_demotion_sub_value_tv)");
        this.f = (YYTextView) r9;
        View r10 = findViewById(R.id.panel_ktv_demotion_btn);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.panel_ktv_demotion_btn)");
        YYButton r11 = (YYButton) r10;
        this.g = r11;
        View r12 = findViewById(R.id.panel_ktv_demotion_sub_desc_ly);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.panel_ktv_demotion_sub_desc_ly)");
        this.h = (ViewGroup) r12;
        View r13 = findViewById(R.id.panel_ktv_demotion_sub_desc_ry);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.panel_ktv_demotion_sub_desc_ry)");
        this.i = (YYRecyclerView) r13;
        View r14 = findViewById(R.id.panel_ktv_demotion_iv_close);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.panel_ktv_demotion_iv_close)");
        YYImageView r15 = (YYImageView) r14;
        this.j = r15;
        View r16 = findViewById(R.id.view_ktv_medal);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.view_ktv_medal)");
        this.q = (KtvMedalView) r16;
        View r17 = findViewById(R.id.panel_ktv_demotion_title_tv);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.panel_ktv_demotion_title_tv)");
        this.k = (YYTextView) r17;
        r11.setOnClickListener(new com.yy.hiyo.ktvtool.level.popularity.demotion.a(this));
        r15.setOnClickListener(new b(this));
        Z();
    }

    public static /* synthetic */ void U(c r0, View r1) {
        X(r0, r1);
    }

    public static /* synthetic */ void V(c r0, View r1) {
        W(r0, r1);
    }

    private static final void W(c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.p == false) goto L7;
        e0 r3 = r1.a;
        if (r3 == null) goto L9;
        r3.jc(r1, true);
        return;
    L9:
        return;
    L7:
        r1.d0();
    }

    private static final void X(c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        e0 r3 = r1.a;
        if (r3 == null) goto L6;
        r3.jc(r1, true);
        return;
    }

    public static final /* synthetic */ void Y(c r0, String r1) {
        r0.b0(r1);
    }

    private final void Z() {
        this.l.w(p0.class, d.c.a());
        this.l.y(this.m);
        this.i.setAdapter(this.l);
    }

    private final void b0(String r3) {
        g.Q(this.d, r3 + x1.s(w0.d(80.0f)));
    }

    private final void c0(long r4) {
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r4);
        Intrinsics.checkNotNullExpressionValue(r1, "getService(\n            …ss.java).getUserInfo(uid)");
        if (TextUtils.isEmpty(r1.avatar) == true) goto L5;
        String r5 = r1.avatar;
        Intrinsics.checkNotNullExpressionValue(r5, "user.avatar");
        b0(r5);
        return;
    L5:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r4, new a(this));
    }

    private final void d0() {
        if (this.p == false) goto L5;
        return;
    L5:
        boolean r0 = true;
        this.p = true;
        PopLevelInfo r1 = this.o;
        if (r1 == null) goto L9;
        this.f.setText(String.valueOf(r1.score));
        h0(r1.level.intValue() + 1);
    L9:
        if (this.h.getVisibility() == 0) goto L12;
        r0 = false;
    L12:
        if (r0 == false) goto L14;
        ViewGroup.LayoutParams r2 = this.c.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r3 = (RelativeLayout.LayoutParams) r2;
        r3.height = w0.d(400.0f);
        this.c.setLayoutParams(r3);
    L14:
        this.g.setText(x0.k(R.string.btn_ok));
        this.k.setText(x0.k(R.string.ktv_current_month_level));
        com.yy.hiyo.ktvtool.base.report.b.a.f(this.b);
    }

    private final void f0() {
        if (this.p == true) goto L5;
        return;
    L5:
        this.p = false;
        k.E(this.h);
        PopLevelInfo r0 = this.n;
        if (r0 == null) goto L8;
        this.f.setText(String.valueOf(r0.score));
    L8:
        ViewGroup.LayoutParams r1 = this.c.getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) r1;
        r2.height = w0.d(300.0f);
        this.c.setLayoutParams(r2);
        this.g.setText(x0.k(R.string.ktv_room_popular_level_btn));
        this.k.setText(x0.k(R.string.ktv_last_month_level));
        com.yy.hiyo.ktvtool.base.report.b.a.g(this.b);
    }

    private final void h0(int r3) {
        this.m.clear();
        this.m.addAll(((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().b(r3));
        if (this.m.size() <= 0) goto L5;
        ViewGroup.LayoutParams r4 = this.i.getLayoutParams();
        r4.width = w0.d(44.0f) * this.m.size();
        this.i.setLayoutParams(r4);
        k.Y(this.h);
    L6:
        this.l.notifyDataSetChanged();
        return;
    L5:
        k.E(this.h);
        goto L6
    }

    public final void g0(@Nullable PopLevelInfo r5, @Nullable PopLevelInfo r6) {
        this.n = r5;
        this.o = r6;
        if (r6 == null) goto L5;
        KtvMedalView r0 = this.q;
        Integer r1 = r6.level;
        Intrinsics.checkNotNullExpressionValue(r1, "it.level");
        int r2 = r1.intValue();
        Long r3 = r6.uid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.uid");
        r0.U(r2, r3.longValue());
    L5:
        f0();
        if (r6 == null) goto L9;
        Long r7 = r6.uid;
        Intrinsics.checkNotNullExpressionValue(r7, "it.uid");
        c0(r7.longValue());
        return;
    }

    @NotNull
    public final String getCid() {
        return this.b;
    }

    @Nullable
    public final e0 getPanelLayer() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
