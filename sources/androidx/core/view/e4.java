package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class e4 {
    private final e a;

    @RequiresApi
    private static class a extends e {

        @NonNull
        protected final Window a;

        @NonNull
        private final View b;

        a(@NonNull Window r1, @NonNull View r2) {
            this.a = r1;
            this.b = r2;
        }

        private void c(int r3) {
            if (r3 != 1) goto L5;
            d(4);
            return;
        L5:
            if (r3 != 2) goto L7;
            d(2);
            return;
        L7:
            if (r3 != 8) goto L15;
            ((InputMethodManager) this.a.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.a.getDecorView().getWindowToken(), 0);
            return;
        }

        @Override // androidx.core.view.e4.e
        void a(int r3) {
            int r0 = 1;
        L4:
            if (r0 > 256) goto L10;
            if ((r3 & r0) == 0) goto L9;
            c(r0);
        L9:
            r0 = r0 << 1;
            goto L4
        }

        @Override // androidx.core.view.e4.e
        void b(int r4) {
            if (r4 != 0) goto L4;
            e(6144);
            return;
        L4:
            if (r4 != 1) goto L6;
            e(4096);
            d(2048);
            return;
        L6:
            if (r4 != 2) goto L14;
            e(2048);
            d(4096);
            return;
        }

        protected void d(int r3) {
            View r0 = this.a.getDecorView();
            r0.setSystemUiVisibility(r3 | r0.getSystemUiVisibility());
        }

        protected void e(int r3) {
            View r0 = this.a.getDecorView();
            int r1 = r0.getSystemUiVisibility();
            r0.setSystemUiVisibility((~r3) & r1);
        }
    }

    @RequiresApi
    private static class b extends a {
        b(@NonNull Window r1, @Nullable View r2) {
            super(r1, r2);
        }
    }

    @RequiresApi
    private static class c extends b {
        c(@NonNull Window r1, @Nullable View r2) {
            super(r1, r2);
        }
    }

    @RequiresApi
    private static class d extends e {
        final e4 a;
        final WindowInsetsController b;
        private final androidx.collection.h<Object, WindowInsetsController.OnControllableInsetsChangedListener> c;
        protected Window d;

        d(@NonNull Window r2, @NonNull e4 r3) {
            this(g4.a(r2), r3);
            this.d = r2;
        }

        d(@NonNull WindowInsetsController r2, @NonNull e4 r3) {
            this.c = new androidx.collection.h();
            this.b = r2;
            this.a = r3;
        }

        @Override // androidx.core.view.e4.e
        void a(int r2) {
            h4.a(this.b, r2);
        }

        @Override // androidx.core.view.e4.e
        void b(int r2) {
            f4.a(this.b, r2);
        }
    }

    private static class e {
        e() {
        }

        void a(int r1) {
            throw null;
        }

        void b(int r1) {
            throw null;
        }
    }

    public e4(@NonNull Window r3, @NonNull View r4) {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 30) goto L6;
        this.a = new d(r3, this);
        return;
    L6:
        if (r0 < 26) goto L10;
        e r1 = new c(r3, r4);
    L8:
        this.a = r1;
        return;
    L10:
        if (r0 < 23) goto L12;
        r1 = new b(r3, r4);
        goto L8
    L12:
        r1 = new a(r3, r4);
        goto L8
    }

    public void a(int r2) {
        this.a.a(r2);
    }

    public void b(int r2) {
        this.a.b(r2);
    }
}
