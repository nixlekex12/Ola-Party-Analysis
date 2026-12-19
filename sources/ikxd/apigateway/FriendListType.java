package ikxd.apigateway;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum FriendListType extends Enum<FriendListType> implements WireEnum {
    private static final /* synthetic */ FriendListType[] $VALUES = null;
    public static final ProtoAdapter<FriendListType> ADAPTER = null;
    public static final FriendListType EBifollow = null;
    public static final FriendListType EContacts = null;
    public static final FriendListType EFB = null;
    public static final FriendListType EFollow = null;
    public static final FriendListType EHago = null;
    public static final FriendListType EInvite = null;
    public static final FriendListType EInvited = null;
    public static final FriendListType ELatentFriend = null;
    public static final FriendListType ELike = null;
    public static final FriendListType EMaster = null;
    public static final FriendListType ENearby = null;
    public static final FriendListType EZalo = null;
    public static final FriendListType UNRECOGNIZED = null;
    private final int value;

    static {
        FriendListType r0 = new FriendListType("EFB", 0, 0);
        EFB = r0;
        FriendListType r1 = new FriendListType("EContacts", 1, 1);
        EContacts = r1;
        FriendListType r3 = new FriendListType("ENearby", 2, 2);
        ENearby = r3;
        FriendListType r5 = new FriendListType("EHago", 3, 3);
        EHago = r5;
        FriendListType r7 = new FriendListType("EMaster", 4, 4);
        EMaster = r7;
        FriendListType r9 = new FriendListType("EInvite", 5, 5);
        EInvite = r9;
        FriendListType r11 = new FriendListType("EInvited", 6, 6);
        EInvited = r11;
        FriendListType r13 = new FriendListType("EBifollow", 7, 7);
        EBifollow = r13;
        FriendListType r15 = new FriendListType("ELike", 8, 8);
        ELike = r15;
        FriendListType r14 = new FriendListType("EZalo", 9, 9);
        EZalo = r14;
        FriendListType r12 = new FriendListType("EFollow", 10, 10);
        EFollow = r12;
        FriendListType r10 = new FriendListType("ELatentFriend", 11, 11);
        ELatentFriend = r10;
        FriendListType r8 = new FriendListType("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r8;
        $VALUES = new FriendListType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(FriendListType.class);
    }

    private FriendListType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FriendListType fromValue(int r0) {
        switch(r0) {
            case 0: goto L28;
            case 1: goto L26;
            case 2: goto L24;
            case 3: goto L22;
            case 4: goto L20;
            case 5: goto L18;
            case 6: goto L16;
            case 7: goto L14;
            case 8: goto L12;
            case 9: goto L10;
            case 10: goto L8;
            case 11: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return ELatentFriend;
    L8:
        return EFollow;
    L10:
        return EZalo;
    L12:
        return ELike;
    L14:
        return EBifollow;
    L16:
        return EInvited;
    L18:
        return EInvite;
    L20:
        return EMaster;
    L22:
        return EHago;
    L24:
        return ENearby;
    L26:
        return EContacts;
    L28:
        return EFB;
    }

    public static FriendListType valueOf(String r1) {
        return (FriendListType) Enum.valueOf(FriendListType.class, r1);
    }

    public static FriendListType[] values() {
        return (FriendListType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
