package com.yy.hiyo.im.session.viewmodel;

import android.app.Activity;
import com.yy.appbase.kvo.CheckStatus;
import com.yy.appbase.kvo.moduledata.PlatformPermissionModuleData;
import com.yy.appbase.service.model.NetCheckUpload;
import com.yy.base.event.kvo.KvoMethodAnnotation;

/* JADX INFO: loaded from: classes8.dex */
public class l {
    private CheckStatus a;
    private CheckStatus b;
    private CheckStatus c;
    private CheckStatus d;
    private com.yy.appbase.kvomodule.module.b e;
    private Activity f;
    private com.yy.hiyo.im.session.interfaces.i g;
    private boolean h;
    private com.yy.location.a i;

    class a implements com.yy.location.a {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // com.yy.location.a
        public void onLocationChanged(com.yy.location.e r2, boolean r3) {
            if (l.a(this.a) == null) goto L6;
            l.a(this.a).setValue("hasUpload", Boolean.TRUE);
            return;
        }
    }

    class b implements com.yy.appbase.kvomodule.e.a {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.kvomodule.e.a
        public void a() {
            l.c(this.a, (com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class));
            if (l.b(this.a) == null) goto L5;
            return;
        L5:
            if (com.yy.base.g.f == true) goto L8;
            return;
        L8:
            throw new RuntimeException("MultiPlatFormBizDataModel can be use only after register PlatformPermissionModule!!");
        }
    }

    public l(Activity r2, com.yy.hiyo.im.session.interfaces.i r3) {
        this.i = new a(this);
        this.f = r2;
        this.g = r3;
        if (com.yy.appbase.kvomodule.e.o() == false) goto L11;
        com.yy.appbase.kvomodule.module.b r4 = (com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class);
        this.e = r4;
        if (r4 == null) goto L7;
        return;
    L7:
        if (com.yy.base.g.f == true) goto L10;
        return;
    L10:
        throw new RuntimeException("MultiPlatFormBizDataModel can be use only after register PlatformPermissionModule!!");
    L11:
        com.yy.appbase.kvomodule.e.a(new b(this));
    }

