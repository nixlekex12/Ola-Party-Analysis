package com.duowan.sword.core;

import android.app.Activity;
import com.duowan.sword.plugin.SwordExecutor;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class f implements com.duowan.sword.plugin.d {

    @NotNull
    private final List<com.duowan.sword.plugin.h> a;

    @Nullable
    private Activity b;
    private boolean c;

    @NotNull
    private String d;

    @NotNull
    private String e;

    public f() {
        this.a = new ArrayList();
        this.d = "default";
        this.e = "default";
    }

    public static /* synthetic */ void e(f r0, com.duowan.sword.plugin.h r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void f(f r0, com.duowan.sword.plugin.h r1) {
        g(r0, r1);
    }

    private static final void g(f r1, com.duowan.sword.plugin.h r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$listener");
        r1.a.add(r2);
    }

    private static final void k(f r1, com.duowan.sword.plugin.h r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$listener");
        r1.a.remove(r2);
    }

    @Override // com.duowan.sword.plugin.d
    @NotNull
    public String a() {
        com.duowan.sword.utils.m r0 = com.duowan.sword.utils.m.a;
        t r1 = t.a;
        if (r0.a(r1.c()) == false) goto L6;
        return this.e;
    L6:
        return this.e + ":" + r1.c();
    }

    @Override // com.duowan.sword.plugin.d
    public void b(@NotNull final com.duowan.sword.plugin.h r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        SwordExecutor.a.k(new d(this, r3));
    }

    @Override // com.duowan.sword.plugin.d
    public void c(@NotNull final com.duowan.sword.plugin.h r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        SwordExecutor.a.k(new e(this, r3));
    }

    @Override // com.duowan.sword.plugin.d
    public boolean d() {
        return this.c;
    }

    @Nullable
    public Activity h() {
        return this.b;
    }

    public final void i(@NotNull Activity r5) {
        Intrinsics.checkNotNullParameter(r5, "activity");
        s.f("ForegroundManager", "notifyAppBackgrounded", new Object[0]);
        t.k = false;
        Iterator<com.duowan.sword.plugin.h> r1 = this.a.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next().a(r5.getApplicationContext(), false);
        goto L4
    }

    public final void j(@NotNull Activity r5) {
        Intrinsics.checkNotNullParameter(r5, "activity");
        String r0 = r5.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(r0, "activity.javaClass.name");
        this.e = r0;
        s.f("ForegroundManager", "notifyAppForegrounded", new Object[0]);
        t.k = true;
        Iterator<com.duowan.sword.plugin.h> r1 = this.a.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next().a(r5.getApplicationContext(), true);
        goto L4
    }

    public void l(boolean r1) {
        this.c = r1;
    }

    public void m(@Nullable Activity r1) {
        this.b = r1;
    }
}
