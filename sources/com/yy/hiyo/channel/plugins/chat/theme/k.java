package com.yy.hiyo.channel.plugins.chat.theme;

import com.yy.pushsvc.BuildConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k {

    @NotNull
    public static final k a = null;

    static {
        a = new k();
    }

    private k() {
    }

    @NotNull
    public final String a(long r12) {
        long r0 = BuildConfig.VERSION_CODE;
        long r2 = r12 / r0;
        long r13 = r12 - (r0 * r2);
        long r1 = 60;
        long r4 = r13 / r1;
        long r14 = r13 % r1;
        if (r2 <= 0) goto L18;
        if (r2 >= 10) goto L7;
        StringBuilder r8 = new StringBuilder();
        r8.append('0');
        r8.append(r2);
        String r3 = r8.toString();
    L9:
        if (r4 >= 10) goto L11;
        StringBuilder r5 = new StringBuilder();
        r5.append('0');
        r5.append(r4);
        String r6 = r5.toString();
    L13:
        if (r14 >= 10) goto L15;
        StringBuilder r7 = new StringBuilder();
        r7.append('0');
        r7.append(r14);
        String r15 = r7.toString();
    L16:
        StringBuilder r16 = new StringBuilder();
        r16.append(r3);
        r16.append(':');
        r16.append(r6);
    L26:
        r16.append(':');
        r16.append(r15);
        return r16.toString();
    L15:
        r15 = String.valueOf(r14);
        goto L16
    L11:
        r6 = String.valueOf(r4);
        goto L13
    L7:
        r3 = String.valueOf(r2);
        goto L9
    L18:
        if (r4 >= 10) goto L20;
        StringBuilder r9 = new StringBuilder();
        r9.append('0');
        r9.append(r4);
        String r10 = r9.toString();
    L22:
        if (r14 >= 10) goto L24;
        StringBuilder r11 = new StringBuilder();
        r11.append('0');
        r11.append(r14);
        r15 = r11.toString();
    L25:
        r16 = new StringBuilder();
        r16.append(r10);
        goto L26
    L24:
        r15 = String.valueOf(r14);
        goto L25
    L20:
        r10 = String.valueOf(r4);
        goto L22
    }
}
