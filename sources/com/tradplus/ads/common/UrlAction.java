package com.tradplus.ads.common;

import android.content.Context;
import android.net.Uri;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.exceptions.IntentNotResolvableException;

/* JADX INFO: loaded from: classes4.dex */
public abstract enum UrlAction extends Enum<UrlAction> {
    private static final /* synthetic */ UrlAction[] $VALUES = null;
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
    private final boolean mRequiresUserInteraction;

    private static /* synthetic */ UrlAction[] $values() {
        return new UrlAction[]{HANDLE_TP_SCHEME, IGNORE_ABOUT_SCHEME, HANDLE_PHONE_SCHEME, OPEN_NATIVE_BROWSER, OPEN_APP_MARKET, OPEN_IN_APP_BROWSER, HANDLE_SHARE_TWEET, FOLLOW_DEEP_LINK_WITH_FALLBACK, FOLLOW_DEEP_LINK, NOOP};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        final String r1 = "HANDLE_TP_SCHEME";
        final int r2 = 0;
        final Object[] r3 = 0 == true ? 1 : 0;
        HANDLE_TP_SCHEME = new AnonymousClass1(r1, r2, r3);
        final String r4 = "IGNORE_ABOUT_SCHEME";
        final int r5 = 1;
        final Object[] r6 = 0 == true ? 1 : 0;
        IGNORE_ABOUT_SCHEME = new AnonymousClass2(r4, r5, r6);
        final String r7 = "HANDLE_PHONE_SCHEME";
        final int r8 = 2;
        final char r9 = 1 == true ? 1 : 0;
        HANDLE_PHONE_SCHEME = new AnonymousClass3(r7, r8, r9);
        final String r10 = "OPEN_NATIVE_BROWSER";
        final int r11 = 3;
        final char r12 = 1 == true ? 1 : 0;
        OPEN_NATIVE_BROWSER = new AnonymousClass4(r10, r11, r12);
        final String r13 = "OPEN_APP_MARKET";
        final int r14 = 4;
        final char r15 = 1 == true ? 1 : 0;
        OPEN_APP_MARKET = new AnonymousClass5(r13, r14, r15);
        final String r16 = "OPEN_IN_APP_BROWSER";
        final int r17 = 5;
        final char r18 = 1 == true ? 1 : 0;
        OPEN_IN_APP_BROWSER = new AnonymousClass6(r16, r17, r18);
        final String r19 = "HANDLE_SHARE_TWEET";
        final int r20 = 6;
        final char r21 = 1 == true ? 1 : 0;
        HANDLE_SHARE_TWEET = new AnonymousClass7(r19, r20, r21);
        final String r22 = "FOLLOW_DEEP_LINK_WITH_FALLBACK";
        final int r23 = 7;
        final char r24 = 1 == true ? 1 : 0;
        FOLLOW_DEEP_LINK_WITH_FALLBACK = new AnonymousClass8(r22, r23, r24);
        final String r25 = "FOLLOW_DEEP_LINK";
        final int r26 = 8;
        final char r27 = 1 == true ? 1 : 0;
        FOLLOW_DEEP_LINK = new AnonymousClass9(r25, r26, r27);
        final String r28 = "NOOP";
        final int r29 = 9;
        final Object[] r30 = 0 == true ? 1 : 0;
        NOOP = new AnonymousClass10(r28, r29, r30);
        $VALUES = $values();
    }

    private UrlAction(String r1, int r2, boolean r3) {
        super(r1, r2);
        this.mRequiresUserInteraction = r3;
    }

    /* synthetic */ UrlAction(String r1, int r2, boolean r3, AnonymousClass1 r4) {
        this(r1, r2, r3);
    }

    public static UrlAction valueOf(String r1) {
        return (UrlAction) Enum.valueOf(UrlAction.class, r1);
    }

    public static UrlAction[] values() {
        return (UrlAction[]) $VALUES.clone();
    }

    public void handleUrl(UrlHandler r3, Context r4, Uri r5, boolean r6, String r7) {
        LogUtil.show("Ad event URL: " + r5);
        if (this.mRequiresUserInteraction == false) goto L8;
        if (r6 == true) goto L8;
        throw new IntentNotResolvableException("Attempted to handle action without user interaction.");
    L8:
        performAction(r4, r5, r3, r7);
    }

    protected abstract void performAction(Context r1, Uri r2, UrlHandler r3, String r4);

    public abstract boolean shouldTryHandlingUrl(Uri r1);
}
