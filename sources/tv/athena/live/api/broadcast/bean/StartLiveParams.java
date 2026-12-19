package tv.athena.live.api.broadcast.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;
import tv.athena.live.api.IDataCallback;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class StartLiveParams {
    private final int audioSourceType;

    @Nullable
    private final IDataCallback<Integer> callback;

    @NotNull
    private final String coverUrl;

    @Nullable
    private final String extend;
    private final int interconnectPosition;
    private final boolean isOnlyPublishAudio;
    private final int liveBzType;

    @Nullable
    private final String targetSid;

    @NotNull
    private final String title;

    public StartLiveParams(@NotNull String r2, @NotNull String r3, @Nullable String r4, int r5, @Nullable String r6, int r7, int r8, boolean r9, @Nullable IDataCallback<Integer> r10) {
        Intrinsics.g(r2, "title");
        Intrinsics.g(r3, "coverUrl");
        this.title = r2;
        this.coverUrl = r3;
        this.extend = r4;
        this.liveBzType = r5;
        this.targetSid = r6;
        this.interconnectPosition = r7;
        this.audioSourceType = r8;
        this.isOnlyPublishAudio = r9;
        this.callback = r10;
    }

    public /* synthetic */ StartLiveParams(String r14, String r15, String r16, int r17, String r18, int r19, int r20, boolean r21, IDataCallback r22, int r23, DefaultConstructorMarker r24) {
        if ((r23 & 1) == 0) goto L5;
        String r4 = "";
    L7:
        if ((r23 & 2) == 0) goto L9;
        String r5 = "";
    L11:
        if ((r23 & 4) == 0) goto L13;
        String r6 = "";
    L15:
        if ((r23 & 16) == 0) goto L17;
        String r8 = null;
    L19:
        if ((r23 & 32) == 0) goto L21;
        int r9 = -1;
    L23:
        if ((r23 & 64) == 0) goto L25;
        int r10 = 2;
    L27:
        if ((r23 & TJ.FLAG_FORCESSE3) == 0) goto L29;
        boolean r11 = false;
    L30:
        this(r4, r5, r6, r17, r8, r9, r10, r11, r22);
        return;
    L29:
        r11 = r21;
        goto L30
    L25:
        r10 = r20;
        goto L27
    L21:
        r9 = r19;
        goto L23
    L17:
        r8 = r18;
        goto L19
    L13:
        r6 = r16;
        goto L15
    L9:
        r5 = r15;
        goto L11
    L5:
        r4 = r14;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StartLiveParams copy$default(StartLiveParams r10, String r11, String r12, String r13, int r14, String r15, int r16, int r17, boolean r18, IDataCallback r19, int r20, Object r21) {
        if ((r20 & 1) == 0) goto L5;
        String r2 = r10.title;
    L7:
        if ((r20 & 2) == 0) goto L9;
        String r3 = r10.coverUrl;
    L11:
        if ((r20 & 4) == 0) goto L13;
        String r4 = r10.extend;
    L15:
        if ((r20 & 8) == 0) goto L17;
        int r5 = r10.liveBzType;
    L19:
        if ((r20 & 16) == 0) goto L21;
        String r6 = r10.targetSid;
    L23:
        if ((r20 & 32) == 0) goto L25;
        int r7 = r10.interconnectPosition;
    L27:
        if ((r20 & 64) == 0) goto L29;
        int r8 = r10.audioSourceType;
    L31:
        if ((r20 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        boolean r9 = r10.isOnlyPublishAudio;
    L35:
        if ((r20 & 256) == 0) goto L37;
        IDataCallback r1 = r10.callback;
    L39:
        return r10.copy(r2, r3, r4, r5, r6, r7, r8, r9, r1);
    L37:
        r1 = r19;
        goto L39
    L33:
        r9 = r18;
        goto L35
    L29:
        r8 = r17;
        goto L31
    L25:
        r7 = r16;
        goto L27
    L21:
        r6 = r15;
        goto L23
    L17:
        r5 = r14;
        goto L19
    L13:
        r4 = r13;
        goto L15
    L9:
        r3 = r12;
        goto L11
    L5:
        r2 = r11;
        goto L7
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final String component2() {
        return this.coverUrl;
    }

    @Nullable
    public final String component3() {
        return this.extend;
    }

    public final int component4() {
        return this.liveBzType;
    }

    @Nullable
    public final String component5() {
        return this.targetSid;
    }

    public final int component6() {
        return this.interconnectPosition;
    }

    public final int component7() {
        return this.audioSourceType;
    }

    public final boolean component8() {
        return this.isOnlyPublishAudio;
    }

    @Nullable
    public final IDataCallback<Integer> component9() {
        return this.callback;
    }

    @NotNull
    public final StartLiveParams copy(@NotNull String r12, @NotNull String r13, @Nullable String r14, int r15, @Nullable String r16, int r17, int r18, boolean r19, @Nullable IDataCallback<Integer> r20) {
        Intrinsics.g(r12, "title");
        Intrinsics.g(r13, "coverUrl");
        return new StartLiveParams(r12, r13, r14, r15, r16, r17, r18, r19, r20);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L38:
        return true;
    L5:
        if ((r5 instanceof StartLiveParams) == false) goto L37;
        StartLiveParams r6 = (StartLiveParams) r5;
        if (Intrinsics.c(this.title, r6.title) == false) goto L37;
        if (Intrinsics.c(this.coverUrl, r6.coverUrl) == false) goto L37;
        if (Intrinsics.c(this.extend, r6.extend) == false) goto L37;
        if (this.liveBzType != r6.liveBzType) goto L15;
        boolean r1 = true;
    L16:
        if (r1 == false) goto L37;
        if (Intrinsics.c(this.targetSid, r6.targetSid) == false) goto L37;
        if (this.interconnectPosition != r6.interconnectPosition) goto L22;
        boolean r2 = true;
    L23:
        if (r2 == false) goto L37;
        if (this.audioSourceType != r6.audioSourceType) goto L27;
        boolean r3 = true;
    L28:
        if (r3 == false) goto L37;
        if (this.isOnlyPublishAudio != r6.isOnlyPublishAudio) goto L32;
        boolean r4 = true;
    L33:
        if (r4 == false) goto L37;
        if (Intrinsics.c(this.callback, r6.callback) == false) goto L37;
    L32:
        r4 = false;
        goto L33
    L27:
        r3 = false;
        goto L28
    L22:
        r2 = false;
        goto L23
    L15:
        r1 = false;
    L37:
        return false;
    }

    public final int getAudioSourceType() {
        return this.audioSourceType;
    }

    @Nullable
    public final IDataCallback<Integer> getCallback() {
        return this.callback;
    }

    @NotNull
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @Nullable
    public final String getExtend() {
        return this.extend;
    }

    public final int getInterconnectPosition() {
        return this.interconnectPosition;
    }

    public final int getLiveBzType() {
        return this.liveBzType;
    }

    @Nullable
    public final String getTargetSid() {
        return this.targetSid;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v19 */
    public int hashCode() {
        String r0 = this.title;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        String r4 = this.coverUrl;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.extend;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (((r6 + r8) * 31) + this.liveBzType) * 31;
        String r10 = this.targetSid;
        if (r10 == null) goto L17;
        int r11 = r10.hashCode();
    L18:
        int r12 = (((((r9 + r11) * 31) + this.interconnectPosition) * 31) + this.audioSourceType) * 31;
        boolean r13 = this.isOnlyPublishAudio;
        ?? r14 = r13;
        if (r13 == false) goto L21;
        r14 = 1;
    L21:
        int r15 = (r12 + r14) * 31;
        IDataCallback<Integer> r16 = this.callback;
        if (r16 == null) goto L25;
        r1 = r16.hashCode();
    L25:
        return r15 + r1;
    L17:
        r11 = 0;
        goto L18
    L13:
        r8 = 0;
        goto L14
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public final boolean isOnlyPublishAudio() {
        return this.isOnlyPublishAudio;
    }

    @NotNull
    public String toString() {
        return "StartLiveParams(title=" + this.title + ", coverUrl=" + this.coverUrl + ", extend=" + this.extend + ", liveBzType=" + this.liveBzType + ", targetSid=" + this.targetSid + ", interconnectPosition=" + this.interconnectPosition + ", audioSourceType=" + this.audioSourceType + ", isOnlyPublishAudio=" + this.isOnlyPublishAudio + ", callback=" + this.callback + ")";
    }
}
