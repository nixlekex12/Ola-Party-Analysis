package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class ViewUtils {
    private ViewUtils() {
    }

    @Nullable
    @KeepForSdk
    public static String getXmlAttributeString(@NonNull String r2, @NonNull String r3, @NonNull Context r4, @NonNull AttributeSet r5, boolean r6, boolean r7, @NonNull String r8) {
        if (r5 != null) goto L4;
        String r9 = null;
    L5:
        if (r9 != null) goto L7;
    L17:
        if (r7 == false) goto L20;
        if (r9 != null) goto L20;
        Log.w(r8, "Required XML attribute \"" + r3 + "\" missing");
    L20:
        return r9;
    L7:
        if (r9.startsWith("@string/") == false) goto L17;
        if (r6 == false) goto L17;
        String r10 = r9.substring(8);
        String r11 = r4.getPackageName();
        TypedValue r0 = new TypedValue();
        r4.getResources().getValue(r11 + ":string/" + r10, r0, true);     // Catch: Resources.NotFoundException -> L12
    L13:
        CharSequence r12 = r0.string;
        if (r12 == null) goto L16;
        r9 = r12.toString();
        goto L17
    L16:
        Log.w(r8, "Resource " + r3 + " was not a string: " + r0.toString());
    L12:
        Log.w(r8, "Could not find resource for " + r3 + ": " + r9);
        goto L13
    L4:
        r9 = r5.getAttributeValue(r2, r3);
        goto L5
    }
}
