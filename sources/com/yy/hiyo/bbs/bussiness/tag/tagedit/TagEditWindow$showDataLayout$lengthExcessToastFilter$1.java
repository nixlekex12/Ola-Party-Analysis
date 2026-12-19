package com.yy.hiyo.bbs.bussiness.tag.tagedit;

import android.text.InputFilter;
import android.text.Spanned;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class TagEditWindow$showDataLayout$lengthExcessToastFilter$1 extends Lambda implements Function1<Integer, InputFilter> {
    final /* synthetic */ TagEditWindow this$0;

    TagEditWindow$showDataLayout$lengthExcessToastFilter$1(TagEditWindow r1) {
        this.this$0 = r1;
        super(1);
    }

    public static /* synthetic */ CharSequence a(InputFilter.LengthFilter r0, TagEditWindow r1, CharSequence r2, int r3, int r4, Spanned r5, int r6, int r7) {
        return invoke$lambda$1(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    private static final CharSequence invoke$lambda$1(InputFilter.LengthFilter r7, TagEditWindow r8, CharSequence r9, int r10, int r11, Spanned r12, int r13, int r14) {
        Intrinsics.checkNotNullParameter(r7, "$delegate");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        CharSequence r15 = r7.filter(r9, r10, r11, r12, r13, r14);
        if (Intrinsics.c(r15, "") == false) goto L5;
        ToastUtils.q(TagEditWindow.Nc(r8).getContext(), TagEditWindow.Nc(r8).getContext().getString(R.string.tip_text_exceeded), 0);
    L5:
        return r15;
    }

    @NotNull
    public final InputFilter invoke(int r3) {
        final InputFilter.LengthFilter r0 = new InputFilter.LengthFilter(r3);
        final TagEditWindow r4 = this.this$0;
        return new m(r0, r4);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ InputFilter invoke(Integer r1) {
        return invoke(r1.intValue());
    }
}
