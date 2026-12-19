package com.hiyo.hgimage.oss;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import java.util.Locale;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.k;
import kotlin.text.Regex;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class OssQualityParamProcessor implements com.hiyo.hgimage.oss.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final j<Regex> c = null;
    private final int a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final Regex a() {
            return (Regex) OssQualityParamProcessor.b().getValue();
        }

        public final boolean b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            return a().matches(r2);
        }

        @NotNull
        public final OssQualityParamProcessor c(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
            int r4 = Integer.parseInt(h.z0(r3, 0, 10).toString());     // Catch: Exception -> L5
        L7:
            return new OssQualityParamProcessor(r4);
        L5:
            r4 = -1;
            goto L7
        }
    }

    static {
        b = new a(null);
        c = k.b(OssQualityParamProcessor$Companion$MATCH_RULE$2.INSTANCE);
    }

    public OssQualityParamProcessor(int r1) {
        this.a = r1;
    }

    public static final /* synthetic */ j b() {
        return c;
    }

    @Override // com.hiyo.hgimage.oss.a
    public void a(@NotNull StringBuilder r6) {
        Intrinsics.checkNotNullParameter(r6, "stringBuilder");
        int r0 = this.a;
        if (1 <= r0) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == false) goto L11;
        d0 r4 = d0.a;
        String r1 = String.format(Locale.ENGLISH, "/quality,Q_%d", Arrays.copyOf(new Object[]{Integer.valueOf(r0)}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "format(locale, format, *args)");
        r6.append(r1);
        return;
    L11:
        return;
    L5:
        if (r0 >= 101) goto L7;
        r3 = true;
        goto L8
    }
}
