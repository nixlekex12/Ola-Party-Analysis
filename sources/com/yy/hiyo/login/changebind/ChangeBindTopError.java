package com.yy.hiyo.login.changebind;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ChangeBindTopError extends FrameLayout {

    @NotNull
    private final com.yy.hiyo.login.databinding.t a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ ChangeBindTopError a;
        final /* synthetic */ float b;

        public a(ChangeBindTopError r1, float r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewCompat.e(this.a).b(0.0f).q(-this.b).r(new b(this.a)).o();
        }
    }

    @SourceDebugExtension
    static final class b implements Runnable {
        final /* synthetic */ ChangeBindTopError a;

        b(ChangeBindTopError r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ChangeBindTopError r0 = this.a;
            if (r0.getParent() != null) goto L5;
            return;
        L5:
            if ((r0.getParent() instanceof ViewGroup) == false) goto L16;
            ViewParent r1 = r0.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            com.yy.base.logger.m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L18;
            throw e;
        L18:
            return;
        }
    }

    @JvmOverloads
    public ChangeBindTopError(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.login.databinding.t r7 = com.yy.hiyo.login.databinding.t.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Log…TopErrorBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.login.databinding.t.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ ChangeBindTopError(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void a(ChangeBindTopError r0) {
        c(r0);
    }

    private static final void c(ChangeBindTopError r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.weight.extensions.k.Y(r1);
    }

    public final void b(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "toast");
        ViewGroup r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f().getBaseLayer();
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IBaseEnvServic…r.currentWindow.baseLayer");
        this.a.b.setText(r4);
        com.yy.weight.extensions.k.J(this);
        r0.addView(this);
        float r5 = com.yy.base.utils.w0.d(100);
        setAlpha(0.5f);
        setTranslationY(-r5);
        ViewCompat.e(this).s(new s(this)).q(0.0f).b(1.0f).o();
        com.yy.base.taskexecutor.u.X(new a(this, r5), 5000);
    }
}