    static /* synthetic */ CheckStatus a(l r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.appbase.kvomodule.module.b b(l r0) {
        return r0.e;
    }

    static /* synthetic */ com.yy.appbase.kvomodule.module.b c(l r0, com.yy.appbase.kvomodule.module.b r1) {
        r0.e = r1;
        return r1;
    }

    public void d() {
        if (this.e != null) goto L5;
        this.e = (com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class);
    L5:
        com.yy.appbase.kvomodule.module.b r0 = this.e;
        if (r0 == null) goto L17;
        CheckStatus r1 = this.a;
        if (r1 == null) goto L10;
        r0.Y(r1.permissionState);
    L10:
        this.e.q(this.f);
        CheckStatus r2 = this.b;
        if (r2 == null) goto L13;
        this.e.o0(this.f, r2.permissionState);
    L13:
        CheckStatus r3 = this.d;
        if (r3 == null) goto L18;
        this.e.s0(r3.permissionState);
        return;
    L18:
        return;
    }

    public boolean e() {
        CheckStatus r0 = this.a;
        if (r0 != null) goto L5;
    L6:
        CheckStatus r1 = this.b;
        if (r1 != null) goto L9;
    L10:
        CheckStatus r2 = this.d;
        if (r2 != null) goto L13;
    L14:
        CheckStatus r3 = this.c;
        if (r3 != null) goto L17;
        return false;
    L17:
        if (r3.permissionState != CheckStatus.AUTH) goto L25;
        return true;
    L25:
        return false;
    L13:
        if (r2.permissionState != CheckStatus.AUTH) goto L14;
        return true;
    L9:
        if (r1.permissionState != CheckStatus.AUTH) goto L10;
        return true;
    L5:
        if (r0.permissionState != CheckStatus.AUTH) goto L6;
        return true;
    }

    public void f() {
        PlatformPermissionModuleData r0 = (PlatformPermissionModuleData) com.yy.appbase.kvomodule.e.k(com.yy.appbase.kvomodule.module.b.class);
        if (this.a != null) goto L6;
        CheckStatus r1 = r0.facebookState;
        this.a = r1;
        com.yy.base.event.kvo.a.a(r1, this, "onUploadFacebookEvent");
        com.yy.base.event.kvo.a.a(this.a, this, "onFacebookPermissionChange");
        com.yy.base.event.kvo.a.a(this.a.checkNeedUpload, this, "onFbCheckNeeUploadEvent");
    L6:
        if (this.b != null) goto L9;
        CheckStatus r2 = r0.contactState;
        this.b = r2;
        com.yy.base.event.kvo.a.a(r2, this, "onUploadContactEvent");
        com.yy.base.event.kvo.a.a(this.b, this, "onContactPermissionChange");
        com.yy.base.event.kvo.a.a(this.b.checkNeedUpload, this, "onContactCheckNeeUploadEvent");
    L9:
        if (this.c != null) goto L12;
        CheckStatus r3 = r0.locationState;
        this.c = r3;
        com.yy.base.event.kvo.a.a(r3, this, "onLocationPermissionChange");
        com.yy.base.event.kvo.a.a(this.c, this, "onUploadLocationEvent");
    L12:
        if (this.d != null) goto L15;
        CheckStatus r4 = r0.zaloState;
        this.d = r4;
        com.yy.base.event.kvo.a.a(r4, this, "onZaloPermissionChange");
        return;
    }

    public boolean g() {
        CheckStatus r0 = this.a;
        if (r0 == null) goto L18;
        int r1 = r0.permissionState;
        if (r1 != CheckStatus.UNAUTH) goto L7;
    L8:
        CheckStatus r2 = this.b;
        if (r2 == null) goto L21;
        int r3 = r2.permissionState;
        int r4 = CheckStatus.UNAUTH;
        if (r3 != r4) goto L22;
        CheckStatus r5 = this.c;
        if (r5 != null) goto L15;
        return false;
    L15:
        if (r5.permissionState != r4) goto L24;
        return true;
    L24:
        return false;
    L22:
        return false;
    L21:
        return false;
    L7:
        if (r1 == CheckStatus.EXPIRE) goto L8;
        return false;
    L18:
        return false;
    }

    public void h() {
        this.h = false;
        com.yy.location.d.i(this.i);
    }

    public void i() {
        if (this.h == false) goto L5;
        return;
    L5:
        this.h = true;
        com.yy.location.d.i(this.i);
        com.yy.location.d.c(this.i);
        d();
        com.yy.appbase.kvomodule.module.b r0 = this.e;
        if (r0 == null) goto L9;
        r0.n0(null);
        this.e.e(null);
        return;
    }

    @KvoMethodAnnotation(name = "finishCheck", sourceClass = NetCheckUpload.class, thread = 1)
    public void onContactCheckNeeUploadEvent(com.yy.base.event.kvo.b r3) {
        CheckStatus r4 = this.b;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.hasUpload == true) goto L22;
        this.g.a(1, r4.checkNeedUpload);
        if (this.b.checkNeedUpload.dataStatus.isSuccess() == true) goto L10;
        return;
    L10:
        if (this.b.checkNeedUpload.need == true) goto L12;
        return;
    L12:
        if (this.e != null) goto L14;
        this.e = (com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class);
    L14:
        com.yy.appbase.kvomodule.module.b r5 = this.e;
        if (r5 == null) goto L21;
        r5.o0(this.f, this.b.permissionState);
        return;
    L21:
        return;
    }

    @KvoMethodAnnotation(name = "permissionState", sourceClass = CheckStatus.class, thread = 1)
    public void onContactPermissionChange(com.yy.base.event.kvo.b r3) {
        com.yy.base.event.kvo.e r4 = r3.t();
        CheckStatus r0 = this.b;
        if (r4 != r0) goto L17;
        if (r0 == null) goto L18;
        int r5 = r0.permissionState;
        if (r5 == CheckStatus.UNCHECK) goto L21;
        this.g.b(1, r5);
        if (this.b.permissionState == CheckStatus.AUTH) goto L11;
        return;
    L11:
        if (this.e != null) goto L13;
        this.e = (com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class);
    L13:
        com.yy.appbase.kvomodule.module.b r6 = this.e;
        if (r6 == null) goto L20;
        r6.k0();
        return;
    L20:
        return;
    L21:
        return;
    L18:
        return;
    }

