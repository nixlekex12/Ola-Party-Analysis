package tv.athena.live.api.wath;

import android.view.ViewGroup;
import com.thunder.livesdk.video.ThunderPlayerView;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class StreamInfo {

    @Nullable
    private List<String> allTranscodeModes;

    @Nullable
    private LpfLiveroomtemplateV2.AudienceStreamInfo audienceStreamInfo;

    @NotNull
    private String curStreamRoomId;

    @NotNull
    private String curStreamUid;

    @NotNull
    private String curTranscodeMode;

    @NotNull
    private String defaultStreamRoomId;

    @NotNull
    private String defaultStreamUid;

    @Nullable
    private LpfLiveroomtemplateV2.LiveInterconnectStreamInfo linkInfo;

    @Nullable
    private ThunderPlayerView mThunderPlayerView;

    @Nullable
    private Integer position;
    private long sid;

    @Nullable
    private ViewGroup videoContainer;

    public StreamInfo(long r2, @NotNull String r4, @NotNull String r5, @Nullable Integer r6, @Nullable ViewGroup r7, @NotNull String r8, @Nullable List<String> r9, @NotNull String r10, @NotNull String r11, @Nullable LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r12, @Nullable LpfLiveroomtemplateV2.AudienceStreamInfo r13) {
        Intrinsics.g(r4, "defaultStreamRoomId");
        Intrinsics.g(r5, "defaultStreamUid");
        Intrinsics.g(r8, "curTranscodeMode");
        Intrinsics.g(r10, "curStreamRoomId");
        Intrinsics.g(r11, "curStreamUid");
        this.sid = r2;
        this.defaultStreamRoomId = r4;
        this.defaultStreamUid = r5;
        this.position = r6;
        this.videoContainer = r7;
        this.curTranscodeMode = r8;
        this.allTranscodeModes = r9;
        this.curStreamRoomId = r10;
        this.curStreamUid = r11;
        this.linkInfo = r12;
        this.audienceStreamInfo = r13;
    }

    public /* synthetic */ StreamInfo(long r17, String r19, String r20, Integer r21, ViewGroup r22, String r23, List r24, String r25, String r26, LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r27, LpfLiveroomtemplateV2.AudienceStreamInfo r28, int r29, DefaultConstructorMarker r30) {
        if ((r29 & 16) == 0) goto L5;
        ViewGroup r9 = null;
    L7:
        if ((r29 & 64) == 0) goto L9;
        List r11 = null;
    L11:
        if ((r29 & TJ.FLAG_FORCESSE3) == 0) goto L13;
        String r12 = r19;
    L15:
        if ((r29 & 256) == 0) goto L17;
        String r13 = r20;
    L19:
        if ((r29 & 512) == 0) goto L21;
        LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r14 = null;
    L23:
        if ((r29 & Segment.SHARE_MINIMUM) == 0) goto L25;
        LpfLiveroomtemplateV2.AudienceStreamInfo r15 = null;
    L26:
        this(r17, r19, r20, r21, r9, r23, r11, r12, r13, r14, r15);
        return;
    L25:
        r15 = r28;
        goto L26
    L21:
        r14 = r27;
        goto L23
    L17:
        r13 = r26;
        goto L19
    L13:
        r12 = r25;
        goto L15
    L9:
        r11 = r24;
        goto L11
    L5:
        r9 = r22;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StreamInfo copy$default(StreamInfo r13, long r14, String r16, String r17, Integer r18, ViewGroup r19, String r20, List r21, String r22, String r23, LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r24, LpfLiveroomtemplateV2.AudienceStreamInfo r25, int r26, Object r27) {
        if ((r26 & 1) == 0) goto L5;
        long r2 = r13.sid;
    L7:
        if ((r26 & 2) == 0) goto L9;
        String r4 = r13.defaultStreamRoomId;
    L11:
        if ((r26 & 4) == 0) goto L13;
        String r5 = r13.defaultStreamUid;
    L15:
        if ((r26 & 8) == 0) goto L17;
        Integer r6 = r13.position;
    L19:
        if ((r26 & 16) == 0) goto L21;
        ViewGroup r7 = r13.videoContainer;
    L23:
        if ((r26 & 32) == 0) goto L25;
        String r8 = r13.curTranscodeMode;
    L27:
        if ((r26 & 64) == 0) goto L29;
        List r9 = r13.allTranscodeModes;
    L31:
        if ((r26 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r10 = r13.curStreamRoomId;
    L35:
        if ((r26 & 256) == 0) goto L37;
        String r11 = r13.curStreamUid;
    L39:
        if ((r26 & 512) == 0) goto L41;
        LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r12 = r13.linkInfo;
    L43:
        if ((r26 & Segment.SHARE_MINIMUM) == 0) goto L45;
        LpfLiveroomtemplateV2.AudienceStreamInfo r1 = r13.audienceStreamInfo;
    L47:
        return r13.copy(r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r1);
    L45:
        r1 = r25;
        goto L47
    L41:
        r12 = r24;
        goto L43
    L37:
        r11 = r23;
        goto L39
    L33:
        r10 = r22;
        goto L35
    L29:
        r9 = r21;
        goto L31
    L25:
        r8 = r20;
        goto L27
    L21:
        r7 = r19;
        goto L23
    L17:
        r6 = r18;
        goto L19
    L13:
        r5 = r17;
        goto L15
    L9:
        r4 = r16;
        goto L11
    L5:
        r2 = r14;
        goto L7
    }

    public final long component1() {
        return this.sid;
    }

    @Nullable
    public final LpfLiveroomtemplateV2.LiveInterconnectStreamInfo component10() {
        return this.linkInfo;
    }

    @Nullable
    public final LpfLiveroomtemplateV2.AudienceStreamInfo component11() {
        return this.audienceStreamInfo;
    }

    @NotNull
    public final String component2() {
        return this.defaultStreamRoomId;
    }

    @NotNull
    public final String component3() {
        return this.defaultStreamUid;
    }

    @Nullable
    public final Integer component4() {
        return this.position;
    }

    @Nullable
    public final ViewGroup component5() {
        return this.videoContainer;
    }

    @NotNull
    public final String component6() {
        return this.curTranscodeMode;
    }

    @Nullable
    public final List<String> component7() {
        return this.allTranscodeModes;
    }

    @NotNull
    public final String component8() {
        return this.curStreamRoomId;
    }

    @NotNull
    public final String component9() {
        return this.curStreamUid;
    }

    @NotNull
    public final StreamInfo copy(long r15, @NotNull String r17, @NotNull String r18, @Nullable Integer r19, @Nullable ViewGroup r20, @NotNull String r21, @Nullable List<String> r22, @NotNull String r23, @NotNull String r24, @Nullable LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r25, @Nullable LpfLiveroomtemplateV2.AudienceStreamInfo r26) {
        Intrinsics.g(r17, "defaultStreamRoomId");
        Intrinsics.g(r18, "defaultStreamUid");
        Intrinsics.g(r21, "curTranscodeMode");
        Intrinsics.g(r23, "curStreamRoomId");
        Intrinsics.g(r24, "curStreamUid");
        return new StreamInfo(r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26);
    }

    public boolean equals(@Nullable Object r4) {
        String r0 = this.defaultStreamRoomId;
        if (r4 == null) goto L13;
        StreamInfo r1 = (StreamInfo) r4;
        if (Intrinsics.c(r0, r1.defaultStreamRoomId) == false) goto L11;
        if (Intrinsics.c(this.defaultStreamUid, r1.defaultStreamUid) == false) goto L11;
        return true;
    L11:
        return super.equals(r4);
    L13:
        throw new TypeCastException("null cannot be cast to non-null type tv.athena.live.api.wath.StreamInfo");
    }

    @Nullable
    public final List<String> getAllTranscodeModes() {
        return this.allTranscodeModes;
    }

    @Nullable
    public final LpfLiveroomtemplateV2.AudienceStreamInfo getAudienceStreamInfo() {
        return this.audienceStreamInfo;
    }

    @NotNull
    public final String getCurStreamRoomId() {
        return this.curStreamRoomId;
    }

    @NotNull
    public final String getCurStreamUid() {
        return this.curStreamUid;
    }

    @NotNull
    public final String getCurTranscodeMode() {
        return this.curTranscodeMode;
    }

    @NotNull
    public final String getDefaultStreamRoomId() {
        return this.defaultStreamRoomId;
    }

    @NotNull
    public final String getDefaultStreamUid() {
        return this.defaultStreamUid;
    }

    @Nullable
    public final LpfLiveroomtemplateV2.LiveInterconnectStreamInfo getLinkInfo() {
        return this.linkInfo;
    }

    @Nullable
    public final ThunderPlayerView getMThunderPlayerView() {
        return this.mThunderPlayerView;
    }

    @Nullable
    public final Integer getPosition() {
        return this.position;
    }

    public final long getSid() {
        return this.sid;
    }

    @Nullable
    public final ViewGroup getVideoContainer() {
        return this.videoContainer;
    }

    public int hashCode() {
        return (this.defaultStreamUid + this.defaultStreamRoomId).hashCode();
    }

    public final void setAllTranscodeModes(@Nullable List<String> r1) {
        this.allTranscodeModes = r1;
    }

    public final void setAudienceStreamInfo(@Nullable LpfLiveroomtemplateV2.AudienceStreamInfo r1) {
        this.audienceStreamInfo = r1;
    }

    public final void setCurStreamRoomId(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.curStreamRoomId = r2;
    }

    public final void setCurStreamUid(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.curStreamUid = r2;
    }

    public final void setCurTranscodeMode(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.curTranscodeMode = r2;
    }

    public final void setDefaultStreamRoomId(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.defaultStreamRoomId = r2;
    }

    public final void setDefaultStreamUid(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.defaultStreamUid = r2;
    }

    public final void setLinkInfo(@Nullable LpfLiveroomtemplateV2.LiveInterconnectStreamInfo r1) {
        this.linkInfo = r1;
    }

    public final void setMThunderPlayerView(@Nullable ThunderPlayerView r1) {
        this.mThunderPlayerView = r1;
    }

    public final void setPosition(@Nullable Integer r1) {
        this.position = r1;
    }

    public final void setSid(long r1) {
        this.sid = r1;
    }

    public final void setVideoContainer(@Nullable ViewGroup r1) {
        this.videoContainer = r1;
    }

    @NotNull
    public String toString() {
        return "StreamInfo(sid=" + this.sid + ", defaultStreamRoomId=" + this.defaultStreamRoomId + ", defaultStreamUid=" + this.defaultStreamUid + ", position=" + this.position + ", videoContainer=" + this.videoContainer + ", curTranscodeMode=" + this.curTranscodeMode + ", allTranscodeModes=" + this.allTranscodeModes + ", curStreamRoomId=" + this.curStreamRoomId + ", curStreamUid=" + this.curStreamUid + ", linkInfo=" + this.linkInfo + ", audienceStreamInfo=" + this.audienceStreamInfo + ")";
    }
}
