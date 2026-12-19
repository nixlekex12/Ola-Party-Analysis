package com.yy.hiyo.pk.video.business.level;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.dialog.frame.b;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.hiyo.pk.video.business.e;
import com.yy.hiyo.pk.video.business.level.view.PkSeasonGradientTextView;
import com.yy.hiyo.pk.video.data.entity.d;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.pksys.StageLv;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkLevelSeasonSettlementDialog extends b<com.yy.hiyo.pk.databinding.a> {

    @Nullable
    private d n;

    @Nullable
    private View.OnClickListener o;

    public static final class a extends b.a<PkLevelSeasonSettlementDialog, com.yy.hiyo.pk.databinding.a> {

        @NotNull
        private final Context l;

        @Nullable
        private d m;

        @Nullable
        private View.OnClickListener n;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ PkLevelSeasonSettlementDialog a() {
            return l();
        }

        @NotNull
        public PkLevelSeasonSettlementDialog l() {
            PkLevelSeasonSettlementDialog r0 = new PkLevelSeasonSettlementDialog();
            f(CommonExtensionsKt.d(280).intValue());
            j(R.style.normal_yydialog);
            d(17);
            com.yy.hiyo.pk.databinding.a r1 = com.yy.hiyo.pk.databinding.a.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(LayoutInflater.from(context), null, false)");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull PkLevelSeasonSettlementDialog r2, @NotNull com.yy.hiyo.pk.databinding.a r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            PkLevelSeasonSettlementDialog.x(r2, this.n);
            d r4 = this.m;
            if (r4 == null) goto L6;
            PkLevelSeasonSettlementDialog.y(r2, r4);
            return;
        }

        @NotNull
        public final a n(@NotNull View.OnClickListener r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.n = r2;
            return this;
        }

        @NotNull
        public final a o(@NotNull d r2) {
            Intrinsics.checkNotNullParameter(r2, "levelInfo");
            this.m = r2;
            return this;
        }
    }

    public PkLevelSeasonSettlementDialog() {
        super(g.d2);
    }

    private final void A(d r1) {
        this.n = r1;
        B();
    }

    @SuppressLint({"SetTextI18n"})
    private final void B() {
        d r0 = this.n;
        if (r0 == null) goto L19;
        com.yy.hiyo.pk.databinding.a r1 = h();
        if (r1 == null) goto L23;
        PkSeasonGradientTextView r2 = r1.n;
        StringBuilder r3 = new StringBuilder();
        r3.append('S');
        r3.append(r0.i());
        r2.setText(r3.toString());
        StageLv r4 = r0.b();
        if (r4 == null) goto L9;
        RecycleImageView r5 = r1.f;
        Intrinsics.checkNotNullExpressionValue(r5, "pkLevelUpgradeIconIv");
        k.q(r5, r4.icon, 130, 130);
        r1.g.setText(e.a.d(r4));
    L9:
        long r6 = 1000;
        String r7 = s1.o(r0.j() * r6, "%04d-%02d-%02d");
        String r8 = s1.o(r0.h() * r6, "%04d-%02d-%02d");
        r1.l.setText(r7 + " - " + r8);
        r1.h.removeAllViews();
        int r9 = 0;
        int r10 = r0.c();
    L10:
        if (r9 >= r10) goto L24;
        RecycleImageView r11 = new RecycleImageView(r1.b().getContext());
        float r12 = 12;
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(w0.d(r12), w0.d(r12));
        float r14 = 2;
        r13.setMarginStart(w0.d(r14));
        r13.setMarginEnd(w0.d(r14));
        StageLv r15 = r0.b();
        if (r15 == null) goto L18;
        long r16 = r9 + 1;
        Long r17 = r15.star;
        Intrinsics.checkNotNullExpressionValue(r17, "curStageLv.star");
        if (r16 > r17.longValue()) goto L16;
        int r18 = R.drawable.icon_pk_level_stage_lv_star;
    L17:
        com.yy.base.imageloader.g.P(r11, r18);
        goto L18
    L16:
        r18 = R.drawable.icon_pk_level_stage_lv_star_gray;
    L18:
        r1.h.addView(r11, r13);
        r9 = r9 + 1;
        goto L10
    L24:
        return;
    L23:
        return;
    }

    public static final /* synthetic */ View.OnClickListener w(PkLevelSeasonSettlementDialog r0) {
        return r0.o;
    }

    public static final /* synthetic */ void x(PkLevelSeasonSettlementDialog r0, View.OnClickListener r1) {
        r0.z(r1);
    }

    public static final /* synthetic */ void y(PkLevelSeasonSettlementDialog r0, d r1) {
        r0.A(r1);
    }

    private final void z(View.OnClickListener r1) {
        this.o = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r19) {
        super.init(r19);
        com.yy.hiyo.pk.databinding.a r1 = h();
        if (r1 == null) goto L5;
        RecycleImageView r2 = r1.b;
        Intrinsics.checkNotNullExpressionValue(r2, "pkLevelUpgradeBgIv");
        k.q(r2, com.yy.hiyo.pk.a.e.f(), 280, 395);
        k.k(r1.i, 0, new PkLevelSeasonSettlementDialog$init$1$1(this), 1, null);
        k.k(r1.d, 0, new PkLevelSeasonSettlementDialog$init$1$2(this), 1, null);
    L5:
        B();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
