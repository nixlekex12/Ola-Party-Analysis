package com.yy.hiyo.record.videoedit.viewmodel;

import android.os.Bundle;
import android.os.Message;
import androidx.lifecycle.t;
import com.google.android.gms.common.ConnectionResult;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.ycloud.api.common.BaseVideoView;
import com.ycloud.mediaprocess.k;
import com.ycloud.ymrmodel.MediaSampleExtraInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.o0;
import com.yy.appbase.unifyconfig.config.p0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.framework.core.v;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.record.data.MusicInfo;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class VideoExportPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> {

    @NotNull
    public static final a d = null;

    @Nullable
    private com.ycloud.api.process.f a;

    @NotNull
    private final t<com.yy.hiyo.record.data.a> b;
    private int c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.ycloud.api.videorecord.d {
        b() {
        }

        @Override // com.ycloud.api.videorecord.d
        public void a(@Nullable MediaSampleExtraInfo r3, long r4) {
            m.l("VideoExportPresenter", "onRequireMediaInfo " + r3 + ' ' + r4, new Object[0]);
        }

        @Override // com.ycloud.api.videorecord.d
        public void b(@Nullable MediaSampleExtraInfo r3) {
            m.l("VideoExportPresenter", "onRequireMediaInfo " + r3, new Object[0]);
        }
    }

    public static final class c implements com.ycloud.api.process.b {
        final /* synthetic */ VideoExportPresenter a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        c(VideoExportPresenter r1, String r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.ycloud.api.process.b
        public void a() {
            m.l("VideoExportPresenter", "Export Video Completed", new Object[0]);
            com.ycloud.api.process.f r0 = VideoExportPresenter.af(this.a);
            if (r0 == null) goto L5;
            r0.e();
        L5:
            VideoExportPresenter.cf(this.a, null);
            VideoExportPresenter.df(this.a, this.b, this.c);
        }

        @Override // com.ycloud.api.process.b
        public void b(int r3, @Nullable String r4) {
            m.l("VideoExportPresenter", "Export Video onExtraInfo " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.ycloud.api.process.b
        public void onError(int r8, @Nullable String r9) {
            m.w("VideoExportPresenter", "Export Video Error " + r8 + ' ' + r9, new Object[0]);
            w1.C(new File(this.b));
            VideoExportPresenter.ef(this.a, new com.yy.hiyo.record.data.a(5, R.string.tips_unknown_error, 0, 4, null));
        }

        @Override // com.ycloud.api.process.b
        public void onProgress(float r7) {
            VideoExportPresenter.ef(this.a, new com.yy.hiyo.record.data.a(6, 0, kotlin.math.a.b(90 * r7)));
            m.l("VideoExportPresenter", "Export Video Progress " + r7, new Object[0]);
        }
    }

    public static final class d implements com.ycloud.api.process.b {
        final /* synthetic */ VideoExportPresenter a;
        final /* synthetic */ com.ycloud.mediaprocess.g b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        d(VideoExportPresenter r1, com.ycloud.mediaprocess.g r2, String r3, String r4, String r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        public static /* synthetic */ void c(String r0) {
            d(r0);
        }

        private static final void d(String r2) {
            Intrinsics.checkNotNullParameter(r2, "$srcPath");
            w1.C(new File(r2));     // Catch: Exception -> L5
            return;
        L5:
            m.w("VideoExportPresenter", "DELETE FILE FAIL", new Object[0]);
        }

        @Override // com.ycloud.api.process.b
        public void a() {
            m.l("VideoExportPresenter", "snapshot onEnd(): " + this.c, new Object[0]);
            this.b.release();
            VideoExportPresenter.bf(this.a, this.d, this.c);
            VideoExportPresenter.ef(this.a, new com.yy.hiyo.record.data.a(4, R.string.tips_succeed, 0, 4, null));
            final String r0 = this.e;
            u.q(new f(r0));
        }

        @Override // com.ycloud.api.process.b
        public void b(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "errMsg");
        }

        @Override // com.ycloud.api.process.b
        public void onError(int r8, @NotNull String r9) {
            Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
            m.w("VideoExportPresenter", "snapshot onError():" + r8 + ", " + r9, new Object[0]);
            this.b.release();
            VideoExportPresenter.ef(this.a, new com.yy.hiyo.record.data.a(5, R.string.tips_unknown_error, 0, 4, null));
        }

        @Override // com.ycloud.api.process.b
        public void onProgress(float r6) {
            VideoExportPresenter.ef(this.a, new com.yy.hiyo.record.data.a(6, 0, kotlin.math.a.b((r6 * 10) + 90)));
        }
    }

    static {
        d = new a(null);
    }

    public VideoExportPresenter() {
        t<com.yy.hiyo.record.data.a> r0 = new t();
        this.b = r0;
        r0.q(new com.yy.hiyo.record.data.a(0, 0, 0, 6, null));
    }

    public static /* synthetic */ void Xe(VideoExportPresenter r0, com.yy.hiyo.record.data.a r1) {
        qf(r0, r1);
    }

    public static /* synthetic */ void Ye(String r0, VideoExportPresenter r1, String r2, VideoEditUIComponentPresenter r3) {
        mf(r0, r1, r2, r3);
    }

    public static /* synthetic */ void Ze(VideoExportPresenter r0, BaseVideoView r1, MusicInfo r2, String r3, String r4) {
        gf(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ com.ycloud.api.process.f af(VideoExportPresenter r0) {
        return r0.a;
    }

    public static final /* synthetic */ void bf(VideoExportPresenter r0, String r1, String r2) {
        r0.lf(r1, r2);
    }

    public static final /* synthetic */ void cf(VideoExportPresenter r0, com.ycloud.api.process.f r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void df(VideoExportPresenter r0, String r1, String r2) {
        r0.nf(r1, r2);
    }

    public static final /* synthetic */ void ef(VideoExportPresenter r0, com.yy.hiyo.record.data.a r1) {
        r0.pf(r1);
    }

    private static final void gf(VideoExportPresenter r4, BaseVideoView r5, MusicInfo r6, String r7, String r8) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$videoView");
        Intrinsics.checkNotNullParameter(r7, "$videoSrcPath");
        Intrinsics.checkNotNullParameter(r8, "$filter");
        r4.pf(new com.yy.hiyo.record.data.a(6, 0, 0));
        String r9 = r5.getAudioFilePath();
        m.l("VideoExportPresenter", "export Video Music Finish " + r9, new Object[0]);
        r4.kf(r6, r9, r7, r8);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final String m801if() {
        long r0 = System.currentTimeMillis();
        StringBuilder r3 = new StringBuilder();
        r3.append(com.yy.base.utils.filestorage.b.l().u().getAbsolutePath());
        String r4 = File.separator;
        r3.append(r4);
        r3.append("bbs");
        r3.append(r4);
        r3.append("video");
        r3.append(r4);
        r3.append(r0);
        r3.append(".mp4");
        File r2 = new File(r3.toString());
        File r1 = r2.getParentFile();
        boolean r5 = false;
        if (r1 != null) goto L5;
    L7:
        if (r5 == false) goto L9;
        w1.b(r1.getAbsolutePath(), true);
    L9:
        String r6 = r2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r6, "file.absolutePath");
        return r6;
    L5:
        if (r1.exists() == true) goto L7;
        r5 = true;
        goto L7
    }

    private final String jf() {
        long r0 = System.currentTimeMillis();
        StringBuilder r3 = new StringBuilder();
        r3.append(com.yy.base.utils.filestorage.b.l().u().getAbsolutePath());
        String r4 = File.separator;
        r3.append(r4);
        r3.append("bbs");
        r3.append(r4);
        r3.append("video");
        r3.append(r4);
        r3.append("Cover_");
        r3.append(r0);
        r3.append(".jpg");
        File r2 = new File(r3.toString());
        File r1 = r2.getParentFile();
        boolean r5 = false;
        if (r1 != null) goto L5;
    L7:
        if (r5 == false) goto L9;
        w1.b(r1.getAbsolutePath(), true);
    L9:
        String r6 = r2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r6, "file.absolutePath");
        return r6;
    L5:
        if (r1.exists() == true) goto L7;
        r5 = true;
        goto L7
    }

    private final void kf(MusicInfo r9, String r10, String r11, String r12) {
        k r4 = new k(com.yy.base.g.b);
        boolean r0 = true;
        if (r10 != null) goto L5;
    L10:
        r0 = false;
    L11:
        float r1 = 0.0f;
        float r2 = 1.0f;
        if (r0 == false) goto L18;
        if (r9 == null) goto L15;
        r1 = r9.getMVideoVolume();
    L15:
        if (r9 == null) goto L17;
        r2 = r9.getMBgmVolume();
    L17:
        r4.i(r10, r1, r2, 0);
        r4.j(r10);
        m.l("VideoExportPresenter", "videoExport  bgmV = " + r4.e + " videV=" + r4.d, new Object[0]);
    L19:
        String r13 = m801if();
        com.ycloud.api.process.f r14 = new com.ycloud.api.process.f(com.yy.base.g.b, r11, r13, r4, true);
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.BBS_POST_CONFIG);
        if ((r3 instanceof o0) == false) goto L22;
        o0 r5 = (o0) r3;
    L23:
        if (r5 == null) goto L27;
        p0 r6 = r5.a();
        if (r6 == null) goto L27;
        int r7 = r6.d();
    L28:
        int r8 = Math.min(Math.max(r7, 800), 20000);
        m.l("VideoExportPresenter", " BitRate: " + r8, new Object[0]);
        r14.g(((float) r8) / 1000.0f);
        r14.f(22.0f);
        r14.d().c(r12);
        r14.h(new b());
        r14.i(new c(this, r13, r11));
        this.a = r14;
        r14.c();
        return;
    L27:
        r7 = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        goto L28
    L22:
        r5 = null;
        goto L23
    L18:
        r4.h("", 1.0f, 0.0f);
        goto L19
    L5:
        if (r10.length() <= 0) goto L7;
        boolean r15 = true;
    L8:
        if (r15 != true) goto L10;
    L7:
        r15 = false;
        goto L8
    }

    private final void lf(final String r3, final String r4) {
        final VideoEditUIComponentPresenter r0 = (VideoEditUIComponentPresenter) getMvpContext().getPresenter(VideoEditUIComponentPresenter.class);
        u.q(new com.yy.hiyo.record.videoedit.viewmodel.c(r3, this, r4, r0));
    }

    private static final void mf(String r3, VideoExportPresenter r4, String r5, VideoEditUIComponentPresenter r6) {
        Intrinsics.checkNotNullParameter(r3, "$videoPath");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$coverPath");
        Intrinsics.checkNotNullParameter(r6, "$uiPresenter");
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.f.f;
        com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1 = new com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a();
        r1.c = 576;
        r1.d = Segment.SHARE_MINIMUM;
        r1.e = r4.c;
        r1.b = r3;
        r1.c(r5);
        com.yy.hiyo.videorecord.bean.c r7 = ((com.yy.hiyo.videorecord.u) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.u.class)).sv(r3);
        if (r7 == null) goto L5;
        r1.g = r7.g;
        r1.h = r7.i;
    L5:
        Bundle r8 = new Bundle();
        MusicInfo r9 = r6.getSelectMusicLiveData().f();
        String r10 = "";
        if (r9 == null) goto L9;
        String r11 = r9.getSongId();
        if (r11 == null) goto L9;
    L10:
        r8.putString("SONGID", r11);
        MusicInfo r12 = r6.getSelectMusicLiveData().f();
        if (r12 == null) goto L16;
        String r13 = r12.getSongName();
        if (r13 == null) goto L16;
        r10 = r13;
    L16:
        r8.putString("SONGNAME", r10);
        r8.putLong("VIDEOFROM", r6.Ye());
        r8.putInt("MASKID", r6.Ze());
        r1.d(r8);
        r0.obj = r1;
        v.r().n(r0);
        return;
    L9:
        r11 = "";
        goto L10
    }

    private final void nf(String r9, String r10) {
        String r3 = jf();
        com.ycloud.mediaprocess.g r6 = new com.ycloud.mediaprocess.g();
        r6.setPath(r9, r3);
        r6.i(0.0d);
        r6.a(0, 0);
        r6.setMediaListener(new d(this, r6, r3, r9, r10));
        r6.j();
    }

    private final void pf(final com.yy.hiyo.record.data.a r2) {
        if (u.O() == false) goto L5;
        this.b.q(r2);
        return;
    L5:
        u.W(new e(this, r2));
    }

    private static final void qf(VideoExportPresenter r1, com.yy.hiyo.record.data.a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$action");
        r1.pf(r2);
    }

    public final void ff(@Nullable final MusicInfo r9, @NotNull final BaseVideoView r10, @NotNull final String r11, @NotNull final String r12, int r13) {
        Intrinsics.checkNotNullParameter(r10, "videoView");
        Intrinsics.checkNotNullParameter(r11, "videoSrcPath");
        Intrinsics.checkNotNullParameter(r12, "filter");
        com.ycloud.api.process.f r0 = this.a;
        if (r0 == null) goto L9;
        if (r0 == null) goto L6;
        r0.a();
    L6:
        com.ycloud.api.process.f r1 = this.a;
        if (r1 == null) goto L9;
        r1.e();
    L9:
        this.c = r13;
        m.l("VideoExportPresenter", "export Video Start", new Object[0]);
        u.q(new com.yy.hiyo.record.videoedit.viewmodel.d(this, r10, r9, r11, r12));
    }

    @NotNull
    public final t<com.yy.hiyo.record.data.a> hf() {
        return this.b;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.ycloud.api.process.f r0 = this.a;
        if (r0 == null) goto L8;
        if (r0 == null) goto L6;
        r0.e();
    L6:
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@NotNull com.yy.hiyo.mvp.base.h r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
    }
}
