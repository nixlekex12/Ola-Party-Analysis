package com.yy.hiyo.channel.module.endpage.view;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.n;
import com.yy.appbase.unifyconfig.config.o;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.x;
import com.yy.pushsvc.BuildConfig;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.extensions.k;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.anchorlevel.AnchorLevelInfo;
import net.ihago.money.api.anchorlevel.GetLiveInfoForCloseRes;
import net.ihago.money.api.anchorlevel.SubLevelConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AnchorLevelDataView extends YYLinearLayout {

    @NotNull
    private final x a;

    @JvmOverloads
    public AnchorLevelDataView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public AnchorLevelDataView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        x r8 = x.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, End…elLayoutBinding::inflate)");
        this.a = r8;
        s();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = x.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ AnchorLevelDataView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final String A(long r3) {
        float r4 = r3 / ((long) BuildConfig.VERSION_CODE);
        NumberFormat r5 = NumberFormat.getNumberInstance(Locale.ENGLISH);
        r5.setMaximumFractionDigits(1);
        r5.setRoundingMode(RoundingMode.HALF_UP);
        r5.setGroupingUsed(false);
        String r6 = r5.format(Float.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r6, "nf.format(h)");
        return r6;
    }

    public static /* synthetic */ void r(AnchorLevelDataView r0, View r1) {
        u(r0, r1);
    }

    private final void setAnchorLevelData(AnchorLevelInfo r3) {
        if (r3 == null) goto L5;
        com.yy.base.imageloader.g.Q(this.a.f, r3.level_icon_small);
        this.a.g.setText(r3.level_name);
        return;
    }

    private final void setProgressData(GetLiveInfoForCloseRes r15) {
        SubLevelConfig r0 = r15.next_level_info;
        if (r0 == null) goto L26;
        Long r1 = r0.min_seconds;
        Long r2 = r0.min_fans;
        Long r3 = r0.min_jindou;
        Intrinsics.checkNotNullExpressionValue(r1, "minSeconds");
        long r4 = r1.longValue();
        int r8 = 0;
        Long r5 = r15.total_seconds;
        if (r4 <= 0) goto L7;
        int r6 = (int) ((r5.longValue() * ((long) 100)) / r1.longValue());
    L11:
        Intrinsics.checkNotNullExpressionValue(r2, "minFans");
        if (r2.longValue() <= 0) goto L14;
        int r7 = (int) ((r15.total_fans.longValue() * ((long) 100)) / r2.longValue());
    L18:
        Intrinsics.checkNotNullExpressionValue(r3, "minJindou");
        long r10 = r3.longValue();
        Long r9 = r15.total_jindou;
        if (r10 <= 0) goto L21;
        r8 = (int) ((r9.longValue() * ((long) 100)) / r3.longValue());
    L24:
        AnchorLevelItemView r11 = this.a.i;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.timeLevelView");
        k.Y(r11);
        this.a.i.setTitle(x0.k(R.string.title_live_time) + "(h)");
        this.a.i.U(r6, 100);
        AnchorLevelItemView r12 = this.a.i;
        Long r13 = r15.total_seconds;
        Intrinsics.checkNotNullExpressionValue(r13, "info.total_seconds");
        r12.T(A(r13.longValue()), A(r1.longValue()));
        AnchorLevelItemView r14 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.fanLevelView");
        k.Y(r14);
        AnchorLevelItemView r16 = this.a.c;
        String r17 = x0.k(R.string.title_fans_count_text);
        Intrinsics.checkNotNullExpressionValue(r17, "getString(R.string.title_fans_count_text)");
        r16.setTitle(r17);
        this.a.c.U(r7, 100);
        this.a.c.T(String.valueOf(r15.total_fans), String.valueOf(r2));
        AnchorLevelItemView r18 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.beanLevelView");
        k.Y(r18);
        AnchorLevelItemView r19 = this.a.b;
        String r20 = x0.k(R.string.btn_bean_income);
        Intrinsics.checkNotNullExpressionValue(r20, "getString(R.string.btn_bean_income)");
        r19.setTitle(r20);
        this.a.b.U(r8, 100);
        AnchorLevelItemView r21 = this.a.b;
        Long r110 = r15.total_jindou;
        Intrinsics.checkNotNullExpressionValue(r110, "info.total_jindou");
        String r22 = p1.t(r110.longValue(), 2);
        Intrinsics.checkNotNullExpressionValue(r22, "getFormatedNumber(info.total_jindou, 2)");
        String r111 = p1.t(r3.longValue(), 2);
        Intrinsics.checkNotNullExpressionValue(r111, "getFormatedNumber(minJindou, 2)");
        r21.T(r22, r111);
        return;
    L21:
        Intrinsics.checkNotNullExpressionValue(r9, "info.total_jindou");
        if (r9.longValue() <= r3.longValue()) goto L24;
        r8 = 100;
        goto L24
    L14:
        Long r23 = r15.total_fans;
        Intrinsics.checkNotNullExpressionValue(r23, "info.total_fans");
        if (r23.longValue() <= r2.longValue()) goto L17;
        r7 = 100;
        goto L18
    L17:
        r7 = 0;
        goto L18
    L7:
        Intrinsics.checkNotNullExpressionValue(r5, "info.total_seconds");
        if (r5.longValue() <= r1.longValue()) goto L10;
        r6 = 100;
        goto L11
    L10:
        r6 = 0;
        goto L11
    }

    private static final void u(AnchorLevelDataView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.z("1");
        com.yy.hiyo.channel.module.endpage.hiido.a.a.d();
    }

    private final void z(String r3) {
        n r0 = (n) UnifyConfig.INSTANCE.getConfigData(BssCode.ANCHOR_LEVEL);
        if (r0 == null) goto L14;
        o r1 = r0.a();
        if (r1 == null) goto L15;
        String r2 = r1.a();
        if (r2 == null) goto L16;
        String r4 = t1.a(r2, "source", r3);
        WebEnvSettings r5 = new WebEnvSettings();
        r5.url = r4;
        r5.isFullScreen = false;
        r5.isShowBackBtn = true;
        r5.webViewBackgroundColor = -1;
        r5.usePageTitle = true;
        c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L17;
        h0 r7 = (h0) r6.U(h0.class);
        if (r7 == null) goto L18;
        r7.loadUrl(r5);
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L15:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s() {
        this.a.h.setOnClickListener(new a(this));
    }

    public final void setDarkStyle(boolean r4) {
        YYTextView r1 = this.a.g;
        if (r4 == false) goto L5;
        r1.setTextColor(i.e("#FFFFFF"));
        this.a.g.setTypeface(Typeface.defaultFromStyle(1));
        this.a.h.setTextColor(i.e("#0B0505"));
        YYImageView r0 = this.a.d;
        int r2 = R.drawable.bg_anchor_level_arrow_rtl;
    L6:
        r0.setImageResource(r2);
        this.a.b.setDarkStyle(r4);
        this.a.c.setDarkStyle(r4);
        this.a.i.setDarkStyle(r4);
        return;
    L5:
        r1.setTextColor(i.e("#0B0505"));
        this.a.g.setTypeface(Typeface.defaultFromStyle(0));
        this.a.h.setTextColor(i.e("#999999"));
        r0 = this.a.d;
        r2 = R.drawable.icon_profile_card_enter_arrow;
        goto L6
    }

    public final void setData(@Nullable GetLiveInfoForCloseRes r2) {
        if (r2 == null) goto L5;
        setAnchorLevelData(r2.current_info);
        setProgressData(r2);
        return;
    }
}
