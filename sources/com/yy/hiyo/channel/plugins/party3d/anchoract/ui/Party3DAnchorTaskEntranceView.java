package com.yy.hiyo.channel.plugins.party3d.anchoract.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.component.topact.ProgressView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.busitask.RocketInfo;
import net.ihago.money.api.busitask.TaskInfo;
import net.ihago.money.api.busitask.TaskStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3DAnchorTaskEntranceView extends YYConstraintLayout {

    @NotNull
    public static final a l = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.party3d.databinding.c d;

    @Nullable
    private RocketInfo f;

    @Nullable
    private TaskInfo g;
    private boolean h;
    private boolean i;
    private long j;

    @NotNull
    private final Function0<Unit> k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.callback.g {
        final /* synthetic */ Ref$BooleanRef a;
        final /* synthetic */ Party3DAnchorTaskEntranceView b;
        final /* synthetic */ TaskInfo c;

        b(Ref$BooleanRef r1, Party3DAnchorTaskEntranceView r2, TaskInfo r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void b(int r8, double r9) {
            super.b(r8, r9);
            if (r9 <= 0.5d) goto L8;
            Ref$BooleanRef r10 = this.a;
            if (r10.element == true) goto L9;
            r10.element = true;
            Party3DAnchorTaskEntranceView.M3(this.b, null, this.c, null, false, 12, null);
            return;
        L9:
            return;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            super.onFinished();
            YYSvgaImageView r0 = Party3DAnchorTaskEntranceView.w3(this.b).i;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.svgaImg");
            k.J(r0);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ Party3DAnchorTaskEntranceView a;
        final /* synthetic */ TaskInfo b;

        c(Party3DAnchorTaskEntranceView r1, TaskInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r10) {
            m.l("Party3DAnchorTaskEntranceView", "changeLvAnim loadSvga onFailed: " + this.b, new Object[0]);
            Party3DAnchorTaskEntranceView.M3(this.a, null, this.b, null, false, 12, null);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            YYSvgaImageView r5 = Party3DAnchorTaskEntranceView.w3(this.a).i;
            Intrinsics.checkNotNullExpressionValue(r5, "binding.svgaImg");
            k.Y(r5);
            YYSvgaImageView r6 = Party3DAnchorTaskEntranceView.w3(this.a).i;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.svgaImg");
            ViewGroup.LayoutParams r0 = r6.getLayoutParams();
            if (r0 == null) goto L7;
            float r1 = 35;
            r0.width = w0.d(r1);
            r0.height = w0.d(r1);
            r6.setLayoutParams(r0);
            Party3DAnchorTaskEntranceView.w3(this.a).i.A();
            return;
        L7:
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    public static final class d extends com.yy.appbase.callback.g {
        final /* synthetic */ Party3DAnchorTaskEntranceView a;
        final /* synthetic */ TaskInfo b;
        final /* synthetic */ TaskInfo c;

        d(Party3DAnchorTaskEntranceView r1, TaskInfo r2, TaskInfo r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            super.onFinished();
            YYSvgaImageView r0 = Party3DAnchorTaskEntranceView.w3(this.a).i;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.svgaImg");
            k.J(r0);
            RecycleImageView r1 = Party3DAnchorTaskEntranceView.w3(this.a).d;
            Intrinsics.checkNotNullExpressionValue(r1, "binding.iconImg");
            k.Y(r1);
            Party3DAnchorTaskEntranceView.M3(this.a, this.b, this.c, null, false, 12, null);
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ Party3DAnchorTaskEntranceView a;
        final /* synthetic */ TaskInfo b;
        final /* synthetic */ TaskInfo c;

        e(Party3DAnchorTaskEntranceView r1, TaskInfo r2, TaskInfo r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r9) {
            m.l("Party3DAnchorTaskEntranceView", "startLv1Anim loadSvga onFailed: " + this.b, new Object[0]);
            YYSvgaImageView r10 = Party3DAnchorTaskEntranceView.w3(this.a).i;
            Intrinsics.checkNotNullExpressionValue(r10, "binding.svgaImg");
            k.J(r10);
            RecycleImageView r11 = Party3DAnchorTaskEntranceView.w3(this.a).d;
            Intrinsics.checkNotNullExpressionValue(r11, "binding.iconImg");
            k.Y(r11);
            Party3DAnchorTaskEntranceView.M3(this.a, this.c, this.b, null, false, 12, null);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            RecycleImageView r5 = Party3DAnchorTaskEntranceView.w3(this.a).d;
            Intrinsics.checkNotNullExpressionValue(r5, "binding.iconImg");
            k.J(r5);
            YYSvgaImageView r6 = Party3DAnchorTaskEntranceView.w3(this.a).i;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.svgaImg");
            k.Y(r6);
            YYSvgaImageView r7 = Party3DAnchorTaskEntranceView.w3(this.a).i;
            Intrinsics.checkNotNullExpressionValue(r7, "binding.svgaImg");
            ViewGroup.LayoutParams r0 = r7.getLayoutParams();
            if (r0 == null) goto L7;
            float r1 = 20;
            r0.width = w0.d(r1);
            r0.height = w0.d(r1);
            r7.setLayoutParams(r0);
            Party3DAnchorTaskEntranceView.w3(this.a).i.A();
            return;
        L7:
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    static {
        l = new a(null);
    }

    public Party3DAnchorTaskEntranceView(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.party3d.databinding.c r7 = com.yy.hiyo.channel.plugins.party3d.databinding.c.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…anceViewBinding::inflate)");
        this.d = r7;
        this.h = true;
        this.k = new Party3DAnchorTaskEntranceView$nextTextRunnable$1(this);
        r7.g.W(0.0f, 0);
        r7.g.setStyle(R.drawable.progress_3d_anchor_task_normal);
        r7.b.setOnClickListener(new h(this));
        R3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.party3d.databinding.c.c(r8, this, true);
        goto L7
    }

    private static final void B3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void D3() {
        this.d.j.showNext();
        if (this.f == null) goto L11;
        View r0 = this.d.j.getCurrentView();
        if ((r0 instanceof PictureTxtView) == false) goto L7;
        PictureTxtView r1 = (PictureTxtView) r0;
    L8:
        if (r1 == null) goto L12;
        long r2 = this.j;
        RocketInfo r3 = this.f;
        Intrinsics.e(r3);
        r1.s3(r2 + (r3.remain_seconds.longValue() * 1000));
        return;
    L12:
        return;
    L7:
        r1 = null;
        goto L8
    }

    private final void H3(TaskInfo r5, TaskInfo r6) {
        m.l("Party3DAnchorTaskEntranceView", "startLv1Anim", new Object[0]);
        this.d.i.setCallback(new d(this, r5, r6));
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.d.i;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.plugins.party3d.a.p;
        Intrinsics.checkNotNullExpressionValue(r2, "party_3d_lv1_box");
        r0.k(r1, r2, new e(this, r6, r5));
    }

    private final void J3(TaskInfo r5, RocketInfo r6, TaskInfo r7, RocketInfo r8) {
        m.l("Party3DAnchorTaskEntranceView", "startRocketAnim", new Object[0]);
        YYSvgaImageView r0 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.svgaBg");
        k.Y(r0);
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r2 = this.d.h;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.plugins.party3d.a.r;
        Intrinsics.checkNotNullExpressionValue(r3, "party_3d_rocket_bg");
        r1.m(r2, r3, true);
        this.d.g.setStyle(R.drawable.progress_3d_anchor_task_rocket);
        K3(r6, r8);
        if (r8 == null) goto L6;
        r7 = null;
    L6:
        L3(r7, r5, r6, true);
    }

    private final void K3(RocketInfo r5, RocketInfo r6) {
        YYTextView r0 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.doubleRatioTv");
        k.Y(r0);
        float r1 = (float) (((double) r5.double_ratio.intValue()) * 0.01d);
        YYTextView r2 = this.d.c;
        StringBuilder r3 = new StringBuilder();
        r3.append('x');
        r3.append(r1);
        r2.setText(r3.toString());
        if (r6 == null) goto L5;
        Integer r4 = r6.double_ratio;
    L7:
        if (Intrinsics.c(r4, r5.double_ratio) == false) goto L11;
        if (r6 == null) goto L11;
        m.l("Party3DAnchorTaskEntranceView", "startScaleDoubleRatioAnim return! doubleRatio" + r5.double_ratio + ' ', new Object[0]);
        return;
    L11:
        AnimatorSet r7 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r7, this.d.c, "");
        r7.setDuration(250);
        ObjectAnimator r8 = com.yy.base.ani.g.b(this.d.c, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator r9 = com.yy.base.ani.g.b(this.d.c, "scaleY", new float[]{0.0f, 1.0f});
        YYTextView r10 = this.d.c;
        r10.setPivotX(r10.getWidth());
        YYTextView r11 = this.d.c;
        r11.setPivotY(r11.getHeight());
        r7.play(r8).with(r9);
        r7.start();
        return;
    L5:
        r4 = null;
        goto L7
    }

    private final void L3(TaskInfo r6, TaskInfo r7, RocketInfo r8, boolean r9) {
        RecycleImageView r0 = this.d.d;
        if (r7 == null) goto L5;
        String r1 = r7.enter_icon;
    L6:
        float r2 = 20;
        com.yy.base.imageloader.g.D(r0, r1, w0.d(r2), w0.d(r2), R.drawable.icon_anchor_default);
        if (r7 == null) goto L9;
        Q3(r7);
    L9:
        N3(r6, r7, r8, r9);
        return;
    L5:
        r1 = null;
        goto L6
    }

    static /* synthetic */ void M3(Party3DAnchorTaskEntranceView r0, TaskInfo r1, TaskInfo r2, RocketInfo r3, boolean r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = false;
    L8:
        r0.L3(r1, r2, r3, r4);
    }

    private final void N3(TaskInfo r5, TaskInfo r6, RocketInfo r7, boolean r8) {
        if (r6 != null) goto L4;
        return;
    L4:
        final Function0<Unit> r0 = this.k;
        u.Z(new com.yy.hiyo.channel.plugins.party3d.anchoract.ui.e(r0));
        ArrayList r1 = new ArrayList();
        if (r5 == null) goto L10;
        if (CommonExtensionsKt.k(r5.tips) == false) goto L10;
        r1.add(new Pair(Boolean.valueOf(r8), r5));
    L10:
        if (CommonExtensionsKt.k(r6.tips) == false) goto L12;
        r1.add(new Pair(Boolean.valueOf(r8), r6));
    L12:
        RecycleImageView r9 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.iconImg");
        if (r8 == false) goto L15;
        k.J(r9);
    L17:
        if (r1.size() <= 1) goto L19;
        Context r10 = this.d.b().getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "binding.root.context");
        com.yy.hiyo.channel.plugins.party3d.anchoract.d r11 = new com.yy.hiyo.channel.plugins.party3d.anchoract.d(r10);
        r11.j(r.X0(r1));
        this.d.j.setMarqueeFactory(r11);
        final Function0<Unit> r12 = this.k;
        u.X(new f(r12), 1000);
        return;
    L19:
        View r13 = this.d.j.getCurrentView();
        PictureTxtView r3 = null;
        if ((r13 instanceof PictureTxtView) == false) goto L22;
        PictureTxtView r14 = (PictureTxtView) r13;
    L23:
        if (r14 != null) goto L25;
    L26:
        Context r15 = this.d.b().getContext();
        Intrinsics.checkNotNullExpressionValue(r15, "binding.root.context");
        com.yy.hiyo.channel.plugins.party3d.anchoract.d r16 = new com.yy.hiyo.channel.plugins.party3d.anchoract.d(r15);
        r16.j(r.X0(r1));
        this.d.j.setMarqueeFactory(r16);
    L27:
        Pair<Boolean, TaskInfo> r17 = (Pair) r.j0(r1);
        if (r17 == null) goto L35;
        View r18 = this.d.j.getCurrentView();
        if ((r18 instanceof PictureTxtView) == false) goto L32;
        PictureTxtView r19 = (PictureTxtView) r18;
    L33:
        if (r19 == null) goto L35;
        r19.setData(r17);
        goto L35
    L32:
        r19 = null;
    L35:
        if (r7 == null) goto L43;
        View r20 = this.d.j.getCurrentView();
        if ((r20 instanceof PictureTxtView) == false) goto L39;
        r3 = (PictureTxtView) r20;
    L39:
        if (r3 == null) goto L44;
        r3.s3(this.j + (r7.remain_seconds.longValue() * 1000));
        return;
    L44:
        return;
    L43:
        return;
    L25:
        if (this.d.j.getChildCount() == r1.size()) goto L27;
    L22:
        r14 = null;
        goto L23
    L15:
        k.Y(r9);
        goto L17
    }

    private static final void O3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void P3(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void Q3(TaskInfo r8) {
        Long r0 = r8.lv_max;
        Intrinsics.checkNotNullExpressionValue(r0, "taskInfo.lv_max");
        if (r0.longValue() <= 0) goto L5;
        ProgressView r2 = this.d.g;
        long r3 = r8.cur_progress.longValue() * ((long) 100);
        Long r9 = r8.lv_max;
        Intrinsics.checkNotNullExpressionValue(r9, "taskInfo.lv_max");
        r2.W((float) ((r3 / r9.longValue()) * 0.01d), 0);
        return;
    L5:
        m.l("Party3DAnchorTaskEntranceView", "updateProgress return lv_max is 0", new Object[0]);
    }

    private final void R3() {
        if (this.h == true) goto L5;
    L7:
        k.E(this);
        return;
    L5:
        if (this.i == false) goto L7;
        k.Y(this);
    }

    public static /* synthetic */ void r3(Function0 r0) {
        P3(r0);
    }

    public static /* synthetic */ void s3(Function0 r0) {
        O3(r0);
    }

    public static /* synthetic */ void t3(Party3DAnchorTaskEntranceView r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void u3(Function0 r0) {
        B3(r0);
    }

    private static final void v3(Party3DAnchorTaskEntranceView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        i0 r5 = (i0) ServiceManagerProxy.getService(i0.class);
        TaskInfo r0 = r3.g;
        Integer r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.jump_url;
    L6:
        r5.nO(r2);
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("60131278").p("function_id", "blindbox_task_click");
        TaskInfo r7 = r3.g;
        if (r7 == null) goto L9;
        r1 = r7.cur_lv;
    L9:
        com.yy.yylite.commonbase.hiido.a r8 = r6.p("level", String.valueOf(r1));
        if (r3.f == null) goto L12;
        String r9 = "1";
    L13:
        i.O(r8.p("rocket_status", r9));
        return;
    L12:
        r9 = "0";
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.party3d.databinding.c w3(Party3DAnchorTaskEntranceView r0) {
        return r0.d;
    }

    public static final /* synthetic */ void y3(Party3DAnchorTaskEntranceView r0) {
        r0.D3();
    }

    private final void z3(TaskInfo r5) {
        m.l("Party3DAnchorTaskEntranceView", "changeLvAnim", new Object[0]);
        Ref$BooleanRef r0 = new Ref$BooleanRef();
        this.d.i.setCallback(new b(r0, this, r5));
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r2 = this.d.i;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.plugins.party3d.a.q;
        Intrinsics.checkNotNullExpressionValue(r3, "party_3d_lv_change_bg");
        r1.k(r2, r3, new c(this, r5));
    }

    public final void C3(@Nullable RocketInfo r8, @Nullable TaskInfo r9, long r10) {
        this.j = r10;
        if (r8 == null) goto L5;
        Long r11 = r8.remain_seconds;
    L6:
        if (r11 != null) goto L8;
        long r0 = -1;
    L9:
        boolean r12 = true;
        if (r0 <= 0) goto L13;
        this.i = true;
        R3();
        Intrinsics.e(r8);
        J3(r9, r8, this.g, this.f);
        this.f = r8;
    L41:
        this.g = r9;
        return;
    L13:
        if (r9 == null) goto L39;
        View r1 = this.d.j.getCurrentView();
        if ((r1 instanceof PictureTxtView) == false) goto L17;
        PictureTxtView r2 = (PictureTxtView) r1;
    L18:
        if (r2 == null) goto L20;
        r2.t3();
    L20:
        YYTextView r3 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.doubleRatioTv");
        k.J(r3);
        this.d.h.I();
        YYSvgaImageView r4 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.svgaBg");
        k.J(r4);
        this.i = true;
        R3();
        this.d.g.setStyle(R.drawable.progress_3d_anchor_task_normal);
        TaskInfo r5 = this.g;
        if (r5 == null) goto L23;
        Integer r6 = r5.cur_lv;
    L25:
        if (Intrinsics.c(r6, r9.cur_lv) == true) goto L38;
        TaskInfo r7 = this.g;
        if (r7 == null) goto L34;
        Integer r13 = r7.task_status;
        int r14 = TaskStatus.TASK_STATUS_NOT.getValue();
        if (r13 == null) goto L34;
        if (r13.intValue() != r14) goto L34;
    L35:
        if (r12 == false) goto L37;
        H3(this.g, r9);
    L40:
        this.f = null;
        goto L41
    L37:
        z3(r9);
    L34:
        r12 = false;
        goto L35
    L38:
        M3(this, null, r9, null, false, 12, null);
        goto L40
    L23:
        r6 = null;
        goto L25
    L17:
        r2 = null;
        goto L18
    L39:
        this.i = false;
        R3();
        goto L40
    L8:
        r0 = r11.longValue();
        goto L9
    L5:
        r11 = null;
        goto L6
    }

    public final boolean getIsPresenterVisible() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Context r1 = this.d.b().getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.root.context");
        com.yy.hiyo.channel.plugins.party3d.anchoract.d r0 = new com.yy.hiyo.channel.plugins.party3d.anchoract.d(r1);
        r0.j(new ArrayList());
        this.d.j.setMarqueeFactory(r0);
        final Function0<Unit> r2 = this.k;
        u.Z(new g(r2));
    }

    public final void setIsVisible(boolean r1) {
        this.h = r1;
        R3();
    }
}
