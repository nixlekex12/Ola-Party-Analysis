package tv.athena.live.api.broadcast.bean;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class RoomMsg {
    private final int rxAudioBitrate;
    private final int rxBitrate;
    private final int rxVideoBitrate;
    private final int txAudioBitrate;
    private final int txBitrate;
    private final int txVideoBitrate;

    public RoomMsg(int r1, int r2, int r3, int r4, int r5, int r6) {
        this.txBitrate = r1;
        this.rxBitrate = r2;
        this.txAudioBitrate = r3;
        this.rxAudioBitrate = r4;
        this.txVideoBitrate = r5;
        this.rxVideoBitrate = r6;
    }

    public static /* synthetic */ RoomMsg copy$default(RoomMsg r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r5 = r4.txBitrate;
    L6:
        if ((r11 & 2) == 0) goto L8;
        r6 = r4.rxBitrate;
    L8:
        int r13 = r6;
        if ((r11 & 4) == 0) goto L11;
        r7 = r4.txAudioBitrate;
    L11:
        int r0 = r7;
        if ((r11 & 8) == 0) goto L14;
        r8 = r4.rxAudioBitrate;
    L14:
        int r1 = r8;
        if ((r11 & 16) == 0) goto L17;
        r9 = r4.txVideoBitrate;
    L17:
        int r2 = r9;
        if ((r11 & 32) == 0) goto L20;
        r10 = r4.rxVideoBitrate;
    L20:
        int r14 = r5;
        return r4.copy(r14, r13, r0, r1, r2, r10);
    }

    public final int component1() {
        return this.txBitrate;
    }

    public final int component2() {
        return this.rxBitrate;
    }

    public final int component3() {
        return this.txAudioBitrate;
    }

    public final int component4() {
        return this.rxAudioBitrate;
    }

    public final int component5() {
        return this.txVideoBitrate;
    }

    public final int component6() {
        return this.rxVideoBitrate;
    }

    @NotNull
    public final RoomMsg copy(int r9, int r10, int r11, int r12, int r13, int r14) {
        return new RoomMsg(r9, r10, r11, r12, r13, r14);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L38:
        return true;
    L5:
        if ((r5 instanceof RoomMsg) == false) goto L37;
        RoomMsg r6 = (RoomMsg) r5;
        if (this.txBitrate != r6.txBitrate) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == false) goto L37;
        if (this.rxBitrate != r6.rxBitrate) goto L14;
        boolean r2 = true;
    L15:
        if (r2 == false) goto L37;
        if (this.txAudioBitrate != r6.txAudioBitrate) goto L19;
        boolean r3 = true;
    L20:
        if (r3 == false) goto L37;
        if (this.rxAudioBitrate != r6.rxAudioBitrate) goto L24;
        boolean r4 = true;
    L25:
        if (r4 == false) goto L37;
        if (this.txVideoBitrate != r6.txVideoBitrate) goto L29;
        boolean r7 = true;
    L30:
        if (r7 == false) goto L37;
        if (this.rxVideoBitrate != r6.rxVideoBitrate) goto L34;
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

    public final int getRxAudioBitrate() {
        return this.rxAudioBitrate;
    }

    public final int getRxBitrate() {
        return this.rxBitrate;
    }

    public final int getRxVideoBitrate() {
        return this.rxVideoBitrate;
    }

    public final int getTxAudioBitrate() {
        return this.txAudioBitrate;
    }

    public final int getTxBitrate() {
        return this.txBitrate;
    }

    public final int getTxVideoBitrate() {
        return this.txVideoBitrate;
    }

    public int hashCode() {
        return (((((((((this.txBitrate * 31) + this.rxBitrate) * 31) + this.txAudioBitrate) * 31) + this.rxAudioBitrate) * 31) + this.txVideoBitrate) * 31) + this.rxVideoBitrate;
    }

    @NotNull
    public String toString() {
        return "RoomMsg(txBitrate=" + this.txBitrate + ", rxBitrate=" + this.rxBitrate + ", txAudioBitrate=" + this.txAudioBitrate + ", rxAudioBitrate=" + this.rxAudioBitrate + ", txVideoBitrate=" + this.txVideoBitrate + ", rxVideoBitrate=" + this.rxVideoBitrate + ")";
    }
}
