package com.duowan.hago.virtualscene.list.module.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hago.virtualscenelist.base.bean.ThemeInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListViewItemInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.s8;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.ThemeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends BaseVH<VirtualSceneListViewItemInfo> {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.duowan.hago.virtualscene.list.databinding.a d;

    @Nullable
    private final b f;

    @Nullable
    private final Integer g;

    @NotNull
    private final String h;

    @NotNull
    private final me.drakeet.multitype.f i;

    @NotNull
    private final com.yy.base.event.kvo.helper.a j;

    public static final class a {

        /* JADX INFO: renamed from: com.duowan.hago.virtualscene.list.module.view.l$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0262a extends BaseItemBinder<VirtualSceneListViewItemInfo, l> {
            final /* synthetic */ b b;
            final /* synthetic */ Integer c;

            C0262a(b r1, Integer r2) {
                this.b = r1;
                this.c = r2;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected l q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.duowan.hago.virtualscene.list.databinding.a r8 = com.duowan.hago.virtualscene.list.databinding.a.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new l(r8, this.b, this.c);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = com.duowan.hago.virtualscene.list.databinding.a.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<VirtualSceneListViewItemInfo, l> a(@NotNull b r2, @Nullable Integer r3) {
            Intrinsics.checkNotNullParameter(r2, "clickCb");
            return new C0262a(r2, r3);
        }
    }

    public interface b {
        void a(int r1);

        void b(int r1);
    }

    static {
        k = new a(null);
    }

    public l(@NotNull com.duowan.hago.virtualscene.list.databinding.a r4, @Nullable b r5, @Nullable Integer r6) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        ConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = "VirtualSceneSelectItem";
        me.drakeet.multitype.f r7 = new me.drakeet.multitype.f();
        this.i = r7;
        this.j = new com.yy.base.event.kvo.helper.a(this);
        this.itemView.setOnClickListener(new k(this));
        r4.g.setAdapter(r7);
        LinearLayoutManager r8 = new LinearLayoutManager(r4.b().getContext(), 0, false);
        r4.g.setLayoutManager(r8);
        r7.w(com.duowan.hago.virtualscenelist.base.bean.c.class, new h());
        r4.g.setAdapter(r7);
    }

    private static final void C(l r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.f;
        if (r2 == null) goto L6;
        r2.b(r0.getAdapterPosition());
        return;
    }

    private final void D(VirtualSceneListItemInfo r6) {
        if (r6 == null) goto L6;
        ThemeInfo r0 = r6.getThemeInfo();
        if (r0 == null) goto L6;
        r0.getDeadline();
    L6:
        String r1 = this.h;
        StringBuilder r2 = new StringBuilder();
        r2.append("updateActivity theme =");
        String r3 = null;
        if (r6 == null) goto L11;
        ThemeInfo r4 = r6.getThemeInfo();
        if (r4 == null) goto L11;
        String r5 = r4.getTheme_id();
    L12:
        r2.append(r5);
        r2.append(" deadline=");
        if (r6 == null) goto L17;
        ThemeInfo r7 = r6.getThemeInfo();
        if (r7 == null) goto L17;
        Long r8 = Long.valueOf(r7.getDeadline());
    L18:
        r2.append(r8);
        r2.append(" exper_time=");
        if (r6 == null) goto L23;
        ThemeInfo r9 = r6.getThemeInfo();
        if (r9 == null) goto L23;
        Long r10 = Long.valueOf(r9.getExpire_sec());
    L24:
        r2.append(r10);
        r2.append("describe=");
        if (r6 == null) goto L29;
        ThemeInfo r11 = r6.getThemeInfo();
        if (r11 == null) goto L29;
        String r12 = r11.getDescribe();
    L30:
        r2.append(r12);
        boolean r13 = false;
        m.b(r1, r2.toString(), new Object[0]);
        YYTextView r14 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.tvSceneStatus");
        com.yy.weight.extensions.k.Y(r14);
        if (r6 == null) goto L35;
        ThemeInfo r15 = r6.getThemeInfo();
        if (r15 == null) goto L35;
        String r16 = r15.getDescribe();
    L36:
        if (r16 != null) goto L38;
    L39:
        r13 = true;
    L40:
        if (r13 == true) goto L47;
        YYTextView r17 = this.d.k;
        if (r6 == null) goto L46;
        ThemeInfo r18 = r6.getThemeInfo();
        if (r18 == null) goto L46;
        r3 = r18.getDescribe();
    L46:
        r17.setText(r3);
        return;
    L47:
        YYTextView r19 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.tvSceneStatus");
        com.yy.weight.extensions.k.E(r19);
        return;
    L38:
        if (r16.length() != 0) goto L40;
    L35:
        r16 = null;
    L29:
        r12 = null;
    L23:
        r10 = null;
    L17:
        r8 = null;
    L11:
        r5 = null;
        goto L12
    }

    private final void E(List<com.duowan.hago.virtualscenelist.base.bean.c> r3) {
        if (r3.size() <= 0) goto L5;
        this.i.y(r3);
        this.i.notifyDataSetChanged();
        YYRecyclerView r4 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.rvSceneLabels");
        com.yy.weight.extensions.k.Y(r4);
        return;
    L5:
        YYRecyclerView r5 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.rvSceneLabels");
        com.yy.weight.extensions.k.E(r5);
    }

    private final void F(VirtualSceneListItemInfo r4) {
        String r0 = null;
        if (r4 == null) goto L7;
        ThemeInfo r1 = r4.getThemeInfo();
        if (r1 == null) goto L7;
        String r2 = r1.getDescribe();
    L8:
        if (r2 != null) goto L10;
    L13:
        boolean r3 = true;
    L15:
        if (r3 == false) goto L17;
        YYTextView r5 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvSceneStatus");
        com.yy.weight.extensions.k.E(r5);
        return;
    L17:
        YYTextView r6 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tvSceneStatus");
        com.yy.weight.extensions.k.Y(r6);
        YYTextView r7 = this.d.k;
        if (r4 == null) goto L22;
        ThemeInfo r8 = r4.getThemeInfo();
        if (r8 == null) goto L22;
        r0 = r8.getDescribe();
    L22:
        r7.setText(r0);
        return;
    L10:
        if (r2.length() == 0) goto L13;
        r3 = false;
    L7:
        r2 = null;
        goto L8
    }

    private final void G(boolean r2) {
        if (r2 == false) goto L5;
        YYImageView r3 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.iconSelectStatus");
        com.yy.weight.extensions.k.Y(r3);
        YYView r4 = this.d.c;
        boolean r0 = true;
    L6:
        r4.setSelected(r0);
        return;
    L5:
        YYImageView r5 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.iconSelectStatus");
        com.yy.weight.extensions.k.E(r5);
        r4 = this.d.c;
        r0 = false;
        goto L6
    }

    public static /* synthetic */ void w(l r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void x(l r0, View r1) {
        C(r0, r1);
    }

    private static final void y(l r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.f;
        if (r2 == null) goto L6;
        r2.a(r0.getAdapterPosition());
        return;
    }

    private final com.duowan.hago.virtualscenelist.base.bean.c z(int r7) {
        List<Integer[]> r0 = s8.b.d();
        if (r7 < r0.get(0)[0].intValue()) goto L8;
        if (r7 > r0.get(0)[1].intValue()) goto L8;
        int r1 = R.drawable.icon_vsrpl_level_icon_one;
        String r2 = "#5AD0FF";
        String r3 = "#5892FF";
    L19:
        return new com.duowan.hago.virtualscenelist.base.bean.c("Lv." + r7, r2, r3, r1);
    L8:
        if (r7 < r0.get(1)[0].intValue()) goto L13;
        if (r7 > r0.get(1)[1].intValue()) goto L13;
        r1 = R.drawable.icon_vsrpl_level_icon_two;
        r2 = "#00E3AA";
        r3 = "#00B68B";
    L13:
        if (r7 >= r0.get(2)[0].intValue()) goto L15;
    L17:
        r2 = "#FFAA00";
        r3 = "#FFCB00";
        r1 = R.drawable.icon_vsrpl_level_icon_four;
        goto L19
    L15:
        if (r7 > r0.get(2)[1].intValue()) goto L17;
        r1 = R.drawable.icon_vsrpl_level_icon_three;
        r2 = "#FFA05F";
        r3 = "#F75A22";
        goto L19
    }

    public void A(@Nullable VirtualSceneListViewItemInfo r1, @Nullable List<Object> r2) {
        super.onPartialUpdate(r1, r2);
    }

    public void B(@NotNull VirtualSceneListViewItemInfo r20) {
        Intrinsics.checkNotNullParameter(r20, RemoteMessageConst.DATA);
        super.setData(r20);
        this.j.a();
        this.j.d(r20);
        G(r20.isSelected());
        this.d.j.setText(r20.getItemInfo().getGameInfo().getGname());
        com.yy.base.imageloader.g.D(this.d.d, r20.getItemInfo().getGameInfo().getBigPicUrl(), 320, 130, R.drawable.new_scene_3d_expect_bg);
        int r2 = r20.getItemInfo().getThemeInfo().getTheme_type();
        if (r2 != ThemeType.THEME_ACTIVITY.getValue()) goto L6;
        D(r20.getItemInfo());
    L8:
        boolean r9 = true;
        if (r20.getItemInfo().getThemeInfo().getCrystal_value() <= 0) goto L17;
        if (r20.getItemInfo().getThemeInfo().getValid() == true) goto L17;
        YYTextView r3 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tvPrice");
        com.yy.weight.extensions.k.Y(r3);
        YYTextView r4 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvPrice");
        com.yy.weight.extensions.k.S(r4);
        SpannableStringBuilder r5 = new SpannableStringBuilder(x0.l(R.string.purchase_scene_btn_content, new Object[]{Long.valueOf(r20.getItemInfo().getThemeInfo().getCrystal_value())}));
        Context r7 = this.d.i.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvPrice.context");
        Resources r6 = this.d.i.getResources();
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tvPrice.resources");
        com.yy.weight.utils.f r8 = new com.yy.weight.utils.f(r7, r6);
        r8.u(CommonExtensionsKt.d(Double.valueOf(12.0d)).intValue());
        r8.l("{picture}", r5, R.drawable.icon_diamond_3d);
        if (Build.VERSION.SDK_INT < 28) goto L15;
        String r10 = String.valueOf(r20.getItemInfo().getThemeInfo().getCrystal_value());
        String r11 = String.valueOf(r20.getItemInfo().getThemeInfo().getCrystal_value());
        Typeface r12 = FontUtils.b(FontUtils.FontType.HagoNumber);
        Intrinsics.checkNotNullExpressionValue(r12, "getTypeFace(FontUtils.FontType.HagoNumber)");
        r8.t(r10, r11, r12, r5);
    L15:
        this.d.i.setText(r5);
        this.d.i.setBackgroundResource(R.drawable.drawable_scene_price);
        com.yy.yylite.commonbase.hiido.i.O(com.duowan.hago.virtualscene.list.module.c.a.a("scene_buy_bottom_show", r20.getItemInfo().getThemeInfo().getTheme_id(), this.g));
    L23:
        if (r20.getItemInfo().isAvailable() == true) goto L25;
        d1.u("key_exposure_status_" + r20.getItemInfo().getThemeInfo().getTheme_id(), true);
    L25:
        this.d.h.setOnClickListener(new j(this));
        VirtualSceneListItemInfo r13 = r20.getItemInfo();
        if (r13 == null) goto L33;
        ThemeInfo r14 = r13.getThemeInfo();
        if (r14 == null) goto L33;
        List<com.duowan.hago.virtualscenelist.base.bean.c> r15 = r14.getLabels();
        if (r15 == null) goto L33;
        List<com.duowan.hago.virtualscenelist.base.bean.c> r16 = r.X0(r15);
        if (r16 == null) goto L33;
    L34:
        VirtualSceneListItemInfo r17 = r20.getItemInfo();
        if (r17 == null) goto L41;
        ThemeInfo r18 = r17.getThemeInfo();
        if (r18 == null) goto L41;
        if (r18.getTheme_type() != ThemeType.THEME_MANAGE.getValue()) goto L41;
        boolean r19 = true;
    L42:
        if (r19 == true) goto L44;
    L46:
        VirtualSceneListItemInfo r1 = r20.getItemInfo();
        if (r1 != null) goto L49;
    L51:
        r9 = false;
    L52:
        if (r9 == false) goto L54;
        String r110 = x0.k(R.string.tips_activity_new);
        Intrinsics.checkNotNullExpressionValue(r110, "getString(R.string.tips_activity_new)");
        r16.add(0, new com.duowan.hago.virtualscenelist.base.bean.c(r110, "#F93F55", "#F93F55", 0, 8, null));
    L54:
        E(r16);
        return;
    L49:
        if (r1.isNewScene() != true) goto L51;
    L44:
        if (r20.getItemInfo().getThemeInfo().getThresholdLevel() <= 0) goto L46;
        r16.add(0, z(r20.getItemInfo().getThemeInfo().getThresholdLevel()));
    L41:
        r19 = false;
    L33:
        r16 = new ArrayList();
    L17:
        if (r20.getItemInfo().getThemeInfo().getThresholdLevel() > 0) goto L19;
    L21:
        YYTextView r21 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r21, "binding.tvPrice");
        com.yy.weight.extensions.k.E(r21);
        goto L23
    L19:
        if (r20.getItemInfo().getThemeInfo().getAcquireTime() != 0) goto L21;
        YYTextView r22 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r22, "binding.tvPrice");
        com.yy.weight.extensions.k.Y(r22);
        YYTextView r23 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r23, "binding.tvPrice");
        com.yy.weight.extensions.k.S(r23);
        SpannableStringBuilder r24 = new SpannableStringBuilder(x0.k(R.string.unlock_scene_btn_content));
        Context r25 = this.d.i.getContext();
        Intrinsics.checkNotNullExpressionValue(r25, "binding.tvPrice.context");
        Resources r26 = this.d.i.getResources();
        Intrinsics.checkNotNullExpressionValue(r26, "binding.tvPrice.resources");
        com.yy.weight.utils.f r27 = new com.yy.weight.utils.f(r25, r26);
        r27.u(CommonExtensionsKt.d(Double.valueOf(14.0d)).intValue());
        r27.l("{picture}", r24, R.drawable.icon_scene_unlock);
        this.d.i.setBackgroundResource(R.drawable.drawable_scene_lock);
        this.d.i.setText(r24);
        goto L23
    L6:
        if (r2 != ThemeType.THEME_MANAGE.getValue()) goto L8;
        F(r20.getItemInfo());
        goto L8
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(Object r1, List r2) {
        A((VirtualSceneListViewItemInfo) r1, r2);
    }

    @KvoMethodAnnotation(name = "kvo_selected", sourceClass = VirtualSceneListViewItemInfo.class, thread = 1)
    public final void onSelectedChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (Intrinsics.c(r2.o(), Boolean.TRUE) == false) goto L5;
        boolean r3 = true;
    L6:
        G(r3);
        return;
    L5:
        r3 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        VirtualSceneListViewItemInfo r0 = getData();
        if (r0 == null) goto L6;
        this.j.a();
        this.j.d(r0);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.j.a();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((VirtualSceneListViewItemInfo) r1);
    }
}
