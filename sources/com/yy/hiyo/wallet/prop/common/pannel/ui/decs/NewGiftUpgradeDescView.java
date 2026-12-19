package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.content.Context;
import android.os.SystemClock;
import android.text.style.TextAppearanceSpan;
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
import com.yy.hiyo.wallet.databinding.j0;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class NewGiftUpgradeDescView extends YYConstraintLayout {

    @NotNull
    public static final b l = null;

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
    private final j0 j;

    @NotNull
    private final kotlin.j k;

    public static final class a implements com.yy.hiyo.wallet.base.weight.f.b {
        final /* synthetic */ NewGiftUpgradeDescView a;

        a(NewGiftUpgradeDescView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.weight.f.b
        public void c() {
            NewGiftUpgradeDescView.v3(this.a).a();
        }

        @Override // com.yy.hiyo.wallet.base.weight.f.b
        public void d() {
            NewGiftUpgradeDescView.v3(this.a).a();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new b(null);
    }

    public NewGiftUpgradeDescView(@NotNull final Context r4, @Nullable com.yy.hiyo.wallet.prop.common.pannel.x r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        this.d = r5;
        this.g = "";
        this.i = kotlin.k.b(new NewGiftUpgradeDescView$kvoBinder$2(this));
        LayoutInflater r1 = LayoutInflater.from(r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        j0 r6 = j0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …deDecsV2Binding::inflate)");
        this.j = r6;
        this.k = kotlin.k.b(new NewGiftUpgradeDescView$timeRunnable$2(this));
        FontUtils.d(r6.i, FontUtils.b(FontUtils.FontType.ROBOTO_REGULAR));
        FontUtils.d(r6.h, FontUtils.b(FontUtils.FontType.HagoNumber));
        setOnClickListener(new y(r4, this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r4, e);
        LayoutInflater r2 = LayoutInflater.from(r4);
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");
        r6 = j0.c(r2, this, true);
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
        long r4 = r2.getCountDown();
        long r6 = SystemClock.elapsedRealtime();
        GiftProgressItemInfo r3 = this.h;
        Intrinsics.e(r3);
        if ((r4 - ((r6 - r3.getElapsedRealtime()) / ((long) 1000))) > 0) goto L16;
        GiftProgressItemInfo r5 = this.h;
        if (r5 == null) goto L14;
        r5.resetProgress();
    L14:
        this.j.h.setText(z3(0));
        YYTextView r7 = this.j.h;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.timeDownTv");
        com.yy.weight.extensions.k.E(r7);
        getTimeRunnable().stop();
        return;
    L16:
        getTimeRunnable().start();
        return;
    L6:
        r1 = 0;
    L18:
        getTimeRunnable().stop();
        this.j.h.setText(z3(0));
        YYTextView r8 = this.j.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.timeDownTv");
        com.yy.weight.extensions.k.E(r8);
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

    public static /* synthetic */ void r3(Context r0, NewGiftUpgradeDescView r1, View r2) {
        s3(r0, r1, r2);
    }

    private static final void s3(Context r6, NewGiftUpgradeDescView r7, View r8) {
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

    public static final /* synthetic */ String t3(NewGiftUpgradeDescView r0, long r1) {
        return r0.z3(r1);
    }

    public static final /* synthetic */ j0 u3(NewGiftUpgradeDescView r0) {
        return r0.j;
    }

    @KvoMethodAnnotation(name = "kvo_gift_count_down", sourceClass = GiftProgressItemInfo.class, thread = 1)
    private final void updateGiftList(com.yy.base.event.kvo.b r3) {
        com.yy.base.logger.m.l("NewGiftUpgradeDescView", "updateGiftList", new Object[0]);
        H3();
    }

    @KvoMethodAnnotation(name = "kvo_gift_progress", sourceClass = GiftProgressItemInfo.class, thread = 1)
    private final void updateProgress(com.yy.base.event.kvo.b r8) {
        if (this.h == null) goto L5;
        StringBuilder r9 = new StringBuilder();
        r9.append("updateProgress progress=");
        GiftProgressItemInfo r1 = this.h;
        Intrinsics.e(r1);
        r9.append(r1.getProgress());
        com.yy.base.logger.m.l("NewGiftUpgradeDescView", r9.toString(), new Object[0]);
        GiftProgressItemInfo r10 = this.h;
        Intrinsics.e(r10);
        int r11 = r10.getProgress();
        GiftProgressItemInfo r2 = this.h;
        Intrinsics.e(r2);
        int r3 = (int) r2.getGiftItemInfo().getAmbienceInfo().a();
    L6:
        String r4 = String.valueOf(r11);
        IChainSpan r5 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r4 + '/' + r3);
        TextAppearanceSpan r6 = com.yy.weight.span.f.d().c(x0.b(R.color.color_ffef16)).b();
        Intrinsics.checkNotNullExpressionValue(r6, "of().color(ResourceUtils…or.color_ffef16)).build()");
        this.j.g.setText(r5.i(r6, 0, r4.length()).l());
        if (r3 <= 0) goto L9;
        this.j.f.setProgress((r11 * 100) / r3);
        return;
    L9:
        this.j.f.setProgress(0);
        return;
    L5:
        r11 = 0;
        r3 = 0;
        goto L6
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h v3(NewGiftUpgradeDescView r0) {
        return r0.getDialogManager();
    }

    public static final /* synthetic */ GiftProgressItemInfo w3(NewGiftUpgradeDescView r0) {
        return r0.h;
    }

    public static final /* synthetic */ void y3(NewGiftUpgradeDescView r0) {
        r0.H3();
    }

    private final String z3(long r2) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r2);
        r0.append('s');
        return r0.toString();
    }

    public final void D3(@Nullable GiftProgressItemInfo r12) {
        this.h = r12;
        if (r12 != null) goto L6;
        B3();
        return;
    L6:
        C3(r12.getGiftItemInfo().getPropsId());
        this.j.i.setSelected(true);
        this.j.i.setText(x0.l(R.string.gift_decs_upgrade_text, new Object[]{Long.valueOf(r12.getGiftItemInfo().getAmbienceInfo().a())}));
        com.yy.hiyo.wallet.prop.common.pannel.x r5 = this.d;
        if (r5 == null) goto L9;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.c(r5, r12.getGiftItemInfo(), "", 0, 4, null);
    L9:
        float r2 = 55;
        com.yy.base.imageloader.g.C(this.j.d, r12.getGiftItemInfo().getStaticIcon(), w0.d(r2), w0.d(r2));
        getKvoBinder().a();
        getKvoBinder().d(r12);
        com.yy.base.logger.m.l("NewGiftUpgradeDescView", "showDecs", new Object[0]);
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

    @Override // android.view.View
    protected void onVisibilityChanged(@NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "changedView");
        super.onVisibilityChanged(r2, r3);
        if (r3 == 0) goto L6;
        getTimeRunnable().stop();
        return;
    }
}
