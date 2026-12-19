package com.yy.base.download.pause;

import com.yy.base.download.pause.strategy.PauseStrategy;
import com.yy.base.logger.m;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class a implements c {

    @NotNull
    private final e a;

    @NotNull
    private final List<DownloadPauseConfig> b;

    @NotNull
    private final Set<PauseStrategy> c;

    @NotNull
    private final SoftReference<d> d;

    @NotNull
    private final CopyOnWriteArraySet<f> e;

    public a(@NotNull e r2, @NotNull List<DownloadPauseConfig> r3, @NotNull d r4) {
        Intrinsics.checkNotNullParameter(r2, "stateInfo");
        Intrinsics.checkNotNullParameter(r3, "configList");
        Intrinsics.checkNotNullParameter(r4, "listener");
        this.a = r2;
        this.b = r3;
        this.c = r4.EK();
        this.d = new SoftReference(r4);
        this.e = new CopyOnWriteArraySet();
    }

    private final DownloadPauseConfig c(String r4) {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((DownloadPauseConfig) r1).getBusiness(), r4) == false) goto L4;
    L10:
        return (DownloadPauseConfig) r1;
    L8:
        r1 = null;
        goto L10
    }

    public final void a() {
        if (this.e.isEmpty() == false) goto L8;
        d r0 = this.d.get();
        m.l("DownloadPauseManager", "check onDownloadRestart listener: %s ", new Object[]{r0});
        if (r0 == null) goto L9;
        r0.Wc();
        return;
    L9:
        return;
    }

    public final boolean b(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        return Intrinsics.c(this.d.get(), r2);
    }

    public final void d(@NotNull Set<f> r4) {
        Intrinsics.checkNotNullParameter(r4, "set");
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        f r0 = (f) r5.next();
        if (this.c.contains(r0.a()) == false) goto L4;
        this.e.add(r0);
        goto L4
    }

    @Override // com.yy.base.download.pause.c
    public boolean d0() {
        d r0 = this.d.get();
        if (r0 == null) goto L38;
        DownloadPauseConfig r1 = c(r0.FJ().getKey());
        if (r1 == null) goto L38;
        if (r1.getOnlyChannel() == false) goto L18;
        String r3 = this.a.a();
        if (r3 != null) goto L11;
    L14:
        boolean r4 = true;
    L15:
        if (r4 == false) goto L18;
    L19:
        boolean r5 = false;
    L36:
        if (r5 == true) goto L39;
        m.l("DownloadPauseManager", "isPause stateInfo: " + this.a + ", config: " + r1, new Object[0]);
    L39:
        if (r5 == true) goto L41;
        return true;
    L41:
        if (this.e.isEmpty() == false) goto L46;
        return false;
    L46:
        return true;
    L11:
        if (r3.length() == 0) goto L14;
        r4 = false;
    L18:
        if (r.Y(r1.getBlackCid(), this.a.a()) == true) goto L19;
        if (r.Y(r1.getBlackPluginType(), this.a.d()) == true) goto L19;
        if (r.Y(r1.getBlackGid(), this.a.c()) == true) goto L19;
        if (this.a.b() == null) goto L35;
        Long r6 = this.a.b();
        if (r6 == null) goto L31;
        long r7 = r6.longValue();
    L33:
        if (r7 >= r1.getAfterJoinChannel()) goto L35;
    L31:
        r7 = 0;
    L35:
        r5 = true;
    L38:
        r5 = true;
        goto L39
    }

    public final boolean e() {
        if (this.d.get() != null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.base.download.pause.c
    @NotNull
    public e e0() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        d r0 = this.d.get();
        if (r0 == null) goto L11;
        Object r2 = null;
        if ((r4 instanceof SoftReference) == false) goto L7;
        SoftReference r5 = (SoftReference) r4;
    L8:
        if (r5 == null) goto L13;
        r2 = r5.get();
    L13:
        return r0.equals(r2);
    L7:
        r5 = null;
        goto L8
    L11:
        return true;
    }

    public final void f() {
        if (d0() == true) goto L8;
        d r0 = this.d.get();
        if (r0 == null) goto L9;
        r0.Wc();
        return;
    L9:
        return;
    }

    public final void g(@NotNull f r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        if (this.c.contains(r4.a()) == false) goto L12;
        boolean r0 = this.e.isEmpty();
        if (this.e.contains(r4) == true) goto L13;
        this.e.add(r4);
        if (r0 == false) goto L14;
        d r1 = this.d.get();
        m.l("DownloadPauseManager", "onPause listener: %s ; %s", new Object[]{r1, r4});
        if (r1 == null) goto L15;
        r1.Ml();
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    public final void h(@NotNull f r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        if (this.c.contains(r5.a()) == true) goto L5;
        return;
    L5:
        if ((!this.e.isEmpty()) == true) goto L7;
    L11:
        boolean r0 = false;
    L12:
        if (r0 == false) goto L18;
        d r1 = this.d.get();
        m.l("DownloadPauseManager", "onRestart listener: %s,  info: %s", new Object[]{r1, r5});
        if (r1 == null) goto L19;
        r1.Wc();
        return;
    L19:
        return;
    L18:
        return;
    L7:
        if (this.e.remove(r5) == false) goto L11;
        if (this.e.isEmpty() == false) goto L11;
        r0 = true;
        goto L12
    }

    public int hashCode() {
        d r0 = this.d.get();
        if (r0 != null) goto L7;
        return 23;
    L7:
        return r0.hashCode();
    }

    public final void i(@NotNull PauseStrategy r4) {
        Intrinsics.checkNotNullParameter(r4, "strategy");
        if (this.c.contains(r4) == false) goto L8;
        this.e.clear();
        d r0 = this.d.get();
        m.l("DownloadPauseManager", "restartForce listener: %s, strategy: %s", new Object[]{r0, r4});
        if (r0 == null) goto L9;
        r0.Wc();
        return;
    L9:
        return;
    }
}
