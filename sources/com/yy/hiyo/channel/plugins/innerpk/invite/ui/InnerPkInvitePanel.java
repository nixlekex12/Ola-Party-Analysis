package com.yy.hiyo.channel.plugins.innerpk.invite.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.dialog.CommonPickerListView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class InnerPkInvitePanel extends l {

    @NotNull
    public static final a m = null;

    @NotNull
    private final g a;
    private CommonPickerListView b;
    private View c;
    private View d;
    private View f;

    @Nullable
    private com.yy.hiyo.pk.base.ui.dialog.c g;
    private boolean h;

    @NotNull
    private final com.yy.hiyo.channel.plugins.innerpk.databinding.a i;

    @NotNull
    private final List<Integer> j;

    @NotNull
    private final com.yy.hiyo.channel.pk.f k;

    @Nullable
    private com.yy.hiyo.channel.plugins.audiopk.invite.data.g l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.pk.base.ui.dialog.a {
        final /* synthetic */ InnerPkInvitePanel a;

        b(InnerPkInvitePanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.pk.base.ui.dialog.a
        public void a(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            com.yy.hiyo.pk.base.ui.dialog.c r6 = InnerPkInvitePanel.b0(this.a);
            if (r6 == null) goto L5;
            r6.dismiss();
        L5:
            InnerPkInvitePanel.f0(this.a, new com.yy.hiyo.channel.plugins.audiopk.invite.data.l("", r4, true));
            com.yy.hiyo.channel.cbase.e.b.putString("key_inner_pk_punishment", r4);
        }
    }

    public static final class c implements Animation.AnimationListener {
        final /* synthetic */ InnerPkInvitePanel a;
        final /* synthetic */ View b;

        c(InnerPkInvitePanel r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r2) {
            InnerPkInvitePanel.d0(this.a, false);
            this.b.setAlpha(1.0f);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r2) {
            InnerPkInvitePanel.d0(this.a, true);
            this.b.setAlpha(0.5f);
        }
    }

    static {
        m = new a(null);
    }

    public InnerPkInvitePanel(@NotNull Context r4, @NotNull g r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "panelListener");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.innerpk.databinding.a r7 = com.yy.hiyo.channel.plugins.innerpk.databinding.a.c(r1);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(LayoutInn…itePanelBinding::inflate)");
        this.i = r7;
        ArrayList r0 = new ArrayList();
        this.j = r0;
        this.k = new com.yy.hiyo.channel.pk.f(r4, r0);
        setContent(r7.b());
        ViewGroup.LayoutParams r8 = r7.b().getLayoutParams();
        Intrinsics.f(r8, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r9 = (RelativeLayout.LayoutParams) r8;
        r9.width = -1;
        r9.height = w0.d(312.0f);
        r9.addRule(12);
        r7.b().setLayoutParams(r9);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.innerpk.databinding.a.c(r10);
        goto L7
    }

    public static /* synthetic */ void U(InnerPkInvitePanel r0, View r1) {
        n0(r0, r1);
    }

    public static /* synthetic */ void V(InnerPkInvitePanel r0, View r1) {
        h0(r0, r1);
    }

    public static /* synthetic */ void W(InnerPkInvitePanel r0, View r1) {
        i0(r0, r1);
    }

    public static /* synthetic */ void X(InnerPkInvitePanel r0, View r1) {
        j0(r0, r1);
    }

    public static /* synthetic */ void Y(InnerPkInvitePanel r0, View r1) {
        o0(r0, r1);
    }

    public static /* synthetic */ void Z(InnerPkInvitePanel r0, View r1) {
        k0(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.pk.base.ui.dialog.c b0(InnerPkInvitePanel r0) {
        return r0.g;
    }

    public static final /* synthetic */ g c0(InnerPkInvitePanel r0) {
        return r0.a;
    }

    public static final /* synthetic */ void d0(InnerPkInvitePanel r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void f0(InnerPkInvitePanel r0, com.yy.hiyo.channel.plugins.audiopk.invite.data.l r1) {
        r0.setPunish(r1);
    }

    private final void g0() {
        this.i.b.setOnClickListener(new com.yy.hiyo.channel.plugins.innerpk.invite.ui.c(this));
        this.i.c.setOnClickListener(new d(this));
        this.i.h.setOnClickListener(new e(this));
        this.i.q.setOnClickListener(new f(this));
        k.k(this.i.i, 0, new InnerPkInvitePanel$initConfigView$5(this), 1, null);
    }

    private static final void h0(InnerPkInvitePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.D();
    }

    private static final void i0(InnerPkInvitePanel r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.t0(r2);
        com.yy.hiyo.channel.plugins.audiopk.invite.data.l r3 = r1.q0();
        if (r3 == null) goto L6;
        r1.setPunish(r3);
        return;
    }

    private final void initView() {
        View r0 = findViewById(R.id.timeListView);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.timeListView)");
        this.b = (CommonPickerListView) r0;
        View r1 = findViewById(R.id.timePickCancelTv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.timePickCancelTv)");
        this.c = r1;
        View r2 = findViewById(R.id.timePickOkTv);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.timePickOkTv)");
        this.d = r2;
        View r3 = findViewById(R.id.timePickTitleTv);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.timePickTitleTv)");
        this.f = r3;
        ViewGroup.LayoutParams r4 = this.i.m.getLayoutParams();
        if ((r4 instanceof FrameLayout.LayoutParams) == false) goto L5;
        FrameLayout.LayoutParams r5 = (FrameLayout.LayoutParams) r4;
    L6:
        if (r5 == null) goto L8;
        r5.topMargin = CommonExtensionsKt.d(10).intValue();
        this.i.m.setLayoutParams(r5);
    L8:
        g0();
        m0();
        return;
    L5:
        r5 = null;
        goto L6
    }

    private static final void j0(InnerPkInvitePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.r0();
    }

    private static final void k0(InnerPkInvitePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.setTimePickerVisible(true);
    }

    private final void m0() {
        this.i.n.setOnClickListener(new com.yy.hiyo.channel.plugins.innerpk.invite.ui.a(this));
        this.i.o.setOnClickListener(new com.yy.hiyo.channel.plugins.innerpk.invite.ui.b(this));
        this.i.m.setAdapter(this.k);
        this.i.m.setClickable(false);
    }

    private static final void n0(InnerPkInvitePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.setTimePickerVisible(false);
    }

    private static final void o0(InnerPkInvitePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.setTimePickerVisible(false);
        r0.p0();
    }

    private final void p0() {
        int r0 = this.i.m.b(this.j.size());
        if (r0 >= 0) goto L6;
        r0 = 0;
    L6:
        if (this.j.size() <= r0) goto L9;
        long r1 = this.j.get(r0).intValue();
        this.a.A0(r1);
        setDurationTime(r1);
        return;
    }

    private final com.yy.hiyo.channel.plugins.audiopk.invite.data.l q0() {
        com.yy.hiyo.channel.plugins.audiopk.invite.data.g r0 = this.l;
        if (r0 != null) goto L6;
        return null;
    L6:
        Intrinsics.e(r0);
        int r1 = r0.g().size();
        int r2 = (int) (Math.random() * ((double) r1));
        com.yy.hiyo.channel.plugins.audiopk.invite.data.g r3 = this.l;
        Intrinsics.e(r3);
        return r3.g().get(r2);
    }

    private final void r0() {
        Context r0 = getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((FragmentActivity) r0).getWindow().setSoftInputMode(48);
        if (this.g != null) goto L5;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        this.g = new com.yy.hiyo.pk.base.ui.dialog.c(r1, new b(this));
    L5:
        String r2 = this.i.h.getText().toString();
        com.yy.hiyo.pk.base.ui.dialog.c r3 = this.g;
        if (r3 == null) goto L8;
        r3.I(131072, r2);
    L8:
        com.yy.hiyo.pk.base.ui.dialog.c r4 = this.g;
        if (r4 == null) goto L11;
        r4.C(50);
    L11:
        com.yy.hiyo.pk.base.ui.dialog.c r5 = this.g;
        if (r5 == null) goto L15;
        r5.show();
        return;
    }

    private final void setDurationTime(long r8) {
        long r0 = 60;
        if ((r8 % r0) != 0) goto L5;
        this.i.q.setText((r8 / r0) + ' ' + x0.k(R.string.tip_wemeet_minutes));
        return;
    L5:
        this.i.q.setText(r8 + " S");
    }

    private final void setPunish(com.yy.hiyo.channel.plugins.audiopk.invite.data.l r2) {
        this.a.O0(r2);
        this.i.h.setText(r2.b());
    }

    private final void setTimePickerVisible(boolean r2) {
        if (r2 == false) goto L4;
        int r3 = 0;
    L5:
        this.i.d.setVisibility(r3);
        return;
    L4:
        r3 = 8;
        goto L5
    }

    private final void t0(View r3) {
        if (r3.getContext() != null) goto L5;
        return;
    L5:
        if (this.h == true) goto L10;
        Animation r0 = AnimationUtils.loadAnimation(getContext(), R.anim.pk_content_refresh_anim);
        r0.setAnimationListener(new c(this, r3));
        r3.startAnimation(r0);
        return;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        this.a.m();
    }

    public final void setInviteConfig(@NotNull com.yy.hiyo.channel.plugins.audiopk.invite.data.g r4) {
        Intrinsics.checkNotNullParameter(r4, "config");
        this.l = r4;
        setDurationTime(r4.a());
        com.yy.hiyo.channel.plugins.audiopk.invite.data.l r5 = q0();
        if (r5 == null) goto L9;
        String r0 = com.yy.hiyo.channel.cbase.e.b.getString("key_inner_pk_punishment", "");
        if (TextUtils.isEmpty(r0) == true) goto L7;
        Intrinsics.e(r0);
        r5 = new com.yy.hiyo.channel.plugins.audiopk.invite.data.l("", r0, true);
    L7:
        setPunish(r5);
        return;
    }

    public final void setTimePickerData(@NotNull List<Integer> r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.j.clear();
        this.j.addAll(r3);
        this.k.notifyDataSetChanged();
        if (this.j.size() <= 0) goto L6;
        this.i.m.e(0L, this.j.size());
        return;
    }
}
