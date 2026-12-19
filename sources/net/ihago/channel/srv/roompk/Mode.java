package net.ihago.channel.srv.roompk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Mode extends Enum<Mode> implements WireEnum {
    private static final /* synthetic */ Mode[] $VALUES = null;
    public static final ProtoAdapter<Mode> ADAPTER = null;
    public static final Mode MODE_4v4 = null;
    public static final Mode MODE_8v8 = null;
    public static final Mode MODE_NONE = null;
    public static final Mode UNRECOGNIZED = null;
    private final int value;

    static {
        Mode r0 = new Mode("MODE_NONE", 0, 0);
        MODE_NONE = r0;
        Mode r1 = new Mode("MODE_4v4", 1, 44);
        MODE_4v4 = r1;
        Mode r3 = new Mode("MODE_8v8", 2, 88);
        MODE_8v8 = r3;
        Mode r5 = new Mode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new Mode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(Mode.class);
    }

    private Mode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Mode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 44) goto L12;
        if (r1 == 88) goto L10;
        return UNRECOGNIZED;
    L10:
        return MODE_8v8;
    L12:
        return MODE_4v4;
    L14:
        return MODE_NONE;
    }

    public static Mode valueOf(String r1) {
        return (Mode) Enum.valueOf(Mode.class, r1);
    }

    public static Mode[] values() {
        return (Mode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
