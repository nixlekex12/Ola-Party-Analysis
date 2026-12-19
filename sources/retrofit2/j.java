package retrofit2;

import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes12.dex */
class j {
    private static final j a = null;

    static class a extends j {

        /* JADX INFO: renamed from: retrofit2.j$a$a, reason: collision with other inner class name */
        static class ExecutorC2839a implements Executor {
            private final Handler a;

            ExecutorC2839a() {
                this.a = new Handler(Looper.getMainLooper());
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable r2) {
                this.a.post(r2);
            }
        }

        a() {
        }

        @Override // retrofit2.j
        c.a a(@Nullable Executor r2) {
            if (r2 == null) goto L6;
            return new g(r2);
        L6:
            throw new AssertionError();
        }

        @Override // retrofit2.j
        public Executor b() {
            return new ExecutorC2839a();
        }
    }

    @IgnoreJRERequirement
    static class b extends j {
        b() {
        }

        @Override // retrofit2.j
        Object e(Method r7, Class<?> r8, Object r9, @Nullable Object... r10) throws Throwable {
            Constructor r0 = MethodHandles.Lookup.class.getDeclaredConstructor(new Class[]{Class.class, Integer.TYPE});
            r0.setAccessible(true);
            return n.a(m.a(l.a((MethodHandles.Lookup) r0.newInstance(new Object[]{r8, -1}), r7, r8), r9), r10);
        }

        @Override // retrofit2.j
        boolean f(Method r1) {
            return k.a(r1);
        }
    }

    static {
        a = c();
    }

    j() {
    }

    private static j c() {
        Class.forName("android.os.Build");     // Catch: ClassNotFoundException -> L4
        return new a();
    L4:
        Class.forName("java.util.Optional");     // Catch: ClassNotFoundException -> L6
        return new b();
    L7:
        return new j();
    }

    static j d() {
        return a;
    }

    c.a a(@Nullable Executor r2) {
        if (r2 == null) goto L6;
        return new g(r2);
    L6:
        return f.a;
    }

    @Nullable
    Executor b() {
        return null;
    }

    @Nullable
    Object e(Method r1, Class<?> r2, Object r3, @Nullable Object... r4) throws Throwable {
        throw new UnsupportedOperationException();
    }

    boolean f(Method r1) {
        return false;
    }
}
