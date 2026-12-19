package net.ihago.money.api.anchortask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NotifyUri extends Enum<NotifyUri> implements WireEnum {
    private static final /* synthetic */ NotifyUri[] $VALUES = null;
    public static final ProtoAdapter<NotifyUri> ADAPTER = null;
    public static final NotifyUri UNRECOGNIZED = null;
    public static final NotifyUri kUriEntranceInfoChange = null;
    public static final NotifyUri kUriFansBox = null;
    public static final NotifyUri kUriGuidePop = null;
    public static final NotifyUri kUriGuideSide = null;
    public static final NotifyUri kUriHappyGameStart = null;
    public static final NotifyUri kUriHappyGameStop = null;
    public static final NotifyUri kUriNone = null;
    private final int value;

    static {
        NotifyUri r0 = new NotifyUri("kUriNone", 0, 0);
        kUriNone = r0;
        NotifyUri r1 = new NotifyUri("kUriEntranceInfoChange", 1, 1);
        kUriEntranceInfoChange = r1;
        NotifyUri r3 = new NotifyUri("kUriHappyGameStart", 2, 2);
        kUriHappyGameStart = r3;
        NotifyUri r5 = new NotifyUri("kUriHappyGameStop", 3, 3);
        kUriHappyGameStop = r5;
        NotifyUri r7 = new NotifyUri("kUriGuidePop", 4, 4);
        kUriGuidePop = r7;
        NotifyUri r9 = new NotifyUri("kUriGuideSide", 5, 5);
        kUriGuideSide = r9;
        NotifyUri r11 = new NotifyUri("kUriFansBox", 6, 6);
        kUriFansBox = r11;
        NotifyUri r13 = new NotifyUri("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new NotifyUri[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(NotifyUri.class);
    }

    private NotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NotifyUri fromValue(int r0) {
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
        return kUriFansBox;
    L8:
        return kUriGuideSide;
    L10:
        return kUriGuidePop;
    L12:
        return kUriHappyGameStop;
    L14:
        return kUriHappyGameStart;
    L16:
        return kUriEntranceInfoChange;
    L18:
        return kUriNone;
    }

    public static NotifyUri valueOf(String r1) {
        return (NotifyUri) Enum.valueOf(NotifyUri.class, r1);
    }

    public static NotifyUri[] values() {
        return (NotifyUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
