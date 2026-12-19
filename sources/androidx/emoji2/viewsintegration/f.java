package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    private final b a;

    @RequiresApi
    private static class a extends b {
        private final TextView a;
        private final d b;
        private boolean c;

        a(TextView r2) {
            this.a = r2;
            this.c = true;
            this.b = new d(r2);
        }

        @NonNull
        private InputFilter[] f(@NonNull InputFilter[] r6) {
            int r0 = r6.length;
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L8;
            if (r6[r2] == this.b) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return r6;
        L8:
            InputFilter[] r3 = new InputFilter[r6.length + 1];
            System.arraycopy(r6, 0, r3, 0, r0);
            r3[r0] = this.b;
            return r3;
        }

        private SparseArray<InputFilter> g(@NonNull InputFilter[] r5) {
            SparseArray<InputFilter> r0 = new SparseArray(1);
            int r1 = 0;
        L4:
            if (r1 >= r5.length) goto L9;
            InputFilter r2 = r5[r1];
            if ((r2 instanceof d) == false) goto L8;
            r0.put(r1, r2);
        L8:
            r1 = r1 + 1;
            goto L4
        L9:
            return r0;
        }

        @NonNull
        private InputFilter[] h(@NonNull InputFilter[] r7) {
            SparseArray<InputFilter> r0 = g(r7);
            if (r0.size() != 0) goto L5;
            return r7;
        L5:
            int r1 = r7.length;
            InputFilter[] r2 = new InputFilter[r7.length - r0.size()];
            int r3 = 0;
            int r4 = 0;
        L6:
            if (r3 >= r1) goto L11;
            if (r0.indexOfKey(r3) >= 0) goto L10;
            r2[r4] = r7[r3];
            r4 = r4 + 1;
        L10:
            r3 = r3 + 1;
            goto L6
        L11:
            return r2;
        }

        @Nullable
        private TransformationMethod j(@Nullable TransformationMethod r2) {
            if ((r2 instanceof h) == true) goto L5;
            return r2;
        L5:
            return ((h) r2).a();
        }

        private void k() {
            InputFilter[] r0 = this.a.getFilters();
            this.a.setFilters(a(r0));
        }

        @NonNull
        private TransformationMethod m(@Nullable TransformationMethod r2) {
            if ((r2 instanceof h) == false) goto L6;
            return r2;
        L6:
            if ((r2 instanceof PasswordTransformationMethod) == false) goto L9;
            return r2;
        L9:
            return new h(r2);
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        @NonNull
        InputFilter[] a(@NonNull InputFilter[] r2) {
            if (this.c == true) goto L7;
            return h(r2);
        L7:
            return f(r2);
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        public boolean b() {
            return this.c;
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        void c(boolean r1) {
            if (r1 == false) goto L5;
            l();
            return;
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        void d(boolean r1) {
            this.c = r1;
            l();
            k();
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        @Nullable
        TransformationMethod e(@Nullable TransformationMethod r2) {
            if (this.c == false) goto L7;
            return m(r2);
        L7:
            return j(r2);
        }

        @RestrictTo
        void i(boolean r1) {
            this.c = r1;
        }

        void l() {
            TransformationMethod r0 = e(this.a.getTransformationMethod());
            this.a.setTransformationMethod(r0);
        }
    }

    static class b {
        b() {
        }

        @NonNull
        InputFilter[] a(@NonNull InputFilter[] r1) {
            throw null;
        }

        public boolean b() {
            throw null;
        }

        void c(boolean r1) {
            throw null;
        }

        void d(boolean r1) {
            throw null;
        }

        @Nullable
        TransformationMethod e(@Nullable TransformationMethod r1) {
            throw null;
        }
    }

    @RequiresApi
    private static class c extends b {
        private final a a;

        c(TextView r2) {
            this.a = new a(r2);
        }

        private boolean f() {
            return !EmojiCompat.h();
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        @NonNull
        InputFilter[] a(@NonNull InputFilter[] r2) {
            if (f() == false) goto L6;
            return r2;
        L6:
            return this.a.a(r2);
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        public boolean b() {
            return this.a.b();
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        void c(boolean r2) {
            if (f() == false) goto L5;
            return;
        L5:
            this.a.c(r2);
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        void d(boolean r2) {
            if (f() == false) goto L5;
            this.a.i(r2);
            return;
        L5:
            this.a.d(r2);
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        @Nullable
        TransformationMethod e(@Nullable TransformationMethod r2) {
            if (f() == false) goto L6;
            return r2;
        L6:
            return this.a.e(r2);
        }
    }

    public f(@NonNull TextView r2, boolean r3) {
        androidx.core.util.h.h(r2, "textView cannot be null");
        if (r3 == true) goto L5;
        b r4 = new c(r2);
    L6:
        this.a = r4;
        return;
    L5:
        r4 = new a(r2);
        goto L6
    }

    @NonNull
    public InputFilter[] a(@NonNull InputFilter[] r2) {
        return this.a.a(r2);
    }

    public boolean b() {
        return this.a.b();
    }

    public void c(boolean r2) {
        this.a.c(r2);
    }

    public void d(boolean r2) {
        this.a.d(r2);
    }

    @Nullable
    public TransformationMethod e(@Nullable TransformationMethod r2) {
        return this.a.e(r2);
    }
}
