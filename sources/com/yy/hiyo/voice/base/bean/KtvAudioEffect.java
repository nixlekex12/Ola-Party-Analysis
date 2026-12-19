package com.yy.hiyo.voice.base.bean;

import androidx.annotation.Keep;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class KtvAudioEffect {
    private int mCodingRate;

    @Nullable
    private int[] mCompressorGains;
    private boolean mEnableCompressor;
    private boolean mEnableEqualizer;
    private boolean mEnableReverbEx;

    @Nullable
    private int[] mEqGains;

    @Nullable
    private float[] mReverbExGains;
    private int mReverbId;

    @NotNull
    private String mReverbName;

    public KtvAudioEffect(int r2, @NotNull String r3, boolean r4, @Nullable int[] r5, boolean r6, @Nullable float[] r7, boolean r8, @Nullable int[] r9, int r10) {
        Intrinsics.checkNotNullParameter(r3, "mReverbName");
        this.mReverbId = r2;
        this.mReverbName = r3;
        this.mEnableEqualizer = r4;
        this.mEqGains = r5;
        this.mEnableReverbEx = r6;
        this.mReverbExGains = r7;
        this.mEnableCompressor = r8;
        this.mCompressorGains = r9;
        this.mCodingRate = r10;
    }

    public static /* synthetic */ KtvAudioEffect copy$default(KtvAudioEffect r10, int r11, String r12, boolean r13, int[] r14, boolean r15, float[] r16, boolean r17, int[] r18, int r19, int r20, Object r21) {
        if ((r20 & 1) == 0) goto L5;
        int r2 = r10.mReverbId;
    L7:
        if ((r20 & 2) == 0) goto L9;
        String r3 = r10.mReverbName;
    L11:
        if ((r20 & 4) == 0) goto L13;
        boolean r4 = r10.mEnableEqualizer;
    L15:
        if ((r20 & 8) == 0) goto L17;
        int[] r5 = r10.mEqGains;
    L19:
        if ((r20 & 16) == 0) goto L21;
        boolean r6 = r10.mEnableReverbEx;
    L23:
        if ((r20 & 32) == 0) goto L25;
        float[] r7 = r10.mReverbExGains;
    L27:
        if ((r20 & 64) == 0) goto L29;
        boolean r8 = r10.mEnableCompressor;
    L31:
        if ((r20 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int[] r9 = r10.mCompressorGains;
    L35:
        if ((r20 & 256) == 0) goto L37;
        int r1 = r10.mCodingRate;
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

    public final int component1() {
        return this.mReverbId;
    }

    @NotNull
    public final String component2() {
        return this.mReverbName;
    }

    public final boolean component3() {
        return this.mEnableEqualizer;
    }

    @Nullable
    public final int[] component4() {
        return this.mEqGains;
    }

    public final boolean component5() {
        return this.mEnableReverbEx;
    }

    @Nullable
    public final float[] component6() {
        return this.mReverbExGains;
    }

    public final boolean component7() {
        return this.mEnableCompressor;
    }

    @Nullable
    public final int[] component8() {
        return this.mCompressorGains;
    }

    public final int component9() {
        return this.mCodingRate;
    }

    @NotNull
    public final KtvAudioEffect copy(int r12, @NotNull String r13, boolean r14, @Nullable int[] r15, boolean r16, @Nullable float[] r17, boolean r18, @Nullable int[] r19, int r20) {
        Intrinsics.checkNotNullParameter(r13, "mReverbName");
        return new KtvAudioEffect(r12, r13, r14, r15, r16, r17, r18, r19, r20);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof KtvAudioEffect) == true) goto L8;
        return false;
    L8:
        KtvAudioEffect r6 = (KtvAudioEffect) r5;
        if (this.mReverbId == r6.mReverbId) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.mReverbName, r6.mReverbName) == true) goto L15;
        return false;
    L15:
        if (this.mEnableEqualizer == r6.mEnableEqualizer) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.mEqGains, r6.mEqGains) == true) goto L21;
        return false;
    L21:
        if (this.mEnableReverbEx == r6.mEnableReverbEx) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.mReverbExGains, r6.mReverbExGains) == true) goto L27;
        return false;
    L27:
        if (this.mEnableCompressor == r6.mEnableCompressor) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.mCompressorGains, r6.mCompressorGains) == true) goto L33;
        return false;
    L33:
        if (this.mCodingRate == r6.mCodingRate) goto L35;
        return false;
    L35:
        return true;
    }

    public final int getMCodingRate() {
        return this.mCodingRate;
    }

    @Nullable
    public final int[] getMCompressorGains() {
        return this.mCompressorGains;
    }

    public final boolean getMEnableCompressor() {
        return this.mEnableCompressor;
    }

    public final boolean getMEnableEqualizer() {
        return this.mEnableEqualizer;
    }

    public final boolean getMEnableReverbEx() {
        return this.mEnableReverbEx;
    }

    @Nullable
    public final int[] getMEqGains() {
        return this.mEqGains;
    }

    @Nullable
    public final float[] getMReverbExGains() {
        return this.mReverbExGains;
    }

    public final int getMReverbId() {
        return this.mReverbId;
    }

    @NotNull
    public final String getMReverbName() {
        return this.mReverbName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((this.mReverbId * 31) + this.mReverbName.hashCode()) * 31;
        boolean r1 = this.mEnableEqualizer;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        int[] r5 = this.mEqGains;
        int r6 = 0;
        if (r5 != null) goto L8;
        int r7 = 0;
    L9:
        int r8 = (r4 + r7) * 31;
        boolean r9 = this.mEnableReverbEx;
        ?? r10 = r9;
        if (r9 == false) goto L12;
        r10 = 1;
    L12:
        int r11 = (r8 + r10) * 31;
        float[] r12 = this.mReverbExGains;
        if (r12 != null) goto L15;
        int r13 = 0;
    L16:
        int r14 = (r11 + r13) * 31;
        boolean r15 = this.mEnableCompressor;
        if (r15 == true) goto L20;
        r2 = r15;
    L20:
        int r16 = (r14 + r2) * 31;
        int[] r17 = this.mCompressorGains;
        if (r17 == null) goto L25;
        r6 = Arrays.hashCode(r17);
    L25:
        return ((r16 + r6) * 31) + this.mCodingRate;
    L15:
        r13 = Arrays.hashCode(r12);
        goto L16
    L8:
        r7 = Arrays.hashCode(r5);
        goto L9
    }

    public final void setMCodingRate(int r1) {
        this.mCodingRate = r1;
    }

    public final void setMCompressorGains(@Nullable int[] r1) {
        this.mCompressorGains = r1;
    }

    public final void setMEnableCompressor(boolean r1) {
        this.mEnableCompressor = r1;
    }

    public final void setMEnableEqualizer(boolean r1) {
        this.mEnableEqualizer = r1;
    }

    public final void setMEnableReverbEx(boolean r1) {
        this.mEnableReverbEx = r1;
    }

    public final void setMEqGains(@Nullable int[] r1) {
        this.mEqGains = r1;
    }

    public final void setMReverbExGains(@Nullable float[] r1) {
        this.mReverbExGains = r1;
    }

    public final void setMReverbId(int r1) {
        this.mReverbId = r1;
    }

    public final void setMReverbName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mReverbName = r2;
    }

    @NotNull
    public String toString() {
        return "KtvAudioEffect(mReverbId=" + this.mReverbId + ", mReverbName=" + this.mReverbName + ", mEnableEqualizer=" + this.mEnableEqualizer + ", mEqGains=" + Arrays.toString(this.mEqGains) + ", mEnableReverbEx=" + this.mEnableReverbEx + ", mReverbExGains=" + Arrays.toString(this.mReverbExGains) + ", mEnableCompressor=" + this.mEnableCompressor + ", mCompressorGains=" + Arrays.toString(this.mCompressorGains) + ", mCodingRate=" + this.mCodingRate + ')';
    }
}
