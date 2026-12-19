package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
final class e implements KeyListener {
    private final KeyListener a;
    private final a b;

    public static class a {
        public a() {
        }

        public boolean a(@NonNull Editable r1, int r2, @NonNull KeyEvent r3) {
            return EmojiCompat.f(r1, r2, r3);
        }
    }

    e(KeyListener r2) {
        this(r2, new a());
    }

    e(KeyListener r1, a r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View r2, Editable r3, int r4) {
        this.a.clearMetaKeyState(r2, r3, r4);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View r2, Editable r3, int r4, KeyEvent r5) {
        if (this.b.a(r3, r4, r5) == false) goto L5;
    L8:
        return true;
    L5:
        if (this.a.onKeyDown(r2, r3, r4, r5) == true) goto L8;
        return false;
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View r2, Editable r3, KeyEvent r4) {
        return this.a.onKeyOther(r2, r3, r4);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View r2, Editable r3, int r4, KeyEvent r5) {
        return this.a.onKeyUp(r2, r3, r4, r5);
    }
}
