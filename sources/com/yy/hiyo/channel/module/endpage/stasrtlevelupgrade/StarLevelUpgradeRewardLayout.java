package com.yy.hiyo.channel.module.endpage.stasrtlevelupgrade;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.g;
import com.yy.hiyo.channel.module.endpage.viewmodel.RewardResource;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class StarLevelUpgradeRewardLayout extends YYConstraintLayout {

    @NotNull
    private final g d;

    @JvmOverloads
    public StarLevelUpgradeRewardLayout(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public StarLevelUpgradeRewardLayout(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        g r8 = g.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Cha…rdLayoutBinding::inflate)");
        this.d = r8;
        setBackgroundResource(R.drawable.bg_channel_endpage_reward_content_bg);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = g.b(r9, this);
        goto L7
    }

    public /* synthetic */ StarLevelUpgradeRewardLayout(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void r3(@NotNull com.yy.hiyo.channel.module.endpage.viewmodel.b r8, @Nullable String r9, @Nullable String r10, @Nullable String r11) {
        Intrinsics.checkNotNullParameter(r8, "reward");
        com.yy.base.imageloader.g.Q(this.d.b, r9);
        this.d.d.setText(r10);
        String r0 = "";
        String r1 = null;
        if (r8.a() <= 1) goto L29;
        if (r8.d() == false) goto L15;
        float r12 = (r8.a() * 1.0f) / TimeUnit.DAYS.toSeconds(1);
        YYTextView r13 = this.d.c;
        int r14 = (int) r12;
        if (r14 <= 1) goto L9;
        String r15 = "x " + r14 + ' ' + x0.k(R.string.tip_wemeet_days);
    L14:
        r13.setText(r15);
        return;
    L9:
        StringBuilder r2 = new StringBuilder();
        if (r14 != 1) goto L12;
        String r16 = "x " + r14 + ' ';
    L13:
        r2.append(r16);
        r2.append(x0.k(R.string.tip_wemeet_day));
        r15 = r2.toString();
        goto L14
    L12:
        r16 = String.format("x %.2f ", Arrays.copyOf(new Object[]{Float.valueOf(r12)}, 1));
        Intrinsics.checkNotNullExpressionValue(r16, "format(this, *args)");
        goto L13
    L15:
        RewardResource r17 = r8.b();
        if (r17 == null) goto L21;
        String r18 = r17.getUnits();
        if (r18 == null) goto L21;
        r1 = r18;
    L24:
        if (r1 == null) goto L27;
        r0 = r1;
    L27:
        this.d.c.setText("x " + r11 + ' ' + r0);
        return;
    L21:
        RewardResource r19 = r8.b();
        if (r19 == null) goto L24;
        r1 = r19.getUnit();
        goto L24
    L29:
        if (r8.a() != 1) goto L38;
        r13 = this.d.c;
        StringBuilder r110 = new StringBuilder();
        r110.append("x ");
        r110.append(r11);
        r110.append(' ');
        RewardResource r20 = r8.b();
        if (r20 == null) goto L33;
        r1 = r20.getUnit();
    L33:
        if (r1 == null) goto L36;
        r0 = r1;
    L36:
        r110.append(r0);
        r15 = r110.toString();
        goto L14
    L38:
        if (Intrinsics.c(r11, "0") == true) goto L43;
        this.d.c.setText(r11);
        return;
    }
}
