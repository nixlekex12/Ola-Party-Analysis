package com.yy.hiyo.record.imageedit.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements com.ycloud.api.process.c {

    @NotNull
    public static final a d = null;
    private static int e;
    private final int a;

    @Nullable
    private com.ycloud.api.common.a b;

    @Nullable
    private com.yy.appbase.common.e<Bitmap> c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final g a() {
            g.d(g.c() + 1);
            return new g(g.c());
        }
    }

    static {
        d = new a(null);
    }

    public g(int r1) {
        this.a = r1;
    }

    public static /* synthetic */ void b(g r0) {
        f(r0);
    }

    public static final /* synthetic */ int c() {
        return e;
    }

    public static final /* synthetic */ void d(int r0) {
        e = r0;
    }

    private static final void f(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.j();
        r1.i();
    }

    private final void j() {
        m.l("WrapperBaseImagePro", "clearEnv===== " + this.a, new Object[0]);
        com.ycloud.api.common.a r0 = this.b;
        if (r0 == null) goto L5;
        r0.d(null);
    L5:
        com.ycloud.api.common.a r1 = this.b;
        if (r1 == null) goto L8;
        r1.b();
    L8:
        this.b = null;
        this.c = null;
    }

    @Override // com.ycloud.api.process.c
    public void a(@Nullable Bitmap r10, @Nullable String r11, int r12) {
        m.l("WrapperBaseImagePro", "onProcessFinish====  index= " + this.a, new Object[0]);
        if (r10 != null) goto L6;
        e();
        return;
    L6:
        int r13 = r10.getWidth();
        d.a r0 = d.x;
        if (r13 >= r0.b()) goto L9;
    L26:
        com.yy.appbase.common.e<Bitmap> r14 = this.c;
        if (r14 == null) goto L29;
    L28:
        r14.onResult(r10);
    L29:
        e();
        return;
    L9:
        if (r10.getHeight() < r0.a()) goto L26;
        float r15 = Math.min((r0.b() * 1.0f) / r10.getWidth(), (r0.a() * 1.0f) / r10.getHeight());
        Matrix r7 = new Matrix();
        r7.setScale(r15, r15);
        Bitmap r16 = com.yy.base.memoryrecycle.b.d(r10, 0, 0, r10.getWidth(), r10.getHeight(), r7, false);     // Catch: Exception -> L22
        if (Intrinsics.c(r16, r10) == false) goto L15;
    L17:
        m.l("WrapperBaseImagePro", "newBitmap " + r16.getWidth() + ' ', new Object[0]);     // Catch: Exception -> L22
        com.yy.appbase.common.e<Bitmap> r17 = this.c;     // Catch: Exception -> L22
        if (r17 == null) goto L20;
        r17.onResult(r16);     // Catch: Exception -> L22
    L20:
        e();     // Catch: Exception -> L22
        return;
    L15:
        if (r10.isRecycled() == true) goto L17;
        r10.recycle();     // Catch: Exception -> L22
    L22:
        e = move-exception;
        e.printStackTrace();
        r14 = this.c;
        if (r14 == null) goto L29;
        goto L29
    }

    public final void e() {
        u.X(new f(this), 100);
    }

    @Nullable
    public final com.ycloud.api.common.a g() {
        return this.b;
    }

    public final void h(@NotNull Context r2, @NotNull com.yy.appbase.common.e<Bitmap> r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        com.ycloud.api.common.a r0 = new com.ycloud.api.common.a(r2);
        this.b = r0;
        Intrinsics.e(r0);
        r0.d(this);
        this.c = r3;
        m.l("WrapperBaseImagePro", "INIT===== " + this.a, new Object[0]);
    }

    public final void i() {
    }
}
