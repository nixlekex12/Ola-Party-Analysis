package com.yy.hiyo.im.base;

import android.text.TextUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.n0;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    @NotNull
    public static final i a = null;

    public interface a {
        void a(@NotNull String r1, int r2, @Nullable Exception r3);

        void b(@NotNull String r1, @Nullable String r2);

        void c(@NotNull String r1);
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ImFileType.values().length];
            r0[ImFileType.Image.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[ImFileType.Video.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public static final class c implements com.yy.appbase.service.oos.b {
        final /* synthetic */ a a;
        final /* synthetic */ String b;

        c(a r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@NotNull UploadObjectRequest r2, int r3, @NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r2, "request");
            Intrinsics.checkNotNullParameter(r4, "exception");
            a r5 = this.a;
            if (r5 == null) goto L6;
            r5.a(this.b, r3, r4);
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@NotNull UploadObjectRequest r3) {
            Intrinsics.checkNotNullParameter(r3, "request");
            String r4 = r3.mUrl;
            a r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(this.b, r4);
            return;
        }
    }

    static {
        a = new i();
    }

    private i() {
    }

    public static /* synthetic */ void a(a r0, String r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(String r0, ImFileType r1, a r2) {
        d(r0, r1, r2);
    }

    private static final void d(final String r8, ImFileType r9, final a r10) {
        String r0 = "";
        Intrinsics.checkNotNullParameter(r9, "$type");
        int r1 = kotlin.text.h.n0(r8, ".", 0, false, 6, null);
        String r2 = w1.N(new File(r8), 1000);     // Catch: IOException -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "getFileMD5String(File(path), 1000)");     // Catch: IOException -> L5
    L8:
        if (TextUtils.isEmpty(r2) == false) goto L10;
        r2 = com.yy.appbase.account.b.n() + '_' + n0.g(r8) + '_' + System.currentTimeMillis();
    L10:
        int r11 = b.a[r9.ordinal()];
        if (r11 != 1) goto L13;
        if (r1 < 0) goto L21;
        String r12 = r8.substring(r1);
        Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String).substring(startIndex)");
    L22:
        r0 = r12;
        String r13 = "im/image/";
    L23:
        String r14 = r13 + r2 + r0;
        u.W(new h(r10, r8));
        c0 r3 = ServiceManagerProxy.d();
        Intrinsics.e(r3);
        ((y) r3.U(y.class)).bf(r14, r8, new c(r10, r8));
        return;
    L21:
        r12 = ".jpg";
        goto L22
    L13:
        if (r11 == 2) goto L15;
        r13 = "im/else/";
        goto L23
    L15:
        if (r1 < 0) goto L17;
        String r15 = r8.substring(r1);
        Intrinsics.checkNotNullExpressionValue(r15, "this as java.lang.String).substring(startIndex)");
    L18:
        r0 = r15;
        r13 = "im/video/";
        goto L23
    L17:
        r15 = ".mp4";
    L5:
        e = move-exception;
        e.printStackTrace();
        r2 = "";
        goto L8
    }

    private static final void e(a r0, String r1) {
        if (r0 == null) goto L5;
        r0.c(r1);
        return;
    }

    public final void c(@NotNull final ImFileType r2, @Nullable final String r3, @Nullable final a r4) {
        Intrinsics.checkNotNullParameter(r2, "type");
        if (r3 != null) goto L5;
    L9:
        if (r4 == null) goto L12;
        r4.a("", -1, new IllegalStateException("upload path empty"));
        return;
    L12:
        return;
    L5:
        if (r.e(r3) == true) goto L9;
        u.q(new g(r3, r2, r4));
    }
}
