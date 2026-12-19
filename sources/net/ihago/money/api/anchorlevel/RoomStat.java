package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomStat extends AndroidMessage<RoomStat, Builder> {
    public static final ProtoAdapter<RoomStat> ADAPTER = null;
    public static final Parcelable.Creator<RoomStat> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.StatInfo#ADAPTER", tag = 3)
    public final StatInfo all;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.StatInfo#ADAPTER", tag = 2)
    public final StatInfo live;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.StatInfo#ADAPTER", tag = 1)
    public final StatInfo party;

    public static final class Builder extends Message.Builder<RoomStat, Builder> {
        public StatInfo all;
        public StatInfo live;
        public StatInfo party;

        public Builder() {
        }

        public Builder all(StatInfo r1) {
            this.all = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomStat build() {
            return new RoomStat(this.party, this.live, this.all, super.buildUnknownFields());
        }

        public Builder live(StatInfo r1) {
            this.live = r1;
            return this;
        }

        public Builder party(StatInfo r1) {
            this.party = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomStat> r0 = ProtoAdapter.newMessageAdapter(RoomStat.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RoomStat(StatInfo r2, StatInfo r3, StatInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RoomStat(StatInfo r2, StatInfo r3, StatInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.party = r2;
        this.live = r3;
        this.all = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomStat) == true) goto L8;
        return false;
    L8:
        RoomStat r6 = (RoomStat) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.party, r6.party) == false) goto L17;
        if (Internal.equals(this.live, r6.live) == false) goto L17;
        if (Internal.equals(this.all, r6.all) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        StatInfo r2 = this.party;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        StatInfo r6 = this.live;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        StatInfo r9 = this.all;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.party = this.party;
        r0.live = this.live;
        r0.all = this.all;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
