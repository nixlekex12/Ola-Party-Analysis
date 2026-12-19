package com.yy.hiyo.channel.component.channellist.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.LiveDataNationConfig;
import com.yy.hiyo.channel.module.endpage.view.StarRewardInfoView;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class LiveDataLayoutV2 extends YYConstraintLayout implements com.yy.hiyo.mvp.base.g, androidx.lifecycle.m {

    @NotNull
    private final com.yy.hiyo.channel.subpage.databinding.b d;
    private j0 f;

    @JvmOverloads
    public LiveDataLayoutV2(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public LiveDataLayoutV2(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.subpage.databinding.b r8 = com.yy.hiyo.channel.subpage.databinding.b.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Cha…LayoutV2Binding::inflate)");
        this.d = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.channel.subpage.databinding.b.b(r9, this);
        goto L7
    }

    public /* synthetic */ LiveDataLayoutV2(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void B3(LiveDataLayoutV2 r0, View r1) {
        S3(r0, r1);
    }

    public static /* synthetic */ void C3(LiveDataLayoutV2 r0, Pair r1) {
        R3(r0, r1);
    }

    public static /* synthetic */ void D3() {
        Y3();
    }

    public static /* synthetic */ void H3(LiveDataLayoutV2 r0, View r1) {
        O3(r0, r1);
    }

    private final Pair<View, BubbleTextView> J3(String r4) {
        View r0 = View.inflate(getContext(), R.layout.dialog_bena_pop, null);
        r0.setBackgroundColor(x0.b(R.color.color_cc000000));
        BubbleTextView r2 = (BubbleTextView) r0.findViewById(R.id.create_bubble_tv);
        r2.setText(r4);
        r2.setFillColor(x0.b(R.color.color_cc000000));
        r2.setTextColor(x0.b(R.color.white));
        r2.setCornerRadius(w0.d(5.0f));
        return new Pair(r0, r2);
    }

    private final void K3(com.yy.hiyo.mvp.base.i r9, Map<Integer, ? extends LiveData<l0>> r10) {
        YYLinearLayout r0 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.taskContainer");
        if (r0.getChildCount() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L11;
        Iterator<Map.Entry<Integer, ? extends LiveData<l0>>> r11 = r10.entrySet().iterator();
    L9:
        if (r11.hasNext() == false) goto L13;
        Map.Entry<Integer, ? extends LiveData<l0>> r2 = r11.next();
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        TaskItemView r7 = new TaskItemView(r3, null, 0, 6, null);
        r7.C3(r9, r2.getValue());
        this.d.i.addView(r7);
        goto L9
    L13:
        return;
    L11:
        return;
    L5:
        r1 = false;
        goto L6
    }

    private static final void L3(LiveDataLayoutV2 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.d.h.v3() == false) goto L11;
        StarRewardInfoView r3 = r2.d.h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.starInfoView");
        if (r3.getVisibility() != 0) goto L7;
        boolean r4 = true;
    L8:
        if (r4 == false) goto L12;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086411").p("function_id", "sidebar_star_level_show"));
        return;
    L12:
        return;
    L7:
        r4 = false;
        goto L8
    }

    private static final void M3(LiveDataLayoutV2 r1, v r2, Map r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$this_with");
        com.yy.hiyo.mvp.base.i r4 = r2.mo770getLifeCycleOwner();
        Intrinsics.checkNotNullExpressionValue(r4, "lifeCycleOwner");
        Intrinsics.checkNotNullExpressionValue(r3, "tasks");
        r1.K3(r4, r3);
    }

    private static final void N3(LiveDataLayoutV2 r2, Long r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.d.n.setText(p1.t(CommonExtensionsKt.p(r3), 3));
    }

    private static final void O3(LiveDataLayoutV2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        j0 r2 = r0.f;
        if (r2 != null) goto L5;
        Intrinsics.x("partyDataVM");
        r2 = null;
    L5:
        r2.ra();
    }

    private static final void P3(LiveDataLayoutV2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.X3();
    }

    private static final void Q3(LiveDataLayoutV2 r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        j0 r3 = r1.f;
        if (r3 != null) goto L5;
        Intrinsics.x("partyDataVM");
        r3 = null;
    L5:
        r3.x7();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086411").p("function_id", "sidebar_today_goldenbean_click"));
    }

    private static final void R3(final LiveDataLayoutV2 r2, Pair r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.appbase.extension.a.a((Boolean) r3.getFirst()) == false) goto L5;
        com.yy.weight.e.a(r2.d.p, 0, 0, R.drawable.icon_create_room_black_arrow_right, 0);
        r2.d.p.setOnClickListener(new k(r2));
        return;
    L5:
        com.yy.weight.e.a(r2.d.p, 0, 0, 0, 0);
    }

    private static final void S3(LiveDataLayoutV2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        j0 r2 = r0.f;
        if (r2 != null) goto L5;
        Intrinsics.x("partyDataVM");
        r2 = null;
    L5:
        r2.qe();
    }

    private static final void T3(LiveDataLayoutV2 r5, String r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r6 != null) goto L5;
        r6 = "";
    L5:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_COMMON);
        if ((r1 instanceof com.yy.hiyo.channel.base.bean.l) == false) goto L16;
        Iterator<T> r2 = ((com.yy.hiyo.channel.base.bean.l) r1).c().getLiveDataConfig().iterator();
    L9:
        if (r2.hasNext() == false) goto L16;
        LiveDataNationConfig r3 = (LiveDataNationConfig) r2.next();
        if (Intrinsics.c(SystemUtils.e(), r3.getNation()) == false) goto L9;
        r6 = r3.getZone();
        if (r6 != null) goto L9;
        r6 = "";
    L16:
        if (TextUtils.isEmpty(r6) == true) goto L18;
        r6 = '(' + r6 + ')';
    L18:
        r5.d.p.setText(x0.k(R.string.channel_drawer_title_live_data_v2) + r6);
    }

    private static final void V3(LiveDataLayoutV2 r3, Long r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.c().U(com.yy.hiyo.channel.anchorfansclub.b.class)).ys() == false) goto L6;
        r3.d.m.setText(p1.t(CommonExtensionsKt.p(r4), 3));
        YYTextView r5 = r3.d.m;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.todayFansClubValueText");
        com.yy.weight.extensions.k.Y(r5);
        YYTextView r6 = r3.d.l;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.todayFansClubText");
        com.yy.weight.extensions.k.Y(r6);
        YYView r7 = r3.d.k;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.todayFansClubLine");
        com.yy.weight.extensions.k.Y(r7);
        return;
    }

    private static final void W3(LiveDataLayoutV2 r9, Long r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullExpressionValue(r10, "it");
        if (r10.longValue() <= 0) goto L5;
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = x0.k(R.string.tips_right_side_live_start_time);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_…ght_side_live_start_time)");
        String r11 = String.format(r1, Arrays.copyOf(new Object[]{s1.g(r10.longValue() * ((long) 1000), "year-mon-day hour:min")}, 1));
        Intrinsics.checkNotNullExpressionValue(r11, "format(format, *args)");
        r9.d.q.setText(r11);
        YYTextView r12 = r9.d.q;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvStartLiveTime");
        com.yy.weight.extensions.k.Y(r12);
        return;
    L5:
        YYTextView r13 = r9.d.q;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.tvStartLiveTime");
        com.yy.weight.extensions.k.E(r13);
    }

    private final void X3() {
        String r0 = x0.k(R.string.drawer_bean_bubble_tips);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.drawer_bean_bubble_tips)");
        Pair<View, BubbleTextView> r1 = J3(r0);
        com.yy.weight.bubble.g r2 = new com.yy.weight.bubble.g(r1.getFirst(), r1.getSecond());
        r2.setFocusable(false);
        r2.m(true);
        r2.k(8000);
        r2.setOnDismissListener(new j());
        r2.r(this.d.d, BubbleStyle.ArrowDirection.Down, 0);
    }

    private static final void Y3() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onDrawerHide() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onDrawerShow() {
        com.yy.base.taskexecutor.u.X(new i(this), 1000);
    }

    public static /* synthetic */ void r3(LiveDataLayoutV2 r0, Long r1) {
        W3(r0, r1);
    }

    public static /* synthetic */ void s3(LiveDataLayoutV2 r0, Long r1) {
        N3(r0, r1);
    }

    public static /* synthetic */ void t3(LiveDataLayoutV2 r0, Long r1) {
        V3(r0, r1);
    }

    public static /* synthetic */ void u3(LiveDataLayoutV2 r0, View r1) {
        P3(r0, r1);
    }

    public static /* synthetic */ void v3(LiveDataLayoutV2 r0, String r1) {
        T3(r0, r1);
    }

    public static /* synthetic */ void w3(LiveDataLayoutV2 r0, View r1) {
        Q3(r0, r1);
    }

    public static /* synthetic */ void y3(LiveDataLayoutV2 r0) {
        L3(r0);
    }

    public static /* synthetic */ void z3(LiveDataLayoutV2 r0, v r1, Map r2) {
        M3(r0, r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @SuppressLint({"SetTextI18n"})
    public void setPresenter(@NotNull final v r4) {
        Intrinsics.checkNotNullParameter(r4, "vm");
        r4.Fb().j(r4.mo770getLifeCycleOwner(), new l(this, r4));
        this.d.h.setLightStyle(true);
        this.d.h.setViewModel(r4.cc());
        this.d.h.setOnClickListener(LiveDataLayoutV2$setPresenter$1$2.INSTANCE);
        r4.ia().j(r4.mo770getLifeCycleOwner(), new m(this));
        r4.mo770getLifeCycleOwner().getLifecycle().a(this);
        this.d.d.setOnClickListener(new n(this));
        this.d.c.setOnClickListener(new o(this));
        j0 r0 = this.f;
        if (r0 != null) goto L5;
        Intrinsics.x("partyDataVM");
        r0 = null;
    L5:
        r0.Ge().j(r4.mo770getLifeCycleOwner(), new p(this));
        r4.getTimeZone().j(r4.mo770getLifeCycleOwner(), new q(this));
        r4.c3().j(r4.mo770getLifeCycleOwner(), new r(this));
        r4.He().j(r4.mo770getLifeCycleOwner(), new s(this));
        this.d.l.setOnClickListener(new t(this));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((v) r1);
    }

    public void setViewModel(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "viewModel");
        this.f = r2;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
