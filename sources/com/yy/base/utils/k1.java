package com.yy.base.utils;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class k1 {

    public static class a extends ImageSpan {
        public a(@NonNull Drawable r1) {
            super(r1);
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public void draw(@NonNull Canvas r1, CharSequence r2, int r3, int r4, float r5, int r6, int r7, int r8, @NonNull Paint r9) {
            Drawable r10 = getDrawable();
            Paint.FontMetrics r11 = r9.getFontMetrics();
            float r12 = r7;
            int r13 = (((int) (((r11.descent + r12) + r12) + r11.ascent)) / 2) - (r10.getBounds().bottom / 2);
            r1.save();
            r1.translate(r5, r13);
            r10.draw(r1);
            r1.restore();
        }
    }

    public interface b {
        Object[] a();

        int b();

        CharSequence getContent();
    }

    public static class c implements b {
        CharSequence a;
        Drawable b;
        int c;
        int d;
        int e;
        ClickableSpan f;

        public c(Drawable r4) {
            this.a = "image";
            this.b = r4;
            r4.setBounds(0, 0, r4.getIntrinsicWidth(), r4.getIntrinsicHeight());
            this.d = 1;
        }

        public c(CharSequence r1, int r2) {
            this.a = r1;
            this.c = r2;
        }

        public c(CharSequence r1, ClickableSpan r2) {
            this.a = r1;
            this.d = 2;
            this.f = r2;
        }

        @Override // com.yy.base.utils.k1.b
        public Object[] a() {
            int r0 = this.d;
            if (r0 != 1) goto L7;
            return new Object[]{new a(this.b)};
        L7:
            if (r0 == 2) goto L9;
            if (r0 != 0) goto L20;
            ArrayList r1 = new ArrayList(2);
            if (this.c == 0) goto L15;
            r1.add(new ForegroundColorSpan(this.c));
        L15:
            if (this.e == 0) goto L18;
            r1.add(new AbsoluteSizeSpan(this.e));
        L18:
            return r1.toArray();
        L20:
            return new Object[0];
        L9:
            return new Object[]{this.f};
        }

        @Override // com.yy.base.utils.k1.b
        public int b() {
            return this.a.length();
        }

        @Override // com.yy.base.utils.k1.b
        public CharSequence getContent() {
            return this.a;
        }
    }

    public static SpannableStringBuilder a(b... r12) {
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        if (r12 != null) goto L5;
    L12:
        return r0;
    L5:
        if (r12.length <= 0) goto L12;
        int r1 = r12.length;
        int r3 = 0;
        int r4 = 0;
    L7:
        if (r3 >= r1) goto L12;
        b r5 = r12[r3];
        r0.append(r5.getContent());
        int r6 = r5.b();
        Object[] r7 = r5.a();
        int r8 = r7.length;
        int r9 = 0;
    L9:
        if (r9 >= r8) goto L11;
        r0.setSpan(r7[r9], r4, r4 + r6, 17);
        r9 = r9 + 1;
        goto L9
    L11:
        r4 = r4 + r6;
        r3 = r3 + 1;
        goto L7
    }
}
