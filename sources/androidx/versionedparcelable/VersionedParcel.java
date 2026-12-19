package androidx.versionedparcelable;

import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class VersionedParcel {
    protected final androidx.collection.a<String, Method> a;
    protected final androidx.collection.a<String, Method> b;
    protected final androidx.collection.a<String, Class> c;

    public static class ParcelException extends RuntimeException {
        public ParcelException(Throwable r1) {
            super(r1);
        }
    }

    public VersionedParcel(androidx.collection.a<String, Method> r1, androidx.collection.a<String, Method> r2, androidx.collection.a<String, Class> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void N(b r4) {
        I(c(r4.getClass()).getName());
        return;
    L5:
        e = move-exception;
        throw new RuntimeException(r4.getClass().getSimpleName() + " does not have a Parcelizer", e);
    }

    private Class c(Class<? extends b> r5) throws ClassNotFoundException {
        Class r0 = this.c.get(r5.getName());
        if (r0 != null) goto L6;
        Class<?> r1 = Class.forName(String.format("%s.%sParcelizer", new Object[]{r5.getPackage().getName(), r5.getSimpleName()}), false, r5.getClassLoader());
        this.c.put(r5.getName(), r1);
        return r1;
    L6:
        return r0;
    }

    private Method d(String r5) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method r1 = this.a.get(r5);
        if (r1 != null) goto L6;
        System.currentTimeMillis();
        Method r2 = Class.forName(r5, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", new Class[]{VersionedParcel.class});
        this.a.put(r5, r2);
        return r2;
    L6:
        return r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Method e(Class r5) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method r0 = this.b.get(r5.getName());
        if (r0 != null) goto L6;
        Class r1 = c(r5);
        System.currentTimeMillis();
        Method r2 = r1.getDeclaredMethod("write", new Class[]{r5, VersionedParcel.class});
        this.b.put(r5.getName(), r2);
        return r2;
    L6:
        return r0;
    }

    protected abstract void A(byte[] r1);

    public void B(byte[] r1, int r2) {
        w(r2);
        A(r1);
    }

    protected abstract void C(CharSequence r1);

    public void D(CharSequence r1, int r2) {
        w(r2);
        C(r1);
    }

    protected abstract void E(int r1);

    public void F(int r1, int r2) {
        w(r2);
        E(r1);
    }

    protected abstract void G(Parcelable r1);

    public void H(Parcelable r1, int r2) {
        w(r2);
        G(r1);
    }

    protected abstract void I(String r1);

    public void J(String r1, int r2) {
        w(r2);
        I(r1);
    }

    protected <T extends b> void K(T r5, VersionedParcel r6) {
        e(r5.getClass()).invoke(null, new Object[]{r5, r6});     // Catch: ClassNotFoundException -> L4 NoSuchMethodException -> L7 InvocationTargetException -> L10 IllegalAccessException -> L17
        return;
    L4:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
    L17:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e);
    L7:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e);
    L10:
        e = move-exception;
        if ((e.getCause() instanceof RuntimeException) == false) goto L16;
        throw ((RuntimeException) e.getCause());
    L16:
        throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e);
    }

    protected void L(b r2) {
        if (r2 != null) goto L5;
        I(null);
        return;
    L5:
        N(r2);
        VersionedParcel r0 = b();
        K(r2, r0);
        r0.a();
    }

    public void M(b r1, int r2) {
        w(r2);
        L(r1);
    }

    protected abstract void a();

    protected abstract VersionedParcel b();

    public boolean f() {
        return false;
    }

    protected abstract boolean g();

    public boolean h(boolean r1, int r2) {
        if (m(r2) == true) goto L6;
        return r1;
    L6:
        return g();
    }

    protected abstract byte[] i();

    public byte[] j(byte[] r1, int r2) {
        if (m(r2) == true) goto L6;
        return r1;
    L6:
        return i();
    }

    protected abstract CharSequence k();

    public CharSequence l(CharSequence r1, int r2) {
        if (m(r2) == true) goto L6;
        return r1;
    L6:
        return k();
    }

    protected abstract boolean m(int r1);

    protected <T extends b> T n(String r4, VersionedParcel r5) {
        return (T) d(r4).invoke(null, new Object[]{r5});
    L4:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
    L17:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e);
    L7:
        e = move-exception;
        throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e);
    L10:
        e = move-exception;
        if ((e.getCause() instanceof RuntimeException) == false) goto L16;
        throw ((RuntimeException) e.getCause());
    L16:
        throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e);
    }

    protected abstract int o();

    public int p(int r1, int r2) {
        if (m(r2) == true) goto L6;
        return r1;
    L6:
        return o();
    }

    protected abstract <T extends Parcelable> T q();

    public <T extends Parcelable> T r(T r1, int r2) {
        if (m(r2) == true) goto L6;
        return r1;
    L6:
        return (T) q();
    }

    protected abstract String s();

    public String t(String r1, int r2) {
        if (m(r2) == true) goto L6;
        return r1;
    L6:
        return s();
    }

    protected <T extends b> T u() {
        String r0 = s();
        if (r0 != null) goto L7;
        return null;
    L7:
        return (T) n(r0, b());
    }

    public <T extends b> T v(T r1, int r2) {
        if (m(r2) == true) goto L6;
        return r1;
    L6:
        return (T) u();
    }

    protected abstract void w(int r1);

    public void x(boolean r1, boolean r2) {
    }

    protected abstract void y(boolean r1);

    public void z(boolean r1, int r2) {
        w(r2);
        y(r1);
    }
}
