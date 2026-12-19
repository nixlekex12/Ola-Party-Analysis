package net.ihago.money.api.ad3d;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Ad3DUri extends Enum<Ad3DUri> implements WireEnum {
    private static final /* synthetic */ Ad3DUri[] $VALUES = null;
    public static final ProtoAdapter<Ad3DUri> ADAPTER = null;
    public static final Ad3DUri UNRECOGNIZED = null;
    public static final Ad3DUri kUriMotionAdDone = null;
    public static final Ad3DUri kUriNone = null;
    public static final Ad3DUri kUriPropsAdDone = null;
    public static final Ad3DUri kUriSeatAdDone = null;
    private final int value;

    static {
        Ad3DUri r0 = new Ad3DUri("kUriNone", 0, 0);
        kUriNone = r0;
        Ad3DUri r1 = new Ad3DUri("kUriMotionAdDone", 1, 1);
        kUriMotionAdDone = r1;
        Ad3DUri r3 = new Ad3DUri("kUriSeatAdDone", 2, 2);
        kUriSeatAdDone = r3;
        Ad3DUri r5 = new Ad3DUri("kUriPropsAdDone", 3, 3);
        kUriPropsAdDone = r5;
        Ad3DUri r7 = new Ad3DUri("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new Ad3DUri[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(Ad3DUri.class);
    }

    private Ad3DUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Ad3DUri fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kUriPropsAdDone;
    L14:
        return kUriSeatAdDone;
    L16:
        return kUriMotionAdDone;
    L18:
        return kUriNone;
    }

    public static Ad3DUri valueOf(String r1) {
        return (Ad3DUri) Enum.valueOf(Ad3DUri.class, r1);
    }

    public static Ad3DUri[] values() {
        return (Ad3DUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
