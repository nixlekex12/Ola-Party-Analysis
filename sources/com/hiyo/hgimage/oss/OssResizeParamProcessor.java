package com.hiyo.hgimage.oss;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import kotlin.k;
import kotlin.text.Regex;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class OssResizeParamProcessor implements com.hiyo.hgimage.oss.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final j<Regex> d = null;
    private final int a;
    private final int b;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final Regex a() {
            return (Regex) OssResizeParamProcessor.b().getValue();
        }

        public final boolean b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            return a().matches(r2);
        }

        @NotNull
        public final OssResizeParamProcessor c(@NotNull String r12) {
            Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.MessageBody.PARAM);
            Iterator r13 = h.J0(r12, new String[]{","}, false, 0, 6, null).iterator();     // Catch: Exception -> L15
            int r1 = -1;
            int r2 = -1;
        L5:
            if (r13.hasNext() == false) goto L13;
            String r4 = (String) r13.next();     // Catch: Exception -> L15
            if (h.U(r4, "w_", false, 2, null) == true) goto L9;
            if (h.U(r4, "h_", false, 2, null) == false) goto L5;
            r2 = Integer.parseInt((String) h.J0(r4, new String[]{"_"}, false, 0, 6, null).get(1));     // Catch: Exception -> L15
            goto L5
        L9:
            r1 = Integer.parseInt((String) h.J0(r4, new String[]{"_"}, false, 0, 6, null).get(1));     // Catch: Exception -> L15
            goto L5
        L13:
            return new OssResizeParamProcessor(r1, r2);
        L16:
            return new OssResizeParamProcessor(-1, -1);
        }
    }

    static {
        c = new a(null);
        d = k.b(OssResizeParamProcessor$Companion$MATCH_RULE$2.INSTANCE);
    }

    public OssResizeParamProcessor(int r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    public static final /* synthetic */ j b() {
        return d;
    }

    @Override // com.hiyo.hgimage.oss.a
    public void a(@NotNull StringBuilder r8) {
        Intrinsics.checkNotNullParameter(r8, "stringBuilder");
        int r0 = this.a;
        if (r0 <= 0) goto L9;
        int r5 = this.b;
        if (r5 <= 0) goto L9;
        if (r0 == Integer.MIN_VALUE) goto L9;
        if (r5 == Integer.MIN_VALUE) goto L9;
        d0 r4 = d0.a;
        String r1 = String.format(Locale.ENGLISH, "/resize,w_%d,h_%d", Arrays.copyOf(new Object[]{Integer.valueOf(r0), Integer.valueOf(this.b)}, 2));
    L13:
        Intrinsics.checkNotNullExpressionValue(r1, "format(locale, format, *args)");
        r8.append(r1);
        return;
    L9:
        if (r0 > 0) goto L11;
    L14:
        int r6 = this.b;
        if (r6 <= 0) goto L19;
        if (r0 != Integer.MIN_VALUE) goto L20;
        d0 r2 = d0.a;
        r1 = String.format(Locale.ENGLISH, "/resize,h_%d", Arrays.copyOf(new Object[]{Integer.valueOf(r6)}, 1));
        goto L13
    L20:
        return;
    L19:
        return;
    L11:
        if (this.b != Integer.MIN_VALUE) goto L14;
        d0 r7 = d0.a;
        r1 = String.format(Locale.ENGLISH, "/resize,w_%d", Arrays.copyOf(new Object[]{Integer.valueOf(r0)}, 1));
        goto L13
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.a;
    }
}
