package com.yy.hiyo.bbs.bussiness.publish.cover;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.MediaMetadataRetriever$BitmapParams;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.n0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.AbstractWindow;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class q extends com.yy.framework.core.k implements com.yy.hiyo.bbs.bussiness.publish.cover.a {

    @NotNull
    public static final a q = null;

    @Nullable
    private SelectVideoCoverWindow a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private long d;
    private long f;
    private int g;

    @NotNull
    private ArrayList<String> h;
    private int i;

    @Nullable
    private com.ycloud.api.process.g j;
    private int k;
    private int l;

    @Nullable
    private MediaMetadataRetriever m;
    private long n;
    private boolean o;

    @NotNull
    private final Runnable p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.ycloud.api.process.b {
        b() {
        }

        @Override // com.ycloud.api.process.b
        public void a() {
            com.yy.base.logger.m.l("SelectVideoCoverController", "onEnd??", new Object[0]);
        }

        @Override // com.ycloud.api.process.b
        public void b(int r3, @Nullable String r4) {
            com.yy.base.logger.m.l("SelectVideoCoverController", "onExtraInfo " + r3 + ' ' + r4, new Object[0]);
        }

        @Override // com.ycloud.api.process.b
        public void onError(int r3, @Nullable String r4) {
            com.yy.base.logger.m.l("SelectVideoCoverController", "onError " + r3 + ' ' + r4, new Object[0]);
        }

        @Override // com.ycloud.api.process.b
        public void onProgress(float r3) {
            com.yy.base.logger.m.l("SelectVideoCoverController", "onPictureAvaliable " + r3, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class c<T> implements Comparator {
        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(((File) r1).getName(), ((File) r2).getName());
        }
    }

    static {
        q = new a(null);
    }

    public q(@Nullable com.yy.framework.core.m r1) {
        super(r1);
        this.b = "";
        this.c = "";
        this.h = new ArrayList();
        this.i = 7;
        this.p = new i(this);
    }

    public static /* synthetic */ void AO(q r0) {
        QO(r0);
    }

    public static /* synthetic */ void BO(q r0) {
        JO(r0);
    }

    public static /* synthetic */ void CO() {
        ZO();
    }

    public static /* synthetic */ void DO(q r0) {
        UO(r0);
    }

    public static /* synthetic */ void EO(q r0) {
        MO(r0);
    }

    public static /* synthetic */ void FO(q r0) {
        KO(r0);
    }

    private final void GO(String r4) {
        int r1 = 0;
        if (r4.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        this.h.add(r4);
    L8:
        final ArrayList r5 = new ArrayList();
        int r2 = this.i;
    L9:
        if (r1 >= r2) goto L14;
        String r3 = (String) kotlin.collections.r.k0(this.h, r1);
        if (r3 != null) goto L13;
        r3 = "";
    L13:
        r5.add(r3);
        r1 = r1 + 1;
        goto L9
    L14:
        u.W(new g(this, r5));
        return;
    L5:
        r0 = false;
        goto L6
    }

    private static final void HO(q r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$result");
        SelectVideoCoverWindow r3 = r1.a;
        if (r3 == null) goto L6;
        r3.setCoverSnapshot(r2);
        return;
    }

    private static final void IO(final q r10) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        SelectVideoCoverWindow r0 = r10.a;
        if (r0 == null) goto L14;
        long r1 = r0.getProgress();
        if (Math.abs(r1 - r10.n) >= 100) goto L8;
        com.yy.base.logger.m.l("SelectVideoCoverController", "Post Skip 2 " + r1, new Object[0]);
        u.W(new k(r10));
        return;
    L8:
        u.W(new l(r10));
        long r2 = System.currentTimeMillis();
        r10.n = r1;
        final Bitmap r4 = r10.YO(r1);
        u.W(new m(r10));
        if (r4 != null) goto L12;
        com.yy.base.logger.m.l("SelectVideoCoverController", "captureVideoCover Failed? NULL", new Object[0]);
        return;
    L12:
        com.yy.base.logger.m.l("SelectVideoCoverController", "captureVideoCover Spend: " + (System.currentTimeMillis() - r2) + ' ' + r1, new Object[0]);
        u.W(new n(r10, r4));
        return;
    }

    private static final void JO(q r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        SelectVideoCoverWindow r2 = r1.a;
        if (r2 == null) goto L6;
        r2.setLoadingVisible(true);
        return;
    }

    private static final void KO(q r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        SelectVideoCoverWindow r2 = r1.a;
        if (r2 == null) goto L6;
        r2.setLoadingVisible(false);
        return;
    }

    private static final void LO(q r1, Bitmap r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        SelectVideoCoverWindow r3 = r1.a;
        if (r3 == null) goto L6;
        r3.setCoverBitmap(r2);
        return;
    }

    private static final void MO(q r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        SelectVideoCoverWindow r2 = r1.a;
        if (r2 == null) goto L6;
        r2.setLoadingVisible(false);
        return;
    }

    private final void NO(boolean r10) {
        SelectVideoCoverWindow r0 = this.a;
        if (r0 == null) goto L17;
        long r1 = r0.getProgress();
        if (r10 == true) goto L7;
        u.D().removeCallbacks(this.p);
        u.D().post(this.p);
    L15:
        com.yy.base.logger.m.l("SelectVideoCoverController", "Post Task: " + r10 + ' ' + r1, new Object[0]);
        return;
    L7:
        if (Math.abs(r1 - this.n) >= 100) goto L10;
        com.yy.base.logger.m.l("SelectVideoCoverController", "Post Skip 1 " + r1, new Object[0]);
        return;
    L10:
        SelectVideoCoverWindow r4 = this.a;
        if (r4 == null) goto L13;
        r4.setLoadingVisible(true);
    L13:
        u.D().removeCallbacks(this.p);
        u.D().postDelayed(this.p, 50);
        goto L15
    }

    private final void OO() {
        this.h.clear();
        com.ycloud.api.process.g r0 = this.j;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.j = null;
        if (this.m != null) goto L8;
        this.m = new MediaMetadataRetriever();
    L8:
        int r1 = this.mContext.getResources().getDimensionPixelOffset(R.dimen.bbs_snapshot_video_cover_size);
        boolean r2 = true;
        this.i = (a1.f().m() - 1) / r1;
        final Ref$FloatRef r3 = new Ref$FloatRef();
        r3.element = CommonExtensionsKt.d(Integer.valueOf(r1)).intValue() / Math.max(this.l, this.k);
        if (Build.VERSION.SDK_INT < 26) goto L12;
        r2 = false;
    L12:
        this.o = r2;
        if (r2 == false) goto L15;
        r3.element = CommonExtensionsKt.d(350).intValue() / Math.max(this.l, this.k);
    L15:
        GO("");
        u.q(new o(this, r3));
    }

    private static final void PO(final q r6, Ref$FloatRef r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$scaleRate");
        MediaMetadataRetriever r0 = r6.m;
        if (r0 == null) goto L5;
        r0.setDataSource(r6.b);
    L5:
        MediaMetadataRetriever r1 = r6.m;
        if (r1 == null) goto L10;
        String r2 = r1.extractMetadata(9);
        if (r2 == null) goto L10;
        Long r3 = kotlin.text.h.p(r2);
    L11:
        if (r3 == null) goto L13;
        r6.f = r3.longValue();
        u.W(new d(r6));
    L13:
        String r4 = n0.g(r6.b);
        StringBuilder r5 = new StringBuilder();
        r5.append(w1.d0());
        String r8 = File.separator;
        r5.append(r8);
        r5.append("bbs");
        r5.append(r8);
        r5.append("video");
        r5.append(r8);
        r5.append("Snapshot");
        r5.append(r8);
        r5.append(r4);
        File r9 = new File(r5.toString());
        File[] r10 = r9.listFiles(new e());
        int r11 = 0;
        if (r10 != null) goto L16;
    L18:
        boolean r12 = false;
    L20:
        if (r12 == false) goto L29;
        com.yy.base.logger.m.l("SelectVideoCoverController", "Exists Covers, " + r9 + " Skip", new Object[0]);
        Intrinsics.checkNotNullExpressionValue(r10, "covers");
        if (r10.length <= 1) goto L24;
        kotlin.collections.j.t(r10, new c());
    L24:
        int r13 = r10.length;
    L25:
        if (r11 >= r13) goto L27;
        r6.h.add(r10[r11].getAbsolutePath());
        r11 = r11 + 1;
        goto L25
    L27:
        r6.GO("");
        return;
    L29:
        com.yy.base.logger.m.l("SelectVideoCoverController", "Snapshot Video " + r9 + ", start", new Object[0]);
        w1.C(r9);
        r9.mkdirs();
        com.ycloud.api.process.g r14 = new com.ycloud.api.process.g();
        float r15 = (float) r6.k;
        float r16 = r7.element;
        r14.j((int) (r15 * r16), (int) (r6.l * r16));
        if (r6.o == false) goto L32;
        int r17 = 100;
    L33:
        r14.i(r17);
        r14.g(new f(r6));
        r14.e(new b());
        r14.d(r6.i);
        r14.f(r6.b, r9.getAbsolutePath());
        r14.h("Cover_");
        r14.b(0, (int) r6.f);
        r6.j = r14;
        return;
    L32:
        r17 = 50;
        goto L33
    L16:
        if (r10.length != r6.i) goto L18;
        r12 = true;
    L10:
        r3 = null;
        goto L11
    }

    private static final void QO(q r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        SelectVideoCoverWindow r0 = r5.a;
        if (r0 == null) goto L6;
        r0.Ec(r5.f, r5.d);
        return;
    }

    private static final boolean RO(File r6) {
        String r0 = r6.getName();
        Intrinsics.checkNotNullExpressionValue(r0, "file.name");
        if (kotlin.text.h.P(r0, "Cover_", false, 2, null) == false) goto L10;
        String r1 = r6.getName();
        Intrinsics.checkNotNullExpressionValue(r1, "file.name");
        if (kotlin.text.h.y(r1, ".jpg", false, 2, null) == true) goto L7;
        return false;
    L7:
        if (r6.length() <= 0) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    private static final void SO(q r1, String r2, long r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.base.logger.m.l("SelectVideoCoverController", "onPictureAvaliable " + r2, new Object[0]);
        Intrinsics.checkNotNullExpressionValue(r2, "s");
        r1.GO(r2);
    }

    private final void TO(String r3, long r4) {
        u.W(new h(this));
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.z;
        r0.arg1 = (int) r4;
        r0.arg2 = 0;
        r0.obj = r3;
        sendMessage(r0);
    }

    private static final void UO(q r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.onWindowExitEvent(true);
    }

    private final Bitmap VO(long r6) {
        if (Build.VERSION.SDK_INT >= 28) goto L25;
    L24:
        return null;
    L25:
    L22:
        th = move-exception;
        com.yy.base.logger.m.c("SelectVideoCoverController", "captureVideoCover Error " + this.g, th, new Object[0]);
        goto L24
    L6:
        if (this.g > 0) goto L16;
        MediaMetadataRetriever r2 = this.m;     // Catch: Throwable -> L22
        if (r2 == null) goto L14;
        String r3 = r2.extractMetadata(32);     // Catch: Throwable -> L22
        if (r3 == null) goto L14;
        Integer r4 = kotlin.text.h.n(r3);     // Catch: Throwable -> L22
        if (r4 == null) goto L14;
        int r5 = r4.intValue();     // Catch: Throwable -> L22
    L15:
        this.g = r5;     // Catch: Throwable -> L22
    L14:
        r5 = 0;
    L16:
        int r7 = this.g;     // Catch: Throwable -> L22
        if (r7 <= 0) goto L24;
        int r8 = Math.min((int) ((r6 * ((long) r7)) / this.f), r7 - 1);     // Catch: Throwable -> L22
        MediaMetadataRetriever r9 = this.m;     // Catch: Throwable -> L22
        if (r9 == null) goto L27;
        MediaMetadataRetriever$BitmapParams r10 = new MediaMetadataRetriever$BitmapParams();     // Catch: Throwable -> L22
        com.yy.hiyo.bbs.bussiness.publish.cover.b.a(r10, Bitmap.Config.RGB_565);     // Catch: Throwable -> L22
        Unit r11 = Unit.a;     // Catch: Throwable -> L22
        return com.yy.hiyo.bbs.bussiness.publish.cover.c.a(r9, r8, r10);
    L27:
        return null;
    }

    private final Bitmap WO(long r4) {
        long r5 = Math.max((r4 - ((long) 15)) * 1000, 0);
        MediaMetadataRetriever r1 = this.m;     // Catch: Throwable -> L7
        if (r1 == null) goto L12;
        return r1.getFrameAtTime(r5, 3);
    L12:
        return null;
    L7:
        th = move-exception;
        com.yy.base.logger.m.c("SelectVideoCoverController", "captureVideoCover Error", th, new Object[0]);
        return null;
    }

    private final Bitmap XO(long r3) {
        if (this.o == true) goto L5;
        return null;
    L5:
        if (this.h.size() <= 0) goto L14;
        int r4 = Math.min((int) ((r3 * ((long) this.h.size())) / this.f), this.h.size() - 1);
        if (r4 >= 0) goto L9;
        return null;
    L9:
        if (r4 < this.h.size()) goto L11;
        return null;
    L11:
        return x1.d(this.h.get(r4));
    L14:
        return null;
    }

    private final Bitmap YO(long r6) {
        if (this.f != 0) goto L6;
        return null;
    L6:
        Bitmap r0 = VO(r6);
        if (r0 == null) goto L9;
        return r0;
    L9:
        Bitmap r1 = XO(r6);
        if (r1 == null) goto L13;
        return r1;
    L13:
        return WO(r6);
    }

    private static final void ZO() {
        StringBuilder r1 = new StringBuilder();
        r1.append(w1.d0());
        String r2 = File.separator;
        r1.append(r2);
        r1.append("bbs");
        r1.append(r2);
        r1.append("video");
        r1.append(r2);
        r1.append("Snapshot");
        w1.B(new File(r1.toString()));
        com.yy.base.logger.m.l("SelectVideoCoverController", "Delete Cache Video Cover Snapshot", new Object[0]);
    }

    private static final void aP(q r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        StringBuilder r1 = new StringBuilder();
        r1.append(w1.d0());
        String r2 = File.separator;
        r1.append(r2);
        r1.append("bbs");
        r1.append(r2);
        r1.append("video");
        r1.append(r2);
        r1.append("Cover");
        File r0 = new File(r1.toString());
        r0.mkdirs();
        SelectVideoCoverWindow r3 = r8.a;
        if (r3 == null) goto L5;
        Bitmap r4 = r3.getCurCoverBitmap();
    L7:
        if (r4 != null) goto L10;
        com.yy.base.logger.m.d("SelectVideoCoverController", "getCurCoverBitmap Failed?", new Object[0]);
        r8.TO(r8.c, r8.d);
        return;
    L10:
        File r5 = new File(r0, "Cover_" + System.currentTimeMillis() + ".jpg");
        w1.A0(r4, r5.getAbsolutePath(), Bitmap.CompressFormat.JPEG, 80);     // Catch: Throwable -> L13
        String r6 = r5.getAbsolutePath();     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r6, "file.absolutePath");     // Catch: Throwable -> L13
        r8.TO(r6, r8.n);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        com.yy.base.logger.m.c("SelectVideoCoverController", "saveBitmap Failed " + r5 + '?', th, new Object[0]);
        r8.TO(r8.c, r8.d);
        return;
    L5:
        r4 = null;
        goto L7
    }

    private final void bP(Bundle r7) {
        String r0 = r7.getString("extra_video_path", "");
        Intrinsics.checkNotNullExpressionValue(r0, "bundle.getString(EXTRA_VIDEO_PATH, \"\")");
        this.b = r0;
        String r1 = r7.getString("extra_video_cover_path", "");
        Intrinsics.checkNotNullExpressionValue(r1, "bundle.getString(EXTRA_VIDEO_COVER_PATH, \"\")");
        this.c = r1;
        this.d = r7.getLong("extra_video_cover_timestamp", 0);
        this.f = r7.getLong("extra_video_during", 0);
        this.k = r7.getInt("extra_video_width", 0);
        this.l = r7.getInt("extra_video_height", 0);
        if (this.b.length() != 0) goto L5;
        boolean r8 = true;
    L6:
        if (r8 == false) goto L8;
    L28:
        com.yy.base.logger.m.w("SelectVideoCoverController", "Invalid Arguments " + this.b + ' ' + this.f, new Object[0]);
        return;
    L8:
        if (this.f == 0) goto L28;
        if (this.k == 0) goto L28;
        if (this.l == 0) goto L28;
        if (this.a != null) goto L17;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        this.a = new SelectVideoCoverWindow(r2, this);
    L17:
        long r3 = this.d;
        this.n = r3;
        SelectVideoCoverWindow r9 = this.a;
        if (r9 == null) goto L20;
        r9.Ec(this.f, r3);
    L20:
        SelectVideoCoverWindow r10 = this.a;
        if (r10 == null) goto L23;
        r10.setCoverPath(this.c);
    L23:
        SelectVideoCoverWindow r11 = this.a;
        if (r11 == null) goto L26;
        this.mWindowMgr.n(r11, false);
    L26:
        this.mWindowMgr.r(this.a, true);
        OO();
        return;
    L5:
        r8 = false;
        goto L6
    }

    public static /* synthetic */ void tO(q r0, String r1, long r2) {
        SO(r0, r1, r2);
    }

    public static /* synthetic */ boolean uO(File r0) {
        return RO(r0);
    }

    public static /* synthetic */ void vO(q r0, ArrayList r1) {
        HO(r0, r1);
    }

    public static /* synthetic */ void wO(q r0, Ref$FloatRef r1) {
        PO(r0, r1);
    }

    public static /* synthetic */ void xO(q r0, Bitmap r1) {
        LO(r0, r1);
    }

    public static /* synthetic */ void yO(q r0) {
        IO(r0);
    }

    public static /* synthetic */ void zO(q r0) {
        aP(r0);
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.cover.a
    public void Gr() {
        long r0 = this.n;
        long r2 = this.d;
        if (r0 != r2) goto L6;
        TO(this.c, r2);
        return;
    L6:
        u.D().post(new p(this));
    }

    @Override // com.yy.hiyo.bbs.bussiness.publish.cover.a
    public void Rw(boolean r1) {
        NO(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != com.yy.appbase.a.Q) goto L6;
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type android.os.Bundle");
        bP((Bundle) r4);
        return;
    L6:
        if (r0 != com.yy.appbase.a.R) goto L10;
        u.q(new j());
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r3) {
        super.onWindowDetach(r3);
        if ((r3 instanceof SelectVideoCoverWindow) == false) goto L12;
        this.a = null;
        u.D().removeCallbacks(this.p);
        com.ycloud.api.process.g r0 = this.j;
        if (r0 == null) goto L7;
        r0.c();
    L7:
        MediaMetadataRetriever r1 = this.m;
        if (r1 == null) goto L10;
        r1.release();
    L10:
        this.m = null;
        this.g = 0;
        return;
    }
}
