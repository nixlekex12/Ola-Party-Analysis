package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SeatPattern extends Enum<SeatPattern> implements WireEnum {
    private static final /* synthetic */ SeatPattern[] $VALUES = null;
    public static final ProtoAdapter<SeatPattern> ADAPTER = null;
    public static final SeatPattern ESP_CELEBRATE_NINE = null;
    public static final SeatPattern ESP_CELEBRATE_TEN = null;
    public static final SeatPattern ESP_CHAT_EIGHT = null;
    public static final SeatPattern ESP_CHAT_TEN = null;
    public static final SeatPattern ESP_CHAT_TWELVE = null;
    public static final SeatPattern ESP_CHAT_TWO_FIVE_FIVE = null;
    public static final SeatPattern ESP_CHAT_TWO_FOUR_FOUR = null;
    public static final SeatPattern ESP_NONE = null;
    public static final SeatPattern UNRECOGNIZED = null;
    private final int value;

    static {
        SeatPattern r0 = new SeatPattern("ESP_NONE", 0, 0);
        ESP_NONE = r0;
        SeatPattern r1 = new SeatPattern("ESP_CHAT_EIGHT", 1, 1);
        ESP_CHAT_EIGHT = r1;
        SeatPattern r3 = new SeatPattern("ESP_CHAT_TEN", 2, 2);
        ESP_CHAT_TEN = r3;
        SeatPattern r5 = new SeatPattern("ESP_CHAT_TWELVE", 3, 3);
        ESP_CHAT_TWELVE = r5;
        SeatPattern r7 = new SeatPattern("ESP_CHAT_TWO_FOUR_FOUR", 4, 4);
        ESP_CHAT_TWO_FOUR_FOUR = r7;
        SeatPattern r9 = new SeatPattern("ESP_CHAT_TWO_FIVE_FIVE", 5, 5);
        ESP_CHAT_TWO_FIVE_FIVE = r9;
        SeatPattern r11 = new SeatPattern("ESP_CELEBRATE_NINE", 6, 6);
        ESP_CELEBRATE_NINE = r11;
        SeatPattern r13 = new SeatPattern("ESP_CELEBRATE_TEN", 7, 7);
        ESP_CELEBRATE_TEN = r13;
        SeatPattern r15 = new SeatPattern("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r15;
        $VALUES = new SeatPattern[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(SeatPattern.class);
    }

    private SeatPattern(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SeatPattern fromValue(int r0) {
        switch(r0) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return ESP_CELEBRATE_TEN;
    L8:
        return ESP_CELEBRATE_NINE;
    L10:
        return ESP_CHAT_TWO_FIVE_FIVE;
    L12:
        return ESP_CHAT_TWO_FOUR_FOUR;
    L14:
        return ESP_CHAT_TWELVE;
    L16:
        return ESP_CHAT_TEN;
    L18:
        return ESP_CHAT_EIGHT;
    L20:
        return ESP_NONE;
    }

    public static SeatPattern valueOf(String r1) {
        return (SeatPattern) Enum.valueOf(SeatPattern.class, r1);
    }

    public static SeatPattern[] values() {
        return (SeatPattern[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
