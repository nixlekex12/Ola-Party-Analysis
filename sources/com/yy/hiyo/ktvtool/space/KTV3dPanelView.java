package com.yy.hiyo.ktvtool.space;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.ktvtool.base.bean.KTV3dData;
import com.yy.hiyo.ktvtool.base.bean.PanelState;
import com.yy.hiyo.ktvtool.space.panelview.CollapsePanelView;
import com.yy.hiyo.ktvtool.space.panelview.NoSongPanelView;
import com.yy.hiyo.ktvtool.space.panelview.SingingPanelView;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.g;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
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
public final class KTV3dPanelView extends YYFrameLayout {

    @NotNull
    private final NoSongPanelView a;

    @NotNull
    private final SingingPanelView b;

    @NotNull
    private final CollapsePanelView c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @Nullable
    private g f;
    private KTV3dService g;

    @Nullable
    private a h;

    public interface a {
        void A();

        void C();

        void D();

        void E(long r1);

        void I();

        void J(boolean r1);

        void K();

        void a();

        void v();

        void w();

        void y();

        void z();
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PanelState.values().length];
            r0[PanelState.NO_SONG.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public KTV3dPanelView(@NotNull Context r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6);
        int r1 = 2;
        NoSongPanelView r7 = new NoSongPanelView(r5, null, r1, 0 == true ? 1 : 0);
        this.a = r7;
        SingingPanelView r2 = new SingingPanelView(r5, 0 == true ? 1 : 0, r1, 0 == true ? 1 : 0);
        this.b = r2;
        CollapsePanelView r3 = new CollapsePanelView(r5, 0 == true ? 1 : 0, r1, 0 == true ? 1 : 0);
        this.c = r3;
        this.d = new com.yy.base.event.kvo.helper.a(this);
        addView(r7);
        k.E(r7);
        addView(r2);
        k.E(r2);
        addView(r3);
        k.E(r3);
    }

    public /* synthetic */ KTV3dPanelView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void gc(KTV3dPanelView r0, View r1) {
        qc(r0, r1);
    }

    public static /* synthetic */ void hc(Function0 r0) {
        pc(r0);
    }

