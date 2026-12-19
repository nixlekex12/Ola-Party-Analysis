package ikxd.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Action extends Enum<Action> implements WireEnum {
    private static final /* synthetic */ Action[] $VALUES = null;
    public static final ProtoAdapter<Action> ADAPTER = null;
    public static final Action UNRECOGNIZED = null;
    public static final Action kAction_Add = null;
    public static final Action kAction_UNKNOWN = null;
    private final int value;

    static {
        Action r0 = new Action("kAction_UNKNOWN", 0, 0);
        kAction_UNKNOWN = r0;
        Action r1 = new Action("kAction_Add", 1, 1);
        kAction_Add = r1;
        Action r3 = new Action("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new Action[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(Action.class);
    }

    private Action(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Action fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kAction_Add;
    L10:
        return kAction_UNKNOWN;
    }

    public static Action valueOf(String r1) {
        return (Action) Enum.valueOf(Action.class, r1);
    }

    public static Action[] values() {
        return (Action[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
