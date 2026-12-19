package com.zing.zalo.zalosdk.oauth;

/* JADX INFO: loaded from: classes10.dex */
public final enum ShareVia extends Enum<ShareVia> {
    private static final /* synthetic */ ShareVia[] $VALUES = null;
    public static final ShareVia AppThenWeb = null;
    public static final ShareVia WebThenApp = null;

    static {
        ShareVia r0 = new ShareVia("AppThenWeb", 0);
        AppThenWeb = r0;
        ShareVia r1 = new ShareVia("WebThenApp", 1);
        WebThenApp = r1;
        $VALUES = new ShareVia[]{r0, r1};
    }

    private ShareVia(String r1, int r2) {
        super(r1, r2);
    }

    public static ShareVia valueOf(String r1) {
        return (ShareVia) Enum.valueOf(ShareVia.class, r1);
    }

    public static ShareVia[] values() {
        return (ShareVia[]) $VALUES.clone();
    }
}
