package com.inmobi.media;

import android.webkit.WebResourceResponse;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.InputStream;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class r2 {
    public static final int a(float r1) {
        return (int) (r1 / w3.a.b());
    L4:
        return 0;
    }

    public static final int a(int r2) {
        return (int) (r2 / w3.a.b());
    L9:
        return r2;
    }

    public static final long a(long r2) {
        return r2 / ((long) 1048576);
    }

    @NotNull
    public static final WebResourceResponse a(@NotNull InputStream r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "mimeType");
        Map r6 = kotlin.collections.j0.e(kotlin.o.a("Access-Control-Allow-Origin", "*"));
        if (u3.y() == false) goto L6;
        return new WebResourceResponse(r9, "UTF-8", CrashConfig.DEFAULT_MAX_NO_OF_LINES, "OK", r6, r8);
    L6:
        return new WebResourceResponse(r9, "UTF-8", r8);
    }

    public static final boolean a(@Nullable String r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        if (r1.length() <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    public static final boolean a(@NotNull JSONArray r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.length() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean a(@Nullable JSONObject r0) {
        if (r0 != null) goto L4;
    L6:
        return false;
    L4:
        if (r0.length() <= 0) goto L6;
        return true;
    }

    public static final boolean b(@Nullable JSONArray r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (a(r0) == true) goto L7;
        return false;
    }
}