    private final void mc(YYImageView r7, final Function0<Unit> r8) {
        KTV3dService r2 = null;
        View r0 = View.inflate(getContext(), R.layout.layout_common_close_pop, null);
        YYTextView r1 = (YYTextView) r0.findViewById(R.id.tv_tips);
        RecycleImageView r3 = (RecycleImageView) r0.findViewById(R.id.iv_icon);
        BubbleLinearLayout r4 = (BubbleLinearLayout) r0.findViewById(R.id.bubbleContainer);
        r1.setText(x0.k(R.string.ktv_choose_song_guide_content));
        r4.setFillColor(x0.b(R.color.color_E6FFFFFF));
        r1.setTextColor(x0.b(R.color.black));
        r4.setCornerRadius(w0.d(5.0f));
        g r5 = new g(r0, r4);
        this.f = r5;
        r5.setFocusable(false);
        g r6 = this.f;
        if (r6 == null) goto L5;
        r6.m(true);
    L5:
        g r9 = this.f;
        if (r9 == null) goto L8;
        r9.k(5000);
    L8:
        g r10 = this.f;
        if (r10 == null) goto L11;
        r10.setOnDismissListener(new d(r8));
    L11:
        r3.setOnClickListener(new e(this));
        d1.u("key_ktv_song_panel" + com.yy.appbase.account.b.n(), true);
        g r11 = this.f;
        if (r11 == null) goto L14;
        r11.r(r7, BubbleStyle.ArrowDirection.Up, w0.d(2));
    L14:
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "ktv_tips_expose");
        KTV3dService r13 = this.g;
        if (r13 != null) goto L17;
        Intrinsics.x("service");
        r13 = null;
    L17:
        com.yy.yylite.commonbase.hiido.a r14 = r12.p("room_id", r13.l().g().getRoomId());
        KTV3dService r15 = this.g;
        if (r15 != null) goto L20;
        Intrinsics.x("service");
    L21:
        i.O(r14.p("game_id", r2.l().g().getGameInfo().getId()));
        return;
    L20:
        r2 = r15;
        goto L21
    }

    private static final void pc(Function0 r0) {
        if (r0 == null) goto L5;
        r0.invoke();
        return;
    }

    private static final void qc(KTV3dPanelView r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "ktv_tips_click");
        KTV3dService r0 = r4.g;
        KTV3dService r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("service");
        r0 = null;
    L5:
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("room_id", r0.l().g().getRoomId());
        KTV3dService r2 = r4.g;
        if (r2 != null) goto L8;
        Intrinsics.x("service");
    L9:
        i.O(r7.p("game_id", r1.l().g().getGameInfo().getId()));
        g r8 = r4.f;
        if (r8 == null) goto L13;
        r8.dismiss();
        return;
    L13:
        return;
    L8:
        r1 = r2;
        goto L9
    }

    @Nullable
    public final a getClickListener() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc(@NotNull KTV3dService r3) {
        Intrinsics.checkNotNullParameter(r3, "service");
        this.g = r3;
        this.d.d(r3.getData());
        this.a.t3(r3);
        this.b.Ic(r3);
        this.c.u3(r3);
    }

    public final void lc() {
        g r0 = this.f;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    public final void onDestroy() {
        this.a.onDestroy();
        this.b.onDestroy();
        this.c.onDestroy();
        this.d.a();
    }

    @KvoMethodAnnotation(name = "kvo_is_expand", sourceClass = KTV3dData.class)
    public final void onExpandChange(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "event");
        Object r0 = r7.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r0, "event.caseNewValue(false)");
        boolean r1 = ((Boolean) r0).booleanValue();
        if (r1 == false) goto L5;
        k.Y(this.b);
        View r2 = this.c;
    L6:
        k.E(r2);
        if (r7.i() == true) goto L25;
        KTV3dService r8 = this.g;
        KTV3dService r3 = null;
        if (r8 != null) goto L12;
        Intrinsics.x("service");
        r8 = null;
    L12:
        if (r8.a().getStatus() != 1) goto L26;
        com.yy.hiyo.ktvtool.base.report.a r9 = com.yy.hiyo.ktvtool.base.report.a.a;
        KTV3dService r4 = this.g;
        if (r4 != null) goto L16;
        Intrinsics.x("service");
        r4 = null;
    L16:
        String r5 = r4.k().getChannel().e();
        KTV3dService r6 = this.g;
        if (r6 != null) goto L19;
        Intrinsics.x("service");
        r6 = null;
    L19:
        String r10 = r6.k().getChannel().R2().yf().getPluginId();
        KTV3dService r11 = this.g;
        if (r11 != null) goto L22;
        Intrinsics.x("service");
    L23:
        r9.a(r5, r10, r3.getData().getCurSinging().isSinger(), r1);
        return;
    L22:
        r3 = r11;
        goto L23
    L26:
        return;
    L25:
        return;
    L5:
        k.Y(this.c);
        r2 = this.b;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_panel_state", sourceClass = KTV3dData.class)
    public final void onPanelState(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        PanelState r0 = (PanelState) r3.o();
        if (r0 != null) goto L5;
        int r1 = -1;
    L7:
        if (r1 != 1) goto L11;
        k.Y(this.a);
        k.E(this.b);
    L9:
        View r4 = this.c;
    L10:
        k.E(r4);
        return;
    L11:
        k.E(this.a);
        if (((KTV3dData) r3.t()).isExpand() == false) goto L14;
        k.Y(this.b);
        goto L9
    L14:
        k.Y(this.c);
        r4 = this.b;
        goto L10
    L5:
        r1 = b.a[r0.ordinal()];
        goto L7
    }

    public final void setClickListener(@Nullable a r2) {
        this.a.setClickListener(r2);
        this.b.setClickListener(r2);
        this.c.setClickListener(r2);
        this.h = r2;
    }

    public final void uc(@Nullable Function0<Unit> r2) {
        if (((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).fu() == false) goto L12;
        if (this.a.getVisibility() != 0) goto L9;
        YYImageView r0 = this.a.getGuideTargetView();
    L7:
        mc(r0, r2);
        return;
    L9:
        if (this.b.getVisibility() != 0) goto L19;
        r0 = this.b.getGuideTargetView();
        goto L7
    L19:
        return;
    L12:
        if (this.a.getVisibility() != 0) goto L15;
        this.a.u3(r2);
        return;
    L15:
        if (this.b.getVisibility() != 0) goto L21;
        this.b.Jc(r2);
        return;
    }
}
