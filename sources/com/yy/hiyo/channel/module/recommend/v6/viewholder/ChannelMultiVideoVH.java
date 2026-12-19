package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.NiceImageView;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.ELabel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelMultiVideoVH extends BaseAnimatableVH<com.yy.appbase.recommend.bean.l> {

    @NotNull
    public static final a o = null;
    private static final String p = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.y0 h;

    @NotNull
    private final List<String> i;

    @NotNull
    private final kotlin.j j;
    private boolean k;

    @NotNull
    private final List<CircleImageView> l;

    @NotNull
    private final HashSet<String> m;

    @NotNull
    private final List<String> n;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v6.viewholder.ChannelMultiVideoVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1502a extends BaseItemBinder<com.yy.appbase.recommend.bean.l, ChannelMultiVideoVH> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1502a(com.yy.appbase.common.event.c r1) {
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
            protected ChannelMultiVideoVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.channel.module.recommend.databinding.y0 r8 = com.yy.hiyo.channel.module.recommend.databinding.y0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                ChannelMultiVideoVH r9 = new ChannelMultiVideoVH(r8);
                r9.v(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = com.yy.hiyo.channel.module.recommend.databinding.y0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.l, ChannelMultiVideoVH> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1502a(r2);
        }
    }

    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ ChannelMultiVideoVH a;
        final /* synthetic */ com.yy.appbase.recommend.bean.l b;

        b(ChannelMultiVideoVH r1, com.yy.appbase.recommend.bean.l r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            ChannelMultiVideoVH.J(this.a, this.b);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            if (r2.get(0).sex != 1) goto L5;
            ChannelMultiVideoVH.I(this.a, this.b);
            return;
        L5:
            ChannelMultiVideoVH.J(this.a, this.b);
        }
    }

    public static final class c implements com.yy.base.imageloader.g.d {
        final /* synthetic */ ChannelMultiVideoVH a;

        c(ChannelMultiVideoVH r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r5) {
            if (this.a.M().A.getDrawable() != null) goto L5;
            return;
        L5:
            if ((this.a.M().A.getDrawable() instanceof BitmapDrawable) == false) goto L9;
            TransitionDrawable r0 = new TransitionDrawable(new Drawable[]{this.a.M().A.getDrawable(), new BitmapDrawable(this.a.M().b().getResources(), r5)});
            this.a.M().A.setImageDrawable(r0);
            r0.setCrossFadeEnabled(true);
            r0.startTransition(1000);
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class d implements com.yy.base.imageloader.g.d {
        final /* synthetic */ ChannelMultiVideoVH a;

        d(ChannelMultiVideoVH r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r5) {
            if (this.a.M().y != null) goto L5;
            return;
        L5:
            if ((this.a.M().y.getDrawable() instanceof BitmapDrawable) == false) goto L9;
            TransitionDrawable r0 = new TransitionDrawable(new Drawable[]{this.a.M().y.getDrawable(), new BitmapDrawable(this.a.M().b().getResources(), r5)});
            this.a.M().y.setImageDrawable(r0);
            r0.setCrossFadeEnabled(true);
            r0.startTransition(1000);
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    static {
        o = new a(null);
        p = x1.s(75);
    }

    public ChannelMultiVideoVH(@NotNull com.yy.hiyo.channel.module.recommend.databinding.y0 r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0);
        this.h = r4;
        this.i = new ArrayList();
        this.j = kotlin.k.b(new ChannelMultiVideoVH$animator$2(this));
        this.l = kotlin.collections.r.p(new CircleImageView[]{r4.p, r4.q, r4.r, r4.s, r4.t, r4.u});
        this.m = new HashSet();
        this.n = new ArrayList();
        this.itemView.setOnClickListener(new q(this));
        YYTextView r1 = r4.L;
        if (r1 == null) goto L5;
        com.yy.weight.extensions.k.H(r1);
    L5:
        YYTextView r2 = r4.I;
        if (r2 == null) goto L8;
        com.yy.weight.extensions.k.H(r2);
    L8:
        YYTextView r3 = r4.f948J;
        if (r3 == null) goto L11;
        com.yy.weight.extensions.k.H(r3);
    L11:
        YYTextView r5 = r4.H;
        if (r5 == null) goto L15;
        com.yy.weight.extensions.k.H(r5);
        return;
    }

    public static /* synthetic */ void G(ChannelMultiVideoVH r0, View r1) {
        H(r0, r1);
    }

    private static final void H(ChannelMultiVideoVH r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.appbase.common.event.b r5 = r3.t();
        if (r5 == null) goto L6;
        com.yy.appbase.recommend.bean.l r1 = r3.getData();
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r5, new com.yy.appbase.recommend.common.c(r1), null, 2, null);
    L6:
        if (r3.k == false) goto L9;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "list_ratio_boys_to_girls_into_room_click").p("room_id", r3.getData().getId()));
        return;
    }

    public static final /* synthetic */ void I(ChannelMultiVideoVH r0, com.yy.appbase.recommend.bean.l r1) {
        r0.Q(r1);
    }

    public static final /* synthetic */ void J(ChannelMultiVideoVH r0, com.yy.appbase.recommend.bean.l r1) {
        r0.R(r1);
    }

    private final Animator L() {
        Object r0 = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-animator>(...)");
        return (Animator) r0;
    }

    private final void O(com.yy.appbase.recommend.bean.l r5) {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(com.yy.appbase.account.b.n(), new b(this, r5));
    }

    private final void P(com.yy.appbase.recommend.bean.l r8) {
        Group r0 = this.h.f;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
    L7:
        if (r8.getCardLabelId() != ELabel.ELabel_Playmate.getValue()) goto L22;
        ChannelLabelBox r1 = ChannelLabelBox.a;
        if (r1.e(r8.getCardLabelId()) == null) goto L22;
        this.h.d.setVisibility(8);
        Group r2 = this.h.f;
        if (r2 == null) goto L14;
        r2.setVisibility(0);
    L14:
        com.yy.hiyo.channel.base.bean.c r9 = r1.e(r8.getCardLabelId());
        if (r9 == null) goto L28;
        YYTextView r3 = this.h.M;
        if (r3 == null) goto L20;
        r3.setText(r9.b());
    L20:
        com.yy.base.imageloader.g.Q(this.h.b, CommonExtensionsKt.C(r9.c(), CrashConfig.DEFAULT_MAX_NO_OF_LINES, 50, false, 4, null));
        return;
    L28:
        return;
    L22:
        if (r8.getCardLabelId() != 0) goto L24;
    L26:
        this.h.d.setVisibility(8);
        return;
    L24:
        if (TextUtils.isEmpty(r8.getCardLabelMsg()) == true) goto L26;
        this.h.d.setVisibility(0);
        this.h.I.setText(r8.getCardLabelMsg());
        String r4 = ChannelLabelBox.a.g(r8.getCardLabelId());
        com.yy.base.imageloader.g.Q(this.h.G, CommonExtensionsKt.C(r4, 10, 10, false, 4, null));
    }

    private final void Q(com.yy.appbase.recommend.bean.l r4) {
        YYLinearLayout r0 = this.h.c;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        YYTextView r1 = this.h.f948J;
        if (r1 == null) goto L10;
        r1.setText(String.valueOf(r4.getBoysOnSeatAvatar().size()));
    L10:
        YYTextView r2 = this.h.H;
        if (r2 == null) goto L14;
        r2.setText(String.valueOf(r4.getGirlsOnSeatAvatar().size()));
    L14:
        RoundImageView r3 = this.h.D;
        if (r3 == null) goto L18;
        r3.setVisibility(0);
    L18:
        YYTextView r5 = this.h.f948J;
        if (r5 == null) goto L22;
        r5.setVisibility(0);
    L22:
        YYTextView r6 = this.h.H;
        if (r6 == null) goto L26;
        r6.setVisibility(0);
    L26:
        this.k = true;
        Iterator<T> r7 = this.l.iterator();
    L28:
        if (r7.hasNext() == false) goto L30;
        CircleImageView r8 = (CircleImageView) r7.next();
        Intrinsics.checkNotNullExpressionValue(r8, "it");
        com.yy.weight.extensions.k.E(r8);
        goto L28
    L30:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "list_male_to_female_show").p("room_id", r4.getId()));
    }

    private final void R(com.yy.appbase.recommend.bean.l r4) {
        YYTextView r0 = this.h.L;
        if (r0 == null) goto L6;
        r0.setText(String.valueOf(r4.getPlayerNum()));
    L6:
        YYLinearLayout r5 = this.h.c;
        if (r5 == null) goto L10;
        r5.setVisibility(0);
    L10:
        RoundImageView r6 = this.h.D;
        if (r6 == null) goto L14;
        r6.setVisibility(8);
    L14:
        YYTextView r7 = this.h.f948J;
        if (r7 == null) goto L18;
        r7.setVisibility(8);
    L18:
        YYTextView r8 = this.h.H;
        if (r8 == null) goto L22;
        r8.setVisibility(8);
    L22:
        S();
    }

    private final void S() {
        if (GlobalNationManager.a.l() == false) goto L33;
        this.m.clear();
        this.n.clear();
        Iterator<T> r0 = getData().getUserOnSeats().iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        this.m.add(((com.yy.appbase.recommend.bean.s) r0.next()).c());
        goto L6
    L8:
        Iterator<T> r1 = this.m.iterator();
    L9:
        int r2 = 0;
        String r3 = null;
        if (r1.hasNext() == false) goto L20;
        com.yy.appbase.nation.a r4 = GlobalNationManager.h(GlobalNationManager.a, (String) r1.next(), null, 2, null);
        if (r4 == null) goto L14;
        r3 = r4.b();
    L14:
        if (r3 != null) goto L16;
    L17:
        r2 = 1;
    L18:
        if (r2 != 0) goto L9;
        this.n.add(r3);
        goto L9
    L16:
        if (r3.length() != 0) goto L18;
    L20:
        Iterator<T> r5 = this.l.iterator();
    L22:
        if (r5.hasNext() == false) goto L39;
        Object r6 = r5.next();
        int r7 = r2 + 1;
        if (r2 >= 0) goto L26;
        kotlin.collections.r.v();
    L26:
        CircleImageView r8 = (CircleImageView) r6;
        String r9 = (String) kotlin.collections.r.k0(this.n, r2);
        if (r9 == null) goto L29;
        com.yy.base.imageloader.g.Q(r8, CommonExtensionsKt.C(r9, 12, 12, false, 4, null));
        Intrinsics.checkNotNullExpressionValue(r8, "imageView");
        com.yy.weight.extensions.k.Y(r8);
        Unit r10 = Unit.a;
    L30:
        if (r10 != null) goto L32;
        Intrinsics.checkNotNullExpressionValue(r8, "imageView");
        com.yy.weight.extensions.k.E(r8);
    L32:
        r2 = r7;
        goto L22
    L29:
        r10 = null;
        goto L30
    L39:
        return;
    L33:
        Iterator<T> r11 = this.l.iterator();
    L35:
        if (r11.hasNext() == false) goto L54;
        CircleImageView r12 = (CircleImageView) r11.next();
        if (r12 == null) goto L35;
        Intrinsics.checkNotNullExpressionValue(r12, "it");
        com.yy.weight.extensions.k.E(r12);
        goto L35
    }

    private final void T() {
        if (this.i.size() <= 4) goto L10;
        if (this.h.A.getDrawable() == null) goto L10;
        if ((this.h.A.getDrawable() instanceof BitmapDrawable) == false) goto L10;
        com.yy.base.imageloader.g.H(this.h.A.getContext(), this.i.get(4) + p, new c(this));
    L10:
        if (this.i.size() <= 5) goto L17;
        NiceImageView r0 = this.h.y;
        if (r0 != null) goto L14;
        return;
    L14:
        if ((r0.getDrawable() instanceof BitmapDrawable) == false) goto L19;
        com.yy.base.imageloader.g.H(this.h.y.getContext(), this.i.get(5) + p, new d(this));
        return;
    L19:
        return;
    }

    private final void U(List<String> r7) {
        int r0 = r7.size();
        if (r0 != 1) goto L5;
        NiceImageView r1 = this.h.v;
        StringBuilder r2 = new StringBuilder();
        r2.append(r7.get(0));
        r2.append(p);
    L13:
        String r8 = r2.toString();
    L14:
        com.yy.base.imageloader.g.Q(r1, r8);
        return;
    L5:
        if (r0 != 2) goto L7;
        NiceImageView r3 = this.h.w;
        StringBuilder r4 = new StringBuilder();
        r4.append(r7.get(0));
        String r5 = p;
        r4.append(r5);
        com.yy.base.imageloader.g.Q(r3, r4.toString());
        r1 = this.h.x;
        r8 = r7.get(1) + r5;
        goto L14
    L7:
        if (r0 == 3) goto L9;
        NiceImageView r6 = this.h.z;
        StringBuilder r9 = new StringBuilder();
        r9.append(r7.get(0));
        String r10 = p;
        r9.append(r10);
        com.yy.base.imageloader.g.Q(r6, r9.toString());
        com.yy.base.imageloader.g.Q(this.h.B, r7.get(1) + r10);
        com.yy.base.imageloader.g.Q(this.h.A, r7.get(2) + r10);
        r1 = this.h.y;
        r2 = new StringBuilder();
        String r11 = r7.get(3);
    L10:
        r2.append(r11);
        r2.append(r10);
        goto L13
    L9:
        NiceImageView r12 = this.h.w;
        StringBuilder r13 = new StringBuilder();
        r13.append(r7.get(0));
        r10 = p;
        r13.append(r10);
        com.yy.base.imageloader.g.Q(r12, r13.toString());
        com.yy.base.imageloader.g.Q(this.h.B, r7.get(1) + r10);
        r1 = this.h.y;
        r2 = new StringBuilder();
        r11 = r7.get(2);
        goto L10
    }

    @Override // com.yy.hiyo.channel.module.recommend.v6.viewholder.BaseAnimatableVH
    public void A() {
        Animator r0 = L();
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        YYView r1 = this.h.F;
        if (r1 == null) goto L10;
        r1.setAlpha(1.0f);
        return;
    }

    public final void K(int r8) {
        NiceImageView r0 = this.h.v;
        boolean r1 = true;
        int r2 = 8;
        if (r8 != 1) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        NiceImageView r3 = this.h.z;
        if (r8 < 4) goto L9;
        int r5 = 0;
    L10:
        r3.setVisibility(r5);
        NiceImageView r6 = this.h.B;
        if (r8 < 3) goto L13;
        int r7 = 0;
    L14:
        r6.setVisibility(r7);
        NiceImageView r9 = this.h.A;
        if (r8 < 4) goto L17;
        int r10 = 0;
    L18:
        r9.setVisibility(r10);
        NiceImageView r11 = this.h.y;
        if (r8 < 3) goto L21;
        int r12 = 0;
    L22:
        r11.setVisibility(r12);
        NiceImageView r13 = this.h.w;
        if (2 > r8) goto L26;
        if (r8 >= 4) goto L26;
    L27:
        if (r1 == false) goto L29;
        int r14 = 0;
    L30:
        r13.setVisibility(r14);
        NiceImageView r15 = this.h.x;
        if (r8 != 2) goto L33;
        r2 = 0;
    L33:
        r15.setVisibility(r2);
        return;
    L29:
        r14 = 8;
    L26:
        r1 = false;
        goto L27
    L21:
        r12 = 8;
        goto L22
    L17:
        r10 = 8;
        goto L18
    L13:
        r7 = 8;
        goto L14
    L9:
        r5 = 8;
        goto L10
    L5:
        r4 = 8;
        goto L6
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.databinding.y0 M() {
        return this.h;
    }

    public void N(@NotNull com.yy.appbase.recommend.bean.l r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.h.F.setAlpha(1.0f);
        this.h.K.setText(r3.getName());
        O(r3);
        this.i.clear();
        this.i.addAll(r3.getGirlsOnSeatAvatar());
        this.i.addAll(r3.getBoysOnSeatAvatar());
        if (this.i.size() == 0) goto L5;
    L7:
        w();
        P(r3);
        K(this.i.size());
        U(this.i);
        RecycleImageView r4 = this.h.o;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.ivFlag");
        r4.setVisibility(8);
        this.k = false;
        return;
    L5:
        if (TextUtils.isEmpty(r3.getOwnerAvatar()) == true) goto L7;
        this.i.add(r3.getOwnerAvatar());
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        N((com.yy.appbase.recommend.bean.l) r1);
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
        com.yy.base.logger.m.l("ChannelMultiVideoVH", r4.toString(), new Object[0]);
        com.yy.base.imageloader.g.R(this.h.E, r3, -1);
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
        T();
        Animator r0 = L();
        if (r0 == null) goto L6;
        r0.start();
        return;
    }
}
