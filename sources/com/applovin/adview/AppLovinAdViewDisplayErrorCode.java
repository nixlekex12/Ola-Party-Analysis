package com.applovin.adview;

/* JADX INFO: loaded from: classes.dex */
public final enum AppLovinAdViewDisplayErrorCode extends Enum<AppLovinAdViewDisplayErrorCode> {
    public static final AppLovinAdViewDisplayErrorCode UNSPECIFIED = null;
    public static final AppLovinAdViewDisplayErrorCode WEBVIEW_NOT_FOUND = null;
    private static final /* synthetic */ AppLovinAdViewDisplayErrorCode[] a = null;

    static {
        UNSPECIFIED = new AppLovinAdViewDisplayErrorCode("UNSPECIFIED", 0);
        WEBVIEW_NOT_FOUND = new AppLovinAdViewDisplayErrorCode("WEBVIEW_NOT_FOUND", 1);
        a = a();
    }

    private AppLovinAdViewDisplayErrorCode(String r1, int r2) {
        super(r1, r2);
    }

    private static /* synthetic */ AppLovinAdViewDisplayErrorCode[] a() {
        return new AppLovinAdViewDisplayErrorCode[]{UNSPECIFIED, WEBVIEW_NOT_FOUND};
    }

    public static AppLovinAdViewDisplayErrorCode valueOf(String r1) {
        return (AppLovinAdViewDisplayErrorCode) Enum.valueOf(AppLovinAdViewDisplayErrorCode.class, r1);
    }

    public static AppLovinAdViewDisplayErrorCode[] values() {
        return (AppLovinAdViewDisplayErrorCode[]) a.clone();
    }
}
