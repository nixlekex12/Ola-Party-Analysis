package com.bytedance.sdk.component.utils;

import android.annotation.TargetApi;
import android.webkit.WebView;
import com.huawei.hms.api.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public class kj {
    private static final pvs pvs = null;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.kj$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    private static class icD extends pvs {
        private icD() {
            super(null);
        }

        /* synthetic */ icD(AnonymousClass1 r1) {
            this();
        }

        @Override // com.bytedance.sdk.component.utils.kj.pvs
        public void pvs(WebView r3, String r4) {
            if (r3 != null) goto L4;
            return;
        L4:
            boolean r0 = false;
            if (r4 != null) goto L7;
        L13:
            if (r0 == true) goto L21;
            r3.loadUrl(r4);     // Catch: Throwable -> L16
            return;
        L22:
            return;
        L21:
            return;
        L7:
            if (r4.startsWith("javascript:") == false) goto L13;
            r3.evaluateJavascript(r4, null);     // Catch: Throwable -> L11
            r0 = true;
        L11:
            th = move-exception;
            boolean r1 = th instanceof IllegalStateException;
            goto L13
        }
    }

    private static class pvs {
        private pvs() {
        }

        /* synthetic */ pvs(AnonymousClass1 r1) {
            this();
        }

        public void pvs(WebView r1, String r2) {
            if (r1 != null) goto L7;
            return;
        L7:
            r1.loadUrl(r2);     // Catch: Throwable -> L6
            return;
        }
    }

    static {
        pvs = new icD(null);
    }

    public static void pvs(WebView r1, String r2) {
        pvs.pvs(r1, r2);
    }
}
