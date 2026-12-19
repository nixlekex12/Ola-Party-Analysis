package com.yy.hiyo.bbs.bussiness.publish.preset;

import android.graphics.Rect;
import android.text.TextUtils;
import com.yy.base.logger.m;
import com.yy.base.utils.n0;
import com.yy.base.utils.network.g;
import com.yy.base.utils.r;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.base.bean.SingeMediaInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @NotNull
    public static final c a = null;

    public static final class a implements downloader.e {
        final /* synthetic */ String a;
        final /* synthetic */ d b;
        final /* synthetic */ SingeMediaInfo c;
        final /* synthetic */ Function0<Unit> d;

        a(String r1, d r2, SingeMediaInfo r3, Function0<Unit> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(@Nullable downloader.c r1) {
        }

        @Override // downloader.e
        public void c(@Nullable downloader.c r1, long r2, long r4) {
        }

        @Override // downloader.e
        public void d(@Nullable downloader.c r1, int r2, @Nullable String r3) {
            m.l("ImageInfoCheck", "download error " + r3, new Object[0]);
            this.d.invoke();
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(@Nullable downloader.c r4) {
            m.l("ImageInfoCheck", "download onComplete ", new Object[0]);
            c r5 = c.a;
            String r0 = this.a;
            Intrinsics.e(r0);
            c.a(r5, r0, this.b, this.c.getDelete());
            this.d.invoke();
        }
    }

    static {
        a = new c();
    }

    private c() {
    }

    public static final /* synthetic */ void a(c r0, String r1, d r2, boolean r3) {
        r0.e(r1, r2, r3);
    }

    private final com.yy.base.image.compress.a c(String r4) {
        com.yy.base.image.compress.a r0 = new com.yy.base.image.compress.a();
        r0.b = r4;
        r0.f = r4;
        Rect r1 = x1.c(r4);
        if (r1.width() <= 0) goto L7;
        r0.c = r1.right;
        r0.d = r1.bottom;
        if (com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.utils.c.d(r4) == false) goto L7;
        r0.c = r1.bottom;
        r0.d = r1.right;
    L7:
        return r0;
    }

    private final String d(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return null;
    L6:
        String r5 = n0.g(r4) + ".jpg";
        StringBuilder r0 = new StringBuilder();
        r0.append(com.yy.base.utils.filestorage.b.l().h());
        String r1 = File.separator;
        r0.append(r1);
        r0.append("share_img");
        r0.append(r1);
        r0.append(r5);
        return r0.toString();
    }

    private final void e(String r3, d r4, boolean r5) {
        com.yy.base.image.compress.a r0 = c(r3);
        if (r0 == null) goto L15;
        r0.i = r5;
        List<com.yy.base.image.compress.a> r6 = r4.a();
        if (r6 != null) goto L7;
    L10:
        boolean r7 = true;
    L11:
        if (r7 == false) goto L13;
        r4.d(new ArrayList());
    L13:
        List<com.yy.base.image.compress.a> r8 = r4.a();
        Intrinsics.e(r8);
        r8.add(r0);
        m.l("ImageInfoCheck", "addImagesize " + r3, new Object[0]);
        return;
    L7:
        if (r6.isEmpty() == true) goto L10;
        r7 = false;
        goto L11
    }

    public final boolean b(@NotNull SingeMediaInfo r6, @NotNull d r7, @NotNull Function0<Unit> r8) {
        Intrinsics.checkNotNullParameter(r6, "media");
        Intrinsics.checkNotNullParameter(r7, "localMedias");
        Intrinsics.checkNotNullParameter(r8, "callback");
        String r0 = r6.getPath();
        if (TextUtils.isEmpty(r0) == false) goto L6;
        r8.invoke();
        return false;
    L6:
        Intrinsics.e(r0);
        if (h.P(r0, "http", false, 2, null) == true) goto L9;
        e(r0, r7, r6.getDelete());
        r8.invoke();
        return true;
    L9:
        if (g.N(com.yy.base.g.b) == true) goto L12;
        r8.invoke();
        return false;
    L12:
        String r1 = d(r0);
        if (r.e(r1) == false) goto L16;
        r8.invoke();
        return false;
    L16:
        downloader.c r2 = new downloader.c.a(r0, r1).a();
        Intrinsics.checkNotNullExpressionValue(r2, "Builder(imagePath,\n     …       localPath).build()");
        r2.j(new a(r1, r7, r6, r8));
        r2.k();
        return true;
    }
}
