package net.ihago.inform.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EReportType extends Enum<EReportType> implements WireEnum {
    private static final /* synthetic */ EReportType[] $VALUES = null;
    public static final ProtoAdapter<EReportType> ADAPTER = null;
    public static final EReportType E_None = null;
    public static final EReportType E_ReportType_AutoBBSComment = null;
    public static final EReportType E_ReportType_AutoBBSPost = null;
    public static final EReportType E_ReportType_AutoChannelImage = null;
    public static final EReportType E_ReportType_AutoIMAudio = null;
    public static final EReportType E_ReportType_Background = null;
    public static final EReportType E_ReportType_ChannelCover = null;
    public static final EReportType E_ReportType_ChannelCustomizedEmoji = null;
    public static final EReportType E_ReportType_GameVideo = null;
    public static final EReportType E_ReportType_UgcTag = null;
    public static final EReportType UNRECOGNIZED = null;
    private final int value;

    static {
        EReportType r0 = new EReportType("E_None", 0, 0);
        E_None = r0;
        EReportType r1 = new EReportType("E_ReportType_AutoIMAudio", 1, 29);
        E_ReportType_AutoIMAudio = r1;
        EReportType r3 = new EReportType("E_ReportType_AutoBBSPost", 2, 31);
        E_ReportType_AutoBBSPost = r3;
        EReportType r5 = new EReportType("E_ReportType_AutoBBSComment", 3, 32);
        E_ReportType_AutoBBSComment = r5;
        EReportType r7 = new EReportType("E_ReportType_ChannelCustomizedEmoji", 4, 34);
        E_ReportType_ChannelCustomizedEmoji = r7;
        EReportType r9 = new EReportType("E_ReportType_ChannelCover", 5, 38);
        E_ReportType_ChannelCover = r9;
        EReportType r11 = new EReportType("E_ReportType_AutoChannelImage", 6, 39);
        E_ReportType_AutoChannelImage = r11;
        EReportType r13 = new EReportType("E_ReportType_UgcTag", 7, 40);
        E_ReportType_UgcTag = r13;
        EReportType r12 = new EReportType("E_ReportType_GameVideo", 8, 42);
        E_ReportType_GameVideo = r12;
        EReportType r10 = new EReportType("E_ReportType_Background", 9, 46);
        E_ReportType_Background = r10;
        EReportType r8 = new EReportType("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r8;
        $VALUES = new EReportType[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(EReportType.class);
    }

    private EReportType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EReportType fromValue(int r1) {
        if (r1 == 0) goto L37;
        if (r1 == 29) goto L35;
        if (r1 == 34) goto L33;
        if (r1 == 42) goto L31;
        if (r1 == 46) goto L29;
        if (r1 == 31) goto L27;
        if (r1 == 32) goto L25;
        switch(r1) {
            case 38: goto L23;
            case 39: goto L21;
            case 40: goto L19;
            default: goto L17;
        };
    L17:
        return UNRECOGNIZED;
    L19:
        return E_ReportType_UgcTag;
    L21:
        return E_ReportType_AutoChannelImage;
    L23:
        return E_ReportType_ChannelCover;
    L25:
        return E_ReportType_AutoBBSComment;
    L27:
        return E_ReportType_AutoBBSPost;
    L29:
        return E_ReportType_Background;
    L31:
        return E_ReportType_GameVideo;
    L33:
        return E_ReportType_ChannelCustomizedEmoji;
    L35:
        return E_ReportType_AutoIMAudio;
    L37:
        return E_None;
    }

    public static EReportType valueOf(String r1) {
        return (EReportType) Enum.valueOf(EReportType.class, r1);
    }

    public static EReportType[] values() {
        return (EReportType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
