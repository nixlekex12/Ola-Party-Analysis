package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.NiceImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.ELabel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelRecommendMultiVideo extends BaseAnimatableVH<com.yy.appbase.recommend.bean.l> {

    @NotNull
    public static final a k = null;
    private static final String l = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.e1 h;

    @NotNull
    private final List<String> i;

    @NotNull
    private final kotlin.j j;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelRecommendMultiVideo$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1505a extends BaseItemBinder<com.yy.appbase.recommend.bean.l, ChannelRecommendMultiVideo> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1505a(com.yy.appbase.common.event.c r1) {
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
            protected ChannelRecommendMultiVideo q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.e1 r8 = com.yy.hiyo.channel.module.recommend.databinding.e1.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                ChannelRecommendMultiVideo r9 = new ChannelRecommendMultiVideo(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.e1.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.l, ChannelRecommendMultiVideo> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1505a(r2);
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ ChannelRecommendMultiVideo a;

        b(ChannelRecommendMultiVideo r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r4) {
            YYSvgaImageView r5 = this.a.K().l;
            if (r5 == null) goto L6;
            r5.H(1.0d, false);
            return;
        }
    }

    public static final class c extends com.yy.appbase.callback.g {
        final /* synthetic */ ChannelRecommendMultiVideo a;

        c(ChannelRecommendMultiVideo r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (this.a.x() == false) goto L6;
            this.a.C();
            return;
        }
    }

    static {
        k = new a(null);
        l = x1.s(75);
    }

    public ChannelRecommendMultiVideo(@NotNull com.yy.hiyo.channel.module.recommend.databinding.e1 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        YYConstraintLayout r0 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.h = r3;
        this.i = new ArrayList();
        this.j = kotlin.k.b(new ChannelRecommendMultiVideo$animator$2(this));
        this.itemView.setOnClickListener(new x(this));
        YYTextView r1 = r3.B;
        if (r1 == null) goto L5;
        com.yy.weight.extensions.k.H(r1);
    L5:
        YYTextView r4 = r3.z;
        if (r4 == null) goto L9;
        com.yy.weight.extensions.k.H(r4);
        return;
    }

    public static /* synthetic */ void G(ChannelRecommendMultiVideo r0, View r1) {
        H(r0, r1);
    }

    private static final void H(ChannelRecommendMultiVideo r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.t();
        if (r4 == null) goto L6;
        com.yy.appbase.recommend.bean.l r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.appbase.recommend.common.c(r5), null, 2, null);
        return;
    }

    private final ValueAnimator J() {
        Object r0 = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-animator>(...)");
        return (ValueAnimator) r0;
    }

    private final void M(com.yy.appbase.recommend.bean.l r8) {
        Group r0 = this.h.d;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
    L7:
        if (r8.getCardLabelId() != ELabel.ELabel_Playmate.getValue()) goto L22;
        ChannelLabelBox r1 = ChannelLabelBox.a;
        if (r1.e(r8.getCardLabelId()) == null) goto L22;
        this.h.c.setVisibility(8);
        Group r2 = this.h.d;
        if (r2 == null) goto L14;
        r2.setVisibility(0);
    L14:
        com.yy.hiyo.channel.base.bean.c r9 = r1.e(r8.getCardLabelId());
        if (r9 == null) goto L40;
        YYTextView r3 = this.h.C;
        if (r3 == null) goto L20;
        r3.setText(r9.b());
    L20:
        RecycleImageView r4 = this.h.b;
        String r10 = CommonExtensionsKt.C(r9.c(), CrashConfig.DEFAULT_MAX_NO_OF_LINES, 50, false, 4, null);
    L34:
        com.yy.base.imageloader.g.Q(r4, r10);
        return;
    L40:
        return;
    L22:
        if (r8.getCardLabelId() != 0) goto L24;
    L35:
        Group r11 = this.h.c;
        if (r11 == null) goto L42;
        r11.setVisibility(8);
        return;
    L42:
        return;
    L24:
        if (TextUtils.isEmpty(r8.getCardLabelMsg()) == true) goto L35;
        Group r5 = this.h.c;
        if (r5 == null) goto L29;
        r5.setVisibility(0);
    L29:
        YYTextView r6 = this.h.z;
        if (r6 == null) goto L33;
        r6.setText(r8.getCardLabelMsg());
    L33:
        r10 = ChannelLabelBox.a.g(r8.getCardLabelId());
        r4 = this.h.y;
        goto L34
    }

    private final void N(List<String> r8) {
        int r0 = r8.size();
        if (1 > r0) goto L6;
        if (r0 >= 3) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L10;
        com.yy.base.imageloader.g.Q(this.h.p, r8.get(0) + l);
    L10:
        if (r8.size() != 2) goto L13;
        com.yy.base.imageloader.g.Q(this.h.q, r8.get(1) + l);
    L13:
        if (r8.size() <= 2) goto L16;
        com.yy.base.imageloader.g.Q(this.h.t, r8.get(0) + l);
    L16:
        if (r8.size() != 3) goto L19;
        NiceImageView r2 = this.h.u;
        StringBuilder r3 = new StringBuilder();
        r3.append(r8.get(1));
        String r5 = l;
        r3.append(r5);
        com.yy.base.imageloader.g.Q(r2, r3.toString());
        com.yy.base.imageloader.g.Q(this.h.q, r8.get(2) + r5);
    L19:
        if (r8.size() < 4) goto L22;
        NiceImageView r4 = this.h.v;
        StringBuilder r6 = new StringBuilder();
        r6.append(r8.get(1));
        String r7 = l;
        r6.append(r7);
        com.yy.base.imageloader.g.Q(r4, r6.toString());
        com.yy.base.imageloader.g.Q(this.h.u, r8.get(2) + r7);
        com.yy.base.imageloader.g.Q(this.h.s, r8.get(3) + r7);
        return;
    L22:
        return;
    L6:
        r1 = false;
        goto L7
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void A() {
        J().cancel();
        YYSvgaImageView r0 = this.h.l;
        if (r0 == null) goto L6;
        r0.I();
        return;
    }

    public final void I(int r7) {
        NiceImageView r0 = this.h.t;
        int r2 = 8;
        if (r0 == null) goto L9;
        if (r7 <= 2) goto L7;
        int r4 = 0;
    L8:
        r0.setVisibility(r4);
        goto L9
    L7:
        r4 = 8;
    L9:
        NiceImageView r1 = this.h.v;
        if (r1 == null) goto L16;
        if (r7 <= 2) goto L14;
        int r5 = 0;
    L15:
        r1.setVisibility(r5);
        goto L16
    L14:
        r5 = 8;
    L16:
        NiceImageView r3 = this.h.u;
        if (r3 == null) goto L23;
        if (r7 < 3) goto L21;
        int r6 = 0;
    L22:
        r3.setVisibility(r6);
        goto L23
    L21:
        r6 = 8;
    L23:
        NiceImageView r8 = this.h.s;
        if (r8 == null) goto L30;
        if (r7 <= 3) goto L28;
        int r9 = 0;
    L29:
        r8.setVisibility(r9);
        goto L30
    L28:
        r9 = 8;
    L30:
        NiceImageView r10 = this.h.p;
        if (r10 == null) goto L37;
        if (r7 > 2) goto L35;
        int r11 = 0;
    L36:
        r10.setVisibility(r11);
        goto L37
    L35:
        r11 = 8;
    L37:
        NiceImageView r12 = this.h.q;
        if (r12 == null) goto L49;
        if (2 <= r7) goto L42;
    L44:
        boolean r13 = false;
    L45:
        if (r13 == false) goto L47;
        int r14 = 0;
    L48:
        r12.setVisibility(r14);
        goto L49
    L47:
        r14 = 8;
        goto L48
    L42:
        if (r7 >= 4) goto L44;
        r13 = true;
    L49:
        Guideline r15 = this.h.f;
        if (r15 == null) goto L55;
        if (r7 != 1) goto L53;
        float r16 = 0.5f;
    L54:
        r15.setGuidelinePercent(r16);
        goto L55
    L53:
        r16 = 0.0f;
    L55:
        Guideline r17 = this.h.g;
        if (r17 == null) goto L61;
        if (r7 != 1) goto L59;
        float r18 = 0.794f;
    L60:
        r17.setGuidelinePercent(r18);
        goto L61
    L59:
        r18 = 1.0f;
    L61:
        RecycleImageView r19 = this.h.r;
        if (r19 == null) goto L68;
        if (r7 != 1) goto L66;
        r2 = 0;
    L66:
        r19.setVisibility(r2);
        return;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.databinding.e1 K() {
        return this.h;
    }

    public void L(@NotNull com.yy.appbase.recommend.bean.l r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        YYTextView r0 = this.h.A;
        if (r0 == null) goto L6;
        r0.setText(r5.getName());
    L6:
        YYTextView r1 = this.h.B;
        if (r1 == null) goto L10;
        r1.setText(String.valueOf(r5.getPlayerNum()));
    L10:
        this.i.clear();
        this.i.addAll(r5.getGirlsOnSeatAvatar());
        this.i.addAll(r5.getBoysOnSeatAvatar());
        if (this.i.size() == 0) goto L13;
    L15:
        w();
        M(r5);
        I(this.i.size());
        N(this.i);
        RecycleImageView r2 = this.h.o;
        if (r2 == null) goto L19;
        r2.setVisibility(8);
    L19:
        GlobalNationManager r3 = GlobalNationManager.a;
        if (r3.m() == false) goto L33;
        String r6 = r3.f(r5.getOwnerCountry());
        if (r6 == null) goto L33;
        if (r6.length() != 0) goto L26;
        boolean r4 = true;
    L27:
        if (r4 == true) goto L33;
        RecycleImageView r7 = this.h.o;
        if (r7 == null) goto L32;
        Intrinsics.checkNotNullExpressionValue(r7, "ivFlag");
        r7.setVisibility(0);
    L32:
        com.yy.base.imageloader.g.Q(this.h.o, r6);
        goto L33
    L26:
        r4 = false;
    L33:
        YYSvgaImageView r8 = this.h.l;
        if (r8 == null) goto L37;
        DyResLoader r9 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r10 = com.yy.hiyo.channel.module.recommend.v.e;
        Intrinsics.checkNotNullExpressionValue(r10, "bg_multivideo");
        r9.l(r8, r10, new b(this), false);
        this.h.l.setCallback(new c(this));
        return;
    L37:
        return;
    L13:
        if (TextUtils.isEmpty(r5.getOwnerAvatar()) == true) goto L15;
        this.i.add(r5.getOwnerAvatar());
        goto L15
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        L((com.yy.appbase.recommend.bean.l) r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.viewholder.d
    public void w() {
        ChannelLabelBox r0 = ChannelLabelBox.a;
        com.yy.appbase.recommend.bean.l r1 = getData();
        if (r1 == null) goto L5;
        int r2 = r1.getLabel();
    L6:
        String r3 = r0.g(r2);
        StringBuilder r4 = new StringBuilder();
        r4.append("loadLabel newLabel: ");
        r4.append(r3);
        r4.append(' ');
        com.yy.appbase.recommend.bean.l r5 = getData();
        if (r5 == null) goto L9;
        String r6 = r5.getName();
    L10:
        r4.append(r6);
        com.yy.base.logger.m.l("ChannelRecommendMultiVideo", r4.toString(), new Object[0]);
        com.yy.base.imageloader.g.R(this.h.x, r3, -1);
        return;
    L9:
        r6 = null;
        goto L10
    L5:
        r2 = -1;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void z() {
        YYSvgaImageView r0 = this.h.l;
        if (r0 == null) goto L12;
        boolean r2 = false;
        if (r0 != null) goto L7;
    L9:
        if (r2 == false) goto L12;
        DyResLoader r1 = DyResLoader.a;
        YYSvgaImageView r3 = this.h.l;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.channel.module.recommend.v.e;
        Intrinsics.checkNotNullExpressionValue(r4, "bg_multivideo");
        r1.m(r3, r4, true);
        goto L12
    L7:
        if (r0.m() == true) goto L9;
        r2 = true;
    L12:
        if (J().isRunning() == false) goto L14;
        return;
    L14:
        if ((this.itemView instanceof com.yy.base.memoryrecycle.views.g) == false) goto L16;
        com.yy.base.ani.a.c(J(), this.itemView, "StackLayoutManager");
    L16:
        J().start();
    }
}
