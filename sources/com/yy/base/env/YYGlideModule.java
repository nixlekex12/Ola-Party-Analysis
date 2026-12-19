package com.yy.base.env;

import android.content.Context;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.live.party.R;
import com.yy.base.utils.s;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
@GlideModule
public class YYGlideModule extends com.bumptech.glide.module.a {
    private static boolean a;

    public final class a extends com.bumptech.glide.load.engine.cache.d {
        final /* synthetic */ YYGlideModule c;

        /* JADX INFO: renamed from: com.yy.base.env.YYGlideModule$a$a, reason: collision with other inner class name */
        class C0803a implements com.bumptech.glide.load.engine.cache.d.a {
            final /* synthetic */ YYGlideModule a;
            final /* synthetic */ String b;
            final /* synthetic */ Context c;

            C0803a(YYGlideModule r1, String r2, Context r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.bumptech.glide.load.engine.cache.d.a
            public File a() {
                if (com.yy.base.g.f == true) goto L5;
            L9:
                File r0 = this.c.getCacheDir();
                if (r0 != null) goto L14;
                return null;
            L14:
                if (this.b != null) goto L16;
                return r0;
            L16:
                return new File(r0, this.b);
            L5:
                if (com.yy.base.utils.filestorage.b.l().x() == false) goto L9;
                if (com.yy.base.utils.filestorage.b.l().y() == false) goto L9;
                return com.yy.base.utils.filestorage.b.l().c(false, this.b);
            }
        }

        public a(YYGlideModule r2, Context r3, int r4) {
            this(r2, r3, "image_manager_disk_cache", r4);
        }

        public a(YYGlideModule r2, Context r3, String r4, int r5) {
            this.c = r2;
            super(new C0803a(r2, r4, r3), r5);
        }
    }

    static {
    }

    public YYGlideModule() {
    }

    public static String c() {
        if (com.yy.base.g.f == true) goto L5;
    L9:
        File r0 = com.yy.base.imageloader.g.u(com.yy.base.g.b);
    L10:
        if (r0 != null) goto L12;
        return "";
    L12:
        return s.k(s.i(r0));
    L5:
        if (com.yy.base.utils.filestorage.b.l().x() == false) goto L9;
        if (com.yy.base.utils.filestorage.b.l().y() == false) goto L9;
        r0 = com.yy.base.utils.filestorage.b.l().c(false, "image_manager_disk_cache");
        goto L10
    }

    @Override // com.bumptech.glide.module.a
    public void a(Context r3, com.bumptech.glide.d r4) {
        if (a == true) goto L11;
        com.bumptech.glide.request.target.l.o(R.id.glide_target_id);     // Catch: Exception -> L7
    L9:
        a = true;
    L7:
        e = move-exception;
        com.yy.base.logger.m.e("YYGlideModule", e);
    L11:
        if (com.yy.base.imageloader.g.v() == null) goto L13;
        r4.f(com.yy.base.imageloader.g.v());
        a r0 = new a(this, r3, 104857600);
    L14:
        r4.d(r0);
        com.yy.base.imageloader.g.h(r4);
        return;
    L13:
        r4.c(com.yy.base.imageloader.g.n());
        r4.e(com.yy.base.imageloader.g.w());
        r4.b(com.yy.base.imageloader.g.i());
        r0 = new a(this, r3, 31457280);
        goto L14
    }

    @Override // com.bumptech.glide.module.c
    public void registerComponents(Context r1, com.bumptech.glide.c r2, Registry r3) {
    }
}
