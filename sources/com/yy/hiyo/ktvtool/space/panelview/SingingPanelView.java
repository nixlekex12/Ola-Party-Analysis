package com.yy.hiyo.ktvtool.space.panelview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.x0;
import com.yy.hiyo.ktvtool.base.bean.KTV3dData;
import com.yy.hiyo.ktvtool.base.bean.PanelState;
import com.yy.hiyo.ktvtool.base.bean.Permission;
import com.yy.hiyo.ktvtool.base.bean.SingingSong;
import com.yy.hiyo.ktvtool.space.KTV3dPanelView;
import com.yy.hiyo.ktvtool.space.KTV3dService;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class SingingPanelView extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.ktvtool.databinding.e a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final GetReadyView c;

    @NotNull
    private final SingingView d;

    @NotNull
    private final EndView f;
    private KTV3dService g;

    @Nullable
    private KTV3dPanelView.a h;

    public static final class a implements x {
        final /* synthetic */ SingingPanelView a;

        a(SingingPanelView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            KTV3dPanelView.a r0 = this.a.getClickListener();
            if (r0 == null) goto L5;
            r0.A();
        L5:
            com.yy.hiyo.ktvtool.base.report.a r1 = com.yy.hiyo.ktvtool.base.report.a.a;
            KTV3dService r2 = SingingPanelView.Fc(this.a);
            KTV3dService r3 = null;
            if (r2 != null) goto L8;
            Intrinsics.x("service");
            r2 = null;
        L8:
            String r4 = r2.k().getChannel().e();
            KTV3dService r5 = SingingPanelView.Fc(this.a);
            if (r5 != null) goto L11;
            Intrinsics.x("service");
        L12:
            r1.e(r4, r3.k().getChannel().R2().yf().getPluginId());
            return;
        L11:
            r3 = r5;
            goto L12
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PanelState.values().length];
            r0[PanelState.READY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[PanelState.SINGING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[PanelState.END.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class c implements com.yy.hiyo.ktvtool.space.panelview.guide.a {
        final /* synthetic */ SingingPanelView a;
        final /* synthetic */ Function0<Unit> b;

        c(SingingPanelView r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.ktvtool.space.panelview.guide.a
        public void a() {
            KTV3dPanelView.a r0 = this.a.getClickListener();
            if (r0 == null) goto L5;
            r0.C();
        L5:
            Function0<Unit> r1 = this.b;
            if (r1 == null) goto L9;
            r1.invoke();
            return;
        }

        @Override // com.yy.hiyo.ktvtool.space.panelview.guide.a
        public void onClick() {
            KTV3dPanelView.a r0 = this.a.getClickListener();
            if (r0 == null) goto L5;
            r0.y();
        L5:
            Function0<Unit> r1 = this.b;
            if (r1 == null) goto L9;
            r1.invoke();
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public SingingPanelView(@NotNull final Context r7, @Nullable AttributeSet r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, r8);
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.ktvtool.databinding.e r10 = com.yy.hiyo.ktvtool.databinding.e.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…anelViewBinding::inflate)");
        this.a = r10;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        int r3 = 2;
        GetReadyView r0 = new GetReadyView(r7, null, r3, 0 == true ? 1 : 0);
        this.c = r0;
        SingingView r4 = new SingingView(r7, 0 == true ? 1 : 0, r3, 0 == true ? 1 : 0);
        this.d = r4;
        EndView r5 = new EndView(r7, 0 == true ? 1 : 0, r3, 0 == true ? 1 : 0);
        this.f = r5;
        r10.j.addView(r0, new FrameLayout.LayoutParams(-1, -1));
        com.yy.weight.extensions.k.E(r0);
        r10.j.addView(r4, new FrameLayout.LayoutParams(-1, -1));
        com.yy.weight.extensions.k.E(r4);
        r10.j.addView(r5, new FrameLayout.LayoutParams(-1, -1));
        com.yy.weight.extensions.k.E(r5);
        r10.c.setOnClickListener(new f(this));
        r10.k.setOnClickListener(new g(this));
        r10.b.setOnClickListener(new h(this));
        r10.h.setOnClickListener(new i(this));
        r10.f.setOnClickListener(new j(r7, this));
        r10.g.setOnClickListener(new k(this));
        r10.d.setOnClickListener(new l(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r11 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = com.yy.hiyo.ktvtool.databinding.e.c(r11, this, true);
        goto L7
    }

    public /* synthetic */ SingingPanelView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private static final void Ac(SingingPanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        KTV3dPanelView.a r2 = r0.h;
        if (r2 == null) goto L6;
        r2.z();
        return;
    }

    private static final void Bc(Context r3, SingingPanelView r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "$context");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        e0 r6 = new e0();
        String r0 = x0.k(R.string.ktv_down_stage_dialog_content);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.ktv_down_stage_dialog_content)");
        r6.q(r0);
        r6.n(new a(r4));
        new com.yy.framework.core.ui.dialog.frame.h(r3).x(r6);
        com.yy.hiyo.ktvtool.base.report.a r7 = com.yy.hiyo.ktvtool.base.report.a.a;
        KTV3dService r8 = r4.g;
        KTV3dService r1 = null;
        if (r8 != null) goto L5;
        Intrinsics.x("service");
        r8 = null;
    L5:
        String r9 = r8.k().getChannel().e();
        KTV3dService r2 = r4.g;
        if (r2 != null) goto L8;
        Intrinsics.x("service");
        r2 = null;
    L8:
        r7.d(r9, r2.k().getChannel().R2().yf().getPluginId());
        KTV3dService r10 = r4.g;
        if (r10 != null) goto L11;
        Intrinsics.x("service");
        r10 = null;
    L11:
        String r11 = r10.k().getChannel().e();
        KTV3dService r12 = r4.g;
        if (r12 != null) goto L14;
        Intrinsics.x("service");
    L15:
        r7.f(r11, r1.k().getChannel().R2().yf().getPluginId());
        return;
    L14:
        r1 = r12;
        goto L15
    }

    private static final void Cc(SingingPanelView r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Object r6 = r5.getTag();
        KTV3dService r1 = null;
        if ((r6 instanceof Boolean) == false) goto L5;
        Boolean r7 = (Boolean) r6;
    L6:
        if (r7 == null) goto L8;
        boolean r8 = r7.booleanValue();
    L9:
        boolean r9 = !r8;
        KTV3dPanelView.a r0 = r4.h;
        if (r0 == null) goto L24;
        r0.J(r9);
        YYImageView r2 = r4.a.g;
        if (r9 == false) goto L14;
        int r3 = R.drawable.icon_ktv_muted;
    L15:
        r2.setImageResource(r3);
        r4.a.g.setTag(Boolean.valueOf(r9));
        com.yy.hiyo.ktvtool.base.report.a r10 = com.yy.hiyo.ktvtool.base.report.a.a;
        KTV3dService r11 = r4.g;
        if (r11 != null) goto L18;
        Intrinsics.x("service");
        r11 = null;
    L18:
        String r12 = r11.k().getChannel().e();
        KTV3dService r13 = r4.g;
        if (r13 != null) goto L21;
        Intrinsics.x("service");
    L22:
        r10.j(r12, r1.k().getChannel().R2().yf().getPluginId(), r9);
        return;
    L21:
        r1 = r13;
        goto L22
    L14:
        r3 = R.drawable.icon_ktv_mute;
        goto L15
    L24:
        return;
    L8:
        r8 = false;
        goto L9
    L5:
        r7 = null;
        goto L6
    }

    private static final void Ec(SingingPanelView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        KTV3dPanelView.a r5 = r3.h;
        if (r5 == null) goto L5;
        r5.a();
    L5:
        com.yy.hiyo.ktvtool.base.report.a r6 = com.yy.hiyo.ktvtool.base.report.a.a;
        KTV3dService r0 = r3.g;
        KTV3dService r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("service");
        r0 = null;
    L8:
        String r2 = r0.k().getChannel().e();
        KTV3dService r7 = r3.g;
        if (r7 != null) goto L11;
        Intrinsics.x("service");
    L12:
        r6.c(r2, r1.k().getChannel().R2().yf().getPluginId());
        return;
    L11:
        r1 = r7;
        goto L12
    }

    public static final /* synthetic */ KTV3dService Fc(SingingPanelView r0) {
        return r0.g;
    }

    private final void Kc() {
        KTV3dService r0 = this.g;
        if (r0 != null) goto L6;
        Intrinsics.x("service");
        r0 = null;
    L6:
        if (r0.getData().getCurSinging().isSinger() == false) goto L8;
        RecycleImageView r1 = this.a.f;
        int r2 = 0;
    L9:
        r1.setVisibility(r2);
        return;
    L8:
        r1 = this.a.f;
        r2 = 8;
        goto L9
    }

    private final void Mc(PanelState r8) {
        YYImageView r0 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivMute");
        boolean r3 = true;
        KTV3dService r4 = null;
        if (r8 != PanelState.SINGING) goto L10;
        KTV3dService r9 = this.g;
        if (r9 != null) goto L8;
        Intrinsics.x("service");
        r9 = null;
    L8:
        if (r9.getData().getCurSinging().isSinger() == true) goto L10;
        boolean r10 = true;
    L11:
        if (r10 == false) goto L13;
        int r11 = 0;
    L14:
        r0.setVisibility(r11);
        YYImageView r12 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.ivMute");
        if (r12.getVisibility() == 0) goto L18;
        r3 = false;
    L18:
        if (r3 == false) goto L29;
        KTV3dService r13 = this.g;
        if (r13 != null) goto L22;
        Intrinsics.x("service");
    L24:
        if (r4.getData().getCurSinging().isMuted() == true) goto L26;
        this.a.g.setImageResource(R.drawable.icon_ktv_mute);
        YYImageView r14 = this.a.g;
        Boolean r1 = Boolean.FALSE;
    L27:
        r14.setTag(r1);
        return;
    L26:
        this.a.g.setImageResource(R.drawable.icon_ktv_muted);
        r14 = this.a.g;
        r1 = Boolean.TRUE;
        goto L27
    L22:
        r4 = r13;
        goto L24
    L29:
        return;
    L13:
        r11 = 8;
    L10:
        r10 = false;
        goto L11
    }

    private final void Nc(PanelState r4, boolean r5) {
        int r6 = b.a[r4.ordinal()];
        if (r6 != 1) goto L5;
        YYImageView r7 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.ivAudioEffect");
        com.yy.weight.extensions.k.E(r7);
        YYImageView r8 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.ivSkip");
        if (r5 == false) goto L21;
        int r9 = 0;
    L22:
        r8.setVisibility(r9);
        return;
    L21:
        r9 = 8;
        goto L22
    L5:
        if (r6 == 2) goto L8;
        YYImageView r10 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.ivAudioEffect");
        com.yy.weight.extensions.k.E(r10);
        YYImageView r11 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.ivSkip");
    L7:
        com.yy.weight.extensions.k.E(r11);
        return;
    L8:
        if (r5 == true) goto L11;
        YYImageView r12 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.ivSkip");
        com.yy.weight.extensions.k.E(r12);
    L10:
        r11 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.ivAudioEffect");
        goto L7
    L11:
        KTV3dService r13 = this.g;
        if (r13 != null) goto L15;
        Intrinsics.x("service");
        r13 = null;
    L15:
        if (r13.getData().getCurSinging().isSinger() == false) goto L17;
        YYImageView r14 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.ivSkip");
        com.yy.weight.extensions.k.E(r14);
        YYImageView r15 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.ivAudioEffect");
        com.yy.weight.extensions.k.Y(r15);
        return;
    L17:
        YYImageView r16 = this.a.h;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.ivSkip");
        com.yy.weight.extensions.k.Y(r16);
        goto L10
    }

    public static /* synthetic */ void gc(SingingPanelView r0, View r1) {
        uc(r0, r1);
    }

    public static /* synthetic */ void hc(SingingPanelView r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void jc(SingingPanelView r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void lc(SingingPanelView r0, View r1) {
        xc(r0, r1);
    }

    public static /* synthetic */ void mc(SingingPanelView r0, View r1) {
        wc(r0, r1);
    }

    public static /* synthetic */ void pc(SingingPanelView r0, View r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void qc(Context r0, SingingPanelView r1, View r2) {
        Bc(r0, r1, r2);
    }

    private static final void uc(SingingPanelView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        KTV3dPanelView.a r5 = r3.h;
        if (r5 == null) goto L5;
        r5.y();
    L5:
        com.yy.hiyo.ktvtool.base.report.a r6 = com.yy.hiyo.ktvtool.base.report.a.a;
        KTV3dService r0 = r3.g;
        KTV3dService r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("service");
        r0 = null;
    L8:
        String r2 = r0.k().getChannel().e();
        KTV3dService r7 = r3.g;
        if (r7 != null) goto L11;
        Intrinsics.x("service");
    L12:
        r6.l(r2, r1.k().getChannel().R2().yf().getPluginId());
        return;
    L11:
        r1 = r7;
        goto L12
    }

    private static final void wc(SingingPanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        KTV3dPanelView.a r2 = r0.h;
        if (r2 == null) goto L6;
        r2.w();
        return;
    }

    private static final void xc(SingingPanelView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        KTV3dPanelView.a r5 = r3.h;
        if (r5 == null) goto L5;
        r5.I();
    L5:
        com.yy.hiyo.ktvtool.base.report.a r6 = com.yy.hiyo.ktvtool.base.report.a.a;
        KTV3dService r0 = r3.g;
        KTV3dService r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("service");
        r0 = null;
    L8:
        String r2 = r0.k().getChannel().e();
        KTV3dService r7 = r3.g;
        if (r7 != null) goto L11;
        Intrinsics.x("service");
    L12:
        r6.b(r2, r1.k().getChannel().R2().yf().getPluginId());
        return;
    L11:
        r1 = r7;
        goto L12
    }

    public final void Ic(@NotNull KTV3dService r3) {
        Intrinsics.checkNotNullParameter(r3, "service");
        this.g = r3;
        this.b.d(r3.getData());
        this.b.d(r3.getData().getPermission());
        this.b.d(r3.getData().getCurSinging());
        this.c.v3(r3);
        this.d.r3(r3);
        this.f.u3(r3);
    }

    public final void Jc(@Nullable Function0<Unit> r4) {
        m.l("SingingPanelView", "showGuide", new Object[0]);
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).y(new com.yy.hiyo.ktvtool.space.panelview.guide.c("2", new c(this, r4)));
    }

    @Nullable
    public final KTV3dPanelView.a getClickListener() {
        return this.h;
    }

    @NotNull
    public final YYImageView getGuideTargetView() {
        YYImageView r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivChooseSong");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "kvo_has_choose_song_permission", sourceClass = Permission.class)
    public final void onChoosePermit(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        YYImageView r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivChooseSong");
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(false)");
        if (((Boolean) r4).booleanValue() == false) goto L5;
        int r5 = 0;
    L6:
        r0.setVisibility(r5);
        return;
    L5:
        r5 = 8;
        goto L6
    }

    public final void onDestroy() {
        this.c.onDestroy();
        this.d.onDestroy();
        this.f.onDestroy();
        this.b.a();
    }

    @KvoMethodAnnotation(name = "kvo_panel_state", sourceClass = KTV3dData.class)
    public final void onPanelState(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        Object r9 = r8.n(PanelState.NO_SONG);
        Intrinsics.checkNotNullExpressionValue(r9, "event.caseNewValue(PanelState.NO_SONG)");
        PanelState r10 = (PanelState) r9;
        int r0 = b.a[r10.ordinal()];
        boolean r1 = true;
        KTV3dService r2 = null;
        if (r0 != 1) goto L5;
        com.yy.weight.extensions.k.Y(this.c);
        com.yy.weight.extensions.k.E(this.d);
        View r3 = this.f;
    L29:
        com.yy.weight.extensions.k.E(r3);
    L30:
        KTV3dService r4 = this.g;
        if (r4 != null) goto L33;
        Intrinsics.x("service");
    L34:
        Nc(r10, r2.getData().getPermission().getHasSkip());
        Mc(r10);
        Kc();
        return;
    L33:
        r2 = r4;
        goto L34
    L5:
        if (r0 != 2) goto L7;
        com.yy.weight.extensions.k.Y(this.d);
        com.yy.weight.extensions.k.E(this.c);
        com.yy.weight.extensions.k.E(this.f);
        if (getVisibility() == 0) goto L14;
        r1 = false;
    L14:
        if (r1 == false) goto L30;
        com.yy.hiyo.ktvtool.base.report.a r5 = com.yy.hiyo.ktvtool.base.report.a.a;
        KTV3dService r6 = this.g;
        if (r6 != null) goto L18;
        Intrinsics.x("service");
        r6 = null;
    L18:
        String r7 = r6.k().getChannel().e();
        KTV3dService r11 = this.g;
        if (r11 != null) goto L21;
        Intrinsics.x("service");
        r11 = null;
    L21:
        String r12 = r11.k().getChannel().R2().yf().getPluginId();
        KTV3dService r13 = this.g;
        if (r13 != null) goto L24;
        Intrinsics.x("service");
        r13 = null;
    L24:
        boolean r14 = r13.getData().getCurSinging().isSinger();
        KTV3dService r15 = this.g;
        if (r15 != null) goto L27;
        Intrinsics.x("service");
        r15 = null;
    L27:
        r5.a(r7, r12, r14, r15.getData().isExpand());
        goto L30
    L7:
        if (r0 != 3) goto L30;
        com.yy.weight.extensions.k.Y(this.f);
        com.yy.weight.extensions.k.E(this.c);
        r3 = this.d;
        goto L29
    }

    @KvoMethodAnnotation(name = "kvo_cur_singer", sourceClass = SingingSong.class)
    public final void onSingerChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Kc();
    }

    @KvoMethodAnnotation(name = "kvo_has_skip_permission", sourceClass = Permission.class)
    public final void onSkipPermit(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        KTV3dService r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("service");
        r0 = null;
    L5:
        PanelState r1 = r0.getData().getPanelState();
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(false)");
        Nc(r1, ((Boolean) r4).booleanValue());
    }

    @KvoMethodAnnotation(name = "kvo_song_size", sourceClass = KTV3dData.class)
    public final void onSongSizeChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a.l.setText(String.valueOf(r2.o()));
    }

    public final void setClickListener(@Nullable KTV3dPanelView.a r2) {
        this.c.setClickListener(r2);
        this.d.setClickListener(r2);
        this.f.setClickListener(r2);
        this.h = r2;
    }
}
