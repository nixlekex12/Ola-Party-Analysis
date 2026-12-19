package com.yy.base.download.pause;

import com.yy.base.download.pause.strategy.PauseStrategy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class DownloadPauseManager {

    @NotNull
    public static final DownloadPauseManager a = null;

    @NotNull
    private static final CopyOnWriteArrayList<a> b = null;

    @NotNull
    private static final CopyOnWriteArraySet<f> c = null;

    @NotNull
    private static final e d = null;

    @NotNull
    private static List<DownloadPauseConfig> e;

    static {
        a = new DownloadPauseManager();
        b = new CopyOnWriteArrayList();
        c = new CopyOnWriteArraySet();
        d = new e();
        e = r.m();
    }

    private DownloadPauseManager() {
    }

    public static /* synthetic */ void a(Ref$ObjectRef r0) {
        f(r0);
    }

    private final void d(Function1<? super a, Unit> r4) {
        Iterator<T> r0 = b.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        a r1 = (a) r0.next();
        if (r1.e() == true) goto L7;
        Intrinsics.checkNotNullExpressionValue(r1, "info");
        r4.invoke(r1);
        goto L4
    L7:
        b.remove(r1);
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void f(Ref$ObjectRef r1) {
        Intrinsics.checkNotNullParameter(r1, "$handler");
        ((a) r1.element).a();
    }

    public final void b(@NotNull PauseStrategy r2) {
        Intrinsics.checkNotNullParameter(r2, "strategy");
        c(r2, null);
    }

    public final void c(@NotNull PauseStrategy r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r4, "strategy");
        m.l("DownloadPauseManager", "pause strategy: %s, extend: %s", new Object[]{r4, r5});
        final f r0 = new f(r4, r5);
        c.add(r0);
        d(new DownloadPauseManager$pause$1(r0));
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, com.yy.base.download.pause.a] */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, com.yy.base.download.pause.a, java.lang.Object] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NotNull
    public final c e(@NotNull d r6) {
        Intrinsics.checkNotNullParameter(r6, "listener");
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        Iterator<a> r1 = b.iterator();
    L4:
        if (r1.hasNext() == false) goto L12;
        a r2 = r1.next();
        if (r2.e() == true) goto L7;
        if (r2.b(r6) == false) goto L4;
        m.d("DownloadPauseManager", "register duplication pause %s", new Object[]{r6});
        r0.element = r2;
        goto L12
    L7:
        b.remove(r2);
    L12:
        if (r0.element != 0) goto L14;
        ?? r3 = new a(d, e, r6);
        r0.element = r3;
        r3.d(c);
        b.add((a) r0.element);
    L14:
        u.X(new b(r0), 100);
        return (c) r0.element;
    }

    public final void g(@NotNull PauseStrategy r2) {
        Intrinsics.checkNotNullParameter(r2, "strategy");
        h(r2, null);
    }

    public final void h(@NotNull PauseStrategy r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r4, "strategy");
        m.l("DownloadPauseManager", "restart strategy: %s, extend: %s", new Object[]{r4, r5});
        final f r0 = new f(r4, r5);
        c.remove(r0);
        d(new DownloadPauseManager$restart$1(r0));
    }

    public final void i(@NotNull final PauseStrategy r4) {
        Intrinsics.checkNotNullParameter(r4, "strategy");
        m.l("DownloadPauseManager", "restartForce strategy: %s", new Object[]{r4});
        Iterator<T> r0 = c.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        f r1 = (f) r0.next();
        if (r1.a() != r4) goto L4;
        c.remove(r1);
        goto L4
    L8:
        d(new DownloadPauseManager$restartForce$2(r4));
    }

    public final void j(@NotNull List<DownloadPauseConfig> r2) {
        Intrinsics.checkNotNullParameter(r2, "configList");
        e = r2;
    }

    public final void k(@NotNull String r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        l(r2, r3, false);
    }

    public final void l(@NotNull String r4, @Nullable Object r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r4, "key");
        m.l("DownloadPauseManager", "setStateInfo key: " + r4 + ", value: " + r5 + ", notify: " + r6, new Object[0]);
        d.e(r4, r5);
        if (r6 == false) goto L8;
        Iterator<T> r7 = b.iterator();
    L6:
        if (r7.hasNext() == false) goto L10;
        ((a) r7.next()).f();
        goto L6
    L10:
        return;
    }
}
