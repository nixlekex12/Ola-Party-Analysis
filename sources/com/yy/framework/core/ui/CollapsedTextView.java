package com.yy.framework.core.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class CollapsedTextView extends YYTextView implements View.OnClickListener {
    private int a;
    private String b;
    private String c;
    private Drawable d;
    private Drawable f;
    private CharSequence g;
    private int h;
    private boolean i;
    private int j;
    private int k;
    private boolean l;
    private boolean m;
    private c n;
    private View.OnClickListener o;
    private boolean p;
    private String q;

    @Retention(RetentionPolicy.SOURCE)
    public @interface TipsGravityMode {
    }

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ TextView.BufferType a;
        final /* synthetic */ CharSequence b;
        final /* synthetic */ CollapsedTextView c;

        a(CollapsedTextView r1, TextView.BufferType r2, CharSequence r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            CollapsedTextView r0 = this.c;
            CollapsedTextView.j(r0, (r0.getWidth() - this.c.getPaddingLeft()) - this.c.getPaddingRight());
            CollapsedTextView.k(this.c, this.a, this.b);
        }
    }

    public static class b {
        private static boolean a(char r3) {
            if (r3 != ' ') goto L5;
        L27:
            return true;
        L5:
            if (r3 == 133) goto L27;
            if (r3 == 5760) goto L27;
            if (r3 != 8199) goto L11;
            return false;
        L11:
            if (r3 == 8287) goto L27;
            if (r3 == 12288) goto L27;
            if (r3 == 8232) goto L27;
            if (r3 == 8233) goto L27;
            switch(r3) {
                case 9: goto L27;
                case 10: goto L27;
                case 11: goto L27;
                case 12: goto L27;
                case 13: goto L27;
                default: goto L20;
            };
        L20:
            if (r3 >= 8192) goto L22;
        L24:
            return false;
        L22:
            if (r3 > 8202) goto L24;
            return true;
        }

        public static CharSequence b(CharSequence r2) {
            int r0 = r2.length() - 1;
        L3:
            if (r0 <= 0) goto L9;
            if (a(r2.charAt(r0)) == false) goto L9;
            r0 = r0 - 1;
        L9:
            return r2.subSequence(0, r0 + 1);
        }
    }

    private class c extends ClickableSpan {
        final /* synthetic */ CollapsedTextView a;

        private c(CollapsedTextView r1) {
            this.a = r1;
        }

        /* synthetic */ c(CollapsedTextView r1, n r2) {
            this(r1);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View r2) {
            if (CollapsedTextView.e(this.a) == false) goto L6;
            CollapsedTextView.i(this.a, false);
            CollapsedTextView r3 = this.a;
            CollapsedTextView.h(r3, !CollapsedTextView.b(r3));
            CollapsedTextView r4 = this.a;
            r4.setText(CollapsedTextView.d(r4));
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint r2) {
            if (CollapsedTextView.f(this.a) != 0) goto L5;
            int r0 = r2.linkColor;
        L6:
            r2.setColor(r0);
            r2.setUnderlineText(CollapsedTextView.g(this.a));
            return;
        L5:
            r0 = CollapsedTextView.f(this.a);
            goto L6
        }
    }

    public CollapsedTextView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public CollapsedTextView(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.n = new c(this, null);
        this.p = true;
        n(r2, r3);
        setMovementMethod(LinkMovementMethod.getInstance());
    }

    static /* bridge */ /* synthetic */ boolean b(CollapsedTextView r0) {
        return r0.i;
    }

    static /* bridge */ /* synthetic */ CharSequence d(CollapsedTextView r0) {
        return r0.g;
    }

    static /* bridge */ /* synthetic */ boolean e(CollapsedTextView r0) {
        return r0.m;
    }

    static /* bridge */ /* synthetic */ int f(CollapsedTextView r0) {
        return r0.k;
    }

    static /* bridge */ /* synthetic */ boolean g(CollapsedTextView r0) {
        return r0.l;
    }

    static /* bridge */ /* synthetic */ void h(CollapsedTextView r0, boolean r1) {
        r0.i = r1;
    }

    static /* bridge */ /* synthetic */ void i(CollapsedTextView r0, boolean r1) {
        r0.p = r1;
    }

    static /* bridge */ /* synthetic */ void j(CollapsedTextView r0, int r1) {
        r0.h = r1;
    }

    static /* bridge */ /* synthetic */ void k(CollapsedTextView r0, TextView.BufferType r1, CharSequence r2) {
        r0.l(r1, r2);
    }

    private void l(TextView.BufferType r9, CharSequence r10) {
        this.g = b.b(r10);
        Layout r11 = getLayout();
        if (r11 != null) goto L5;
    L6:
        super.setText(this.g, r9);
        r11 = getLayout();
    L7:
        if (r11 != null) goto L9;
        return;
    L9:
        TextPaint r0 = getPaint();
        int r1 = r11.getLineCount();
        int r2 = this.a;
        if (r1 > r2) goto L13;
        CharSequence r12 = this.g;
    L12:
        super.setText(r12, r9);
        return;
    L13:
        int r3 = r11.getLineStart(r2 - 1);
        int r7 = r11.getLineVisibleEnd(this.a - 1);
        String r4 = " ";
        if (this.j != 0) goto L16;
        StringBuilder r5 = new StringBuilder();
        r5.append(this.q);
        r5.append(" ");
        r4 = this.b;
    L17:
        r5.append(r4);
        float r6 = (int) r0.measureText(r5.toString());
        if ((r11.getLineWidth(this.a - 1) + r6) <= this.h) goto L20;
        r7 = r7 - r0.breakText(this.g, r3, r7, false, r6, null);
    L20:
        SpannableStringBuilder r13 = new SpannableStringBuilder();
        r13.append(this.g.subSequence(0, r7));
        r13.append(this.q);
        setSpan(r13);
        r12 = r13;
        goto L12
    L16:
        r5 = new StringBuilder();
        r5.append(this.q);
        goto L17
    L5:
        if (r11.getText().equals(this.g) == true) goto L7;
        goto L6
    }

    private void m(TextView.BufferType r3) {
        SpannableStringBuilder r0 = new SpannableStringBuilder(this.g);
        setSpan(r0);
        super.setText(r0, r3);
    }

    private void n(Context r3, AttributeSet r4) {
        if (r4 == null) goto L5;
        TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{R.attr.collapsedDrawable, R.attr.collapsedLines, R.attr.collapsedText, R.attr.ellipseText, R.attr.expandedDrawable, R.attr.expandedText, R.attr.tipsClickable, R.attr.tipsColor, R.attr.tipsGravity, R.attr.tipsUnderline});
        this.a = r5.getInt(1, 4);
        setExpandedText(r5.getString(5));
        setCollapsedText(r5.getString(2));
        setExpandedDrawable(r5.getDrawable(4));
        setEllipseText(r5.getString(3));
        setCollapsedDrawable(r5.getDrawable(0));
        this.j = r5.getInt(8, 0);
        this.k = r5.getColor(7, 0);
        this.l = r5.getBoolean(9, false);
        this.m = r5.getBoolean(6, true);
        r5.recycle();
        return;
    }

    private void setSpan(SpannableStringBuilder r8) {
        if (this.j != 0) goto L5;
        r8.append(" ");
    L7:
        if (this.i == false) goto L9;
        r8.append(this.c);
        Drawable r0 = this.f;
        String r2 = this.c;
    L10:
        int r3 = r2.length();
        r8.setSpan(this.n, r8.length() - r3, r8.length(), 17);
        if (r0 == null) goto L14;
        r8.setSpan(new ImageSpan(r0, 1), r8.length() - r3, r8.length(), 17);
        r8.append(" ");
        return;
    L14:
        return;
    L9:
        r8.append(this.b);
        r0 = this.d;
        r2 = this.b;
        goto L10
    L5:
        r8.append("\n");
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (this.p == true) goto L5;
        this.p = true;
        return;
    L5:
        View.OnClickListener r0 = this.o;
        if (r0 == null) goto L10;
        r0.onClick(r2);
        return;
    }

    public void setCollapsedDrawable(Drawable r4) {
        if (r4 == null) goto L5;
        this.f = r4;
        r4.setBounds(0, 0, r4.getIntrinsicWidth(), this.f.getIntrinsicHeight());
        return;
    }

    public void setCollapsedDrawableRes(@DrawableRes int r2) {
        setCollapsedDrawable(ContextCompat.getDrawable(getContext(), r2));
    }

    public void setCollapsedLines(@IntRange int r1) {
        this.a = r1;
    }

    public void setCollapsedText(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        r2 = "";
    L5:
        this.c = r2;
    }

    public void setEllipseText(String r1) {
        if (r1 != null) goto L4;
        r1 = "...";
    L4:
        this.q = r1;
    }

    public void setExpandedDrawable(Drawable r4) {
        if (r4 == null) goto L5;
        this.d = r4;
        r4.setBounds(0, 0, r4.getIntrinsicWidth(), this.d.getIntrinsicHeight());
        return;
    }

    public void setExpandedDrawableRes(@DrawableRes int r2) {
        setExpandedDrawable(ContextCompat.getDrawable(getContext(), r2));
    }

    public void setExpandedText(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        r2 = "";
    L5:
        this.b = r2;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener r1) {
        this.o = r1;
        super.setOnClickListener(this);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence r3, TextView.BufferType r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L14:
        super.setText(r3, r4);
        return;
    L5:
        if (this.a == 0) goto L14;
        if (this.i == false) goto L11;
        this.g = b.b(r3);
        m(r4);
        return;
    L11:
        if (this.h != 0) goto L13;
        getViewTreeObserver().addOnGlobalLayoutListener(new a(this, r4, r3));
        return;
    L13:
        l(r4, r3);
    }

    public void setTipsClickable(boolean r1) {
        this.m = r1;
    }

    public void setTipsColor(@ColorInt int r1) {
        this.k = r1;
    }

    public void setTipsGravity(int r1) {
        this.j = r1;
    }

    public void setTipsUnderline(boolean r1) {
        this.l = r1;
    }
}
