package com.yy.hiyo.bbs.me;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.databinding.j2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class MeEntranceView extends YYFrameLayout {

    @NotNull
    public static final a f = null;

    @NotNull
    private final j2 a;

    @Nullable
    private ObjectAnimator b;

    @Nullable
    private Runnable c;
    private int d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public MeEntranceView(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        j2 r7 = j2.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, MeV…EntranceBinding::inflate)");
        this.a = r7;
        r7.b.setOnClickListener(new com.yy.hiyo.bbs.me.a(this));
        z.i().l(y.b(com.yy.appbase.notify.a.o0, r7.b));
        Runnable r8 = new b(this);
        this.c = r8;
        com.yy.base.taskexecutor.u.X(r8, 500);
        com.yy.hiyo.bbs.base.a r9 = com.yy.hiyo.bbs.base.a.a;
        if (this.d != 0) goto L10;
        int r10 = 2;
    L11:
        r9.w(r10, "");
        return;
    L10:
        r10 = 32;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r11 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r7 = j2.b(r11, this);
        goto L7
    }

    public MeEntranceView(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        j2 r7 = j2.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, MeV…EntranceBinding::inflate)");
        this.a = r7;
        r7.b.setOnClickListener(new com.yy.hiyo.bbs.me.a(this));
        z.i().l(y.b(com.yy.appbase.notify.a.o0, r7.b));
        Runnable r8 = new b(this);
        this.c = r8;
        com.yy.base.taskexecutor.u.X(r8, 500);
        com.yy.hiyo.bbs.base.a r9 = com.yy.hiyo.bbs.base.a.a;
        if (this.d != 0) goto L10;
        int r10 = 2;
    L11:
        r9.w(r10, "");
        return;
    L10:
        r10 = 32;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r11 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r7 = j2.b(r11, this);
        goto L7
    }

    public static /* synthetic */ void gc(MeEntranceView r0, View r1) {
        jc(r0, r1);
    }

    public static /* synthetic */ void hc(MeEntranceView r0) {
        lc(r0);
    }

    private static final void jc(MeEntranceView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (com.yy.base.utils.xml.a.e(500) == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("MeEntranceView", "initEntranceView onclick", new Object[0]);
        Bundle r5 = new Bundle();
        r5.putInt("click_from", 5);
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.v;
        r0.arg1 = 2;
        r0.arg2 = -1;
        r0.setData(r5);
        com.yy.framework.core.v.r().v(r0);
        if (r3.d != 0) goto L8;
        int r6 = 2;
    L9:
        com.yy.hiyo.bbs.base.a.v(com.yy.hiyo.bbs.base.a.a, com.yy.hiyo.bbs.base.d.a.b(r6), null, 2, null);
        r3.mc();
        return;
    L8:
        r6 = 32;
        goto L9
    }

    private static final void lc(MeEntranceView r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        String r0 = "key_unlock_post" + com.yy.appbase.account.b.n();
        if (d1.l(r0, 0) != 2) goto L10;
        r7.a.c.setVisibility(0);
        if (e0.i() == false) goto L7;
        float r2 = -w0.d(15.0f);
    L8:
        ObjectAnimator r1 = com.yy.base.ani.g.b(r7.a.c, "translationX", new float[]{0.0f, r2});
        r1.setDuration(300);
        r1.setRepeatMode(2);
        r1.setRepeatCount(-1);
        r1.setInterpolator(new AccelerateInterpolator());
        r1.start();
        r7.b = r1;
        d1.w(r0, 4);
        return;
    L7:
        r2 = w0.d(15.0f);
        goto L8
    }

    private final void mc() {
        this.a.c.setVisibility(8);
        ObjectAnimator r0 = this.b;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.b = null;
        Runnable r1 = this.c;
        if (r1 == null) goto L8;
        com.yy.base.taskexecutor.u.Y(r1);
    L8:
        this.c = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mc();
    }

    public final void pc(int r3) {
        this.d = r3;
        com.yy.hiyo.bbs.base.a r0 = com.yy.hiyo.bbs.base.a.a;
        if (r3 != 0) goto L5;
        int r4 = 2;
    L6:
        r0.w(r4, "");
        return;
    L5:
        r4 = 32;
        goto L6
    }
}
