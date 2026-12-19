package androidx.webkit.internal;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements w {
    private static final Set<a> c = null;
    private final String a;
    private final String b;

    /* JADX INFO: renamed from: androidx.webkit.internal.a$a, reason: collision with other inner class name */
    private static class C0095a {
        static final Set<String> a = null;

        static {
            a = new HashSet(Arrays.asList(e0.c().a()));
        }
    }

    public static class b extends a {
        b(@NonNull String r1, @NonNull String r2) {
            super(r1, r2);
        }

        @Override // androidx.webkit.internal.a
        public final boolean b() {
            if (Build.VERSION.SDK_INT < 23) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public static class c extends a {
        c(@NonNull String r1, @NonNull String r2) {
            super(r1, r2);
        }

        @Override // androidx.webkit.internal.a
        public final boolean b() {
            if (Build.VERSION.SDK_INT < 24) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public static class d extends a {
        d(@NonNull String r1, @NonNull String r2) {
            super(r1, r2);
        }

        @Override // androidx.webkit.internal.a
        public final boolean b() {
            return false;
        }
    }

    public static class e extends a {
        e(@NonNull String r1, @NonNull String r2) {
            super(r1, r2);
        }

        @Override // androidx.webkit.internal.a
        public final boolean b() {
            if (Build.VERSION.SDK_INT < 26) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public static class f extends a {
        f(@NonNull String r1, @NonNull String r2) {
            super(r1, r2);
        }

        @Override // androidx.webkit.internal.a
        public final boolean b() {
            if (Build.VERSION.SDK_INT < 27) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public static class g extends a {
        g(@NonNull String r1, @NonNull String r2) {
            super(r1, r2);
        }

        @Override // androidx.webkit.internal.a
        public final boolean b() {
            if (Build.VERSION.SDK_INT < 28) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public static class h extends a {
        h(@NonNull String r1, @NonNull String r2) {
            super(r1, r2);
        }

        @Override // androidx.webkit.internal.a
        public final boolean b() {
            if (Build.VERSION.SDK_INT < 29) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public static class i extends a {
        i(@NonNull String r1, @NonNull String r2) {
            super(r1, r2);
        }

        @Override // androidx.webkit.internal.a
        public final boolean b() {
            if (Build.VERSION.SDK_INT < 33) goto L5;
            return true;
        L5:
            return false;
        }
    }

    static {
        c = new HashSet();
    }

    a(@NonNull String r1, @NonNull String r2) {
        this.a = r1;
        this.b = r2;
        c.add(this);
    }

    @NonNull
    public static Set<a> d() {
        return Collections.unmodifiableSet(c);
    }

    @Override // androidx.webkit.internal.w
    @NonNull
    public String a() {
        return this.a;
    }

    public abstract boolean b();

    @ChecksSdkIntAtLeast
    public boolean c() {
        return org.chromium.support_lib_boundary.util.a.b(C0095a.a, this.b);
    }

    @Override // androidx.webkit.internal.w
    public boolean isSupported() {
        if (b() == false) goto L5;
    L8:
        return true;
    L5:
        if (c() == true) goto L8;
        return false;
    }
}
