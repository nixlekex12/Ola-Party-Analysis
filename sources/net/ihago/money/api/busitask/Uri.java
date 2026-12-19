package net.ihago.money.api.busitask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri URI_BOX_REWARD = null;
    public static final Uri URI_NONE = null;
    public static final Uri URI_PROGRESS_CHANGE = null;
    private final int value;

    static {
        Uri r0 = new Uri("URI_NONE", 0, 0);
        URI_NONE = r0;
        Uri r1 = new Uri("URI_PROGRESS_CHANGE", 1, 1);
        URI_PROGRESS_CHANGE = r1;
        Uri r3 = new Uri("URI_BOX_REWARD", 2, 2);
        URI_BOX_REWARD = r3;
        Uri r5 = new Uri("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new Uri[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return URI_BOX_REWARD;
    L12:
        return URI_PROGRESS_CHANGE;
    L14:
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
