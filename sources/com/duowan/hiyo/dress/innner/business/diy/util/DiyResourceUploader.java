package com.duowan.hiyo.dress.innner.business.diy.util;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.n0;
import com.yy.base.utils.t;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DiyResourceUploader {

    @NotNull
    public static final a b = null;

    @NotNull
    private final j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static abstract class b {

        @Nullable
        private String a;

        @Nullable
        private String b;

        public b() {
            this.a = "";
            this.b = "";
        }

        @Nullable
        public final String a() {
            return this.b;
        }

        @Nullable
        public final String b() {
            return this.a;
        }

        public abstract void c(@NotNull String r1, @NotNull String r2);

        public abstract void d();

        public final void e(@Nullable String r1) {
            this.b = r1;
        }

        public final void f(@Nullable String r1) {
            this.a = r1;
        }
    }

    public interface c {
        void a(@Nullable String r1, int r2, @Nullable Exception r3);

        void b(@Nullable String r1, @Nullable String r2);

        void c(@Nullable String r1, int r2, int r3);
    }

    public static final class d implements c {
        final /* synthetic */ b a;
        final /* synthetic */ DiyResourceUploader b;

        d(b r1, DiyResourceUploader r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.duowan.hiyo.dress.innner.business.diy.util.DiyResourceUploader.c
        public void a(@Nullable String r1, int r2, @Nullable Exception r3) {
            m.l("DiyDataService", "uploadPic compress onUploadFail path " + r1, new Object[0]);
            this.a.d();
        }

        @Override // com.duowan.hiyo.dress.innner.business.diy.util.DiyResourceUploader.c
        public void b(@Nullable String r4, @Nullable String r5) {
            boolean r0 = false;
            m.l("DiyResourceUploader", "uploadPic onSuccess mUrl: " + r5 + " path: " + r4, new Object[0]);
            if (r5 != null) goto L5;
        L6:
            r0 = true;
        L7:
            b r6 = this.a;
            if (r0 == false) goto L10;
            r5 = "DIY_FAIL";
        L10:
            r6.f(r5);
            DiyResourceUploader.d(this.b, this.a);
            return;
        L5:
            if (r5.length() != 0) goto L7;
            goto L6
        }

        @Override // com.duowan.hiyo.dress.innner.business.diy.util.DiyResourceUploader.c
        public void c(@Nullable String r1, int r2, int r3) {
        }
    }

    public static final class e implements com.yy.appbase.service.oos.b {
        final /* synthetic */ String a;
        final /* synthetic */ b b;
        final /* synthetic */ DiyResourceUploader c;

        e(String r1, b r2, DiyResourceUploader r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            StringBuilder r5 = new StringBuilder();
            r5.append("uploadZipFile onFailure errorCode ");
            r5.append(r3);
            r5.append(" mUrl: ");
            if (r2 == null) goto L5;
            String r6 = r2.mUrl;
        L6:
            r5.append(r6);
            r5.append(" filename ");
            r5.append(this.a);
            m.l("DiyResourceUploader", r5.toString(), new Object[0]);
            this.b.d();
            return;
        L5:
            r6 = null;
            goto L6
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r6) {
            StringBuilder r0 = new StringBuilder();
            r0.append("uploadZipFile onSuccess mUrl: ");
            String r1 = null;
            if (r6 == null) goto L5;
            String r2 = r6.mUrl;
        L6:
            r0.append(r2);
            r0.append(" uploadFilePath: ");
            if (r6 == null) goto L9;
            String r3 = r6.getUploadFilePath();
        L10:
            r0.append(r3);
            boolean r4 = false;
            m.l("DiyResourceUploader", r0.toString(), new Object[0]);
            w1.D(this.a);
            if (r6 == null) goto L13;
            String r5 = r6.mUrl;
        L14:
            if (r5 != null) goto L16;
        L17:
            r4 = true;
        L18:
            if (r4 == false) goto L20;
            this.b.e("DIY_FAIL");
        L24:
            DiyResourceUploader.d(this.c, this.b);
            return;
        L20:
            b r7 = this.b;
            if (r6 == null) goto L23;
            r1 = r6.mUrl;
        L23:
            r7.e(r1);
            goto L24
        L16:
            if (r5.length() != 0) goto L18;
        L13:
            r5 = null;
            goto L14
        L9:
            r3 = null;
            goto L10
        L5:
            r2 = null;
            goto L6
        }
    }

    public static final class f implements com.yy.appbase.service.oos.b {
        final /* synthetic */ c a;
        final /* synthetic */ String b;

        f(c r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            c r5 = this.a;
            if (r5 == null) goto L6;
            r5.a(this.b, r3, r4);
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r3) {
            c r0 = this.a;
            if (r0 == null) goto L10;
            String r1 = this.b;
            if (r3 == null) goto L7;
            String r4 = r3.mUrl;
        L8:
            r0.b(r1, r4);
            return;
        L7:
            r4 = null;
            goto L8
        }
    }

    static {
        b = new a(null);
    }

    public DiyResourceUploader() {
        this.a = k.b(DiyResourceUploader$resDirPath$2.INSTANCE);
    }

    public static /* synthetic */ void a(String r0, c r1) {
        n(r0, r1);
    }

    public static /* synthetic */ void b(c r0, String r1, int r2, int r3) {
        o(r0, r1, r2, r3);
    }

    public static /* synthetic */ void c(DiyResourceUploader r0, com.duowan.hiyo.dress.base.diy.bean.c r1, b r2) {
        l(r0, r1, r2);
    }

    public static final /* synthetic */ void d(DiyResourceUploader r0, b r1) {
        r0.e(r1);
    }

    private final void e(b r3) {
        if (Intrinsics.c("DIY_FAIL", r3.a()) == false) goto L5;
    L13:
        r3.d();
        return;
    L5:
        if (Intrinsics.c("DIY_FAIL", r3.b()) == true) goto L13;
        if (CommonExtensionsKt.k(r3.a()) == true) goto L10;
    L12:
        m.l("DiyResourceUploader", "checkSuccess picUrl " + r3.b() + " gameUrl" + r3.a(), new Object[0]);
        return;
    L10:
        if (CommonExtensionsKt.k(r3.b()) == false) goto L12;
        String r0 = r3.b();
        Intrinsics.e(r0);
        String r1 = r3.a();
        Intrinsics.e(r1);
        r3.c(r0, r1);
    }

    private final String f() {
        String r0 = i() + File.separator + "diygame";
        if (new File(r0).exists() == true) goto L5;
    L6:
        new File(r0).mkdirs();
    L7:
        return r0;
    L5:
        if (new File(r0).isDirectory() == true) goto L7;
        goto L6
    }

    private final String g(String r4, String r5) {
        return (com.yy.appbase.account.b.n() + '_' + n0.g(r4) + '_' + System.currentTimeMillis()) + r5;
    }

    static /* synthetic */ String h(DiyResourceUploader r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = ".zip";
    L6:
        return r0.g(r1, r2);
    }

    private final String i() {
        return (String) this.a.getValue();
    }

    private final void k(final com.duowan.hiyo.dress.base.diy.bean.c r2, final b r3) {
        u.q(new com.duowan.hiyo.dress.innner.business.diy.util.a(this, r2, r3));
    }

    private static final void l(DiyResourceUploader r8, com.duowan.hiyo.dress.base.diy.bean.c r9, b r10) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$data");
        Intrinsics.checkNotNullParameter(r10, "$callback");
        String r0 = h(r8, r9.a(), null, 2, null);
        String r1 = r8.f() + File.separator + r0;
        File r2 = new File(r9.a());
        if (w1.f0(r2) == false) goto L22;
        File[] r11 = r2.listFiles();
        boolean r4 = true;
        if (r11 != null) goto L7;
    L13:
        r4 = false;
    L14:
        if (r4 == false) goto L22;
        ArrayList r12 = new ArrayList();
        File[] r3 = r2.listFiles();
        if (r3 == null) goto L20;
        int r5 = r3.length;
        int r6 = 0;
    L18:
        if (r6 >= r5) goto L20;
        String r7 = r3[r6].getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r7, "it.absolutePath");
        r12.add(r7);
        r6 = r6 + 1;
    L20:
        t.a((String[]) r12.toArray(new String[0]), r1);
        ((y) ServiceManagerProxy.getService(y.class)).bf(r0, r1, new e(r1, r10, r8));
        return;
    L7:
        if (r11.length != 0) goto L9;
        boolean r13 = true;
    L11:
        if ((!r13) != true) goto L13;
    L9:
        r13 = false;
    L22:
        m.d("DiyResourceUploader", "uploadZipFile return file is empty", new Object[0]);
        r10.d();
    }

    private final void m(final String r2, final c r3) {
        u.q(new com.duowan.hiyo.dress.innner.business.diy.util.b(r2, r3));
    }

    private static final void n(final String r8, final c r9) {
        Intrinsics.checkNotNullParameter(r8, "$path");
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.inJustDecodeBounds = true;
        x1.e(r8, r0);
        final int r1 = r0.outWidth;
        final int r2 = r0.outHeight;
        int r3 = h.n0(r8, ".", 0, false, 6, null);
        if (r3 < 0) goto L5;
        String r4 = r8.substring(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).substring(startIndex)");
    L15:
        String r5 = w1.N(new File(r8), 1000);     // Catch: IOException -> L8
        Intrinsics.checkNotNullExpressionValue(r5, "getFileMD5String(File(path), 1000)");     // Catch: IOException -> L8
    L11:
        if (TextUtils.isEmpty(r5) == false) goto L13;
        r5 = com.yy.appbase.account.b.n() + '_' + n0.g(r8) + '_' + System.currentTimeMillis();
    L13:
        u.W(new com.duowan.hiyo.dress.innner.business.diy.util.c(r9, r8, r1, r2));
        ((y) ServiceManagerProxy.getService(y.class)).bf("diy/image/" + r5 + r4, r8, new f(r9, r8));
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
        r5 = "";
        goto L11
    L5:
        r4 = ".jpg";
        goto L15
    }

    private static final void o(c r1, String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "$path");
        if (r1 == null) goto L6;
        r1.c(r2, r3, r4);
        return;
    }

    public final void j(@NotNull com.duowan.hiyo.dress.base.diy.bean.c r3, @NotNull b r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r4, "callback");
        m(r3.b(), new d(r4, this));
        k(r3, r4);
    }
}
