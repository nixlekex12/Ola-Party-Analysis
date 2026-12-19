package com.yy.base.utils;

import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class q {
    static {
    }

    public static ExifInterface a(String r1) throws IOException {
        if (r1 == null) goto L6;
        return new ExifInterface(r1);
    L6:
        throw new NullPointerException("filename should not be null");
    }
}
