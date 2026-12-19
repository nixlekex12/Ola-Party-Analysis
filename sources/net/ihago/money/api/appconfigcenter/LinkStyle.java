package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum LinkStyle extends Enum<LinkStyle> implements WireEnum {
    private static final /* synthetic */ LinkStyle[] $VALUES = null;
    public static final ProtoAdapter<LinkStyle> ADAPTER = null;
    public static final LinkStyle StyleApp = null;
    public static final LinkStyle StyleGame = null;
    public static final LinkStyle StyleGameRoom = null;
    public static final LinkStyle StyleJump = null;
    public static final LinkStyle StyleNothing = null;
    public static final LinkStyle StylePop = null;
    public static final LinkStyle StyleSpinach = null;
    public static final LinkStyle StyleTransparentH5 = null;
    public static final LinkStyle UNRECOGNIZED = null;
    private final int value;

    static {
        LinkStyle r0 = new LinkStyle("StyleJump", 0, 0);
        StyleJump = r0;
        LinkStyle r1 = new LinkStyle("StylePop", 1, 1);
        StylePop = r1;
        LinkStyle r3 = new LinkStyle("StyleNothing", 2, 2);
        StyleNothing = r3;
        LinkStyle r5 = new LinkStyle("StyleApp", 3, 3);
        StyleApp = r5;
        LinkStyle r7 = new LinkStyle("StyleTransparentH5", 4, 4);
        StyleTransparentH5 = r7;
        LinkStyle r9 = new LinkStyle("StyleSpinach", 5, 5);
        StyleSpinach = r9;
        LinkStyle r11 = new LinkStyle("StyleGame", 6, 6);
        StyleGame = r11;
        LinkStyle r13 = new LinkStyle("StyleGameRoom", 7, 7);
        StyleGameRoom = r13;
        LinkStyle r15 = new LinkStyle("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r15;
        $VALUES = new LinkStyle[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(LinkStyle.class);
    }

    private LinkStyle(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static LinkStyle fromValue(int r0) {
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
        return StyleGameRoom;
    L8:
        return StyleGame;
    L10:
        return StyleSpinach;
    L12:
        return StyleTransparentH5;
    L14:
        return StyleApp;
    L16:
        return StyleNothing;
    L18:
        return StylePop;
    L20:
        return StyleJump;
    }

    public static LinkStyle valueOf(String r1) {
        return (LinkStyle) Enum.valueOf(LinkStyle.class, r1);
    }

    public static LinkStyle[] values() {
        return (LinkStyle[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
