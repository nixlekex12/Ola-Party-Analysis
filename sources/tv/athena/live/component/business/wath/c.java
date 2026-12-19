package tv.athena.live.component.business.wath;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.videoarea.VideoPositionWrapper;
import tv.athena.live.api.wath.AudienceCDNStatus;
import tv.athena.live.api.wath.AudienceLineStreamInfoListener;
import tv.athena.live.api.wath.MicInfoListener;
import tv.athena.live.api.wath.RoomInfoV2Listener;
import tv.athena.live.api.wath.WatchComponentApi;
import tv.athena.live.api.wath.bean.LineStreamInfo;
import tv.athena.live.player.bean.e;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class c implements WatchComponentApi {
    private final String a;
    private WatchComponentApi.ATHRewriteListener b;
    private final WatchComponent c;

    public c(@NotNull WatchComponent r2) {
        Intrinsics.g(r2, "mComponent");
        this.c = r2;
        this.a = "WatchApiImpl";
        tv.athena.live.utils.a.f("WatchApiImpl", "init WatchApiImpl");
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    @Nullable
    public Integer enableAudioDataIndication(@NotNull ViewGroup r2, boolean r3) {
        Intrinsics.g(r2, "viewGroup");
        WatchViewModel r0 = this.c.f();
        if (r0 != null) goto L7;
        return null;
    L7:
        return Integer.valueOf(r0.t(r2, r3));
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    @Nullable
    public Integer enableAudioPlaySpectrum(@NotNull ViewGroup r2, boolean r3) {
        Intrinsics.g(r2, "viewGroup");
        WatchViewModel r0 = this.c.f();
        if (r0 != null) goto L7;
        return null;
    L7:
        return Integer.valueOf(r0.u(r2, r3));
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    @Nullable
    public Integer enableRenderPcmDataCallBack(@NotNull ViewGroup r2, boolean r3, int r4, int r5) {
        Intrinsics.g(r2, "viewGroup");
        WatchViewModel r0 = this.c.f();
        if (r0 != null) goto L7;
        return null;
    L7:
        return Integer.valueOf(r0.v(r2, r3, r4, r5));
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi, tv.athena.live.base.arch.b
    @NotNull
    public Class<? extends tv.athena.live.base.arch.b> getApiKey() {
        return WatchComponentApi.class;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    @Nullable
    public AudienceCDNStatus getAudienceCDNStatus() {
        WatchViewModel r0 = this.c.f();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.w();
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    @Nullable
    public List<LineStreamInfo> getCdnLineStreamInfo() {
        WatchViewModel r0 = this.c.f();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.x();
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    @Nullable
    public HashMap<Integer, LpfLiveroomtemplateV2.LiveInterconnectStreamInfo> getMicInfos() {
        WatchViewModel r0 = this.c.f();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.A();
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public boolean isHwDecodeEnabled() {
        WatchViewModel r0 = this.c.f();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.C();
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void setATHPlayerMode(@NotNull WatchComponentApi.ATHPlayerMode r2) {
        Intrinsics.g(r2, "mode");
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.G(r2);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void setATHRewriteListener(@NotNull WatchComponentApi.ATHRewriteListener r2) {
        Intrinsics.g(r2, "listener");
        this.b = r2;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    @Nullable
    public Integer setAudioPlaySpectrumInfo(@NotNull ViewGroup r2, int r3, int r4) {
        Intrinsics.g(r2, "viewGroup");
        WatchViewModel r0 = this.c.f();
        if (r0 != null) goto L7;
        return null;
    L7:
        return Integer.valueOf(r0.H(r2, r3, r4));
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    @Nullable
    public Integer setAudioVolumeIndication(@NotNull ViewGroup r8, int r9, int r10, int r11, int r12) {
        Intrinsics.g(r8, "viewGroup");
        WatchViewModel r1 = this.c.f();
        if (r1 != null) goto L7;
        return null;
    L7:
        return Integer.valueOf(r1.I(r8, r9, r10, r11, r12));
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void setBlitzMediaPlayer(@NotNull ViewGroup r10, @NotNull LineStreamInfo r11, boolean r12, @NotNull e r13, boolean r14, @Nullable tv.athena.live.player.a r15) {
        Intrinsics.g(r10, "viewGroup");
        Intrinsics.g(r11, "lineStreamInfo");
        Intrinsics.g(r13, "playerStatisticsInfo");
        WatchViewModel r1 = this.c.f();
        if (r1 == null) goto L6;
        r1.J(r10, r11, r12, r13, this.b, r14, r15);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void setBlitzSceneId(long r2) {
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.K(r2);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void setDashLiveMode(int r2) {
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.M(r2);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void setLineStreamInfoListener(@NotNull Function1<? super AudienceLineStreamInfoListener, Unit> r2) {
        Intrinsics.g(r2, "listener");
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.N(r2);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void setMicInfoListener(@NotNull Function1<? super MicInfoListener, Unit> r2) {
        Intrinsics.g(r2, "micInfoListener");
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.O(r2);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void setMultiVideoViewAmount(int r2) {
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.P(r2);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void setRoomInfoListener(@NotNull Function1<? super RoomInfoV2Listener, Unit> r2) {
        Intrinsics.g(r2, "listenerBuilder");
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.Q(r2);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void setThunderPlayerView(@NotNull ViewGroup r2, @NotNull LineStreamInfo r3) {
        Intrinsics.g(r2, "viewGroup");
        Intrinsics.g(r3, "lineStreamInfo");
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.R(r2, r3);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void setThunderPlayerView(@NotNull ViewGroup r2, @NotNull LineStreamInfo r3, @Nullable tv.athena.live.basesdk.thunderblotwrapper.a r4) {
        Intrinsics.g(r2, "viewGroup");
        Intrinsics.g(r3, "lineStreamInfo");
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.S(r2, r3, r4);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void startMultiRemotePreview(@NotNull String r2, @NotNull String r3, int r4) {
        Intrinsics.g(r2, "sid");
        Intrinsics.g(r3, "remoteUid");
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.T(r2, r3, r4);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void startPreload(@NotNull LineStreamInfo r3) {
        Intrinsics.g(r3, "lineStreamInfo");
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.U(r3, this.b);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void stopBlitzMediaPlayer(@NotNull ViewGroup r2, @NotNull WatchComponentApi.CdnStopType r3) {
        Intrinsics.g(r2, "viewGroup");
        Intrinsics.g(r3, "type");
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.V(r2, r3);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void stopMultiRemotePreview(@NotNull String r2, @NotNull String r3) {
        Intrinsics.g(r2, "sid");
        Intrinsics.g(r3, "remoteUid");
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.W(r2, r3);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void stopPreload() {
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.X();
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void stopThunderPlayerView(@NotNull ViewGroup r2, @NotNull LineStreamInfo r3, @NotNull tv.athena.live.basesdk.thunderblotwrapper.a r4) {
        Intrinsics.g(r2, "viewGroup");
        Intrinsics.g(r3, "lineStreamInfo");
        Intrinsics.g(r4, "listener");
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.Y(r2, r3, r4);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void switchDefinition(int r2) {
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.Z(r2);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void updateATHCdnPlayerConfig(@NotNull WatchComponentApi.ATHCdnPlayerConfig r2) {
        Intrinsics.g(r2, "config");
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.a0(r2);
        return;
    }

    @Override // tv.athena.live.api.wath.WatchComponentApi
    public void updateMultiVideoViewLayoutParam(@NotNull ArrayList<VideoPositionWrapper> r2, @Nullable VideoPositionWrapper r3, @Nullable Bitmap r4, @Nullable ViewGroup r5) {
        Intrinsics.g(r2, "videoPositionWrappers");
        WatchViewModel r0 = this.c.f();
        if (r0 == null) goto L6;
        r0.b0(r2, r3, r4, r5);
        return;
    }
}
