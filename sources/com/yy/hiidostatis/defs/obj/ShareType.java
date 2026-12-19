package com.yy.hiidostatis.defs.obj;

/* JADX INFO: loaded from: classes5.dex */
public final enum ShareType extends Enum<ShareType> {
    private static final /* synthetic */ ShareType[] $VALUES = null;
    public static final ShareType SHARE_TYPE_SHARE = null;
    public static final ShareType SHARE_TYPE_SHARE_RESULT = null;

    static {
        ShareType r0 = new ShareType("SHARE_TYPE_SHARE", 0);
        SHARE_TYPE_SHARE = r0;
        ShareType r1 = new ShareType("SHARE_TYPE_SHARE_RESULT", 1);
        SHARE_TYPE_SHARE_RESULT = r1;
        $VALUES = new ShareType[]{r0, r1};
    }

    private ShareType(String r1, int r2) {
        super(r1, r2);
    }

    public static ShareType valueOf(String r1) {
        return (ShareType) Enum.valueOf(ShareType.class, r1);
    }

    public static ShareType[] values() {
        return (ShareType[]) $VALUES.clone();
    }
}
