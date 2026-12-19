package com.hago.kmmbase;

import android.util.Base64;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public static /* synthetic */ String b(a r0, String r1, Base64Mode r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = Base64Mode.DEFAULT;
    L6:
        return r0.a(r1, r2);
    }

    public static /* synthetic */ String d(a r0, String r1, Base64Mode r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = Base64Mode.DEFAULT;
    L6:
        return r0.c(r1, r2);
    }

    @NotNull
    public final String a(@NotNull String r2, @NotNull Base64Mode r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "mode");
        byte[] r4 = Base64.decode(r2, b.a(r3));
        Intrinsics.checkNotNullExpressionValue(r4, "decode(data, mode.toFlag())");
        return new String(r4, kotlin.text.b.b);
    }

    @NotNull
    public final String c(@NotNull String r2, @NotNull Base64Mode r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "mode");
        byte[] r4 = r2.getBytes(kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).getBytes(charset)");
        String r5 = Base64.encodeToString(r4, b.a(r3));
        Intrinsics.checkNotNullExpressionValue(r5, "encodeToString(data.toByteArray(), mode.toFlag())");
        return r5;
    }

    @NotNull
    public final String e() {
        String r0 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r0, "randomUUID().toString()");
        return r0;
    }

    @NotNull
    public final String f() {
        return "ANDROID";
    }
}
