package com.yy.appbase.ui.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import androidx.core.view.ViewCompat;
import androidx.core.view.f3;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public class EntranceView extends YYFrameLayout {

    @NotNull
    public static final a g = null;

    @Nullable
    private static a.InterfaceC0778a h;

    @NotNull
    private final com.yy.appbase.databinding.h a;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private Boolean c;

    @Nullable
    private ObjectAnimator d;

    @Nullable
    private Runnable f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.appbase.ui.widget.EntranceView$a$a, reason: collision with other inner class name */
        public interface InterfaceC0778a {
            void a(int r1);
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull InterfaceC0778a r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            EntranceView.mc(r2);
        }
    }

    public static final class b implements f3 {
        final /* synthetic */ EntranceView a;
        final /* synthetic */ boolean b;

        b(EntranceView r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.core.view.f3
        public void a(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
        }

        @Override // androidx.core.view.f3
        public void b(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "p0");
            if (Intrinsics.c(r3, EntranceView.lc(this.a).c) == true) goto L5;
            return;
        L5:
            if (this.b == false) goto L9;
            z.i().l(y.b(com.yy.appbase.notify.a.o0, EntranceView.lc(this.a).c));
            return;
        }

        @Override // androidx.core.view.f3
        public void c(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
        }
    }

    static {
        g = new a(null);
    }

    public EntranceView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public EntranceView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.appbase.databinding.h r8 = com.yy.appbase.databinding.h.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, ViewEntranceBinding::inflate)");
        this.a = r8;
        this.b = kotlin.k.b(new EntranceView$ivPostEntrance$2(this));
        r8.b.setOnTouchListener(new c(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.appbase.databinding.h.b(r9, this);
        goto L7
    }

    private static final void Ac(EntranceView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.wc();
    }

    private final void Cc(View r3, boolean r4) {
        int r0 = 0;
        if (r4 == false) goto L5;
        int r1 = 0;
    L6:
        r3.setVisibility(r1);
        if (r4 == true) goto L11;
        r0 = w0.d(60.0f);
    L11:
        if (e0.i() == false) goto L13;
        r0 = -r0;
    L13:
        ViewCompat.e(r3).p(r0).k(new b(this, r4)).o();
        return;
    L5:
        r1 = 8;
        goto L6
    }

    public static /* synthetic */ boolean gc(EntranceView r0, View r1, MotionEvent r2) {
        return jc(r0, r1, r2);
    }

    public static /* synthetic */ void hc(EntranceView r0) {
        Ac(r0);
    }

    private static final boolean jc(EntranceView r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        int r3 = r2.getAction();
        if (r3 != 0) goto L5;
        float r4 = 0.6f;
    L11:
        r0.setAlpha(r4);
        return false;
    L5:
        if (r3 != 1) goto L7;
    L9:
        r4 = 1.0f;
        goto L11
    L7:
        if (r3 == 3) goto L9;
        return false;
    }

    public static final /* synthetic */ com.yy.appbase.databinding.h lc(EntranceView r0) {
        return r0.a;
    }

    public static final /* synthetic */ void mc(a.InterfaceC0778a r0) {
        h = r0;
    }

    private final void pc() {
        this.a.d.setVisibility(8);
        ObjectAnimator r0 = this.d;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.d = null;
        Runnable r1 = this.f;
        if (r1 == null) goto L8;
        u.Y(r1);
    L8:
        this.f = null;
    }

    @JvmStatic
    public static final void setStatListener(@NotNull a.InterfaceC0778a r1) {
        g.a(r1);
    }

    private final void uc() {
        this.a.d.setVisibility(0);
        if (e0.i() == false) goto L5;
        float r0 = -w0.d(15.0f);
    L6:
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.a.d, "translationX", new float[]{0.0f, r0});
        r1.setDuration(300);
        r1.setRepeatMode(2);
        r1.setRepeatCount(-1);
        r1.setInterpolator(new AccelerateInterpolator());
        r1.start();
        this.d = r1;
        return;
    L5:
        r0 = w0.d(15.0f);
        goto L6
    }

    private final void wc() {
        String r0 = "key_unlock_post" + com.yy.appbase.account.b.n();
        if (d1.l(r0, 0) != 2) goto L6;
        uc();
        d1.w(r0, 4);
        return;
    }

    private final void xc() {
        Runnable r0 = this.f;
        if (r0 == null) goto L5;
        u.Y(r0);
    L5:
        Runnable r1 = new d(this);
        this.f = r1;
        u.X(r1, 500);
    }

    public final void Bc(boolean r3, int r4) {
        RecycleImageView r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivPost");
        Cc(r0, r3);
        if (r3 == false) goto L7;
        xc();
        RecycleImageView r5 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.ivChannel");
        Cc(r5, false);
        a.InterfaceC0778a r6 = h;
        if (r6 == null) goto L13;
        Intrinsics.e(r6);
        r6.a(r4);
        return;
    L13:
        return;
    L7:
        pc();
        RecycleImageView r7 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.ivChannel");
        Boolean r8 = this.c;
        if (r8 == null) goto L10;
        boolean r9 = r8.booleanValue();
    L11:
        Cc(r7, r9);
        return;
    L10:
        r9 = true;
        goto L11
    }

    @NotNull
    public final RecycleImageView getIvPostEntrance() {
        return (RecycleImageView) this.b.getValue();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pc();
    }

    public final void qc() {
        pc();
    }
}
