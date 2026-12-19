package com.bytedance.sdk.openadsdk.multipro.Jd;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.mnm;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class vG implements com.bytedance.sdk.openadsdk.multipro.pvs {
    private Context pvs;

    public vG() {
    }

    private Context icD() {
        Context r0 = this.pvs;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return mnm.pvs();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public int pvs(@NonNull Uri r1, @Nullable ContentValues r2, @Nullable String r3, @Nullable String[] r4) {
        if (r2 != null) goto L5;
        return 0;
    L5:
        pvs(r1, r2);
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public int pvs(@NonNull Uri r4, @Nullable String r5, @Nullable String[] r6) {
        String[] r7 = r4.getPath().split("/");
        if (r7[2].equals("clean") == false) goto L6;
        icD.icD(icD(), r4.getQueryParameter("sp_file_name"));
        return 0;
    L6:
        String r8 = r7[3];
        if (icD.pvs(icD(), r4.getQueryParameter("sp_file_name"), r8) == false) goto L9;
        icD.icD(icD(), r4.getQueryParameter("sp_file_name"), r8);
    L9:
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public Cursor pvs(@NonNull Uri r4, @Nullable String[] r5, @Nullable String r6, @Nullable String[] r7, @Nullable String r8) {
        if (r4.getPath().split("/")[2].equals("get_all") == false) goto L26;
        Map<String, ?> r9 = icD.vG(icD(), r4.getQueryParameter("sp_file_name"));
        if (r9 == null) goto L35;
        MatrixCursor r10 = new MatrixCursor(new String[]{"cursor_name", "cursor_type", "cursor_value"});
        Iterator<String> r11 = r9.keySet().iterator();
    L8:
        if (r11.hasNext() == false) goto L25;
        String r12 = r11.next();
        Object[] r0 = new Object[3];
        r0[0] = r12;
        Object r13 = r9.get(r12);
        r0[2] = r13;
        if ((r13 instanceof Boolean) == false) goto L13;
        r0[1] = "boolean";
    L24:
        r10.addRow(r0);
        goto L8
    L13:
        if ((r13 instanceof String) == false) goto L16;
        r0[1] = "string";
        goto L24
    L16:
        if ((r13 instanceof Integer) == false) goto L19;
        r0[1] = "int";
        goto L24
    L19:
        if ((r13 instanceof Long) == false) goto L22;
        r0[1] = "long";
        goto L24
    L22:
        if ((r13 instanceof Float) == false) goto L24;
        r0[1] = "float";
        goto L24
    L25:
        return r10;
    L35:
        return null;
    L26:
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public Uri pvs(@NonNull Uri r5, @Nullable ContentValues r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        String r1 = r5.getPath().split("/")[3];
        Object r7 = r6.get("value");
        if (r7 == null) goto L8;
        icD.pvs(icD(), r5.getQueryParameter("sp_file_name"), r1, r7);
    L8:
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    @NonNull
    public String pvs() {
        return "t_sp";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public String pvs(@NonNull Uri r5) {
        String[] r0 = r5.getPath().split("/");
        String r1 = r0[2];
        String r2 = r0[3];
        if (r1.equals("contain") == false) goto L7;
        return String.valueOf(icD.pvs(mnm.pvs(), r5.getQueryParameter("sp_file_name"), r2));
    L7:
        return icD.pvs(icD(), r5.getQueryParameter("sp_file_name"), r2, r1);
    }
}
