package com.yy.hiyo.channel.creator.page.threedparty;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.duowan.hago.virtualscenelist.base.bean.ThemeInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListViewItemInfo;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.framework.core.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ThreeDPartyRecommendSceneHandler {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.g a;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h b;

    @NotNull
    private final Function1<VirtualSceneListViewItemInfo, Unit> c;

    @NotNull
    private final me.drakeet.multitype.f d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a e;

    @Nullable
    private VirtualSceneListViewItemInfo f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.duowan.hago.virtualscenelist.base.a {
        final /* synthetic */ VirtualSceneListItemInfo a;

        b(VirtualSceneListItemInfo r1) {
            this.a = r1;
        }

        @Override // com.duowan.hago.virtualscenelist.base.a
        @NotNull
        public ThemeInfo f0() {
            return this.a.getThemeInfo();
        }

        @Override // com.duowan.hago.virtualscenelist.base.a
        public void g0(@NotNull String r2, @NotNull Function0<Unit> r3) {
            Intrinsics.checkNotNullParameter(r2, "themeId");
            Intrinsics.checkNotNullParameter(r3, "onConfirm");
        }
    }

    static {
        g = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThreeDPartyRecommendSceneHandler(@NotNull com.yy.hiyo.channel.creator.databinding.g r2, @NotNull com.yy.framework.core.ui.dialog.frame.h r3, @NotNull Function1<? super VirtualSceneListViewItemInfo, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "dialogLinkManager");
        Intrinsics.checkNotNullParameter(r4, "selectedCallback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        me.drakeet.multitype.f r5 = new me.drakeet.multitype.f();
        this.d = r5;
        this.e = new com.yy.base.event.kvo.helper.a(this);
        r5.w(com.duowan.hago.virtualscenelist.base.bean.c.class, com.yy.hiyo.channel.creator.page.threedparty.b.f.a());
        r2.n.addOnLayoutChangeListener(new j(this));
    }

    public static /* synthetic */ void a(ThreeDPartyRecommendSceneHandler r0, VirtualSceneListViewItemInfo r1, View r2) {
        m(r0, r1, r2);
    }

    public static /* synthetic */ void b(ThreeDPartyRecommendSceneHandler r0, VirtualSceneListViewItemInfo r1, View r2) {
        l(r0, r1, r2);
    }

    public static /* synthetic */ void c(ThreeDPartyRecommendSceneHandler r0, View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
        e(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    public static /* synthetic */ void d(ThreeDPartyRecommendSceneHandler r0, VirtualSceneListViewItemInfo r1, View r2) {
        k(r0, r1, r2);
    }

    private static final void e(ThreeDPartyRecommendSceneHandler r0, View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        int r10 = r8 - r6;
        int r11 = r4 - r2;
        VirtualSceneListViewItemInfo r12 = r0.f;
        if (r12 == null) goto L8;
        if (r10 != 0) goto L9;
        if (r11 <= 0) goto L10;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "scene_resource_show").p("game_id ", r12.getItemInfo().getThemeInfo().getTheme_id()));
        return;
    L10:
        return;
    L9:
        return;
    }

    private final void g(Context r3, final VirtualSceneListItemInfo r4) {
        com.duowan.hago.virtualscenelist.base.bean.b r5 = new com.duowan.hago.virtualscenelist.base.bean.b.a(r3, r4.getThemeInfo()).d(this.b).e(1).b(new ThreeDPartyRecommendSceneHandler$onBuy$options$1(r4)).a();
        ((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).r4(r5);
    }

    private final void i(VirtualSceneListItemInfo r3) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.SHOW_VIRTUAL_SCENE_PREVIEW;
        r0.obj = new b(r3);
        r0.arg1 = 1;
        v.r().v(r0);
    }

    private static final void k(ThreeDPartyRecommendSceneHandler r1, VirtualSceneListViewItemInfo r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Context r4 = r1.a.b().getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "binding.root.context");
        r1.g(r4, r2.getItemInfo());
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "scene_resource_click").p("game_id ", r2.getItemInfo().getThemeInfo().getTheme_id()));
    }

    private static final void l(ThreeDPartyRecommendSceneHandler r1, VirtualSceneListViewItemInfo r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i(r2.getItemInfo());
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "scene_resource_review_click").p("game_id ", r2.getItemInfo().getThemeInfo().getTheme_id()));
    }

    private static final void m(ThreeDPartyRecommendSceneHandler r1, VirtualSceneListViewItemInfo r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Context r4 = r1.a.b().getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "binding.root.context");
        r1.g(r4, r2.getItemInfo());
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "scene_resource_buy_click").p("game_id ", r2.getItemInfo().getThemeInfo().getTheme_id()));
    }

    private final void n(boolean r3) {
        if (r3 == false) goto L7;
        YYView r4 = this.a.s;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.recSceneBgSelect");
        com.yy.weight.extensions.k.Y(r4);
        YYImageView r5 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.iconSelectStatus");
        com.yy.weight.extensions.k.Y(r5);
        VirtualSceneListViewItemInfo r6 = this.f;
        if (r6 == null) goto L9;
        this.c.invoke(r6);
        return;
    L9:
        return;
    L7:
        YYView r7 = this.a.s;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.recSceneBgSelect");
        com.yy.weight.extensions.k.E(r7);
        YYImageView r8 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.iconSelectStatus");
        com.yy.weight.extensions.k.E(r8);
    }

    public final void f() {
        if (this.f == null) goto L6;
        this.e.a();
        this.e.d(this.f);
        return;
    }

    public final void h() {
        this.e.a();
    }

    public final void j(@Nullable final VirtualSceneListViewItemInfo r11) {
        this.f = r11;
        if (r11 == null) goto L6;
        this.e.a();
        this.e.d(r11);
    L6:
        if (r11 == null) goto L41;
        Group r1 = this.a.t;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.recSceneGroup");
        com.yy.weight.extensions.k.Y(r1);
        n(r11.isSelected());
        this.a.E.setText(r11.getItemInfo().getGameInfo().getGname());
        String r0 = r11.getBannerUrl();
        if (r0 != null) goto L10;
    L13:
        boolean r2 = true;
    L14:
        if (r2 == false) goto L16;
        String r3 = r11.getItemInfo().getGameInfo().getBigPicUrl();
    L17:
        com.yy.base.imageloader.g.D(this.a.n, r3, 320, 130, R.drawable.new_scene_3d_expect_bg);
        if (r11.getItemInfo().getThemeInfo().getCrystal_value() > 0) goto L20;
    L25:
        YYTextView r4 = this.a.G;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvRecSceneStatus");
        com.yy.weight.extensions.k.J(r4);
        String r5 = r11.getItemInfo().getThemeInfo().getDescribe();
        if (r5 != null) goto L28;
    L31:
        boolean r6 = true;
    L32:
        if (r6 == true) goto L34;
        YYTextView r7 = this.a.F;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvRecSceneDescribe");
        com.yy.weight.extensions.k.Y(r7);
        this.a.F.setText(r11.getItemInfo().getThemeInfo().getDescribe());
    L35:
        YYTextView r8 = this.a.C;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvRecBuy");
        com.yy.weight.extensions.k.E(r8);
    L36:
        this.a.v.setAdapter(this.d);
        com.yy.hiyo.channel.creator.databinding.g r9 = this.a;
        r9.v.setLayoutManager(new LinearLayoutManager(r9.b().getContext(), 0, false));
        if ((!r11.getItemInfo().getThemeInfo().getLabels().isEmpty()) == false) goto L39;
        this.d.y(r11.getItemInfo().getThemeInfo().getLabels());
        this.d.notifyDataSetChanged();
        YYRecyclerView r10 = this.a.v;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.rvSceneLabels");
        com.yy.weight.extensions.k.Y(r10);
    L40:
        this.a.n.setOnClickListener(new k(this, r11));
        this.a.D.setOnClickListener(new l(this, r11));
        this.a.C.setOnClickListener(new m(this, r11));
        return;
    L39:
        YYRecyclerView r12 = this.a.v;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.rvSceneLabels");
        com.yy.weight.extensions.k.E(r12);
        goto L40
    L34:
        YYTextView r13 = this.a.F;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.tvRecSceneDescribe");
        com.yy.weight.extensions.k.J(r13);
        goto L35
    L28:
        if (r5.length() == 0) goto L31;
        r6 = false;
        goto L32
    L20:
        if (r11.getItemInfo().getThemeInfo().getValid() == true) goto L25;
        YYTextView r14 = this.a.C;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.tvRecBuy");
        com.yy.weight.extensions.k.Y(r14);
        YYTextView r15 = this.a.C;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.tvRecBuy");
        com.yy.weight.extensions.k.S(r15);
        SpannableStringBuilder r16 = new SpannableStringBuilder("{picture} " + r11.getItemInfo().getThemeInfo().getCrystal_value());
        Context r17 = this.a.G.getContext();
        Intrinsics.checkNotNullExpressionValue(r17, "binding.tvRecSceneStatus.context");
        Resources r18 = this.a.G.getResources();
        Intrinsics.checkNotNullExpressionValue(r18, "binding.tvRecSceneStatus.resources");
        com.yy.weight.utils.f r19 = new com.yy.weight.utils.f(r17, r18);
        r19.u(CommonExtensionsKt.d(Double.valueOf(12.0d)).intValue());
        r19.l("{picture}", r16, R.drawable.icon_diamond_3d);
        if (Build.VERSION.SDK_INT < 28) goto L24;
        String r20 = String.valueOf(r11.getItemInfo().getThemeInfo().getCrystal_value());
        String r21 = String.valueOf(r11.getItemInfo().getThemeInfo().getCrystal_value());
        Typeface r22 = FontUtils.b(FontUtils.FontType.HagoNumber);
        Intrinsics.checkNotNullExpressionValue(r22, "getTypeFace(FontUtils.FontType.HagoNumber)");
        r19.t(r20, r21, r22, r16);
    L24:
        YYTextView r23 = this.a.F;
        Intrinsics.checkNotNullExpressionValue(r23, "binding.tvRecSceneDescribe");
        com.yy.weight.extensions.k.E(r23);
        YYTextView r24 = this.a.G;
        Intrinsics.checkNotNullExpressionValue(r24, "binding.tvRecSceneStatus");
        com.yy.weight.extensions.k.Y(r24);
        this.a.G.setText(r16);
        goto L36
    L16:
        r3 = r11.getBannerUrl();
        goto L17
    L10:
        if (r0.length() == 0) goto L13;
        r2 = false;
        goto L14
    L41:
        Group r110 = this.a.t;
        Intrinsics.checkNotNullExpressionValue(r110, "binding.recSceneGroup");
        com.yy.weight.extensions.k.E(r110);
    }

    @KvoMethodAnnotation(name = "kvo_selected", sourceClass = VirtualSceneListViewItemInfo.class, thread = 1)
    public final void onSelectedChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        n(Intrinsics.c(r2.o(), Boolean.TRUE));
    }
}
