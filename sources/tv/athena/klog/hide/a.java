package tv.athena.klog.hide;

import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.ServiceRegister;
import tv.athena.core.axis.c;
import tv.athena.klog.api.IKLogFlush;
import tv.athena.klog.api.ILogConfig;
import tv.athena.klog.api.ILogService;
import tv.athena.klog.api.LogLevel;
import tv.athena.klog.hide.util.d;

/* JADX INFO: loaded from: classes12.dex */
@ServiceRegister(serviceInterface = ILogService.class)
@Metadata
public final class a implements ILogService, c {

    /* JADX INFO: renamed from: tv.athena.klog.hide.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2843a implements IKLogFlush {
        final /* synthetic */ AtomicBoolean a;
        final /* synthetic */ Thread b;

        C2843a(AtomicBoolean r1, Thread r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // tv.athena.klog.api.IKLogFlush
        public void callback(boolean r3) {
            this.a.compareAndSet(true, false);
            LockSupport.unpark(this.b);
        }
    }

    public a() {
    }

    @Override // tv.athena.klog.api.ILogService
    @Nullable
    public String catalog() {
        return tv.athena.klog.hide.impl.a.l.c();
    }

    @Override // tv.athena.klog.api.ILogService
    @NotNull
    public ILogConfig config() {
        return tv.athena.klog.hide.impl.a.l;
    }

    @Override // tv.athena.klog.api.ILogService
    @NotNull
    public File[] fileLogList() {
        String r1 = tv.athena.klog.hide.impl.a.l.c();
        if (r1 != null) goto L6;
        r1 = "";
    L6:
        File r0 = new File(r1);
        if (r0.exists() == true) goto L11;
        r0 = null;
    L11:
        if (r0 == null) goto L36;
        File[] r2 = r0.listFiles();
        if (r2 == null) goto L36;
        ArrayList r3 = new ArrayList();
        int r4 = r2.length;
        int r5 = 0;
    L15:
        boolean r6 = true;
        if (r5 >= r4) goto L27;
        File r7 = r2[r5];
        Intrinsics.d(r7, "it");
        String r8 = r7.getName();
        Intrinsics.d(r8, "it.name");
        if (h.y(r8, ".txt", false, 2, null) == true) goto L23;
        String r9 = r7.getName();
        Intrinsics.d(r9, "it.name");
        if (h.y(r9, ".zip", false, 2, null) == true) goto L23;
        r6 = false;
    L23:
        if (r6 == false) goto L25;
        r3.add(r7);
    L25:
        r5 = r5 + 1;
        goto L15
    L27:
        if ((!r3.isEmpty()) == false) goto L34;
        Object[] r10 = r3.toArray(new File[0]);
        if (r10 == null) goto L32;
        File[] r11 = (File[]) r10;
        Arrays.sort(r11, new d());
        return r11;
    L32:
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    L34:
        return new File[0];
    L36:
        return new File[0];
    }

    @Override // tv.athena.klog.api.ILogService
    @NotNull
    public File[] fileLogList(@NotNull String r17) {
        Intrinsics.g(r17, "processId");
        String r2 = tv.athena.klog.hide.impl.a.l.c();
        if (r2 != null) goto L6;
        r2 = "";
    L6:
        File r1 = new File(r2);
        if (r1.exists() == true) goto L11;
        r1 = null;
    L11:
        if (r1 == null) goto L38;
        File[] r3 = r1.listFiles();
        if (r3 == null) goto L38;
        ArrayList r4 = new ArrayList();
        int r5 = r3.length;
        int r6 = 0;
    L15:
        boolean r7 = true;
        if (r6 >= r5) goto L29;
        File r8 = r3[r6];
        Intrinsics.d(r8, "it");
        String r10 = r8.getName();
        Intrinsics.d(r10, "it.name");
        if (Intrinsics.c((String) h.J0(r10, new String[]{"__"}, false, 0, 6, null).get(0), r17) == false) goto L24;
        String r11 = r8.getName();
        Intrinsics.d(r11, "it.name");
        if (h.y(r11, ".txt", false, 2, null) == true) goto L25;
        String r12 = r8.getName();
        Intrinsics.d(r12, "it.name");
        if (h.y(r12, ".zip", false, 2, null) == false) goto L24;
    L25:
        if (r7 == false) goto L27;
        r4.add(r8);
    L27:
        r6 = r6 + 1;
    L24:
        r7 = false;
        goto L25
    L29:
        if ((!r4.isEmpty()) == false) goto L36;
        Object[] r0 = r4.toArray(new File[0]);
        if (r0 == null) goto L34;
        File[] r9 = (File[]) r0;
        Arrays.sort(r9, new d());
        return r9;
    L34:
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    L36:
        return new File[0];
    L38:
        return new File[0];
    }

    @Override // tv.athena.klog.api.ILogService
    @NotNull
    public File[] fileLogList(@NotNull Function1<? super File, Boolean> r8) {
        Intrinsics.g(r8, "predicate");
        String r1 = tv.athena.klog.hide.impl.a.l.c();
        if (r1 != null) goto L6;
        r1 = "";
    L6:
        File r0 = new File(r1);
        if (r0.exists() == true) goto L11;
        r0 = null;
    L11:
        if (r0 == null) goto L30;
        File[] r2 = r0.listFiles();
        if (r2 == null) goto L30;
        ArrayList r3 = new ArrayList();
        int r4 = r2.length;
        int r5 = 0;
    L15:
        if (r5 >= r4) goto L21;
        File r6 = r2[r5];
        if (r8.invoke(r6).booleanValue() == false) goto L19;
        r3.add(r6);
    L19:
        r5 = r5 + 1;
        goto L15
    L21:
        if ((!r3.isEmpty()) == false) goto L28;
        Object[] r9 = r3.toArray(new File[0]);
        if (r9 == null) goto L26;
        File[] r10 = (File[]) r9;
        Arrays.sort(r10, new d());
        return r10;
    L26:
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    L28:
        return new File[0];
    L30:
        return new File[0];
    }

    @Override // tv.athena.klog.api.ILogService
    public void flush() {
        tv.athena.klog.hide.writer.a.i.e();
    }

    @Override // tv.athena.klog.api.ILogService
    public void flush(@NotNull IKLogFlush r2) {
        Intrinsics.g(r2, "flushCallback");
        tv.athena.klog.hide.writer.a.i.f(r2);
    }

    @Override // tv.athena.klog.api.ILogService
    public void flushBlocking(long r4) {
        AtomicBoolean r0 = new AtomicBoolean(true);
        flush(new C2843a(r0, Thread.currentThread()));
        if (r0.get() == false) goto L6;
        LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(r4));
        return;
    }

    @Override // tv.athena.core.axis.c
    public void init() {
        Log.e("LogService", "------LogService init--------");
        tv.athena.klog.hide.impl.a.l.logCacheMaxSiz(104857600).logLevel(LogLevel.INSTANCE.getLEVEL_INFO()).singleLogMaxSize(4194304).processTag("KLog");
        tv.athena.klog.hide.util.c.c.f();
    }
}
