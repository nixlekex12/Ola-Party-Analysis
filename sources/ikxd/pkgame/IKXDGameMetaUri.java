package ikxd.pkgame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum IKXDGameMetaUri extends Enum<IKXDGameMetaUri> implements WireEnum {
    private static final /* synthetic */ IKXDGameMetaUri[] $VALUES = null;
    public static final ProtoAdapter<IKXDGameMetaUri> ADAPTER = null;
    public static final IKXDGameMetaUri UNRECOGNIZED = null;
    public static final IKXDGameMetaUri kUriIKXDGameMetaGetGameListAReq = null;
    public static final IKXDGameMetaUri kUriIKXDGameMetaGetGameListARes = null;
    public static final IKXDGameMetaUri kUriIKXDGameMetaGetGameListBReq = null;
    public static final IKXDGameMetaUri kUriIKXDGameMetaGetGameListBRes = null;
    public static final IKXDGameMetaUri kUriIKXDGameMetaGetListByModeReq = null;
    public static final IKXDGameMetaUri kUriIKXDGameMetaGetListByModeRes = null;
    public static final IKXDGameMetaUri kUriIKXDGameMetaNone = null;
    private final int value;

    static {
        IKXDGameMetaUri r0 = new IKXDGameMetaUri("kUriIKXDGameMetaNone", 0, 0);
        kUriIKXDGameMetaNone = r0;
        IKXDGameMetaUri r1 = new IKXDGameMetaUri("kUriIKXDGameMetaGetGameListAReq", 1, 1);
        kUriIKXDGameMetaGetGameListAReq = r1;
        IKXDGameMetaUri r3 = new IKXDGameMetaUri("kUriIKXDGameMetaGetGameListARes", 2, 2);
        kUriIKXDGameMetaGetGameListARes = r3;
        IKXDGameMetaUri r5 = new IKXDGameMetaUri("kUriIKXDGameMetaGetGameListBReq", 3, 3);
        kUriIKXDGameMetaGetGameListBReq = r5;
        IKXDGameMetaUri r7 = new IKXDGameMetaUri("kUriIKXDGameMetaGetGameListBRes", 4, 4);
        kUriIKXDGameMetaGetGameListBRes = r7;
        IKXDGameMetaUri r9 = new IKXDGameMetaUri("kUriIKXDGameMetaGetListByModeReq", 5, 5);
        kUriIKXDGameMetaGetListByModeReq = r9;
        IKXDGameMetaUri r11 = new IKXDGameMetaUri("kUriIKXDGameMetaGetListByModeRes", 6, 6);
        kUriIKXDGameMetaGetListByModeRes = r11;
        IKXDGameMetaUri r13 = new IKXDGameMetaUri("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new IKXDGameMetaUri[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(IKXDGameMetaUri.class);
    }

    private IKXDGameMetaUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static IKXDGameMetaUri fromValue(int r0) {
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
        return kUriIKXDGameMetaGetListByModeRes;
    L8:
        return kUriIKXDGameMetaGetListByModeReq;
    L10:
        return kUriIKXDGameMetaGetGameListBRes;
    L12:
        return kUriIKXDGameMetaGetGameListBReq;
    L14:
        return kUriIKXDGameMetaGetGameListARes;
    L16:
        return kUriIKXDGameMetaGetGameListAReq;
    L18:
        return kUriIKXDGameMetaNone;
    }

    public static IKXDGameMetaUri valueOf(String r1) {
        return (IKXDGameMetaUri) Enum.valueOf(IKXDGameMetaUri.class, r1);
    }

    public static IKXDGameMetaUri[] values() {
        return (IKXDGameMetaUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
