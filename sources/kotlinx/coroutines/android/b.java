package kotlinx.coroutines.android;

import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends kotlin.coroutines.a implements c0 {

    @Nullable
    private volatile Object _preHandler;

    public b() {
        super(c0.c8);
        this._preHandler = this;
    }

    private final Method b0() {
        Object r0 = this._preHandler;
        if (r0 != this) goto L5;
        Method r1 = null;
        boolean r3 = false;
        Method r2 = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", new Class[0]);     // Catch: Throwable -> L16
        if (Modifier.isPublic(r2.getModifiers()) == false) goto L12;
        if (Modifier.isStatic(r2.getModifiers()) == false) goto L12;
        r3 = true;
    L12:
        if (r3 == false) goto L14;
        r1 = r2;
    L14:
        this._preHandler = r1;
        return r1;
    L5:
        return (Method) r0;
    }

    @Override // kotlinx.coroutines.c0
    public void s(@NotNull CoroutineContext r3, @NotNull Throwable r4) {
        int r5 = Build.VERSION.SDK_INT;
        if (26 <= r5) goto L5;
    L7:
        boolean r6 = false;
    L8:
        if (r6 == false) goto L19;
        Method r7 = b0();
        Thread.UncaughtExceptionHandler r1 = null;
        if (r7 == null) goto L12;
        Object r8 = r7.invoke(null, new Object[0]);
    L14:
        if ((r8 instanceof Thread.UncaughtExceptionHandler) == false) goto L16;
        r1 = (Thread.UncaughtExceptionHandler) r8;
    L16:
        if (r1 == null) goto L20;
        r1.uncaughtException(Thread.currentThread(), r4);
        return;
    L20:
        return;
    L12:
        r8 = null;
        goto L14
    L19:
        return;
    L5:
        if (r5 >= 28) goto L7;
        r6 = true;
        goto L8
    }
}
