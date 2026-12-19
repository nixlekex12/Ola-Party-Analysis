package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum StartShowPageType extends Enum<StartShowPageType> implements WireEnum {
    private static final /* synthetic */ StartShowPageType[] $VALUES = null;
    public static final ProtoAdapter<StartShowPageType> ADAPTER = null;
    public static final StartShowPageType SSPT_GROUP_INNER_SHOW = null;
    public static final StartShowPageType SSPT_MAIN_SHOW = null;
    public static final StartShowPageType SSPT_NONE = null;
    public static final StartShowPageType UNRECOGNIZED = null;
    private final int value;

    static {
        StartShowPageType r0 = new StartShowPageType("SSPT_NONE", 0, 0);
        SSPT_NONE = r0;
        StartShowPageType r1 = new StartShowPageType("SSPT_GROUP_INNER_SHOW", 1, 1);
        SSPT_GROUP_INNER_SHOW = r1;
        StartShowPageType r3 = new StartShowPageType("SSPT_MAIN_SHOW", 2, 2);
        SSPT_MAIN_SHOW = r3;
        StartShowPageType r5 = new StartShowPageType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new StartShowPageType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(StartShowPageType.class);
    }

    private StartShowPageType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static StartShowPageType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return SSPT_MAIN_SHOW;
    L12:
        return SSPT_GROUP_INNER_SHOW;
    L14:
        return SSPT_NONE;
    }

    public static StartShowPageType valueOf(String r1) {
        return (StartShowPageType) Enum.valueOf(StartShowPageType.class, r1);
    }

    public static StartShowPageType[] values() {
        return (StartShowPageType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
