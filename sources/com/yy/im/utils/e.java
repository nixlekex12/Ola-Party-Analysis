package com.yy.im.utils;

import android.text.TextUtils;
import com.yy.base.g;
import com.yy.base.image.compress.Luban;
import com.yy.base.image.compress.h;
import com.yy.base.logger.m;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    @NotNull
    public static final e a = null;

    public static final class a implements h {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.base.image.compress.h
        public void a(@NotNull File r4) {
            Intrinsics.checkNotNullParameter(r4, "file");
            if (x1.z(r4) == true) goto L6;
            m.l("ImageCompressUtils", "compress onSelected, but file don`t image, fail", new Object[0]);
            return;
        L6:
            m.l("ImageCompressUtils", "compress onSuccess", new Object[0]);
            h r0 = this.a;
            if (r0 == null) goto L10;
            r0.a(r4);
            return;
        }

        @Override // com.yy.base.image.compress.h
        public void b(@Nullable CopyOnWriteArrayList<com.yy.base.image.compress.a> r1) {
        }

        @Override // com.yy.base.image.compress.h
        public void onError(@NotNull Throwable r4) {
            Intrinsics.checkNotNullParameter(r4, "e");
            m.l("ImageCompressUtils", "compress onError due = " + r4, new Object[0]);
            h r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r4);
            return;
        }

        @Override // com.yy.base.image.compress.h
        public void onStart() {
            m.l("ImageCompressUtils", "compress onStart", new Object[0]);
            h r0 = this.a;
            if (r0 == null) goto L6;
            r0.onStart();
            return;
        }
    }

    static {
        a = new e();
    }

    private e() {
    }

    public static /* synthetic */ boolean a(String r0) {
        return c(r0);
    }

    private static final boolean c(String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L8;
        Intrinsics.checkNotNullExpressionValue(r4, "path");
        String r5 = r4.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).toLowerCase()");
        if (kotlin.text.h.y(r5, ".gif", false, 2, null) == true) goto L9;
        return true;
    L9:
        return false;
    L8:
        return false;
    }

    public final void b(@NotNull String r8, @Nullable h r9) {
        Intrinsics.checkNotNullParameter(r8, "path");
        if (TextUtils.isEmpty(r8) == false) goto L5;
    L12:
        m.l("ImageCompressUtils", "compress, path is null or is not image", new Object[0]);
        return;
    L5:
        if (x1.A(r8) == false) goto L12;
        StringBuilder r3 = new StringBuilder();
        r3.append(w1.d0());
        String r4 = File.separator;
        r3.append(r4);
        r3.append(com.yy.appbase.account.b.n());
        r3.append(r4);
        r3.append("image");
        File r0 = new File(r3.toString());
        if (r0.exists() == true) goto L10;
        r0.mkdirs();
    L10:
        m.l("ImageCompressUtils", "compress target path = " + r0, new Object[0]);
        Luban.q(g.b).p(r8).s(r0.getAbsolutePath()).k(new d()).r(new a(r9)).m();
    }
}
