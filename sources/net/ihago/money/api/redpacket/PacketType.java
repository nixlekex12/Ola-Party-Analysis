package net.ihago.money.api.redpacket;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PacketType extends Enum<PacketType> implements WireEnum {
    private static final /* synthetic */ PacketType[] $VALUES = null;
    public static final ProtoAdapter<PacketType> ADAPTER = null;
    public static final PacketType Normal = null;
    public static final PacketType Official = null;
    public static final PacketType UNRECOGNIZED = null;
    private final int value;

    static {
        PacketType r0 = new PacketType("Normal", 0, 0);
        Normal = r0;
        PacketType r1 = new PacketType("Official", 1, 1);
        Official = r1;
        PacketType r3 = new PacketType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new PacketType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(PacketType.class);
    }

    private PacketType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PacketType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return Official;
    L10:
        return Normal;
    }

    public static PacketType valueOf(String r1) {
        return (PacketType) Enum.valueOf(PacketType.class, r1);
    }

    public static PacketType[] values() {
        return (PacketType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
