package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
final class g implements TextWatcher {
    private final EditText a;
    private final boolean b;
    private EmojiCompat.e c;
    private int d;
    private int f;
    private boolean g;

    @RequiresApi
    private static class a extends EmojiCompat.e {
        private final Reference<EditText> a;

        a(EditText r2) {
            this.a = new WeakReference(r2);
        }

        @Override // androidx.emoji2.text.EmojiCompat.e
        public void b() {
            super.b();
            g.c(this.a.get(), 1);
        }
    }

    g(EditText r2, boolean r3) {
        this.d = Integer.MAX_VALUE;
        this.a = r2;
        this.b = r3;
        this.g = true;
    }

    private EmojiCompat.e a() {
        if (this.c != null) goto L6;
        this.c = new a(this.a);
    L6:
        return this.c;
    }

    static void c(@Nullable EditText r2, int r3) {
        if (r3 != 1) goto L9;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.isAttachedToWindow() == false) goto L11;
        Editable r4 = r2.getEditableText();
        int r5 = Selection.getSelectionStart(r4);
        int r0 = Selection.getSelectionEnd(r4);
        EmojiCompat.b().o(r4);
        d.b(r4, r5, r0);
        return;
    L11:
        return;
    }

    private boolean e() {
        if (this.g == true) goto L5;
    L10:
        return true;
    L5:
        if (this.b == false) goto L7;
    L9:
        return false;
    L7:
        if (EmojiCompat.h() == true) goto L9;
        goto L9
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable r1) {
    }

    public boolean b() {
        return this.g;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
    }

    public void d(boolean r3) {
        if (this.g != r3) goto L5;
        return;
    L5:
        if (this.c == null) goto L7;
        EmojiCompat.b().t(this.c);
    L7:
        this.g = r3;
        if (r3 == false) goto L12;
        c(this.a, EmojiCompat.b().d());
        return;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence r7, int r8, int r9, int r10) {
        if (this.a.isInEditMode() == false) goto L5;
        return;
    L5:
        if (e() == true) goto L24;
        if (r9 <= r10) goto L9;
        return;
    L9:
        if ((r7 instanceof Spannable) == false) goto L22;
        int r11 = EmojiCompat.b().d();
        if (r11 != 0) goto L13;
    L18:
        EmojiCompat.b().s(a());
        return;
    L13:
        if (r11 != 1) goto L15;
        EmojiCompat r0 = EmojiCompat.b();
        r0.r((Spannable) r7, r8, r8 + r10, this.d, this.f);
        return;
    L15:
        if (r11 == 3) goto L18;
        return;
    L22:
        return;
    }
}
