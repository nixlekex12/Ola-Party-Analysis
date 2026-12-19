package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EModuleAttribute extends Enum<EModuleAttribute> implements WireEnum {
    private static final /* synthetic */ EModuleAttribute[] $VALUES = null;
    public static final ProtoAdapter<EModuleAttribute> ADAPTER = null;
    public static final EModuleAttribute Base = null;
    public static final EModuleAttribute Chat = null;
    public static final EModuleAttribute Mixing = null;
    public static final EModuleAttribute UNRECOGNIZED = null;
    private final int value;

    static {
        EModuleAttribute r0 = new EModuleAttribute("Mixing", 0, 0);
        Mixing = r0;
        EModuleAttribute r1 = new EModuleAttribute("Chat", 1, 1);
        Chat = r1;
        EModuleAttribute r3 = new EModuleAttribute("Base", 2, 2);
        Base = r3;
        EModuleAttribute r5 = new EModuleAttribute("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EModuleAttribute[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EModuleAttribute.class);
    }

    private EModuleAttribute(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EModuleAttribute fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return Base;
    L12:
        return Chat;
    L14:
        return Mixing;
    }

    public static EModuleAttribute valueOf(String r1) {
        return (EModuleAttribute) Enum.valueOf(EModuleAttribute.class, r1);
    }

    public static EModuleAttribute[] values() {
        return (EModuleAttribute[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
