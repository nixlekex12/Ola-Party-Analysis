package com.yy.hiyo.camera.camera;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class e implements t {
    private d a;
    private r b;
    private boolean c;
    private String d;
    private boolean e;
    private CopyOnWriteArrayList<com.yy.base.image.compress.a> f;

    class a implements com.yy.base.image.compress.h {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.base.image.compress.h
        public void a(File r4) {
            e.c(this.a).TO();
            e.e(this.a, r4.getPath());
            boolean r5 = e.c(this.a).LO();
            com.yy.base.featurelog.d.b(e.c(this.a).j, "handlerUploadPage onSelected is TakePhoto = " + r5, new Object[0]);
            if (r5 == false) goto L6;
            this.a.u();
            return;
        L6:
            e.f(this.a);
        }

        @Override // com.yy.base.image.compress.h
        public void b(CopyOnWriteArrayList<com.yy.base.image.compress.a> r4) {
            e.g(this.a).clear();
            int r0 = 0;
        L4:
            if (r0 >= r4.size()) goto L12;
            if (r4.get(r0).c != 0) goto L9;
            com.yy.base.image.compress.a r1 = r4.get(r0);
            r1.c = w0.i();
        L9:
            if (r4.get(r0).d != 0) goto L11;
            com.yy.base.image.compress.a r2 = r4.get(r0);
            r2.d = w0.f();
        L11:
            r0 = r0 + 1;
            goto L4
        L12:
            e.g(this.a).addAll(r4);
        }

        @Override // com.yy.base.image.compress.h
        public void onError(Throwable r4) {
            com.yy.base.featurelog.d.b(e.c(this.a).j, "handlerUploadPage onError e = " + r4, new Object[0]);
            e.c(this.a).TO();
            e.c(this.a).hP();
        }

        @Override // com.yy.base.image.compress.h
        public void onStart() {
            e.c(this.a).mP();
        }
    }

    class b implements Runnable {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.h(this.a, true);
        }
    }

    class c implements com.yy.base.image.compress.h {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

        c(e r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.base.image.compress.h
        public void a(File r2) {
            e.c(this.b).TO();
            e.e(this.b, r2.getPath());
            e.c(this.b).GO(e.d(this.b));
            if (p1.n(this.a, e.d(this.b)) == true) goto L6;
            e.j(this.b, this.a);
            return;
        }

        @Override // com.yy.base.image.compress.h
        public void b(CopyOnWriteArrayList<com.yy.base.image.compress.a> r1) {
        }

        @Override // com.yy.base.image.compress.h
        public void onError(Throwable r1) {
            e.c(this.b).TO();
            e.c(this.b).hP();
        }

        @Override // com.yy.base.image.compress.h
        public void onStart() {
            if (e.i(this.b) == false) goto L6;
            e.c(this.b).mP();
            return;
        }
    }

    public e(@NonNull d r2, boolean r3) {
        this.c = true;
        this.e = true;
        this.f = new CopyOnWriteArrayList();
        this.a = r2;
        this.c = r3;
    }

    static /* synthetic */ d c(e r0) {
        return r0.a;
    }

    static /* synthetic */ String d(e r0) {
        return r0.d;
    }

    static /* synthetic */ String e(e r0, String r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ void f(e r0) {
        r0.t();
    }

    static /* synthetic */ CopyOnWriteArrayList g(e r0) {
        return r0.f;
    }

    static /* synthetic */ boolean h(e r0, boolean r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ boolean i(e r0) {
        return r0.o();
    }

    static /* synthetic */ void j(e r0, String r1) {
        r0.k(r1);
    }

    private void k(String r1) {
        if (r1 == null) goto L5;
        w1.x0(r1);
        return;
    }

    private void n() {
        this.f.clear();
        com.yy.base.featurelog.d.b(this.a.j, "handlerUploadPage", new Object[0]);
        this.a.IO(this.d, new a(this));
    }

    private boolean o() {
        if (this.a.kD() == 2) goto L5;
    L8:
        return true;
    L5:
        if (this.a.OO() != 2) goto L8;
        return false;
    }

    private void t() {
        com.yy.base.featurelog.d.b(this.a.j, "showPicture", new Object[0]);
        d r0 = this.a;
        if (r0 == null) goto L13;
        if (r0.MO() != 4) goto L13;
        if (((com.yy.hiyo.videorecord.u) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.u.class)).Ln(this.d) <= 5.0d) goto L9;
        ToastUtils.m(com.yy.base.g.b, R.string.toast_video_duration_10s, 0);
        this.a.hP();
        return;
    L9:
        r r1 = this.b;
        if (r1 == null) goto L26;
    L16:
        r1.ob(this.d);
        return;
    L26:
        return;
    L13:
        if (this.c == false) goto L17;
        r1 = this.b;
        if (r1 != null) goto L16;
        return;
    L17:
        Bitmap r2 = com.yy.base.imageloader.o.c(this.d, com.yy.base.imageloader.d.b(), true);
        if (r2 != null) goto L21;
        com.yy.base.featurelog.d.b(this.a.j, "showPicture bitmap is null", new Object[0]);
        this.a.hP();
        return;
    L21:
        r r3 = this.b;
        if (r3 == null) goto L29;
        r3.b7(r2);
        return;
    }

    @Override // com.yy.hiyo.camera.camera.t
    public void a(@Nullable File r3) {
        com.yy.base.logger.m.l("CameraPresenter", "onBitmapSaveError", new Object[0]);
        this.a.hP();
        this.a.TO();
    }

    @Override // com.yy.hiyo.camera.camera.t
    public void b(@Nullable File r3) {
        if (r3 != null) goto L5;
        com.yy.base.logger.m.l("CameraPresenter", "onBitmapSaveSuccess file is null", new Object[0]);
        this.a.hP();
        return;
    L5:
        d r0 = this.a;
        if (r0 != null) goto L8;
    L11:
        String r4 = r3.getPath();
        this.a.IO(r4, new c(this, r4));
        return;
    L8:
        if (r0.MO() != 4) goto L11;
        this.a.TO();
        String r5 = r3.getPath();
        this.d = r5;
        this.a.GO(r5);
    }

    public float l() {
        return this.a.KO();
    }

    public void m(String[] r3, int r4) {
        if (r3 != null) goto L5;
    L15:
        com.yy.base.logger.m.l("CameraPresenter", "handleResult paths is error", new Object[0]);
        com.yy.base.featurelog.d.b(this.a.j, "handleResult paths is error", new Object[0]);
        this.a.hP();
        return;
    L5:
        if (r3.length == 0) goto L15;
        if (TextUtils.isEmpty(r3[0]) == true) goto L15;
        this.d = r3[0];
        if (this.c == false) goto L13;
        n();
        return;
    L13:
        t();
    }

    public void p() {
        com.yy.base.logger.m.l("CameraPresenter", "onCancel", new Object[0]);
        com.yy.base.featurelog.d.b(this.a.j, "onCancel", new Object[0]);
        this.a.YO();
        this.f.clear();
    }

    public void q() {
        if (this.e == true) goto L5;
        return;
    L5:
        this.e = false;
        if (this.c == false) goto L9;
        this.a.GO(this.d);
    L12:
        this.a.fP(this.f);
        return;
    L9:
        if (o() == false) goto L11;
        this.a.mP();
    L11:
        this.b.b8();
        goto L12
    }

    public void r() {
        this.a.hP();
    }

    public void s(r r1) {
        this.b = r1;
    }

    public void u() {
        com.yy.base.featurelog.d.b(this.a.j, "upload mImageUrls = " + this.d, new Object[0]);
        if (TextUtils.isEmpty(this.d) == false) goto L6;
        com.yy.base.logger.m.l("CameraPresenter", "upload imageUrl is empty", new Object[0]);
        this.a.hP();
        return;
    L6:
        Bundle r0 = new Bundle();
        r0.putString("key_image_path", this.d);
        this.a.iP(r0, false);
        com.yy.base.taskexecutor.u.r(new b(this), 1000);
    }
}
