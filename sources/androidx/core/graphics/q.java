package androidx.core.graphics;

import android.graphics.Typeface;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class q extends p {
    public q() {
    }

    @Override // androidx.core.graphics.p
    protected Typeface i(Object r6) {
        Object r0 = Array.newInstance(this.g, 1);     // Catch: InvocationTargetException -> L4 Throwable -> L6
        Array.set(r0, 0, r6);     // Catch: InvocationTargetException -> L4 Throwable -> L6
        return (Typeface) this.m.invoke(null, new Object[]{r0, "sans-serif", -1, -1});
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // androidx.core.graphics.p
    protected Method u(Class<?> r5) throws NoSuchMethodException {
        Class r6 = Integer.TYPE;
        Method r7 = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(r5, 1).getClass(), String.class, r6, r6});
        r7.setAccessible(true);
        return r7;
    }
}
