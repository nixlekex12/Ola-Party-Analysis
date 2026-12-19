package com.yy.hiyo.cactivity.create;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.cactivity.edit.ActivityEditWindow;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.span.ChainSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.AwardConfig;
import net.ihago.channel.srv.callact.AwardGift;
import net.ihago.channel.srv.callact.AwardGrade;
import net.ihago.channel.srv.callact.AwardRankType;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActivityCreateWindow_AwardKt {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AwardRankType.values().length];
            r0[AwardRankType.ART_GIFT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[AwardRankType.ART_INTERACTION.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ com.yy.framework.core.t b;
        final /* synthetic */ ActivityCreateWindow c;

        public b(View r1, com.yy.framework.core.t r2, ActivityCreateWindow r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            this.a.removeOnAttachStateChangeListener(this);
            com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.g1, this.b);
            this.c.setTag(R.id.view_objects_tag_notify, null);
        }
    }

    public static final class c implements h0 {
        final /* synthetic */ Function0<Unit> a;

        c(Function0<Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.a.invoke();
        }
    }

    private static final boolean A(String r3) {
        boolean r4 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).Q().d(r3).b().b();
        com.yy.base.logger.m.l("ActivityCreateWindow.Award", "isEntryVisible " + r4, new Object[0]);
        return r4;
    }

    public static final boolean B(@NotNull ActivityCreateWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Switch r0 = r(r3).d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.awardSwitch");
        if (r0.getVisibility() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L8;
    L10:
        return false;
    L8:
        if (r(r3).d.isChecked() == false) goto L10;
        return true;
    L5:
        r1 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void C(final ActivityCreateWindow r9, final y r10) {
        int r1 = 0;
        com.yy.base.logger.m.l("ActivityCreateWindow.Award", "onAwardAdded, award.type " + r10.c() + ", award = " + r10, new Object[0]);
        LinearLayout r0 = r(r9).f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.awardsLayout");
        Iterator<View> r2 = com.yy.weight.extensions.l.b(r0).iterator();
    L3:
        AttributeSet r5 = null;
        Object[] r6 = 0;
        if (r2.hasNext() == false) goto L15;
        View r3 = r2.next();
        View r7 = r3;
        if ((r7 instanceof AwardCardView) == false) goto L12;
        AwardCardView r8 = (AwardCardView) r7;
        if (r8.c().c() != r10.c()) goto L10;
    L11:
        boolean r11 = true;
    L13:
        if (r11 == false) goto L3;
    L17:
        if ((r3 instanceof AwardCardView) == false) goto L19;
        final AwardCardView r4 = (AwardCardView) r3;
    L20:
        int r12 = 2;
        if (r4 != null) goto L23;
        Context r13 = r9.getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "context");
        r4 = new AwardCardView(r13, r5, r12, r6 == true ? 1 : 0);
        r(r9).f.addView(r4);
        r4.i(new ActivityCreateWindow_AwardKt$onAwardAdded$cardView$2$1(r4, r10, r9));
    L23:
        r4.f(r10);
        LinearLayout r14 = r(r9).f;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.awardsLayout");
        com.yy.weight.extensions.k.Y(r14);
        TextView r15 = r(r9).b;
        if (r(r9).f.getChildCount() != 2) goto L26;
        r1 = 8;
    L26:
        r15.setVisibility(r1);
        float r16 = 20;
        r(r9).i.setText(ChainSpan.b.c(ChainSpan.h, null, 1, null).append(x0.k(R.string.ca_create_btn_text)).append("(").q(R.drawable.icon_diamond_36, com.yy.weight.span.d.a(w0.d(r16), w0.d(r16)), com.yy.weight.span.c.f()).append("" + s0.a.c(v(r9))).append(")").l());
        r9.ed();
        return;
    L19:
        r4 = null;
        goto L20
    L10:
        if (r8.c().c() == p().c()) goto L11;
    L12:
        r11 = false;
        goto L13
    L15:
        r3 = null;
        goto L17
    }

    private static final void D(AwardRankType r3) {
        p().f(r3);
        StringBuilder r0 = new StringBuilder();
        if (com.yy.appbase.envsetting.a.j().k() == false) goto L5;
        String r1 = "https://www.ihago.net/a/topic-activity/setting.html";
    L6:
        r0.append(r1);
        r0.append('?');
        r0.append(UriProvider.e());
        String r2 = r0.toString();
        com.yy.base.logger.m.l("ActivityCreateWindow.Award", "openH5SettingPage, type: " + r3 + ", url: " + r2, new Object[0]);
        WebEnvSettings r4 = new WebEnvSettings();
        r4.hideMinimizedRoomPanel = true;
        r4.url = r2;
        ((com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class)).loadUrl(r4);
        return;
    L5:
        r1 = "https://test.ihago.net/a/topic-activity/setting.html";
        goto L6
    }

    private static final void E(ActivityCreateWindow r1, com.yy.hiyo.cactivity.databinding.l r2) {
        r1.setTag(R.id.award_container, r2);
    }

    private static final void F(Function2<? super FrameLayout, ? super Function0<Unit>, ? extends View> r4, final boolean r5, int r6, final Function0<Unit> r7) {
        AbstractWindow r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f();
        ViewGroup r1 = r0.getBarLayer();
        if (r1 != null) goto L6;
        r1 = r0.getBaseLayer();
    L6:
        final FrameLayout r2 = new FrameLayout(r1.getContext());
        r1.addView(r2, -1, -1);
        final ActivityCreateWindow_AwardKt$showDialogView$dismiss$1 r3 = new ActivityCreateWindow_AwardKt$showDialogView$dismiss$1(r2, r1);
        View r8 = r4.invoke(r2, r3);
        if (r8.getParent() != null) goto L9;
    L17:
        r2.addView(r8);
        r2.setOnClickListener(new m(r5, r3, r7));
        ValueAnimator r9 = ValueAnimator.ofArgb(new int[]{0, r6});
        r9.addUpdateListener(new n(r2));
        r9.start();
        return;
    L9:
        if ((r8.getParent() instanceof ViewGroup) == false) goto L17;
        ViewParent r10 = r8.getParent();     // Catch: Exception -> L12
        Intrinsics.f(r10, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L12
        ((ViewGroup) r10).removeView(r8);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L17;
        throw e;
    }

    private static final void G(boolean r0, Function0 r1, Function0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$dismiss");
        if (r0 == false) goto L8;
        r1.invoke();
        if (r2 == null) goto L9;
        r2.invoke();
        return;
    L9:
        return;
    }

    private static final void H(FrameLayout r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "$frameLayout");
        Intrinsics.checkNotNullParameter(r2, "it");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Int");
        r1.setBackgroundColor(((Integer) r3).intValue());
    }

    public static final void I(@NotNull ActivityCreateWindow r2, @NotNull final Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "next");
        F(new ActivityCreateWindow_AwardKt$showPayConfirmDialog$1(r2, r3), false, CommonExtensionsKt.F(-16777216, 0.2f), new ActivityCreateWindow_AwardKt$showPayConfirmDialog$2(r3));
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().forceReq();
    }

    public static final void J(@NotNull ActivityCreateWindow r2, @NotNull final Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "next");
        F(new ActivityCreateWindow_AwardKt$showPaySuccessDialog$1(r2, r3), true, CommonExtensionsKt.F(-16777216, 0.2f), new ActivityCreateWindow_AwardKt$showPaySuccessDialog$2(r3));
    }

    private static final void K(ActivityCreateWindow r3, Function0<Unit> r4) {
        f0 r5 = f0.b().e(x0.k(R.string.ca_pre_recharge_diamond)).c(true).f(x0.k(R.string.ca_buy_now)).d(new c(r4)).a();
        com.yy.base.logger.m.l("ActivityCreateWindow.Award", "showPreRechargeDialog", new Object[0]);
        new com.yy.framework.core.ui.dialog.frame.h(r3.getContext()).x(r5);
    }

    public static final void L(@NotNull ActivityCreateWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        K(r1, ActivityCreateWindow_AwardKt$showRechargeDialog$1.INSTANCE);
    }

    private static final y M(String r9) {
        Object r10 = com.yy.base.utils.json.a.b(r9, c0.class);
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.hiyo.cactivity.create.H5AwardConfig");
        c0 r11 = (c0) r10;
        AwardRankType r2 = AwardRankType.fromValue(r11.c());
        Intrinsics.checkNotNullExpressionValue(r2, "fromValue(h5.type)");
        List<e0> r12 = r11.b();
        ArrayList r4 = new ArrayList(kotlin.collections.r.w(r12, 10));
        Iterator<T> r13 = r12.iterator();
        int r1 = 0;
    L4:
        if (r13.hasNext() == false) goto L15;
        Object r3 = r13.next();
        int r5 = r1 + 1;
        if (r1 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        e0 r6 = (e0) r3;
        String r7 = s(r5);
        if (r7.length() != 0) goto L11;
        boolean r8 = true;
    L12:
        if (r8 == false) goto L14;
        r7 = r6.a().d();
    L14:
        r4.add(new b0(r7, r6.a().b(), r6.b(), r6.a().a()));
        r1 = r5;
        goto L4
    L11:
        r8 = false;
        goto L12
    L15:
        String r14 = null;
        return new y(r2, r14, r4, 2, null);
    }

    private static final AwardConfig N(String r10) {
        Object r11 = com.yy.base.utils.json.a.b(r10, c0.class);
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.hiyo.cactivity.create.H5AwardConfig");
        c0 r12 = (c0) r11;
        AwardConfig.Builder r0 = AwardConfig.ADAPTER.decode(ByteString.EMPTY).newBuilder();
        r0.rank_type = r12.c();
        r0.master_join = r12.a();
        List<e0> r13 = r12.b();
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r13, 10));
        Iterator<T> r14 = r13.iterator();
        int r2 = 0;
    L4:
        if (r14.hasNext() == false) goto L9;
        Object r3 = r14.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        e0 r5 = (e0) r3;
        r1.add(new AwardGrade.Builder().grade_type(Integer.valueOf(r4)).winner_limit(Long.valueOf(r5.b())).gift(new AwardGift(Long.valueOf(r5.a().c()), r5.a().d(), Long.valueOf(r5.a().a()), r5.a().b())).build());
        r2 = r4;
        goto L4
    L9:
        r0.grades = r1;
        AwardConfig r15 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r15, "ADAPTER.decode(ByteStrin…       }\n        .build()");
        return r15;
    }

    public static /* synthetic */ void a(ActivityCreateWindow r0, com.yy.framework.core.y r1) {
        n(r0, r1);
    }

    public static /* synthetic */ void b(ActivityCreateWindow r0, com.yy.framework.core.t r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void c(boolean r0, Function0 r1, Function0 r2, View r3) {
        G(r0, r1, r2, r3);
    }

    public static /* synthetic */ void d(FrameLayout r0, ValueAnimator r1) {
        H(r0, r1);
    }

    public static /* synthetic */ void e(com.yy.hiyo.cactivity.databinding.l r0, ActivityCreateWindow r1, CompoundButton r2, boolean r3) {
        x(r0, r1, r2, r3);
    }

    public static /* synthetic */ void f(com.yy.hiyo.cactivity.databinding.l r0, View r1) {
        y(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.cactivity.base.service.a g() {
        return p();
    }

    public static final /* synthetic */ com.yy.hiyo.cactivity.databinding.l h(ActivityCreateWindow r0) {
        return r(r0);
    }

    public static final /* synthetic */ long i() {
        return t();
    }

    public static final /* synthetic */ String j(AwardRankType r0) {
        return u(r0);
    }

    public static final /* synthetic */ int k(ActivityCreateWindow r0) {
        return v(r0);
    }

    public static final /* synthetic */ void l(AwardRankType r0) {
        D(r0);
    }

    private static final void m(final ActivityCreateWindow r3) {
        final com.yy.framework.core.t r0 = new q(r3);
        r3.setTag(R.id.view_objects_tag_notify, r0);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.g1, r0);
        r3.post(new r(r3, r0));
    }

    private static final void n(ActivityCreateWindow r5, com.yy.framework.core.y r6) {
        Intrinsics.checkNotNullParameter(r5, "$this_addAwardNotifyListener");
        if (r6.a != com.yy.appbase.notify.a.g1) goto L16;
        Object r7 = r6.b;
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Pair<net.ihago.channel.srv.callact.AwardRankType, kotlin.String>");
        Pair r8 = (Pair) r7;
        AwardRankType r0 = (AwardRankType) r8.component1();
        String r9 = (String) r8.component2();
        boolean r2 = false;
        com.yy.base.logger.m.l("ActivityCreateWindow.Award", "addAwardNotifyListener, onNotify: type=" + r0 + ", json=" + r9, new Object[0]);
        if (r9.length() <= 0) goto L7;
        r2 = true;
    L7:
        if (r2 == false) goto L13;
        if (Intrinsics.c(r9, "{}") == true) goto L13;
        if (r0 != AwardRankType.ART_GIFT) goto L13;
    L14:
        C(r5, M(r9));
        return;
    L13:
        if (r0 == AwardRankType.ART_INTERACTION) goto L14;
        return;
    }

    private static final void o(ActivityCreateWindow r2, com.yy.framework.core.t r3) {
        Intrinsics.checkNotNullParameter(r2, "$this_addAwardNotifyListener");
        Intrinsics.checkNotNullParameter(r3, "$listener");
        if (ViewCompat.a0(r2) == true) goto L5;
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.g1, r3);
        r2.setTag(R.id.view_objects_tag_notify, null);
        return;
    L5:
        r2.addOnAttachStateChangeListener(new b(r2, r3, r2));
    }

    private static final com.yy.hiyo.cactivity.base.service.a p() {
        return ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).Ht().d();
    }

    @NotNull
    public static final List<AwardConfig> q(@NotNull ActivityCreateWindow r10) {
        Intrinsics.checkNotNullParameter(r10, "<this>");
        StringBuilder r11 = new StringBuilder();
        r11.append("getAwards ");
        Map<AwardRankType, String> r0 = p().b();
        ArrayList r1 = new ArrayList(r0.size());
        Iterator<Map.Entry<AwardRankType, String>> r2 = r0.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        Map.Entry<AwardRankType, String> r3 = r2.next();
        r1.add("type: " + r3.getKey() + ", json: " + r3.getValue());
        goto L4
    L6:
        r11.append(kotlin.collections.r.r0(r1, null, null, null, 0, null, null, 63, null));
        com.yy.base.logger.m.l("ActivityCreateWindow.Award", r11.toString(), new Object[0]);
        Map<AwardRankType, String> r12 = p().b();
        LinkedHashMap r4 = new LinkedHashMap();
        Iterator<Map.Entry<AwardRankType, String>> r13 = r12.entrySet().iterator();
    L8:
        if (r13.hasNext() == false) goto L20;
        Map.Entry<AwardRankType, String> r5 = r13.next();
        boolean r6 = true;
        if (r5.getValue().length() <= 0) goto L12;
        boolean r7 = true;
    L13:
        if (r7 == true) goto L15;
    L17:
        r6 = false;
    L18:
        if (r6 == false) goto L8;
        r4.put(r5.getKey(), r5.getValue());
        goto L8
    L15:
        if (Intrinsics.c(r5.getValue(), "{}") == true) goto L17;
    L12:
        r7 = false;
        goto L13
    L20:
        ArrayList r14 = new ArrayList(r4.size());
        Iterator r8 = r4.entrySet().iterator();
    L22:
        if (r8.hasNext() == false) goto L24;
        r14.add(N((String) ((Map.Entry) r8.next()).getValue()));
        goto L22
    L24:
        return r14;
    }

    private static final com.yy.hiyo.cactivity.databinding.l r(ActivityCreateWindow r1) {
        Object r2 = r1.getTag(R.id.award_container);
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.cactivity.databinding.LayoutChannelActivityCreateWindowBinding");
        return (com.yy.hiyo.cactivity.databinding.l) r2;
    }

    private static final String s(int r1) {
        if (r1 != 1) goto L5;
        String r2 = x0.k(R.string.ca_award_first_grade);
        String r0 = "getString(R.string.ca_award_first_grade)";
    L18:
        Intrinsics.checkNotNullExpressionValue(r2, r0);
        return r2;
    L5:
        if (r1 != 2) goto L7;
        r2 = x0.k(R.string.ca_award_second_grade);
        r0 = "getString(R.string.ca_award_second_grade)";
        goto L18
    L7:
        if (r1 != 3) goto L9;
        r2 = x0.k(R.string.ca_award_third_grade);
        r0 = "getString(R.string.ca_award_third_grade)";
        goto L18
    L9:
        if (r1 != 4) goto L11;
        r2 = x0.k(R.string.ca_award_fourth_grade);
        r0 = "getString(R.string.ca_award_fourth_grade)";
        goto L18
    L11:
        if (r1 == 5) goto L13;
        return "";
    L13:
        r2 = x0.k(R.string.ca_award_fifth_grade);
        r0 = "getString(R.string.ca_award_fifth_grade)";
        goto L18
    }

    private static final long t() {
        return CommonExtensionsKt.p(Long.valueOf(((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().getDiamondAmount()));
    }

    private static final String u(AwardRankType r1) {
        int r2 = a.a[r1.ordinal()];
        if (r2 != 1) goto L5;
        String r3 = x0.k(R.string.ca_award_gift);
        String r0 = "getString(R.string.ca_award_gift)";
    L9:
        Intrinsics.checkNotNullExpressionValue(r3, r0);
        return r3;
    L5:
        if (r2 == 2) goto L7;
        return "";
    L7:
        r3 = x0.k(R.string.ca_award_interaction);
        r0 = "getString(R.string.ca_award_interaction)";
        goto L9
    }

    private static final int v(ActivityCreateWindow r4) {
        LinearLayout r5 = r(r4).f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.awardsLayout");
        Iterator<View> r6 = com.yy.weight.extensions.l.b(r5).iterator();
        int r0 = 0;
    L4:
        if (r6.hasNext() == false) goto L12;
        View r1 = r6.next();
        Integer r3 = null;
        if ((r1 instanceof AwardCardView) == false) goto L8;
        AwardCardView r2 = (AwardCardView) r1;
    L9:
        if (r2 == null) goto L11;
        r3 = Integer.valueOf(r2.e());
    L11:
        r0 = r0 + CommonExtensionsKt.o(r3);
        goto L4
    L8:
        r2 = null;
        goto L9
    L12:
        return r0;
    }

    public static final void w(@NotNull final ActivityCreateWindow r4, @NotNull String r5, @NotNull final com.yy.hiyo.cactivity.databinding.l r6) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "binding");
        if (A(r5) == true) goto L5;
    L7:
        boolean r7 = false;
    L8:
        com.yy.base.logger.m.l("ActivityCreateWindow.Award", "initAward isEntryVisible = " + r7 + ", window " + r4.getName(), new Object[0]);
        E(r4, r6);
        if (r7 == true) goto L12;
        YYConstraintLayout r8 = r6.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.awardContainer");
        com.yy.weight.extensions.k.E(r8);
        return;
    L12:
        YYConstraintLayout r9 = r6.c;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.awardContainer");
        com.yy.weight.extensions.k.Y(r9);
        r6.d.setOnCheckedChangeListener(new o(r6, r4));
        r6.b.setOnClickListener(new p(r6));
        float r2 = 20;
        r6.b.setText(ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.ca_award_add, com.yy.weight.span.d.a(w0.d(r2), w0.d(r2)), com.yy.weight.span.c.f()).append(x0.k(R.string.ca_add_award_setting)).l());
        m(r4);
        com.yy.hiyo.cactivity.b.b(com.yy.hiyo.cactivity.b.a, "activity_award_set_switch_show", null, 2, null);
        return;
    L5:
        if ((r4 instanceof ActivityEditWindow) == true) goto L7;
        r7 = true;
        goto L8
    }

    private static final void x(com.yy.hiyo.cactivity.databinding.l r1, ActivityCreateWindow r2, CompoundButton r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "$binding");
        Intrinsics.checkNotNullParameter(r2, "$this_initAward");
        TextView r5 = r1.b;
        if (r4 == false) goto L5;
        int r0 = 0;
    L6:
        r5.setVisibility(r0);
        if (r4 == true) goto L9;
        p().f(AwardRankType.ART_NONE);
        p().e(j0.h());
        LinearLayout r6 = r1.f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.awardsLayout");
        com.yy.weight.extensions.k.E(r6);
        r1.f.removeAllViews();
        r1.i.setText(x0.k(R.string.ca_create_btn_text));
    L9:
        r2.ed();
        com.yy.hiyo.cactivity.b r7 = com.yy.hiyo.cactivity.b.a;
        if (r4 == false) goto L12;
        String r8 = "1";
    L13:
        r7.a("activity_award_set_switch_click", j0.e(kotlin.o.a("switch_statu", r8)));
        if (r4 == false) goto L17;
        com.yy.hiyo.cactivity.b.b(r7, "add_activity_award_enter_show", null, 2, null);
        return;
    L17:
        return;
    L12:
        r8 = "2";
        goto L13
    L5:
        r0 = 8;
        goto L6
    }

    private static final void y(com.yy.hiyo.cactivity.databinding.l r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "$binding");
        LinearLayout r6 = r4.f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.awardsLayout");
        Iterator<View> r7 = com.yy.weight.extensions.l.b(r6).iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        View r8 = r7.next();
        if ((r8 instanceof AwardCardView) == false) goto L4;
    L10:
        if ((r8 instanceof AwardCardView) == false) goto L12;
        AwardCardView r9 = (AwardCardView) r8;
    L13:
        if (r9 == null) goto L18;
        y r10 = r9.c();
        if (r10 == null) goto L18;
        AwardRankType r11 = r10.c();
        if (r11 == null) goto L18;
    L19:
        int r12 = a.a[r11.ordinal()];
        if (r12 == 1) goto L24;
        if (r12 == 2) goto L23;
        AwardRankType r13 = AwardRankType.ART_NONE;
    L25:
        com.yy.base.logger.m.l("ActivityCreateWindow.Award", "addAwardBtn, selectedType = " + r11 + ", type = " + r13, new Object[0]);
        D(r13);
        com.yy.hiyo.cactivity.b.b(com.yy.hiyo.cactivity.b.a, "add_activity_award_enter_click", null, 2, null);
        return;
    L23:
        r13 = AwardRankType.ART_GIFT;
        goto L25
    L24:
        r13 = AwardRankType.ART_INTERACTION;
    L18:
        r11 = AwardRankType.ART_NONE;
        goto L19
    L12:
        r9 = null;
        goto L13
    L8:
        r8 = null;
        goto L10
    }

    public static final boolean z(@NotNull ActivityCreateWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r(r2).d.isChecked() == false) goto L10;
        LinearLayout r3 = r(r2).f;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.awardsLayout");
        if (r3.getChildCount() != 0) goto L7;
        boolean r4 = true;
    L9:
        return !r4;
    L7:
        r4 = false;
        goto L9
    L10:
        return true;
    }
}
