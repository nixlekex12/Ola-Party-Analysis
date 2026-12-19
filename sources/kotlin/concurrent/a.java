package kotlin.concurrent;

import com.yy.base.taskexecutor.hook.f;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@JvmName
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: kotlin.concurrent.a$a, reason: collision with other inner class name */
    public static final class C2789a extends Thread {
        final /* synthetic */ Function0<Unit> a;

        C2789a(Function0<Unit> r1) {
            this.a = r1;
            super("\u200bkotlin.concurrent.ThreadsKt$thread$thread$1");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.a.invoke();
        }
    }

    @NotNull
    public static final Thread a(boolean r1, boolean r2, @Nullable ClassLoader r3, @Nullable String r4, int r5, @NotNull Function0<Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "block");
        C2789a r0 = new C2789a(r6);
        if (r2 == false) goto L5;
        r0.setDaemon(true);
    L5:
        if (r5 <= 0) goto L8;
        r0.setPriority(r5);
    L8:
        if (r4 == null) goto L10;
        r0.setName(f.f(r4, "\u200bkotlin.concurrent.ThreadsKt"));
    L10:
        if (r3 == null) goto L12;
        r0.setContextClassLoader(r3);
    L12:
        if (r1 == false) goto L14;
        f.h(r0, "\u200bkotlin.concurrent.ThreadsKt").start();
    L14:
        return r0;
    }

    public static /* synthetic */ Thread b(boolean r6, boolean r7, ClassLoader r8, String r9, int r10, Function0 r11, int r12, Object r13) {
        if ((r12 & 1) == 0) goto L5;
        boolean r0 = true;
    L7:
        if ((r12 & 2) == 0) goto L9;
        boolean r1 = false;
    L11:
        if ((r12 & 4) == 0) goto L13;
        ClassLoader r2 = null;
    L15:
        if ((r12 & 8) == 0) goto L17;
        String r3 = null;
    L19:
        if ((r12 & 16) == 0) goto L21;
        int r4 = -1;
    L23:
        return a(r0, r1, r2, r3, r4, r11);
    L21:
        r4 = r10;
        goto L23
    L17:
        r3 = r9;
        goto L19
    L13:
        r2 = r8;
        goto L15
    L9:
        r1 = r7;
        goto L11
    L5:
        r0 = r6;
        goto L7
    }
}
