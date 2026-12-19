package com.yy.weight.textview;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class EllipsizeTextView extends YYTextView {
    private CharSequence a;
    private CharSequence b;
    private int c;
    private int d;
    private boolean f;
    private boolean g;

    public static final class a<T extends Comparable<? super T>> {
        private final T a;
        private final T b;

        public a(T r1, T r2) {
            this.a = r1;
            this.b = r2;
            if (r1.compareTo(r2) > 0) goto L6;
            return;
        L6:
            throw new IllegalArgumentException("lower must be less than or equal to upper");
        }

        public boolean a(T r5) {
            if (r5.compareTo(this.a) < 0) goto L5;
            boolean r0 = true;
        L7:
            if (r5.compareTo(this.b) >= 0) goto L9;
            boolean r6 = true;
        L10:
            if (r0 == false) goto L13;
            if (r6 == false) goto L13;
            return true;
        L13:
            return false;
        L9:
            r6 = false;
            goto L10
        L5:
            r0 = false;
            goto L7
        }

        public T b() {
            return this.a;
        }
    }

    public EllipsizeTextView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public EllipsizeTextView(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.g = true;
        TypedArray r5 = r2.obtainStyledAttributes(r3, new int[]{R.attr.ellipsize_index, R.attr.ellipsize_text});
        this.c = r5.getInt(0, 0);
        CharSequence r6 = r5.getText(1);
        this.a = r6;
        if (r6 != null) goto L5;
        this.a = "...";
    L5:
        r5.recycle();
    }

    private void b(Layout r8) {
        CharSequence r0 = this.b;
        CharSequence r1 = r0.subSequence(r0.length() - this.c, r0.length());
        int r2 = (r8.getWidth() - getPaddingLeft()) - getPaddingRight();
        int r3 = Math.max(1, f(r8)) - 1;
        int r5 = (int) r8.getLineWidth(r3);
        int r9 = r8.getLineEnd(r3);
        int r4 = ((int) (Layout.getDesiredWidth(this.a, getPaint()) + Layout.getDesiredWidth(r1, getPaint()))) + 1;
        this.g = false;
        int r6 = r5 + r4;
        if (r6 <= r2) goto L5;
        r9 = r9 - g(r6 - r2, r0.subSequence(0, r9));
    L5:
        CharSequence r10 = r0.subSequence(0, r9);
        if (r10.length() > 0) goto L8;
    L10:
        setText(r10);
        append(this.a);
        append(r1);
        this.g = true;
        return;
    L8:
        if (r10.charAt(r10.length() - 1) != '\n') goto L10;
        r10 = r10.subSequence(0, r10.length() - 1);
        goto L10
    }

    private a<Integer> d(List<a<Integer>> r4, int r5) {
        if (r4 != null) goto L5;
    L13:
        return null;
    L5:
        if (r4.isEmpty() == true) goto L13;
        Iterator<a<Integer>> r6 = r4.iterator();
    L9:
        if (r6.hasNext() == false) goto L13;
        a<Integer> r1 = r6.next();
        if (r1.a(Integer.valueOf(r5)) == false) goto L9;
        return r1;
    }

    private List<a<Integer>> e(CharSequence r8) {
        SpannableStringBuilder r9 = SpannableStringBuilder.valueOf(r8);
        int r2 = 0;
        CharacterStyle[] r0 = (CharacterStyle[]) r9.getSpans(0, r9.length(), CharacterStyle.class);
        if (r0 == null) goto L12;
        if (r0.length == 0) goto L12;
        ArrayList r1 = new ArrayList();
        int r3 = r0.length;
    L8:
        if (r2 >= r3) goto L10;
        CharacterStyle r4 = r0[r2];
        r1.add(new a(Integer.valueOf(r9.getSpanStart(r4)), Integer.valueOf(r9.getSpanEnd(r4))));
        r2 = r2 + 1;
        goto L8
    L10:
        return r1;
    L12:
        return Collections.EMPTY_LIST;
    }

    private int f(Layout r4) {
        int r0 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int r1 = 0;
    L4:
        if (r1 >= r4.getLineCount()) goto L10;
        if (r0 < r4.getLineBottom(r1)) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return r1;
    L10:
        return r4.getLineCount();
    }

    private int g(int r7, CharSequence r8) {
        if (TextUtils.isEmpty(r8) == false) goto L5;
        return 0;
    L5:
        List<a<Integer>> r0 = e(r8);
        String r2 = r8.toString();
        r8.length();
        int r3 = r2.codePointCount(0, r8.length());
        int r4 = 0;
    L6:
        if (r3 <= 0) goto L13;
        if (r7 <= r4) goto L13;
        r3 = r3 - 1;
        int r5 = r2.offsetByCodePoints(0, r3);
        a<Integer> r6 = d(r0, r5);
        if (r6 == null) goto L11;
        r5 = ((Integer) r6.b()).intValue();
        r3 = r2.codePointCount(0, r5);
    L11:
        r4 = (int) Layout.getDesiredWidth(r8.subSequence(r5, r8.length()), getPaint());
    L13:
        return r8.length() - r2.offsetByCodePoints(0, r3);
    }

    private boolean h(Layout r2) {
        int r3 = r2.getLineCount();
        int r0 = this.d;
        if (r3 <= r0) goto L6;
        if (r0 <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean i(Layout r3) {
        if (r3.getHeight() <= ((getMeasuredHeight() - getPaddingBottom()) - getPaddingTop())) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void j(CharSequence r1, int r2) {
        this.a = r1;
        this.c = r2;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int r2, int r3) {
        setText(this.b);
        super.onMeasure(r2, r3);
    L15:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        if (View.MeasureSpec.getMode(r2) != 1073741824) goto L6;
        boolean r4 = true;
    L7:
        this.f = r4;     // Catch: Exception -> L15
        Layout r5 = getLayout();     // Catch: Exception -> L15
        if (r5 != null) goto L10;
        return;
    L10:
        if (h(r5) == false) goto L12;
    L13:
        b(r5);     // Catch: Exception -> L15
        return;
    L12:
        if (i(r5) == true) goto L13;
        return;
    L6:
        r4 = false;
        goto L7
    }

    @Override // android.widget.TextView
    public void setMaxLines(int r2) {
        if (this.d == r2) goto L6;
        super.setMaxLines(r2);
        this.d = r2;
        return;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence r2, TextView.BufferType r3) {
        if (this.g == false) goto L5;
        this.b = r2;
    L5:
        super.setText(r2, r3);
        if (this.f == false) goto L9;
        requestLayout();
        return;
    }
}
