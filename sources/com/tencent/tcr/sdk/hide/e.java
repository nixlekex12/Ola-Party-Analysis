package com.tencent.tcr.sdk.hide;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tencent.tcr.sdk.api.TcrLogger;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes4.dex */
public class e implements com.tencent.component.utils.d.b {
    public TcrLogger a;
    public int b;
    public boolean c;

    public e() {
    }

    public static void a(int r2, String r3, @NonNull String r4) {
        if (r4.length() <= 4000) goto L6;
        a(r2, r3, r4.substring(4000));
        return;
    }

    @Override // com.tencent.component.utils.d.b
    public void flush() {
        SimpleDateFormat r0 = d.h;
        d r1 = d.c.a;
        r1.c.post(new c(r1));
    }

    @Override // com.tencent.component.utils.d.b
    @SuppressLint({"LogTagMismatch"})
    public void println(int r4, String r5, String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return;
    L5:
        String r7 = "[TCR]" + r5;
        if (this.a == null) goto L10;
        if (this.c == true) goto L10;
    L12:
        TcrLogger r0 = this.a;
        if (r0 != null) goto L15;
        return;
    L15:
        if (r4 != 2) goto L17;
        r0.v(r7, r6);
        return;
    L17:
        if (r4 != 3) goto L19;
        r0.d(r7, r6);
        return;
    L19:
        if (r4 != 4) goto L21;
        r0.i(r7, r6);
        return;
    L21:
        if (r4 != 5) goto L23;
        r0.w(r7, r6);
        return;
    L23:
        if (r4 != 6) goto L36;
        r0.e(r7, r6);
        return;
    L36:
        return;
    L10:
        if (this.b > r4) goto L12;
        a(r4, r7, r6);
        SimpleDateFormat r1 = d.h;
        d r2 = d.c.a;
        r2.c.post(new b(r2, r4, r7, r6));
        goto L12
    }
}
