package com.google.android.gms.common.util;

import android.database.CharArrayBuffer;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class DataUtils {
    public DataUtils() {
    }

    @KeepForSdk
    public static void copyStringToBuffer(@Nullable String r3, @NonNull CharArrayBuffer r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        r4.sizeCopied = 0;
        return;
    L6:
        char[] r0 = r4.data;
        if (r0 != null) goto L9;
    L12:
        r4.data = r3.toCharArray();
    L13:
        r4.sizeCopied = r3.length();
        return;
    L9:
        if (r0.length < r3.length()) goto L12;
        r3.getChars(0, r3.length(), r4.data, 0);
        goto L13
    }

    @NonNull
    @KeepForSdk
    public static byte[] loadImageBytes(@NonNull Bitmap r3) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        r3.compress(Bitmap.CompressFormat.JPEG, 100, r0);
        return r0.toByteArray();
    }
}
