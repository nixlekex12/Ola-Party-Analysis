package com.yy.im.chatpanel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.panel.IPanelView;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.v;
import com.yy.hiyo.im.r;
import com.yy.hiyo.im.s;
import java.util.Iterator;
import java.util.Stack;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends YYFrameLayout implements com.yy.appbase.ui.panel.b {

    @NotNull
    private final s a;

    @NotNull
    private IPanelView b;

    @NotNull
    private final Stack<IPanelView> c;

    @Nullable
    private Function0<Unit> d;

    @JvmOverloads
    public c(@NotNull Context r4, @NotNull s r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        super(r4);
        this.a = r5;
        this.b = ((com.yy.hiyo.im.session.base.a) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.a.class)).c0(this);
        Stack<IPanelView> r6 = new Stack();
        this.c = r6;
        addView(this.b.getView(), new FrameLayout.LayoutParams(-1, -1));
        r6.add(this.b);
        if (r5.c() != IPanelView.Type.FAMILY) goto L11;
        Pair r7 = new Pair(this, r5.a());
        Object r8 = v.r().m(com.yy.appbase.a.d.p1, r7);
        if ((r8 instanceof IPanelView) == false) goto L7;
        IPanelView r9 = (IPanelView) r8;
    L8:
        if (r9 == null) goto L12;
        gc(r9);
        return;
    L12:
        return;
    L7:
        r9 = null;
        goto L8
    }

    private final void gc(IPanelView r4) {
        View r0 = r4.getView();
        if (r0.getParent() != null) goto L5;
    L13:
        addView(r4.getView(), new FrameLayout.LayoutParams(-1, -1));
        this.c.peek().onHide();
        this.c.add(r4);
        r4.onShow();
        return;
    L5:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L13;
        throw e;
    }

    @Override // com.yy.appbase.ui.panel.b
    public void J3(long r3) {
        if (this.c.peek().getType() != IPanelView.Type.IM) goto L6;
        m.w("PanelStack", "toImPanel, curPage is im", new Object[0]);
        return;
    L6:
        IPanelView r4 = ((r) ServiceManagerProxy.getService(r.class)).pj(r3, this);
        if (r4 == null) goto L10;
        gc(r4);
        return;
    }

    @Override // com.yy.appbase.ui.panel.b
    public void U1(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "fid");
        Pair r4 = new Pair(this, this.a.a());
        Object r5 = v.r().m(com.yy.appbase.a.d.p1, r4);
        if ((r5 instanceof IPanelView) == false) goto L5;
        IPanelView r6 = (IPanelView) r5;
    L6:
        if (r6 == null) goto L9;
        gc(r6);
        return;
    L9:
        return;
    L5:
        r6 = null;
        goto L6
    }

    public final boolean Y6() {
        if (this.c.peek().Y6() == false) goto L6;
        return true;
    L6:
        if (a8() == false) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // com.yy.appbase.ui.panel.b
    public boolean a8() {
        if (this.c.size() > 1) goto L6;
        return false;
    L6:
        IPanelView r0 = this.c.pop();
        IPanelView r2 = this.c.peek();
        removeView(r0.getView());
        r0.onHide();
        r0.onDetach();
        r2.onShow();
        return true;
    }

    @Nullable
    public final Function0<Unit> getDismissOperate() {
        return this.d;
    }

    @NotNull
    public final s getParam() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.appbase.ui.panel.b
    public void j() {
        Function0<Unit> r0 = this.d;
        if (r0 == null) goto L6;
        r0.invoke();
        return;
    }

    @Override // com.yy.appbase.ui.panel.b
    public void k1(int r3) {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 == null) goto L7;
        r0.height += r3;
        setLayoutParams(r0);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void onDetach() {
        Iterator<T> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((IPanelView) r0.next()).onDetach();
        goto L4
    }

    public final void onHide() {
        this.c.peek().onHide();
    }

    public final void onShow() {
        this.c.peek().onShow();
    }

    public final void setDismissOperate(@Nullable Function0<Unit> r1) {
        this.d = r1;
    }
}
