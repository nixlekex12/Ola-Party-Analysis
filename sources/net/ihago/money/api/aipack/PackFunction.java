package net.ihago.money.api.aipack;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PackFunction extends Enum<PackFunction> implements WireEnum {
    private static final /* synthetic */ PackFunction[] $VALUES = null;
    public static final ProtoAdapter<PackFunction> ADAPTER = null;
    public static final PackFunction PACK_FUNCTION_ALL = null;
    public static final PackFunction PACK_FUNCTION_NONE = null;
    public static final PackFunction PACK_FUNCTION_ROLE_HAI = null;
    public static final PackFunction PACK_FUNCTION_ROLE_MJ = null;
    public static final PackFunction PACK_FUNCTION_UN_LIMITED_CHAT = null;
    public static final PackFunction UNRECOGNIZED = null;
    private final int value;

    static {
        PackFunction r0 = new PackFunction("PACK_FUNCTION_NONE", 0, 0);
        PACK_FUNCTION_NONE = r0;
        PackFunction r1 = new PackFunction("PACK_FUNCTION_ALL", 1, 1);
        PACK_FUNCTION_ALL = r1;
        PackFunction r3 = new PackFunction("PACK_FUNCTION_UN_LIMITED_CHAT", 2, 2);
        PACK_FUNCTION_UN_LIMITED_CHAT = r3;
        PackFunction r5 = new PackFunction("PACK_FUNCTION_ROLE_HAI", 3, 10);
        PACK_FUNCTION_ROLE_HAI = r5;
        PackFunction r7 = new PackFunction("PACK_FUNCTION_ROLE_MJ", 4, 11);
        PACK_FUNCTION_ROLE_MJ = r7;
        PackFunction r9 = new PackFunction("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new PackFunction[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(PackFunction.class);
    }

    private PackFunction(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PackFunction fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 10) goto L16;
        if (r1 == 11) goto L14;
        return UNRECOGNIZED;
    L14:
        return PACK_FUNCTION_ROLE_MJ;
    L16:
        return PACK_FUNCTION_ROLE_HAI;
    L18:
        return PACK_FUNCTION_UN_LIMITED_CHAT;
    L20:
        return PACK_FUNCTION_ALL;
    L22:
        return PACK_FUNCTION_NONE;
    }

    public static PackFunction valueOf(String r1) {
        return (PackFunction) Enum.valueOf(PackFunction.class, r1);
    }

    public static PackFunction[] values() {
        return (PackFunction[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
