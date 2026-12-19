package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class BreakHyphenationTextView extends YYTextView {

    @NotNull
    public static final a c = null;
    private int a;

    @Nullable
    private String b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    @JvmOverloads
    public BreakHyphenationTextView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public BreakHyphenationTextView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = -1;
    }

    public /* synthetic */ BreakHyphenationTextView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public final void b() {
        this.a = -1;
        this.b = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.widget.TextView, android.view.View
    protected void onDraw(@NotNull Canvas r6) {
        Intrinsics.checkNotNullParameter(r6, "canvas");
        super.onDraw(r6);
        String r7 = this.b;
        if (r7 != null) goto L5;
    L8:
        boolean r8 = true;
    L9:
        if (r8 == false) goto L11;
        this.b = getText().toString();
    L11:
        com.yy.base.logger.m.l("BreakHyphenationTextView", "The textDuplicate = " + this.b + ", the text = " + getText(), new Object[0]);
        if (this.a != (-1)) goto L29;
        String r9 = this.b;
        if (r9 != null) goto L16;
    L19:
        boolean r10 = true;
    L20:
        if (r10 == true) goto L30;
        int r11 = getLayout().getLineCount();
        com.yy.base.logger.m.l("BreakHyphenationTextView", "The lineCount is " + r11, new Object[0]);
        if (r11 <= 1) goto L31;
        this.a = getLayout().getLineEnd(0);
        com.yy.base.logger.m.l("BreakHyphenationTextView", "The breakIndex is " + this.a, new Object[0]);
        String r2 = this.b;
        Intrinsics.e(r2);
        StringBuilder r12 = new StringBuilder(r2);
        com.yy.base.logger.m.l("BreakHyphenationTextView", "sb[breakIndex] = " + r12.charAt(this.a), new Object[0]);
        com.yy.base.logger.m.l("BreakHyphenationTextView", "sb[breakIndex - 1] = " + r12.charAt(this.a - 1), new Object[0]);
        if (' ' != r12.charAt(this.a)) goto L26;
        return;
    L26:
        if (' ' == r12.charAt(this.a - 1)) goto L33;
        r12.insert(this.a - 1, "-\n");
        setText(r12.toString());
        invalidate();
        com.yy.base.logger.m.l("BreakHyphenationTextView", "The new text = " + getText(), new Object[0]);
        return;
    L33:
        return;
    L31:
        return;
    L30:
        return;
    L16:
        if (r9.length() == 0) goto L19;
        r10 = false;
        goto L20
    L29:
        return;
    L5:
        if (r7.length() == 0) goto L8;
        r8 = false;
        goto L9
    }
}
