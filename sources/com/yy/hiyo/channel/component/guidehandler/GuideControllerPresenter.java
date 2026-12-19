package com.yy.hiyo.channel.component.guidehandler;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class GuideControllerPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a k = null;
    private boolean h;

    @NotNull
    private final List<c> i;

    @NotNull
    private final GuideControllerPresenter$finishCallback$1 j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.yy.hiyo.channel.component.guidehandler.GuideControllerPresenter$finishCallback$1] */
    public GuideControllerPresenter() {
        this.i = new ArrayList();
        this.j = new GuideControllerPresenter$finishCallback$1(this);
    }

    public static /* synthetic */ void jf(GuideControllerPresenter r0) {
        lf(r0);
    }

    private static final void lf(GuideControllerPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.mf();
    }

    public final synchronized void kf(@NotNull c r4, @NotNull Function0<Unit> r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "run");     // Catch: Throwable -> L9
        Intrinsics.checkNotNullParameter(r5, "f");     // Catch: Throwable -> L9
        m.l("GuideControllerPresenter", "addToRunList :" + r4.Ud(), new Object[0]);     // Catch: Throwable -> L9
        if (this.i.contains(r4) == true) goto L6;
        r4.Ke(r5);     // Catch: Throwable -> L9
        this.i.add(r4);     // Catch: Throwable -> L9
    L6:
        u.X(new com.yy.hiyo.channel.component.guidehandler.a(this), 200);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final synchronized void mf() {
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L4:
        if (isDestroyed() == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        GuideLevelData[] r0 = GuideLevelData.values();     // Catch: Throwable -> L26
        int r1 = r0.length;     // Catch: Throwable -> L26
        int r3 = 0;
    L8:
        if (r3 >= r1) goto L23;
        GuideLevelData r4 = r0[r3];     // Catch: Throwable -> L26
        if (this.h == true) goto L24;
        if (this.i.isEmpty() == true) goto L24;
        if (this.h == true) goto L22;
        Iterator<T> r5 = this.i.iterator();     // Catch: Throwable -> L26
    L18:
        if (r5.hasNext() == false) goto L22;
        c r6 = (c) r5.next();     // Catch: Throwable -> L26
        if (r6.Ud() != r4) goto L18;
        this.h = true;     // Catch: Throwable -> L26
        r6.Ee(this.j);     // Catch: Throwable -> L26
        r6.Y9().invoke();     // Catch: Throwable -> L26
        m.l("GuideControllerPresenter", r6.Ud() + " start run", new Object[0]);     // Catch: Throwable -> L26
    L22:
        r3 = r3 + 1;     // Catch: Throwable -> L26
    L24:
        monitor-exit(this);
        return;
    L23:
        this.h = false;     // Catch: Throwable -> L26
        goto L24
    }

    @NotNull
    public final List<c> nf() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h = false;
        this.i.clear();
    }

    public final void pf(boolean r1) {
        this.h = r1;
    }
}
