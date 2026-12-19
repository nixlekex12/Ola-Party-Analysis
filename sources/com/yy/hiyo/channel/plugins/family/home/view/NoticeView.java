package com.yy.hiyo.channel.plugins.family.home.view;

import android.content.Context;
import android.text.Layout;
import android.text.method.LinkMovementMethod;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class NoticeView extends YYLinearLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.databinding.i a;

    @JvmOverloads
    public NoticeView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.family.databinding.i r7 = com.yy.hiyo.channel.plugins.family.databinding.i.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…duleViewBinding::inflate)");
        this.a = r7;
        setOrientation(1);
        setPaddingRelative(CommonExtensionsKt.d(15).intValue(), 0, CommonExtensionsKt.d(15).intValue(), 0);
        setBackgroundColor(-1);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.family.databinding.i.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void r(NoticeView r0, String r1) {
        u(r0, r1);
    }

    private final void s(final TextView r7, final String r8) {
        Layout r1 = r7.getLayout();
        if (r1 != null) goto L5;
        return;
    L5:
        int r2 = r1.getEllipsisCount(r7.getLineCount() - 1);
        if (r2 > 0) goto L17;
        return;
    L17:
        String r3 = r8.substring(0, (((r1.getLineEnd(r7.getLineCount() - 1) - r2) + 1) - x0.k(R.string.family_party_activity_more).length()) - 3);     // Catch: Exception -> L10
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String…ing(startIndex, endIndex)");     // Catch: Exception -> L10
    L15:
        IChainSpan r0 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r3).append("...").e();
        String r4 = x0.k(R.string.family_party_activity_more);
        TextAppearanceSpan r5 = com.yy.weight.span.f.d().e(14).c(-16126).b();
        Intrinsics.checkNotNullExpressionValue(r5, "of()\n                   …                 .build()");
        r7.setText(r0.w(r4, new Object[]{r5}).s(new NoticeView$checkAppendMore$1(r7, r8)).g().l());
        r7.setMovementMethod(LinkMovementMethod.getInstance());
        return;
    L11:
        if (r8.length() <= 50) goto L13;
        int r6 = 15;
    L14:
        r3 = r8.substring(0, r6);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String…ing(startIndex, endIndex)");
        goto L15
    L13:
        r6 = (int) (r8.length() * 0.75f);
        goto L14
    }

    private static final void u(NoticeView r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$text");
        YYTextView r0 = r2.a.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvNotice");
        r2.s(r0, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setNotice(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, "text");
        this.a.b.setText(r4);
        View r0 = this.a.getRoot();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        int r2 = 0;
        if (r4.length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L9;
        r2 = 8;
    L9:
        r0.setVisibility(r2);
        this.a.b.post(new i(this, r4));
        return;
    L5:
        r1 = false;
        goto L6
    }
}
