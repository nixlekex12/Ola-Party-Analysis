package net.ihago.channel.srv.secretcall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MatchChannel extends Enum<MatchChannel> implements WireEnum {
    private static final /* synthetic */ MatchChannel[] $VALUES = null;
    public static final ProtoAdapter<MatchChannel> ADAPTER = null;
    public static final MatchChannel CHANNEL_INVITE = null;
    public static final MatchChannel CHANNEL_NONE = null;
    public static final MatchChannel UNRECOGNIZED = null;
    private final int value;

    static {
        MatchChannel r0 = new MatchChannel("CHANNEL_NONE", 0, 0);
        CHANNEL_NONE = r0;
        MatchChannel r1 = new MatchChannel("CHANNEL_INVITE", 1, 1);
        CHANNEL_INVITE = r1;
        MatchChannel r3 = new MatchChannel("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new MatchChannel[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(MatchChannel.class);
    }

    private MatchChannel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MatchChannel fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return CHANNEL_INVITE;
    L10:
        return CHANNEL_NONE;
    }

    public static MatchChannel valueOf(String r1) {
        return (MatchChannel) Enum.valueOf(MatchChannel.class, r1);
    }

    public static MatchChannel[] values() {
        return (MatchChannel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
