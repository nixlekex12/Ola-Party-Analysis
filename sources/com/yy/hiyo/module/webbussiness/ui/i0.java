package com.yy.hiyo.module.webbussiness.ui;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.base.image.compress.Luban;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w1;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class i0 {
    private com.yy.framework.core.ui.dialog.frame.h a;
    private d b;
    private int c;
    private com.yy.appbase.service.callback.m d;

    class a implements com.yy.appbase.service.callback.m {
        final /* synthetic */ i0 a;

        /* JADX INFO: renamed from: com.yy.hiyo.module.webbussiness.ui.i0$a$a, reason: collision with other inner class name */
        class RunnableC2165a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ a b;

            /* JADX INFO: renamed from: com.yy.hiyo.module.webbussiness.ui.i0$a$a$a, reason: collision with other inner class name */
            class C2166a implements com.yy.appbase.service.oos.b {
                final /* synthetic */ RunnableC2165a a;

                C2166a(RunnableC2165a r1) {
                    this.a = r1;
                }

                @Override // com.yy.appbase.service.oos.b
                public void b(UploadObjectRequest r4, int r5, Exception r6) {
                    ToastUtils.m(com.yy.base.g.b, R.string.tips_video_report_fail, 0);
                    if (i0.c(this.a.b.a) == null) goto L6;
                    i0.c(this.a.b.a).a();
                L6:
                    if (i0.b(this.a.b.a) == null) goto L8;
                    i0.b(this.a.b.a).onFail(-5, "Failed to upload, please try again");
                L8:
                    com.yy.base.logger.m.l("SelectPhotoPresenter", "上传视频失败，错误码:%s, 错误:%s", new Object[]{Integer.valueOf(r5), r6});
                }

                @Override // com.yy.appbase.service.oos.b
                public /* synthetic */ boolean c() {
                    return com.yy.appbase.service.oos.a.a(this);
                }

                @Override // com.yy.appbase.service.oos.b
                public void d(UploadObjectRequest r4) {
                    if (i0.c(this.a.b.a) == null) goto L5;
                    i0.c(this.a.b.a).a();
                L5:
                    com.yy.base.logger.m.l("SelectPhotoPresenter", "上传视频:%s", new Object[]{r4.mUrl});
                    if (i0.b(this.a.b.a) == null) goto L9;
                    i0.b(this.a.b.a).onSuccess(r4.mUrl, this.a.a);
                    return;
                }
            }

            RunnableC2165a(a r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String r0 = i0.d(this.b.a, "feedback/video/", this.a, ".mp4");
                if (com.yy.base.utils.r.e(r0) == true) goto L6;
                ((com.yy.appbase.service.y) ServiceManagerProxy.c().U(com.yy.appbase.service.y.class)).bf(r0, this.a, new C2166a(this));
                return;
            L6:
                if (i0.c(this.b.a) == null) goto L9;
                i0.c(this.b.a).a();
            L9:
                if (i0.b(this.b.a) == null) goto L13;
                i0.b(this.b.a).onFail(-4, "path of video is empty, please makesure photo you select is valid");
                return;
            }
        }

        a(i0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(String r4) {
            if (TextUtils.isEmpty(r4) == true) goto L5;
            String r0 = r4.toLowerCase();
            if (r0.endsWith(".3gp") == false) goto L10;
        L15:
            com.yy.appbase.ui.dialog.m0 r1 = new com.yy.appbase.ui.dialog.m0();
            if (i0.c(this.a) == null) goto L18;
            i0.c(this.a).x(r1);
        L18:
            ToastUtils.m(com.yy.base.g.b, R.string.tips_video_report_upload, 0);
            com.yy.base.taskexecutor.u.q(new RunnableC2165a(this, r4));
            return;
        L10:
            if (r0.endsWith(".mp4") == true) goto L15;
            if (r0.endsWith(".mkv") == true) goto L15;
            i0 r2 = this.a;
            i0.f(r2, r4, i0.e(r2), i0.b(this.a));
            return;
        L5:
            if (i0.b(this.a) == null) goto L20;
            i0.b(this.a).onFail(-3, "path of image is empty, please makesure photo you select is valid");
            return;
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void j8() {
            com.yy.appbase.service.callback.l.b(this);
        }

        @Override // com.yy.appbase.service.callback.m
        public void onBackPress() {
            if (i0.b(this.a) == null) goto L6;
            i0.b(this.a).onFail(-6, "back press");
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ d b;
        final /* synthetic */ i0 c;

        b(i0 r1, String r2, d r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            i0.g(this.c, this.a, this.b);
        }
    }

    class c implements com.yy.base.image.compress.h {
        final /* synthetic */ d a;
        final /* synthetic */ i0 b;

        c(i0 r1, d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.base.image.compress.h
        public void a(File r3) {
            String r4 = r3.getAbsolutePath();
            String r0 = i0.i(r4);
            d r1 = this.a;
            if (r1 == null) goto L6;
            r1.onSuccess(r0, r4);
            return;
        }

        @Override // com.yy.base.image.compress.h
        public void b(CopyOnWriteArrayList<com.yy.base.image.compress.a> r1) {
        }

        @Override // com.yy.base.image.compress.h
        public void onError(Throwable r5) {
            com.yy.base.logger.m.e("FTCustomerServiceBase", r5);
            d r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFail(-2, "compress image fail,error msg: " + r5.getMessage());
            return;
        }

        @Override // com.yy.base.image.compress.h
        public void onStart() {
        }
    }

    public interface d {
        void onFail(int r1, String r2);

        void onSuccess(String r1, String r2);
    }

    public i0(com.yy.framework.core.ui.dialog.frame.h r2) {
        this.d = new a(this);
        this.a = r2;
    }

    public static /* synthetic */ boolean a(String r0) {
        return j(r0);
    }

    static /* synthetic */ d b(i0 r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h c(i0 r0) {
        return r0.a;
    }

    static /* synthetic */ String d(i0 r0, String r1, String r2, String r3) {
        return r0.h(r1, r2, r3);
    }

    static /* synthetic */ int e(i0 r0) {
        return r0.c;
    }

    static /* synthetic */ void f(i0 r0, String r1, int r2, d r3) {
        r0.m(r1, r2, r3);
    }

    static /* synthetic */ void g(i0 r0, String r1, d r2) {
        r0.o(r1, r2);
    }

    private String h(String r12, String r13, String r14) {
        File r5 = new File(r13);     // Catch: Exception -> L15
        if (r5.length() <= 62914560) goto L7;
        ToastUtils.m(com.yy.base.g.b, R.string.tips_video_report_too_large, 0);     // Catch: Exception -> L15
        com.yy.base.logger.m.l("SelectPhotoPresenter", "getFileName too large, size:%s", new Object[]{Long.valueOf(r5.length())});     // Catch: Exception -> L15
        return "";
    L7:
        String r2 = w1.N(r5, 1000);     // Catch: Exception -> L15
        if (TextUtils.isEmpty(r2) == false) goto L10;
        r2 = com.yy.appbase.account.b.n() + "_" + com.yy.base.utils.n0.g(r13) + "_" + System.currentTimeMillis();     // Catch: Exception -> L15
    L10:
        int r0 = r13.lastIndexOf(".");     // Catch: Exception -> L15
        if (r0 < 0) goto L14;
        r14 = r13.substring(r0);     // Catch: Exception -> L15
    L14:
        return r12 + r2 + r14;
    L15:
        e = move-exception;
        com.yy.base.logger.m.l("SelectPhotoPresenter", "getFileName error:%s", new Object[]{e.toString()});
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static String i(String r3) {
        ?? r0 = TextUtils.isEmpty(r3);
        String r1 = null;
        r1 = null;
        r1 = null;
        ?? r2 = 0;
        if (r0 == 0) goto L38;
        return null;
    L38:
        FileInputStream r4 = new FileInputStream(r3);     // Catch: Throwable -> L13 Exception -> L15
        byte[] r5 = new byte[r4.available()];     // Catch: Exception -> L11 Throwable -> L21
        r4.read(r5);     // Catch: Exception -> L11 Throwable -> L21
        r1 = Base64.encodeToString(r5, 0);     // Catch: Exception -> L11 Throwable -> L21
        r4.close();     // Catch: IOException -> L9
        r0 = r4;
    L29:
    L20:
        return r1;
    L11:
        e = e;
    L17:
        e.printStackTrace();     // Catch: Throwable -> L21
        r0 = r4;
        if (r4 == null) goto L29;
        r4.close();     // Catch: IOException -> L9
        r0 = r4;
        goto L29
    L15:
        e = e;
        r4 = null;
    L13:
        th = th;
    L23:
        if (r2 != 0) goto L36;
    L28:
        throw th;
    L36:
        r2.close();     // Catch: IOException -> L26
    L26:
        e = move-exception;
        e.printStackTrace();
    L21:
        th = th;
        r2 = r0;
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L20
    }

    private static /* synthetic */ boolean j(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L7:
        return false;
    L5:
        if (r1.toLowerCase().endsWith(".gif") == true) goto L7;
        return true;
    }

    private void k(int r5) {
        ToastUtils.m(com.yy.base.g.b, R.string.tips_video_select_too_large, 0);
        AlbumConfig r0 = new AlbumConfig();
        r0.maxCount = 1;
        r0.type = r5;
        r0.styleType = 4;
        r0.mMediaMode = 4;
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.camera.base.a.class)).iJ("FTCustomerServiceBase", 6, r0, this.d);
    }

    private void l(String r3, int r4, @Nullable d r5) {
        String r0 = w1.b0(com.yy.base.g.b, "").getPath();
        Luban.q(com.yy.base.g.b).p(r3).l(r4).s(r0).k(new h0()).r(new c(this, r5)).m();
    }

    private void m(String r3, int r4, @Nullable d r5) {
        l(r3, r4, r5);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("FTCustomerServiceBase", e);
        if (r5 == null) goto L11;
        r5.onFail(-2, "compress image fail,error msg: " + e.getMessage());
        return;
    }

    private void o(@NonNull String r9, @Nullable d r10) {
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js openCameraOrAlbum and param: %s", new Object[]{r9});
        JSONObject r11 = com.yy.base.utils.json.a.f(r9);     // Catch: Exception -> L21
        int r6 = r11.optInt("type");     // Catch: Exception -> L21
        int r12 = r11.optInt("quality");     // Catch: Exception -> L21
        if (r12 > 0) goto L6;
        r12 = 100;
    L6:
        this.c = r12;
        this.b = r10;
        if (r6 != 2) goto L10;
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js openCameraOrAlbum and type: %d", new Object[]{2});
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.camera.base.a.class)).YK("FTCustomerServiceBase", this.d);
        return;
    L10:
        if (r6 != 3) goto L13;
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js openCameraOrAlbum and type: %d", new Object[]{3});
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.camera.base.a.class)).nj("FTCustomerServiceBase", 3, 0, this.d);
        return;
    L13:
        if (r6 != 4) goto L16;
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js openCameraOrAlbum and type: %d", new Object[]{4});
        k(1);
        return;
    L16:
        if (r6 != 5) goto L18;
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js openCameraOrAlbum and type: %d", new Object[]{5});
        k(3);
        return;
    L18:
        if (r10 == null) goto L32;
        r10.onFail(-1, "illegal param");
        return;
    L32:
        return;
    L21:
        e = move-exception;
        com.yy.base.logger.m.e("FTCustomerServiceBase", e);
        if (r10 == null) goto L33;
        r10.onFail(-1, "illegal param");
        return;
    }

    public void n(@NonNull String r2, @Nullable d r3) {
        if (com.yy.base.taskexecutor.u.O() == true) goto L5;
        com.yy.base.taskexecutor.u.W(new b(this, r2, r3));
        return;
    L5:
        o(r2, r3);
    }
}
