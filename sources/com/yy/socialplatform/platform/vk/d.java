package com.yy.socialplatform.platform.vk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.vk.sdk.api.model.VKApiPhoto;
import com.vk.sdk.api.model.VKPhotoArray;
import com.vk.sdk.api.photo.VKImageParameters;
import com.vk.sdk.api.photo.VKUploadImage;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.socialplatformbase.ShareClient;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.callback.k;
import com.yy.socialplatformbase.data.LoginErrorResult;
import com.yy.socialplatformbase.data.ShareData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class d {
    private com.yy.socialplatform.platform.vk.a a;
    private Context b;
    private com.vk.sdk.dialogs.c c;

    class a implements i {
        final /* synthetic */ ShareData a;
        final /* synthetic */ k b;
        final /* synthetic */ d c;

        a(d r1, ShareData r2, k r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void a(@NotNull LoginErrorResult r4) {
            k r5 = this.b;
            if (r5 == null) goto L6;
            r5.b(this.a, new RuntimeException("Token is invalid!"));
            return;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void b(@NotNull com.yy.socialplatformbase.data.c r3) {
            d.a(this.c, this.a, this.b);
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void onCancel() {
            k r0 = this.b;
            if (r0 == null) goto L6;
            r0.c(this.a);
            return;
        }
    }

    class b implements g.d {
        final /* synthetic */ com.vk.sdk.dialogs.d a;
        final /* synthetic */ ShareData b;
        final /* synthetic */ d c;

        b(d r1, com.vk.sdk.dialogs.d r2, ShareData r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r3) {
            m.d("VkShareManager", "onLoadFailed %s", new Object[]{r3.toString()});
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r6) {
            if (r6 == null) goto L11;
            VKPhotoArray r0 = new VKPhotoArray();
            r0.add(new VKApiPhoto("share-" + System.currentTimeMillis()));
            this.a.d(this.b.getTitle()).e(r0).a(new VKUploadImage[]{new VKUploadImage(r6, VKImageParameters.pngImage())}).c(d.c(this.c)).b("Link", this.b.getGotoUrl()).f(((Activity) d.b(this.c)).getFragmentManager(), "VK_SHARE_DIALOG");     // Catch: Exception -> L6
            return;
        L6:
            e = move-exception;
            m.l("VkShareManager", "shareToDynamics error %s", new Object[]{e.toString()});
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    class c implements com.vk.sdk.dialogs.c {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.vk.sdk.dialogs.d.a
        public void a(com.vk.sdk.api.c r3) {
            m.l("VkShareManager", "shareToDynamics onVkShareError", new Object[0]);
        }

        @Override // com.vk.sdk.dialogs.d.a
        public void b(int r4) {
            m.l("VkShareManager", "shareToDynamics onVkShareComplete", new Object[0]);
            y r0 = y.a(a0.f890J);
            r0.b = Boolean.TRUE;
            z.i().l(r0);
            ToastUtils.q(d.b(this.a), x0.k(R.string.tips_share_success), 0);
        }

        @Override // com.vk.sdk.dialogs.d.a
        public void c() {
            m.l("VkShareManager", "shareToDynamics onVkShareCancel", new Object[0]);
        }
    }

    public d(Context r2, com.yy.socialplatform.platform.vk.a r3) {
        this.c = new c(this);
        this.b = r2;
        this.a = r3;
    }

    static /* synthetic */ void a(d r0, ShareData r1, k r2) {
        r0.d(r1, r2);
    }

    static /* synthetic */ Context b(d r0) {
        return r0.b;
    }

    static /* synthetic */ com.vk.sdk.dialogs.c c(d r0) {
        return r0.c;
    }

    private void d(ShareData r3, k r4) {
        if (r3 != null) goto L6;
        m.d("VkShareManager", "share vk data is null", new Object[0]);
        return;
    L6:
        if (r3.isSystemShare == false) goto L12;
        ShareClient.instance.startSystemShare(this.b, r3);
        if (r4 == null) goto L15;
        r4.a(r3);
        return;
    L15:
        return;
    L12:
        if (r3.getTo() != 2) goto L16;
        f(r3, r4);
        return;
    }

    private void f(ShareData r8, k r9) {
        if (r8 != null) goto L4;
        return;
    L4:
        com.vk.sdk.dialogs.d r10 = new com.vk.sdk.dialogs.d();
        if (TextUtils.isEmpty(r8.getImgPath()) == false) goto L7;
        r10.d(r8.getText()).b(r8.getTitle(), r8.getGotoUrl()).c(this.c).f(((Activity) this.b).getFragmentManager(), "VK_SHARE_DIALOG");
        return;
    L7:
        g.J(this.b, r8.getImgPath(), new b(this, r10, r8), a1.f().m(), a1.f().e(), true);
    }

    public void e(ShareData r3, k r4) {
        com.yy.socialplatform.platform.vk.a r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        d(r3, r4);
        return;
    L5:
        if (r0.b() == true) goto L7;
        this.a.a(new a(this, r3, r4));
    }
}
