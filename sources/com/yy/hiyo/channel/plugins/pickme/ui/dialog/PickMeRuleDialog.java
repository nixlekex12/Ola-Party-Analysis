package com.yy.hiyo.channel.plugins.pickme.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.b;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.hiyo.channel.plugins.pickme.databinding.c;
import com.yy.hiyo.channel.plugins.pickme.databinding.e;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.makefriend.CPDiamond;
import net.ihago.room.srv.makefriend.CPShowConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PickMeRuleDialog extends b<c> {

    @Nullable
    private CPDiamond n;

    @Nullable
    private List<CPShowConfig> o;

    public static final class a extends b.a<PickMeRuleDialog, c> {

        @NotNull
        private final Context l;

        @Nullable
        private CPDiamond m;

        @Nullable
        private List<CPShowConfig> n;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ PickMeRuleDialog a() {
            return l();
        }

        @NotNull
        public PickMeRuleDialog l() {
            PickMeRuleDialog r0 = new PickMeRuleDialog();
            f(CommonExtensionsKt.d(310).intValue());
            j(R.style.normal_yydialog);
            d(17);
            c r1 = c.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(LayoutInflater.from(context), null, false)");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull PickMeRuleDialog r2, @NotNull c r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            PickMeRuleDialog.w(r2, this.m);
            PickMeRuleDialog.x(r2, this.n);
        }

        @NotNull
        public final a n(@Nullable CPDiamond r1, @Nullable List<CPShowConfig> r2) {
            this.m = r1;
            this.n = r2;
            return this;
        }
    }

    public PickMeRuleDialog() {
        super(g.N);
    }

    private final void A(List<CPShowConfig> r1) {
        this.o = r1;
    }

    public static final /* synthetic */ void w(PickMeRuleDialog r0, CPDiamond r1) {
        r0.z(r1);
    }

    public static final /* synthetic */ void x(PickMeRuleDialog r0, List r1) {
        r0.A(r1);
    }

    private final void y() {
        c r1 = h();
        if (r1 == null) goto L15;
        List<CPShowConfig> r2 = this.o;
        if (r2 == null) goto L21;
        Iterator<T> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L22;
        CPShowConfig r4 = (CPShowConfig) r3.next();
        Context r5 = r1.b().getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "binding.root.context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L12
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L12
        e r7 = e.c(r6);     // Catch: Exception -> L12
    L14:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(binding.r…ntroItemBinding::inflate)");
        YYTextView r8 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.levelItemNumTv");
        k.H(r8);
        r7.f.setText(String.valueOf(r4.level_cp));
        RoundImageView r9 = r7.b;
        Intrinsics.checkNotNullExpressionValue(r9, "vb.levelItemEffectIv");
        k.q(r9, r4.preview_url, 270, 158);
        LinearLayout.LayoutParams r10 = new LinearLayout.LayoutParams(-1, -2);
        r10.topMargin = CommonExtensionsKt.d(10).intValue();
        r7.b().setLayoutParams(r10);
        r1.c.addView(r7.b());
    L12:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r11 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r7 = e.c(r11);
        goto L14
    L22:
        return;
    L21:
        return;
    }

    private final void z(CPDiamond r1) {
        this.n = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r8) {
        super.init(r8);
        if (this.n == null) goto L10;
        c r0 = h();
        if (r0 == null) goto L10;
        YYTextView r1 = r0.d;
        if (r1 == null) goto L10;
        k.Y(r1);
        CPDiamond r4 = this.n;
        Intrinsics.e(r4);
        CPDiamond r5 = this.n;
        Intrinsics.e(r5);
        r1.setText(x0.l(R.string.pickme_rule_content1_4, new Object[]{r4.cp_gift, r5.common_gift}));
    L10:
        if (r.f(this.o) == true) goto L12;
        y();
    L12:
        c r2 = h();
        if (r2 == null) goto L18;
        YYImageView r3 = r2.b;
        if (r3 == null) goto L19;
        k.k(r3, 0, new AnonymousClass2(r8), 1, null);
        return;
    L19:
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
