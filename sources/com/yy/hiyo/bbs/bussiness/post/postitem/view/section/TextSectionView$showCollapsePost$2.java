package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import com.yy.hiyo.bbs.widget.PostTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class TextSectionView$showCollapsePost$2 extends Lambda implements Function1<Spannable, Unit> {
    final /* synthetic */ int $limit;
    final /* synthetic */ String $postContent;
    final /* synthetic */ int $spreadPostLimit;
    final /* synthetic */ boolean $textClickable;
    final /* synthetic */ TextSectionView this$0;

    TextSectionView$showCollapsePost$2(TextSectionView r1, boolean r2, String r3, int r4, int r5) {
        this.this$0 = r1;
        this.$textClickable = r2;
        this.$postContent = r3;
        this.$limit = r4;
        this.$spreadPostLimit = r5;
        super(1);
    }

    public static /* synthetic */ void a(TextSectionView r0) {
        invoke$lambda$3$lambda$2$lambda$1(r0);
    }

    public static /* synthetic */ void b(TextSectionView r0, Spannable r1, boolean r2, String r3, int r4, int r5) {
        invoke$lambda$3(r0, r1, r2, r3, r4, r5);
    }

    private static final void invoke$lambda$3(final TextSectionView r8, Spannable r9, final boolean r10, final String r11, final int r12, final int r13) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$result");
        Intrinsics.checkNotNullParameter(r11, "$postContent");
        PostTextView r0 = r8.getBinding().b;
        if (r0 == null) goto L8;
        r0.setMovementMethod(LinkMovementMethod.getInstance());
        r0.setText(r9);
        if (r10 == false) goto L8;
        TextSectionView.K(r8, r0, new TextSectionView$showCollapsePost$2$1$1$1(r8, r11, r10, r12, r13));
    L8:
        if (r8.getMDoubleClickToGiveLikeView() == null) goto L11;
        r8.post(new v(r8));
        return;
    }

    private static final void invoke$lambda$3$lambda$2$lambda$1(TextSectionView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PostTextView r0 = r1.getBinding().b;
        if (r0 == null) goto L5;
        int r2 = r0.getHeight();
    L6:
        TextSectionView.H(r1, r2);
        if (TextSectionView.A(r1) != 0) goto L9;
        return;
    L9:
        if (TextSectionView.C(r1) == 0) goto L13;
        TextSectionView.A(r1);
        TextSectionView.C(r1);
        return;
    L13:
        return;
    L5:
        r2 = 0;
        goto L6
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Spannable r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull final Spannable r9) {
        Intrinsics.checkNotNullParameter(r9, "result");
        final TextSectionView r2 = this.this$0;
        final boolean r4 = this.$textClickable;
        final String r5 = this.$postContent;
        final int r6 = this.$limit;
        final int r7 = this.$spreadPostLimit;
        com.yy.base.taskexecutor.u.W(new u(r2, r9, r4, r5, r6, r7));
    }
}
