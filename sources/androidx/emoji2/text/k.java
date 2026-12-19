package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class k extends SpannableStringBuilder {

    @NonNull
    private final Class<?> a;

    @NonNull
    private final List<a> b;

    private static class a implements TextWatcher, SpanWatcher {
        final Object a;
        private final AtomicInteger b;

        a(Object r3) {
            this.b = new AtomicInteger(0);
            this.a = r3;
        }

        private boolean b(Object r1) {
            return r1 instanceof f;
        }

        final void a() {
            this.b.incrementAndGet();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r2) {
            ((TextWatcher) this.a).afterTextChanged(r2);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r2, int r3, int r4, int r5) {
            ((TextWatcher) this.a).beforeTextChanged(r2, r3, r4, r5);
        }

        final void c() {
            this.b.decrementAndGet();
        }

        @Override // android.text.SpanWatcher
        public void onSpanAdded(Spannable r2, Object r3, int r4, int r5) {
            if (this.b.get() > 0) goto L5;
        L7:
            ((SpanWatcher) this.a).onSpanAdded(r2, r3, r4, r5);
            return;
        L5:
            if (b(r3) == false) goto L7;
        }

        @Override // android.text.SpanWatcher
        public void onSpanChanged(Spannable r9, Object r10, int r11, int r12, int r13, int r14) {
            if (this.b.get() > 0) goto L5;
        L7:
            ((SpanWatcher) this.a).onSpanChanged(r9, r10, r11, r12, r13, r14);
            return;
        L5:
            if (b(r10) == false) goto L7;
        }

        @Override // android.text.SpanWatcher
        public void onSpanRemoved(Spannable r2, Object r3, int r4, int r5) {
            if (this.b.get() > 0) goto L5;
        L7:
            ((SpanWatcher) this.a).onSpanRemoved(r2, r3, r4, r5);
            return;
        L5:
            if (b(r3) == false) goto L7;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r2, int r3, int r4, int r5) {
            ((TextWatcher) this.a).onTextChanged(r2, r3, r4, r5);
        }
    }

    @RestrictTo
    k(@NonNull Class<?> r1, @NonNull CharSequence r2) {
        super(r2);
        this.b = new ArrayList();
        androidx.core.util.h.h(r1, "watcherClass cannot be null");
        this.a = r1;
    }

    @RestrictTo
    k(@NonNull Class<?> r1, @NonNull CharSequence r2, int r3, int r4) {
        super(r2, r3, r4);
        this.b = new ArrayList();
        androidx.core.util.h.h(r1, "watcherClass cannot be null");
        this.a = r1;
    }

    private void b() {
        int r0 = 0;
    L4:
        if (r0 >= this.b.size()) goto L6;
        this.b.get(r0).a();
        r0 = r0 + 1;
        goto L4
    }

    @NonNull
    @RestrictTo
    public static k c(@NonNull Class<?> r1, @NonNull CharSequence r2) {
        return new k(r1, r2);
    }

    private void e() {
        int r1 = 0;
    L4:
        if (r1 >= this.b.size()) goto L6;
        this.b.get(r1).onTextChanged(this, 0, length(), length());
        r1 = r1 + 1;
        goto L4
    }

    private a f(Object r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.b.size()) goto L9;
        a r1 = this.b.get(r0);
        if (r1.a == r4) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r1;
    L9:
        return null;
    }

    private boolean g(@NonNull Class<?> r2) {
        if (this.a != r2) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean h(@Nullable Object r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (g(r1.getClass()) == false) goto L6;
        return true;
    }

    private void i() {
        int r0 = 0;
    L4:
        if (r0 >= this.b.size()) goto L6;
        this.b.get(r0).c();
        r0 = r0 + 1;
        goto L4
    }

    @RestrictTo
    public void a() {
        b();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public /* bridge */ /* synthetic */ Editable append(char r1) {
        return append(r1);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public /* bridge */ /* synthetic */ Editable append(@SuppressLint({"UnknownNullness"}) CharSequence r1) {
        return append(r1);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public /* bridge */ /* synthetic */ Editable append(@SuppressLint({"UnknownNullness"}) CharSequence r1, int r2, int r3) {
        return append(r1, r2, r3);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public SpannableStringBuilder append(char r1) {
        super.append(r1);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public SpannableStringBuilder append(@SuppressLint({"UnknownNullness"}) CharSequence r1) {
        super.append(r1);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public SpannableStringBuilder append(@SuppressLint({"UnknownNullness"}) CharSequence r1, int r2, int r3) {
        super.append(r1, r2, r3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder append(CharSequence r1, Object r2, int r3) {
        super.append(r1, r2, r3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public /* bridge */ /* synthetic */ Appendable append(char r1) throws IOException {
        return append(r1);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public /* bridge */ /* synthetic */ Appendable append(@SuppressLint({"UnknownNullness"}) CharSequence r1) throws IOException {
        return append(r1);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public /* bridge */ /* synthetic */ Appendable append(@SuppressLint({"UnknownNullness"}) CharSequence r1, int r2, int r3) throws IOException {
        return append(r1, r2, r3);
    }

    @RestrictTo
    public void d() {
        i();
        e();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public /* bridge */ /* synthetic */ Editable delete(int r1, int r2) {
        return delete(r1, r2);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder delete(int r1, int r2) {
        super.delete(r1, r2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanEnd(@Nullable Object r2) {
        if (h(r2) == false) goto L8;
        a r0 = f(r2);
        if (r0 == null) goto L8;
        r2 = r0;
    L8:
        return super.getSpanEnd(r2);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanFlags(@Nullable Object r2) {
        if (h(r2) == false) goto L8;
        a r0 = f(r2);
        if (r0 == null) goto L8;
        r2 = r0;
    L8:
        return super.getSpanFlags(r2);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanStart(@Nullable Object r2) {
        if (h(r2) == false) goto L8;
        a r0 = f(r2);
        if (r0 == null) goto L8;
        r2 = r0;
    L8:
        return super.getSpanStart(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    @SuppressLint({"UnknownNullness"})
    public <T> T[] getSpans(int r2, int r3, @NonNull Class<T> r4) {
        if (g(r4) == false) goto L10;
        a[] r5 = (a[]) super.getSpans(r2, r3, a.class);
        T[] r6 = (T[]) ((Object[]) Array.newInstance(r4, r5.length));
        int r7 = 0;
    L6:
        if (r7 >= r5.length) goto L8;
        r6[r7] = r5[r7].a;
        r7 = r7 + 1;
        goto L6
    L8:
        return r6;
    L10:
        return (T[]) super.getSpans(r2, r3, r4);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public /* bridge */ /* synthetic */ Editable insert(int r1, CharSequence r2) {
        return insert(r1, r2);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public /* bridge */ /* synthetic */ Editable insert(int r1, CharSequence r2, int r3, int r4) {
        return insert(r1, r2, r3, r4);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder insert(int r1, CharSequence r2) {
        super.insert(r1, r2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder insert(int r1, CharSequence r2, int r3, int r4) {
        super.insert(r1, r2, r3, r4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int nextSpanTransition(int r2, int r3, @Nullable Class r4) {
        if (r4 != null) goto L4;
    L5:
        r4 = a.class;
    L7:
        return super.nextSpanTransition(r2, r3, r4);
    L4:
        if (g(r4) == false) goto L7;
        goto L5
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void removeSpan(@Nullable Object r2) {
        if (h(r2) == false) goto L7;
        a r0 = f(r2);
        if (r0 == null) goto L8;
        r2 = r0;
    L8:
        super.removeSpan(r2);
        if (r0 == null) goto L12;
        this.b.remove(r0);
        return;
    L12:
        return;
    L7:
        r0 = null;
        goto L8
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public /* bridge */ /* synthetic */ Editable replace(int r1, int r2, CharSequence r3) {
        return replace(r1, r2, r3);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public /* bridge */ /* synthetic */ Editable replace(int r1, int r2, CharSequence r3, int r4, int r5) {
        return replace(r1, r2, r3, r4, r5);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder replace(int r1, int r2, CharSequence r3) {
        b();
        super.replace(r1, r2, r3);
        i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder replace(int r1, int r2, CharSequence r3, int r4, int r5) {
        b();
        super.replace(r1, r2, r3, r4, r5);
        i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(@Nullable Object r2, int r3, int r4, int r5) {
        if (h(r2) == false) goto L5;
        a r0 = new a(r2);
        this.b.add(r0);
        r2 = r0;
    L5:
        super.setSpan(r2, r3, r4, r5);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    @SuppressLint({"UnknownNullness"})
    public CharSequence subSequence(int r3, int r4) {
        return new k(this.a, this, r3, r4);
    }
}
