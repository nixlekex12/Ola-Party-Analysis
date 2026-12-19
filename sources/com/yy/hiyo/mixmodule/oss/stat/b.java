package com.yy.hiyo.mixmodule.oss.stat;

import com.yy.yylite.commonbase.hiido.i;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    public static void a(int r13, String r14, String r15, long r16, long r18, String r20, long r21, boolean r23, String r24) {
        c.a(r13, r14, 0, r15, r16, r18, r20, r21, 3, r23);
        HashMap r0 = new HashMap(1);
        r0.put("oss_ab", r24);
        i.J("OSS/goog", r16, String.valueOf(r13), r0);
    }
}
