package com.yy.hiyo.channel.creator.page;

import android.view.View;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
final class ShowCreatePage$checkShowFansClubView$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ ShowCreatePage this$0;

    ShowCreatePage$checkShowFansClubView$1(ShowCreatePage r1) {
        this.this$0 = r1;
        super(1);
    }

    public static /* synthetic */ void a(ShowCreatePage r0) {
        invoke$lambda$1(r0);
    }

    public static /* synthetic */ void b(ShowCreatePage r0, View r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(ShowCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ShowCreatePage.Ke(r0);
    }

    private static final void invoke$lambda$1(ShowCreatePage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ShowCreatePage.Te(r1, ShowCreatePage.De(r1));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r5) {
        if (r5 == false) goto L6;
        com.yy.weight.extensions.k.Y(ShowCreatePage.De(this.this$0));
        com.yy.weight.extensions.k.Y(ShowCreatePage.Be(this.this$0));
        YYTextView r6 = ShowCreatePage.De(this.this$0);
        final ShowCreatePage r0 = this.this$0;
        r6.setOnClickListener(new x0(r0));
        if (ShowCreatePage.Fe(this.this$0).getBoolean("create_fans_club_guide", false) == true) goto L8;
        YYTextView r7 = ShowCreatePage.De(this.this$0);
        final ShowCreatePage r1 = this.this$0;
        r7.postDelayed(new y0(r1), 500);
        return;
    L8:
        return;
    L6:
        com.yy.weight.extensions.k.E(ShowCreatePage.De(this.this$0));
        com.yy.weight.extensions.k.E(ShowCreatePage.Be(this.this$0));
    }
}
