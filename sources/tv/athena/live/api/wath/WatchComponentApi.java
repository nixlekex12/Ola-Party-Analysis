package tv.athena.live.api.wath;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.videoarea.VideoPositionWrapper;
import tv.athena.live.api.wath.bean.LineStreamInfo;
import tv.athena.live.base.arch.b;
import tv.athena.live.player.a;
import tv.athena.live.player.bean.e;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface WatchComponentApi extends b {

    @Metadata
    public static final class ATHCdnPlayerConfig {
        private int avSyncStrategy;
        private boolean avalignEnable;
        private final boolean directRenderToSurface;
        private boolean forceUse601ColorStandard;
        private int samplerFilter;
        private int volume;

        public ATHCdnPlayerConfig(int r1, boolean r2, boolean r3, int r4, int r5, boolean r6) {
            this.volume = r1;
            this.forceUse601ColorStandard = r2;
            this.directRenderToSurface = r3;
            this.samplerFilter = r4;
            this.avSyncStrategy = r5;
            this.avalignEnable = r6;
        }

        public /* synthetic */ ATHCdnPlayerConfig(int r8, boolean r9, boolean r10, int r11, int r12, boolean r13, int r14, DefaultConstructorMarker r15) {
            if ((r14 & 1) == 0) goto L5;
            int r1 = 1000;
        L7:
            if ((r14 & 2) == 0) goto L9;
            boolean r2 = false;
        L11:
            if ((r14 & 4) == 0) goto L13;
            boolean r3 = false;
        L15:
            if ((r14 & 16) == 0) goto L17;
            int r5 = 1;
        L19:
            if ((r14 & 32) == 0) goto L21;
            boolean r6 = false;
        L22:
            this(r1, r2, r3, r11, r5, r6);
            return;
        L21:
            r6 = r13;
            goto L22
        L17:
            r5 = r12;
            goto L19
        L13:
            r3 = r10;
            goto L15
        L9:
            r2 = r9;
            goto L11
        L5:
            r1 = r8;
            goto L7
        }

        public static /* synthetic */ ATHCdnPlayerConfig copy$default(ATHCdnPlayerConfig r4, int r5, boolean r6, boolean r7, int r8, int r9, boolean r10, int r11, Object r12) {
            if ((r11 & 1) == 0) goto L6;
            r5 = r4.volume;
        L6:
            if ((r11 & 2) == 0) goto L8;
            r6 = r4.forceUse601ColorStandard;
        L8:
            boolean r13 = r6;
            if ((r11 & 4) == 0) goto L11;
            r7 = r4.directRenderToSurface;
        L11:
            boolean r0 = r7;
            if ((r11 & 8) == 0) goto L14;
            r8 = r4.samplerFilter;
        L14:
            int r1 = r8;
            if ((r11 & 16) == 0) goto L17;
            r9 = r4.avSyncStrategy;
        L17:
            int r2 = r9;
            if ((r11 & 32) == 0) goto L20;
            r10 = r4.avalignEnable;
        L20:
            int r14 = r5;
            return r4.copy(r14, r13, r0, r1, r2, r10);
        }

        public final int component1() {
            return this.volume;
        }

        public final boolean component2() {
            return this.forceUse601ColorStandard;
        }

        public final boolean component3() {
            return this.directRenderToSurface;
        }

        public final int component4() {
            return this.samplerFilter;
        }

        public final int component5() {
            return this.avSyncStrategy;
        }

        public final boolean component6() {
            return this.avalignEnable;
        }

        @NotNull
        public final ATHCdnPlayerConfig copy(int r9, boolean r10, boolean r11, int r12, int r13, boolean r14) {
            return new ATHCdnPlayerConfig(r9, r10, r11, r12, r13, r14);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L5;
        L38:
            return true;
        L5:
            if ((r5 instanceof ATHCdnPlayerConfig) == false) goto L37;
            ATHCdnPlayerConfig r6 = (ATHCdnPlayerConfig) r5;
            if (this.volume != r6.volume) goto L9;
            boolean r1 = true;
        L10:
            if (r1 == false) goto L37;
            if (this.forceUse601ColorStandard != r6.forceUse601ColorStandard) goto L14;
            boolean r2 = true;
        L15:
            if (r2 == false) goto L37;
            if (this.directRenderToSurface != r6.directRenderToSurface) goto L19;
            boolean r3 = true;
        L20:
            if (r3 == false) goto L37;
            if (this.samplerFilter != r6.samplerFilter) goto L24;
            boolean r4 = true;
        L25:
            if (r4 == false) goto L37;
            if (this.avSyncStrategy != r6.avSyncStrategy) goto L29;
            boolean r7 = true;
        L30:
            if (r7 == false) goto L37;
            if (this.avalignEnable != r6.avalignEnable) goto L34;
            boolean r8 = true;
        L35:
            if (r8 == false) goto L37;
        L34:
            r8 = false;
            goto L35
        L29:
            r7 = false;
            goto L30
        L24:
            r4 = false;
            goto L25
        L19:
            r3 = false;
            goto L20
        L14:
            r2 = false;
            goto L15
        L9:
            r1 = false;
        L37:
            return false;
        }

        public final int getAvSyncStrategy() {
            return this.avSyncStrategy;
        }

        public final boolean getAvalignEnable() {
            return this.avalignEnable;
        }

        public final boolean getDirectRenderToSurface() {
            return this.directRenderToSurface;
        }

        public final boolean getForceUse601ColorStandard() {
            return this.forceUse601ColorStandard;
        }

        public final int getSamplerFilter() {
            return this.samplerFilter;
        }

        public final int getVolume() {
            return this.volume;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        public int hashCode() {
            int r0 = this.volume * 31;
            boolean r1 = this.forceUse601ColorStandard;
            ?? r2 = 1;
            ?? r3 = r1;
            if (r1 == false) goto L5;
            r3 = 1;
        L5:
            int r4 = (r0 + r3) * 31;
            boolean r5 = this.directRenderToSurface;
            ?? r6 = r5;
            if (r5 == false) goto L8;
            r6 = 1;
        L8:
            int r7 = (((((r4 + r6) * 31) + this.samplerFilter) * 31) + this.avSyncStrategy) * 31;
            boolean r8 = this.avalignEnable;
            if (r8 == true) goto L13;
            r2 = r8;
        L13:
            return r7 + r2;
        }

        public final void setAvSyncStrategy(int r1) {
            this.avSyncStrategy = r1;
        }

        public final void setAvalignEnable(boolean r1) {
            this.avalignEnable = r1;
        }

        public final void setForceUse601ColorStandard(boolean r1) {
            this.forceUse601ColorStandard = r1;
        }

        public final void setSamplerFilter(int r1) {
            this.samplerFilter = r1;
        }

        public final void setVolume(int r1) {
            this.volume = r1;
        }

        @NotNull
        public String toString() {
            return "ATHCdnPlayerConfig(volume=" + this.volume + ", forceUse601ColorStandard=" + this.forceUse601ColorStandard + ", directRenderToSurface=" + this.directRenderToSurface + ", samplerFilter=" + this.samplerFilter + ", avSyncStrategy=" + this.avSyncStrategy + ", avalignEnable=" + this.avalignEnable + ")";
        }
    }

    @Metadata
    public static final enum ATHPlayerMode extends Enum<ATHPlayerMode> {
        private static final /* synthetic */ ATHPlayerMode[] $VALUES = null;
        public static final ATHPlayerMode MULTIINSTANCE = null;
        public static final ATHPlayerMode SINGLETON = null;

        static {
            ATHPlayerMode r1 = new ATHPlayerMode("SINGLETON", 0);
            SINGLETON = r1;
            ATHPlayerMode r2 = new ATHPlayerMode("MULTIINSTANCE", 1);
            MULTIINSTANCE = r2;
            $VALUES = new ATHPlayerMode[]{r1, r2};
        }

        private ATHPlayerMode(String r1, int r2) {
            super(r1, r2);
        }

        public static ATHPlayerMode valueOf(String r1) {
            return (ATHPlayerMode) Enum.valueOf(ATHPlayerMode.class, r1);
        }

        public static ATHPlayerMode[] values() {
            return (ATHPlayerMode[]) $VALUES.clone();
        }
    }

    @Metadata
    public interface ATHRewriteListener {
        @NotNull
        ATHRewriteResult onRewriteQuicOrUrl(boolean r1, boolean r2, boolean r3, @NotNull String r4);
    }

    @Metadata
    public static final class ATHRewriteResult {
        private final boolean isQuic;

        @NotNull
        private final String url;

        public ATHRewriteResult(boolean r2, @NotNull String r3) {
            Intrinsics.g(r3, RemoteMessageConst.Notification.URL);
            this.isQuic = r2;
            this.url = r3;
        }

        public static /* synthetic */ ATHRewriteResult copy$default(ATHRewriteResult r0, boolean r1, String r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.isQuic;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.url;
        L9:
            return r0.copy(r1, r2);
        }

        public final boolean component1() {
            return this.isQuic;
        }

        @NotNull
        public final String component2() {
            return this.url;
        }

        @NotNull
        public final ATHRewriteResult copy(boolean r2, @NotNull String r3) {
            Intrinsics.g(r3, RemoteMessageConst.Notification.URL);
            return new ATHRewriteResult(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L5;
        L15:
            return true;
        L5:
            if ((r5 instanceof ATHRewriteResult) == false) goto L14;
            ATHRewriteResult r6 = (ATHRewriteResult) r5;
            if (this.isQuic != r6.isQuic) goto L9;
            boolean r1 = true;
        L10:
            if (r1 == false) goto L14;
            if (Intrinsics.c(this.url, r6.url) == false) goto L14;
        L9:
            r1 = false;
        L14:
            return false;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean r0 = this.isQuic;
            ?? r1 = r0;
            if (r0 == false) goto L5;
            r1 = 1;
        L5:
            int r2 = r1 * 31;
            String r3 = this.url;
            if (r3 == null) goto L8;
            int r4 = r3.hashCode();
        L10:
            return r2 + r4;
        L8:
            r4 = 0;
            goto L10
        }

        public final boolean isQuic() {
            return this.isQuic;
        }

        @NotNull
        public String toString() {
            return "ATHRewriteResult(isQuic=" + this.isQuic + ", url=" + this.url + ")";
        }
    }

    @Metadata
    public static final enum CdnStopType extends Enum<CdnStopType> {
        private static final /* synthetic */ CdnStopType[] $VALUES = null;
        public static final CdnStopType CANNEL = null;
        public static final CdnStopType NORMAL = null;

        static {
            CdnStopType r1 = new CdnStopType("NORMAL", 0);
            NORMAL = r1;
            CdnStopType r2 = new CdnStopType("CANNEL", 1);
            CANNEL = r2;
            $VALUES = new CdnStopType[]{r1, r2};
        }

        private CdnStopType(String r1, int r2) {
            super(r1, r2);
        }

        public static CdnStopType valueOf(String r1) {
            return (CdnStopType) Enum.valueOf(CdnStopType.class, r1);
        }

        public static CdnStopType[] values() {
            return (CdnStopType[]) $VALUES.clone();
        }
    }

    @Metadata
    public static final class DefaultImpls {
        public static /* synthetic */ void setBlitzMediaPlayer$default(WatchComponentApi r9, ViewGroup r10, LineStreamInfo r11, boolean r12, e r13, boolean r14, a r15, int r16, Object r17) {
            if (r17 != null) goto L18;
            if ((r16 & 4) == 0) goto L6;
            boolean r5 = false;
        L8:
            if ((r16 & 16) == 0) goto L10;
            boolean r7 = false;
        L12:
            if ((r16 & 32) == 0) goto L14;
            a r8 = null;
        L15:
            r9.setBlitzMediaPlayer(r10, r11, r5, r13, r7, r8);
            return;
        L14:
            r8 = r15;
            goto L15
        L10:
            r7 = r14;
            goto L12
        L6:
            r5 = r12;
            goto L8
        L18:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setBlitzMediaPlayer");
        }

        public static /* synthetic */ void startMultiRemotePreview$default(WatchComponentApi r0, String r1, String r2, int r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 4) == 0) goto L6;
            r3 = 2;
        L6:
            r0.startMultiRemotePreview(r1, r2, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startMultiRemotePreview");
        }

        public static /* synthetic */ void stopBlitzMediaPlayer$default(WatchComponentApi r0, ViewGroup r1, CdnStopType r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = CdnStopType.NORMAL;
        L6:
            r0.stopBlitzMediaPlayer(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopBlitzMediaPlayer");
        }
    }

    @Nullable
    Integer enableAudioDataIndication(@NotNull ViewGroup r1, boolean r2);

    @Nullable
    Integer enableAudioPlaySpectrum(@NotNull ViewGroup r1, boolean r2);

    @Nullable
    Integer enableRenderPcmDataCallBack(@NotNull ViewGroup r1, boolean r2, int r3, int r4);

    @Override // tv.athena.live.base.arch.b
    /* synthetic */ Class<? extends b> getApiKey();

    @Nullable
    AudienceCDNStatus getAudienceCDNStatus();

    @Nullable
    List<LineStreamInfo> getCdnLineStreamInfo();

    @Nullable
    HashMap<Integer, LpfLiveroomtemplateV2.LiveInterconnectStreamInfo> getMicInfos();

    boolean isHwDecodeEnabled();

    void setATHPlayerMode(@NotNull ATHPlayerMode r1);

    void setATHRewriteListener(@NotNull ATHRewriteListener r1);

    @Nullable
    Integer setAudioPlaySpectrumInfo(@NotNull ViewGroup r1, int r2, int r3);

    @Nullable
    Integer setAudioVolumeIndication(@NotNull ViewGroup r1, int r2, int r3, int r4, int r5);

    void setBlitzMediaPlayer(@NotNull ViewGroup r1, @NotNull LineStreamInfo r2, boolean r3, @NotNull e r4, boolean r5, @Nullable a r6);

    void setBlitzSceneId(long r1);

    void setDashLiveMode(int r1);

    void setLineStreamInfoListener(@NotNull Function1<? super AudienceLineStreamInfoListener, Unit> r1);

    void setMicInfoListener(@NotNull Function1<? super MicInfoListener, Unit> r1);

    void setMultiVideoViewAmount(int r1);

    void setRoomInfoListener(@NotNull Function1<? super RoomInfoV2Listener, Unit> r1);

    void setThunderPlayerView(@NotNull ViewGroup r1, @NotNull LineStreamInfo r2);

    void setThunderPlayerView(@NotNull ViewGroup r1, @NotNull LineStreamInfo r2, @Nullable tv.athena.live.basesdk.thunderblotwrapper.a r3);

    void startMultiRemotePreview(@NotNull String r1, @NotNull String r2, int r3);

    void startPreload(@NotNull LineStreamInfo r1);

    void stopBlitzMediaPlayer(@NotNull ViewGroup r1, @NotNull CdnStopType r2);

    void stopMultiRemotePreview(@NotNull String r1, @NotNull String r2);

    void stopPreload();

    void stopThunderPlayerView(@NotNull ViewGroup r1, @NotNull LineStreamInfo r2, @NotNull tv.athena.live.basesdk.thunderblotwrapper.a r3);

    void switchDefinition(int r1);

    void updateATHCdnPlayerConfig(@NotNull ATHCdnPlayerConfig r1);

    void updateMultiVideoViewLayoutParam(@NotNull ArrayList<VideoPositionWrapper> r1, @Nullable VideoPositionWrapper r2, @Nullable Bitmap r3, @Nullable ViewGroup r4);
}
