package net.ihago.ktv.srv.popularity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri URI_NONE = null;
    public static final Uri URI_POP_LEVEL_DOWN_MSG = null;
    public static final Uri URI_POP_LEVEL_UP_MSG = null;
    public static final Uri URI_POP_SING_BEGIN_MSG = null;
    public static final Uri URI_POP_SING_END_MSG = null;
    public static final Uri URI_POP_STAGE_CHANGE_MSG = null;
    public static final Uri URI_POP_STAGE_UP_MSG = null;
    private final int value;

    static {
        Uri r0 = new Uri("URI_NONE", 0, 0);
        URI_NONE = r0;
        Uri r1 = new Uri("URI_POP_STAGE_CHANGE_MSG", 1, 1);
        URI_POP_STAGE_CHANGE_MSG = r1;
        Uri r3 = new Uri("URI_POP_STAGE_UP_MSG", 2, 2);
        URI_POP_STAGE_UP_MSG = r3;
        Uri r5 = new Uri("URI_POP_SING_END_MSG", 3, 3);
        URI_POP_SING_END_MSG = r5;
        Uri r7 = new Uri("URI_POP_LEVEL_UP_MSG", 4, 4);
        URI_POP_LEVEL_UP_MSG = r7;
        Uri r9 = new Uri("URI_POP_LEVEL_DOWN_MSG", 5, 5);
        URI_POP_LEVEL_DOWN_MSG = r9;
        Uri r11 = new Uri("URI_POP_SING_BEGIN_MSG", 6, 6);
        URI_POP_SING_BEGIN_MSG = r11;
        Uri r13 = new Uri("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return URI_POP_SING_BEGIN_MSG;
    L8:
        return URI_POP_LEVEL_DOWN_MSG;
    L10:
        return URI_POP_LEVEL_UP_MSG;
    L12:
        return URI_POP_SING_END_MSG;
    L14:
        return URI_POP_STAGE_UP_MSG;
    L16:
        return URI_POP_STAGE_CHANGE_MSG;
    L18:
        return URI_NONE;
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
