package com.yy.voice.yyvoicemanager.yyvoicesdk.watchers.utils;

import com.yy.hiyo.voice.base.bean.i;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.videoarea.VideoPositionWrapper;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @NotNull
    public final VideoPositionWrapper a(@Nullable i r9) {
        if (r9 == null) goto L5;
        Long r0 = Long.valueOf(r9.d());
    L6:
        if (r0 == null) goto L8;
        String r1 = String.valueOf(r9.d());
    L9:
        String r2 = r1;
        if (r9 == null) goto L12;
        int r3 = r9.f();
    L13:
        if (r9 == null) goto L15;
        int r4 = r9.g();
    L16:
        if (r9 == null) goto L18;
        int r5 = r9.e();
    L19:
        if (r9 == null) goto L21;
        int r6 = r9.a();
    L22:
        if (r9 == null) goto L24;
        int r7 = r9.c();
    L26:
        return new VideoPositionWrapper(r2, r3, r4, r5, r6, r7);
    L24:
        r7 = 0;
        goto L26
    L21:
        r6 = 0;
        goto L22
    L18:
        r5 = 0;
        goto L19
    L15:
        r4 = 0;
        goto L16
    L12:
        r3 = 0;
        goto L13
    L8:
        r1 = "0";
        goto L9
    L5:
        r0 = null;
        goto L6
    }
}
