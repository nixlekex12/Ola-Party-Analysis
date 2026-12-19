package common;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum DetailTypeURI extends Enum<DetailTypeURI> implements WireEnum {
    private static final /* synthetic */ DetailTypeURI[] $VALUES = null;
    public static final ProtoAdapter<DetailTypeURI> ADAPTER = null;
    public static final DetailTypeURI DETAIL_TYPE_URI_LOCALIZE_MESSAGE = null;
    public static final DetailTypeURI DETAIL_TYPE_URI_UNSPECIFIED = null;
    public static final DetailTypeURI UNRECOGNIZED = null;
    private final int value;

    static {
        DetailTypeURI r0 = new DetailTypeURI("DETAIL_TYPE_URI_UNSPECIFIED", 0, 0);
        DETAIL_TYPE_URI_UNSPECIFIED = r0;
        DetailTypeURI r1 = new DetailTypeURI("DETAIL_TYPE_URI_LOCALIZE_MESSAGE", 1, 1);
        DETAIL_TYPE_URI_LOCALIZE_MESSAGE = r1;
        DetailTypeURI r3 = new DetailTypeURI("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new DetailTypeURI[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(DetailTypeURI.class);
    }

    private DetailTypeURI(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DetailTypeURI fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return DETAIL_TYPE_URI_LOCALIZE_MESSAGE;
    L10:
        return DETAIL_TYPE_URI_UNSPECIFIED;
    }

    public static DetailTypeURI valueOf(String r1) {
        return (DetailTypeURI) Enum.valueOf(DetailTypeURI.class, r1);
    }

    public static DetailTypeURI[] values() {
        return (DetailTypeURI[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
