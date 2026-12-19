package com.yy.hiyo.channel.module.endpage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.n;
import com.yy.hiyo.channel.module.endpage.viewmodel.RewardResource;
import com.yy.hiyo.channel.module.endpage.viewmodel.StarInfoVM;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class StarRewardInfoView extends YYConstraintLayout {

    @NotNull
    private final n d;

    @Nullable
    private Function0<Unit> f;

    @JvmOverloads
    public StarRewardInfoView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public StarRewardInfoView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        n r8 = n.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Cha…InfoViewBinding::inflate)");
        this.d = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = n.b(r9, this);
        goto L7
    }

    public /* synthetic */ StarRewardInfoView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private static final void B3(StarRewardInfoView r1, StarInfoVM r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$this_with");
        if (com.yy.appbase.extension.a.a(r3) == false) goto L5;
        k.Y(r1);
        r1.w3(r2);
        return;
    L5:
        k.E(r1);
    }

    public static /* synthetic */ void r3(StarRewardInfoView r0, StarInfoVM r1, com.yy.hiyo.channel.module.endpage.viewmodel.f r2) {
        y3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(StarRewardInfoView r0, StarInfoVM r1, Boolean r2) {
        B3(r0, r1, r2);
    }

    public static /* synthetic */ void t3(StarInfoVM r0, com.yy.hiyo.channel.module.endpage.viewmodel.f r1, StarRewardInfoView r2, View r3) {
        z3(r0, r1, r2, r3);
    }

    private final String u3(long r2) {
        return p1.t(r2, 1);
    }

    private final void w3(final StarInfoVM r4) {
        r4.df().j(r4.mo770getLifeCycleOwner(), new f(this, r4));
    }

    private static final void y3(final StarRewardInfoView r11, final StarInfoVM r12, final com.yy.hiyo.channel.module.endpage.viewmodel.f r13) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        Intrinsics.checkNotNullParameter(r12, "$this_with");
        if (r13 == null) goto L46;
        int r1 = 0;
        m.l("StarRewardInfoView", "observeStarInfo " + r13, new Object[0]);
        r11.d.j.setText(r11.u3(r13.c()));
        RecycleImageView r2 = r11.d.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.rewardIconA");
        RecycleImageView r3 = r11.d.f;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.rewardIconB");
        RecycleImageView r4 = r11.d.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.rewardIconC");
        List r0 = r.p(new RecycleImageView[]{r2, r3, r4});
        List<com.yy.hiyo.channel.module.endpage.viewmodel.b> r5 = r13.a();
        ArrayList r6 = new ArrayList();
        Iterator<T> r7 = r5.iterator();
    L5:
        String r8 = null;
        if (r7.hasNext() == false) goto L13;
        Object r9 = r7.next();
        RewardResource r10 = ((com.yy.hiyo.channel.module.endpage.viewmodel.b) r9).b();
        if (r10 == null) goto L11;
        r8 = r10.getIcon();
    L11:
        if (CommonExtensionsKt.k(r8) == false) goto L5;
        r6.add(r9);
        goto L5
    L13:
        ArrayList r14 = new ArrayList(r.w(r6, 10));
        Iterator r15 = r6.iterator();
    L15:
        if (r15.hasNext() == false) goto L23;
        RewardResource r16 = ((com.yy.hiyo.channel.module.endpage.viewmodel.b) r15.next()).b();
        if (r16 == null) goto L19;
        String r17 = r16.getIcon();
    L20:
        if (r17 != null) goto L22;
        r17 = "";
    L22:
        r14.add(r17);
        goto L15
    L19:
        r17 = null;
        goto L20
    L23:
        Iterator r18 = r14.iterator();
    L25:
        if (r18.hasNext() == false) goto L33;
        Object r19 = r18.next();
        int r20 = r1 + 1;
        if (r1 >= 0) goto L29;
        r.v();
    L29:
        String r21 = (String) r19;
        RecycleImageView r22 = (RecycleImageView) r.k0(r0, r1);
        if (r22 == null) goto L32;
        k.Y(r22);
        k.s(r22, CommonExtensionsKt.C(r21, 0, 0, false, 7, null));
    L32:
        r1 = r20;
        goto L25
    L33:
        r11.setOnClickListener(new g(r12, r13, r11));
        return;
    }

    private static final void z3(StarInfoVM r0, com.yy.hiyo.channel.module.endpage.viewmodel.f r1, StarRewardInfoView r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "$this_with");
        Intrinsics.checkNotNullParameter(r1, "$reward");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r0.Ze(r1.b());
        Function0<Unit> r4 = r2.f;
        if (r4 == null) goto L6;
        r4.invoke();
        return;
    }

    @Nullable
    public final Function0<Unit> getOnClickListener() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setLightStyle(boolean r7) {
        if (r7 == false) goto L18;
        this.d.j.setTextColor(x0.b(R.color.color_0b0505));
        YYTextView r8 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.starText");
        k.H(r8);
        this.d.i.setTextColor(x0.b(R.color.color_999999));
        com.yy.weight.e.d(this.d.b, CommonExtensionsKt.d(8).intValue(), 0, CommonExtensionsKt.d(6).intValue(), 0);
        ViewGroup.LayoutParams r9 = this.d.d.getLayoutParams();
        ViewGroup.MarginLayoutParams r2 = null;
        if ((r9 instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
        ViewGroup.MarginLayoutParams r10 = (ViewGroup.MarginLayoutParams) r9;
    L7:
        if (r10 == null) goto L9;
        r10.setMarginEnd(CommonExtensionsKt.d(6).intValue());
        this.d.d.setLayoutParams(r10);
    L9:
        ViewGroup.LayoutParams r11 = this.d.f.getLayoutParams();
        if ((r11 instanceof ViewGroup.MarginLayoutParams) == false) goto L12;
        r2 = (ViewGroup.MarginLayoutParams) r11;
    L12:
        if (r2 == null) goto L14;
        r2.setMarginEnd(CommonExtensionsKt.d(6).intValue());
        this.d.f.setLayoutParams(r2);
    L14:
        this.d.b.getLayoutParams().width = CommonExtensionsKt.d(24).intValue();
        this.d.b.getLayoutParams().height = CommonExtensionsKt.d(10).intValue();
        RecycleImageView r12 = this.d.b;
        r12.setLayoutParams(r12.getLayoutParams());
        this.d.b.setImageResource(R.drawable.channel_drawer_star_icon_more);
        RecycleImageView r0 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.rewardIconA");
        RecycleImageView r1 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.rewardIconB");
        RecycleImageView r3 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.rewardIconC");
        Iterator r13 = r.p(new RecycleImageView[]{r0, r1, r3}).iterator();
    L16:
        if (r13.hasNext() == false) goto L20;
        RecycleImageView r4 = (RecycleImageView) r13.next();
        r4.getLayoutParams().width = CommonExtensionsKt.d(30).intValue();
        r4.getLayoutParams().height = CommonExtensionsKt.d(30).intValue();
        r4.setPadding(CommonExtensionsKt.d(2).intValue(), CommonExtensionsKt.d(2).intValue(), CommonExtensionsKt.d(2).intValue(), CommonExtensionsKt.d(2).intValue());
        r4.setLayoutParams(r4.getLayoutParams());
        r4.setBackgroundResource(R.drawable.channel_reward_icon_bg_stroke);
        goto L16
    L20:
        return;
    L6:
        r10 = null;
        goto L7
    }

    public final void setOnClickListener(@Nullable Function0<Unit> r1) {
        this.f = r1;
    }

    public final void setViewModel(@NotNull final StarInfoVM r4) {
        Intrinsics.checkNotNullParameter(r4, "viewModel");
        r4.ef().j(r4.mo770getLifeCycleOwner(), new e(this, r4));
    }

    public final boolean v3() {
        CharSequence r0 = this.d.j.getText();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        return !r1;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L10
    }
}
