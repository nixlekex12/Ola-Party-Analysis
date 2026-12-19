package com.facebook.ads.internal.bridge.fbsdk;

import android.annotation.SuppressLint;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class FBLoginASID {
    public FBLoginASID() {
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static String getFBLoginASID() {
        Object r2 = Class.forName("com.facebook.AccessToken").getDeclaredMethod("getCurrentAccessToken", new Class[0]).invoke(null, new Object[0]);     // Catch: Throwable -> L8
        if (r2 == null) goto L7;
        return (String) Class.forName("com.facebook.AccessToken").getDeclaredMethod("getUserId", new Class[0]).invoke(r2, new Object[0]);
    L7:
        return null;
    }
}
