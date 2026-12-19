package com.yy.hiyo.mixmodule.feedback.request.uploadUtil;

/* JADX INFO: loaded from: classes8.dex */
public final enum IUploadInfo$UploadType extends Enum<IUploadInfo$UploadType> {
    private static final /* synthetic */ IUploadInfo$UploadType[] $VALUES = null;
    public static final IUploadInfo$UploadType FIFE = null;
    public static final IUploadInfo$UploadType LOG = null;

    static {
        IUploadInfo$UploadType r0 = new IUploadInfo$UploadType("LOG", 0);
        LOG = r0;
        IUploadInfo$UploadType r1 = new IUploadInfo$UploadType("FIFE", 1);
        FIFE = r1;
        $VALUES = new IUploadInfo$UploadType[]{r0, r1};
    }

    private IUploadInfo$UploadType(String r1, int r2) {
        super(r1, r2);
    }

    public static IUploadInfo$UploadType valueOf(String r1) {
        return (IUploadInfo$UploadType) Enum.valueOf(IUploadInfo$UploadType.class, r1);
    }

    public static IUploadInfo$UploadType[] values() {
        return (IUploadInfo$UploadType[]) $VALUES.clone();
    }
}
