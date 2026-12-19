package com.yy.appbase.soloshow;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final enum EnterShowType extends Enum<EnterShowType> {
    private static final /* synthetic */ EnterShowType[] $VALUES = null;
    public static final EnterShowType IM = null;
    public static final EnterShowType PARTY_2D = null;
    public static final EnterShowType PARTY_3D = null;
    public static final EnterShowType PROFILE = null;

    @NotNull
    private final String value;

    private static final /* synthetic */ EnterShowType[] $values() {
        return new EnterShowType[]{IM, PARTY_2D, PARTY_3D, PROFILE};
    }

    static {
        IM = new EnterShowType("IM", 0, "im");
        PARTY_2D = new EnterShowType("PARTY_2D", 1, "partyRoom2d");
        PARTY_3D = new EnterShowType("PARTY_3D", 2, "partyRoom3d");
        PROFILE = new EnterShowType("PROFILE", 3, "profile");
        $VALUES = $values();
    }

    private EnterShowType(String r1, int r2, String r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EnterShowType valueOf(String r1) {
        return (EnterShowType) Enum.valueOf(EnterShowType.class, r1);
    }

    public static EnterShowType[] values() {
        return (EnterShowType[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
