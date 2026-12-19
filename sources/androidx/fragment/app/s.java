package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    private final g a;
    private final ClassLoader b;
    ArrayList<a> c;
    int d;
    int e;
    int f;
    int g;
    int h;
    boolean i;
    boolean j;

    @Nullable
    String k;
    int l;
    CharSequence m;
    int n;
    CharSequence o;
    ArrayList<String> p;
    ArrayList<String> q;
    boolean r;
    ArrayList<Runnable> s;

    static final class a {
        int a;
        Fragment b;
        int c;
        int d;
        int e;
        int f;
        Lifecycle.State g;
        Lifecycle.State h;

        a() {
        }

        a(int r1, Fragment r2) {
            this.a = r1;
            this.b = r2;
            Lifecycle.State r3 = Lifecycle.State.RESUMED;
            this.g = r3;
            this.h = r3;
        }

        a(int r1, @NonNull Fragment r2, Lifecycle.State r3) {
            this.a = r1;
            this.b = r2;
            this.g = r2.mMaxState;
            this.h = r3;
        }
    }

    s(@NonNull g r2, @Nullable ClassLoader r3) {
        this.c = new ArrayList();
        this.j = true;
        this.r = false;
        this.a = r2;
        this.b = r3;
    }

    @NonNull
    public s b(@IdRes int r3, @NonNull Fragment r4) {
        n(r3, r4, null, 1);
        return this;
    }

    @NonNull
    public s c(@IdRes int r2, @NonNull Fragment r3, @Nullable String r4) {
        n(r2, r3, r4, 1);
        return this;
    }

    s d(@NonNull ViewGroup r1, @NonNull Fragment r2, @Nullable String r3) {
        r2.mContainer = r1;
        return c(r1.getId(), r2, r3);
    }

    @NonNull
    public s e(@NonNull Fragment r3, @Nullable String r4) {
        n(0, r3, r4, 1);
        return this;
    }

    void f(a r2) {
        this.c.add(r2);
        r2.c = this.d;
        r2.d = this.e;
        r2.e = this.f;
        r2.f = this.g;
    }

    @NonNull
    public s g(@NonNull Fragment r3) {
        f(new a(7, r3));
        return this;
    }

    public abstract int h();

    public abstract int i();

    public abstract void j();

    public abstract void k();

    @NonNull
    public s l(@NonNull Fragment r3) {
        f(new a(6, r3));
        return this;
    }

    @NonNull
    public s m() {
        if (this.i == true) goto L7;
        this.j = false;
        return this;
    L7:
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    void n(int r4, Fragment r5, @Nullable String r6, int r7) {
        Class<?> r0 = r5.getClass();
        int r1 = r0.getModifiers();
        if (r0.isAnonymousClass() == true) goto L35;
        if (Modifier.isPublic(r1) == false) goto L35;
        if (r0.isMemberClass() == false) goto L11;
        if (Modifier.isStatic(r1) == false) goto L35;
    L11:
        if (r6 == null) goto L20;
        String r2 = r5.mTag;
        if (r2 != null) goto L15;
    L19:
        r5.mTag = r6;
        goto L20
    L15:
        if (r6.equals(r2) == true) goto L19;
        throw new IllegalStateException("Can't change tag of fragment " + r5 + ": was " + r5.mTag + " now " + r6);
    L20:
        if (r4 != 0) goto L22;
    L32:
        f(new a(r7, r5));
        return;
    L22:
        if (r4 == (-1)) goto L31;
        int r8 = r5.mFragmentId;
        if (r8 == 0) goto L29;
        if (r8 == r4) goto L29;
        throw new IllegalStateException("Can't change container ID of fragment " + r5 + ": was " + r5.mFragmentId + " now " + r4);
    L29:
        r5.mFragmentId = r4;
        r5.mContainerId = r4;
        goto L32
    L31:
        throw new IllegalArgumentException("Can't add fragment " + r5 + " with tag " + r6 + " to container view with no id");
    L35:
        throw new IllegalStateException("Fragment " + r0.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
    }

    @NonNull
    public s o(@NonNull Fragment r3) {
        f(new a(3, r3));
        return this;
    }

    @NonNull
    public s p(@IdRes int r2, @NonNull Fragment r3) {
        return q(r2, r3, null);
    }

    @NonNull
    public s q(@IdRes int r2, @NonNull Fragment r3, @Nullable String r4) {
        if (r2 == 0) goto L6;
        n(r2, r3, r4, 2);
        return this;
    L6:
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    @NonNull
    public s r(@NonNull Fragment r3, @NonNull Lifecycle.State r4) {
        f(new a(10, r3, r4));
        return this;
    }

    @NonNull
    public s s(boolean r1) {
        this.r = r1;
        return this;
    }
}
