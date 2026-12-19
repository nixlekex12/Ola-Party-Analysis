package com.linecorp.linesdk.auth;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.linecorp.linesdk.LineApiError;
import com.linecorp.linesdk.LineApiResponseCode;
import com.linecorp.linesdk.a.c;
import com.linecorp.linesdk.auth.internal.LineAuthenticationActivity;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    @NonNull
    public static Intent a(@NonNull Context r1, @NonNull LineAuthenticationConfig r2, @NonNull List<String> r3) {
        if (r2.isEncryptorPreparationDisabled() == true) goto L6;
        c.b(r1);
    L6:
        return LineAuthenticationActivity.a(r1, r2, r3);
    }

    @NonNull
    public static Intent b(@NonNull Context r1, @NonNull String r2) {
        return a(r1, new LineAuthenticationConfig.b(r2).f(), Collections.emptyList());
    }

    @NonNull
    public static LineLoginResult c(@Nullable Intent r3) {
        if (r3 != null) goto L6;
        return new LineLoginResult(LineApiResponseCode.INTERNAL_ERROR, new LineApiError("Callback intent is null"));
    L6:
        return LineAuthenticationActivity.b(r3);
    }
}
