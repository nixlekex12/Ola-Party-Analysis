package com.apm.insight;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.l.l;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class b implements ICrashCallback, IOOMCallback {
    private IOOMCallback a;
    private ICrashCallback b;
    private String c;

    public b(String r1, ICrashCallback r2) {
        this.c = r1;
        this.b = r2;
    }

    public b(String r1, IOOMCallback r2) {
        this.c = r1;
        this.a = r2;
    }

    public void a(@NonNull CrashType r2, @Nullable String r3, @Nullable String r4, String r5) {
        if (this.b != null) goto L5;
        return;
    L5:
        h r0 = h.a(this.c);
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.a(r5, r4) == false) goto L12;
        this.b.onCrash(r2, r3, null);
        return;
    }

    public void a(@NonNull CrashType r5, @Nullable String r6, @Nullable Thread r7, JSONArray r8) {
        if (this.b != null) goto L5;
        return;
    L5:
        if (r8 == null) goto L13;
        int r0 = 0;
    L8:
        if (r0 >= r8.length()) goto L17;
        if (TextUtils.equals(l.b(r8.optJSONObject(r0), new String[]{"header", "aid"}), this.c) == false) goto L12;
        this.b.onCrash(r5, r6, r7);
    L12:
        r0 = r0 + 1;
        goto L8
    L17:
        return;
    }

    public void a(@NonNull CrashType r9, @Nullable Throwable r10, @Nullable Thread r11, long r12, JSONArray r14) {
        if (this.a != null) goto L5;
        return;
    L5:
        if (r14 == null) goto L13;
        int r0 = 0;
    L8:
        if (r0 >= r14.length()) goto L17;
        if (TextUtils.equals(l.b(r14.optJSONObject(r0), new String[]{"header", "aid"}), this.c) == false) goto L12;
        this.a.onCrash(r9, r10, r11, r12);
    L12:
        r0 = r0 + 1;
        goto L8
    L17:
        return;
    }

    @Override // com.apm.insight.ICrashCallback
    public void onCrash(@NonNull CrashType r1, @Nullable String r2, @Nullable Thread r3) {
    }

    @Override // com.apm.insight.IOOMCallback
    public void onCrash(@NonNull CrashType r1, @Nullable Throwable r2, @Nullable Thread r3, long r4) {
    }
}
