package com.yy.hiyo.im.session.guide;

import android.view.View;
import android.view.ViewGroup;
import com.yy.base.utils.d1;
import com.yy.hiyo.im.session.i;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class SessionOperateGuideHandler implements b {

    @NotNull
    private final ViewGroup a;

    @NotNull
    private final View b;
    private boolean c;

    @NotNull
    private final j d;

    @NotNull
    private final j e;

    public SessionOperateGuideHandler(@NotNull ViewGroup r2, @NotNull View r3) {
        Intrinsics.checkNotNullParameter(r2, "baseLayer");
        Intrinsics.checkNotNullParameter(r3, "itemView");
        this.a = r2;
        this.b = r3;
        LazyThreadSafetyMode r4 = LazyThreadSafetyMode.NONE;
        this.d = k.a(r4, new SessionOperateGuideHandler$guideView$2(this));
        this.e = k.a(r4, SessionOperateGuideHandler$layoutParams$2.INSTANCE);
    }

    public static final /* synthetic */ View b(SessionOperateGuideHandler r0) {
        return r0.b;
    }

    private final SessionOperateGuideView c() {
        return (SessionOperateGuideView) this.d.getValue();
    }

    private final ViewGroup.LayoutParams d() {
        return (ViewGroup.LayoutParams) this.e.getValue();
    }

    private final boolean e() {
        return false;
    }

    @Override // com.yy.hiyo.im.session.guide.b
    public void a() {
        if (c().getParent() == null) goto L6;
        this.a.removeView(c());
        return;
    }

    public final void f() {
        if (c().getParent() == null) goto L6;
        this.a.removeView(c());
        return;
    }

    public final void g() {
        if (e() == true) goto L6;
        return;
    L6:
        if (c().getParent() != null) goto L8;
        this.a.addView(c(), d());
    L8:
        c().mc(this.b);
        c().setOnGuideCallback(this);
        d1.u("key_had_shown_im_operate_guide", true);
        this.c = true;
        i.a.e();
    }
}
