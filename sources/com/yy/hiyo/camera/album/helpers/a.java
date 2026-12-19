package com.yy.hiyo.camera.album.helpers;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.c0;
import com.yy.appbase.service.g0;
import com.yy.base.utils.a1;
import com.yy.base.utils.x1;
import com.yy.framework.core.a0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.camera.album.helpers.a$a, reason: collision with other inner class name */
    public interface InterfaceC1190a {
        void a(boolean r1);
    }

    public static final class b implements c0 {
        final /* synthetic */ String a;
        final /* synthetic */ InterfaceC1190a b;
        final /* synthetic */ Point c;

        b(String r1, InterfaceC1190a r2, Point r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.service.callback.c0
        public void c(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "imageUrl");
            com.yy.base.featurelog.c.k("onAddPhotoClick success path = " + this.a + " imageUrl = " + r4);
            com.yy.base.featurelog.d.b("FTAddAvatarProfile", "onAddPhotoClick success path=%s, imageUrl=%s", new Object[]{this.a, r4});
            InterfaceC1190a r6 = this.b;
            if (r6 == null) goto L5;
            r6.a(true);
        L5:
            a.a(a.a, r4, this.c);
            z.i().l(y.b(a0.B, Boolean.TRUE));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "click").p("element_id", "10016"));
        }

        @Override // com.yy.appbase.service.callback.b0
        public void k(int r2, @Nullable String r3, @Nullable String r4) {
            com.yy.base.featurelog.c.k("onAddPhotoClick onResponseError response = " + r4);
            com.yy.base.featurelog.d.b("FTAddAvatarProfile", "onAddPhotoClick onResponseError response = " + r4, new Object[0]);
            InterfaceC1190a r5 = this.b;
            if (r5 == null) goto L6;
            r5.a(false);
            return;
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(@Nullable com.hiyo.grace.g<?> r2, @Nullable Exception r3, int r4) {
            com.yy.base.featurelog.c.k("onAddPhotoClick onError = " + r3);
            com.yy.base.featurelog.d.b("FTAddAvatarProfile", "onAddPhotoClick onError = " + r3, new Object[0]);
            InterfaceC1190a r5 = this.b;
            if (r5 == null) goto L6;
            r5.a(false);
            return;
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    public static final /* synthetic */ void a(a r0, String r1, Point r2) {
        r0.b(r1, r2);
    }

    private final void b(String r5, Point r6) {
        int r0 = a1.f().m();
        int r1 = a1.f().m();
        if (r6 == null) goto L7;
        int r2 = r6.x;
        if (r2 <= 0) goto L7;
        r1 = r6.y;
        r0 = r2;
    L7:
        com.yy.base.logger.m.l("AlbumUploadUtils", "updateAlbumToBbs imageUrl:%s,width=%d,height=%d", new Object[]{r5, Integer.valueOf(r0), Integer.valueOf(r1)});
        PostImage r7 = new PostImage();
        r7.setMUrl(r5);
        r7.setMWidth(Integer.valueOf(r0));
        r7.setMHeight(Integer.valueOf(r1));
        v.r().d(com.yy.hiyo.user.base.e.h, -1, -1, r7);
    }

    @JvmStatic
    public static final void c(@NotNull Context r2, @NotNull String r3, @Nullable InterfaceC1190a r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "path");
        Point r5 = x1.h(r2.getContentResolver(), Uri.fromFile(new File(r3)));
        ((g0) ServiceManagerProxy.getService(g0.class)).di(r3, new b(r3, r4, r5));
    }
}
