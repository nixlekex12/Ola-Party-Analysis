package com.yy.hiyo.mixmodule.minilist;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.f;
import com.yy.hiyo.mixmodule.minilist.ui.MiniEntranceView;
import com.yy.hiyo.mixmodule.minilist.ui.MiniListView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends k implements b {

    @NotNull
    public static final a k = null;
    private boolean a;

    @Nullable
    private YYFrameLayout b;

    @Nullable
    private com.yy.hiyo.mixmodule.minilist.a c;

    @Nullable
    private final Context d;

    @Nullable
    private com.yy.hiyo.mixmodule.minilist.a f;

    @Nullable
    private com.yy.hiyo.mixmodule.minilist.a g;

    @NotNull
    private SparseArray<com.yy.hiyo.mixmodule.minilist.bean.a> h;
    private int i;
    private int j;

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

    public c(@Nullable m r2) {
        super(r2);
        this.a = true;
        if (r2 == null) goto L5;
        Context r3 = r2.getContext();
    L6:
        this.d = r3;
        this.h = new SparseArray();
        this.i = w0.i();
        this.j = -(w0.f() - w0.d(275.0f));
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void AO(int r6, boolean r7) {
        if (this.h.size() <= 0) goto L25;
        View r0 = xO(r6);
        int r1 = 0;
        if (r0 == null) goto L9;
        com.yy.base.logger.m.l("MiniListManager", "removeView remove " + r6, new Object[0]);
        com.yy.hiyo.mixmodule.minilist.a r2 = this.c;
        if (r2 == null) goto L9;
        r2.Q(r0);
    L9:
        if (r7 == false) goto L15;
        com.yy.hiyo.mixmodule.minilist.bean.a r8 = this.h.get(r6);
        if (r8 == null) goto L15;
        com.yy.hiyo.mixmodule.base.minilist.a r9 = r8.b();
        if (r9 == null) goto L15;
        r9.a();
    L15:
        this.h.remove(r6);
        if (this.h.size() >= 2) goto L30;
        this.a = true;
        CO();
        int r10 = this.h.size();
    L18:
        if (r1 >= r10) goto L31;
        com.yy.hiyo.mixmodule.minilist.bean.a r11 = this.h.valueAt(r1);
        if (r11 == null) goto L24;
        com.yy.hiyo.mixmodule.base.minilist.a r12 = r11.b();
        if (r12 == null) goto L24;
        r12.onHidden();
    L24:
        r1 = r1 + 1;
        goto L18
    L31:
        return;
    L30:
        return;
    }

    static /* synthetic */ void BO(c r0, int r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.AO(r1, r2);
    }

    private final void CO() {
        com.yy.base.logger.m.l("MiniListManager", "removeAllViews", new Object[0]);
        YYFrameLayout r0 = this.b;
        if (r0 == null) goto L5;
        r0.removeAllViews();
    L5:
        this.f = null;
        this.g = null;
    }

    private final ViewGroup tO() {
        if (this.b != null) goto L9;
        this.b = new YYFrameLayout(this.d);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);
        r0.gravity = 8388611;
        YYFrameLayout r1 = this.b;
        if (r1 == null) goto L8;
        r1.setLayoutParams(r0);
    L8:
        getEnvironment().k2().a(this.b);
    L9:
        YYFrameLayout r2 = this.b;
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");
        return r2;
    }

    private final com.yy.hiyo.mixmodule.minilist.a uO() {
        if (this.f != null) goto L10;
        Context r0 = this.d;
        if (r0 == null) goto L7;
        MiniEntranceView r1 = new MiniEntranceView(r0, this, this.i, this.j);
    L8:
        this.f = r1;
        goto L10
    L7:
        r1 = null;
    L10:
        return this.f;
    }

    private final com.yy.hiyo.mixmodule.minilist.a vO() {
        if (this.g != null) goto L10;
        Context r0 = this.d;
        if (r0 == null) goto L7;
        MiniListView r1 = new MiniListView(r0, this, this.i, this.j);
    L8:
        this.g = r1;
        goto L10
    L7:
        r1 = null;
    L10:
        return this.g;
    }

    private final int wO(int r3) {
        if ((r3 & 8) != 8) goto L6;
        return 8;
    L6:
        if ((r3 & 16) != 16) goto L8;
        return 16;
    L8:
        return 0;
    }

    private final View xO(int r2) {
        com.yy.hiyo.mixmodule.minilist.bean.a r3 = this.h.get(r2);
        if (r3 == null) goto L11;
        com.yy.hiyo.mixmodule.base.minilist.a r4 = r3.b();
        if (r4 != null) goto L7;
        return null;
    L7:
        if (this.a == false) goto L10;
        return r4.b();
    L10:
        return r4.c();
    L11:
        return null;
    }

    private final void yO() {
        if (this.a == false) goto L5;
        com.yy.hiyo.mixmodule.minilist.a r0 = uO();
    L6:
        this.c = r0;
        if (tO().getChildCount() != 0) goto L14;
        ViewGroup r1 = tO();
        com.yy.hiyo.mixmodule.minilist.a r2 = this.c;
        if (r2 == null) goto L11;
        ViewGroup r3 = r2.mo788getContainer();
    L12:
        r1.addView(r3);
        return;
    L11:
        r3 = null;
        goto L12
    L14:
        return;
    L5:
        r0 = vO();
        goto L6
    }

    private final void zO(int r5, boolean r6) {
        yO();
        View r0 = xO(r5);
        if (r0 == null) goto L13;
        com.yy.base.logger.m.l("MiniListManager", "realAddView add " + r5 + " isChange = " + r6, new Object[0]);
        com.yy.hiyo.mixmodule.minilist.a r1 = this.c;
        if (r1 == null) goto L7;
        r1.b(r0);
    L7:
        if (r6 == true) goto L15;
        com.yy.hiyo.mixmodule.minilist.bean.a r7 = this.h.get(r5);
        if (r7 == null) goto L16;
        com.yy.hiyo.mixmodule.base.minilist.a r8 = r7.b();
        if (r8 == null) goto L17;
        r8.onShow();
        return;
    L17:
        return;
    L16:
        return;
    L15:
        return;
    L13:
        BO(this, r5, false, 2, null);
    }

    @Override // com.yy.hiyo.mixmodule.minilist.b
    public void LC(int r1, int r2) {
        this.i = r1;
        this.j = r2;
    }

    public final void V7(boolean r4) {
        this.a = r4;
        CO();
        if (this.h.size() < 2) goto L7;
        int r5 = 0;
        int r0 = this.h.size();
    L5:
        if (r5 >= r0) goto L9;
        zO(this.h.keyAt(r5), true);
        r5 = r5 + 1;
        goto L5
    L9:
        return;
    }

    @Override // com.yy.framework.core.b
    public void destroy() {
        super.destroy();
        CO();
        if (this.b == null) goto L11;
        m r0 = getEnvironment();
        if (r0 == null) goto L9;
        f r1 = r0.k2();
        if (r1 == null) goto L9;
        r1.t(this.b);
    L9:
        this.b = null;
        return;
    }

    public final void es(int r7, @NotNull com.yy.hiyo.mixmodule.base.minilist.a r8) {
        Intrinsics.checkNotNullParameter(r8, "listener");
        int r0 = wO(r7);
        if (r0 != 0) goto L6;
        com.yy.base.logger.m.l("MiniListManager", "addView return type = " + r0, new Object[0]);
        return;
    L6:
        com.yy.hiyo.mixmodule.minilist.bean.a r3 = this.h.get(r0);
        if (r3 != null) goto L9;
    L16:
        this.h.put(r0, new com.yy.hiyo.mixmodule.minilist.bean.a(r7, r8));
        if (this.h.size() != 2) goto L22;
        int r9 = this.h.size();
        int r10 = 0;
    L19:
        if (r10 >= r9) goto L28;
        zO(this.h.keyAt(r10), false);
        r10 = r10 + 1;
        goto L19
    L28:
        return;
    L22:
        if (this.h.size() <= 2) goto L24;
        zO(r0, false);
        return;
    L24:
        r8.onHidden();
        com.yy.base.logger.m.l("MiniListManager", "realAddView size " + this.h.size(), new Object[0]);
        return;
    L9:
        if (r3.a() == r7) goto L12;
        AO(r0, true);
        goto L16
    L12:
        if (this.h.size() >= 2) goto L14;
        r8.onHidden();
    L14:
        com.yy.base.logger.m.l("MiniListManager", "addView already add id = " + r7, new Object[0]);
    }

    @Override // com.yy.hiyo.mixmodule.minilist.b
    public void p4() {
        V7(!this.a);
    }

    public final void yJ(int r5) {
        int r0 = wO(r5);
        com.yy.hiyo.mixmodule.minilist.bean.a r1 = this.h.get(r0);
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.a() != r5) goto L7;
        boolean r6 = true;
    L9:
        if (r6 == true) goto L12;
        r1 = null;
    L12:
        if (r1 == null) goto L16;
        BO(this, r0, false, 2, null);
        return;
    L16:
        return;
    L7:
        r6 = false;
        goto L9
    }
}
