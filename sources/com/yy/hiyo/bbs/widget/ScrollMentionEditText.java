package com.yy.hiyo.bbs.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.EditText;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ScrollMentionEditText extends MentionEditText {
    public ScrollMentionEditText(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
    }

    public ScrollMentionEditText(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
    }

    private final boolean G(EditText r5) {
        int r0 = r5.getScrollY();
        int r1 = r5.getLayout().getHeight() - ((r5.getHeight() - r5.getCompoundPaddingTop()) - r5.getCompoundPaddingBottom());
        if (r1 != 0) goto L5;
    L4:
        return false;
    L5:
        if (r0 <= 0) goto L7;
        return true;
    L7:
        if (r0 >= (r1 - 1)) goto L4;
        return true;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent r3) {
        if (G(this) == false) goto L6;
        getParent().requestDisallowInterceptTouchEvent(true);
    L6:
        return super.dispatchTouchEvent(r3);
    }
}
