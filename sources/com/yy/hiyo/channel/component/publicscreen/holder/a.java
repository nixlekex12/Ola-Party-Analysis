package com.yy.hiyo.channel.component.publicscreen.holder;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements LeadingMarginSpan.LeadingMarginSpan2 {
    private final int a;
    private final int b;

    public a(int r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(@Nullable Canvas r1, @Nullable Paint r2, int r3, int r4, int r5, int r6, int r7, @Nullable CharSequence r8, int r9, int r10, boolean r11, @Nullable Layout r12) {
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean r1) {
        if (r1 == true) goto L6;
        return 0;
    L6:
        return this.b;
    }

    @Override // android.text.style.LeadingMarginSpan.LeadingMarginSpan2
    public int getLeadingMarginLineCount() {
        return this.a;
    }
}
