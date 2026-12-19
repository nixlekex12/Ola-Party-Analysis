package com.yy.appbase.util;

import android.app.Activity;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes5.dex */
public final class n {
    private static int a = -1;

    public static abstract class a implements ViewTreeObserver.OnGlobalLayoutListener {
        private static Field h = null;
        private static Field i = null;
        private static boolean j = true;
        private int a;
        private boolean b;
        private boolean c;
        View d;
        WeakReference<View> f;
        private int g;

        static {
        }

        public a(View r2) {
            this.g = -1;
            this.d = r2;
        }

        public a(View r2, boolean r3) {
            this.g = -1;
            if (r3 == false) goto L5;
            View r0 = null;
        L6:
            this.d = r0;
            if (r3 == false) goto L10;
            this.f = new WeakReference(r2);
            return;
        L10:
            return;
        L5:
            r0 = r2;
            goto L6
        }

        private int a() {
            View r0 = b();
            if (r0 != null) goto L7;
            return 1;
        L7:
            if (this.b == false) goto L11;
            DisplayMetrics r1 = new DisplayMetrics();
            ((WindowManager) r0.getContext().getSystemService("window")).getDefaultDisplay().getMetrics(r1);
            return r1.heightPixels;
        L11:
            return r0.getRootView().getHeight();
        }

        private View b() {
            View r0 = this.d;
            if (r0 == null) goto L5;
            return r0;
        L5:
            WeakReference<View> r1 = this.f;
            if (r1 == null) goto L10;
            r1.get();
            return null;
        L10:
            return null;
        }

