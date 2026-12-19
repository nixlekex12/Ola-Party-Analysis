package com.yy.hiyo.record.imageedit.presenter;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Message;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.t;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImageExportPresenter extends BasePresenter<h> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final t<com.yy.hiyo.record.data.a> a;

    @NotNull
    private HashMap<String, Object> b;

    @NotNull
    private final HashMap<Integer, Object> c;
    private boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ com.ycloud.api.common.a a;
        final /* synthetic */ String b;

        public b(com.ycloud.api.common.a r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.d(null);
            this.a.b();
            m.l("ImageExportPresenter", "release Process Image ", new Object[0]);
            w1.C(new File(this.b));     // Catch: Exception -> L5
            return;
        L5:
            m.w("ImageExportPresenter", "delete src File fail", new Object[0]);
        }
    }

    public static final class c implements com.yy.appbase.common.e<String> {
        final /* synthetic */ com.yy.hiyo.record.imageedit.model.b a;
        final /* synthetic */ ImageExportPresenter b;

        c(com.yy.hiyo.record.imageedit.model.b r1, ImageExportPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable String r3) {
            com.yy.hiyo.record.imageedit.model.b.C2270b r0 = this.a.d();
            Intrinsics.e(r0);
            r0.e(true);
            if (r.e(r3) == true) goto L8;
            com.yy.hiyo.record.imageedit.model.b.C2270b r1 = this.a.d();
            if (r1 == null) goto L8;
            r1.b = r3;
        L8:
            ImageExportPresenter.bf(this.b);
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(String r1) {
            a(r1);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ ImageExportPresenter a;
        final /* synthetic */ com.yy.hiyo.record.data.a b;

        public d(ImageExportPresenter r1, com.yy.hiyo.record.data.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.nf().q(this.b);
        }
    }

    static {
        f = new a(null);
    }

    public ImageExportPresenter() {
        t<com.yy.hiyo.record.data.a> r0 = new t();
        this.a = r0;
        this.b = new HashMap();
        this.c = new HashMap();
        r0.q(new com.yy.hiyo.record.data.a(0, 0, 0, 6, null));
    }

    public static /* synthetic */ void Xe(List r0) {
        m796if(r0);
    }

    public static /* synthetic */ void Ye(ImageExportPresenter r0, CopyOnWriteArrayList r1) {
        gf(r0, r1);
    }

    public static /* synthetic */ void Ze(String r0, com.yy.appbase.common.e r1, com.ycloud.api.common.a r2, Bitmap r3, String r4, int r5) {
        ef(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void af(List r0, ImageExportPresenter r1) {
        kf(r0, r1);
    }

    public static final /* synthetic */ void bf(ImageExportPresenter r0) {
        r0.ff();
    }

    private final void df(final String r4, String r5, int r6, final com.yy.appbase.common.e<String> r7) {
        final com.ycloud.api.common.a r0 = new com.ycloud.api.common.a(g.b);
        r0.c(r4);
        com.ycloud.gpuimagefilter.filter.m r1 = r0.a();
        Intrinsics.checkNotNullExpressionValue(r1, "filterSession");
        cf(r5, r6 / 100.0f, r1);
        r0.d(new com.yy.hiyo.record.imageedit.presenter.d(r4, r7, r0));
        r0.e();
        m.l("ImageExportPresenter", "Start Process Image " + r4, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [com.yy.weight.extensions.a, com.yy.weight.extensions.a$a] */
    private static final void ef(String r9, com.yy.appbase.common.e r10, com.ycloud.api.common.a r11, Bitmap r12, String r13, int r14) {
        Intrinsics.checkNotNullParameter(r9, "$srcpath");
        Intrinsics.checkNotNullParameter(r11, "$imageProcess");
        File r15 = new File(r9);
        String r6 = r15.getName();
        File r16 = r15.getParentFile();
        StringBuilder r8 = new StringBuilder();
        Intrinsics.checkNotNullExpressionValue(r6, "fileName");
        String r0 = r6.substring(0, kotlin.text.h.n0(r6, ".", 0, false, 6, null));
        Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String…ing(startIndex, endIndex)");
        r8.append(r0);
        r8.append("_process.jpg");
        String r17 = new File(r16, r8.toString()).getAbsolutePath();
        w1.B0(r12, r17);     // Catch: Throwable -> L5 Exception -> L7
        r12.recycle();
    L10:
        r12 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(r11, r9), 0, r12.a());
        if (r10 == null) goto L13;
        r10.onResult(r17);
    L13:
        m.l("ImageExportPresenter", "Process Image Finish " + r17, new Object[0]);
        return;
    L5:
        th = move-exception;
        r12.recycle();
        throw th;
    L7:
        e = move-exception;
        m.c("ImageExportPresenter", "saveBitmapToJPG Error", e, new Object[0]);     // Catch: Throwable -> L5
        r12.recycle();
        r17 = r9;
        goto L10
    }

    private final void ff() {
        List<com.yy.hiyo.record.imageedit.model.b> r0 = ((NewImageEditPresenter) getMvpContext().getPresenter(NewImageEditPresenter.class)).af().f();
        Intrinsics.e(r0);
        List<com.yy.hiyo.record.imageedit.model.b> r1 = r0;
        Iterator<T> r2 = r1.iterator();
        boolean r3 = true;
    L3:
        boolean r4 = false;
        if (r2.hasNext() == false) goto L9;
        com.yy.hiyo.record.imageedit.model.b.C2270b r5 = ((com.yy.hiyo.record.imageedit.model.b) r2.next()).d();
        if (r5 == null) goto L8;
        r4 = r5.b();
    L8:
        r3 = r3 & r4;
        goto L3
    L9:
        if (r3 == false) goto L20;
        this.d = false;
        final CopyOnWriteArrayList r6 = new CopyOnWriteArrayList();
        Iterator<T> r7 = r1.iterator();
    L12:
        if (r7.hasNext() == false) goto L14;
        com.yy.hiyo.record.imageedit.model.b r8 = (com.yy.hiyo.record.imageedit.model.b) r7.next();
        com.yy.hiyo.record.imageedit.model.b.C2270b r9 = r8.d();
        Intrinsics.e(r9);
        com.yy.hiyo.record.imageedit.model.b.C2270b r10 = r8.d();
        Intrinsics.e(r10);
        r9.f = r10.b;
        com.yy.hiyo.record.imageedit.model.b.C2270b r11 = r8.d();
        Intrinsics.e(r11);
        r11.j = r8.c();
        r6.add(r8.d());
        goto L12
    L14:
        hf(r1);
        u.W(new com.yy.hiyo.record.imageedit.presenter.c(this, r6));
        return;
    }

    private static final void gf(ImageExportPresenter r8, CopyOnWriteArrayList r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$list");
        r8.rf(new com.yy.hiyo.record.data.a(4, 0, 0, 6, null));
        Message r10 = Message.obtain();
        r10.what = com.yy.framework.core.f.e;
        r10.obj = r9;
        v.r().n(r10);
        v.r().a(com.yy.appbase.a.O);
        v.r().a(com.yy.appbase.a.I);
    }

    private final void hf(final List<com.yy.hiyo.record.imageedit.model.b> r2) {
        u.q(new com.yy.hiyo.record.imageedit.presenter.a(r2));
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private static final void m796if(List r6) {
        Intrinsics.checkNotNullParameter(r6, "$dataList");
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        Iterator r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L20;
        com.yy.hiyo.record.imageedit.model.b r2 = (com.yy.hiyo.record.imageedit.model.b) r7.next();
        com.yy.hiyo.record.imageedit.model.b.C2270b r3 = r2.g();
        if (r3 == null) goto L10;
        String r4 = r3.b;
        if (r4 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue(r4, "path");
        r0.add(r4);
    L10:
        com.yy.hiyo.record.imageedit.model.b.C2270b r5 = r2.b();
        if (r5 == null) goto L15;
        String r8 = r5.b;
        if (r8 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue(r8, "path");
        r0.add(r8);
    L15:
        com.yy.hiyo.record.imageedit.model.b.C2270b r9 = r2.d();
        if (r9 == null) goto L4;
        String r10 = r9.b;
        if (r10 == null) goto L4;
        Intrinsics.checkNotNullExpressionValue(r10, "path");
        r1.add(r10);
        goto L4
    L20:
        m.l("ImageExportPresenter", "noUserImagesize " + r0.size() + " userSize= " + r1.size(), new Object[0]);
        Iterator r11 = r0.iterator();
    L22:
        if (r11.hasNext() == false) goto L29;
        String r12 = (String) r11.next();
        if (r1.contains(r12) == true) goto L22;
        w1.C(new File(r12));     // Catch: Exception -> L27
    L27:
        e = move-exception;
        m.c("ImageExportPresenter", " delete File fail ", e, new Object[0]);
        goto L22
    }

    private static final void kf(List r2, ImageExportPresenter r3) {
        Intrinsics.checkNotNullParameter(r2, "$list");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Iterator r0 = r2.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r3.mf((com.yy.hiyo.record.imageedit.model.b) r0.next());
        goto L4
    L6:
        Iterator r4 = r2.iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        r3.lf((com.yy.hiyo.record.imageedit.model.b) r4.next());
        goto L8
    L10:
        r3.ff();
    }

    private final void lf(com.yy.hiyo.record.imageedit.model.b r5) {
        if (r5.b() == null) goto L8;
        com.yy.hiyo.record.imageedit.model.b.C2270b r0 = r5.b();
        Intrinsics.e(r0);
        if (r.e(r0.b) == true) goto L8;
        com.yy.hiyo.record.imageedit.model.b.C2270b r1 = new com.yy.hiyo.record.imageedit.model.b.C2270b();
        com.yy.hiyo.record.imageedit.model.b.C2270b r2 = r5.b();
        Intrinsics.e(r2);
        r1.b = r2.b;
        com.yy.hiyo.record.imageedit.model.b.C2270b r3 = r5.b();
        Intrinsics.e(r3);
        r1.c = r3.c;
        com.yy.base.image.compress.a r4 = r5.b();
    L13:
        Intrinsics.e(r4);
        r1.d = r4.d;
        r5.l(r1);
        if (r5.e() != null) goto L16;
    L18:
        com.yy.hiyo.record.imageedit.model.b.C2270b r6 = r5.d();
        if (r6 == null) goto L24;
        r6.e(true);
        return;
    L24:
        return;
    L16:
        if ((r5.e() instanceof com.yy.hiyo.record.data.f) == false) goto L18;
        com.yy.hiyo.record.imageedit.model.b.C2270b r7 = r5.d();
        Intrinsics.e(r7);
        String r8 = r7.b;
        Intrinsics.checkNotNullExpressionValue(r8, "imageinfo.exportImgInfo!!.path");
        com.yy.hiyo.record.data.h r9 = r5.e();
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.hiyo.record.data.LocalFilter");
        df(r8, ((com.yy.hiyo.record.data.f) r9).c(), r5.h(), new c(r5, this));
        return;
    L8:
        if (r5.g() == null) goto L12;
        com.yy.hiyo.record.imageedit.model.b.C2270b r10 = r5.g();
        Intrinsics.e(r10);
        if (r.e(r10.b) == true) goto L12;
        r1 = new com.yy.hiyo.record.imageedit.model.b.C2270b();
        com.yy.hiyo.record.imageedit.model.b.C2270b r11 = r5.g();
        Intrinsics.e(r11);
        r1.b = r11.b;
        com.yy.hiyo.record.imageedit.model.b.C2270b r12 = r5.g();
        Intrinsics.e(r12);
        r1.c = r12.c;
        r4 = r5.g();
    L12:
        r1 = new com.yy.hiyo.record.imageedit.model.b.C2270b();
        com.yy.base.image.compress.a r13 = r5.f();
        Intrinsics.e(r13);
        r1.b = r13.b;
        com.yy.base.image.compress.a r14 = r5.f();
        Intrinsics.e(r14);
        r1.c = r14.c;
        r4 = r5.f();
        goto L13
    }

    @WorkerThread
    private final void mf(com.yy.hiyo.record.imageedit.model.b r17) {
        if (r17.b() == null) goto L9;
        com.yy.hiyo.record.imageedit.model.b.C2270b r0 = r17.b();
        Intrinsics.e(r0);
        if (r.e(r0.b) == true) goto L9;
        m.l("ImageExportPresenter", "crop image is ready", new Object[0]);
        return;
    L9:
        if (r17.g() == null) goto L14;
        com.yy.hiyo.record.imageedit.model.b.C2270b r1 = r17.g();
        Intrinsics.e(r1);
        if (r.e(r1.b) == true) goto L14;
        m.l("ImageExportPresenter", "recommend image is ready", new Object[0]);
        return;
    L14:
        com.yy.base.image.compress.a r2 = r17.f();
        Intrinsics.e(r2);
        String r3 = r2.b;
        if (r.e(r3) == false) goto L18;
        m.l("ImageExportPresenter", "source image path is  null", new Object[0]);
        return;
    L18:
        com.yy.base.image.compress.a r4 = r17.f();
        Intrinsics.e(r4);
        int r5 = r4.c;
        com.yy.base.image.compress.a r6 = r17.f();
        Intrinsics.e(r6);
        int r7 = r6.d;
        com.yy.hiyo.record.imageedit.model.b.C2270b r8 = r17.g();
        Intrinsics.e(r8);
        int r9 = r8.c;
        com.yy.hiyo.record.imageedit.model.b.C2270b r10 = r17.g();
        Intrinsics.e(r10);
        int r11 = r10.d;
        BitmapFactory.Options r12 = pf(r5, r7, r9, r11);
        Bitmap r13 = null;
        r13 = x1.e(r3, r12);     // Catch: Exception -> L38
        com.yy.base.image.compress.a r14 = r17.f();     // Catch: Exception -> L38
        Intrinsics.e(r14);     // Catch: Exception -> L38
        int r15 = x1.i(r14.b);     // Catch: Exception -> L38
        if ((r15 % 180) == 0) goto L22;
        boolean r16 = true;
    L23:
        if (r16 == false) goto L40;
        Matrix r18 = new Matrix();     // Catch: Exception -> L38
        if (r15 == 0) goto L28;
        r18.preRotate(r15);     // Catch: Exception -> L38
    L28:
        if (r18.isIdentity() == true) goto L40;
        Bitmap r19 = com.yy.base.memoryrecycle.b.d(r13, 0, 0, r13.getWidth(), r13.getHeight(), r18, false);     // Catch: Exception -> L38
        if (Intrinsics.c(r19, r13) == false) goto L32;
    L64:
        m.l("ImageExportPresenter", "need ratation " + r15, new Object[0]);     // Catch: Exception -> L36
        r13 = r19;
    L36:
        e = e;
        r13 = r19;
    L39:
        m.w("ImageExportPresenter", "exception===", new Object[]{e});
        goto L40
    L32:
        if (r13.isRecycled() == true) goto L64;
        r13.recycle();     // Catch: Exception -> L38
    L40:
        if (r13 != null) goto L42;
        return;
    L42:
        int r20 = r13.getWidth();
        int r21 = r13.getHeight();
        float r22 = r21;
        float r110 = r9;
        float r111 = r11;
        float r112 = r110 / r111;
        if ((r20 / r22) <= r112) goto L45;
        int r113 = r21;
        int r114 = kotlin.math.a.b(r22 * r112);
    L46:
        m.l("ImageExportPresenter", "source  " + r20 + ", " + r21 + " target " + r9 + ' ' + r11, new Object[0]);
        if (r20 <= r114) goto L49;
        int r23 = (r20 - r114) / 2;
    L50:
        if (r21 <= r113) goto L52;
        int r24 = (r21 - r113) / 2;
    L53:
        Matrix r25 = new Matrix();
        if (r114 != r9) goto L56;
        if (r113 != r11) goto L56;
    L57:
        Bitmap r26 = com.yy.base.memoryrecycle.b.d(r13, r23, r24, r114, r113, r25, false);
        if (Intrinsics.c(r13, r26) == true) goto L60;
        r13.recycle();
    L60:
        Bitmap.CompressFormat r27 = Bitmap.CompressFormat.JPEG;
        File r28 = new File(com.yy.hiyo.videorecord.v.a.b(), "bbs_auto_crop_" + System.currentTimeMillis() + ".jpg");
        Intrinsics.checkNotNullExpressionValue(r26, "centerBit");
        qf(r26, r27, r28);
        com.yy.hiyo.record.imageedit.model.b.C2270b r29 = r17.g();
        Intrinsics.e(r29);
        r29.b = r28.getAbsolutePath();
        m.l("ImageExportPresenter", "SAVE RECOMEND INFO " + r28.getAbsolutePath(), new Object[0]);
        return;
    L56:
        r25.setScale(r110 / r114, r111 / r113);
        goto L57
    L52:
        r24 = 0;
        goto L53
    L49:
        r23 = 0;
        goto L50
    L45:
        r114 = r20;
        r113 = (r20 * r11) / r9;
        goto L46
    L22:
        r16 = false;
    L38:
        e = e;
        goto L39
    }

    private final BitmapFactory.Options pf(int r3, int r4, int r5, int r6) {
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.inJustDecodeBounds = false;
        int r7 = r4 / r6;
        int r8 = r3 / r5;
        if (r7 < 2) goto L6;
        if (r8 < 2) goto L6;
        r0.inSampleSize = Math.min(r7, r8);
    L6:
        m.l("ImageExportPresenter", "PREPEROPTIONS == " + r3 + ' ' + r0.inSampleSize, new Object[0]);
        return r0;
    }

    private final void qf(Bitmap r3, Bitmap.CompressFormat r4, File r5) {
        OutputStream r0 = null;
        r0 = g.b.getContentResolver().openOutputStream(Uri.fromFile(r5));     // Catch: Throwable -> L11 IOException -> L13
        if (r0 == null) goto L6;
        r3.compress(r4, 80, r0);     // Catch: Throwable -> L11 IOException -> L13
    L6:
        if (r0 == null) goto L17;
        r0.close();     // Catch: IOException -> L9
    L29:
    L17:
        r3.recycle();
        return;
    L11:
        th = move-exception;
        if (r0 != null) goto L26;
    L24:
        throw th;
    L26:
        r0.close();     // Catch: IOException -> L22
    L22:
        e = move-exception;
        e.printStackTrace();
    L13:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L11
        if (r0 == null) goto L17;
        r0.close();     // Catch: IOException -> L9
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L17
    }

    private final void rf(com.yy.hiyo.record.data.a r2) {
        if (u.O() == false) goto L5;
        nf().q(r2);
        return;
    L5:
        u.W(new d(this, r2));
    }

    public final int cf(@NotNull String r3, float r4, @NotNull com.ycloud.gpuimagefilter.filter.m r5) {
        Intrinsics.checkNotNullParameter(r3, "path");
        Intrinsics.checkNotNullParameter(r5, "imageFilterSession");
        int r0 = r5.a(10, "-1");
        sf(r3, r4, r5, r0);
        return r0;
    }

    public final void jf(@NotNull final List<com.yy.hiyo.record.imageedit.model.b> r18) {
        Intrinsics.checkNotNullParameter(r18, "list");
        if (r.f(r18) == false) goto L5;
        return;
    L5:
        if (this.d == true) goto L10;
        this.d = true;
        rf(new com.yy.hiyo.record.data.a(1, 0, 0, 6, null));
        rf(new com.yy.hiyo.record.data.a(6, 0, 0, 6, null));
        u.q(new com.yy.hiyo.record.imageedit.presenter.b(r18, this));
        return;
    }

    @NotNull
    public final t<com.yy.hiyo.record.data.a> nf() {
        return this.a;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.ycloud.api.common.g.i(false);
    }

    public final void sf(@NotNull String r4, float r5, @NotNull com.ycloud.gpuimagefilter.filter.m r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "path");
        Intrinsics.checkNotNullParameter(r6, "imageFilterSession");
        com.ycloud.api.common.g.i(true);
        this.b.put("0:Intensity", Float.valueOf(r5));
        this.c.put(1, new String[]{r4, null});
        this.c.put(32, Float.valueOf(1.0f));
        this.c.put(64, Boolean.FALSE);
        this.c.put(2, this.b);
        r6.d(r7, this.c);
    }
}
