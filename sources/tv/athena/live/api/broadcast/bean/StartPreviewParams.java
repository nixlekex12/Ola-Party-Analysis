package tv.athena.live.api.broadcast.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class StartPreviewParams {
    private final int mode;
    private final boolean surfaceMediaOverlay;
    private final boolean surfaceOnTop;

    public StartPreviewParams(int r1, boolean r2, boolean r3) {
        this.mode = r1;
        this.surfaceOnTop = r2;
        this.surfaceMediaOverlay = r3;
    }

    public /* synthetic */ StartPreviewParams(int r2, boolean r3, boolean r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = false;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = false;
    L8:
        this(r2, r3, r4);
    }

    public static /* synthetic */ StartPreviewParams copy$default(StartPreviewParams r0, int r1, boolean r2, boolean r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.mode;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.surfaceOnTop;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.surfaceMediaOverlay;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final int component1() {
        return this.mode;
    }

    public final boolean component2() {
        return this.surfaceOnTop;
    }

    public final boolean component3() {
        return this.surfaceMediaOverlay;
    }

    @NotNull
    public final StartPreviewParams copy(int r2, boolean r3, boolean r4) {
        return new StartPreviewParams(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L23:
        return true;
    L5:
        if ((r5 instanceof StartPreviewParams) == false) goto L22;
        StartPreviewParams r6 = (StartPreviewParams) r5;
        if (this.mode != r6.mode) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == false) goto L22;
        if (this.surfaceOnTop != r6.surfaceOnTop) goto L14;
        boolean r2 = true;
    L15:
        if (r2 == false) goto L22;
        if (this.surfaceMediaOverlay != r6.surfaceMediaOverlay) goto L19;
        boolean r7 = true;
    L20:
        if (r7 == false) goto L22;
    L19:
        r7 = false;
        goto L20
    L14:
        r2 = false;
        goto L15
    L9:
        r1 = false;
    L22:
        return false;
    }

    public final int getMode() {
        return this.mode;
    }

    public final boolean getSurfaceMediaOverlay() {
        return this.surfaceMediaOverlay;
    }

    public final boolean getSurfaceOnTop() {
        return this.surfaceOnTop;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = this.mode * 31;
        boolean r1 = this.surfaceOnTop;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.surfaceMediaOverlay;
        if (r5 == true) goto L10;
        r2 = r5;
    L10:
        return r4 + r2;
    }

    @NotNull
    public String toString() {
        return "StartPreviewParams(mode=" + this.mode + ", surfaceOnTop=" + this.surfaceOnTop + ", surfaceMediaOverlay=" + this.surfaceMediaOverlay + ")";
    }
}
