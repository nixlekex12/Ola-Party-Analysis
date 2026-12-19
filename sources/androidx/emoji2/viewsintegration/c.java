package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
final class c extends InputConnectionWrapper {
    private final TextView a;
    private final a b;

    public static class a {
        public a() {
        }

        public boolean a(@NonNull InputConnection r1, @NonNull Editable r2, @IntRange int r3, @IntRange int r4, boolean r5) {
            return EmojiCompat.e(r1, r2, r3, r4, r5);
        }

        public void b(@NonNull EditorInfo r2) {
            if (EmojiCompat.h() == false) goto L6;
            EmojiCompat.b().u(r2);
            return;
        }
    }

    c(@NonNull TextView r2, @NonNull InputConnection r3, @NonNull EditorInfo r4) {
        this(r2, r3, r4, new a());
    }

    c(@NonNull TextView r2, @NonNull InputConnection r3, @NonNull EditorInfo r4, @NonNull a r5) {
        super(r3, false);
        this.a = r2;
        this.b = r5;
        r5.b(r4);
    }

    private Editable a() {
        return this.a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int r7, int r8) {
        if (this.b.a(this, a(), r7, r8, false) == false) goto L5;
    L8:
        return true;
    L5:
        if (super.deleteSurroundingText(r7, r8) == true) goto L8;
        return false;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int r7, int r8) {
        if (this.b.a(this, a(), r7, r8, true) == false) goto L5;
    L8:
        return true;
    L5:
        if (super.deleteSurroundingTextInCodePoints(r7, r8) == true) goto L8;
        return false;
    }
}
