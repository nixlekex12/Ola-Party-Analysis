package com.yy.hiyo.channel.module.endpage.stasrtlevelupgrade;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.f;
import com.yy.hiyo.channel.module.endpage.viewmodel.RewardResource;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class StarLevelUpgradePage extends YYConstraintLayout {

    @NotNull
    private final f d;

    @Nullable
    private Function0<Unit> f;

    @JvmOverloads
    public StarLevelUpgradePage(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public StarLevelUpgradePage(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        f r8 = f.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Cha…radePageBinding::inflate)");
        this.d = r8;
        setBackgroundResource(R.drawable.icon_end_page_new_bg);
        r8.b.setOnClickListener(new a(this));
        setOnClickListener(new b());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = f.b(r9, this);
        goto L7
    }

    public /* synthetic */ StarLevelUpgradePage(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r3(StarLevelUpgradePage r0) {
        y3(r0);
    }

    public static /* synthetic */ void s3(StarLevelUpgradePage r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void t3(View r0) {
        v3(r0);
    }

    private static final void u3(StarLevelUpgradePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.w3();
    }

    private static final void v3(View r0) {
    }

    private final void w3() {
        ViewCompat.e(this).b(0.0f).r(new c(this)).o();
    }

    private static final void y3(StarLevelUpgradePage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function0<Unit> r2 = r1.f;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    @Nullable
    public final Function0<Unit> getMCloseCallback() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setLevelPassRate(int r7) {
        if (r7 <= 0) goto L5;
        YYTextView r1 = this.d.g;
        StringBuilder r5 = new StringBuilder();
        r5.append(r7);
        r5.append('%');
        r1.setText(x0.l(R.string.star_level_upgrade_pass_rate, new Object[]{r5.toString()}));
        ViewGroup.LayoutParams r8 = this.d.i.getLayoutParams();
        Intrinsics.f(r8, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r8)).topMargin = CommonExtensionsKt.d(120).intValue();
        YYTextView r9 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.mTvMessage");
        k.Y(r9);
        return;
    L5:
        YYTextView r10 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.mTvMessage");
        k.E(r10);
    }

    public final void setMCloseCallback(@Nullable Function0<Unit> r1) {
        this.f = r1;
    }

    public final void setNextLevelReward(@NotNull com.yy.hiyo.channel.module.endpage.viewmodel.e r10) {
        Intrinsics.checkNotNullParameter(r10, "level");
        if (r10.b().isEmpty() == false) goto L6;
        YYTextView r11 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.mTvNextLevelTitle");
        k.E(r11);
        YYLinearLayout r12 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.mNextLevelRewardLayout");
        k.E(r12);
        return;
    L6:
        YYTextView r0 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mTvNextLevelTitle");
        k.Y(r0);
        YYLinearLayout r1 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mNextLevelRewardLayout");
        k.Y(r1);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(CommonExtensionsKt.d(30).intValue(), CommonExtensionsKt.d(30).intValue());
        r2.leftMargin = CommonExtensionsKt.d(Double.valueOf(7.5d)).intValue();
        r2.rightMargin = CommonExtensionsKt.d(Double.valueOf(7.5d)).intValue();
        Iterator<T> r13 = r10.b().iterator();
    L8:
        if (r13.hasNext() == false) goto L16;
        com.yy.hiyo.channel.module.endpage.viewmodel.b r3 = (com.yy.hiyo.channel.module.endpage.viewmodel.b) r13.next();
        RecycleImageView r4 = new RecycleImageView(getContext());
        RewardResource r5 = r3.b();
        if (r5 == null) goto L14;
        String r6 = r5.getIcon();
        if (r6 == null) goto L14;
        String r7 = CommonExtensionsKt.C(r6, 30, 30, false, 4, null);
    L15:
        g.Q(r4, r7);
        this.d.d.addView(r4, r2);
    L14:
        r7 = null;
        goto L15
    }

    public final void setUpgradeReward(@NotNull com.yy.hiyo.channel.module.endpage.viewmodel.e r18) {
        Intrinsics.checkNotNullParameter(r18, "level");
        int r0 = r18.b().size();
        if (w0.i() >= (CommonExtensionsKt.d(110).intValue() * r0)) goto L5;
        int r1 = Math.max((w0.i() - (CommonExtensionsKt.d(10).intValue() * r0)) / r0, CommonExtensionsKt.d(60).intValue());
    L6:
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(r1, -2);
        r2.leftMargin = CommonExtensionsKt.d(5).intValue();
        r2.rightMargin = CommonExtensionsKt.d(5).intValue();
        Iterator<T> r3 = r18.b().iterator();
    L8:
        if (r3.hasNext() == false) goto L19;
        com.yy.hiyo.channel.module.endpage.viewmodel.b r4 = (com.yy.hiyo.channel.module.endpage.viewmodel.b) r3.next();
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        StarLevelUpgradeRewardLayout r10 = new StarLevelUpgradeRewardLayout(r5, null, 0, 6, null);
        RewardResource r6 = r4.b();
        String r7 = null;
        if (r6 == null) goto L14;
        String r11 = r6.getIcon();
        if (r11 == null) goto L14;
        String r8 = CommonExtensionsKt.C(r11, 60, 60, false, 4, null);
    L15:
        RewardResource r9 = r4.b();
        if (r9 == null) goto L18;
        r7 = r9.getName();
    L18:
        r10.r3(r4, r8, r7, String.valueOf(r4.a()));
        this.d.f.addView(r10, r2);
    L14:
        r8 = null;
        goto L15
    L19:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086411").p("function_id", "close_pg_star_level_upgrade_show").p("star_level", String.valueOf(r18.a())));
        return;
    L5:
        r1 = CommonExtensionsKt.d(100).intValue();
        goto L6
    }

    public final void z3(@NotNull ViewGroup r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        k.J(this);
        setAlpha(0.0f);
        k.Y(this);
        r2.addView(this);
        ViewCompat.e(this).b(1.0f).o();
    }
}
