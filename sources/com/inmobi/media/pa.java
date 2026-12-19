package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class pa {

    @NotNull
    public static final pa a = null;

    static {
        a = new pa();
    }

    public pa() {
    }

    public static final void a(AdConfig.OmidConfig r9, int r10, ea r11, int r12) {
        Intrinsics.checkNotNullParameter(r9, "$omidConfig");
        Intrinsics.checkNotNullParameter(r11, "$mNetworkRequest");
        Context r0 = vc.d();
        if (r0 != null) goto L6;
    L8:
        boolean r13 = false;
    L9:
        if (r13 == true) goto L11;
        return;
    L11:
        int r14 = 0;
    L12:
        if (r14 > r10) goto L59;
        Intrinsics.checkNotNullExpressionValue("pa", "TAG");
        Intrinsics.checkNotNullParameter(r11, "mRequest");
        fa r4 = r11.b();
        Context r5 = vc.d();
        if (r4.d() == true) goto L15;
        if (r5 == null) goto L12;
        gb r15 = new gb(r5, "omid_js_store");
        Map<String, ? extends List<String>> r16 = r4.e;
        String r17 = null;
        if (r16 != null) goto L26;
        List<String> r18 = null;
    L27:
        if (r18 != null) goto L29;
        String r19 = null;
    L30:
        boolean r110 = Intrinsics.c(r19, "gzip");
        Intrinsics.checkNotNullExpressionValue("pa", "TAG");
        if (r110 == false) goto L39;
        byte[] r111 = ha.a.a(r4.c());
        if (r111 != null) goto L46;
    L40:
        if (r17 == null) goto L57;
        r15.b("omid_js_string", r17);
        return;
    L57:
        return;
    L46:
        String r1 = new String(r111, kotlin.text.b.b);     // Catch: UnsupportedEncodingException -> L37
        Intrinsics.checkNotNullExpressionValue("pa", "TAG");     // Catch: UnsupportedEncodingException -> L37
        r17 = r1;
    L37:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("pa", "TAG");
        Intrinsics.o("Failed to get OMID JS: ", e.getMessage());
        goto L40
    L39:
        r17 = r4.b();
        goto L40
    L29:
        r19 = r18.get(0);
        goto L30
    L26:
        r18 = r16.get("Content-Encoding");
        goto L27
    L15:
        Intrinsics.checkNotNullExpressionValue("pa", "TAG");
        r14 = r14 + 1;
        if (r14 > r10) goto L58;
        Thread.sleep(((long) r12) * 1000);     // Catch: InterruptedException -> L21
        goto L12
    L58:
        return;
    L59:
        return;
    L6:
        if (((System.currentTimeMillis() / ((long) 1000)) - new gb(r0, "omid_js_store").b()) <= r9.getExpiry()) goto L8;
        r13 = true;
        goto L9
    }

    public final void a(@NotNull final AdConfig.OmidConfig r10) {
        Intrinsics.checkNotNullParameter(r10, "omidConfig");
        String r3 = r10.getUrl();
        final int r0 = r10.getMaxRetries();
        final int r7 = r10.getRetryInterval();
        if (r3 != null) goto L6;
        Intrinsics.checkNotNullExpressionValue("pa", "TAG");
        return;
    L6:
        final ea r8 = new ea("GET", r3, false, null, null);
        r8.x = false;
        r8.t = false;
        r8.u = false;
        n4.a.b().submit(new ej(r10, r0, r8, r7));
    }
}
