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
public final class OssCircleParamProcessor implements com.hiyo.hgimage.oss.a {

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
            return (Regex) OssCircleParamProcessor.b().getValue();
        }

        public final boolean b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            return a().matches(r2);
        }

        @NotNull
        public final OssCircleParamProcessor c(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
            int r4 = Integer.parseInt(h.z0(r3, 0, 9).toString());     // Catch: Exception -> L5
        L7:
            return new OssCircleParamProcessor(r4);
        L5:
            r4 = -1;
            goto L7
        }
    }

    static {
        b = new a(null);
        c = k.b(OssCircleParamProcessor$Companion$MATCH_RULE$2.INSTANCE);
    }

    public OssCircleParamProcessor(int r1) {
        this.a = r1;
    }

    public static final /* synthetic */ j b() {
        return c;
    }

    @Override // com.hiyo.hgimage.oss.a
    public void a(@NotNull StringBuilder r6) {
        Intrinsics.checkNotNullParameter(r6, "stringBuilder");
        int r0 = this.a;
        if (r0 == (-1)) goto L6;
        d0 r1 = d0.a;
        String r2 = String.format(Locale.ENGLISH, "/circle,r_%d", Arrays.copyOf(new Object[]{Integer.valueOf(r0)}, 1));
        Intrinsics.checkNotNullExpressionValue(r2, "format(locale, format, *args)");
        r6.append(r2);
        return;
    }
}
