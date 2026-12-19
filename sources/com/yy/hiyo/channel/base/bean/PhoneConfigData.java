package com.yy.hiyo.channel.base.bean;

import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class PhoneConfigData {
    private final long highPhone;
    private final long highPhoneMaxAudioNum;
    private final long lowPhone;
    private final long lowPhoneMaxAudioNum;
    private final long middlePhone;
    private final long middlePhoneMaxAudioNum;
    private final long superLowPhone;
    private final long superLowPhoneMaxAudioNum;

    public PhoneConfigData(long r4, long r6, long r8, long r10, long r12, long r14, long r16, long r18) {
        this.superLowPhone = r4;
        this.lowPhone = r6;
        this.middlePhone = r8;
        this.highPhone = r10;
        this.superLowPhoneMaxAudioNum = r12;
        this.lowPhoneMaxAudioNum = r14;
        this.middlePhoneMaxAudioNum = r16;
        this.highPhoneMaxAudioNum = r18;
    }

    public static /* synthetic */ PhoneConfigData copy$default(PhoneConfigData r16, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, int r33, Object r34) {
        if ((r33 & 1) == 0) goto L5;
        long r2 = r16.superLowPhone;
    L7:
        if ((r33 & 2) == 0) goto L9;
        long r4 = r16.lowPhone;
    L11:
        if ((r33 & 4) == 0) goto L13;
        long r6 = r16.middlePhone;
    L15:
        if ((r33 & 8) == 0) goto L17;
        long r8 = r16.highPhone;
    L19:
        if ((r33 & 16) == 0) goto L21;
        long r10 = r16.superLowPhoneMaxAudioNum;
    L23:
        if ((r33 & 32) == 0) goto L25;
        long r12 = r16.lowPhoneMaxAudioNum;
    L27:
        if ((r33 & 64) == 0) goto L29;
        long r14 = r16.middlePhoneMaxAudioNum;
    L30:
        long r210 = r14;
        if ((r33 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        long r15 = r16.highPhoneMaxAudioNum;
    L35:
        return r16.copy(r2, r4, r6, r8, r10, r12, r210, r15);
    L33:
        r15 = r31;
        goto L35
    L29:
        r14 = r29;
        goto L30
    L25:
        r12 = r27;
        goto L27
    L21:
        r10 = r25;
        goto L23
    L17:
        r8 = r23;
        goto L19
    L13:
        r6 = r21;
        goto L15
    L9:
        r4 = r19;
        goto L11
    L5:
        r2 = r17;
        goto L7
    }

    public final long component1() {
        return this.superLowPhone;
    }

    public final long component2() {
        return this.lowPhone;
    }

    public final long component3() {
        return this.middlePhone;
    }

    public final long component4() {
        return this.highPhone;
    }

    public final long component5() {
        return this.superLowPhoneMaxAudioNum;
    }

    public final long component6() {
        return this.lowPhoneMaxAudioNum;
    }

    public final long component7() {
        return this.middlePhoneMaxAudioNum;
    }

    public final long component8() {
        return this.highPhoneMaxAudioNum;
    }

    @NotNull
    public final PhoneConfigData copy(long r19, long r21, long r23, long r25, long r27, long r29, long r31, long r33) {
        return new PhoneConfigData(r19, r21, r23, r25, r27, r29, r31, r33);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof PhoneConfigData) == true) goto L8;
        return false;
    L8:
        PhoneConfigData r9 = (PhoneConfigData) r8;
        if (this.superLowPhone == r9.superLowPhone) goto L12;
        return false;
    L12:
        if (this.lowPhone == r9.lowPhone) goto L15;
        return false;
    L15:
        if (this.middlePhone == r9.middlePhone) goto L18;
        return false;
    L18:
        if (this.highPhone == r9.highPhone) goto L21;
        return false;
    L21:
        if (this.superLowPhoneMaxAudioNum == r9.superLowPhoneMaxAudioNum) goto L24;
        return false;
    L24:
        if (this.lowPhoneMaxAudioNum == r9.lowPhoneMaxAudioNum) goto L27;
        return false;
    L27:
        if (this.middlePhoneMaxAudioNum == r9.middlePhoneMaxAudioNum) goto L30;
        return false;
    L30:
        if (this.highPhoneMaxAudioNum == r9.highPhoneMaxAudioNum) goto L32;
        return false;
    L32:
        return true;
    }

    public final long getHighPhone() {
        return this.highPhone;
    }

    public final long getHighPhoneMaxAudioNum() {
        return this.highPhoneMaxAudioNum;
    }

    public final long getLowPhone() {
        return this.lowPhone;
    }

    public final long getLowPhoneMaxAudioNum() {
        return this.lowPhoneMaxAudioNum;
    }

    public final long getMiddlePhone() {
        return this.middlePhone;
    }

    public final long getMiddlePhoneMaxAudioNum() {
        return this.middlePhoneMaxAudioNum;
    }

    public final long getSuperLowPhone() {
        return this.superLowPhone;
    }

    public final long getSuperLowPhoneMaxAudioNum() {
        return this.superLowPhoneMaxAudioNum;
    }

    public int hashCode() {
        return (((((((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.superLowPhone) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.lowPhone)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.middlePhone)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.highPhone)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.superLowPhoneMaxAudioNum)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.lowPhoneMaxAudioNum)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.middlePhoneMaxAudioNum)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.highPhoneMaxAudioNum);
    }

    @NotNull
    public String toString() {
        return "PhoneConfigData(superLowPhone=" + this.superLowPhone + ", lowPhone=" + this.lowPhone + ", middlePhone=" + this.middlePhone + ", highPhone=" + this.highPhone + ", superLowPhoneMaxAudioNum=" + this.superLowPhoneMaxAudioNum + ", lowPhoneMaxAudioNum=" + this.lowPhoneMaxAudioNum + ", middlePhoneMaxAudioNum=" + this.middlePhoneMaxAudioNum + ", highPhoneMaxAudioNum=" + this.highPhoneMaxAudioNum + ')';
    }
}
