package net.ihago.channel.srv.themeroom;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri URI_ACTIVE_CO_TASK = null;
    public static final Uri URI_APPLY_OPEN_NEW_THEME = null;
    public static final Uri URI_CHANGE_OWNER = null;
    public static final Uri URI_CLOSE_THEME = null;
    public static final Uri URI_CO_TASK_FAILED = null;
    public static final Uri URI_NEARLY_CLOSED = null;
    public static final Uri URI_NONE = null;
    public static final Uri URI_OPEN_THEME = null;
    public static final Uri URI_UPGRADE_CO_TASK = null;
    public static final Uri URI_UPGRADE_PROGRESS = null;
    public static final Uri URI_UPGRADE_SUCCESS = null;
    private final int value;

    static {
        Uri r0 = new Uri("URI_NONE", 0, 0);
        URI_NONE = r0;
        Uri r1 = new Uri("URI_OPEN_THEME", 1, 1);
        URI_OPEN_THEME = r1;
        Uri r3 = new Uri("URI_UPGRADE_PROGRESS", 2, 2);
        URI_UPGRADE_PROGRESS = r3;
        Uri r5 = new Uri("URI_UPGRADE_SUCCESS", 3, 3);
        URI_UPGRADE_SUCCESS = r5;
        Uri r7 = new Uri("URI_CLOSE_THEME", 4, 4);
        URI_CLOSE_THEME = r7;
        Uri r9 = new Uri("URI_NEARLY_CLOSED", 5, 5);
        URI_NEARLY_CLOSED = r9;
        Uri r11 = new Uri("URI_CHANGE_OWNER", 6, 6);
        URI_CHANGE_OWNER = r11;
        Uri r13 = new Uri("URI_ACTIVE_CO_TASK", 7, 11);
        URI_ACTIVE_CO_TASK = r13;
        Uri r15 = new Uri("URI_UPGRADE_CO_TASK", 8, 12);
        URI_UPGRADE_CO_TASK = r15;
        Uri r14 = new Uri("URI_CO_TASK_FAILED", 9, 13);
        URI_CO_TASK_FAILED = r14;
        Uri r4 = new Uri("URI_APPLY_OPEN_NEW_THEME", 10, 14);
        URI_APPLY_OPEN_NEW_THEME = r4;
        Uri r2 = new Uri("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r2;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r4, r2};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        switch(r0) {
            case 0: goto L26;
            case 1: goto L24;
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L4;
            case 8: goto L4;
            case 9: goto L4;
            case 10: goto L4;
            case 11: goto L12;
            case 12: goto L10;
            case 13: goto L8;
            case 14: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return URI_APPLY_OPEN_NEW_THEME;
    L8:
        return URI_CO_TASK_FAILED;
    L10:
        return URI_UPGRADE_CO_TASK;
    L12:
        return URI_ACTIVE_CO_TASK;
    L14:
        return URI_CHANGE_OWNER;
    L16:
        return URI_NEARLY_CLOSED;
    L18:
        return URI_CLOSE_THEME;
    L20:
        return URI_UPGRADE_SUCCESS;
    L22:
        return URI_UPGRADE_PROGRESS;
    L24:
        return URI_OPEN_THEME;
    L26:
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
