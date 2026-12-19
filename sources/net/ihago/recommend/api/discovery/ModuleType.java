package net.ihago.recommend.api.discovery;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ModuleType extends Enum<ModuleType> implements WireEnum {
    private static final /* synthetic */ ModuleType[] $VALUES = null;
    public static final ProtoAdapter<ModuleType> ADAPTER = null;
    public static final ModuleType ModuleTpeActivity = null;
    public static final ModuleType ModuleTypeGame = null;
    public static final ModuleType ModuleTypeKtv = null;
    public static final ModuleType ModuleTypeNone = null;
    public static final ModuleType ModuleTypeParty = null;
    public static final ModuleType UNRECOGNIZED = null;
    private final int value;

    static {
        ModuleType r0 = new ModuleType("ModuleTypeNone", 0, 0);
        ModuleTypeNone = r0;
        ModuleType r1 = new ModuleType("ModuleTypeGame", 1, 1);
        ModuleTypeGame = r1;
        ModuleType r3 = new ModuleType("ModuleTypeParty", 2, 2);
        ModuleTypeParty = r3;
        ModuleType r5 = new ModuleType("ModuleTypeKtv", 3, 3);
        ModuleTypeKtv = r5;
        ModuleType r7 = new ModuleType("ModuleTpeActivity", 4, 4);
        ModuleTpeActivity = r7;
        ModuleType r9 = new ModuleType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ModuleType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ModuleType.class);
    }

    private ModuleType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ModuleType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return ModuleTpeActivity;
    L16:
        return ModuleTypeKtv;
    L18:
        return ModuleTypeParty;
    L20:
        return ModuleTypeGame;
    L22:
        return ModuleTypeNone;
    }

    public static ModuleType valueOf(String r1) {
        return (ModuleType) Enum.valueOf(ModuleType.class, r1);
    }

    public static ModuleType[] values() {
        return (ModuleType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
