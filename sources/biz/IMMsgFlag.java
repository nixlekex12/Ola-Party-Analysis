package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum IMMsgFlag extends Enum<IMMsgFlag> implements WireEnum {
    private static final /* synthetic */ IMMsgFlag[] $VALUES = null;
    public static final ProtoAdapter<IMMsgFlag> ADAPTER = null;
    public static final IMMsgFlag IMF_HIDE = null;
    public static final IMMsgFlag IMF_NO_FORWARD = null;
    public static final IMMsgFlag IMF_ROBOT = null;
    public static final IMMsgFlag IMF_SIGNAL = null;
    public static final IMMsgFlag IMF_SYS = null;
    public static final IMMsgFlag IMF_TOUSER = null;
    public static final IMMsgFlag UNRECOGNIZED = null;
    private final int value;

    static {
        IMMsgFlag r0 = new IMMsgFlag("IMF_SYS", 0, 0);
        IMF_SYS = r0;
        IMMsgFlag r1 = new IMMsgFlag("IMF_HIDE", 1, 1);
        IMF_HIDE = r1;
        IMMsgFlag r3 = new IMMsgFlag("IMF_NO_FORWARD", 2, 2);
        IMF_NO_FORWARD = r3;
        IMMsgFlag r5 = new IMMsgFlag("IMF_ROBOT", 3, 3);
        IMF_ROBOT = r5;
        IMMsgFlag r7 = new IMMsgFlag("IMF_SIGNAL", 4, 4);
        IMF_SIGNAL = r7;
        IMMsgFlag r9 = new IMMsgFlag("IMF_TOUSER", 5, 5);
        IMF_TOUSER = r9;
        IMMsgFlag r11 = new IMMsgFlag("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new IMMsgFlag[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(IMMsgFlag.class);
    }

    private IMMsgFlag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static IMMsgFlag fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return IMF_TOUSER;
    L18:
        return IMF_SIGNAL;
    L20:
        return IMF_ROBOT;
    L22:
        return IMF_NO_FORWARD;
    L24:
        return IMF_HIDE;
    L26:
        return IMF_SYS;
    }

    public static IMMsgFlag valueOf(String r1) {
        return (IMMsgFlag) Enum.valueOf(IMMsgFlag.class, r1);
    }

    public static IMMsgFlag[] values() {
        return (IMMsgFlag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
