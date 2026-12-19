package androidx.core.view.inputmethod;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    private final c a;

    @RequiresApi
    private static final class a implements c {

        @NonNull
        final InputContentInfo a;

        a(@NonNull Uri r2, @NonNull ClipDescription r3, @Nullable Uri r4) {
            this.a = new InputContentInfo(r2, r3, r4);
        }

        a(@NonNull Object r1) {
            this.a = (InputContentInfo) r1;
        }

        @Override // androidx.core.view.inputmethod.i.c
        @NonNull
        public Object a() {
            return this.a;
        }

        @Override // androidx.core.view.inputmethod.i.c
        @NonNull
        public Uri b() {
            return g.a(this.a);
        }

        @Override // androidx.core.view.inputmethod.i.c
        public void c() {
            h.a(this.a);
        }

        @Override // androidx.core.view.inputmethod.i.c
        @Nullable
        public Uri d() {
            return f.a(this.a);
        }

        @Override // androidx.core.view.inputmethod.i.c
        @NonNull
        public ClipDescription getDescription() {
            return e.a(this.a);
        }
    }

    private static final class b implements c {

        @NonNull
        private final Uri a;

        @NonNull
        private final ClipDescription b;

        @Nullable
        private final Uri c;

        b(@NonNull Uri r1, @NonNull ClipDescription r2, @Nullable Uri r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // androidx.core.view.inputmethod.i.c
        @Nullable
        public Object a() {
            return null;
        }

        @Override // androidx.core.view.inputmethod.i.c
        @NonNull
        public Uri b() {
            return this.a;
        }

        @Override // androidx.core.view.inputmethod.i.c
        public void c() {
        }

        @Override // androidx.core.view.inputmethod.i.c
        @Nullable
        public Uri d() {
            return this.c;
        }

        @Override // androidx.core.view.inputmethod.i.c
        @NonNull
        public ClipDescription getDescription() {
            return this.b;
        }
    }

    private interface c {
        @Nullable
        Object a();

        @NonNull
        Uri b();

        void c();

        @Nullable
        Uri d();

        @NonNull
        ClipDescription getDescription();
    }

    public i(@NonNull Uri r3, @NonNull ClipDescription r4, @Nullable Uri r5) {
        if (Build.VERSION.SDK_INT < 25) goto L5;
        c r0 = new a(r3, r4, r5);
    L6:
        this.a = r0;
        return;
    L5:
        r0 = new b(r3, r4, r5);
        goto L6
    }

    private i(@NonNull c r1) {
        this.a = r1;
    }

    @Nullable
    public static i f(@Nullable Object r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (Build.VERSION.SDK_INT >= 25) goto L9;
        return null;
    L9:
        return new i(new a(r3));
    }

    @NonNull
    public Uri a() {
        return this.a.b();
    }

    @NonNull
    public ClipDescription b() {
        return this.a.getDescription();
    }

    @Nullable
    public Uri c() {
        return this.a.d();
    }

    public void d() {
        this.a.c();
    }

    @Nullable
    public Object e() {
        return this.a.a();
    }
}
