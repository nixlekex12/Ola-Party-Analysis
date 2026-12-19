package net.ihago.ktv.api.biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode UNRECOGNIZED = null;
    public static final ErrCode kErrCode_InternalServerError = null;
    public static final ErrCode kErrCode_PermissionDenied = null;
    public static final ErrCode kErrCode_PluginsNotOpen = null;
    public static final ErrCode kErrCode_RoomSongsCountLimit = null;
    public static final ErrCode kErrCode_SongAlreadyExist = null;
    public static final ErrCode kErrCode_SongIDError = null;
    public static final ErrCode kErrCode_SongNotExist = null;
    public static final ErrCode kErrCode_SongStatusError = null;
    public static final ErrCode kErrCode_Success = null;
    public static final ErrCode kErrCode_UserSongsCountLimit = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode("kErrCode_Success", 0, 0);
        kErrCode_Success = r0;
        ErrCode r1 = new ErrCode("kErrCode_PluginsNotOpen", 1, 1);
        kErrCode_PluginsNotOpen = r1;
        ErrCode r3 = new ErrCode("kErrCode_RoomSongsCountLimit", 2, 2);
        kErrCode_RoomSongsCountLimit = r3;
        ErrCode r5 = new ErrCode("kErrCode_UserSongsCountLimit", 3, 3);
        kErrCode_UserSongsCountLimit = r5;
        ErrCode r7 = new ErrCode("kErrCode_PermissionDenied", 4, 4);
        kErrCode_PermissionDenied = r7;
        ErrCode r9 = new ErrCode("kErrCode_SongNotExist", 5, 5);
        kErrCode_SongNotExist = r9;
        ErrCode r11 = new ErrCode("kErrCode_SongStatusError", 6, 6);
        kErrCode_SongStatusError = r11;
        ErrCode r13 = new ErrCode("kErrCode_SongIDError", 7, 7);
        kErrCode_SongIDError = r13;
        ErrCode r15 = new ErrCode("kErrCode_SongAlreadyExist", 8, 8);
        kErrCode_SongAlreadyExist = r15;
        ErrCode r14 = new ErrCode("kErrCode_InternalServerError", 9, 500);
        kErrCode_InternalServerError = r14;
        ErrCode r8 = new ErrCode("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r8;
        $VALUES = new ErrCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r1) {
        if (r1 == 500) goto L26;
        switch(r1) {
            case 0: goto L24;
            case 1: goto L22;
            case 2: goto L20;
            case 3: goto L18;
            case 4: goto L16;
            case 5: goto L14;
            case 6: goto L12;
            case 7: goto L10;
            case 8: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return kErrCode_SongAlreadyExist;
    L10:
        return kErrCode_SongIDError;
    L12:
        return kErrCode_SongStatusError;
    L14:
        return kErrCode_SongNotExist;
    L16:
        return kErrCode_PermissionDenied;
    L18:
        return kErrCode_UserSongsCountLimit;
    L20:
        return kErrCode_RoomSongsCountLimit;
    L22:
        return kErrCode_PluginsNotOpen;
    L24:
        return kErrCode_Success;
    L26:
        return kErrCode_InternalServerError;
    }

    public static ErrCode valueOf(String r1) {
        return (ErrCode) Enum.valueOf(ErrCode.class, r1);
    }

    public static ErrCode[] values() {
        return (ErrCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
