package com.tencent.tcr.sdk.plugin.webrtc;

import java.util.Locale;
import org.twebrtc.Loggable;
import org.twebrtc.Logging;

/* JADX INFO: loaded from: classes4.dex */
public class d implements Loggable {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Logging.Severity.values().length];
            a = r0;
            r0[Logging.Severity.LS_VERBOSE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            a[Logging.Severity.LS_INFO.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            a[Logging.Severity.LS_NONE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            a[Logging.Severity.LS_ERROR.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            a[Logging.Severity.LS_WARNING.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    public d() {
    }

    @Override // org.twebrtc.Loggable
    public void onLogMessage(String r5, Logging.Severity r6, String r7) {
        String r8 = "[_WebRTC]" + r7;
        int r0 = a.a[r6.ordinal()];
        if (r0 != 1) goto L5;
        com.tencent.component.utils.d.k(r8, r5);
        return;
    L5:
        if (r0 != 2) goto L7;
    L15:
        com.tencent.component.utils.d.a(r8, r5);
        return;
    L7:
        if (r0 == 3) goto L15;
        if (r0 != 4) goto L11;
        com.tencent.component.utils.d.b(r8, r5);
        return;
    L11:
        if (r0 == 5) goto L13;
        com.tencent.component.utils.d.b("[_WebRTC]", String.format(Locale.ENGLISH, "severity:%s for onLogMessage is no exits.", new Object[]{r6}));
        return;
    L13:
        com.tencent.component.utils.d.l(r8, r5);
    }
}
