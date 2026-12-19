package net.ihago.channel.srv.callact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GetActsByPidFlag extends Enum<GetActsByPidFlag> implements WireEnum {
    private static final /* synthetic */ GetActsByPidFlag[] $VALUES = null;
    public static final ProtoAdapter<GetActsByPidFlag> ADAPTER = null;
    public static final GetActsByPidFlag GABPF_NONE = null;
    public static final GetActsByPidFlag GABPF_ONGOING_OR_WAIT = null;
    public static final GetActsByPidFlag UNRECOGNIZED = null;
    private final int value;

    static {
        GetActsByPidFlag r0 = new GetActsByPidFlag("GABPF_NONE", 0, 0);
        GABPF_NONE = r0;
        GetActsByPidFlag r1 = new GetActsByPidFlag("GABPF_ONGOING_OR_WAIT", 1, 1);
        GABPF_ONGOING_OR_WAIT = r1;
        GetActsByPidFlag r3 = new GetActsByPidFlag("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new GetActsByPidFlag[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(GetActsByPidFlag.class);
    }

    private GetActsByPidFlag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GetActsByPidFlag fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return GABPF_ONGOING_OR_WAIT;
    L10:
        return GABPF_NONE;
    }

    public static GetActsByPidFlag valueOf(String r1) {
        return (GetActsByPidFlag) Enum.valueOf(GetActsByPidFlag.class, r1);
    }

    public static GetActsByPidFlag[] values() {
        return (GetActsByPidFlag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
