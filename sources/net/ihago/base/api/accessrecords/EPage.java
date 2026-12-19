package net.ihago.base.api.accessrecords;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EPage extends Enum<EPage> implements WireEnum {
    private static final /* synthetic */ EPage[] $VALUES = null;
    public static final ProtoAdapter<EPage> ADAPTER = null;
    public static final EPage UNRECOGNIZED = null;
    public static final EPage kEPageAddress = null;
    public static final EPage kEPageChannel = null;
    public static final EPage kEPageDiscover = null;
    public static final EPage kEPageGame = null;
    public static final EPage kEPageOther = null;
    public static final EPage kEPageSearch = null;
    public static final EPage kEPageSocial = null;
    private final int value;

    static {
        EPage r0 = new EPage("kEPageOther", 0, 0);
        kEPageOther = r0;
        EPage r1 = new EPage("kEPageSocial", 1, 1);
        kEPageSocial = r1;
        EPage r3 = new EPage("kEPageGame", 2, 2);
        kEPageGame = r3;
        EPage r5 = new EPage("kEPageChannel", 3, 3);
        kEPageChannel = r5;
        EPage r7 = new EPage("kEPageSearch", 4, 4);
        kEPageSearch = r7;
        EPage r9 = new EPage("kEPageAddress", 5, 5);
        kEPageAddress = r9;
        EPage r11 = new EPage("kEPageDiscover", 6, 6);
        kEPageDiscover = r11;
        EPage r13 = new EPage("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new EPage[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPage.class);
    }

    private EPage(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPage fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kEPageDiscover;
    L8:
        return kEPageAddress;
    L10:
        return kEPageSearch;
    L12:
        return kEPageChannel;
    L14:
        return kEPageGame;
    L16:
        return kEPageSocial;
    L18:
        return kEPageOther;
    }

    public static EPage valueOf(String r1) {
        return (EPage) Enum.valueOf(EPage.class, r1);
    }

    public static EPage[] values() {
        return (EPage[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
