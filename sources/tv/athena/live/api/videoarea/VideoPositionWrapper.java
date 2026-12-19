package tv.athena.live.api.videoarea;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class VideoPositionWrapper {
    private final int height;
    private final int position;

    @NotNull
    private final String uid;
    private final int width;
    private final int x;
    private final int y;

    public VideoPositionWrapper(@NotNull String r2, int r3, int r4, int r5, int r6, int r7) {
        Intrinsics.g(r2, "uid");
        this.uid = r2;
        this.x = r3;
        this.y = r4;
        this.width = r5;
        this.height = r6;
        this.position = r7;
    }

    public static /* synthetic */ VideoPositionWrapper copy$default(VideoPositionWrapper r4, String r5, int r6, int r7, int r8, int r9, int r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r5 = r4.uid;
    L6:
        if ((r11 & 2) == 0) goto L8;
        r6 = r4.x;
    L8:
        int r13 = r6;
        if ((r11 & 4) == 0) goto L11;
        r7 = r4.y;
    L11:
        int r0 = r7;
        if ((r11 & 8) == 0) goto L14;
        r8 = r4.width;
    L14:
        int r1 = r8;
        if ((r11 & 16) == 0) goto L17;
        r9 = r4.height;
    L17:
        int r2 = r9;
        if ((r11 & 32) == 0) goto L20;
        r10 = r4.position;
    L20:
        String r14 = r5;
        return r4.copy(r14, r13, r0, r1, r2, r10);
    }

    @NotNull
    public final String component1() {
        return this.uid;
    }

    public final int component2() {
        return this.x;
    }

    public final int component3() {
        return this.y;
    }

    public final int component4() {
        return this.width;
    }

    public final int component5() {
        return this.height;
    }

    public final int component6() {
        return this.position;
    }

    @NotNull
    public final VideoPositionWrapper copy(@NotNull String r9, int r10, int r11, int r12, int r13, int r14) {
        Intrinsics.g(r9, "uid");
        return new VideoPositionWrapper(r9, r10, r11, r12, r13, r14);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L35:
        return true;
    L5:
        if ((r5 instanceof VideoPositionWrapper) == false) goto L34;
        VideoPositionWrapper r6 = (VideoPositionWrapper) r5;
        if (Intrinsics.c(this.uid, r6.uid) == false) goto L34;
        if (this.x != r6.x) goto L11;
        boolean r1 = true;
    L12:
        if (r1 == false) goto L34;
        if (this.y != r6.y) goto L16;
        boolean r2 = true;
    L17:
        if (r2 == false) goto L34;
        if (this.width != r6.width) goto L21;
        boolean r3 = true;
    L22:
        if (r3 == false) goto L34;
        if (this.height != r6.height) goto L26;
        boolean r4 = true;
    L27:
        if (r4 == false) goto L34;
        if (this.position != r6.position) goto L31;
        boolean r7 = true;
    L32:
        if (r7 == false) goto L34;
    L31:
        r7 = false;
        goto L32
    L26:
        r4 = false;
        goto L27
    L21:
        r3 = false;
        goto L22
    L16:
        r2 = false;
        goto L17
    L11:
        r1 = false;
    L34:
        return false;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getPosition() {
        return this.position;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public int hashCode() {
        String r0 = this.uid;
        if (r0 == null) goto L5;
        int r1 = r0.hashCode();
    L7:
        return (((((((((r1 * 31) + this.x) * 31) + this.y) * 31) + this.width) * 31) + this.height) * 31) + this.position;
    L5:
        r1 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "VideoPositionWrapper(uid=" + this.uid + ", x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ", position=" + this.position + ")";
    }
}
