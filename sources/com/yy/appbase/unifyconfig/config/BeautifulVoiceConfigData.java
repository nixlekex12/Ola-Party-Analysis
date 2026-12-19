package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class BeautifulVoiceConfigData {

    @SerializedName("config")
    @NotNull
    private final Config config;

    @SerializedName("enable")
    private final boolean enable;

    @SerializedName("femaleConfig")
    @NotNull
    private final Config femaleConfig;

    @SerializedName("maleConfig")
    @NotNull
    private final Config maleConfig;

    @DontProguardClass
    public static final class Config {

        @SerializedName("compress_enable")
        private final boolean compressEnable;

        @SerializedName("compressor")
        @NotNull
        private final List<Float> compressor;

        @SerializedName("eq")
        @NotNull
        private final List<Float> eq;

        @SerializedName("eq_enable")
        private final boolean eqEnable;

        @SerializedName("limiter")
        @NotNull
        private final List<Float> limiter;

        @SerializedName("limiter_enable")
        private final boolean limiterEnable;

        @SerializedName("reverb")
        @NotNull
        private final List<Float> reverb;

        @SerializedName("reverb_enable")
        private final boolean reverbEnable;

        public Config() {
            this(false, null, false, null, false, null, false, null, 255, null);
        }

        public Config(boolean r2, @NotNull List<Float> r3, boolean r4, @NotNull List<Float> r5, boolean r6, @NotNull List<Float> r7, boolean r8, @NotNull List<Float> r9) {
            Intrinsics.checkNotNullParameter(r3, "compressor");
            Intrinsics.checkNotNullParameter(r5, "eq");
            Intrinsics.checkNotNullParameter(r7, "limiter");
            Intrinsics.checkNotNullParameter(r9, "reverb");
            this.compressEnable = r2;
            this.compressor = r3;
            this.eqEnable = r4;
            this.eq = r5;
            this.limiterEnable = r6;
            this.limiter = r7;
            this.reverbEnable = r8;
            this.reverb = r9;
        }

        public /* synthetic */ Config(boolean r10, List r11, boolean r12, List r13, boolean r14, List r15, boolean r16, List r17, int r18, DefaultConstructorMarker r19) {
            boolean r2 = false;
            if ((r18 & 1) == 0) goto L5;
            boolean r1 = false;
        L7:
            if ((r18 & 2) == 0) goto L9;
            List r3 = kotlin.collections.r.m();
        L11:
            if ((r18 & 4) == 0) goto L13;
            boolean r4 = false;
        L15:
            if ((r18 & 8) == 0) goto L17;
            List r5 = kotlin.collections.r.m();
        L19:
            if ((r18 & 16) == 0) goto L21;
            boolean r6 = false;
        L23:
            if ((r18 & 32) == 0) goto L25;
            List r7 = kotlin.collections.r.m();
        L27:
            if ((r18 & 64) != 0) goto L31;
            r2 = r16;
        L31:
            if ((r18 & TJ.FLAG_FORCESSE3) == 0) goto L33;
            List r0 = kotlin.collections.r.m();
        L34:
            this(r1, r3, r4, r5, r6, r7, r2, r0);
            return;
        L33:
            r0 = r17;
            goto L34
        L25:
            r7 = r15;
            goto L27
        L21:
            r6 = r14;
            goto L23
        L17:
            r5 = r13;
            goto L19
        L13:
            r4 = r12;
            goto L15
        L9:
            r3 = r11;
            goto L11
        L5:
            r1 = r10;
            goto L7
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Config copy$default(Config r9, boolean r10, List r11, boolean r12, List r13, boolean r14, List r15, boolean r16, List r17, int r18, Object r19) {
            if ((r18 & 1) == 0) goto L5;
            boolean r2 = r9.compressEnable;
        L7:
            if ((r18 & 2) == 0) goto L9;
            List r3 = r9.compressor;
        L11:
            if ((r18 & 4) == 0) goto L13;
            boolean r4 = r9.eqEnable;
        L15:
            if ((r18 & 8) == 0) goto L17;
            List r5 = r9.eq;
        L19:
            if ((r18 & 16) == 0) goto L21;
            boolean r6 = r9.limiterEnable;
        L23:
            if ((r18 & 32) == 0) goto L25;
            List r7 = r9.limiter;
        L27:
            if ((r18 & 64) == 0) goto L29;
            boolean r8 = r9.reverbEnable;
        L31:
            if ((r18 & TJ.FLAG_FORCESSE3) == 0) goto L33;
            List r1 = r9.reverb;
        L35:
            return r9.copy(r2, r3, r4, r5, r6, r7, r8, r1);
        L33:
            r1 = r17;
            goto L35
        L29:
            r8 = r16;
            goto L31
        L25:
            r7 = r15;
            goto L27
        L21:
            r6 = r14;
            goto L23
        L17:
            r5 = r13;
            goto L19
        L13:
            r4 = r12;
            goto L15
        L9:
            r3 = r11;
            goto L11
        L5:
            r2 = r10;
            goto L7
        }

        public final boolean component1() {
            return this.compressEnable;
        }

        @NotNull
        public final List<Float> component2() {
            return this.compressor;
        }

        public final boolean component3() {
            return this.eqEnable;
        }

        @NotNull
        public final List<Float> component4() {
            return this.eq;
        }

        public final boolean component5() {
            return this.limiterEnable;
        }

        @NotNull
        public final List<Float> component6() {
            return this.limiter;
        }

        public final boolean component7() {
            return this.reverbEnable;
        }

        @NotNull
        public final List<Float> component8() {
            return this.reverb;
        }

        @NotNull
        public final Config copy(boolean r11, @NotNull List<Float> r12, boolean r13, @NotNull List<Float> r14, boolean r15, @NotNull List<Float> r16, boolean r17, @NotNull List<Float> r18) {
            Intrinsics.checkNotNullParameter(r12, "compressor");
            Intrinsics.checkNotNullParameter(r14, "eq");
            Intrinsics.checkNotNullParameter(r16, "limiter");
            Intrinsics.checkNotNullParameter(r18, "reverb");
            return new Config(r11, r12, r13, r14, r15, r16, r17, r18);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Config) == true) goto L8;
            return false;
        L8:
            Config r6 = (Config) r5;
            if (this.compressEnable == r6.compressEnable) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.compressor, r6.compressor) == true) goto L15;
            return false;
        L15:
            if (this.eqEnable == r6.eqEnable) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.eq, r6.eq) == true) goto L21;
            return false;
        L21:
            if (this.limiterEnable == r6.limiterEnable) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.limiter, r6.limiter) == true) goto L27;
            return false;
        L27:
            if (this.reverbEnable == r6.reverbEnable) goto L30;
            return false;
        L30:
            if (Intrinsics.c(this.reverb, r6.reverb) == true) goto L32;
            return false;
        L32:
            return true;
        }

        public final boolean getCompressEnable() {
            return this.compressEnable;
        }

        @NotNull
        public final List<Float> getCompressor() {
            return this.compressor;
        }

        @NotNull
        public final List<Float> getEq() {
            return this.eq;
        }

        public final boolean getEqEnable() {
            return this.eqEnable;
        }

        @NotNull
        public final List<Float> getLimiter() {
            return this.limiter;
        }

        public final boolean getLimiterEnable() {
            return this.limiterEnable;
        }

        @NotNull
        public final List<Float> getReverb() {
            return this.reverb;
        }

        public final boolean getReverbEnable() {
            return this.reverbEnable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v13, types: [int] */
        /* JADX WARN: Type inference failed for: r0v16 */
        /* JADX WARN: Type inference failed for: r0v17 */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r0v9, types: [int] */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14 */
        /* JADX WARN: Type inference failed for: r2v3, types: [int] */
        /* JADX WARN: Type inference failed for: r2v7, types: [int] */
        public int hashCode() {
            boolean r0 = this.compressEnable;
            ?? r1 = 1;
            ?? r2 = r0;
            if (r0 == false) goto L5;
            r2 = 1;
        L5:
            int r3 = ((r2 * 31) + this.compressor.hashCode()) * 31;
            boolean r4 = this.eqEnable;
            ?? r5 = r4;
            if (r4 == false) goto L8;
            r5 = 1;
        L8:
            int r6 = (((r3 + r5) * 31) + this.eq.hashCode()) * 31;
            boolean r7 = this.limiterEnable;
            ?? r8 = r7;
            if (r7 == false) goto L11;
            r8 = 1;
        L11:
            int r9 = (((r6 + r8) * 31) + this.limiter.hashCode()) * 31;
            boolean r10 = this.reverbEnable;
            if (r10 == true) goto L16;
            r1 = r10;
        L16:
            return ((r9 + r1) * 31) + this.reverb.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(compressEnable=" + this.compressEnable + ", compressor=" + this.compressor + ", eqEnable=" + this.eqEnable + ", eq=" + this.eq + ", limiterEnable=" + this.limiterEnable + ", limiter=" + this.limiter + ", reverbEnable=" + this.reverbEnable + ", reverb=" + this.reverb + ')';
        }
    }

    public BeautifulVoiceConfigData() {
        this(false, null, null, null, 15, null);
    }

    public BeautifulVoiceConfigData(boolean r2, @NotNull Config r3, @NotNull Config r4, @NotNull Config r5) {
        Intrinsics.checkNotNullParameter(r3, "config");
        Intrinsics.checkNotNullParameter(r4, "maleConfig");
        Intrinsics.checkNotNullParameter(r5, "femaleConfig");
        this.enable = r2;
        this.config = r3;
        this.maleConfig = r4;
        this.femaleConfig = r5;
    }

    public /* synthetic */ BeautifulVoiceConfigData(boolean r16, Config r17, Config r18, Config r19, int r20, DefaultConstructorMarker r21) {
        if ((r20 & 1) == 0) goto L5;
        boolean r0 = false;
    L7:
        if ((r20 & 2) == 0) goto L9;
        Config r1 = new Config(false, null, false, null, false, null, false, null, 255, null);
    L11:
        if ((r20 & 4) == 0) goto L13;
        Config r2 = new Config(false, null, false, null, false, null, false, null, 255, null);
    L15:
        if ((r20 & 8) == 0) goto L17;
        Config r3 = new Config(false, null, false, null, false, null, false, null, 255, null);
    L18:
        this(r0, r1, r2, r3);
        return;
    L17:
        r3 = r19;
        goto L18
    L13:
        r2 = r18;
        goto L15
    L9:
        r1 = r17;
        goto L11
    L5:
        r0 = r16;
        goto L7
    }

    public static /* synthetic */ BeautifulVoiceConfigData copy$default(BeautifulVoiceConfigData r0, boolean r1, Config r2, Config r3, Config r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.enable;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.config;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.maleConfig;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.femaleConfig;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    public final boolean component1() {
        return this.enable;
    }

    @NotNull
    public final Config component2() {
        return this.config;
    }

    @NotNull
    public final Config component3() {
        return this.maleConfig;
    }

    @NotNull
    public final Config component4() {
        return this.femaleConfig;
    }

    @NotNull
    public final BeautifulVoiceConfigData copy(boolean r2, @NotNull Config r3, @NotNull Config r4, @NotNull Config r5) {
        Intrinsics.checkNotNullParameter(r3, "config");
        Intrinsics.checkNotNullParameter(r4, "maleConfig");
        Intrinsics.checkNotNullParameter(r5, "femaleConfig");
        return new BeautifulVoiceConfigData(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof BeautifulVoiceConfigData) == true) goto L8;
        return false;
    L8:
        BeautifulVoiceConfigData r6 = (BeautifulVoiceConfigData) r5;
        if (this.enable == r6.enable) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.config, r6.config) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.maleConfig, r6.maleConfig) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.femaleConfig, r6.femaleConfig) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final Config getConfig() {
        return this.config;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    @NotNull
    public final Config getFemaleConfig() {
        return this.femaleConfig;
    }

    @NotNull
    public final Config getMaleConfig() {
        return this.maleConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean r0 = this.enable;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (((((r1 * 31) + this.config.hashCode()) * 31) + this.maleConfig.hashCode()) * 31) + this.femaleConfig.hashCode();
    }

    @NotNull
    public String toString() {
        return "BeautifulVoiceConfigData(enable=" + this.enable + ", config=" + this.config + ", maleConfig=" + this.maleConfig + ", femaleConfig=" + this.femaleConfig + ')';
    }
}
