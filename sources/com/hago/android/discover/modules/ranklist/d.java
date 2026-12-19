package com.hago.android.discover.modules.ranklist;

import android.app.Dialog;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import net.ihago.recommend.api.discovery.RankUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final RankUser a;

    public d(@NotNull RankUser r2) {
        Intrinsics.checkNotNullParameter(r2, "rank");
        this.a = r2;
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(Dialog r0, View r1) {
        e(r0, r1);
    }

    private final SpannableStringBuilder c() {
        Long r0 = this.a.total_users;
        if (r0 != null) goto L6;
    L13:
        StringBuilder r1 = new StringBuilder();
        long r4 = this.a.total_users.longValue();
        Integer r6 = this.a.rank;
        Intrinsics.checkNotNullExpressionValue(r6, "rank.rank");
        r1.append((int) ((((long) 100) * (r4 - r6.longValue())) / this.a.total_users.longValue()));
        r1.append('%');
        String r2 = r1.toString();
    L14:
        String r8 = x0.l(R.string.discover_rank_dialog_ahead_of, new Object[]{r2});
        IChainSpan r3 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r8);
        TextAppearanceSpan r9 = com.yy.weight.span.f.d().e(12).c(-29660).b();
        Intrinsics.checkNotNullExpressionValue(r9, "of().size(12).color(0xffFF8C24.toInt()).build()");
        Intrinsics.checkNotNullExpressionValue(r8, "text");
        String r5 = r2;
        return r3.i(r9, h.h0(r8, r5, 0, false, 6, null), h.h0(r8, r5, 0, false, 6, null) + r2.length()).l();
    L6:
        if (r0.longValue() != 1) goto L13;
        Integer r7 = this.a.rank;
        if (r7 == null) goto L13;
        if (r7.intValue() != 1) goto L13;
        r2 = "100%";
        goto L14
    }

    private static final void d(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    private static final void e(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void f() {
        new com.yy.framework.core.ui.dialog.frame.h(com.hago.android.discover.b.a().d().getActivity()).x(this);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ int getId() {
        return com.yy.framework.core.ui.dialog.frame.e.b(this);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r7) {
        Intrinsics.checkNotNullParameter(r7, "dialog");
        m.l("RankListDialog", "init: rank: " + e.b(this.a), new Object[0]);
        com.hago.android.discover.databinding.c r0 = com.hago.android.discover.databinding.c.c(r7.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(dialog.layoutInflater)");
        r7.setContentView(r0.b());
        String r2 = this.a.high_icon;
        Intrinsics.checkNotNullExpressionValue(r2, "rank.high_icon");
        if (r2.length() <= 0) goto L5;
        boolean r3 = true;
    L7:
        if (r3 == false) goto L9;
        RecycleImageView r4 = r0.i;
        Intrinsics.checkNotNullExpressionValue(r4, "bind.topCenterIcon");
        k.q(r4, this.a.high_icon, 150, 150);
    L10:
        r0.f.setText(x0.l(R.string.discover_rank_dialog_title, new Object[]{this.a.rank}));
        r0.c.setText(c());
        r0.g.setOnClickListener(new b(r7));
        r0.h.setOnClickListener(new c(r7));
        return;
    L9:
        RecycleImageView r5 = r0.i;
        Intrinsics.checkNotNullExpressionValue(r5, "bind.topCenterIcon");
        k.J(r5);
        goto L10
    L5:
        r3 = false;
        goto L7
    }
}
