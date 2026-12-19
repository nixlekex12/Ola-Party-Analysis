package com.linecorp.linesdk.auth.internal;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.StringTokenizer;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
final class b {
    final int a;
    final int b;
    final int c;

    public b(int r1, int r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Nullable
    public static b a(@NonNull Context r4) {
        String r5 = r4.getPackageManager().getPackageInfo("jp.naver.line.android", TJ.FLAG_FORCESSE3).versionName;
        if (TextUtils.isEmpty(r5) == false) goto L7;
        return null;
    L7:
        StringTokenizer r1 = new StringTokenizer(r5, ".");
        return new b(Integer.parseInt(r1.nextToken()), Integer.parseInt(r1.nextToken()), Integer.parseInt(r1.nextToken()));
    L9:
        return null;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L20:
        return false;
    L8:
        if (b.class != r5.getClass()) goto L20;
        b r6 = (b) r5;
        if (this.a == r6.a) goto L14;
        return false;
    L14:
        if (this.b == r6.b) goto L17;
        return false;
    L17:
        if (this.c == r6.c) goto L19;
        return false;
    L19:
        return true;
    }

    public final int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c;
    }
}
