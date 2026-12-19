package net.ihago.social.api.discoverpeople;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ConstellationID extends Enum<ConstellationID> implements WireEnum {
    private static final /* synthetic */ ConstellationID[] $VALUES = null;
    public static final ProtoAdapter<ConstellationID> ADAPTER = null;
    public static final ConstellationID Aquarius = null;
    public static final ConstellationID Aries = null;
    public static final ConstellationID Cancer = null;
    public static final ConstellationID Capricorn = null;
    public static final ConstellationID ConstellationNotUsed = null;
    public static final ConstellationID Gemini = null;
    public static final ConstellationID Leo = null;
    public static final ConstellationID Libra = null;
    public static final ConstellationID Pisces = null;
    public static final ConstellationID Sagittarius = null;
    public static final ConstellationID Scorpio = null;
    public static final ConstellationID Taurus = null;
    public static final ConstellationID UNRECOGNIZED = null;
    public static final ConstellationID Virgo = null;
    private final int value;

    static {
        ConstellationID r0 = new ConstellationID("ConstellationNotUsed", 0, 0);
        ConstellationNotUsed = r0;
        ConstellationID r1 = new ConstellationID("Capricorn", 1, 1);
        Capricorn = r1;
        ConstellationID r3 = new ConstellationID("Aquarius", 2, 2);
        Aquarius = r3;
        ConstellationID r5 = new ConstellationID("Pisces", 3, 3);
        Pisces = r5;
        ConstellationID r7 = new ConstellationID("Aries", 4, 4);
        Aries = r7;
        ConstellationID r9 = new ConstellationID("Taurus", 5, 5);
        Taurus = r9;
        ConstellationID r11 = new ConstellationID("Gemini", 6, 6);
        Gemini = r11;
        ConstellationID r13 = new ConstellationID("Cancer", 7, 7);
        Cancer = r13;
        ConstellationID r15 = new ConstellationID("Leo", 8, 8);
        Leo = r15;
        ConstellationID r14 = new ConstellationID("Virgo", 9, 9);
        Virgo = r14;
        ConstellationID r12 = new ConstellationID("Libra", 10, 10);
        Libra = r12;
        ConstellationID r10 = new ConstellationID("Scorpio", 11, 11);
        Scorpio = r10;
        ConstellationID r8 = new ConstellationID("Sagittarius", 12, 12);
        Sagittarius = r8;
        ConstellationID r6 = new ConstellationID("UNRECOGNIZED", 13, -1);
        UNRECOGNIZED = r6;
        $VALUES = new ConstellationID[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(ConstellationID.class);
    }

    private ConstellationID(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ConstellationID fromValue(int r0) {
        switch(r0) {
            case 0: goto L30;
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L18;
            case 7: goto L16;
            case 8: goto L14;
            case 9: goto L12;
            case 10: goto L10;
            case 11: goto L8;
            case 12: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return Sagittarius;
    L8:
        return Scorpio;
    L10:
        return Libra;
    L12:
        return Virgo;
    L14:
        return Leo;
    L16:
        return Cancer;
    L18:
        return Gemini;
    L20:
        return Taurus;
    L22:
        return Aries;
    L24:
        return Pisces;
    L26:
        return Aquarius;
    L28:
        return Capricorn;
    L30:
        return ConstellationNotUsed;
    }

    public static ConstellationID valueOf(String r1) {
        return (ConstellationID) Enum.valueOf(ConstellationID.class, r1);
    }

    public static ConstellationID[] values() {
        return (ConstellationID[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
