package com.yy.hiyo.pk.video.business.invite.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.dialog.CommonPickerListView;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.dd;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import com.yy.hiyo.pk.databinding.m;
import com.yy.hiyo.pk.video.business.invite.IInviteCallback;
import com.yy.hiyo.pk.video.business.invite.ui.view.PkLevelExtView;
import com.yy.hiyo.pk.video.business.invite.vh.PkLevelInfoItem;
import com.yy.hiyo.pk.video.business.invite.vh.p;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkReInviteDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements a {

    @Nullable
    private final IInviteCallback a;
    private CommonPickerListView b;
    private View c;
    private View d;
    private View f;

    @NotNull
    private final List<com.yy.hiyo.pk.video.data.entity.a> g;

    @NotNull
    private final kotlin.j h;

    @Nullable
    private com.yy.hiyo.pk.video.data.entity.h i;

    @Nullable
    private b j;

    @NotNull
    private String k;
    private long l;

    @NotNull
    private final List<Integer> m;

    @NotNull
    private final com.yy.hiyo.channel.pk.f n;

    @NotNull
    private final m o;
    private int p;

    @NotNull
    private final List<WeakReference<CommonEffectsPlayer>> q;

    @NotNull
    private final kotlin.j r;

    public PkReInviteDialog(@NotNull final Context r2, @Nullable IInviteCallback r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, R.style.normal_yydialog);
        this.a = r3;
        this.g = new ArrayList();
        this.h = k.b(PkReInviteDialog$adapter$2.INSTANCE);
        this.k = "";
        ArrayList r4 = new ArrayList();
        this.m = r4;
        this.n = new com.yy.hiyo.channel.pk.f(r2, r4);
        m r5 = m.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r5, "inflate(layoutInflater)");
        this.o = r5;
        this.p = CommonExtensionsKt.d(296).intValue();
        this.q = new ArrayList();
        this.r = k.b(new PkReInviteDialog$mPkLevelExtView$2(r2, this));
        setContentView(r5.b());
        Window r6 = getWindow();
        if (r6 == null) goto L5;
        WindowManager.LayoutParams r7 = r6.getAttributes();
    L6:
        if (r7 == null) goto L8;
        r7.gravity = 80;
        r7.width = -1;
        r7.height = this.p;
        r7.dimAmount = 0.0f;
    L8:
        if (r6 == null) goto L10;
        r6.setAttributes(r7);
        r6.getDecorView().setPadding(0, 0, 0, 0);
        r6.setWindowAnimations(R.style.bottom_dialog_anim);
    L10:
        H();
        return;
    L5:
        r7 = null;
        goto L6
    }

    public static final /* synthetic */ void B(PkReInviteDialog r0, boolean r1) {
        r0.T(r1);
    }

    private final void C() {
        T(false);
    }

    private final me.drakeet.multitype.f D() {
        return (me.drakeet.multitype.f) this.h.getValue();
    }

    private final PkLevelExtView E() {
        return (PkLevelExtView) this.r.getValue();
    }

    private final int F() {
        List<?> r0 = D().s();
        Intrinsics.checkNotNullExpressionValue(r0, "adapter.items");
        Iterator<T> r1 = r0.iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L12;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L9;
        r.v();
    L9:
        if ((r3 instanceof com.yy.hiyo.pk.video.data.entity.h) == true) goto L10;
        r2 = r4;
        goto L4
    L10:
        return r2;
    L12:
        return -1;
    }

    private final void H() {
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
        YYRecyclerView r4 = this.o.b;
        r4.setLayoutManager(new LinearLayoutManager(r4.getContext(), 1, false));
        CommonPickerListView r5 = null;
        D().w(com.yy.hiyo.pk.video.data.entity.h.class, p.a.c(p.u, this, false, 2, null));
        D().w(com.yy.hiyo.pk.video.data.entity.d.class, PkLevelInfoItem.h.a(this, this.q));
        this.o.b.setAdapter(D());
        CommonPickerListView r6 = this.b;
        if (r6 != null) goto L5;
        Intrinsics.x("timeListView");
        r6 = null;
    L5:
        ViewGroup.LayoutParams r7 = r6.getLayoutParams();
        if (r7 == null) goto L23;
        FrameLayout.LayoutParams r8 = (FrameLayout.LayoutParams) r7;
        r8.topMargin = w0.d(10.0f);
        r6.setLayoutParams(r8);
        this.o.c.showLoading();
        View r9 = this.c;
        if (r9 != null) goto L10;
        Intrinsics.x("timePickCancelTv");
        r9 = null;
    L10:
        r9.setOnClickListener(new i(this));
        View r10 = this.d;
        if (r10 != null) goto L13;
        Intrinsics.x("timePickOkTv");
        r10 = null;
    L13:
        r10.setOnClickListener(new j(this));
        CommonPickerListView r11 = this.b;
        if (r11 != null) goto L16;
        Intrinsics.x("timeListView");
        r11 = null;
    L16:
        r11.setAdapter(this.n);
        CommonPickerListView r12 = this.b;
        if (r12 != null) goto L19;
        Intrinsics.x("timeListView");
    L20:
        r5.setClickable(false);
        return;
    L19:
        r5 = r12;
        goto L20
    L23:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    private static final void I(PkReInviteDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.C();
    }

    private static final void K(PkReInviteDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.C();
        r0.L();
    }

    private final void L() {
        CommonPickerListView r0 = this.b;
        com.yy.hiyo.pk.video.data.entity.h r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("timeListView");
        r0 = null;
    L5:
        int r2 = r0.b(this.m.size());
        if (this.m.size() <= r2) goto L25;
        long r3 = this.m.get(r2).intValue();
        this.l = r3;
        b r4 = this.j;
        boolean r5 = false;
        if (r4 == null) goto L10;
        r4.Q(this.k, false, r3);
    L10:
        List<?> r6 = D().s();
        if (r6 != null) goto L13;
    L14:
        r5 = true;
    L15:
        if (r5 == true) goto L26;
        int r7 = F();
        if (r7 < 0) goto L27;
        Object r8 = D().s().get(r7);
        if ((r8 instanceof com.yy.hiyo.pk.video.data.entity.h) == false) goto L21;
        r1 = (com.yy.hiyo.pk.video.data.entity.h) r8;
    L21:
        if (r1 == null) goto L23;
        r1.l(this.l);
        r1.k(this.k);
    L23:
        D().notifyItemChanged(r7);
        return;
    L27:
        return;
    L26:
        return;
    L13:
        if (r6.isEmpty() == false) goto L15;
    }

    private final void N(int r3) {
        if (this.p != r3) goto L5;
        return;
    L5:
        this.p = r3;
        Window r4 = getWindow();
        if (r4 == null) goto L8;
        WindowManager.LayoutParams r0 = r4.getAttributes();
    L9:
        if (r0 == null) goto L12;
        r0.height = this.p;
        r4.setAttributes(r0);
        return;
    L12:
        return;
    L8:
        r0 = null;
        goto L9
    }

    private final void S() {
        this.m.clear();
        dd r0 = (dd) UnifyConfig.INSTANCE.getConfigData(BssCode.VIDEO_PK_CONFIG);
        if (r0 == null) goto L5;
        this.m.addAll(r0.f());
    L5:
        this.n.notifyDataSetChanged();
        if (this.m.size() <= 1) goto L12;
        CommonPickerListView r1 = this.b;
        if (r1 != null) goto L10;
        Intrinsics.x("timeListView");
        r1 = null;
    L10:
        r1.e(1L, this.m.size());
        return;
    }

    private final void T(boolean r8) {
        View r6 = null;
        if (r8 == false) goto L18;
        CommonPickerListView r9 = this.b;
        if (r9 != null) goto L7;
        Intrinsics.x("timeListView");
        r9 = null;
    L7:
        r9.setVisibility(0);
        View r10 = this.c;
        if (r10 != null) goto L10;
        Intrinsics.x("timePickCancelTv");
        r10 = null;
    L10:
        r10.setVisibility(0);
        View r11 = this.d;
        if (r11 != null) goto L13;
        Intrinsics.x("timePickOkTv");
        r11 = null;
    L13:
        r11.setVisibility(0);
        View r12 = this.f;
        if (r12 != null) goto L16;
        Intrinsics.x("timePickTitleTv");
    L17:
        r6.setVisibility(0);
        this.o.b.setVisibility(8);
        return;
    L16:
        r6 = r12;
        goto L17
    L18:
        CommonPickerListView r13 = this.b;
        if (r13 != null) goto L21;
        Intrinsics.x("timeListView");
        r13 = null;
    L21:
        r13.setVisibility(8);
        View r14 = this.c;
        if (r14 != null) goto L24;
        Intrinsics.x("timePickCancelTv");
        r14 = null;
    L24:
        r14.setVisibility(8);
        View r15 = this.d;
        if (r15 != null) goto L27;
        Intrinsics.x("timePickOkTv");
        r15 = null;
    L27:
        r15.setVisibility(8);
        View r16 = this.f;
        if (r16 != null) goto L30;
        Intrinsics.x("timePickTitleTv");
    L31:
        r6.setVisibility(8);
        this.o.b.setVisibility(0);
        return;
    L30:
        r6 = r16;
        goto L31
    }

    public static /* synthetic */ void p(PkReInviteDialog r0, View r1) {
        I(r0, r1);
    }

    public static /* synthetic */ void r(PkReInviteDialog r0, View r1) {
        K(r0, r1);
    }

    public static final /* synthetic */ m s(PkReInviteDialog r0) {
        return r0.o;
    }

    public static final /* synthetic */ List v(PkReInviteDialog r0) {
        return r0.q;
    }

    public static final /* synthetic */ IInviteCallback z(PkReInviteDialog r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void A(@NotNull String r1) {
        a.C2215a.a(this, r1);
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void J() {
        IInviteCallback r0 = this.a;
        if (r0 == null) goto L6;
        r0.jumpToVideoPkRankListPage();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.c
    public void M(boolean r2) {
        E().M(r2);
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void O() {
        b r0 = this.j;
        if (r0 == null) goto L6;
        r0.O();
        return;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void P(@NotNull com.yy.hiyo.pk.video.data.entity.h r3, @Nullable com.yy.hiyo.pk.video.data.entity.d r4) {
        Intrinsics.checkNotNullParameter(r3, "config");
        if (this.o.b.getVisibility() == 0) goto L5;
        this.o.b.setVisibility(0);
    L5:
        this.o.c.hideAllStatus();
        this.i = r3;
        this.g.clear();
        if (r4 == null) goto L8;
        this.g.add(r4);
    L8:
        E().y(r4);
        this.g.add(r3);
        r3.o(Boolean.TRUE);
        D().y(this.g);
        D().notifyDataSetChanged();
        if (r4 == null) goto L12;
        N(CommonExtensionsKt.d(480).intValue());
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void Q(@NotNull String r4, boolean r5, long r6) {
        Intrinsics.checkNotNullParameter(r4, "text");
        this.k = r4;
        if (r6 <= 0) goto L5;
        this.l = r6;
    L5:
        if (r5 == true) goto L10;
        b r7 = this.j;
        if (r7 == null) goto L11;
        r7.Q(r4, false, this.l);
        return;
    L11:
        return;
    }

    public final void R(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.j = r2;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void T0(boolean r1) {
        a.C2215a.d(this, r1);
    }

    public final void U(@Nullable com.yy.hiyo.pk.video.data.entity.d r4) {
        E().y(r4);
        if (r4 == null) goto L15;
        if ((!this.g.isEmpty()) == false) goto L22;
        com.yy.hiyo.pk.video.data.entity.a r1 = this.g.get(0);
        if (Intrinsics.c(r1, r4) == false) goto L10;
        return;
    L10:
        if ((r1 instanceof com.yy.hiyo.pk.video.data.entity.d) == false) goto L12;
        this.g.set(0, r4);
        D().notifyItemChanged(0);
    L13:
        int r5 = 480;
    L20:
        N(CommonExtensionsKt.d(Integer.valueOf(r5)).intValue());
        return;
    L12:
        this.g.add(0, r4);
        D().notifyItemInserted(0);
        goto L13
    L22:
        return;
    L15:
        if ((!this.g.isEmpty()) == false) goto L23;
        com.yy.hiyo.pk.video.data.entity.a r6 = this.g.get(0);
        if ((r6 instanceof com.yy.hiyo.pk.video.data.entity.d) == true) goto L19;
        return;
    L19:
        this.g.remove(r6);
        D().notifyItemRemoved(0);
        r5 = 296;
        goto L20
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.a
    public void b(@Nullable PkUserData r4) {
        if (r4 == null) goto L7;
        IInviteCallback r0 = this.a;
        if (r0 == null) goto L8;
        r0.showUserCard(r4.getUid());
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.a
    public void d(@Nullable PkUserData r5) {
        if (r5 == null) goto L7;
        IInviteCallback r0 = this.a;
        if (r0 == null) goto L8;
        r0.invite(r5, this.k, this.l);
        return;
    L8:
        return;
    }

    public final void destroy() {
        Iterator<T> r0 = this.q.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        CommonEffectsPlayer r1 = (CommonEffectsPlayer) ((WeakReference) r0.next()).get();
        if (r1 == null) goto L4;
        r1.destroy();
        goto L4
    L8:
        this.q.clear();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        View r0 = this.d;
        if (r0 != null) goto L6;
        Intrinsics.x("timePickOkTv");
        r0 = null;
    L6:
        if (r0.getVisibility() != 0) goto L9;
        C();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.c
    public void g() {
        E().g();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void h() {
        b r0 = this.j;
        if (r0 == null) goto L6;
        r0.h();
        return;
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void h1() {
        T(true);
        S();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void i1() {
        a.C2215a.c(this);
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.b
    public void j() {
        a.C2215a.b(this);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        E().q();
    }

    @Override // com.yy.hiyo.pk.video.business.invite.ui.c
    public void x() {
        E().x();
    }
}
