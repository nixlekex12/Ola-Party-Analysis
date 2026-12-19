package com.yy.hiyo.channel.base.bean;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class ConfigData {
    private final float highPhoneMoodDiscard;
    private final float lowPhoneMoodDiscard;
    private final float middlePhoneMoodDiscard;

    @NotNull
    private final PhoneConfigData shootSvgaEnd;

    @NotNull
    private final PhoneConfigData shootSvgaFly;

    @NotNull
    private final PhoneConfigData shootSvgaGroup;
    private final float superLowPhoneMoodDiscard;

    @NotNull
    private final PhoneConfigData svgaFlyMic;

    @NotNull
    private final PhoneConfigData svgaMood;

    public ConfigData(@NotNull PhoneConfigData r2, @NotNull PhoneConfigData r3, @NotNull PhoneConfigData r4, @NotNull PhoneConfigData r5, @NotNull PhoneConfigData r6, float r7, float r8, float r9, float r10) {
        Intrinsics.checkNotNullParameter(r2, "svgaFlyMic");
        Intrinsics.checkNotNullParameter(r3, "svgaMood");
        Intrinsics.checkNotNullParameter(r4, "shootSvgaGroup");
        Intrinsics.checkNotNullParameter(r5, "shootSvgaFly");
        Intrinsics.checkNotNullParameter(r6, "shootSvgaEnd");
        this.svgaFlyMic = r2;
        this.svgaMood = r3;
        this.shootSvgaGroup = r4;
        this.shootSvgaFly = r5;
        this.shootSvgaEnd = r6;
        this.superLowPhoneMoodDiscard = r7;
        this.lowPhoneMoodDiscard = r8;
        this.middlePhoneMoodDiscard = r9;
        this.highPhoneMoodDiscard = r10;
    }

    public static /* synthetic */ ConfigData copy$default(ConfigData r10, PhoneConfigData r11, PhoneConfigData r12, PhoneConfigData r13, PhoneConfigData r14, PhoneConfigData r15, float r16, float r17, float r18, float r19, int r20, Object r21) {
        if ((r20 & 1) == 0) goto L5;
        PhoneConfigData r2 = r10.svgaFlyMic;
    L7:
        if ((r20 & 2) == 0) goto L9;
        PhoneConfigData r3 = r10.svgaMood;
    L11:
        if ((r20 & 4) == 0) goto L13;
        PhoneConfigData r4 = r10.shootSvgaGroup;
    L15:
        if ((r20 & 8) == 0) goto L17;
        PhoneConfigData r5 = r10.shootSvgaFly;
    L19:
        if ((r20 & 16) == 0) goto L21;
        PhoneConfigData r6 = r10.shootSvgaEnd;
    L23:
        if ((r20 & 32) == 0) goto L25;
        float r7 = r10.superLowPhoneMoodDiscard;
    L27:
        if ((r20 & 64) == 0) goto L29;
        float r8 = r10.lowPhoneMoodDiscard;
    L31:
        if ((r20 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        float r9 = r10.middlePhoneMoodDiscard;
    L35:
        if ((r20 & 256) == 0) goto L37;
        float r1 = r10.highPhoneMoodDiscard;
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
    public final PhoneConfigData component1() {
        return this.svgaFlyMic;
    }

    @NotNull
    public final PhoneConfigData component2() {
        return this.svgaMood;
    }

    @NotNull
    public final PhoneConfigData component3() {
        return this.shootSvgaGroup;
    }

    @NotNull
    public final PhoneConfigData component4() {
        return this.shootSvgaFly;
    }

    @NotNull
    public final PhoneConfigData component5() {
        return this.shootSvgaEnd;
    }

    public final float component6() {
        return this.superLowPhoneMoodDiscard;
    }

    public final float component7() {
        return this.lowPhoneMoodDiscard;
    }

    public final float component8() {
        return this.middlePhoneMoodDiscard;
    }

    public final float component9() {
        return this.highPhoneMoodDiscard;
    }

    @NotNull
    public final ConfigData copy(@NotNull PhoneConfigData r12, @NotNull PhoneConfigData r13, @NotNull PhoneConfigData r14, @NotNull PhoneConfigData r15, @NotNull PhoneConfigData r16, float r17, float r18, float r19, float r20) {
        Intrinsics.checkNotNullParameter(r12, "svgaFlyMic");
        Intrinsics.checkNotNullParameter(r13, "svgaMood");
        Intrinsics.checkNotNullParameter(r14, "shootSvgaGroup");
        Intrinsics.checkNotNullParameter(r15, "shootSvgaFly");
        Intrinsics.checkNotNullParameter(r16, "shootSvgaEnd");
        return new ConfigData(r12, r13, r14, r15, r16, r17, r18, r19, r20);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ConfigData) == true) goto L8;
        return false;
    L8:
        ConfigData r6 = (ConfigData) r5;
        if (Intrinsics.c(this.svgaFlyMic, r6.svgaFlyMic) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.svgaMood, r6.svgaMood) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.shootSvgaGroup, r6.shootSvgaGroup) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.shootSvgaFly, r6.shootSvgaFly) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.shootSvgaEnd, r6.shootSvgaEnd) == true) goto L24;
        return false;
    L24:
        if (Float.compare(this.superLowPhoneMoodDiscard, r6.superLowPhoneMoodDiscard) == 0) goto L27;
        return false;
    L27:
        if (Float.compare(this.lowPhoneMoodDiscard, r6.lowPhoneMoodDiscard) == 0) goto L30;
        return false;
    L30:
        if (Float.compare(this.middlePhoneMoodDiscard, r6.middlePhoneMoodDiscard) == 0) goto L33;
        return false;
    L33:
        if (Float.compare(this.highPhoneMoodDiscard, r6.highPhoneMoodDiscard) == 0) goto L35;
        return false;
    L35:
        return true;
    }

    public final float getHighPhoneMoodDiscard() {
        return this.highPhoneMoodDiscard;
    }

    public final float getLowPhoneMoodDiscard() {
        return this.lowPhoneMoodDiscard;
    }

    public final float getMiddlePhoneMoodDiscard() {
        return this.middlePhoneMoodDiscard;
    }

    @NotNull
    public final PhoneConfigData getShootSvgaEnd() {
        return this.shootSvgaEnd;
    }

    @NotNull
    public final PhoneConfigData getShootSvgaFly() {
        return this.shootSvgaFly;
    }

    @NotNull
    public final PhoneConfigData getShootSvgaGroup() {
        return this.shootSvgaGroup;
    }

    public final float getSuperLowPhoneMoodDiscard() {
        return this.superLowPhoneMoodDiscard;
    }

    @NotNull
    public final PhoneConfigData getSvgaFlyMic() {
        return this.svgaFlyMic;
    }

    @NotNull
    public final PhoneConfigData getSvgaMood() {
        return this.svgaMood;
    }

    public int hashCode() {
        return (((((((((((((((this.svgaFlyMic.hashCode() * 31) + this.svgaMood.hashCode()) * 31) + this.shootSvgaGroup.hashCode()) * 31) + this.shootSvgaFly.hashCode()) * 31) + this.shootSvgaEnd.hashCode()) * 31) + Float.floatToIntBits(this.superLowPhoneMoodDiscard)) * 31) + Float.floatToIntBits(this.lowPhoneMoodDiscard)) * 31) + Float.floatToIntBits(this.middlePhoneMoodDiscard)) * 31) + Float.floatToIntBits(this.highPhoneMoodDiscard);
    }

    @NotNull
    public String toString() {
        return "ConfigData(svgaFlyMic=" + this.svgaFlyMic + ", svgaMood=" + this.svgaMood + ", shootSvgaGroup=" + this.shootSvgaGroup + ", shootSvgaFly=" + this.shootSvgaFly + ", shootSvgaEnd=" + this.shootSvgaEnd + ", superLowPhoneMoodDiscard=" + this.superLowPhoneMoodDiscard + ", lowPhoneMoodDiscard=" + this.lowPhoneMoodDiscard + ", middlePhoneMoodDiscard=" + this.middlePhoneMoodDiscard + ", highPhoneMoodDiscard=" + this.highPhoneMoodDiscard + ')';
    }
}
