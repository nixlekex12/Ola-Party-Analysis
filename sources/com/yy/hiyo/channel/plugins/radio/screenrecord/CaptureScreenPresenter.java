package com.yy.hiyo.channel.plugins.radio.screenrecord;

import android.graphics.Bitmap;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.SystemClock;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.b1;
import com.yy.base.utils.filestorage.FileOperatorQ;
import com.yy.base.utils.w1;
import com.yy.hiyo.bbs.base.bean.h0;
import com.yy.hiyo.bbs.base.bean.k0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.MimeType;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class CaptureScreenPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.framework.core.t, com.yy.hiyo.channel.plugins.radio.screenrecord.a, com.yy.hiyo.channel.plugins.radio.screenrecord.impl.h {

    @NotNull
    public static final a y = null;
    private int h;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.screenrecord.impl.k i;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.screenrecord.b j;

    @Nullable
    private com.yy.hiyo.channel.component.bottombar.f k;

    @Nullable
    private File l;

    @Nullable
    private File m;
    private int n;
    private final int o;
    private long p;
    private long q;
    private final int r;
    private int s;
    private boolean t;
    private boolean u;
    private boolean v;

    @NotNull
    private final Runnable w;

    @NotNull
    private final Runnable x;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface ScreenRecordStatus {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.base.imageloader.g.d {
        final /* synthetic */ CaptureScreenPresenter a;

        b(CaptureScreenPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(CaptureScreenPresenter r0, Bitmap r1) {
            b(r0, r1);
        }

        private static final void b(CaptureScreenPresenter r6, Bitmap r7) {
            Intrinsics.checkNotNullParameter(r6, "this$0");
            Intrinsics.checkNotNullParameter(r7, "$bitmap");
            File r0 = CaptureScreenPresenter.yf(r6);
            boolean r1 = true;
            if (r0 != null) goto L5;
        L7:
            r1 = false;
        L8:
            if (r1 == false) goto L12;
            File r2 = CaptureScreenPresenter.yf(r6);
            if (r2 == null) goto L12;
            r2.delete();
        L12:
            File r3 = CaptureScreenPresenter.yf(r6);
            if (r3 != null) goto L15;
            r3 = new File(CaptureScreenPresenter.xf(r6), "cover_" + System.currentTimeMillis() + ".jpg");
        L15:
            BufferedOutputStream r4 = new BufferedOutputStream(new FileOutputStream(r3));
            r7.compress(Bitmap.CompressFormat.JPEG, 80, r4);     // Catch: Throwable -> L19
            kotlin.io.b.a(r4, null);
            CaptureScreenPresenter.Bf(r6, r3);
            com.yy.base.logger.m.l("CaptureScreenPresenter", "parse Cover Success " + r3, new Object[0]);
            CaptureScreenPresenter.Af(r6, false);
            return;
        L19:
            th = move-exception;
            throw th;     // Catch: Throwable -> L21
        L21:
            th = move-exception;
            kotlin.io.b.a(r4, th);
            throw th;
        L5:
            if (r0.exists() != true) goto L7;
            goto L7
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r5) {
            Intrinsics.checkNotNullParameter(r5, "e");
            com.yy.base.logger.m.c("CaptureScreenPresenter", "onLoadFailed!", r5, new Object[0]);
            CaptureScreenPresenter.Af(this.a, false);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull final Bitmap r3) {
            Intrinsics.checkNotNullParameter(r3, "bitmap");
            final CaptureScreenPresenter r0 = this.a;
            com.yy.base.taskexecutor.u.q(new o(r0, r3));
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

    public static final class c implements com.yy.hiyo.bbs.base.callback.p {
        final /* synthetic */ long a;
        final /* synthetic */ CaptureScreenPresenter b;

        c(long r1, CaptureScreenPresenter r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.hiyo.bbs.base.callback.p
        public void a(@Nullable String r12, int r13) {
            long r8 = System.currentTimeMillis() - this.a;
            com.yy.base.logger.m.d("CaptureScreenPresenter", "Publish Post Failed " + r12 + ' ' + r13, new Object[0]);
            com.yy.hiyo.channel.cbase.channelhiido.f.a.k0(this.b.e(), false, "", r8, "Code:" + r13 + " Reason:" + r12);
            CaptureScreenPresenter.zf(this.b, true);
        }

        @Override // com.yy.hiyo.bbs.base.callback.p
        public void b(@Nullable BasePostInfo r12) {
            long r8 = System.currentTimeMillis() - this.a;
            StringBuilder r0 = new StringBuilder();
            r0.append("Publish Post Success ");
            if (r12 == null) goto L5;
            String r1 = r12.getPostId();
        L6:
            r0.append(r1);
            r0.append(" Spend ");
            r0.append(r8);
            com.yy.base.logger.m.l("CaptureScreenPresenter", r0.toString(), new Object[0]);
            CaptureScreenPresenter.wf(this.b);
            com.yy.hiyo.channel.cbase.channelhiido.f r4 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
            String r5 = this.b.e();
            if (r12 == null) goto L10;
            String r13 = r12.getPostId();
            if (r13 == null) goto L10;
        L11:
            r4.k0(r5, true, r13, r8, "");
            ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getContext(), R.string.tips_screen_record_publish_success);
            return;
        L10:
            r13 = "-1";
            goto L11
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class d implements com.yy.hiyo.bbs.base.callback.k {
        d() {
        }

        @Override // com.yy.hiyo.bbs.base.callback.k
        public void a(@NotNull h0 r3) {
            Intrinsics.checkNotNullParameter(r3, "videoData");
            com.yy.base.logger.m.l("CaptureScreenPresenter", "Video uploaded " + r3.f(), new Object[0]);
        }
    }

    public static final class e implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ CaptureScreenPresenter a;

        e(CaptureScreenPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            CaptureScreenPresenter.zf(this.a, false);
        }
    }

    static {
        y = new a(null);
    }

    public CaptureScreenPresenter() {
        this.i = new com.yy.hiyo.channel.plugins.radio.screenrecord.impl.k();
        this.o = 480;
        this.s = 1;
        this.u = true;
        this.r = ((((a1.f().i() * 480) / a1.f().j()) + 7) >> 3) << 3;
        this.w = new f(this);
        this.x = new g(this);
    }

    public static final /* synthetic */ void Af(CaptureScreenPresenter r0, boolean r1) {
        r0.v = r1;
    }

    public static final /* synthetic */ void Bf(CaptureScreenPresenter r0, File r1) {
        r0.m = r1;
    }

    private final void Cf() {
        String r0 = com.yy.base.g.b.getString(R.string.title_screen_record_rule);
        Intrinsics.checkNotNullExpressionValue(r0, "sApplicationContext.getS…title_screen_record_rule)");
        SysTextMsg r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().y(r0);
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r2 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r2 == null) goto L6;
        r2.b8(r1);
        return;
    }

    private final void Df() {
        com.yy.base.taskexecutor.u.q(new h(this));
    }

    private static final void Ef(CaptureScreenPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        File r0 = r3.l;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        w1.B(r3.l);
    L10:
        File r4 = r3.m;
        if (r4 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        w1.B(r3.m);
        return;
    L19:
        return;
    L13:
        if (r4.exists() != true) goto L15;
    L5:
        if (r0.exists() != true) goto L7;
        r2 = true;
        goto L8
    }

    private final File Ff() {
        return new File(com.yy.base.g.b.getExternalCacheDir(), "screen");
    }

    private static final void Gf(CaptureScreenPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Of();
    }

    private static final void Hf(CaptureScreenPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Qf(r1.n + 1);
    }

    private static final void If(CaptureScreenPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        File r4 = r3.Ff();
        com.yy.base.logger.m.l("CaptureScreenPresenter", "Init SaveDir " + r4.exists() + ' ' + r4.mkdirs(), new Object[0]);
    }

    private static final void Jf(CaptureScreenPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Zf(0);
    }

    private static final void Kf(File r0) {
        w1.B(r0);
    }

    private static final void Lf(CaptureScreenPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Zf(0);
    }

    private static final void Mf(CaptureScreenPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Zf(20);
    }

    private final void Nf(File r3) {
        if (this.v == false) goto L5;
        return;
    L5:
        this.v = true;
        com.yy.base.imageloader.g.H(com.yy.base.g.b, r3.getAbsolutePath(), new b(this));
    }

    private final void Of() {
        com.yy.base.taskexecutor.u.Y(this.w);
        int r0 = this.h;
        if (r0 != 0) goto L5;
        com.yy.base.logger.m.l("CaptureScreenPresenter", "Prepare Had Cancel?", new Object[0]);
        return;
    L5:
        if (r0 != 1) goto L7;
        startRecord();
        return;
    L7:
        if (r0 != 2) goto L9;
    L11:
        int r1 = r0 - 1;
        Zf(r1);
        com.yy.base.logger.m.l("CaptureScreenPresenter", "captureScreenStatusLiveData -> " + r1, new Object[0]);
        com.yy.base.taskexecutor.u.X(this.w, 1000);
        return;
    L9:
        if (r0 == 3) goto L11;
    }

    private final void Qf(int r3) {
        com.yy.base.taskexecutor.u.Y(this.x);
        this.n = r3;
        if (r3 <= 60) goto L5;
        this.s = 2;
        Yf(false);
        com.yy.base.logger.m.l("CaptureScreenPresenter", "Time is End", new Object[0]);
        return;
    L5:
        com.yy.hiyo.channel.plugins.radio.screenrecord.b r0 = this.j;
        if (r0 == null) goto L8;
        r0.K6(r3);
    L8:
        com.yy.base.taskexecutor.u.X(this.x, 1000);
    }

    private final void Rf(final boolean r7) {
        final File r0 = this.l;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.length() < 1) goto L10;
        com.yy.base.taskexecutor.u.q(new m(r0, this, r7));
        return;
    }

    private static final void Sf(File r8, final CaptureScreenPresenter r9, final boolean r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        String r0 = w1.O(r8.getAbsolutePath());
        boolean r2 = true;
        if (b1.c() == false) goto L5;
        FileOperatorQ r1 = FileOperatorQ.a;
        String r11 = r8.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r0, "fileName");
        r2 = r1.b(r11, true, r0);
    L17:
        if (r2 == false) goto L19;
        Runnable r12 = new com.yy.hiyo.channel.plugins.radio.screenrecord.d(r10, r9);
    L20:
        com.yy.base.taskexecutor.u.W(r12);
        return;
    L19:
        com.yy.base.logger.m.l("CaptureScreenPresenter", "copy failed:", new Object[0]);
        r12 = new com.yy.hiyo.channel.plugins.radio.screenrecord.e(r9);
        goto L20
    L5:
        File r3 = new File(w1.Y());
        r3.mkdirs();
        File r4 = new File(r3, r0);
        File r5 = r9.l;
        if (r5 != null) goto L8;
    L10:
        boolean r6 = false;
    L11:
        if (r6 == false) goto L13;
        return;
    L13:
        String r7 = r4.getAbsolutePath();
        String[] r13 = {r7};
        String[] r14 = {MimeType.MP4.toString()};
        if (w1.t(r8.getAbsolutePath(), r7) == false) goto L16;
        MediaScannerConnection.scanFile(com.yy.base.g.b, r13, r14, new n());
        goto L17
    L16:
        r2 = false;
        goto L17
    L8:
        if (r4.length() != r5.length()) goto L10;
        r6 = true;
        goto L11
    }

    private static final void Tf(String r0, Uri r1) {
    }

    private static final void Uf(boolean r1, CaptureScreenPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 == false) goto L5;
        int r3 = R.string.tips_screen_record_publish_failed_save_success;
    L6:
        com.yy.hiyo.channel.plugins.radio.screenrecord.b r0 = r2.j;
        if (r0 == null) goto L9;
        r0.r6();
    L9:
        r2.Df();
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) r2.getMvpContext()).getContext(), r3);
        return;
    L5:
        r3 = R.string.tips_screen_record_save_success;
        goto L6
    }

    private static final void Vf(CaptureScreenPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) r1.getMvpContext()).getContext(), R.string.tip_save_notice_failed);
    }

    private final void Yf(boolean r5) {
        com.yy.base.taskexecutor.u.Y(this.x);
        this.t = r5;
        this.i.p();
        this.q = SystemClock.elapsedRealtime() - this.p;
        com.yy.base.logger.m.l("CaptureScreenPresenter", "Stop record " + this.q, new Object[0]);
    }

    private final void Zf(int r4) {
        int r0 = this.h;
        this.h = r4;
        if (r4 != 0) goto L5;
        if (r0 == 0) goto L34;
        com.yy.hiyo.channel.plugins.radio.screenrecord.b r1 = this.j;
        if (r1 == null) goto L34;
        r1.W1();
    L34:
        com.yy.base.logger.m.l("CaptureScreenPresenter", "updateRecordStatus " + r0 + " -> " + r4, new Object[0]);
        return;
    L5:
        if (r4 != 1) goto L7;
    L20:
        if (r0 == 0) goto L23;
        if (r0 == 20) goto L23;
    L27:
        com.yy.hiyo.channel.plugins.radio.screenrecord.b r2 = this.j;
        if (r2 == null) goto L34;
        r2.S8(r4);
    L23:
        com.yy.hiyo.channel.plugins.radio.screenrecord.b r3 = this.j;
        if (r3 == null) goto L26;
        r3.ka();
    L26:
        Cf();
        goto L27
    L7:
        if (r4 == 2) goto L20;
        if (r4 == 3) goto L20;
        if (r4 == 10) goto L17;
        if (r4 != 20) goto L34;
        com.yy.hiyo.channel.plugins.radio.screenrecord.b r5 = this.j;
        if (r5 == null) goto L34;
        File r6 = this.l;
        Intrinsics.e(r6);
        r5.b5(r6);
        goto L34
    L17:
        com.yy.hiyo.channel.plugins.radio.screenrecord.b r7 = this.j;
        if (r7 == null) goto L34;
        r7.W4();
        goto L34
    }

    public static /* synthetic */ void jf(CaptureScreenPresenter r0) {
        Jf(r0);
    }

    public static /* synthetic */ void kf(CaptureScreenPresenter r0) {
        Hf(r0);
    }

    public static /* synthetic */ void lf(CaptureScreenPresenter r0) {
        Lf(r0);
    }

    public static /* synthetic */ void mf(File r0, CaptureScreenPresenter r1, boolean r2) {
        Sf(r0, r1, r2);
    }

    public static /* synthetic */ void nf(CaptureScreenPresenter r0) {
        If(r0);
    }

    public static /* synthetic */ void pf(CaptureScreenPresenter r0) {
        Gf(r0);
    }

    public static /* synthetic */ void qf(CaptureScreenPresenter r0) {
        Ef(r0);
    }

    public static /* synthetic */ void rf(boolean r0, CaptureScreenPresenter r1) {
        Uf(r0, r1);
    }

    public static /* synthetic */ void sf(CaptureScreenPresenter r0) {
        Mf(r0);
    }

    @RequiresApi
    private final void startRecord() {
        File r1 = Ff();
        if (r1.exists() == true) goto L5;
        r1.mkdirs();
    L5:
        long r2 = System.currentTimeMillis();
        File r4 = new File(r1, "video_" + r2 + ".mp4");
        File r5 = new File(r1, "cover_" + r2 + ".jpg");
        this.l = r4;
        this.m = r5;
        this.t = false;
        boolean r3 = true;
        this.u = true;
        c0 r6 = ServiceManagerProxy.d();
        Intrinsics.e(r6);
        com.hgrouter.service.b r7 = r6.U(com.yy.mediaservice.x.class);
        Intrinsics.checkNotNullExpressionValue(r7, "getServiceManager()!!.ge…ent::class.java\n        )");
        com.yy.mediaservice.room.a r8 = com.yy.mediaservice.x.a.a((com.yy.mediaservice.x) r7, e(), false, 2, null);
        if (r8 == null) goto L8;
        boolean r9 = r8.R(1);
    L9:
        if (r8 == null) goto L11;
        boolean r10 = r8.R(2);
    L13:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(VideoPkPresenter.class) == true) goto L15;
    L17:
        boolean r11 = false;
    L18:
        com.yy.hiyo.channel.plugins.radio.screenrecord.impl.k r12 = this.i;
        if (r9 == true) goto L24;
        if (r11 == true) goto L24;
        if (r10 == true) goto L24;
        boolean r13 = false;
    L25:
        r12.m(r13);
        com.yy.base.logger.m.l("CaptureScreenPresenter", "startRecord Mic:" + r9 + " FileAudio:" + r10 + " LinkMic:" + r11, new Object[0]);
        this.i.o(r4);
        Zf(10);
        Qf(0);
        com.yy.hiyo.channel.cbase.module.ktv.base.h r14 = ((RadioPresenter) getPresenter(RadioPresenter.class)).Hf();
        if (r14 != null) goto L28;
    L30:
        boolean r15 = false;
    L32:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(VideoPkPresenter.class) == true) goto L34;
    L36:
        r3 = false;
    L37:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.g0(r3, r15, e());
        com.yy.base.logger.m.l("CaptureScreenPresenter", "Start Record " + r4.getAbsolutePath(), new Object[0]);
        return;
    L34:
        if (((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).mf() == false) goto L36;
    L28:
        if (r14.f() != 1) goto L30;
        r15 = true;
    L24:
        r13 = true;
        goto L25
    L15:
        if (((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).mf() == false) goto L17;
        r11 = true;
        goto L18
    L11:
        r10 = false;
        goto L13
    L8:
        r9 = false;
        goto L9
    }

    public static /* synthetic */ void tf(File r0) {
        Kf(r0);
    }

    public static /* synthetic */ void uf(String r0, Uri r1) {
        Tf(r0, r1);
    }

    public static /* synthetic */ void vf(CaptureScreenPresenter r0) {
        Vf(r0);
    }

    public static final /* synthetic */ void wf(CaptureScreenPresenter r0) {
        r0.Df();
    }

    public static final /* synthetic */ File xf(CaptureScreenPresenter r0) {
        return r0.Ff();
    }

    public static final /* synthetic */ File yf(CaptureScreenPresenter r0) {
        return r0.m;
    }

    public static final /* synthetic */ void zf(CaptureScreenPresenter r0, boolean r1) {
        r0.Rf(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.a
    public void B6() {
        File r0 = this.l;
        if (this.u == false) goto L13;
        boolean r1 = true;
        if (r0 != null) goto L7;
    L9:
        r1 = false;
    L10:
        if (r1 == false) goto L14;
        Df();
        this.u = false;
        return;
    L14:
        return;
    L7:
        if (r0.exists() != true) goto L9;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.impl.h
    public void Od() {
        Zf(3);
        com.yy.base.taskexecutor.u.X(this.w, 1000);
    }

    public void Pf() {
        this.i.k();
    }

    public void Wf(@NotNull com.yy.hiyo.channel.component.bottombar.f r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomView");
        this.k = r2;
    }

    public void Xf(@NotNull com.yy.hiyo.channel.plugins.radio.screenrecord.b r2) {
        Intrinsics.checkNotNullParameter(r2, "captureScreenView");
        r2.setPresenter(this);
        this.j = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.a
    @Nullable
    public UserInfoKS Zc() {
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.u3(com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.a
    public void cancelRecord() {
        boolean r1 = true;
        if (this.h != 10) goto L5;
        Yf(true);
    L6:
        com.yy.hiyo.channel.cbase.module.ktv.base.h r0 = ((RadioPresenter) getPresenter(RadioPresenter.class)).Hf();
        if (r0 != null) goto L9;
    L11:
        r1 = false;
    L12:
        boolean r2 = ((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).mf();
        com.yy.hiyo.channel.cbase.channelhiido.f.a.e0(r2, r1, e());
        return;
    L9:
        if (r0.f() != 1) goto L11;
    L5:
        Zf(0);
        com.yy.base.taskexecutor.u.Y(this.x);
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.impl.h
    public void gc() {
        Zf(0);
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.tips_screen_record_failed);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.impl.h
    public void i8() {
        final File r0 = this.l;
        if (r0 != null) goto L5;
    L13:
        com.yy.base.logger.m.l("CaptureScreenPresenter", "File Not exist? " + r0, new Object[0]);
        com.yy.base.taskexecutor.u.W(new i(this));
        return;
    L5:
        if (r0.length() < 1) goto L13;
        if (this.t == false) goto L10;
        com.yy.base.taskexecutor.u.q(new j(r0));
        Runnable r1 = new k(this);
    L11:
        com.yy.base.taskexecutor.u.W(r1);
        return;
    L10:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.f0((int) r0.length(), (int) this.q, e(), String.valueOf(this.s));
        Nf(r0);
        r1 = new l(this);
        goto L11
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r5) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super.mo751if(r5);
        com.yy.hiyo.channel.plugins.radio.screenrecord.impl.k r6 = this.i;
        String r0 = getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.channelId");
        t0 r1 = getChannel().D3();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.mediaService");
        r6.j(r0, r1, this.o, this.r);
        this.i.n(this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this);
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.channel.plugins.radio.screenrecord.c(this));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.impl.h
    public void jc() {
        this.p = SystemClock.elapsedRealtime();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.a
    public void nc(@NotNull String r32) {
        Intrinsics.checkNotNullParameter(r32, "text");
        File r1 = this.l;
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.length() < 1) goto L17;
        File r2 = this.m;
        if (r2 != null) goto L10;
    L14:
        sc();
        return;
    L10:
        if (r2.length() < 1) goto L14;
        this.u = false;
        long r13 = System.currentTimeMillis();
        String r3 = r1.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r3, "videoFile.absolutePath");
        int r4 = (int) this.q;
        String r5 = r2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r5, "coverFile.absolutePath");
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.g.class)).lu(new k0(null, new h0(r3, r4, r5, 1, this.o, this.r, null, null, null, null, 960, null), r32, null, new com.yy.hiyo.bbs.base.bean.g0(0.0f, 0.0f, null, 7, null), 0, null, null, null, 0, 0, null, 4073, null), new c(r13, this), new d());
        com.yy.base.logger.m.l("CaptureScreenPresenter", "Publish Start " + this.l, new Object[0]);
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r1) {
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.k = null;
        this.i.l();
        Df();
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.e, this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.a
    public void sc() {
        com.yy.appbase.permission.helper.e.f(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), new e(this));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.a
    public void stopRecord() {
        this.s = 1;
        if ((SystemClock.elapsedRealtime() - this.p) >= 3000) goto L5;
        Yf(true);
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.tips_screen_record_less_min_time);
        return;
    L5:
        Yf(false);
    }
}
