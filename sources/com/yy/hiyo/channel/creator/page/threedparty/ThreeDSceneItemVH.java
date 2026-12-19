package com.yy.hiyo.channel.creator.page.threedparty;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListViewItemInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.s8;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.s1;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.ThemeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ThreeDSceneItemVH extends BaseVH<VirtualSceneListViewItemInfo> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.e d;

    @Nullable
    private final com.yy.hiyo.channel.creator.page.threedparty.a f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private final kotlin.j h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.page.threedparty.ThreeDSceneItemVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1383a extends BaseItemBinder<VirtualSceneListViewItemInfo, ThreeDSceneItemVH> {
            final /* synthetic */ com.yy.hiyo.channel.creator.page.threedparty.a b;

            C1383a(com.yy.hiyo.channel.creator.page.threedparty.a r1) {
                this.b = r1;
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
            protected ThreeDSceneItemVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.creator.databinding.e r8 = com.yy.hiyo.channel.creator.databinding.e.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new ThreeDSceneItemVH(r8, this.b);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = com.yy.hiyo.channel.creator.databinding.e.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<VirtualSceneListViewItemInfo, ThreeDSceneItemVH> a(@Nullable com.yy.hiyo.channel.creator.page.threedparty.a r2) {
            return new C1383a(r2);
        }
    }

    static {
        i = new a(null);
    }

    public ThreeDSceneItemVH(@NotNull com.yy.hiyo.channel.creator.databinding.e r4, @Nullable com.yy.hiyo.channel.creator.page.threedparty.a r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = r5;
        this.g = new com.yy.base.event.kvo.helper.a(this);
        r4.b().setOnClickListener(new n(this));
        this.h = kotlin.k.a(LazyThreadSafetyMode.NONE, new ThreeDSceneItemVH$countDownTask$2(this));
    }

    private final com.yy.base.taskexecutor.i A() {
        return (com.yy.base.taskexecutor.i) this.h.getValue();
    }

    private final int B(int r6) {
        List<Integer[]> r0 = s8.b.d();
        if (r6 < r0.get(0)[0].intValue()) goto L9;
        if (r6 > r0.get(0)[1].intValue()) goto L9;
        return R.drawable.icon_vsrpl_level_icon_one;
    L9:
        if (r6 < r0.get(1)[0].intValue()) goto L15;
        if (r6 > r0.get(1)[1].intValue()) goto L15;
        return R.drawable.icon_vsrpl_level_icon_two;
    L15:
        if (r6 >= r0.get(2)[0].intValue()) goto L17;
        return R.drawable.icon_vsrpl_level_icon_four;
    L17:
        if (r6 > r0.get(2)[1].intValue()) goto L22;
        return R.drawable.icon_vsrpl_level_icon_three;
    L22:
        return R.drawable.icon_vsrpl_level_icon_four;
    }

    private final void D() {
        long r0 = getData().getItemInfo().getThemeInfo().getDeadline() - (s1.k() / ((long) 1000));
        YYTextView r2 = this.d.g;
        if (r0 >= 86400) goto L5;
        String r1 = s1.c(r0);
    L6:
        r2.setText(r1);
        return;
    L5:
        r1 = CommonExtensionsKt.g(Long.valueOf(r0));
        goto L6
    }

    public static /* synthetic */ void w(ThreeDSceneItemVH r0, View r1) {
        x(r0, r1);
    }

    private static final void x(ThreeDSceneItemVH r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.creator.page.threedparty.a r3 = r1.f;
        if (r3 == null) goto L6;
        VirtualSceneListViewItemInfo r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.creator.databinding.e y(ThreeDSceneItemVH r0) {
        return r0.d;
    }

    public static final /* synthetic */ void z(ThreeDSceneItemVH r0) {
        r0.D();
    }

    public void C(@NotNull VirtualSceneListViewItemInfo r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        A().stop();
        com.yy.base.imageloader.g.D(this.d.d, r9.getItemInfo().getGameInfo().getIconUrl(), 72, 72, R.drawable.bg_rect_333333);
        this.d.i.setText(r9.getItemInfo().getGameInfo().getGname());
        if (r9.isSelected() == false) goto L5;
        YYImageView r0 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivSelectFlag");
        com.yy.weight.extensions.k.Y(r0);
        YYView r1 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.selectedBorder");
        com.yy.weight.extensions.k.Y(r1);
    L6:
        long r2 = r9.getItemInfo().getLastUsedTime();
        YYTextView r3 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tvPromotingTips");
        if (r2 != 0) goto L9;
        com.yy.weight.extensions.k.Y(r3);
    L10:
        int r4 = r9.getItemInfo().getThemeInfo().getTheme_type();
        if (r4 != ThemeType.THEME_ACTIVITY.getValue()) goto L20;
        long r5 = r9.getItemInfo().getThemeInfo().getDeadline() - (s1.k() / ((long) 1000));
        YYImageView r10 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.ivTag");
        com.yy.weight.extensions.k.Y(r10);
        this.d.c.setImageResource(R.drawable.icon_countdown);
        YYTextView r11 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.tvDescription");
        com.yy.weight.extensions.k.Y(r11);
        D();
        boolean r12 = false;
        if (1 <= r5) goto L15;
    L17:
        if (r12 == false) goto L30;
        A().start();
        return;
    L30:
        return;
    L15:
        if (r5 >= 86400) goto L17;
        r12 = true;
        goto L17
    L20:
        if (r4 != ThemeType.THEME_MANAGE.getValue()) goto L28;
        YYTextView r6 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tvDescription");
        com.yy.weight.extensions.k.Y(r6);
        YYImageView r7 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.ivTag");
        com.yy.weight.extensions.k.Y(r7);
        if (r9.getItemInfo().getThemeInfo().getThresholdLevel() > 0) goto L24;
    L26:
        this.d.c.setImageResource(R.drawable.icon_decorate);
        YYTextView r8 = this.d.g;
        StringBuilder r13 = new StringBuilder();
        r13.append(r9.getItemInfo().getThemeInfo().getCurrentDecoration());
        r13.append('/');
        r13.append(r9.getItemInfo().getThemeInfo().getDecorationTarget());
    L27:
        r8.setText(r13.toString());
        return;
    L24:
        if (r9.getItemInfo().isNewScene() == false) goto L26;
        this.d.c.setImageResource(B(r9.getItemInfo().getThemeInfo().getThresholdLevel()));
        r8 = this.d.g;
        r13 = new StringBuilder();
        r13.append("Lv.");
        r13.append(r9.getItemInfo().getThemeInfo().getThresholdLevel());
        goto L27
    L28:
        YYTextView r14 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.tvDescription");
        com.yy.weight.extensions.k.E(r14);
        YYImageView r15 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.ivTag");
        com.yy.weight.extensions.k.E(r15);
        return;
    L9:
        com.yy.weight.extensions.k.E(r3);
        goto L10
    L5:
        YYImageView r16 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.ivSelectFlag");
        com.yy.weight.extensions.k.E(r16);
        YYView r17 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.selectedBorder");
        com.yy.weight.extensions.k.E(r17);
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_selected", sourceClass = VirtualSceneListViewItemInfo.class, thread = 1)
    public final void onSelectedChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        VirtualSceneListViewItemInfo r4 = getData();
        boolean r0 = true;
        if (r4 != null) goto L5;
    L7:
        r0 = false;
    L9:
        if (r0 == false) goto L11;
        YYImageView r1 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.ivSelectFlag");
        com.yy.weight.extensions.k.Y(r1);
        YYView r2 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.selectedBorder");
        com.yy.weight.extensions.k.Y(r2);
        return;
    L11:
        YYImageView r5 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.ivSelectFlag");
        com.yy.weight.extensions.k.E(r5);
        YYView r6 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.selectedBorder");
        com.yy.weight.extensions.k.E(r6);
        return;
    L5:
        if (r4.isSelected() != true) goto L7;
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        this.g.a();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        VirtualSceneListViewItemInfo r0 = getData();
        if (r0 == null) goto L6;
        this.g.d(r0);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        C((VirtualSceneListViewItemInfo) r1);
    }
}
