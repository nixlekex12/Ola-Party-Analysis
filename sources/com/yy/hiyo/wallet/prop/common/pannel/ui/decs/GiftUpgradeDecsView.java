package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.gift.GiftProgressItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.databinding.i0;
import com.yy.pushsvc.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GiftUpgradeDecsView extends YYConstraintLayout {

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.x d;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h f;

    @NotNull
    private String g;

    @Nullable
    private GiftProgressItemInfo h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final i0 j;

    @NotNull
    private final kotlin.j k;

    public static final class a implements com.yy.hiyo.wallet.base.weight.f.b {
        final /* synthetic */ GiftUpgradeDecsView a;

        a(GiftUpgradeDecsView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.weight.f.b
        public void c() {
            GiftUpgradeDecsView.v3(this.a).a();
        }

        @Override // com.yy.hiyo.wallet.base.weight.f.b
        public void d() {
            GiftUpgradeDecsView.v3(this.a).a();
        }
    }

    public GiftUpgradeDecsView(@NotNull final Context r4, @Nullable com.yy.hiyo.wallet.prop.common.pannel.x r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        this.d = r5;
        this.g = "";
        this.i = kotlin.k.b(new GiftUpgradeDecsView$kvoBinder$2(this));
        LayoutInflater r1 = LayoutInflater.from(r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        i0 r6 = i0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …radeDecsBinding::inflate)");
        this.j = r6;
        this.k = kotlin.k.b(new GiftUpgradeDecsView$timeRunnable$2(this));
        FontUtils.d(r6.j, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        FontUtils.d(r6.i, FontUtils.b(FontUtils.FontType.HagoNumber));
        setOnClickListener(new q(r4, this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r4, e);
        LayoutInflater r2 = LayoutInflater.from(r4);
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");
        r6 = i0.c(r2, this, true);
        goto L7
    }

    private final void B3() {
        com.yy.hiyo.wallet.prop.common.pannel.x r0 = this.d;
        if (r0 == null) goto L5;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.a(r0, 8, 0, 2, null);
    L5:
        setVisibility(8);
        getTimeRunnable().stop();
    }

    private final void C3(int r4) {
        com.yy.hiyo.wallet.prop.common.pannel.x r5 = this.d;
        if (r5 == null) goto L5;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.a(r5, 0, 0, 2, null);
    L5:
        setVisibility(0);
    }

    private final void H3() {
        GiftProgressItemInfo r0 = this.h;
        if (r0 == null) goto L18;
        if (r0 == null) goto L6;
        int r1 = r0.getCountDown();
    L7:
        if (r1 <= 0) goto L18;
        GiftProgressItemInfo r2 = this.h;
        Intrinsics.e(r2);
        long r3 = r2.getCountDown();
        long r5 = SystemClock.elapsedRealtime();
        GiftProgressItemInfo r4 = this.h;
        Intrinsics.e(r4);
        if ((r3 - ((r5 - r4.getElapsedRealtime()) / ((long) 1000))) > 0) goto L16;
        GiftProgressItemInfo r6 = this.h;
        if (r6 == null) goto L14;
        r6.resetProgress();
    L14:
        this.j.i.setText(z3(0));
        getTimeRunnable().stop();
        return;
    L16:
        getTimeRunnable().start();
        return;
    L6:
        r1 = 0;
    L18:
        getTimeRunnable().stop();
        this.j.i.setText(z3(0));
    }

    private final com.yy.framework.core.ui.dialog.frame.h getDialogManager() {
        if (this.f != null) goto L5;
        this.f = new com.yy.framework.core.ui.dialog.frame.h(getContext());
    L5:
        com.yy.framework.core.ui.dialog.frame.h r0 = this.f;
        Intrinsics.e(r0);
        return r0;
    }

    private final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return (com.yy.base.event.kvo.helper.a) this.i.getValue();
    }

    private final com.yy.base.taskexecutor.i getTimeRunnable() {
        return (com.yy.base.taskexecutor.i) this.k.getValue();
    }

    public static /* synthetic */ void r3(Context r0, GiftUpgradeDecsView r1, View r2) {
        s3(r0, r1, r2);
    }

    private static final void s3(Context r6, GiftUpgradeDecsView r7, View r8) {
        Intrinsics.checkNotNullParameter(r6, "$context");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        ArrayList r4 = new ArrayList();
        String r9 = x0.k(R.string.gift_upgrade_rule1);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(\n             …_rule1,\n                )");
        r4.add(r9);
        String r10 = x0.k(R.string.gift_upgrade_rule2);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(\n             …_rule2,\n                )");
        r4.add(r10);
        String r11 = x0.k(R.string.gift_upgrade_rule3);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(\n             …_rule3,\n                )");
        r4.add(r11);
        String r2 = x0.k(R.string.gift_upgrade_rule_title);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(\n             …rule_title,\n            )");
        String r3 = x0.k(R.string.button_ok);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(\n             ….button_ok,\n            )");
        com.yy.hiyo.wallet.base.weight.f r12 = new com.yy.hiyo.wallet.base.weight.f.a(r6, r2, r3, r4, new a(r7)).o();
        r7.getDialogManager().x(r12);
        com.yy.hiyo.wallet.prop.common.pannel.x r0 = r7.d;
        if (r0 == null) goto L10;
        GiftProgressItemInfo r13 = r7.h;
        if (r13 == null) goto L7;
        GiftItemInfo r14 = r13.getGiftItemInfo();
    L8:
        com.yy.hiyo.wallet.prop.common.pannel.x.a.b(r0, r14, r7.g, 0, 4, null);
        return;
    L7:
        r14 = null;
        goto L8
    }

    public static final /* synthetic */ String t3(GiftUpgradeDecsView r0, long r1) {
        return r0.z3(r1);
    }

    public static final /* synthetic */ i0 u3(GiftUpgradeDecsView r0) {
        return r0.j;
    }

    @KvoMethodAnnotation(name = "kvo_gift_count_down", sourceClass = GiftProgressItemInfo.class, thread = 1)
    private final void updateGiftList(com.yy.base.event.kvo.b r1) {
        H3();
    }

    @KvoMethodAnnotation(name = "kvo_gift_progress", sourceClass = GiftProgressItemInfo.class, thread = 1)
    private final void updateProgress(com.yy.base.event.kvo.b r6) {
        GiftProgressItemInfo r7 = this.h;
        if (r7 == null) goto L5;
        Intrinsics.e(r7);
        int r8 = r7.getProgress();
        GiftProgressItemInfo r1 = this.h;
        Intrinsics.e(r1);
        int r2 = (int) r1.getGiftItemInfo().getAmbienceInfo().a();
    L6:
        YYTextView r3 = this.j.h;
        StringBuilder r4 = new StringBuilder();
        r4.append(r8);
        r4.append('/');
        r4.append(r2);
        r3.setText(r4.toString());
        if (r2 <= 0) goto L9;
        this.j.g.setProgress((r8 * 100) / r2);
        return;
    L9:
        this.j.g.setProgress(0);
        return;
    L5:
        r8 = 0;
        r2 = 0;
        goto L6
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h v3(GiftUpgradeDecsView r0) {
        return r0.getDialogManager();
    }

    public static final /* synthetic */ GiftProgressItemInfo w3(GiftUpgradeDecsView r0) {
        return r0.h;
    }

    public static final /* synthetic */ void y3(GiftUpgradeDecsView r0) {
        r0.H3();
    }

    private final String z3(long r12) {
        if (r12 <= 3600) goto L5;
        long r6 = r12 / ((long) BuildConfig.VERSION_CODE);
        StringBuilder r8 = new StringBuilder();
        d0 r9 = d0.a;
        String r7 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r6)}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        r8.append(r7);
        r8.append(':');
        String r10 = r8.toString();
    L6:
        long r11 = 60;
        long r13 = (r12 % ((long) BuildConfig.VERSION_CODE)) / r11;
        StringBuilder r1 = new StringBuilder();
        r1.append(r10);
        d0 r14 = d0.a;
        String r15 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r13)}, 1));
        Intrinsics.checkNotNullExpressionValue(r15, "format(format, *args)");
        r1.append(r15);
        r1.append(':');
        String r16 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(r12 % r11)}, 1));
        Intrinsics.checkNotNullExpressionValue(r16, "format(format, *args)");
        r1.append(r16);
        return r1.toString();
    L5:
        r10 = "00:";
        goto L6
    }

    public final void D3(@Nullable GiftProgressItemInfo r9) {
        this.h = r9;
        if (r9 != null) goto L6;
        B3();
        return;
    L6:
        C3(r9.getGiftItemInfo().getPropsId());
        this.j.j.setText(x0.l(R.string.gift_decs_upgrade_text, new Object[]{Long.valueOf(r9.getGiftItemInfo().getAmbienceInfo().a())}));
        com.yy.hiyo.wallet.prop.common.pannel.x r2 = this.d;
        if (r2 == null) goto L9;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.c(r2, r9.getGiftItemInfo(), "", 0, 4, null);
    L9:
        float r3 = 40;
        com.yy.base.imageloader.g.C(this.j.d, r9.getGiftItemInfo().getStaticIcon(), w0.d(r3), w0.d(r3));
        getKvoBinder().a();
        getKvoBinder().d(r9);
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.x getMGiftDecsCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getKvoBinder().a();
        getTimeRunnable().stop();
    }
}
