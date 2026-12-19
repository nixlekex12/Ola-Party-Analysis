package com.mcxiaoke.packer.common;

import com.mcxiaoke.packer.support.walle.d;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static Map<String, String> a(String r7) {
        if (r7 != null) goto L4;
        return null;
    L4:
        if (r7.length() == 0) goto L18;
        HashMap r0 = new HashMap();
        String[] r8 = r7.split("∙");
        int r1 = r8.length;
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L12;
        String[] r4 = r8[r3].split("∘");
        if (r4.length != 2) goto L11;
        r0.put(r4[0], r4[1]);
    L11:
        r3 = r3 + 1;
        goto L7
    L12:
        return r0;
    L18:
        return null;
    }

    public static byte[] b(File r0, int r1) throws IOException {
        return d(r0, r1);
    }

    public static String c(File r2) throws IOException {
        return f(r2, "CHANNEL", 2054712097);
    }

    static byte[] d(File r2, int r3) throws IOException {
        ByteBuffer r4 = d.a(r2, r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        byte[] r0 = "Packer Ng Sig V2".getBytes("UTF-8");
        byte[] r1 = new byte[r0.length];
        r4.get(r1);
        if (Arrays.equals(r0, r1) == false) goto L12;
        int r5 = r4.getInt();
        if (r5 <= 0) goto L12;
        byte[] r6 = new byte[r5];
        r4.get(r6);
        if (r4.getInt() != r5) goto L12;
        return r6;
    L12:
        return null;
    }

    public static String e(File r1, int r2) throws IOException {
        byte[] r3 = b(r1, r2);
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.length != 0) goto L8;
        return null;
    L8:
        return new String(r3, "UTF-8");
    }

    static String f(File r0, String r1, int r2) throws IOException {
        Map<String, String> r3 = g(r0, r2);
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.isEmpty() == false) goto L8;
        return null;
    L8:
        return r3.get(r1);
    }

    public static Map<String, String> g(File r0, int r1) throws IOException {
        return a(e(r0, r1));
    }
}
