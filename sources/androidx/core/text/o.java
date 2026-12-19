package androidx.core.text;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public class o implements Spannable {
    private static final Object d = null;

    @NonNull
    private final Spannable a;

    @NonNull
    private final a b;

    @Nullable
    private final PrecomputedText c;

    public static final class a {

        @NonNull
        private final TextPaint a;

        @Nullable
        private final TextDirectionHeuristic b;
        private final int c;
        private final int d;
        final PrecomputedText.Params e;

        /* JADX INFO: renamed from: androidx.core.text.o$a$a, reason: collision with other inner class name */
        public static class C0048a {

            @NonNull
            private final TextPaint a;
            private TextDirectionHeuristic b;
            private int c;
            private int d;

            public C0048a(@NonNull TextPaint r2) {
                this.a = r2;
                if (Build.VERSION.SDK_INT < 23) goto L5;
                this.c = 1;
                this.d = 1;
            L6:
                this.b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                return;
            L5:
                this.d = 0;
                this.c = 0;
                goto L6
            }

            @NonNull
            public a a() {
                return new a(this.a, this.b, this.c, this.d);
            }

            @RequiresApi
            public C0048a b(int r1) {
                this.c = r1;
                return this;
            }

            @RequiresApi
            public C0048a c(int r1) {
                this.d = r1;
                return this;
            }

            @RequiresApi
            public C0048a d(@NonNull TextDirectionHeuristic r1) {
                this.b = r1;
                return this;
            }
        }

        @RequiresApi
        public a(@NonNull PrecomputedText.Params r3) {
            this.a = g.a(r3);
            this.b = h.a(r3);
            this.c = i.a(r3);
            this.d = j.a(r3);
            if (Build.VERSION.SDK_INT >= 29) goto L6;
            r3 = null;
        L6:
            this.e = r3;
        }

        a(@NonNull TextPaint r3, @NonNull TextDirectionHeuristic r4, int r5, int r6) {
            if (Build.VERSION.SDK_INT < 29) goto L5;
            PrecomputedText.Params r0 = n.a(m.a(l.a(k.a(new PrecomputedText.Params.Builder(r3), r5), r6), r4));
        L6:
            this.e = r0;
            this.a = r3;
            this.b = r4;
            this.c = r5;
            this.d = r6;
            return;
        L5:
            r0 = null;
            goto L6
        }

        @RestrictTo
        public boolean a(@NonNull a r5) {
            int r0 = Build.VERSION.SDK_INT;
            if (r0 < 23) goto L11;
            if (this.c == r5.b()) goto L8;
            return false;
        L8:
            if (this.d == r5.c()) goto L11;
            return false;
        L11:
            if (this.a.getTextSize() == r5.e().getTextSize()) goto L14;
            return false;
        L14:
            if (this.a.getTextScaleX() == r5.e().getTextScaleX()) goto L17;
            return false;
        L17:
            if (this.a.getTextSkewX() == r5.e().getTextSkewX()) goto L20;
            return false;
        L20:
            if (this.a.getLetterSpacing() == r5.e().getLetterSpacing()) goto L23;
            return false;
        L23:
            if (TextUtils.equals(this.a.getFontFeatureSettings(), r5.e().getFontFeatureSettings()) == true) goto L26;
            return false;
        L26:
            if (this.a.getFlags() == r5.e().getFlags()) goto L29;
            return false;
        L29:
            if (r0 < 24) goto L34;
            if (androidx.appcompat.app.e.a(e.a(this.a), e.a(r5.e())) == true) goto L37;
            return false;
        L37:
            if (this.a.getTypeface() != null) goto L42;
            if (r5.e().getTypeface() == null) goto L44;
            return false;
        L44:
            return true;
        L42:
            if (this.a.getTypeface().equals(r5.e().getTypeface()) == true) goto L46;
            return false;
        L46:
            return true;
        L34:
            if (this.a.getTextLocale().equals(r5.e().getTextLocale()) == true) goto L37;
            return false;
        }

        @RequiresApi
        public int b() {
            return this.c;
        }

        @RequiresApi
        public int c() {
            return this.d;
        }

        @Nullable
        @RequiresApi
        public TextDirectionHeuristic d() {
            return this.b;
        }

        @NonNull
        public TextPaint e() {
            return this.a;
        }

        public boolean equals(@Nullable Object r4) {
            if (r4 != this) goto L6;
            return true;
        L6:
            if ((r4 instanceof a) == true) goto L8;
            return false;
        L8:
            a r5 = (a) r4;
            if (a(r5) == true) goto L12;
            return false;
        L12:
            if (this.b == r5.d()) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            if (Build.VERSION.SDK_INT < 24) goto L7;
            return androidx.core.util.c.b(new Object[]{Float.valueOf(this.a.getTextSize()), Float.valueOf(this.a.getTextScaleX()), Float.valueOf(this.a.getTextSkewX()), Float.valueOf(this.a.getLetterSpacing()), Integer.valueOf(this.a.getFlags()), e.a(this.a), this.a.getTypeface(), Boolean.valueOf(this.a.isElegantTextHeight()), this.b, Integer.valueOf(this.c), Integer.valueOf(this.d)});
        L7:
            return androidx.core.util.c.b(new Object[]{Float.valueOf(this.a.getTextSize()), Float.valueOf(this.a.getTextScaleX()), Float.valueOf(this.a.getTextSkewX()), Float.valueOf(this.a.getLetterSpacing()), Integer.valueOf(this.a.getFlags()), this.a.getTextLocale(), this.a.getTypeface(), Boolean.valueOf(this.a.isElegantTextHeight()), this.b, Integer.valueOf(this.c), Integer.valueOf(this.d)});
        }

        public String toString() {
            StringBuilder r0 = new StringBuilder("{");
            r0.append("textSize=" + this.a.getTextSize());
            r0.append(", textScaleX=" + this.a.getTextScaleX());
            r0.append(", textSkewX=" + this.a.getTextSkewX());
            int r1 = Build.VERSION.SDK_INT;
            r0.append(", letterSpacing=" + this.a.getLetterSpacing());
            r0.append(", elegantTextHeight=" + this.a.isElegantTextHeight());
            if (r1 < 24) goto L6;
            StringBuilder r2 = new StringBuilder();
            r2.append(", textLocale=");
            Object r3 = e.a(this.a);
        L5:
            r2.append(r3);
            r0.append(r2.toString());
            r0.append(", typeface=" + this.a.getTypeface());
            if (r1 < 26) goto L10;
            r0.append(", variationSettings=" + f.a(this.a));
        L10:
            r0.append(", textDir=" + this.b);
            r0.append(", breakStrategy=" + this.c);
            r0.append(", hyphenationFrequency=" + this.d);
            r0.append("}");
            return r0.toString();
        L6:
            r2 = new StringBuilder();
            r2.append(", textLocale=");
            r3 = this.a.getTextLocale();
            goto L5
        }
    }

    static {
        d = new Object();
    }

    @NonNull
    public a a() {
        return this.b;
    }

    @Nullable
    @RequiresApi
    @RestrictTo
    public PrecomputedText b() {
        Spannable r0 = this.a;
        if ((r0 instanceof PrecomputedText) == true) goto L5;
        return null;
    L5:
        return (PrecomputedText) r0;
    }

    @Override // java.lang.CharSequence
    public char charAt(int r2) {
        return this.a.charAt(r2);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object r2) {
        return this.a.getSpanEnd(r2);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object r2) {
        return this.a.getSpanFlags(r2);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object r2) {
        return this.a.getSpanStart(r2);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int r3, int r4, Class<T> r5) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        return (T[]) d.a(this.c, r3, r4, r5);
    L7:
        return (T[]) this.a.getSpans(r3, r4, r5);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int r2, int r3, Class r4) {
        return this.a.nextSpanTransition(r2, r3, r4);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object r3) {
        if ((r3 instanceof MetricAffectingSpan) == true) goto L10;
        if (Build.VERSION.SDK_INT < 29) goto L7;
        b.a(this.c, r3);
        return;
    L7:
        this.a.removeSpan(r3);
        return;
    L10:
        throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
    }

    @Override // android.text.Spannable
    public void setSpan(Object r3, int r4, int r5, int r6) {
        if ((r3 instanceof MetricAffectingSpan) == true) goto L10;
        if (Build.VERSION.SDK_INT < 29) goto L7;
        c.a(this.c, r3, r4, r5, r6);
        return;
    L7:
        this.a.setSpan(r3, r4, r5, r6);
        return;
    L10:
        throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int r2, int r3) {
        return this.a.subSequence(r2, r3);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public String toString() {
        return this.a.toString();
    }
}
