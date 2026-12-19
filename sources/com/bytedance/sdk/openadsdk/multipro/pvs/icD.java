package com.bytedance.sdk.openadsdk.multipro.pvs;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.NB;
import com.bytedance.sdk.openadsdk.core.mnm;

/* JADX INFO: loaded from: classes2.dex */
public class icD implements com.bytedance.sdk.openadsdk.multipro.pvs {
    private static final Object icD = null;
    private Context pvs;

    static {
        icD = new Object();
    }

    public icD() {
    }

    private Context icD() {
        Context r0 = this.pvs;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return mnm.pvs();
    }

    private boolean icD(Uri r1) {
        if (r1 != null) goto L4;
        return true;
    L4:
        if (TextUtils.isEmpty(r1.getPath()) == true) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public int pvs(@NonNull Uri r5, @Nullable ContentValues r6, @Nullable String r7, @Nullable String[] r8) {
        Object r0 = icD;
        monitor-enter(r0);
    L22:
        th = move-exception;
        throw th;
    L5:
        if (icD(r5) == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L22
        return 0;
    L8:
        String[] r9 = r5.getPath().split("/");     // Catch: Throwable -> L22
        if (r9 != null) goto L11;
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L22
        return 0;
    L11:
        if (r9.length < 4) goto L20;
        String r1 = r9[2];     // Catch: Throwable -> L22
        String r10 = r9[3];     // Catch: Throwable -> L22
        if ("ttopensdk.db".equals(r1) == false) goto L18;
        int r11 = NB.pvs(icD()).pvs().pvs(r10, r6, r7, r8);     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        return r11;
    L18:
        monitor-exit(r0);
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public int pvs(@NonNull Uri r5, @Nullable String r6, @Nullable String[] r7) {
        Object r0 = icD;
        monitor-enter(r0);
    L22:
        th = move-exception;
        throw th;
    L5:
        if (icD(r5) == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L22
        return 0;
    L8:
        String[] r8 = r5.getPath().split("/");     // Catch: Throwable -> L22
        if (r8 != null) goto L11;
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L22
        return 0;
    L11:
        if (r8.length < 4) goto L20;
        String r1 = r8[2];     // Catch: Throwable -> L22
        String r9 = r8[3];     // Catch: Throwable -> L22
        if ("ttopensdk.db".equals(r1) == false) goto L18;
        int r10 = NB.pvs(icD()).pvs().pvs(r9, r6, r7);     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        return r10;
    L18:
        monitor-exit(r0);
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public Cursor pvs(@NonNull Uri r14, @Nullable String[] r15, @Nullable String r16, @Nullable String[] r17, @Nullable String r18) {
        Object r1 = icD;
        monitor-enter(r1);
    L22:
        th = move-exception;
        throw th;
    L5:
        if (icD(r14) == false) goto L8;
        monitor-exit(r1);     // Catch: Throwable -> L22
        return null;
    L8:
        String[] r0 = r14.getPath().split("/");     // Catch: Throwable -> L22
        if (r0 != null) goto L11;
    L20:
        monitor-exit(r1);     // Catch: Throwable -> L22
        return null;
    L11:
        if (r0.length < 4) goto L20;
        String r3 = r0[2];     // Catch: Throwable -> L22
        String r6 = r0[3];     // Catch: Throwable -> L22
        if ("ttopensdk.db".equals(r3) == false) goto L18;
        Cursor r2 = NB.pvs(icD()).pvs().pvs(r6, r15, r16, r17, null, null, r18);     // Catch: Throwable -> L22
        monitor-exit(r1);     // Catch: Throwable -> L22
        return r2;
    L18:
        monitor-exit(r1);
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public Uri pvs(@NonNull Uri r5, @Nullable ContentValues r6) {
        Object r0 = icD;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (icD(r5) == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L20
        return null;
    L8:
        String[] r7 = r5.getPath().split("/");     // Catch: Throwable -> L20
        if (r7 != null) goto L11;
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L20
        return null;
    L11:
        if (r7.length < 4) goto L18;
        String r1 = r7[2];     // Catch: Throwable -> L20
        String r8 = r7[3];     // Catch: Throwable -> L20
        if ("ttopensdk.db".equals(r1) == false) goto L16;
        NB.pvs(icD()).pvs().pvs(r8, null, r6);     // Catch: Throwable -> L20
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L20
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    @NonNull
    public String pvs() {
        return "t_db";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public String pvs(@NonNull Uri r6) {
        Object r0 = icD;
        monitor-enter(r0);
    L33:
        th = move-exception;
        throw th;
    L5:
        if (icD(r6) == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L33
        return null;
    L8:
        String[] r1 = r6.getPath().split("/");     // Catch: Throwable -> L33
        if (r1 != null) goto L11;
    L31:
        monitor-exit(r0);     // Catch: Throwable -> L33
        return null;
    L11:
        if (r1.length < 5) goto L31;
        String r3 = r1[2];     // Catch: Throwable -> L33
        String r2 = r1[4];     // Catch: Throwable -> L33
        if ("ttopensdk.db".equals(r3) == true) goto L16;
    L29:
        monitor-exit(r0);     // Catch: Throwable -> L33
        return null;
    L16:
        if ("execSQL".equals(r2) == false) goto L21;
        String r7 = r6.getQueryParameter("sql");     // Catch: Throwable -> L33
        if (TextUtils.isEmpty(r7) == true) goto L29;
        NB.pvs(icD()).pvs().pvs(Uri.decode(r7));     // Catch: Throwable -> L33
        goto L29
    L21:
        if ("transactionBegin".equals(r2) == false) goto L24;
        NB.pvs(icD()).pvs().icD();     // Catch: Throwable -> L33
        goto L29
    L24:
        if ("transactionSetSuccess".equals(r2) == false) goto L27;
        NB.pvs(icD()).pvs().vG();     // Catch: Throwable -> L33
        goto L29
    L27:
        if ("transactionEnd".equals(r2) == false) goto L29;
        NB.pvs(icD()).pvs().Jd();     // Catch: Throwable -> L33
        goto L29
    }
}
