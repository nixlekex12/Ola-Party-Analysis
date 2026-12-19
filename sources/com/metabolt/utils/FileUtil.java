package com.metabolt.utils;

import android.content.res.AssetManager;
import com.metabolt.log.MetaBoltLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public final class FileUtil {
    public FileUtil() {
    }

    public static boolean copyAsset(AssetManager r0, String r1, String r2) {
        InputStream r3 = r0.open(r1);     // Catch: Exception -> L5
        new File(r2).createNewFile();     // Catch: Exception -> L5
        FileOutputStream r4 = new FileOutputStream(r2);     // Catch: Exception -> L5
        copyFile(r3, r4);     // Catch: Exception -> L5
        r3.close();     // Catch: Exception -> L5
        r4.flush();     // Catch: Exception -> L5
        r4.close();     // Catch: Exception -> L5
        return true;
    L5:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public static void copyFile(InputStream r3, OutputStream r4) throws IOException {
        byte[] r0 = new byte[Segment.SHARE_MINIMUM];
    L3:
        int r1 = r3.read(r0);
        if (r1 == (-1)) goto L6;
        r4.write(r0, 0, r1);
        goto L3
    }

    public static String getContentFromFile(String r3) {
        StringBuilder r0 = new StringBuilder();
        FileInputStream r1 = new FileInputStream(r3);     // Catch: Exception -> L9
        BufferedReader r4 = new BufferedReader(new InputStreamReader(r1));     // Catch: Exception -> L9
    L4:
        String r2 = r4.readLine();     // Catch: Exception -> L9
        if (r2 == null) goto L7;
        r0.append(r2);     // Catch: Exception -> L9
        goto L4
    L7:
        r1.close();     // Catch: Exception -> L9
        r4.close();     // Catch: Exception -> L9
    L12:
        return r0.toString();
    L9:
        e = move-exception;
        MetaBoltLog.error("FileUtil", e.toString());
        goto L12
    }

    public static boolean isFileExist(String r1) {
        return new File(r1).exists();
    }
}
