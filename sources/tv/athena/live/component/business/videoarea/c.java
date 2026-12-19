package tv.athena.live.component.business.videoarea;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.thunder.livesdk.ThunderMultiVideoViewParam;
import com.thunder.livesdk.ThunderVideoCanvas;
import com.thunder.livesdk.ThunderVideoEncoderConfiguration;
import com.thunder.livesdk.video.ThunderPlayerMultiView;
import com.thunder.livesdk.video.ThunderPlayerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.klog.api.KLog;
import tv.athena.live.api.videoarea.LivePublishPlayType;
import tv.athena.live.api.videoarea.VideoPositionWrapper;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class c extends tv.athena.live.basesdk.thunderblotwrapper.a implements tv.athena.live.base.arch.d {
    public static final a f = null;
    private final Map<String, WeakReference<ThunderVideoCanvas>> a;
    private ThunderPlayerMultiView b;
    private VideoAreaComponent c;
    private tv.athena.live.base.manager.a d;
    private tv.athena.live.basesdk.thunderblotwrapper.d e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public c() {
        this.a = new LinkedHashMap();
    }

    public final void g() {
        KLog.i("VideoAreaViewModel", "destroy");
        tv.athena.core.sly.a.a.c(this);
        Iterator<Map.Entry<String, WeakReference<ThunderVideoCanvas>>> r0 = this.a.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L18;
        Map.Entry<String, WeakReference<ThunderVideoCanvas>> r1 = r0.next();
        Object r2 = null;
        if (r1 == null) goto L10;
        WeakReference<ThunderVideoCanvas> r3 = r1.getValue();
        if (r3 == null) goto L10;
        ThunderVideoCanvas r4 = r3.get();
    L11:
        if (r4 == null) goto L13;
        r2 = r4.mView;
    L13:
        View r5 = (View) r2;
        if (r5 == null) goto L4;
        ViewParent r6 = r5.getParent();
        if (r6 == null) goto L4;
        ((ViewGroup) r6).removeView(r5);
    L10:
        r4 = null;
        goto L11
    L18:
        this.a.clear();
    }

    public final void h() {
    }

    public final void i(@NotNull VideoAreaComponent r3) {
        Intrinsics.g(r3, "component");
        tv.athena.live.utils.a.f("VideoAreaViewModel", "onCreate(" + r3 + ')');
        tv.athena.core.sly.a.a.b(this);
        j(r3);
    }

    public final void j(@NotNull VideoAreaComponent r3) {
        Intrinsics.g(r3, "component");
        tv.athena.live.utils.a.f("VideoAreaViewModel", "setComponent(" + r3 + ')');
        this.c = r3;
        this.d = r3.c().b();
        this.e = r3.c().e();
    }

    public final void k(@NotNull String r6, @NotNull String r7, @Nullable ViewGroup r8) {
        Intrinsics.g(r6, "sid");
        Intrinsics.g(r7, "remoteUid");
        if (TextUtils.isEmpty(r7) == true) goto L24;
        if (r8 == null) goto L24;
        tv.athena.live.utils.a.f("VideoAreaViewModel", "startRemotePreview sid = " + r6 + " remoteUid = " + r7);
        r8.removeAllViews();
        tv.athena.live.basesdk.liveroom.b r2 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r2, "LivePlatformSdk.getInstance()");
        ThunderPlayerView r0 = new ThunderPlayerView(r2.h());
        ThunderVideoCanvas r3 = new ThunderVideoCanvas(r0, 2, r7);
        r8.addView(r0, -1, -1);
        this.a.put(r7, new WeakReference(r3));
        tv.athena.live.basesdk.thunderblotwrapper.d r9 = this.e;
        if (r9 == null) goto L9;
        r9.n0(r3);
    L9:
        tv.athena.live.basesdk.thunderblotwrapper.d r10 = this.e;
        if (r10 == null) goto L12;
        r10.l0(r7, 2);
    L12:
        tv.athena.live.basesdk.thunderblotwrapper.d r11 = this.e;
        if (r11 == null) goto L15;
        r11.J0(r7, false);
    L15:
        tv.athena.live.basesdk.thunderblotwrapper.d r12 = this.e;
        if (r12 == null) goto L18;
        r12.K0(r7, false);
    L18:
        tv.athena.live.basesdk.thunderblotwrapper.d r13 = this.e;
        if (r13 == null) goto L21;
        Integer r14 = r13.c(r6, r7);
    L22:
        tv.athena.live.utils.a.f("VideoAreaViewModel", "startRemotePreview returnValue: " + r14);
        return;
    L21:
        r14 = null;
    L24:
        tv.athena.live.utils.a.c("VideoAreaViewModel", "startRemotePreview remoteUid: " + r7 + " , viewContainer: " + r8);
    }

    public final void l(@NotNull String r3, @NotNull String r4, int r5) {
        Intrinsics.g(r3, "sid");
        Intrinsics.g(r4, "remoteUid");
        tv.athena.live.utils.a.f("VideoAreaViewModel", "stopMultiRemotePreview sid: " + r3 + ", remoteUid: " + r4 + ", seatPosition: " + r5);
        tv.athena.live.basesdk.thunderblotwrapper.d r6 = this.e;
        if (r6 == null) goto L5;
        r6.J0(r4, true);
    L5:
        tv.athena.live.basesdk.thunderblotwrapper.d r7 = this.e;
        if (r7 == null) goto L8;
        r7.K0(r4, true);
    L8:
        tv.athena.live.basesdk.thunderblotwrapper.d r8 = this.e;
        if (r8 == null) goto L11;
        Integer r9 = r8.H(r3, r4);
    L12:
        tv.athena.live.utils.a.f("VideoAreaViewModel", "stopRemotePreview returnValue " + r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    public final void m(@NotNull String r3, @NotNull String r4) {
        Intrinsics.g(r3, "sid");
        Intrinsics.g(r4, "remoteUid");
        WeakReference<ThunderVideoCanvas> r0 = this.a.get(r4);
        if (r0 == null) goto L17;
        ThunderVideoCanvas r1 = r0.get();
        if (r1 == null) goto L17;
        Object r2 = r1.mView;
        if (r2 == null) goto L17;
        if ((r2 instanceof View) == false) goto L17;
        View r5 = (View) r2;
        if (r5.getParent() == null) goto L17;
        ViewParent r6 = r5.getParent();
        if (r6 == null) goto L16;
        ((ViewGroup) r6).removeView(r5);
        goto L17
    L16:
        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
    L17:
        this.a.remove(r4);
        tv.athena.live.basesdk.thunderblotwrapper.d r7 = this.e;
        if (r7 == null) goto L20;
        r7.J0(r4, true);
    L20:
        tv.athena.live.basesdk.thunderblotwrapper.d r8 = this.e;
        if (r8 == null) goto L23;
        r8.K0(r4, true);
    L23:
        tv.athena.live.basesdk.thunderblotwrapper.d r9 = this.e;
        if (r9 == null) goto L26;
        Integer r10 = r9.H(r3, r4);
    L27:
        tv.athena.live.utils.a.f("VideoAreaViewModel", "stopRemotePreview returnValue " + r10);
        return;
    L26:
        r10 = null;
        goto L27
    }

    public final void n(@NotNull String r3, @NotNull String r4, @Nullable ViewGroup r5) {
        Intrinsics.g(r3, "sid");
        Intrinsics.g(r4, "remoteUid");
        if (TextUtils.isEmpty(r4) == true) goto L24;
        if (r5 == null) goto L24;
        WeakReference<ThunderVideoCanvas> r6 = this.a.get(r4);
        Object r1 = null;
        if (r6 == null) goto L9;
        ThunderVideoCanvas r7 = r6.get();
    L10:
        if (r7 == null) goto L12;
        r1 = r7.mView;
    L12:
        if (r1 != null) goto L15;
        tv.athena.live.utils.a.f("VideoAreaViewModel", "Replace a invalid remote preview: uid=" + r4);
        return;
    L15:
        Object r8 = r7.mView;
        if (r8 == null) goto L23;
        View r9 = (View) r8;
        ViewParent r10 = r9.getParent();
        if (r10 == null) goto L20;
        ((ViewGroup) r10).removeView(r9);
    L20:
        r5.removeAllViews();
        r5.addView(r9, -1, -1);
        return;
    L23:
        throw new TypeCastException("null cannot be cast to non-null type android.view.View");
    L9:
        r7 = null;
    L24:
        tv.athena.live.utils.a.c("VideoAreaViewModel", "switchRemotePreviewContainer remoteUid: " + r4 + " , viewContainer: " + r5);
    }

    public final void startMultiRemotePreview(@NotNull String r7, @NotNull String r8, int r9) {
        Intrinsics.g(r7, "sid");
        Intrinsics.g(r8, "remoteUid");
        tv.athena.live.utils.a.f("VideoAreaViewModel", "startMultiRemotePreview sid: " + r7 + ", remoteUid: " + r8 + ", seatPosition: " + r9 + " view=" + this.b);
        ThunderVideoCanvas r0 = new ThunderVideoCanvas(this.b, 2, r8, r9 + (-1));
        tv.athena.live.basesdk.thunderblotwrapper.d r10 = this.e;
        Integer r3 = null;
        if (r10 == null) goto L5;
        Integer r11 = r10.n0(r0);
    L6:
        tv.athena.live.basesdk.thunderblotwrapper.d r1 = this.e;
        if (r1 == null) goto L9;
        Integer r2 = r1.l0(r8, 2);
    L10:
        tv.athena.live.basesdk.thunderblotwrapper.d r4 = this.e;
        if (r4 == null) goto L13;
        r4.J0(r8, false);
    L13:
        tv.athena.live.basesdk.thunderblotwrapper.d r5 = this.e;
        if (r5 == null) goto L16;
        r5.K0(r8, false);
    L16:
        tv.athena.live.basesdk.thunderblotwrapper.d r6 = this.e;
        if (r6 == null) goto L19;
        r3 = r6.c(r7, r8);
    L19:
        tv.athena.live.utils.a.f("VideoAreaViewModel", "startMultiRemotePreview  " + r11 + ", " + r2 + ' ' + r3);
        return;
    L9:
        r2 = null;
        goto L10
    L5:
        r11 = null;
        goto L6
    }

    public final void updateMultiVideoViewLayoutParam(@NotNull ArrayList<VideoPositionWrapper> r8, @Nullable VideoPositionWrapper r9, @Nullable Bitmap r10, @Nullable ViewGroup r11) {
        Intrinsics.g(r8, "videoPositionWrappers");
        tv.athena.live.utils.a.f("VideoAreaViewModel", "updateMultiVideoViewLayoutParam videoSize=" + r8.size());
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = this.e;
        if (r0 == null) goto L5;
        r0.m0(1);
    L5:
        tv.athena.live.basesdk.liveroom.b r3 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r3, "LivePlatformSdk.getInstance()");
        this.b = new ThunderPlayerMultiView(r3.h());
        if (r11 == null) goto L8;
        r11.removeAllViews();
    L8:
        if (r11 == null) goto L10;
        r11.addView(this.b, -1, -1);
    L10:
        ThunderMultiVideoViewParam r12 = new ThunderMultiVideoViewParam();
        r12.mBgBitmap = r10;
        com.yy.videoplayer.videoview.a r13 = new com.yy.videoplayer.videoview.a();
        r12.mBgPosition = r13;
        if (r9 == null) goto L13;
        r13.a = r9.getPosition();
        r12.mBgPosition.b = r9.getX();
        r12.mBgPosition.c = r9.getY();
        r12.mBgPosition.d = r9.getWidth();
        r12.mBgPosition.e = r9.getHeight();
        tv.athena.live.utils.a.f("VideoAreaViewModel", "bGVideoPosition[position=" + r9.getPosition() + " x=" + r9.getX() + " y=" + r9.getY() + " w=" + r9.getWidth() + " h=" + r9.getHeight() + ']');
    L13:
        r12.mVideoPositions = new ArrayList(r8.size());
        Iterator<T> r14 = r8.iterator();
    L15:
        if (r14.hasNext() == false) goto L17;
        VideoPositionWrapper r15 = (VideoPositionWrapper) r14.next();
        com.yy.videoplayer.videoview.a r16 = new com.yy.videoplayer.videoview.a();
        r16.a = r15.getPosition() - 1;
        r16.b = r15.getX();
        r16.c = r15.getY();
        r16.d = r15.getWidth();
        r16.e = r15.getHeight();
        r12.mVideoPositions.add(r16);
        tv.athena.live.utils.a.f("VideoAreaViewModel", "VideoPosition[position=" + r15.getPosition() + " x=" + r15.getX() + " y=" + r15.getY() + " w=" + r15.getWidth() + " h=" + r15.getHeight() + ']');
        goto L15
    L17:
        tv.athena.live.basesdk.thunderblotwrapper.d r17 = this.e;
        if (r17 == null) goto L22;
        r17.h0(r12);
        return;
    }

    public final void updateVideoEncoderConfig(@NotNull LivePublishPlayType r4) {
        Intrinsics.g(r4, "livePublishPlayType");
        tv.athena.live.utils.a.f("VideoAreaViewModel", "updateVideoEncoderConfig " + r4);
        int r5 = d.a[r4.ordinal()];
        if (r5 != 1) goto L5;
        tv.athena.live.basesdk.thunderblotwrapper.d r6 = this.e;
        if (r6 == null) goto L30;
        ThunderVideoEncoderConfiguration r0 = new ThunderVideoEncoderConfiguration();
    L18:
        r6.x0(r0);
        return;
    L30:
        return;
    L5:
        if (r5 != 2) goto L7;
        tv.athena.live.basesdk.thunderblotwrapper.d r7 = this.e;
        if (r7 == null) goto L29;
        ThunderVideoEncoderConfiguration r1 = new ThunderVideoEncoderConfiguration(1, -1);
    L14:
        r7.x0(r1);
        return;
    L29:
        return;
    L7:
        if (r5 != 3) goto L9;
        r6 = this.e;
        if (r6 == null) goto L27;
        r0 = new ThunderVideoEncoderConfiguration(2, -1);
        goto L18
    L27:
        return;
    L9:
        if (r5 != 4) goto L31;
        r7 = this.e;
        if (r7 == null) goto L25;
        r1 = new ThunderVideoEncoderConfiguration(3, -1);
        goto L14
    L25:
        return;
    }
}
