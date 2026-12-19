package com.yy.hiyo.bbs.bussiness.tag.tagcreate;

import android.text.TextUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.base.utils.n0;
import com.yy.base.utils.w1;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f0 {

    @NotNull
    public static final f0 a = null;

    public interface a {
        void a(int r1, @Nullable Exception r2);

        void onSuccess(@NotNull String r1);
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        public b(String r1, a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            File r0 = new File(this.a);
            File r1 = w1.b0(com.yy.base.g.b, "upload_tmp_" + r0.getName());
            w1.n(r0, r1);
            String r2 = f0.a(f0.a, this.a);
            com.yy.appbase.service.c0 r3 = ServiceManagerProxy.d();
            if (r3 == null) goto L8;
            com.yy.appbase.service.y r4 = (com.yy.appbase.service.y) r3.U(com.yy.appbase.service.y.class);
            if (r4 == null) goto L9;
            r4.bf(r2, r1.getPath(), new c(this.b));
            return;
        L9:
            return;
        }
    }

    public static final class c implements com.yy.appbase.service.oos.b {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r1, int r2, @Nullable Exception r3) {
            this.a.a(r2, r3);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r3) {
            a r0 = this.a;
            StringBuilder r1 = new StringBuilder();
            if (r3 == null) goto L5;
            String r4 = r3.mUrl;
        L6:
            r1.append(r4);
            r1.append("");
            r0.onSuccess(r1.toString());
            return;
        L5:
            r4 = null;
            goto L6
        }
    }

    static {
        a = new f0();
    }

    private f0() {
    }

    public static final /* synthetic */ String a(f0 r0, String r1) {
        return r0.b(r1);
    }

    private final String b(String r7) {
        File r0 = new File(r7);
        String r1 = w1.N(r0, 1000);     // Catch: Exception -> L5
    L8:
        if (TextUtils.isEmpty(r1) == false) goto L11;
        r1 = com.yy.appbase.account.b.n() + '_' + n0.g(r7) + '_' + System.currentTimeMillis();
    L11:
        return "tag/img/" + r1 + '_' + r0.getName();
    L5:
        e = move-exception;
        com.yy.base.logger.m.w("TagImageUploader", "tagFileName get md5 exception " + e.getMessage(), new Object[0]);
        r1 = String.valueOf(System.currentTimeMillis());
        goto L8
    }

    public final void c(@NotNull String r5, @NotNull a r6) {
        Intrinsics.checkNotNullParameter(r5, "path");
        Intrinsics.checkNotNullParameter(r6, "callback");
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        com.yy.base.taskexecutor.u.S(new b(r5, r6));
        return;
    L5:
        File r0 = new File(r5);
        File r1 = w1.b0(com.yy.base.g.b, "upload_tmp_" + r0.getName());
        w1.n(r0, r1);
        String r7 = a(a, r5);
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L12;
        com.yy.appbase.service.y r3 = (com.yy.appbase.service.y) r2.U(com.yy.appbase.service.y.class);
        if (r3 == null) goto L13;
        r3.bf(r7, r1.getPath(), new c(r6));
        return;
    L13:
        return;
    }
}
