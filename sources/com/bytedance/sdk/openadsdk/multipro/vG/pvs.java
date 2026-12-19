package com.bytedance.sdk.openadsdk.multipro.vG;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.sUS.pvs.sUS;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.multipro.Jd;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class pvs implements com.bytedance.sdk.openadsdk.multipro.pvs {
    public pvs() {
    }

    private static sUS Jd() {
        if (mnm.pvs() == null) goto L6;
        return com.bytedance.sdk.openadsdk.multipro.pvs.pvs.pvs(mnm.pvs());
    L6:
        return null;
    L11:
        return null;
    }

    private static String NB() {
        return Jd.icD + "/t_frequent/";
    }

    public static boolean icD() {
        if (mnm.pvs() != null) goto L11;
        return false;
    L11:
        sUS r0 = Jd();     // Catch: Throwable -> L10
        if (r0 == null) goto L9;
        return "true".equals(r0.pvs(Uri.parse(NB() + "isSilent")));
    L9:
        return false;
    }

    public static boolean pvs(String r4) {
        if (mnm.pvs() != null) goto L11;
        return false;
    L11:
        sUS r0 = Jd();     // Catch: Throwable -> L10
        if (r0 == null) goto L9;
        return "true".equals(r0.pvs(Uri.parse(NB() + "checkFrequency?rit=" + r4)));
    L9:
        return false;
    }

    public static String vG() {
        if (mnm.pvs() != null) goto L11;
        return null;
    L11:
        sUS r0 = Jd();     // Catch: Throwable -> L10
        if (r0 == null) goto L9;
        return r0.pvs(Uri.parse(NB() + "maxRit"));
    L9:
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public int pvs(@NonNull Uri r1, @Nullable ContentValues r2, @Nullable String r3, @Nullable String[] r4) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public int pvs(@NonNull Uri r1, @Nullable String r2, @Nullable String[] r3) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public Cursor pvs(@NonNull Uri r1, @Nullable String[] r2, @Nullable String r3, @Nullable String[] r4, @Nullable String r5) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public Uri pvs(@NonNull Uri r1, @Nullable ContentValues r2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    @NonNull
    public String pvs() {
        return "t_frequent";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public String pvs(@NonNull Uri r5) {
        Objects.toString(r5);
        String r0 = r5.getPath().split("/")[2];
        if ("checkFrequency".equals(r0) == false) goto L9;
        String r6 = r5.getQueryParameter("rit");
        if (com.bytedance.sdk.openadsdk.core.Jd.pvs.pvs().pvs(r6) == false) goto L7;
        return "true";
    L7:
        return "false";
    L9:
        if ("isSilent".equals(r0) == false) goto L15;
        if (com.bytedance.sdk.openadsdk.core.Jd.pvs.pvs().icD() == false) goto L13;
        return "true";
    L13:
        return "false";
    L15:
        if ("maxRit".equals(r0) == true) goto L17;
        return null;
    L17:
        return com.bytedance.sdk.openadsdk.core.Jd.pvs.pvs().vG();
    }
}
