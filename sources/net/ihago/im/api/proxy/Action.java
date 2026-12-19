package net.ihago.im.api.proxy;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Action extends Enum<Action> implements WireEnum {
    private static final /* synthetic */ Action[] $VALUES = null;
    public static final Action ACTION_NONE = null;
    public static final ProtoAdapter<Action> ADAPTER = null;
    public static final Action UNRECOGNIZED = null;
    private final int value;

    static {
        Action r0 = new Action("ACTION_NONE", 0, 0);
        ACTION_NONE = r0;
        Action r1 = new Action("UNRECOGNIZED", 1, -1);
        UNRECOGNIZED = r1;
        $VALUES = new Action[]{r0, r1};
        ADAPTER = ProtoAdapter.newEnumAdapter(Action.class);
    }

    private Action(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Action fromValue(int r0) {
        if (r0 == 0) goto L6;
        return UNRECOGNIZED;
    L6:
        return ACTION_NONE;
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
