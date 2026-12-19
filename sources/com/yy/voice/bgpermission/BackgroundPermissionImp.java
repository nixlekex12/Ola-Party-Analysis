package com.yy.voice.bgpermission;

import android.os.Build;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.framework.core.t;
import com.yy.framework.core.z;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class BackgroundPermissionImp implements com.yy.hiyo.voice.base.bgpermission.b {
    private boolean a;
    private boolean b;
    private boolean c;

    @NotNull
    private final CopyOnWriteArrayList<e> d;

    @NotNull
    private final j f;

    public BackgroundPermissionImp() {
        this.a = true;
        this.d = new CopyOnWriteArrayList();
        this.f = k.b(new BackgroundPermissionImp$notifyListener$2(this));
        z.i().p(com.yy.framework.core.e.e, f());
    }

    public static /* synthetic */ boolean b(Function1 r0, Object r1) {
        return t(r0, r1);
    }

    private final boolean c() {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        return true;
    L5:
        return false;
    }

    public static final /* synthetic */ void d(BackgroundPermissionImp r0, boolean r1) {
        r0.p(r1);
    }

    private final void e() {
        if (n() == false) goto L8;
        this.c = false;
        e r1 = (e) r.v0(this.d);
        if (r1 == null) goto L9;
        m.l("BackgroundPermissionImp", "onForeground start top: " + r1, new Object[0]);
        q(r1, true);
        return;
    L9:
        return;
    }

    private final t f() {
        return (t) this.f.getValue();
    }

    private final boolean h() {
        if (this.b == false) goto L6;
        return true;
    L6:
        boolean r0 = com.yy.appbase.permission.helper.e.z(g.c);
        this.b = r0;
        return r0;
    }

    private final boolean i() {
        return !this.d.isEmpty();
    }

    private final boolean l() {
        if (c() == true) goto L5;
    L7:
        return false;
    L5:
        if (h() == false) goto L7;
        return true;
    }

    private final boolean n() {
        if (i() == true) goto L5;
    L9:
        return false;
    L5:
        if (this.c == false) goto L9;
        if (l() == false) goto L9;
        return true;
    }

    private final void p(boolean r4) {
        m.l("BackgroundPermissionImp", "onForegroundChanged foreground " + r4 + ", isForeground: " + this.a + ",, isStarting: " + i(), new Object[0]);
        boolean r0 = this.a;
        this.a = r4;
        if (r4 == false) goto L7;
        if (r0 == true) goto L8;
        e();
        return;
    L8:
        return;
    }

    private final void q(e r10, boolean r11) {
        m.l("BackgroundPermissionImp", "startForegroundService isForeground: " + this.a + ", microPhone: " + r11 + ", info: " + r10, new Object[0]);
        BackgroundPermissionService.a.a(r10.a(), r10.c(), r10.b(), r11, true);
    }

    private final void s(final e r5) {
        m.l("BackgroundPermissionImp", "stopForegroundService isForeground: " + this.a + ", info: " + r5, new Object[0]);
        r.H(this.d, new BackgroundPermissionImp$stopForegroundService$1(r5));
        if (this.d.isEmpty() == false) goto L5;
        BackgroundPermissionService.a.b(r5.a());
        return;
    L5:
        e r6 = (e) r.t0(this.d);
        m.l("BackgroundPermissionImp", "stopForegroundService resume top: " + r6, new Object[0]);
        Intrinsics.checkNotNullExpressionValue(r6, "top");
        q(r6, l());
    }

    private static final boolean t(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        return ((Boolean) r1.invoke(r2)).booleanValue();
    }

    @Override // com.yy.hiyo.voice.base.bgpermission.b
    public boolean Nc(final int r6) {
        if (c() == true) goto L6;
        return false;
    L6:
        if (this.d.isEmpty() == false) goto L8;
        return false;
    L8:
        e r0 = (e) r.t0(this.d);
        CopyOnWriteArrayList<e> r2 = this.d;
        final Function1<e, Boolean> r3 = new BackgroundPermissionImp$stopService$1(r6);
        a.a(r2, new b(r3));
        m.l("BackgroundPermissionImp", "stopService scene: " + r6 + ", last: " + r0, new Object[0]);
        if (r0.a() != r6) goto L13;
        Intrinsics.checkNotNullExpressionValue(r0, "last");
        s(r0);
        return true;
    L13:
        return true;
    }

    @Override // com.yy.hiyo.voice.base.bgpermission.b
    public boolean pz(int r7, @NotNull String r8, @Nullable String r9) {
        Intrinsics.checkNotNullParameter(r8, "title");
        if (c() == true) goto L5;
        return false;
    L5:
        e r0 = new e(r7, r8, r9);
        CopyOnWriteArrayList<e> r10 = this.d;
        ListIterator<e> r11 = r10.listIterator(r10.size());
    L7:
        if (r11.hasPrevious() == false) goto L14;
        e r12 = r11.previous();
        if (r12.a() != r7) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L7;
    L15:
        e r13 = r12;
        if (Intrinsics.c(r0, r13) == false) goto L20;
        m.l("BackgroundPermissionImp", "startService start duplicate info: " + r0, new Object[0]);
        return true;
    L20:
        if (r13 == null) goto L27;
        int r4 = this.d.lastIndexOf(r13);
        if (r4 < 0) goto L27;
        if (r4 >= (this.d.size() - 1)) goto L27;
        this.d.add(r4, r0);
        this.d.remove(r13);
        m.l("BackgroundPermissionImp", "startService replace index: " + r4 + ", old: " + r13 + ", info: " + r0, new Object[0]);
        return true;
    L27:
        m.l("BackgroundPermissionImp", "startService old: " + r13 + ", info: " + r0, new Object[0]);
        this.d.remove(r13);
        this.d.add(r0);
        boolean r14 = l();
        if (r14 == false) goto L31;
        q(r0, r14);
    L33:
        return true;
    L31:
        if (this.b == true) goto L33;
        this.c = true;
        goto L33
    L11:
        r3 = false;
        goto L12
    L14:
        r12 = null;
        goto L15
    }
}
