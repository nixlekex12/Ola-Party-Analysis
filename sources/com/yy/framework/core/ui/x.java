package com.yy.framework.core.ui;

import android.app.Activity;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.view.View;
import android.view.ViewGroup;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class x {

    @NotNull
    public static final x a = null;

    public static final class a implements GLSurfaceView.Renderer {
        final /* synthetic */ Function1<String, Unit> a;
        final /* synthetic */ Activity b;
        final /* synthetic */ GLSurfaceView c;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super String, Unit> r1, Activity r2, GLSurfaceView r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(ViewGroup r0, GLSurfaceView r1) {
            b(r0, r1);
        }

        private static final void b(ViewGroup r1, GLSurfaceView r2) {
            Intrinsics.checkNotNullParameter(r1, "$this_run");
            Intrinsics.checkNotNullParameter(r2, "$mGLSurfaceView");
            r1.removeView(r2);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(@Nullable GL10 r1) {
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(@Nullable GL10 r1, int r2, int r3) {
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(@NotNull GL10 r2, @Nullable EGLConfig r3) {
            Intrinsics.checkNotNullParameter(r2, "gl");
            Function1<String, Unit> r4 = this.a;
            String r5 = r2.glGetString(7937);
            Intrinsics.checkNotNullExpressionValue(r5, "gl.glGetString(GL10.GL_RENDERER)");
            r4.invoke(r5);
            View r6 = this.b.getWindow().getDecorView();
            Intrinsics.f(r6, "null cannot be cast to non-null type android.view.ViewGroup");
            final ViewGroup r7 = (ViewGroup) r6;
            final GLSurfaceView r8 = this.c;
            r7.post(new w(r7, r8));
        }
    }

    static {
        a = new x();
    }

    private x() {
    }

    public static /* synthetic */ void a(ViewGroup r0, GLSurfaceView r1) {
        c(r0, r1);
    }

    private static final void c(ViewGroup r1, GLSurfaceView r2) {
        Intrinsics.checkNotNullParameter(r1, "$it");
        Intrinsics.checkNotNullParameter(r2, "$mGLSurfaceView");
        r1.addView(r2, 1, 1);
    }

    public final void b(@NotNull Context r3, @NotNull Function1<? super String, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "action");
        Activity r5 = (Activity) r3;
        final GLSurfaceView r0 = new GLSurfaceView(r5);
        r0.setRenderer(new a(r4, r5, r0));
        View r6 = r5.getWindow().getDecorView();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.ViewGroup");
        final ViewGroup r7 = (ViewGroup) r6;
        r7.post(new v(r7, r0));
    }

    public final int d(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "gpu");
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L4:
        if (r1 >= r6.length()) goto L9;
        char r3 = r6.charAt(r1);
        if (Character.isDigit(r3) == false) goto L8;
        r0.append(r3);
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        String r7 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "sb.toString()");
        return Integer.parseInt(r7);
    }
}
