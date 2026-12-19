package com.applovin.impl.mediation;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;

/* JADX INFO: loaded from: classes.dex */
public class MaxNetworkResponseInfoImpl implements MaxNetworkResponseInfo {
    private final MaxNetworkResponseInfo.AdLoadState a;
    private final MaxMediatedNetworkInfo b;
    private final Bundle c;
    private final boolean d;
    private final long e;
    private final String f;
    private final MaxError g;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[MaxNetworkResponseInfo.AdLoadState.values().length];
            a = r0;
            r0[MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[MaxNetworkResponseInfo.AdLoadState.AD_LOADED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public MaxNetworkResponseInfoImpl(MaxNetworkResponseInfo.AdLoadState r1, MaxMediatedNetworkInfo r2, Bundle r3, boolean r4, long r5, String r7, @Nullable MaxError r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r7;
        this.g = r8;
    }

    protected boolean canEqual(Object r1) {
        return r1 instanceof MaxNetworkResponseInfoImpl;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof MaxNetworkResponseInfoImpl) == true) goto L8;
        return false;
    L8:
        MaxNetworkResponseInfoImpl r9 = (MaxNetworkResponseInfoImpl) r8;
        if (r9.canEqual(this) == true) goto L12;
        return false;
    L12:
        if (isBidding() == r9.isBidding()) goto L15;
        return false;
    L15:
        if (getLatencyMillis() == r9.getLatencyMillis()) goto L17;
        return false;
    L17:
        MaxNetworkResponseInfo.AdLoadState r1 = getAdLoadState();
        MaxNetworkResponseInfo.AdLoadState r3 = r9.getAdLoadState();
        if (r1 != null) goto L22;
        if (r3 != null) goto L23;
    L24:
        MaxMediatedNetworkInfo r2 = getMediatedNetwork();
        MaxMediatedNetworkInfo r4 = r9.getMediatedNetwork();
        if (r2 != null) goto L29;
        if (r4 != null) goto L30;
    L31:
        Bundle r5 = getCredentials();
        Bundle r6 = r9.getCredentials();
        if (r5 != null) goto L36;
        if (r6 != null) goto L37;
    L38:
        String r7 = getBCode();
        String r10 = r9.getBCode();
        if (r7 != null) goto L43;
        if (r10 != null) goto L44;
    L45:
        MaxError r11 = getError();
        MaxError r12 = r9.getError();
        if (r11 != null) goto L50;
        if (r12 != null) goto L51;
    L52:
        return true;
    L51:
        return false;
    L50:
        if (r11.equals(r12) == true) goto L52;
    L44:
        return false;
    L43:
        if (r7.equals(r10) == true) goto L45;
    L37:
        return false;
    L36:
        if (r5.equals(r6) == true) goto L38;
    L30:
        return false;
    L29:
        if (r2.equals(r4) == true) goto L31;
    L23:
        return false;
    L22:
        if (r1.equals(r3) == true) goto L24;
        goto L23
    }

    @Override // com.applovin.mediation.MaxNetworkResponseInfo
    public MaxNetworkResponseInfo.AdLoadState getAdLoadState() {
        return this.a;
    }

    public String getBCode() {
        return this.f;
    }

    @Override // com.applovin.mediation.MaxNetworkResponseInfo
    public Bundle getCredentials() {
        return this.c;
    }

    @Override // com.applovin.mediation.MaxNetworkResponseInfo
    @Nullable
    public MaxError getError() {
        return this.g;
    }

    @Override // com.applovin.mediation.MaxNetworkResponseInfo
    public long getLatencyMillis() {
        return this.e;
    }

    @Override // com.applovin.mediation.MaxNetworkResponseInfo
    public MaxMediatedNetworkInfo getMediatedNetwork() {
        return this.b;
    }

    public int hashCode() {
        if (isBidding() == false) goto L5;
        int r0 = 79;
    L6:
        long r1 = getLatencyMillis();
        int r2 = ((r0 + 59) * 59) + ((int) (r1 ^ (r1 >>> 32)));
        MaxNetworkResponseInfo.AdLoadState r3 = getAdLoadState();
        int r4 = r2 * 59;
        int r5 = 43;
        if (r3 != null) goto L9;
        int r6 = 43;
    L10:
        int r7 = r4 + r6;
        MaxMediatedNetworkInfo r8 = getMediatedNetwork();
        int r9 = r7 * 59;
        if (r8 != null) goto L13;
        int r10 = 43;
    L14:
        int r11 = r9 + r10;
        Bundle r12 = getCredentials();
        int r13 = r11 * 59;
        if (r12 != null) goto L17;
        int r14 = 43;
    L18:
        int r15 = r13 + r14;
        String r16 = getBCode();
        int r17 = r15 * 59;
        if (r16 != null) goto L21;
        int r18 = 43;
    L22:
        int r19 = r17 + r18;
        MaxError r20 = getError();
        int r21 = r19 * 59;
        if (r20 == null) goto L27;
        r5 = r20.hashCode();
    L27:
        return r21 + r5;
    L21:
        r18 = r16.hashCode();
        goto L22
    L17:
        r14 = r12.hashCode();
        goto L18
    L13:
        r10 = r8.hashCode();
        goto L14
    L9:
        r6 = r3.hashCode();
        goto L10
    L5:
        r0 = 97;
        goto L6
    }

    @Override // com.applovin.mediation.MaxNetworkResponseInfo
    public boolean isBidding() {
        return this.d;
    }

    @NonNull
    public String toString() {
        StringBuilder r0 = new StringBuilder("MaxResponseInfo{adLoadState=" + this.a + ", mediatedNetwork=" + this.b + ", credentials=" + this.c + ", isBidding=" + this.d);
        int r1 = a.a[this.a.ordinal()];
        if (r1 != 1) goto L5;
        r0.append(", error=");
        r0.append(this.g);
    L8:
        r0.append(", latencyMillis=");
        r0.append(this.e);
    L9:
        r0.append("}");
        return r0.toString();
    L5:
        if (r1 == 2) goto L8;
        goto L8
    }
}
