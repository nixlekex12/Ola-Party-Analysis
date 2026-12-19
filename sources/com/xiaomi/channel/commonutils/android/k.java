package com.xiaomi.channel.commonutils.android;

import android.text.TextUtils;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class k {

    public static class a {
        private final String a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final StringBuilder f18a;
        private final String b;

        public a() {
            this(":", ",");
        }

        public a(String r2, String r3) {
            this.f18a = new StringBuilder();
            this.a = r2;
            this.b = r3;
        }

        public a a(String r3, Object r4) {
            if (TextUtils.isEmpty(r3) == false) goto L5;
        L8:
            return this;
        L5:
            if (this.f18a.length() <= 0) goto L7;
            this.f18a.append(this.b);
        L7:
            StringBuilder r0 = this.f18a;
            r0.append(r3);
            r0.append(this.a);
            r0.append(r4);
            goto L8
        }

        public String toString() {
            return this.f18a.toString();
        }
    }

    public static int a(String r1, int r2) {
        if (TextUtils.isEmpty(r1) == true) goto L9;
        return Integer.parseInt(r1);
    L10:
        return r2;
    L9:
        return r2;
    }

    public static boolean a(Collection<?> r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.isEmpty() == true) goto L7;
        return false;
    }

    public static int b(String r1, int r2) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return r2;
    L5:
        return ((r1.hashCode() / 10) * 10) + r2;
    }
}
