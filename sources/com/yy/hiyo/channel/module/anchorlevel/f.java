package com.yy.hiyo.channel.module.anchorlevel;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.anchorlevel.GetAnchorLevelUpgradeRes;
import net.ihago.money.api.anchorlevel.PrizeInfo;
import net.ihago.money.api.anchorlevel.SubLevelConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class f extends YYFrameLayout {

    @Nullable
    private com.yy.hiyo.channel.module.anchorlevel.h a;

    @NotNull
    private final com.yy.hiyo.channel.databinding.b b;
    private me.drakeet.multitype.f c;
    private me.drakeet.multitype.f d;

    @Nullable
    private ObjectAnimator f;

    @Nullable
    private SVGAImageView g;

    @NotNull
    private final Runnable h;

    public static final class a extends RecyclerView.l {
        private final int a;

        public a(int r1) {
            this.a = r1 / 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = this.a;
            r2.set(r6, 0, r6, 0);
        }
    }

    public static final class b extends BaseItemBinder<com.yy.hiyo.channel.module.anchorlevel.data.a, com.yy.hiyo.channel.module.anchorlevel.viewholder.b> {
        b() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.hiyo.channel.module.anchorlevel.viewholder.b) r1, (com.yy.hiyo.channel.module.anchorlevel.data.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.channel.module.anchorlevel.data.a r2) {
            q((com.yy.hiyo.channel.module.anchorlevel.viewholder.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.hiyo.channel.module.anchorlevel.viewholder.b r2, @NotNull com.yy.hiyo.channel.module.anchorlevel.data.a r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
        }

        @NotNull
        protected com.yy.hiyo.channel.module.anchorlevel.viewholder.b r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_anchor_level_reward_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…anchor_level_reward_item)");
            return new com.yy.hiyo.channel.module.anchorlevel.viewholder.b(r5);
        }
    }

    public static final class c extends BaseItemBinder<com.yy.hiyo.channel.module.anchorlevel.data.a, com.yy.hiyo.channel.module.anchorlevel.viewholder.a> {
        c() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.hiyo.channel.module.anchorlevel.viewholder.a) r1, (com.yy.hiyo.channel.module.anchorlevel.data.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.channel.module.anchorlevel.data.a r2) {
            q((com.yy.hiyo.channel.module.anchorlevel.viewholder.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.hiyo.channel.module.anchorlevel.viewholder.a r2, @NotNull com.yy.hiyo.channel.module.anchorlevel.data.a r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
        }

        @NotNull
        protected com.yy.hiyo.channel.module.anchorlevel.viewholder.a r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_anchor_next_level_reward_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…r_next_level_reward_item)");
            return new com.yy.hiyo.channel.module.anchorlevel.viewholder.a(r5);
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<? extends GiftItemInfo>> {
        final /* synthetic */ com.yy.appbase.callback.b<List<com.yy.hiyo.channel.module.anchorlevel.data.a>> a;
        final /* synthetic */ List<com.yy.hiyo.channel.module.anchorlevel.data.a> b;

        d(com.yy.appbase.callback.b<List<com.yy.hiyo.channel.module.anchorlevel.data.a>> r1, List<com.yy.hiyo.channel.module.anchorlevel.data.a> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable List<? extends GiftItemInfo> r6) {
            if (r6 == null) goto L7;
            List<com.yy.hiyo.channel.module.anchorlevel.data.a> r0 = this.b;
            Iterator<T> r7 = r6.iterator();
        L5:
            if (r7.hasNext() == false) goto L7;
            GiftItemInfo r1 = (GiftItemInfo) r7.next();
            String r3 = r1.getStaticIcon();
            Intrinsics.checkNotNullExpressionValue(r3, "it.staticIcon");
            String r2 = r1.getName();
            Intrinsics.checkNotNullExpressionValue(r2, "it.name");
            r0.add(new com.yy.hiyo.channel.module.anchorlevel.data.a(r3, r2));
        L7:
            this.a.O1(this.b, new Object[0]);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r3, @Nullable String r4) {
            this.a.W8(r3, r4, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ f a;

        public e(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.Bc(this.a, new YYSvgaImageView(this.a.getContext()));
            SVGAImageView r0 = f.mc(this.a);
            if (r0 == null) goto L6;
            r0.setLoops(1);
            this.a.addView(r0, -1, -1);
            DyResLoader r1 = DyResLoader.a;
            com.yy.hiyo.dyres.inner.d r2 = x2.b0;
            Intrinsics.checkNotNullExpressionValue(r2, "upgrade_color");
            r1.k(r0, r2, new C1397f(r0));
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.anchorlevel.f$f, reason: collision with other inner class name */
    public static final class C1397f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SVGAImageView a;

        C1397f(SVGAImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            m.l("AnchorLevelUpgradePage", "onFailed e=%s", new Object[]{r3});
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
            this.a.A();
        }
    }

    public static final class g implements Animator.AnimatorListener {
        final /* synthetic */ f a;

        g(f r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            f.xc(this.a);
            f.Ac(this.a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            f.lc(this.a).i.setVisibility(0);
        }
    }

    public static final class h implements Animator.AnimatorListener {
        final /* synthetic */ f a;

        h(f r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            f.Cc(this.a);
            f.uc(this.a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    public static final class i implements com.yy.appbase.callback.b<List<com.yy.hiyo.channel.module.anchorlevel.data.a>> {
        final /* synthetic */ f a;

        i(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<com.yy.hiyo.channel.module.anchorlevel.data.a> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable List<com.yy.hiyo.channel.module.anchorlevel.data.a> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (r3 != null) goto L5;
        L8:
            boolean r5 = true;
        L9:
            if (r5 == true) goto L19;
            YYTextView r6 = f.lc(this.a).l;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.nextRewardTv");
            com.yy.weight.extensions.k.Y(r6);
            YYRecyclerView r7 = f.lc(this.a).k;
            Intrinsics.checkNotNullExpressionValue(r7, "binding.nextRewardListRecyclerView");
            com.yy.weight.extensions.k.Y(r7);
            me.drakeet.multitype.f r8 = f.pc(this.a);
            me.drakeet.multitype.f r0 = null;
            if (r8 != null) goto L13;
            Intrinsics.x("mNextRewardAdapter");
            r8 = null;
        L13:
            r8.y(r3);
            me.drakeet.multitype.f r9 = f.pc(this.a);
            if (r9 != null) goto L16;
            Intrinsics.x("mNextRewardAdapter");
        L17:
            r0.notifyDataSetChanged();
            return;
        L16:
            r0 = r9;
            goto L17
        L19:
            return;
        L5:
            if (r3.isEmpty() == true) goto L8;
            r5 = false;
            goto L9
        }
    }

    public static final class j implements com.yy.appbase.callback.b<List<com.yy.hiyo.channel.module.anchorlevel.data.a>> {
        final /* synthetic */ f a;

        j(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<com.yy.hiyo.channel.module.anchorlevel.data.a> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable List<com.yy.hiyo.channel.module.anchorlevel.data.a> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (r3 != null) goto L5;
        L8:
            boolean r5 = true;
        L9:
            if (r5 == true) goto L19;
            YYTextView r6 = f.lc(this.a).n;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.rewardTv");
            com.yy.weight.extensions.k.Y(r6);
            YYRecyclerView r7 = f.lc(this.a).m;
            Intrinsics.checkNotNullExpressionValue(r7, "binding.rewardListRecyclerView");
            com.yy.weight.extensions.k.Y(r7);
            me.drakeet.multitype.f r8 = f.qc(this.a);
            me.drakeet.multitype.f r0 = null;
            if (r8 != null) goto L13;
            Intrinsics.x("mRewardAdapter");
            r8 = null;
        L13:
            r8.y(r3);
            me.drakeet.multitype.f r9 = f.qc(this.a);
            if (r9 != null) goto L16;
            Intrinsics.x("mRewardAdapter");
        L17:
            r0.notifyDataSetChanged();
            return;
        L16:
            r0 = r9;
            goto L17
        L19:
            return;
        L5:
            if (r3.isEmpty() == true) goto L8;
            r5 = false;
            goto L9
        }
    }

    public static final class k implements Animator.AnimatorListener {
        final /* synthetic */ f a;

        k(f r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            f.wc(this.a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            f.lc(this.a).d.setVisibility(0);
        }
    }

    public static final class l implements Animator.AnimatorListener {
        final /* synthetic */ f a;

        l(f r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            f.lc(this.a).f.setVisibility(0);
        }
    }

    public f(@Nullable Context r4, @Nullable com.yy.hiyo.channel.module.anchorlevel.h r5) {
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.b r7 = com.yy.hiyo.channel.databinding.b.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Anc…lUpgradeBinding::inflate)");
        this.b = r7;
        this.h = new com.yy.hiyo.channel.module.anchorlevel.d(this);
        Ec();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.databinding.b.c(r8, this, true);
        goto L7
    }

    public static final /* synthetic */ void Ac(f r0) {
        r0.Tc();
    }

    public static final /* synthetic */ void Bc(f r0, SVGAImageView r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void Cc(f r0) {
        r0.bd();
    }

    private final void Ec() {
        this.b.m.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.b.m.setHasFixedSize(true);
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.c = r1;
        r1.w(com.yy.hiyo.channel.module.anchorlevel.data.a.class, new b());
        this.b.m.addItemDecoration(new a(w0.d(10.0f)));
        YYRecyclerView r2 = this.b.m;
        me.drakeet.multitype.f r3 = this.c;
        me.drakeet.multitype.f r5 = null;
        if (r3 != null) goto L5;
        Intrinsics.x("mRewardAdapter");
        r3 = null;
    L5:
        r2.setAdapter(r3);
        this.b.k.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.b.k.setHasFixedSize(true);
        me.drakeet.multitype.f r4 = new me.drakeet.multitype.f();
        this.d = r4;
        r4.w(com.yy.hiyo.channel.module.anchorlevel.data.a.class, new c());
        this.b.k.addItemDecoration(new a(w0.d(15.0f)));
        YYRecyclerView r0 = this.b.k;
        me.drakeet.multitype.f r6 = this.d;
        if (r6 != null) goto L8;
        Intrinsics.x("mNextRewardAdapter");
    L9:
        r0.setAdapter(r5);
        this.b.g.setOnClickListener(new com.yy.hiyo.channel.module.anchorlevel.e(this));
        Kc();
        return;
    L8:
        r5 = r6;
        goto L9
    }

    private static final void Fc(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.module.anchorlevel.h r2 = r0.a;
        if (r2 == null) goto L6;
        r2.close();
        return;
    }

    private final void Ic(List<PrizeInfo> r6, com.yy.appbase.callback.b<List<com.yy.hiyo.channel.module.anchorlevel.data.a>> r7) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        Iterator<PrizeInfo> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L15;
        PrizeInfo r2 = r8.next();
        if (r2 == null) goto L4;
        Integer r3 = r2.prize_type;
        if (r3 == null) goto L13;
        if (r3.intValue() != 5) goto L13;
        r1.add(Integer.valueOf((int) r2.prize_id.longValue()));
    L13:
        r0.add(com.yy.hiyo.channel.module.anchorlevel.data.a.c.a(r2));
        goto L4
    L15:
        if (r1.isEmpty() == false) goto L18;
        r7.O1(r0, new Object[0]);
        return;
    L18:
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).On(GiftChannel.RADIO_ROOM_USED_CHANNEL.getChannel(), r1, new d(r7, r0));
    }

    private final ObjectAnimator Jc(View r7, float r8, float r9) {
        ObjectAnimator r10 = com.yy.base.ani.g.d(r7, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{r8, r9}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{r8, r9})});
        Intrinsics.checkNotNullExpressionValue(r10, "ofPropertyValuesHolder(view, scaleX, scaleY)");
        return r10;
    }

    private final void Kc() {
        this.b.h.setAlpha(0.0f);
        this.b.o.setAlpha(0.0f);
        this.b.n.setAlpha(0.0f);
        this.b.m.setAlpha(0.0f);
        this.b.l.setAlpha(0.0f);
        this.b.k.setAlpha(0.0f);
        this.b.g.setAlpha(0.0f);
        this.b.f.setVisibility(4);
        this.b.d.setVisibility(8);
        this.b.i.setVisibility(4);
    }

    private static final void Mc(f r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.b.f.setVisibility(8);
        r2.ad();
    }

    private final void Nc() {
        u.X(new e(this), 0);
    }

    private final void Oc() {
        RecycleImageView r0 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.levelIcon");
        ObjectAnimator r1 = Jc(r0, 0.0f, 1.2f);
        r1.setDuration(700);
        r1.addListener(new g(this));
        r1.start();
    }

    private final void Sc() {
        RecycleImageView r0 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.levelIcon");
        ObjectAnimator r1 = Jc(r0, 1.2f, 1.0f);
        r1.setDuration(500);
        r1.start();
    }

    private final void Tc() {
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.b.j, "rotation", new float[]{0.0f, 360.0f});
        this.f = r0;
        if (r0 == null) goto L6;
        r0.setDuration(6000);
    L6:
        ObjectAnimator r1 = this.f;
        if (r1 == null) goto L10;
        r1.setRepeatCount(-1);
    L10:
        ObjectAnimator r2 = this.f;
        if (r2 == null) goto L14;
        r2.setInterpolator(new LinearInterpolator());
    L14:
        ObjectAnimator r3 = this.f;
        if (r3 == null) goto L18;
        r3.start();
        return;
    }

    private final void Uc() {
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.b.h, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.b(this.b.o, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r4 = com.yy.base.ani.g.b(this.b.n, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r5 = com.yy.base.ani.g.b(this.b.m, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r6 = com.yy.base.ani.g.b(this.b.l, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r7 = com.yy.base.ani.g.b(this.b.k, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.b.g, "alpha", new float[]{0.0f, 1.0f});
        AnimatorSet r3 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r3, this, "");
        r3.play(r0).with(r2).with(r4).with(r5).with(r6).with(r7).with(r1);
        r3.setDuration(500);
        r3.start();
        r3.addListener(new h(this));
    }

    private final void Vc(List<PrizeInfo> r2, List<PrizeInfo> r3) {
        ArrayList r0 = new ArrayList();
        if (r2 == null) goto L5;
        r0.addAll(r2);
    L5:
        if (r3 == null) goto L7;
        r0.addAll(r3);
    L7:
        Ic(r0, new i(this));
    }

    private final void Yc(List<PrizeInfo> r2, List<PrizeInfo> r3) {
        ArrayList r0 = new ArrayList();
        if (r2 == null) goto L5;
        r0.addAll(r2);
    L5:
        if (r3 == null) goto L7;
        r0.addAll(r3);
    L7:
        Ic(r0, new j(this));
    }

    private final void ad() {
        YYFrameLayout r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.avatarLayout");
        ObjectAnimator r1 = Jc(r0, 0.0f, 1.0f);
        r1.setDuration(500);
        r1.addListener(new k(this));
        r1.start();
    }

    private final void bd() {
        RecycleImageView r0 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.bigLevelIcon");
        ObjectAnimator r1 = Jc(r0, 0.0f, 1.0f);
        r1.setDuration(500);
        r1.addListener(new l(this));
        r1.start();
        u.X(this.h, 2000);
    }

    public static /* synthetic */ void gc(f r0) {
        setData$lambda$4(r0);
    }

    public static /* synthetic */ void hc(f r0, View r1) {
        Fc(r0, r1);
    }

    public static /* synthetic */ void jc(f r0) {
        Mc(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.databinding.b lc(f r0) {
        return r0.b;
    }

    public static final /* synthetic */ SVGAImageView mc(f r0) {
        return r0.g;
    }

    public static final /* synthetic */ me.drakeet.multitype.f pc(f r0) {
        return r0.d;
    }

    public static final /* synthetic */ me.drakeet.multitype.f qc(f r0) {
        return r0.c;
    }

    private final void setAnchorLevelInfo(SubLevelConfig r6) {
        if (r6 == null) goto L5;
        this.b.o.setText(x0.l(R.string.short_tips_upgrade_anchor_level, new Object[]{r6.level_name}));
        com.yy.base.imageloader.g.Q(this.b.f, r6.level_icon_big_hl);
        com.yy.base.imageloader.g.Q(this.b.i, r6.level_icon_middle);
        return;
    }

    private static final void setData$lambda$4(f r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Uc();
    }

    private final void stopAllAnimation() {
        ObjectAnimator r0 = this.f;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    public static final /* synthetic */ void uc(f r0) {
        r0.Nc();
    }

    public static final /* synthetic */ void wc(f r0) {
        r0.Oc();
    }

    public static final /* synthetic */ void xc(f r0) {
        r0.Sc();
    }

    @Nullable
    public final com.yy.hiyo.channel.module.anchorlevel.h getCallBacks() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAllAnimation();
        u.Z(this.h);
        SVGAImageView r0 = this.g;
        if (r0 == null) goto L6;
        r0.I();
        return;
    }

    public final void setCallBacks(@Nullable com.yy.hiyo.channel.module.anchorlevel.h r1) {
        this.a = r1;
    }

    public final void setData(@NotNull GetAnchorLevelUpgradeRes r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        SubLevelConfig r0 = r4.current_level_info;
        if (r0 == null) goto L5;
        Yc(r0.fix_infos, r0.random_infos);
        setAnchorLevelInfo(r0);
    L5:
        SubLevelConfig r5 = r4.next_level_info;
        if (r5 == null) goto L8;
        Vc(r5.fix_infos, r5.random_infos);
    L8:
        u.X(new com.yy.hiyo.channel.module.anchorlevel.c(this), 200);
    }

    public final void setUserInfo(@Nullable UserInfoKS r2) {
        if (r2 == null) goto L5;
        com.yy.base.imageloader.g.Q(this.b.b, r2.avatar);
        return;
    }
}