        public static int c(View r6) {
            /*  JADX ERROR: Simple mode code generation failed
                java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
                	at java.base/jdk.internal.util.Preconditions.outOfBounds(Unknown Source)
                	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Unknown Source)
                	at java.base/jdk.internal.util.Preconditions.checkIndex(Unknown Source)
                	at java.base/java.util.Objects.checkIndex(Unknown Source)
                	at java.base/java.util.ArrayList.get(Unknown Source)
                	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
                	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:320)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:297)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                */
            /*
                java.lang.String r0 = "KEYBOARD"
                android.content.Context r1 = r6.getContext()
                int r1 = com.yy.base.utils.w0.g(r1)
                int r2 = r6.getHeight()
                r3 = 0
                if (r2 == r1) goto L78
                int r2 = r6.getHeight()
                android.content.Context r4 = r6.getContext()
                int r4 = com.yy.base.utils.SystemUtils.m(r4)
                int r1 = r1 - r4
                if (r2 != r1) goto L21
                goto L78
            L21:
                boolean r1 = com.yy.appbase.util.n.a.j
                java.lang.String r2 = "CAN_GET_ATTACH_INFO"
                boolean r1 = com.yy.base.utils.d1.g(r2, r1)
                com.yy.appbase.util.n.a.j = r1
                if (r1 != 0) goto L2e
                return r3
            L2e:
                java.lang.reflect.Field r1 = com.yy.appbase.util.n.a.h     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
                r4 = 1
                if (r1 != 0) goto L40
                java.lang.Class<android.view.View> r1 = android.view.View.class
                java.lang.String r5 = "mAttachInfo"
                java.lang.reflect.Field r1 = r1.getDeclaredField(r5)     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
                com.yy.appbase.util.n.a.h = r1     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
                r1.setAccessible(r4)     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
            L40:
                java.lang.reflect.Field r1 = com.yy.appbase.util.n.a.h     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
                java.lang.Object r6 = r1.get(r6)     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
                if (r6 == 0) goto L78
                java.lang.reflect.Field r1 = com.yy.appbase.util.n.a.i     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
                if (r1 != 0) goto L5b
                java.lang.Class r1 = r6.getClass()     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
                java.lang.String r5 = "mStableInsets"
                java.lang.reflect.Field r1 = r1.getDeclaredField(r5)     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
                com.yy.appbase.util.n.a.i = r1     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
                r1.setAccessible(r4)     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
            L5b:
                java.lang.reflect.Field r1 = com.yy.appbase.util.n.a.i     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
                java.lang.Object r6 = r1.get(r6)     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
                android.graphics.Rect r6 = (android.graphics.Rect) r6     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
                int r6 = r6.bottom     // Catch: java.lang.Exception -> L66 java.lang.NoSuchFieldException -> L6f
                return r6
            L66:
                r6 = move-exception
                java.lang.Object[] r1 = new java.lang.Object[r3]
                java.lang.String r2 = "getViewInset error "
                com.yy.base.logger.m.c(r0, r2, r6, r1)
                goto L78
            L6f:
                r6 = move-exception
                com.yy.appbase.util.n.a.j = r3
                com.yy.base.utils.d1.u(r2, r3)
                com.yy.base.logger.m.e(r0, r6)
            L78:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.yy.appbase.util.n.a.c(android.view.View):int");
        }

        public abstract void d(boolean r1, int r2);

        public void e() {
            if (this.d == null) goto L6;
            this.d = null;
            return;
        }

        public void f(boolean r1) {
            this.b = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Rect r0 = new Rect();
            View r1 = b();
            if (r1 == null) goto L6;
            r1.getRootView().getWindowVisibleDisplayFrame(r0);
        L6:
            if (this.g >= 0) goto L8;
            this.g = a();
        L8:
            boolean r2 = false;
            if (r1 == null) goto L11;
            int r3 = this.g;
            int r4 = r0.bottom;
            int r5 = r0.top;
            int r6 = ((r3 - (r4 - r5)) - r5) - c(r1);
        L13:
            if (this.b == false) goto L17;
            if (r6 <= 200) goto L20;
        L15:
            r2 = true;
        L20:
            if (this.c == r2) goto L26;
            this.c = r2;
            if (this.a != 0) goto L24;
            this.a = r6;
        L24:
            n.b(this.a);
            d(this.c, this.a);
            return;
        L26:
            return;
        L17:
            if (r6 <= Math.min(a1.f().b(CrashConfig.DEFAULT_MAX_NO_OF_LINES), this.g / 3)) goto L20;
        L11:
            int r7 = this.g;
            int r8 = r0.bottom;
            int r9 = r0.top;
            r6 = ((r7 - (r8 - r9)) - r9) + 0;
            goto L13
        }
    }

    static {
    }

    public static int a() {
        if (a >= 0) goto L5;
        a = w0.d(270.0f);
    L5:
        int r0 = d1.l("KEYBOARD_HEIGHT", 0);
        if (r0 > 100) goto L8;
    L12:
        r0 = a;
    L13:
        a = r0;
        return r0;
    L8:
        if (a == r0) goto L12;
        if (r0 >= ((a1.f().e() * 2) / 3)) goto L12;
        goto L12
    }

    public static void b(int r3) {
        com.yy.base.logger.m.l("KEYBOARD", "setKeyboardHeight height=%s", new Object[]{Integer.valueOf(r3)});
        if (r3 > 100) goto L5;
        return;
    L5:
        if (a == r3) goto L9;
        d1.w("KEYBOARD_HEIGHT", r3);
        a = r3;
        return;
    }

    public static void c(View r1, a r2) {
        if (r1 == null) goto L18;
        if (r2 == null) goto L23;
        r1.getViewTreeObserver().removeOnGlobalLayoutListener(r2);
        View r0 = r1.getRootView();
        if (r0 == null) goto L9;
        r0.getViewTreeObserver().removeOnGlobalLayoutListener(r2);
    L9:
        if ((r1.getContext() instanceof Activity) == false) goto L19;
        Activity r3 = (Activity) r1.getContext();
        if (r3.getWindow() != null) goto L13;
        return;
    L13:
        if (r3.getWindow().getDecorView() != null) goto L15;
        return;
    L15:
        if (r3.getWindow().getDecorView().getViewTreeObserver() == null) goto L22;
        r3.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(r2);
        return;
    L22:
        return;
    L19:
        return;
    L23:
        return;
    }

    public static void d(View r0, a r1) {
        r0.getViewTreeObserver().addOnGlobalLayoutListener(r1);
    }
}
