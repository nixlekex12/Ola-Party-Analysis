package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CustomModule extends Enum<CustomModule> implements WireEnum {
    private static final /* synthetic */ CustomModule[] $VALUES = null;
    public static final ProtoAdapter<CustomModule> ADAPTER = null;
    public static final CustomModule CUSTOM_MODULE_BASE_CUSTOM = null;
    public static final CustomModule CUSTOM_MODULE_CHAT_SEX = null;
    public static final CustomModule CUSTOM_MODULE_NONE = null;
    public static final CustomModule CUSTOM_MODULE_PICKME_SEX = null;
    public static final CustomModule CUSTOM_MODULE_RUBY_GAME = null;
    public static final CustomModule UNRECOGNIZED = null;
    private final int value;

    static {
        CustomModule r0 = new CustomModule("CUSTOM_MODULE_NONE", 0, 0);
        CUSTOM_MODULE_NONE = r0;
        CustomModule r1 = new CustomModule("CUSTOM_MODULE_PICKME_SEX", 1, 1);
        CUSTOM_MODULE_PICKME_SEX = r1;
        CustomModule r3 = new CustomModule("CUSTOM_MODULE_CHAT_SEX", 2, 2);
        CUSTOM_MODULE_CHAT_SEX = r3;
        CustomModule r5 = new CustomModule("CUSTOM_MODULE_BASE_CUSTOM", 3, 3);
        CUSTOM_MODULE_BASE_CUSTOM = r5;
        CustomModule r7 = new CustomModule("CUSTOM_MODULE_RUBY_GAME", 4, 4);
        CUSTOM_MODULE_RUBY_GAME = r7;
        CustomModule r9 = new CustomModule("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new CustomModule[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(CustomModule.class);
    }

    private CustomModule(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CustomModule fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return CUSTOM_MODULE_RUBY_GAME;
    L16:
        return CUSTOM_MODULE_BASE_CUSTOM;
    L18:
        return CUSTOM_MODULE_CHAT_SEX;
    L20:
        return CUSTOM_MODULE_PICKME_SEX;
    L22:
        return CUSTOM_MODULE_NONE;
    }

    public static CustomModule valueOf(String r1) {
        return (CustomModule) Enum.valueOf(CustomModule.class, r1);
    }

    public static CustomModule[] values() {
        return (CustomModule[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
