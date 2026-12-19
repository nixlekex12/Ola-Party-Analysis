package tv.athena.live.api.wath.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;
import tv.athena.live.api.wath.MediaProtocol;
import tv.athena.live.api.wath.MediaType;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class LineStreamInfo {

    @Nullable
    private final String configResolution;
    private final boolean isSupportQuic;

    @NotNull
    private final List<Long> joinUids;

    @NotNull
    private final MediaProtocol mediaProtocol;

    @NotNull
    private final MediaType mediaType;

    @Nullable
    private final String playingUrl;
    private final int serviceProvider;

    @NotNull
    private final String streamDefinition;

    @Nullable
    private final String streamRoomId;

    @NotNull
    private final List<String> streamUrls;
    private final int videoBitrate;
    private final int videoCodec;
    private final int videoFrameRate;
    private final int videoHeight;
    private final int videoWidth;

    public LineStreamInfo(int r8, @Nullable String r9, @NotNull List<Long> r10, @NotNull MediaType r11, @NotNull MediaProtocol r12, @NotNull List<String> r13, @NotNull String r14, int r15, int r16, int r17, int r18, @Nullable String r19, boolean r20, @Nullable String r21, int r22) {
        Intrinsics.g(r10, "joinUids");
        Intrinsics.g(r11, "mediaType");
        Intrinsics.g(r12, "mediaProtocol");
        Intrinsics.g(r13, "streamUrls");
        Intrinsics.g(r14, "streamDefinition");
        this.serviceProvider = r8;
        this.streamRoomId = r9;
        this.joinUids = r10;
        this.mediaType = r11;
        this.mediaProtocol = r12;
        this.streamUrls = r13;
        this.streamDefinition = r14;
        this.videoWidth = r15;
        this.videoHeight = r16;
        this.videoBitrate = r17;
        this.videoFrameRate = r18;
        this.playingUrl = r19;
        this.isSupportQuic = r20;
        this.configResolution = r21;
        this.videoCodec = r22;
    }

    public /* synthetic */ LineStreamInfo(int r20, String r21, List r22, MediaType r23, MediaProtocol r24, List r25, String r26, int r27, int r28, int r29, int r30, String r31, boolean r32, String r33, int r34, int r35, DefaultConstructorMarker r36) {
        if ((r35 & 2048) == 0) goto L5;
        String r15 = "";
    L7:
        if ((r35 & 4096) == 0) goto L9;
        boolean r16 = false;
    L11:
        if ((r35 & Segment.SIZE) == 0) goto L13;
        String r17 = "";
    L15:
        if ((r35 & 16384) == 0) goto L17;
        int r18 = 0;
    L18:
        this(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r15, r16, r17, r18);
        return;
    L17:
        r18 = r34;
        goto L18
    L13:
        r17 = r33;
        goto L15
    L9:
        r16 = r32;
        goto L11
    L5:
        r15 = r31;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LineStreamInfo copy$default(LineStreamInfo r16, int r17, String r18, List r19, MediaType r20, MediaProtocol r21, List r22, String r23, int r24, int r25, int r26, int r27, String r28, boolean r29, String r30, int r31, int r32, Object r33) {
        if ((r32 & 1) == 0) goto L5;
        int r2 = r16.serviceProvider;
    L7:
        if ((r32 & 2) == 0) goto L9;
        String r3 = r16.streamRoomId;
    L11:
        if ((r32 & 4) == 0) goto L13;
        List r4 = r16.joinUids;
    L15:
        if ((r32 & 8) == 0) goto L17;
        MediaType r5 = r16.mediaType;
    L19:
        if ((r32 & 16) == 0) goto L21;
        MediaProtocol r6 = r16.mediaProtocol;
    L23:
        if ((r32 & 32) == 0) goto L25;
        List r7 = r16.streamUrls;
    L27:
        if ((r32 & 64) == 0) goto L29;
        String r8 = r16.streamDefinition;
    L31:
        if ((r32 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r9 = r16.videoWidth;
    L35:
        if ((r32 & 256) == 0) goto L37;
        int r10 = r16.videoHeight;
    L39:
        if ((r32 & 512) == 0) goto L41;
        int r11 = r16.videoBitrate;
    L43:
        if ((r32 & Segment.SHARE_MINIMUM) == 0) goto L45;
        int r12 = r16.videoFrameRate;
    L47:
        if ((r32 & 2048) == 0) goto L49;
        String r13 = r16.playingUrl;
    L51:
        if ((r32 & 4096) == 0) goto L53;
        boolean r14 = r16.isSupportQuic;
    L55:
        if ((r32 & Segment.SIZE) == 0) goto L57;
        String r15 = r16.configResolution;
    L59:
        if ((r32 & 16384) == 0) goto L61;
        int r1 = r16.videoCodec;
    L63:
        return r16.copy(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r1);
    L61:
        r1 = r31;
        goto L63
    L57:
        r15 = r30;
        goto L59
    L53:
        r14 = r29;
        goto L55
    L49:
        r13 = r28;
        goto L51
    L45:
        r12 = r27;
        goto L47
    L41:
        r11 = r26;
        goto L43
    L37:
        r10 = r25;
        goto L39
    L33:
        r9 = r24;
        goto L35
    L29:
        r8 = r23;
        goto L31
    L25:
        r7 = r22;
        goto L27
    L21:
        r6 = r21;
        goto L23
    L17:
        r5 = r20;
        goto L19
    L13:
        r4 = r19;
        goto L15
    L9:
        r3 = r18;
        goto L11
    L5:
        r2 = r17;
        goto L7
    }

    public final int component1() {
        return this.serviceProvider;
    }

    public final int component10() {
        return this.videoBitrate;
    }

    public final int component11() {
        return this.videoFrameRate;
    }

    @Nullable
    public final String component12() {
        return this.playingUrl;
    }

    public final boolean component13() {
        return this.isSupportQuic;
    }

    @Nullable
    public final String component14() {
        return this.configResolution;
    }

    public final int component15() {
        return this.videoCodec;
    }

    @Nullable
    public final String component2() {
        return this.streamRoomId;
    }

    @NotNull
    public final List<Long> component3() {
        return this.joinUids;
    }

    @NotNull
    public final MediaType component4() {
        return this.mediaType;
    }

    @NotNull
    public final MediaProtocol component5() {
        return this.mediaProtocol;
    }

    @NotNull
    public final List<String> component6() {
        return this.streamUrls;
    }

    @NotNull
    public final String component7() {
        return this.streamDefinition;
    }

    public final int component8() {
        return this.videoWidth;
    }

    public final int component9() {
        return this.videoHeight;
    }

    @NotNull
    public final LineStreamInfo copy(int r18, @Nullable String r19, @NotNull List<Long> r20, @NotNull MediaType r21, @NotNull MediaProtocol r22, @NotNull List<String> r23, @NotNull String r24, int r25, int r26, int r27, int r28, @Nullable String r29, boolean r30, @Nullable String r31, int r32) {
        Intrinsics.g(r20, "joinUids");
        Intrinsics.g(r21, "mediaType");
        Intrinsics.g(r22, "mediaProtocol");
        Intrinsics.g(r23, "streamUrls");
        Intrinsics.g(r24, "streamDefinition");
        return new LineStreamInfo(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32);
    }

    public boolean equals(@Nullable Object r3) {
        MediaProtocol r0 = this.mediaProtocol;
        if (r3 == null) goto L16;
        LineStreamInfo r4 = (LineStreamInfo) r3;
        if (r0 == r4.mediaProtocol) goto L7;
    L13:
        return false;
    L7:
        if (this.serviceProvider != r4.serviceProvider) goto L13;
        if (Intrinsics.c(this.streamDefinition, r4.streamDefinition) == false) goto L13;
        if (this.videoCodec != r4.videoCodec) goto L13;
        return true;
    L16:
        throw new TypeCastException("null cannot be cast to non-null type tv.athena.live.api.wath.bean.LineStreamInfo");
    }

    @Nullable
    public final String getConfigResolution() {
        return this.configResolution;
    }

    @NotNull
    public final List<Long> getJoinUids() {
        return this.joinUids;
    }

    @NotNull
    public final MediaProtocol getMediaProtocol() {
        return this.mediaProtocol;
    }

    @NotNull
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    @Nullable
    public final String getPlayingUrl() {
        return this.playingUrl;
    }

    public final int getServiceProvider() {
        return this.serviceProvider;
    }

    @NotNull
    public final String getStreamDefinition() {
        return this.streamDefinition;
    }

    @Nullable
    public final String getStreamRoomId() {
        return this.streamRoomId;
    }

    @NotNull
    public final List<String> getStreamUrls() {
        return this.streamUrls;
    }

    public final int getVideoBitrate() {
        return this.videoBitrate;
    }

    public final int getVideoCodec() {
        return this.videoCodec;
    }

    public final int getVideoFrameRate() {
        return this.videoFrameRate;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public int hashCode() {
        return (Integer.valueOf(this.mediaProtocol.getId()).hashCode() + Integer.valueOf(this.serviceProvider).hashCode()) + this.streamDefinition.hashCode();
    }

    public final boolean isSupportQuic() {
        return this.isSupportQuic;
    }

    @NotNull
    public String toString() {
        return "LineStreamInfo(serviceProvider=" + this.serviceProvider + ", streamRoomId=" + this.streamRoomId + ", joinUids=" + this.joinUids + ", mediaType=" + this.mediaType + ", mediaProtocol=" + this.mediaProtocol + ", streamUrls=" + this.streamUrls + ", streamDefinition=" + this.streamDefinition + ", videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", videoBitrate=" + this.videoBitrate + ", videoFrameRate=" + this.videoFrameRate + ", playingUrl=" + this.playingUrl + ", isSupportQuic=" + this.isSupportQuic + ", configResolution=" + this.configResolution + ", videoCodec=" + this.videoCodec + ")";
    }
}
