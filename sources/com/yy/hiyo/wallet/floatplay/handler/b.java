package com.yy.hiyo.wallet.floatplay.handler;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.floatplay.FloatPlayType;
import com.yy.hiyo.wallet.base.floatplay.FromSource;
import com.yy.hiyo.wallet.base.floatplay.PlayState;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public abstract class b implements f {

    @NotNull
    public static final a e = null;

    @NotNull
    private final ViewGroup a;

    @NotNull
    private final com.yy.hiyo.wallet.base.floatplay.a b;

    @NotNull
    private PlayState c;
    private boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public b(@NotNull ViewGroup r2, @NotNull com.yy.hiyo.wallet.base.floatplay.a r3) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r3, "startParam");
        this.a = r2;
        this.b = r3;
        this.c = PlayState.NONE;
        this.c = PlayState.START;
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.f
    public void a() {
        m.l("FloatPlayBaseHandler", "stopPlay %s", new Object[]{toString()});
        this.c = PlayState.STOP;
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.f
    public void b() {
        m.l("FloatPlayBaseHandler", "pausePlay %s", new Object[]{toString()});
        this.c = PlayState.PAUSE;
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.f
    @NotNull
    public String c() {
        return this.b.i();
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.f
    @NotNull
    public PlayState d() {
        return this.c;
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.f
    public void destroy() {
        m.l("FloatPlayBaseHandler", "destroy %s", new Object[]{toString()});
        ViewGroup r1 = this.a;
        if (r1.getParent() != null) goto L5;
    L13:
        this.c = PlayState.STOP;
        this.d = true;
        return;
    L5:
        if ((r1.getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r2 = r1.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r2).removeView(r1);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.f
    public boolean e() {
        return false;
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.f
    @NotNull
    public FromSource f() {
        return this.b.j();
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.f
    public void g() {
        m.l("FloatPlayBaseHandler", "resumePlay %s", new Object[]{toString()});
        this.c = PlayState.START;
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.f
    @NotNull
    public FloatPlayType getType() {
        return this.b.l();
    }

    @NotNull
    protected final ViewGroup h() {
        return this.a;
    }

    @NotNull
    protected final com.yy.hiyo.wallet.base.floatplay.a i() {
        return this.b;
    }

    protected final void j(@NotNull com.yy.hiyo.wallet.base.floatplay.a r6, @NotNull View r7) {
        Intrinsics.checkNotNullParameter(r6, "startParam");
        Intrinsics.checkNotNullParameter(r7, "rootView");
        ViewGroup.LayoutParams r0 = r7.getLayoutParams();
        if (r0 == null) goto L16;
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        if (TextUtils.isEmpty(r6.m()) == true) goto L8;
        r1.B = "w,1:" + r6.m();
    L8:
        if (r6.d() != 80) goto L11;
        r1.h = -1;
        r1.k = 0;
        ((ViewGroup.MarginLayoutParams) r1).bottomMargin = r6.g();
    L13:
        r7.setLayoutParams(r1);
        return;
    L11:
        if (r6.d() != 48) goto L13;
        r1.h = 0;
        r1.k = -1;
        ((ViewGroup.MarginLayoutParams) r1).topMargin = r6.g();
        goto L13
    L16:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    @NotNull
    public String toString() {
        return hashCode() + " playId: " + c() + ", state: " + d() + ", isDestroy: " + this.d;
    }
}
