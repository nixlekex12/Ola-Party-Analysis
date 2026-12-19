package com.yy.weight.advance;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import java.lang.CharSequence;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class SimpleMarqueeView<DATA extends CharSequence> extends MarqueeView<YYTextView, DATA> {

    @Nullable
    private ColorStateList h;
    private float i;
    private int j;
    private boolean k;

    @Nullable
    private TextUtils.TruncateAt l;

    @JvmOverloads
    public SimpleMarqueeView(@NotNull Context r7, @Nullable AttributeSet r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, r8);
        this.i = 15.0f;
        int r3 = -1;
        if (r8 == null) goto L9;
        TypedArray r9 = r7.obtainStyledAttributes(r8, new int[]{R.attr.smvTextColor, R.attr.smvTextEllipsize, R.attr.smvTextGravity, R.attr.smvTextSingleLine, R.attr.smvTextSize}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(r9, "context.obtainStyledAttr….SimpleMarqueeView, 0, 0)");
        this.h = r9.getColorStateList(0);
        if (r9.hasValue(4) == false) goto L7;
        float r10 = r9.getDimension(4, this.i);
        this.i = r10;
        this.i = w0.l(r10);
    L7:
        this.j = r9.getInt(2, this.j);
        this.k = r9.getBoolean(3, this.k);
        r3 = r9.getInt(1, -1);
        r9.recycle();
    L9:
        if (this.k == false) goto L12;
        if (r3 >= 0) goto L12;
        r3 = 3;
    L12:
        if (r3 == 1) goto L18;
        if (r3 == 2) goto L17;
        if (r3 != 3) goto L21;
        TextUtils.TruncateAt r11 = TextUtils.TruncateAt.END;
    L19:
        this.l = r11;
        return;
    L21:
        return;
    L17:
        r11 = TextUtils.TruncateAt.MIDDLE;
        goto L19
    L18:
        r11 = TextUtils.TruncateAt.START;
        goto L19
    }

    @Override // com.yy.weight.advance.MarqueeView
    protected void c() {
        super.c();
        b<YYTextView, DATA> r0 = getMarqueeFactory();
        if (r0 == null) goto L13;
        Collection r1 = r0.f();
        if (r1 == null) goto L17;
        Iterator r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L18;
        YYTextView r3 = (YYTextView) r2.next();
        r3.setIncludeFontPadding(false);
        r3.setTextSize(this.i);
        r3.setGravity(this.j);
        ColorStateList r4 = this.h;
        if (r4 == null) goto L12;
        r3.setTextColor(r4);
    L12:
        r3.setSingleLine(this.k);
        r3.setEllipsize(this.l);
        goto L8
    L18:
        return;
    L17:
        return;
    }

    public final void setTextColor(@ColorInt int r2) {
        ColorStateList r3 = ColorStateList.valueOf(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "valueOf(color)");
        setTextColor(r3);
    }

    public final void setTextColor(@NotNull ColorStateList r3) {
        Intrinsics.checkNotNullParameter(r3, "colorStateList");
        this.h = r3;
        b<YYTextView, DATA> r4 = getMarqueeFactory();
        if (r4 == null) goto L10;
        Collection r5 = r4.f();
        if (r5 == null) goto L12;
        Iterator r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L13;
        ((YYTextView) r6.next()).setTextColor(this.h);
        goto L8
    L13:
        return;
    L12:
        return;
    }

    public final void setTextEllipsize(@NotNull TextUtils.TruncateAt r3) {
        Intrinsics.checkNotNullParameter(r3, "where");
        if (r3 == TextUtils.TruncateAt.MARQUEE) goto L14;
        this.l = r3;
        b<YYTextView, DATA> r0 = getMarqueeFactory();
        if (r0 == null) goto L12;
        Collection r1 = r0.f();
        if (r1 == null) goto L16;
        Iterator r2 = r1.iterator();
    L10:
        if (r2.hasNext() == false) goto L17;
        ((YYTextView) r2.next()).setEllipsize(r3);
        goto L10
    L17:
        return;
    L16:
        return;
    L12:
        return;
    L14:
        throw new UnsupportedOperationException("The type MARQUEE is not supported!");
    }

    public final void setTextGravity(int r3) {
        this.j = r3;
        b<YYTextView, DATA> r4 = getMarqueeFactory();
        if (r4 == null) goto L10;
        Collection r5 = r4.f();
        if (r5 == null) goto L12;
        Iterator r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L13;
        ((YYTextView) r6.next()).setGravity(this.j);
        goto L8
    L13:
        return;
    L12:
        return;
    }

    public final void setTextSingleLine(boolean r3) {
        this.k = r3;
        b<YYTextView, DATA> r4 = getMarqueeFactory();
        if (r4 == null) goto L10;
        Collection r5 = r4.f();
        if (r5 == null) goto L12;
        Iterator r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L13;
        ((YYTextView) r6.next()).setSingleLine(this.k);
        goto L8
    L13:
        return;
    L12:
        return;
    }

    public final void setTextSize(float r3) {
        this.i = r3;
        b<YYTextView, DATA> r0 = getMarqueeFactory();
        if (r0 == null) goto L10;
        Collection r1 = r0.f();
        if (r1 == null) goto L12;
        Iterator r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L13;
        ((YYTextView) r2.next()).setTextSize(r3);
        goto L8
    L13:
        return;
    L12:
        return;
    }
}
