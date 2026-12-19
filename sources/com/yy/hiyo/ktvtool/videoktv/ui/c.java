package com.yy.hiyo.ktvtool.videoktv.ui;

import android.content.Context;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.ktvtool.videoktv.VideoKTVPanelManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c extends YYConstraintLayout implements VideoKTVPanelManager.b {

    @NotNull
    public static final a h = null;
    private boolean d;

    @NotNull
    private final Runnable f;

    @NotNull
    private final Runnable g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public c(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.f = new com.yy.hiyo.ktvtool.videoktv.ui.a(this);
        this.g = new b(this);
    }

    public static /* synthetic */ void r3(c r0) {
        v3(r0);
    }

    public static /* synthetic */ void s3(c r0) {
        t3(r0);
    }

    private static final void t3(c r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.d = false;
        u.Z(r2.g);
        u.X(r2.g, 1200);
    }

    private static final void v3(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.d == true) goto L6;
        r1.u3();
        return;
    }

    protected final void B3() {
        if (this.d == true) goto L6;
        this.d = true;
        u.X(this.f, 800);
        return;
    }

    protected final boolean getHasCancle() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected final void setHasCancle(boolean r1) {
        this.d = r1;
    }

    public abstract void u3();

    protected final boolean w3(int r2) {
        if (r2 != 7) goto L5;
    L12:
        return true;
    L5:
        if (r2 == 9) goto L12;
        if (r2 == 11) goto L12;
        if (r2 == 13) goto L12;
        return false;
    }

    protected final void y3() {
        u.Z(this.f);
        u.Z(this.g);
        this.d = false;
    }

    public abstract void z3(@NotNull com.yy.hiyo.ktvtool.videoktv.a r1);
}
