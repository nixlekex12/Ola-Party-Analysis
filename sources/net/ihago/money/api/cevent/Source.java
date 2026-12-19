package net.ihago.money.api.cevent;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Source extends Enum<Source> implements WireEnum {
    private static final /* synthetic */ Source[] $VALUES = null;
    public static final ProtoAdapter<Source> ADAPTER = null;
    public static final Source Client = null;
    public static final Source Server = null;
    public static final Source UNRECOGNIZED = null;
    private final int value;

    static {
        Source r0 = new Source("Server", 0, 0);
        Server = r0;
        Source r1 = new Source("Client", 1, 1);
        Client = r1;
        Source r3 = new Source("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new Source[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(Source.class);
    }

    private Source(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Source fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return Client;
    L10:
        return Server;
    }

    public static Source valueOf(String r1) {
        return (Source) Enum.valueOf(Source.class, r1);
    }

    public static Source[] values() {
        return (Source[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