    @KvoMethodAnnotation(name = "permissionState", sourceClass = CheckStatus.class, thread = 1)
    public void onFacebookPermissionChange(com.yy.base.event.kvo.b r3) {
        com.yy.base.event.kvo.e r4 = r3.t();
        CheckStatus r0 = this.a;
        if (r4 != r0) goto L17;
        if (r0 == null) goto L18;
        int r5 = r0.permissionState;
        if (r5 == CheckStatus.UNCHECK) goto L21;
        this.g.b(0, r5);
        if (this.a.permissionState == CheckStatus.AUTH) goto L11;
        return;
    L11:
        if (this.e != null) goto L13;
        this.e = (com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class);
    L13:
        com.yy.appbase.kvomodule.module.b r6 = this.e;
        if (r6 == null) goto L20;
        r6.r();
        return;
    L20:
        return;
    L21:
        return;
    L18:
        return;
    }

    @KvoMethodAnnotation(name = "finishCheck", sourceClass = NetCheckUpload.class, thread = 1)
    public void onFbCheckNeeUploadEvent(com.yy.base.event.kvo.b r3) {
        CheckStatus r4 = this.a;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.hasUpload == true) goto L22;
        this.g.a(0, r4.checkNeedUpload);
        if (this.a.checkNeedUpload.dataStatus.isSuccess() == true) goto L10;
        return;
    L10:
        if (this.a.checkNeedUpload.need == true) goto L12;
        return;
    L12:
        if (this.e != null) goto L14;
        this.e = (com.yy.appbase.kvomodule.module.b) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.b.class);
    L14:
        com.yy.appbase.kvomodule.module.b r5 = this.e;
        if (r5 == null) goto L21;
        r5.Y(this.a.permissionState);
        return;
    L21:
        return;
    }

    @KvoMethodAnnotation(name = "permissionState", sourceClass = CheckStatus.class, thread = 1)
    public void onLocationPermissionChange(com.yy.base.event.kvo.b r3) {
        com.yy.base.event.kvo.e r4 = r3.t();
        CheckStatus r0 = this.c;
        if (r4 != r0) goto L15;
        if (r0 == null) goto L16;
        int r5 = r0.permissionState;
        if (r5 == CheckStatus.UNCHECK) goto L18;
        this.g.b(2, r5);
        if (com.yy.location.d.f(true) == null) goto L12;
        this.c.setValue("hasUpload", Boolean.TRUE);
    L12:
        if (this.c.permissionState != CheckStatus.AUTH) goto L17;
        com.yy.location.d.h();
        return;
    L17:
        return;
    L18:
        return;
    L16:
        return;
    }

    @KvoMethodAnnotation(name = "hasUpload", sourceClass = CheckStatus.class, thread = 1)
    public void onUploadContactEvent(com.yy.base.event.kvo.b r3) {
        CheckStatus r4 = this.b;
        if (r4 != null) goto L5;
        return;
    L5:
        this.g.c(1, r4.hasUpload);
    }

    @KvoMethodAnnotation(name = "hasUpload", sourceClass = CheckStatus.class, thread = 1)
    public void onUploadFacebookEvent(com.yy.base.event.kvo.b r3) {
        CheckStatus r4 = this.a;
        if (r4 != null) goto L5;
        return;
    L5:
        this.g.c(0, r4.hasUpload);
    }

    @KvoMethodAnnotation(name = "hasUpload", sourceClass = CheckStatus.class, thread = 1)
    public void onUploadLocationEvent(com.yy.base.event.kvo.b r3) {
        CheckStatus r4 = this.c;
        if (r4 != null) goto L5;
        return;
    L5:
        this.g.c(2, r4.hasUpload);
    }

    @KvoMethodAnnotation(name = "permissionState", sourceClass = CheckStatus.class, thread = 1)
    public void onZaloPermissionChange(com.yy.base.event.kvo.b r3) {
        com.yy.base.event.kvo.e r4 = r3.t();
        CheckStatus r0 = this.d;
        if (r4 != r0) goto L10;
        if (r0 == null) goto L11;
        int r5 = r0.permissionState;
        if (r5 == CheckStatus.UNCHECK) goto L12;
        this.g.b(3, r5);
        return;
    L12:
        return;
    L11:
        return;
    }
}
