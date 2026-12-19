package com.yy.hiyo.camera;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.a0;
import com.yy.framework.core.m;
import com.yy.hiyo.camera.camera.i;
import com.yy.hiyo.camera.photo.f;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class CameraModuleLoader extends com.yy.appbase.core.a {
    public CameraModuleLoader() {
    }

    public static /* synthetic */ com.yy.hiyo.camera.base.a g(m r0, c0 r1) {
        return lambda$afterEnvInit$0(r0, r1);
    }

    private static /* synthetic */ com.yy.hiyo.camera.base.a lambda$afterEnvInit$0(m r0, c0 r1) {
        return new i(r0);
    }

    private static void registerAblumSelectController() {
        int[] r0 = {com.yy.hiyo.camera.base.ablum_select.a.a, com.yy.hiyo.camera.base.ablum_select.a.b, com.yy.hiyo.camera.base.ablum_select.a.c};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.hiyo.camera.base.ablum_select.ablum.a.class, new d());
    }

    private static void registerAlbumSelectPreviewController() {
        int[] r0 = {com.yy.hiyo.camera.base.ablum_select.a.e, com.yy.hiyo.camera.base.ablum_select.a.f};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.hiyo.camera.base.ablum_select.ablum.b.class, new a());
    }

    private static void registerPhotoController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_WINDOW_PHOTO, com.yy.framework.core.d.OPEN_WINDOW_PHOTO_FOR_POST, com.yy.framework.core.d.CLOSE_WINDOW_PHOTO, com.yy.framework.core.d.CLOSE_WINDOW_PHOTO_WHEN_MSG_REVOKED}, new int[]{a0.B}, f.class, new b());
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        ServiceManagerProxy.d().a(com.yy.hiyo.camera.base.a.class, new c());
        registerPhotoController();
        registerAblumSelectController();
        registerAlbumSelectPreviewController();
    }
}
