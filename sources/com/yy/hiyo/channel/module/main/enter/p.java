package com.yy.hiyo.channel.module.main.enter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.live.party.R;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.EnterParam;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class p {
    private static String a = "";

    class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.appbase.common.c b;

        a(String r1, com.yy.appbase.common.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r4) {
            Object[] r0 = new Object[2];
            r0[0] = this.a;
            if (r4 == null) goto L5;
            String r5 = r4.toString();
        L6:
            r0[1] = r5;
            com.yy.base.logger.m.l("LoadingBgHellper", "preload fail:%s, reason:%s!", r0);
            com.yy.appbase.common.c r6 = this.b;
            if (r6 == null) goto L10;
            r6.onFinish();
            return;
        L10:
            return;
        L5:
            r5 = "";
            goto L6
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r3) {
            com.yy.base.logger.m.l("LoadingBgHellper", "preload success url: " + this.a, new Object[0]);
            com.yy.appbase.common.c r4 = this.b;
            if (r4 == null) goto L6;
            r4.onFinish();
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

    static {
    }

    private static String a(String r1) {
        if (r1.contains("?x-oss-process=image") == false) goto L5;
        return r1;
    L5:
        return r1 + x1.u();
    }

    public static BitmapDrawable b(String r4) {
        String r5 = a(r4);
        if (TextUtils.isEmpty(a) == false) goto L5;
    L7:
        BitmapDrawable r0 = com.yy.base.imageloader.g.k(r5);
        if (r0 == null) goto L11;
        com.yy.base.logger.m.l("LoadingBgHellper", "getBitmapDrawableFromCache success:%s!", new Object[]{r5});
        a = r5;
        return r0;
    L11:
        com.yy.base.logger.m.l("LoadingBgHellper", "getBitmapDrawableFromCache fail:%s!", new Object[]{r5});
        return null;
    L5:
        if (a.equals(r5) == true) goto L7;
        h(a);
        goto L7
    }

    public static int c() {
        return R.drawable.icon_end_page_bg;
    }

    public static void d(Context r2, String r3, com.yy.appbase.common.c r4) {
        String r5 = a(r3);
        BitmapDrawable r0 = com.yy.base.imageloader.g.k(r5);
        if (r0 != null) goto L5;
    L11:
        f(r2, r5, r4);
        return;
    L5:
        if (r0.getBitmap() == null) goto L11;
        if (r0.getBitmap().isRecycled() == true) goto L11;
        if (r4 == null) goto L13;
        r4.onFinish();
        return;
    }

    public static void e(Context r2, EnterParam r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        String r4 = (String) r3.getExtra("live_cover_url", "");
        if (p1.E(r4) == false) goto L7;
        return;
    L7:
        d(r2, r4, null);
    }

    private static void f(Context r7, String r8, com.yy.appbase.common.c r9) {
        if (com.yy.base.g.a() != 1) goto L6;
        int r0 = a1.f().m() / 6;
    L9:
        com.yy.base.logger.m.l("LoadingBgHellper", "preloadLoadingBgInner url: " + r8, new Object[0]);
        com.yy.base.imageloader.g.t0(r7, r8, new a(r8, r9)).I(true).w(true).y(r0, r0).u(DecodeFormat.PREFER_RGB_565).C(new com.bumptech.glide.load.resource.bitmap.e[]{new com.yy.base.imageloader.transform.e(), new com.yy.base.imageloader.transform.a(20)}).m();
        return;
    L6:
        if (com.yy.base.g.a() != 2) goto L8;
        r0 = a1.f().m() / 5;
        goto L9
    L8:
        r0 = a1.f().m() / 4;
        goto L9
    }

    public static void g(String r0) {
    }

    public static void h(@Nullable String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return;
    L5:
        g(r1);
    }
}
