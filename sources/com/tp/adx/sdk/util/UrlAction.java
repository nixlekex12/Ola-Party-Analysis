package com.tp.adx.sdk.util;

import android.content.Context;
import android.net.Uri;
import com.tp.adx.common.n;

/* JADX INFO: loaded from: classes4.dex */
public abstract enum UrlAction extends Enum<UrlAction> {
    public static final UrlAction FOLLOW_DEEP_LINK = null;
    public static final UrlAction FOLLOW_DEEP_LINK_WITH_FALLBACK = null;
    public static final UrlAction HANDLE_PHONE_SCHEME = null;
    public static final UrlAction HANDLE_SHARE_TWEET = null;
    public static final UrlAction HANDLE_TP_SCHEME = null;
    public static final UrlAction IGNORE_ABOUT_SCHEME = null;
    public static final UrlAction NOOP = null;
    public static final UrlAction OPEN_APP_MARKET = null;
    public static final UrlAction OPEN_IN_APP_BROWSER = null;
    public static final UrlAction OPEN_NATIVE_BROWSER = null;
    public static final /* synthetic */ UrlAction[] b = null;
    public final boolean a;

    public final enum b extends UrlAction {
        public b(String r2, int r3, boolean r4) {
            super(r2, r3, r4, null);
        }

        @Override // com.tp.adx.sdk.util.UrlAction
        public void performAction(Context r1, Uri r2, UrlHandler r3, String r4) {
            String r5 = r2.getHost();
            UrlHandler.TPSchemeListener r6 = r3.c;
            if ("finishLoad".equalsIgnoreCase(r5) == false) goto L6;
            r6.onFinishLoad();
            return;
        L6:
            if ("close".equalsIgnoreCase(r5) == false) goto L9;
            r6.onClose();
            return;
        L9:
            if ("failLoad".equalsIgnoreCase(r5) == false) goto L13;
            r6.onFailLoad();
            return;
        L13:
            throw new n("Could not handle TradPlus Scheme url: " + r2);
        }

        @Override // com.tp.adx.sdk.util.UrlAction
        public boolean shouldTryHandlingUrl(Uri r2) {
            return "tp".equalsIgnoreCase(r2.getScheme());
        }
    }

    static {
        final boolean r2 = false;
        b r0 = new b("HANDLE_TP_SCHEME", 0, false);
        HANDLE_TP_SCHEME = r0;
        final String r3 = "IGNORE_ABOUT_SCHEME";
        final int r4 = 1;
        UrlAction r1 = new c(r3, r4, r2);
        IGNORE_ABOUT_SCHEME = r1;
        final String r5 = "HANDLE_PHONE_SCHEME";
        final int r6 = 2;
        final char r7 = 1 == true ? 1 : 0;
        UrlAction r8 = new d(r5, r6, r7);
        HANDLE_PHONE_SCHEME = r8;
        final String r9 = "OPEN_NATIVE_BROWSER";
        final int r10 = 3;
        final char r11 = 1 == true ? 1 : 0;
        UrlAction r12 = new e(r9, r10, r11);
        OPEN_NATIVE_BROWSER = r12;
        final String r13 = "OPEN_APP_MARKET";
        final int r14 = 4;
        final char r15 = 1 == true ? 1 : 0;
        UrlAction r16 = new f(r13, r14, r15);
        OPEN_APP_MARKET = r16;
        final String r17 = "OPEN_IN_APP_BROWSER";
        final int r18 = 5;
        final char r19 = 1 == true ? 1 : 0;
        UrlAction r20 = new g(r17, r18, r19);
        OPEN_IN_APP_BROWSER = r20;
        final String r110 = "HANDLE_SHARE_TWEET";
        final int r111 = 6;
        final char r21 = 1 == true ? 1 : 0;
        UrlAction r112 = new h(r110, r111, r21);
        HANDLE_SHARE_TWEET = r112;
        final String r113 = "FOLLOW_DEEP_LINK_WITH_FALLBACK";
        final int r114 = 7;
        final char r22 = 1 == true ? 1 : 0;
        UrlAction r115 = new i(r113, r114, r22);
        FOLLOW_DEEP_LINK_WITH_FALLBACK = r115;
        final String r116 = "FOLLOW_DEEP_LINK";
        final int r117 = 8;
        final char r23 = 1 == true ? 1 : 0;
        UrlAction r118 = new j(r116, r117, r23);
        FOLLOW_DEEP_LINK = r118;
        final String r119 = "NOOP";
        final int r120 = 9;
        UrlAction r121 = new a(r119, r120, r2);
        NOOP = r121;
        b = new UrlAction[]{r0, r1, r8, r12, r16, r20, r112, r115, r118, r121};
    }

    public UrlAction(String r1, int r2, boolean r3) {
        super(r1, r2);
        this.a = r3;
    }

    public /* synthetic */ UrlAction(String r1, int r2, boolean r3, b r4) {
        this(r1, r2, r3);
    }

    public static UrlAction valueOf(String r1) {
        return (UrlAction) Enum.valueOf(UrlAction.class, r1);
    }

    public static UrlAction[] values() {
        return (UrlAction[]) b.clone();
    }

    public void handleUrl(UrlHandler r3, Context r4, Uri r5, boolean r6, String r7) {
        InnerLog.d("Ad event URL: " + r5);
        if (this.a == false) goto L8;
        if (r6 == true) goto L8;
        throw new n("Attempted to handle action without user interaction.");
    L8:
        performAction(r4, r5, r3, r7);
    }

    public abstract void performAction(Context r1, Uri r2, UrlHandler r3, String r4);

    public abstract boolean shouldTryHandlingUrl(Uri r1);
}
