package ikxd.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Offical extends Enum<Offical> implements WireEnum {
    private static final /* synthetic */ Offical[] $VALUES = null;
    public static final ProtoAdapter<Offical> ADAPTER = null;
    public static final Offical UNRECOGNIZED = null;
    public static final Offical kOfficalActivity = null;
    public static final Offical kOfficalBBS = null;
    public static final Offical kOfficalContentSecurity = null;
    public static final Offical kOfficalCustomerService = null;
    public static final Offical kOfficalGamePublic = null;
    public static final Offical kOfficalRevenue = null;
    public static final Offical kOfficalSigningAssisatant = null;
    public static final Offical kOfficalUnknown = null;
    public static final Offical kOfficalWolf = null;
    private final int value;

    static {
        Offical r0 = new Offical("kOfficalUnknown", 0, 0);
        kOfficalUnknown = r0;
        Offical r1 = new Offical("kOfficalWolf", 1, 10);
        kOfficalWolf = r1;
        Offical r3 = new Offical("kOfficalGamePublic", 2, 11);
        kOfficalGamePublic = r3;
        Offical r6 = new Offical("kOfficalBBS", 3, 12);
        kOfficalBBS = r6;
        Offical r8 = new Offical("kOfficalRevenue", 4, 13);
        kOfficalRevenue = r8;
        Offical r10 = new Offical("kOfficalSigningAssisatant", 5, 14);
        kOfficalSigningAssisatant = r10;
        Offical r12 = new Offical("kOfficalCustomerService", 6, 15);
        kOfficalCustomerService = r12;
        Offical r13 = new Offical("kOfficalContentSecurity", 7, 16);
        kOfficalContentSecurity = r13;
        Offical r11 = new Offical("kOfficalActivity", 8, 17);
        kOfficalActivity = r11;
        Offical r9 = new Offical("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r9;
        $VALUES = new Offical[]{r0, r1, r3, r6, r8, r10, r12, r13, r11, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(Offical.class);
    }

    private Offical(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Offical fromValue(int r0) {
        if (r0 == 0) goto L23;
        switch(r0) {
            case 10: goto L21;
            case 11: goto L19;
            case 12: goto L17;
            case 13: goto L15;
            case 14: goto L13;
            case 15: goto L11;
            case 16: goto L9;
            case 17: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return kOfficalActivity;
    L9:
        return kOfficalContentSecurity;
    L11:
        return kOfficalCustomerService;
    L13:
        return kOfficalSigningAssisatant;
    L15:
        return kOfficalRevenue;
    L17:
        return kOfficalBBS;
    L19:
        return kOfficalGamePublic;
    L21:
        return kOfficalWolf;
    L23:
        return kOfficalUnknown;
    }

    public static Offical valueOf(String r1) {
        return (Offical) Enum.valueOf(Offical.class, r1);
    }

    public static Offical[] values() {
        return (Offical[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
