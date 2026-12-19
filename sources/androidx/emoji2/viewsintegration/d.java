package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
final class d implements InputFilter {
    private final TextView a;
    private EmojiCompat.e b;

    @RequiresApi
    private static class a extends EmojiCompat.e {
        private final Reference<TextView> a;
        private final Reference<d> b;

        a(TextView r2, d r3) {
            this.a = new WeakReference(r2);
            this.b = new WeakReference(r3);
        }

        private boolean c(@Nullable TextView r4, @Nullable InputFilter r5) {
            if (r5 == null) goto L17;
            if (r4 == null) goto L17;
            InputFilter[] r6 = r4.getFilters();
            if (r6 != null) goto L9;
            return false;
        L9:
            int r1 = 0;
        L11:
            if (r1 >= r6.length) goto L17;
            if (r6[r1] == r5) goto L14;
            r1 = r1 + 1;
            goto L11
        L14:
            return true;
        L17:
            return false;
        }

        @Override // androidx.emoji2.text.EmojiCompat.e
        public void b() {
            super.b();
            TextView r0 = this.a.get();
            if (c(r0, this.b.get()) == true) goto L6;
            return;
        L6:
            if (r0.isAttachedToWindow() == false) goto L11;
            CharSequence r1 = EmojiCompat.b().o(r0.getText());
            int r2 = Selection.getSelectionStart(r1);
            int r3 = Selection.getSelectionEnd(r1);
            r0.setText(r1);
            if ((r1 instanceof Spannable) == false) goto L12;
            d.b((Spannable) r1, r2, r3);
            return;
        L12:
            return;
        }
    }

    d(@NonNull TextView r1) {
        this.a = r1;
    }

    private EmojiCompat.e a() {
        if (this.b != null) goto L6;
        this.b = new a(this.a, this);
    L6:
        return this.b;
    }

    static void b(Spannable r0, int r1, int r2) {
        if (r1 < 0) goto L5;
        if (r2 < 0) goto L5;
        Selection.setSelection(r0, r1, r2);
        return;
    L5:
        if (r1 < 0) goto L7;
        Selection.setSelection(r0, r1);
        return;
    L7:
        if (r2 < 0) goto L12;
        Selection.setSelection(r0, r2);
        return;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence r3, int r4, int r5, Spanned r6, int r7, int r8) {
        if (this.a.isInEditMode() == false) goto L5;
        return r3;
    L5:
        int r0 = EmojiCompat.b().d();
        if (r0 == 0) goto L29;
        boolean r1 = true;
        if (r0 == 1) goto L13;
        if (r0 == 3) goto L29;
        return r3;
    L13:
        if (r8 != 0) goto L20;
        if (r7 != 0) goto L20;
        if (r6.length() != 0) goto L20;
        if (r3 != this.a.getText()) goto L20;
        r1 = false;
    L20:
        if (r1 == false) goto L31;
        if (r3 == null) goto L32;
        if (r4 == 0) goto L24;
    L26:
        r3 = r3.subSequence(r4, r5);
    L28:
        return EmojiCompat.b().p(r3, 0, r3.length());
    L24:
        if (r5 != r3.length()) goto L26;
    L32:
        return r3;
    L31:
        return r3;
    L29:
        EmojiCompat.b().s(a());
        return r3;
    }
}
