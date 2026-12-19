package com.yy.webservice;

/* JADX INFO: loaded from: classes10.dex */
public final enum WebViewStyle extends Enum<WebViewStyle> {
    private static final /* synthetic */ WebViewStyle[] $VALUES = null;
    public static final WebViewStyle FULL_WINDOW = null;
    public static final WebViewStyle WEB_DIALOG = null;
    public static final WebViewStyle WEB_MANGER = null;
    public static final WebViewStyle WEB_PANEL = null;
    public static final WebViewStyle WEB_PANEL_FULL = null;
    private final int style;

    private static final /* synthetic */ WebViewStyle[] $values() {
        return new WebViewStyle[]{FULL_WINDOW, WEB_MANGER, WEB_DIALOG, WEB_PANEL, WEB_PANEL_FULL};
    }

    static {
        FULL_WINDOW = new WebViewStyle("FULL_WINDOW", 0, 1);
        WEB_MANGER = new WebViewStyle("WEB_MANGER", 1, 2);
        WEB_DIALOG = new WebViewStyle("WEB_DIALOG", 2, 3);
        WEB_PANEL = new WebViewStyle("WEB_PANEL", 3, 4);
        WEB_PANEL_FULL = new WebViewStyle("WEB_PANEL_FULL", 4, 5);
        $VALUES = $values();
    }

    private WebViewStyle(String r1, int r2, int r3) {
        super(r1, r2);
        this.style = r3;
    }

    public static WebViewStyle valueOf(String r1) {
        return (WebViewStyle) Enum.valueOf(WebViewStyle.class, r1);
    }

    public static WebViewStyle[] values() {
        return (WebViewStyle[]) $VALUES.clone();
    }

    public final int getStyle() {
        return this.style;
    }
}
