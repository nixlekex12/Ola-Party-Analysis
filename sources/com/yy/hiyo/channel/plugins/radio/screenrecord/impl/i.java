package com.yy.hiyo.channel.plugins.radio.screenrecord.impl;

import android.content.Context;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.o0;
import com.yy.appbase.unifyconfig.config.p0;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
@SourceDebugExtension
public final class i extends g implements t {

    @NotNull
    public static final a o = null;
    private final int g;
    private final int h;

    @Nullable
    private VirtualDisplay i;

    @Nullable
    private Runnable j;

    @Nullable
    private MediaProjection k;

    @Nullable
    private MediaProjectionManager l;

    @Nullable
    private Intent m;

    @Nullable
    private Surface n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ i a;

        public b(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            i.i(this.a);
        }
    }

    public static final class c extends MediaProjection.Callback {
        c() {
        }

        @Override // android.media.projection.MediaProjection.Callback
        public void onStop() {
            super.onStop();
        }
    }

    static {
        o = new a(null);
    }

    public i(int r1, int r2) {
        this.g = r1;
        this.h = r2;
    }

    public static final /* synthetic */ void i(i r0) {
        r0.p();
    }

    @RequiresApi
    private final boolean j() {
        Intent r0 = this.m;
        if (r0 != null) goto L5;
        return false;
    L5:
        MediaProjection r2 = this.k;
        if (r2 == null) goto L10;
        if (r2 == null) goto L9;
        r2.stop();
    L9:
        this.k = null;
    L10:
        MediaProjection r1 = k().getMediaProjection(-1, r0);
        this.k = r1;
        if (r1 == null) goto L14;
        return true;
    L14:
        return false;
    }

    @RequiresApi
    private final MediaProjectionManager k() {
        MediaProjectionManager r0 = this.l;
        if (r0 != null) goto L5;
        Object r1 = com.yy.base.g.b.getSystemService("media_projection");
        Intrinsics.f(r1, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
        r0 = (MediaProjectionManager) r1;
    L5:
        this.l = r0;
        return r0;
    }

    private final void m(int r4, int r5, Intent r6) {
        int r0 = Build.VERSION.SDK_INT;
        if (r4 == 3002) goto L5;
        return;
    L5:
        if (r5 == (-1)) goto L8;
        com.yy.base.logger.m.l("ScreenVideoEncoder", "User cancelled", new Object[0]);
        com.yy.hiyo.channel.cbase.channelhiido.f.a.u(false);
        return;
    L8:
        this.m = r6;
        if (r0 < 29) goto L11;
        com.yy.base.logger.m.l("ScreenVideoEncoder", "android q process", new Object[0]);
        Context r7 = ((com.yy.appbase.service.h) ServiceManagerProxy.c().U(com.yy.appbase.service.h.class)).mN().getContext();
        Intent r1 = new Intent();
        r1.setClassName("com.live.party", "com.yy.hiyo.app.screenrecord.CaptureScreenService");
        r1.putExtra("code", r5);
        r1.putExtra(RemoteMessageConst.DATA, r6);
        androidx.core.content.h.a(r7, r1);
        return;
    L11:
        if (j() == false) goto L13;
        n();
        com.yy.hiyo.channel.cbase.channelhiido.f.a.u(true);
        return;
    L13:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.u(false);
    }

    private final void n() {
        Runnable r0 = this.j;
        if (r0 == null) goto L5;
        r0.run();
    L5:
        this.j = null;
    }

    @RequiresApi
    private final void p() {
        FragmentActivity r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.c().U(com.yy.appbase.service.h.class)).mN().getActivity();
        z r1 = z.i();
        int r2 = com.yy.hiyo.channel.b.v;
        r1.t(r2, this);
        z.i().p(r2, this);
        r0.startActivityForResult(k().createScreenCaptureIntent(), 3002);
        com.yy.hiyo.channel.cbase.channelhiido.f.a.p0();
        com.yy.base.logger.m.l("ScreenVideoEncoder", "Request Capture Permission", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.impl.g
    @NotNull
    protected MediaFormat a() {
        MediaFormat r0 = MediaFormat.createVideoFormat("video/avc", this.g, this.h);
        Intrinsics.checkNotNullExpressionValue(r0, "createVideoFormat(mime, width, height)");
        if (new MediaCodecList(1).findEncoderForFormat(r0) != null) goto L5;
        com.yy.base.logger.m.w("ScreenVideoEncoder", "NOT SUPPORT video/avc??", new Object[0]);
    L5:
        com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.BBS_POST_CONFIG);
        if ((r2 instanceof o0) == false) goto L8;
        o0 r3 = (o0) r2;
    L9:
        if (r3 == null) goto L13;
        p0 r4 = r3.a();
        if (r4 == null) goto L13;
        int r5 = r4.d();
    L14:
        int r6 = Math.min(Math.max(r5, 800), 20000);
        com.yy.base.logger.m.l("ScreenVideoEncoder", " BitRate: " + r6, new Object[0]);
        r0.setInteger("color-format", 2130708361);
        float r7 = (float) Segment.SHARE_MINIMUM;
        r0.setInteger("bitrate", (int) (((((float) r6) / 1000.0f) * r7) * r7));
        r0.setInteger("frame-rate", 20);
        r0.setInteger("i-frame-interval", 2);
        return r0;
    L13:
        r5 = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        goto L14
    L8:
        r3 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.impl.g
    protected void c(@NotNull MediaCodec r2) {
        Intrinsics.checkNotNullParameter(r2, "encoder");
        this.n = r2.createInputSurface();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.impl.g
    public void d() {
        super.d();
        z.i().t(com.yy.hiyo.channel.b.v, this);
        z.i().t(com.yy.hiyo.channel.b.x, this);
        if (Build.VERSION.SDK_INT < 29) goto L6;
        Context r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.c().U(com.yy.appbase.service.h.class)).mN().getContext();
        Intent r1 = new Intent();
        r1.setClassName("com.live.party", "com.yy.hiyo.app.screenrecord.CaptureScreenService");
        r0.stopService(r1);
        com.yy.base.logger.m.l("ScreenVideoEncoder", "releaseService", new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.impl.g
    public void h() {
        VirtualDisplay r0 = this.i;
        if (r0 == null) goto L5;
        r0.release();
    L5:
        this.i = null;
        MediaProjection r1 = this.k;
        if (r1 == null) goto L8;
        r1.stop();
    L8:
        this.k = null;
        Surface r2 = this.n;
        if (r2 == null) goto L11;
        r2.release();
    L11:
        this.n = null;
        super.h();
    }

    public final void l() {
        z.i().p(com.yy.hiyo.channel.b.v, this);
        z.i().p(com.yy.hiyo.channel.b.x, this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.NOTIFICATION);
        int r0 = r8.a;
        int r1 = com.yy.hiyo.channel.b.v;
        if (r0 != r1) goto L11;
        Object r2 = r8.b;
        if ((r2 instanceof Object[]) == false) goto L9;
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] r3 = (Object[]) r2;
        if (r3.length != 3) goto L9;
        Object r4 = r3[0];
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Int");
        int r5 = ((Integer) r4).intValue();
        Object r6 = r3[1];
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Int");
        m(r5, ((Integer) r6).intValue(), (Intent) r3[2]);
    L9:
        z.i().t(r1, this);
    L11:
        if (r8.a != com.yy.hiyo.channel.b.x) goto L22;
        Object r9 = r8.b;
        if ((r9 instanceof MediaProjection) == false) goto L20;
        MediaProjection r7 = this.k;
        if (r7 == null) goto L19;
        if (r7 == null) goto L18;
        r7.stop();
    L18:
        this.k = null;
    L19:
        this.k = (MediaProjection) r9;
        n();
        com.yy.hiyo.channel.cbase.channelhiido.f.a.u(true);
        return;
    L20:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.u(false);
        return;
    }

    @RequiresApi
    public final void o(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "readyCallback");
        this.j = r2;
        if (j() == false) goto L8;
        if (Build.VERSION.SDK_INT >= 34) goto L8;
        n();
        return;
    L8:
        if (u.O() == false) goto L10;
        i(this);
        return;
    L10:
        u.W(new b(this));
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(@NotNull MediaCodec r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "codec");
        com.yy.base.logger.m.d("ScreenVideoEncoder", "Ignore , Video Input from Surface", new Object[0]);
    }

    public final boolean q() {
        g();
        MediaProjection r0 = this.k;
        VirtualDisplay r1 = null;
        if (r0 == null) goto L5;
        r0.registerCallback(new c(), null);
    L5:
        MediaProjection r3 = this.k;
        if (r3 == null) goto L8;
        r1 = r3.createVirtualDisplay("Recording Display", this.g, this.h, 1, 1, this.n, null, null);
    L8:
        this.i = r1;
        boolean r2 = true;
        if (r1 == null) goto L11;
    L19:
        com.yy.base.logger.m.l("ScreenVideoEncoder", "startRecord " + this.i, new Object[0]);
        return true;
    L11:
        if (Build.VERSION.SDK_INT >= 34) goto L19;
        StringBuilder r4 = new StringBuilder();
        r4.append("startRecord Failed! ");
        r4.append(this.i);
        r4.append(' ');
        if (this.k == null) goto L17;
        r2 = false;
    L17:
        r4.append(r2);
        com.yy.base.logger.m.l("ScreenVideoEncoder", r4.toString(), new Object[0]);
        return false;
    }
}
