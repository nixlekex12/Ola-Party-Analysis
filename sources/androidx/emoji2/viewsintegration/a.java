package androidx.emoji2.viewsintegration;

import android.text.method.KeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private final b a;
    private int b;

    /* JADX INFO: renamed from: androidx.emoji2.viewsintegration.a$a, reason: collision with other inner class name */
    @RequiresApi
    private static class C0061a extends b {
        private final EditText a;
        private final g b;

        C0061a(@NonNull EditText r2, boolean r3) {
            this.a = r2;
            g r0 = new g(r2, r3);
            this.b = r0;
            r2.addTextChangedListener(r0);
            r2.setEditableFactory(androidx.emoji2.viewsintegration.b.getInstance());
        }

        @Override // androidx.emoji2.viewsintegration.a.b
        KeyListener a(@Nullable KeyListener r2) {
            if ((r2 instanceof e) == false) goto L5;
            return r2;
        L5:
            if (r2 != null) goto L9;
            return null;
        L9:
            return new e(r2);
        }

        @Override // androidx.emoji2.viewsintegration.a.b
        boolean b() {
            return this.b.b();
        }

        @Override // androidx.emoji2.viewsintegration.a.b
        InputConnection c(@NonNull InputConnection r3, @NonNull EditorInfo r4) {
            if ((r3 instanceof c) == false) goto L6;
            return r3;
        L6:
            return new c(this.a, r3, r4);
        }

        @Override // androidx.emoji2.viewsintegration.a.b
        void d(boolean r2) {
            this.b.d(r2);
        }
    }

    static class b {
        b() {
        }

        @Nullable
        KeyListener a(@Nullable KeyListener r1) {
            throw null;
        }

        boolean b() {
            throw null;
        }

        InputConnection c(@NonNull InputConnection r1, @NonNull EditorInfo r2) {
            throw null;
        }

        void d(boolean r1) {
            throw null;
        }
    }

    public a(@NonNull EditText r2, boolean r3) {
        this.b = Integer.MAX_VALUE;
        androidx.core.util.h.h(r2, "editText cannot be null");
        this.a = new C0061a(r2, r3);
    }

    @Nullable
    public KeyListener a(@Nullable KeyListener r2) {
        return this.a.a(r2);
    }

    public boolean b() {
        return this.a.b();
    }

    @Nullable
    public InputConnection c(@Nullable InputConnection r2, @NonNull EditorInfo r3) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return this.a.c(r2, r3);
    }

    public void d(boolean r2) {
        this.a.d(r2);
    }
}
