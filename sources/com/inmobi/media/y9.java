package com.inmobi.media;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class y9 extends o8 {

    @NotNull
    public static final a A = null;
    public boolean x;

    @Nullable
    public String y;
    public boolean z;

    public static final class a {
        public a() {
        }

        @NotNull
        public final String a(@NotNull String r8) {
            Intrinsics.checkNotNullParameter(r8, "valueTypeString");
            int r0 = r8.length() - 1;
            int r3 = 0;
            boolean r4 = false;
        L3:
            if (r3 > r0) goto L18;
            if (r4 == true) goto L6;
            int r5 = r3;
        L8:
            if (Intrinsics.h(r8.charAt(r5), 32) > 0) goto L10;
            boolean r6 = true;
        L11:
            if (r4 == false) goto L12;
            if (r6 == false) goto L18;
            r0 = r0 - 1;
            goto L3
        L12:
            if (r6 == false) goto L13;
            r3 = r3 + 1;
            goto L3
        L13:
            r4 = true;
            goto L3
        L10:
            r6 = false;
            goto L11
        L6:
            r5 = r0;
        L18:
            String r9 = r8.subSequence(r3, r0 + 1).toString();
            int r1 = r9.hashCode();
            if (r1 == (-1900324833)) goto L40;
            if (r1 == (-835221992)) goto L36;
            if (r1 == 116079) goto L32;
            if (r1 == 3213227) goto L28;
        L41:
            return GrsBaseInfo.CountryCodeSource.UNKNOWN;
        L28:
            if (r9.equals("html") == false) goto L41;
            return "HTML";
        L32:
            if (r9.equals(RemoteMessageConst.Notification.URL) == false) goto L41;
            return "URL";
        L36:
            if (r9.equals("reference_iframe") == false) goto L41;
            return "REF_IFRAME";
        L40:
            if (r9.equals("reference_html") == false) goto L41;
            return "REF_HTML";
        }
    }

    static {
        A = new a();
    }

    public y9(@NotNull String r9, @NotNull String r10, @NotNull p8 r11, @NotNull String r12, boolean r13) {
        Intrinsics.checkNotNullParameter(r9, "assetId");
        Intrinsics.checkNotNullParameter(r10, "assetName");
        Intrinsics.checkNotNullParameter(r11, "assetStyle");
        Intrinsics.checkNotNullParameter(r12, "textValue");
        super(r9, r10, "WEBVIEW", r11, null, 16);
        this.x = r13;
        a(r12);
    }
}
