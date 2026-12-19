package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri UriCoffersTasksChange = null;
    public static final Uri UriFamilyCall = null;
    public static final Uri UriFamilyCallStart = null;
    public static final Uri UriFamilyUpgrade = null;
    public static final Uri UriHighContributors = null;
    public static final Uri UriLuckyBagCanBeDivided = null;
    public static final Uri UriLuckyBagCreate = null;
    public static final Uri UriLuckyBagExhaust = null;
    public static final Uri UriLuckyBagPrepare = null;
    public static final Uri UriLuckyBagReduce = null;
    public static final Uri UriNone = null;
    private final int value;

    static {
        Uri r0 = new Uri("UriNone", 0, 0);
        UriNone = r0;
        Uri r1 = new Uri("UriLuckyBagCreate", 1, 1);
        UriLuckyBagCreate = r1;
        Uri r3 = new Uri("UriLuckyBagReduce", 2, 2);
        UriLuckyBagReduce = r3;
        Uri r5 = new Uri("UriLuckyBagExhaust", 3, 3);
        UriLuckyBagExhaust = r5;
        Uri r7 = new Uri("UriLuckyBagPrepare", 4, 4);
        UriLuckyBagPrepare = r7;
        Uri r9 = new Uri("UriLuckyBagCanBeDivided", 5, 5);
        UriLuckyBagCanBeDivided = r9;
        Uri r11 = new Uri("UriHighContributors", 6, 11);
        UriHighContributors = r11;
        Uri r13 = new Uri("UriFamilyUpgrade", 7, 12);
        UriFamilyUpgrade = r13;
        Uri r14 = new Uri("UriFamilyCall", 8, 13);
        UriFamilyCall = r14;
        Uri r6 = new Uri("UriFamilyCallStart", 9, 14);
        UriFamilyCallStart = r6;
        Uri r4 = new Uri("UriCoffersTasksChange", 10, 21);
        UriCoffersTasksChange = r4;
        Uri r2 = new Uri("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r2;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r14, r6, r4, r2};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r1) {
        if (r1 == 0) goto L39;
        if (r1 == 1) goto L37;
        if (r1 == 2) goto L35;
        if (r1 == 3) goto L33;
        if (r1 == 4) goto L31;
        if (r1 == 5) goto L29;
        if (r1 == 21) goto L27;
        switch(r1) {
            case 11: goto L25;
            case 12: goto L23;
            case 13: goto L21;
            case 14: goto L19;
            default: goto L17;
        };
    L17:
        return UNRECOGNIZED;
    L19:
        return UriFamilyCallStart;
    L21:
        return UriFamilyCall;
    L23:
        return UriFamilyUpgrade;
    L25:
        return UriHighContributors;
    L27:
        return UriCoffersTasksChange;
    L29:
        return UriLuckyBagCanBeDivided;
    L31:
        return UriLuckyBagPrepare;
    L33:
        return UriLuckyBagExhaust;
    L35:
        return UriLuckyBagReduce;
    L37:
        return UriLuckyBagCreate;
    L39:
        return UriNone;
    }

    public static Uri valueOf(String r1) {
        return (Uri) Enum.valueOf(Uri.class, r1);
    }

    public static Uri[] values() {
        return (Uri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
