package com.ycloud.mediacodec.utils;

import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class Files {
    public Files() {
    }

    public ParcelFileDescriptor openFile(Uri r3, String r4) throws FileNotFoundException {
        File r0 = Environment.getExternalStorageDirectory();
        r0.mkdirs();
        File r1 = new File(r0, r3.getEncodedPath());
        Log.e("H3c", "opeFile:" + r1);
        if (r4.contains("w") == false) goto L10;
        int r5 = 536870912;
        if (r1.exists() == true) goto L12;
        r1.createNewFile();     // Catch: IOException -> L8
    L8:
        e = move-exception;
        e.printStackTrace();
    L12:
        if (r4.contains("r") == false) goto L15;
        r5 = r5 | 268435456;
    L15:
        if (r4.contains("+") == false) goto L18;
        r5 = r5 | 33554432;
    L18:
        return ParcelFileDescriptor.open(r1, r5);
    L10:
        r5 = 0;
        goto L12
    }
}
