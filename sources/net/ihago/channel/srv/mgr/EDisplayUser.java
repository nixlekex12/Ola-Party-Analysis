package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EDisplayUser extends Enum<EDisplayUser> implements WireEnum {
    private static final /* synthetic */ EDisplayUser[] $VALUES = null;
    public static final ProtoAdapter<EDisplayUser> ADAPTER = null;
    public static final EDisplayUser All = null;
    public static final EDisplayUser NewChannleUser = null;
    public static final EDisplayUser OldChannelUser = null;
    public static final EDisplayUser UNRECOGNIZED = null;
    private final int value;

    static {
        EDisplayUser r0 = new EDisplayUser("All", 0, 0);
        All = r0;
        EDisplayUser r1 = new EDisplayUser("NewChannleUser", 1, 1);
        NewChannleUser = r1;
        EDisplayUser r3 = new EDisplayUser("OldChannelUser", 2, 2);
        OldChannelUser = r3;
        EDisplayUser r5 = new EDisplayUser("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EDisplayUser[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EDisplayUser.class);
    }

    private EDisplayUser(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EDisplayUser fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return OldChannelUser;
    L12:
        return NewChannleUser;
    L14:
        return All;
    }

    public static EDisplayUser valueOf(String r1) {
        return (EDisplayUser) Enum.valueOf(EDisplayUser.class, r1);
    }

    public static EDisplayUser[] values() {
        return (EDisplayUser[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
