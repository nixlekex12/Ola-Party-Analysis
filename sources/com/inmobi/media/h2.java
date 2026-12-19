package com.inmobi.media;

import android.annotation.TargetApi;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoWcdma;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class h2 {

    @Nullable
    public String a;
    public int b;
    public int c;

    public h2() {
    }

    @TargetApi(18)
    public h2(@Nullable CellInfo r8, @NotNull String r9, @NotNull String r10, int r11) {
        Intrinsics.checkNotNullParameter(r9, "mcc");
        Intrinsics.checkNotNullParameter(r10, "mnc");
        if ((r8 instanceof CellInfoGsm) == false) goto L8;
        this.c = r11;
        CellInfoGsm r12 = (CellInfoGsm) r8;
        this.b = r12.getCellSignalStrength().getDbm();
        CellIdentityGsm r13 = r12.getCellIdentity();
        Intrinsics.checkNotNullExpressionValue(r13, "cellInfoGsm.cellIdentity");
        int r3 = r13.getLac();
        int r4 = r13.getCid();
        int r5 = -1;
    L5:
        String r14 = a(r9, r10, r3, r4, r5, Integer.MAX_VALUE);
    L6:
        this.a = r14;
        return;
    L8:
        if ((r8 instanceof CellInfoCdma) == false) goto L11;
        this.c = r11;
        CellInfoCdma r15 = (CellInfoCdma) r8;
        this.b = r15.getCellSignalStrength().getDbm();
        CellIdentityCdma r16 = r15.getCellIdentity();
        Intrinsics.checkNotNullExpressionValue(r16, "cellInfoCdma.cellIdentity");
        r14 = a(r9, r16.getSystemId(), r16.getNetworkId(), r16.getBasestationId());
        goto L6
    L11:
        if ((r8 instanceof CellInfoWcdma) == false) goto L14;
        this.c = r11;
        CellInfoWcdma r17 = (CellInfoWcdma) r8;
        this.b = r17.getCellSignalStrength().getDbm();
        CellIdentityWcdma r18 = r17.getCellIdentity();
        Intrinsics.checkNotNullExpressionValue(r18, "cellInfoUmts.cellIdentity");
        r3 = r18.getLac();
        r4 = r18.getCid();
        r5 = r18.getPsc();
        goto L5
    }

    @NotNull
    public final String a(@NotNull String r2, int r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "mcc");
        return r2 + '#' + r3 + '#' + r4 + '#' + r5;
    }

    @NotNull
    public final String a(@NotNull String r2, @NotNull String r3, int r4, int r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "mcc");
        Intrinsics.checkNotNullParameter(r3, "mnc");
        StringBuilder r0 = new StringBuilder();
        r0.append(r2);
        r0.append('#');
        r0.append(r3);
        r0.append('#');
        r0.append(r4);
        r0.append('#');
        r0.append(r5);
        r0.append('#');
        Object r8 = "";
        if (r6 != (-1)) goto L5;
        Object r9 = "";
    L6:
        r0.append(r9);
        r0.append('#');
        if (r7 == Integer.MAX_VALUE) goto L10;
        r8 = Integer.valueOf(r7);
    L10:
        r0.append(r8);
        return r0.toString();
    L5:
        r9 = Integer.valueOf(r6);
        goto L6
    }

    @NotNull
    public final JSONObject a() {
        JSONObject r0 = new JSONObject();
        r0.put("id", this.a);     // Catch: JSONException -> L8
        int r1 = this.b;     // Catch: JSONException -> L8
        if (r1 == Integer.MAX_VALUE) goto L6;
        r0.put("ss", r1);     // Catch: JSONException -> L8
    L6:
        r0.put("nt", this.c);     // Catch: JSONException -> L8
    L7:
        return r0;
    }
}
