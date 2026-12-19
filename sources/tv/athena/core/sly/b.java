package tv.athena.core.sly;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.hook.f;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.annotation.MessageBinding;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b implements Handler.Callback {
    private static final HandlerThread a = null;
    private static Handler b;
    private static final Handler c = null;
    private static final ConcurrentHashMap<Class<?>, HashMap<InterfaceC2842b, a>> d = null;
    private static final ConcurrentHashMap<Object, ArrayList<InterfaceC2842b>> f = null;
    private static final ReentrantReadWriteLock g = null;
    public static final b h = null;

    @Metadata
    public static final class a {

        @NotNull
        private Class<?> a;
        private boolean b;
        private boolean c;
        private long d;

        public a(@NotNull Class<?> r2, boolean r3, boolean r4, long r5) {
            Intrinsics.g(r2, "event");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public final long a() {
            return this.d;
        }

        @NotNull
        public final Class<?> b() {
            return this.a;
        }

        public final boolean c() {
            return this.b;
        }

        public final boolean d() {
            return this.c;
        }
    }

    /* JADX INFO: renamed from: tv.athena.core.sly.b$b, reason: collision with other inner class name */
    @Metadata
    public interface InterfaceC2842b {
        void handlerMessage(@NotNull Message r1);

        @NotNull
        ArrayList<a> messages();
    }

    @Metadata
    static final class c implements Runnable {
        final /* synthetic */ Map.Entry a;
        final /* synthetic */ Message b;

        c(Map.Entry r1, Message r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((InterfaceC2842b) this.a.getKey()).handlerMessage(this.b);
        }
    }

    @Metadata
    static final class d implements Runnable {
        final /* synthetic */ Map.Entry a;
        final /* synthetic */ Message b;

        d(Map.Entry r1, Message r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((InterfaceC2842b) this.a.getKey()).handlerMessage(this.b);
        }
    }

    static {
        b r0 = new b();
        h = r0;
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("SlyBridgeIOThread", "\u200btv.athena.core.sly.SlyBridge", "tv.athena.core.sly.SlyBridge#<clinit>");
        a = r1;
        c = new Handler(Looper.getMainLooper(), r0);
        d = new ConcurrentHashMap();
        f = new ConcurrentHashMap();
        g = new ReentrantReadWriteLock(true);
        f.h(r1, "\u200btv.athena.core.sly.SlyBridge").start();
        b = new Handler(r1.getLooper(), r0);
    }

    private b() {
    }

    private final boolean a(Object r7) {
        Method[] r8 = r7.getClass().getMethods();
        Intrinsics.d(r8, "observer.javaClass.methods");
        int r0 = r8.length;
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L15;
        if (r8[r2].getAnnotation(MessageBinding.class) == null) goto L8;
        boolean r4 = true;
    L9:
        if (r4 == true) goto L10;
        r2 = r2 + 1;
        goto L4
    L10:
        return true;
    L8:
        r4 = false;
        goto L9
    L15:
        return false;
    }

    private final void b(InterfaceC2842b r6) {
        g.writeLock().lock();
        Iterator<T> r0 = r6.messages().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        a r1 = (a) r0.next();
        ConcurrentHashMap<Class<?>, HashMap<InterfaceC2842b, a>> r2 = d;
        HashMap<InterfaceC2842b, a> r3 = r2.get(r1.b());
        if (r3 != null) goto L9;
        r3 = new HashMap();
    L9:
        Intrinsics.d(r3, "it");
        r3.put(r6, r1);
        r2.put(r1.b(), r3);
        goto L4
    L10:
        g.writeLock().unlock();
    }

    private final void f(InterfaceC2842b r4) {
        g.writeLock().lock();
        Iterator<T> r0 = r4.messages().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        a r1 = (a) r0.next();
        HashMap<InterfaceC2842b, a> r2 = d.get(r1.b());
        if (r2 == null) goto L4;
        a r3 = r2.remove(r4);
        goto L4
    L8:
        g.writeLock().unlock();
    }

    public final void c(@NotNull tv.athena.core.sly.c r10) {
        Intrinsics.g(r10, CrashHianalyticsData.MESSAGE);
        g.readLock().lock();
        HashMap<InterfaceC2842b, a> r0 = d.get(r10.getClass());
        if (r0 == null) goto L21;
        Iterator<Map.Entry<InterfaceC2842b, a>> r1 = r0.entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L21;
        Map.Entry<InterfaceC2842b, a> r2 = r1.next();
        boolean r3 = r2.getValue().d();
        boolean r4 = r2.getValue().c();
        long r5 = r2.getValue().a();
        Message r6 = new Message();
        r6.obj = r10;
        if (r3 == true) goto L9;
        if (r4 == false) goto L15;
        Handler r7 = c;
        Message r8 = Message.obtain(r7, new c(r2, r6));
        if (r5 <= 0) goto L20;
    L18:
        r7.sendMessageDelayed(r8, r5);
    L20:
        r7.sendMessage(r8);
        goto L6
    L15:
        r8 = Message.obtain(b, new d(r2, r6));
        if (r5 <= 0) goto L19;
        r7 = b;
        goto L18
    L19:
        r7 = b;
        goto L20
    L9:
        r2.getKey().handlerMessage(r6);
    L21:
        g.readLock().unlock();
    }

    public final boolean d(@NotNull Object r9) {
        Intrinsics.g(r9, "observer");
        if (f.get(r9) == null) goto L5;
    L43:
        return false;
    L5:
        if (a(r9) == false) goto L43;
        Method[] r0 = r9.getClass().getMethods();
        Intrinsics.d(r0, "observer.javaClass.methods");
        ArrayList r2 = new ArrayList();
        int r3 = r0.length;
        int r4 = 0;
    L8:
        boolean r5 = true;
        if (r4 >= r3) goto L17;
        Method r6 = r0[r4];
        if (r6.getAnnotation(MessageBinding.class) != null) goto L14;
        r5 = false;
    L14:
        if (r5 == false) goto L16;
        r2.add(r6);
    L16:
        r4 = r4 + 1;
        goto L8
    L17:
        ArrayList r1 = new ArrayList(r.w(r2, 10));
        Iterator r7 = r2.iterator();
    L19:
        if (r7.hasNext() == false) goto L21;
        Method r8 = (Method) r7.next();
        Intrinsics.d(r8, "it");
        Class<?> r10 = r8.getDeclaringClass();
        Intrinsics.d(r10, "it.declaringClass");
        r1.add(r10.getName());
        goto L19
    L21:
        Iterator r11 = r.S0(r1).iterator();
    L23:
        if (r11.hasNext() == false) goto L42;
        String r12 = (String) r11.next();
        Constructor<?> r13 = Class.forName(r12 + "$$SlyBinder").getDeclaredConstructor(new Class[]{Class.forName(r12), b.class});     // Catch: Exception -> L39
        Intrinsics.d(r13, "constructor");     // Catch: Exception -> L39
        r13.setAccessible(true);     // Catch: Exception -> L39
        b r14 = h;     // Catch: Exception -> L39
        Object r15 = r13.newInstance(new Object[]{r9, r14});     // Catch: Exception -> L39
        if ((r15 instanceof InterfaceC2842b) == false) goto L38;
        monitor-enter(r9);     // Catch: Exception -> L39
        ConcurrentHashMap<Object, ArrayList<InterfaceC2842b>> r16 = f;     // Catch: Throwable -> L35
        ArrayList r17 = r16.get(r9);     // Catch: Throwable -> L35
        if (r17 != null) goto L32;
        r17 = new ArrayList();     // Catch: Throwable -> L35
    L32:
        r17.add(r15);     // Catch: Throwable -> L35
        Intrinsics.d(r17, "it");     // Catch: Throwable -> L35
        r16.put(r9, (ArrayList<InterfaceC2842b>) r17);     // Catch: Throwable -> L35
        Unit r18 = Unit.a;     // Catch: Throwable -> L35
        monitor-exit(r9);     // Catch: Exception -> L39
        r14.b((InterfaceC2842b) r15);     // Catch: Exception -> L39
        goto L23
    L35:
        th = move-exception;
        throw th;     // Catch: Exception -> L39
    L38:
        return false;
    L39:
        e = move-exception;
        Log.e("SlyBridge", r9 + " subscribe sly fail, the reason is " + e.getMessage());
        return false;
    L42:
        return true;
    }

    public final boolean e(@NotNull Object r5) {
        Intrinsics.g(r5, "observer");
        ConcurrentHashMap<Object, ArrayList<InterfaceC2842b>> r0 = f;
        if (r0.get(r5) == null) goto L19;
        ArrayList<InterfaceC2842b> r1 = r0.remove(r5);
        if (r1 == null) goto L17;
        monitor-enter(r5);
        Iterator<T> r2 = r1.iterator();     // Catch: Throwable -> L14
    L9:
        if (r2.hasNext() == false) goto L11;
        InterfaceC2842b r3 = (InterfaceC2842b) r2.next();     // Catch: Throwable -> L14
        h.f(r3);     // Catch: Throwable -> L14
        goto L9
    L11:
        r1.clear();     // Catch: Throwable -> L14
        Unit r4 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r5);
        return true;
    L14:
        th = move-exception;
        throw th;
    L17:
        return true;
    L19:
        return false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NotNull Message r2) {
        Intrinsics.g(r2, RemoteMessageConst.MessageBody.MSG);
        return true;
    }
}
