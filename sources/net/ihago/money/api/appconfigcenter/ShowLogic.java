package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ShowLogic extends Enum<ShowLogic> implements WireEnum {
    private static final /* synthetic */ ShowLogic[] $VALUES = null;
    public static final ProtoAdapter<ShowLogic> ADAPTER = null;
    public static final ShowLogic Always = null;
    public static final ShowLogic FirstInDay = null;
    public static final ShowLogic OnlyFirst = null;
    public static final ShowLogic UNRECOGNIZED = null;
    private final int value;

    static {
        ShowLogic r0 = new ShowLogic("Always", 0, 0);
        Always = r0;
        ShowLogic r1 = new ShowLogic("OnlyFirst", 1, 1);
        OnlyFirst = r1;
        ShowLogic r3 = new ShowLogic("FirstInDay", 2, 2);
        FirstInDay = r3;
        ShowLogic r5 = new ShowLogic("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ShowLogic[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ShowLogic.class);
    }

    private ShowLogic(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ShowLogic fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return FirstInDay;
    L12:
        return OnlyFirst;
    L14:
        return Always;
    }

    public static ShowLogic valueOf(String r1) {
        return (ShowLogic) Enum.valueOf(ShowLogic.class, r1);
    }

    public static ShowLogic[] values() {
        return (ShowLogic[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
