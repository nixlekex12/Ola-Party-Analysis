package com.vk.sdk.api.httpClient;

import android.util.Pair;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private final String a;
    private final File[] b;
    private String c;

    public e(File[] r5) {
        this.a = String.format(Locale.US, "Boundary(======VK_SDK_%d======)", new Object[]{Integer.valueOf(new Random().nextInt())});
        this.b = r5;
    }

    private String a() {
        return String.format("\r\n--%s--\r\n", new Object[]{this.a});
    }

    protected static String e(String r1) {
        String r2 = MimeTypeMap.getFileExtensionFromUrl(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(r2);
    }

    public long b() {
        long r0 = 0;
        int r2 = 0;
    L3:
        File[] r3 = this.b;
        if (r2 >= r3.length) goto L7;
        File r4 = r3[r2];
        r0 = (r0 + r4.length()) + ((long) d(r4, r2).length());
        r2 = r2 + 1;
        goto L3
    L7:
        return r0 + ((long) a().length());
    }

    public Pair<String, String> c() {
        return new Pair("Content-Type", String.format("multipart/form-data; boundary=%s", new Object[]{this.a}));
    }

    protected String d(File r7, int r8) {
        String r0 = this.c;
        if (r0 != null) goto L5;
    L7:
        String r9 = String.format(Locale.US, "file%d", new Object[]{Integer.valueOf(r8 + 1)});
    L9:
        return String.format("\r\n--%s\r\n", new Object[]{this.a}) + String.format("Content-Disposition: form-data; name=\"%s\"; filename=\"%s.%s\"\r\n", new Object[]{r9, r9, MimeTypeMap.getFileExtensionFromUrl(r7.getAbsolutePath())}) + String.format("Content-Type: %s\r\n\r\n", new Object[]{e(r7.getAbsolutePath())});
    L5:
        if (r0.equals("doc") == false) goto L7;
        r9 = "file";
        goto L9
    }

    public void f(OutputStream r7) throws IOException {
        int r1 = 0;
    L3:
        File[] r2 = this.b;
        if (r1 >= r2.length) goto L10;
        File r3 = r2[r1];
        r7.write(d(r3, r1).getBytes("UTF-8"));
        FileInputStream r4 = new FileInputStream(r3);
        byte[] r5 = new byte[2048];
    L6:
        int r6 = r4.read(r5);
        if (r6 == (-1)) goto L9;
        r7.write(r5, 0, r6);
        goto L6
    L9:
        r4.close();
        r1 = r1 + 1;
        goto L3
    L10:
        r7.write(a().getBytes("UTF-8"));
    }
}
