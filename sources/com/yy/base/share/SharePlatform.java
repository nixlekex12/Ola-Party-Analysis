package com.yy.base.share;

/* JADX INFO: loaded from: classes5.dex */
public final enum SharePlatform extends Enum<SharePlatform> {
    private static final /* synthetic */ SharePlatform[] $VALUES = null;
    public static final SharePlatform COPY_URL = null;
    public static final SharePlatform QQ = null;
    public static final SharePlatform QZone = null;
    public static final SharePlatform Sina_Weibo = null;
    public static final SharePlatform Wechat = null;
    public static final SharePlatform WechatMoments = null;

    static {
        SharePlatform r0 = new SharePlatform("Sina_Weibo", 0);
        Sina_Weibo = r0;
        SharePlatform r1 = new SharePlatform("QQ", 1);
        QQ = r1;
        SharePlatform r3 = new SharePlatform("QZone", 2);
        QZone = r3;
        SharePlatform r5 = new SharePlatform("Wechat", 3);
        Wechat = r5;
        SharePlatform r7 = new SharePlatform("WechatMoments", 4);
        WechatMoments = r7;
        SharePlatform r9 = new SharePlatform("COPY_URL", 5);
        COPY_URL = r9;
        $VALUES = new SharePlatform[]{r0, r1, r3, r5, r7, r9};
    }

    private SharePlatform(String r1, int r2) {
        super(r1, r2);
    }

    public static SharePlatform valueOf(String r1) {
        return (SharePlatform) Enum.valueOf(SharePlatform.class, r1);
    }

    public static SharePlatform[] values() {
        return (SharePlatform[]) $VALUES.clone();
    }
}
