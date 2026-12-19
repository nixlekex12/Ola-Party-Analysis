package com.yy.hiyo.bbs.service;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.yy.base.utils.x1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a(Function0 r0) {
            d(r0);
        }

        public static /* synthetic */ void b(Function0 r0) {
            e(r0);
        }

        private static final void d(Function0 r1) {
            Intrinsics.checkNotNullParameter(r1, "$tmp0");
            r1.invoke();
        }

        private static final void e(Function0 r1) {
            Intrinsics.checkNotNullParameter(r1, "$tmp0");
            r1.invoke();
        }

        public final void c(boolean r2, @NotNull final Function0<Unit> r3) {
            Intrinsics.checkNotNullParameter(r3, "unit");
            if (r2 == false) goto L9;
            if (com.yy.base.taskexecutor.u.O() == true) goto L11;
            com.yy.base.taskexecutor.u.W(new j(r3));
            return;
        L11:
            r3.invoke();
            return;
        L9:
            if (com.yy.base.taskexecutor.u.O() == false) goto L11;
            com.yy.base.taskexecutor.u.q(new k(r3));
        }

        @Nullable
        public final Drawable f(@NotNull Context r8, @NotNull String r9) {
            Intrinsics.checkNotNullParameter(r8, "context");
            Intrinsics.checkNotNullParameter(r9, "path");
            Bitmap r3 = x1.d(r9);
            if (r3 == null) goto L5;
            byte[] r4 = r3.getNinePatchChunk();
        L6:
            if (r3 != null) goto L8;
            return null;
        L8:
            if (NinePatch.isNinePatchChunk(r4) == false) goto L11;
            Resources r2 = r8.getResources();
            com.yy.base.imageloader.p r10 = com.yy.base.imageloader.p.b(r4);
            Intrinsics.e(r10);
            return new NinePatchDrawable(r2, r3, r4, r10.b, null);
        L11:
            return new BitmapDrawable(r8.getResources(), r3);
        L5:
            r4 = null;
            goto L6
        }
    }

    public interface b {
        void a(@Nullable Drawable r1);

        void onLoadFailed(@NotNull Exception r1);
    }

    static {
        a = new a(null);
    }
}
