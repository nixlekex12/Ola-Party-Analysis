package net.ihago.money.api.theme3d;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri URI_NONE = null;
    public static final Uri URI_ROOM_LV_CHANGE = null;
    public static final Uri URI_SET_FUR_LV_OUT_SHOW = null;
    public static final Uri URI_UPGRADE_END = null;
    public static final Uri URI_UPGRADE_START = null;
    private final int value;

    static {
        Uri r0 = new Uri("URI_NONE", 0, 0);
        URI_NONE = r0;
        Uri r1 = new Uri("URI_UPGRADE_START", 1, 1);
        URI_UPGRADE_START = r1;
        Uri r3 = new Uri("URI_UPGRADE_END", 2, 2);
        URI_UPGRADE_END = r3;
        Uri r5 = new Uri("URI_ROOM_LV_CHANGE", 3, 3);
        URI_ROOM_LV_CHANGE = r5;
        Uri r7 = new Uri("URI_SET_FUR_LV_OUT_SHOW", 4, 4);
        URI_SET_FUR_LV_OUT_SHOW = r7;
        Uri r9 = new Uri("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return URI_SET_FUR_LV_OUT_SHOW;
    L16:
        return URI_ROOM_LV_CHANGE;
    L18:
        return URI_UPGRADE_END;
    L20:
        return URI_UPGRADE_START;
    L22:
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
