package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EntranceTab extends AndroidMessage<EntranceTab, Builder> {
    public static final ProtoAdapter<EntranceTab> ADAPTER = null;
    public static final Parcelable.Creator<EntranceTab> CREATOR = null;
    public static final Integer DEFAULT_CAT_ID = null;
    public static final Long DEFAULT_CHANNEL_COUNT = null;
    public static final Long DEFAULT_ID = null;
    public static final Integer DEFAULT_POS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer cat_id;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", tag = 4)
    public final RoomTabItem channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long channel_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer pos;

    public static final class Builder extends Message.Builder<EntranceTab, Builder> {
        public int cat_id;
        public RoomTabItem channel;
        public long channel_count;
        public long id;
        public int pos;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EntranceTab build() {
            return new EntranceTab(Long.valueOf(this.id), Integer.valueOf(this.pos), Integer.valueOf(this.cat_id), this.channel, Long.valueOf(this.channel_count), super.buildUnknownFields());
        }

        public Builder cat_id(Integer r1) {
            this.cat_id = r1.intValue();
            return this;
        }

        public Builder channel(RoomTabItem r1) {
            this.channel = r1;
            return this;
        }

        public Builder channel_count(Long r3) {
            this.channel_count = r3.longValue();
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder pos(Integer r1) {
            this.pos = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<EntranceTab> r0 = ProtoAdapter.newMessageAdapter(EntranceTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_POS = 0;
        DEFAULT_CAT_ID = 0;
        DEFAULT_CHANNEL_COUNT = 0L;
    }

    public EntranceTab(Long r8, Integer r9, Integer r10, RoomTabItem r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public EntranceTab(Long r2, Integer r3, Integer r4, RoomTabItem r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.id = r2;
        this.pos = r3;
        this.cat_id = r4;
        this.channel = r5;
        this.channel_count = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EntranceTab) == true) goto L8;
        return false;
    L8:
        EntranceTab r6 = (EntranceTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L21;
        if (Internal.equals(this.pos, r6.pos) == false) goto L21;
        if (Internal.equals(this.cat_id, r6.cat_id) == false) goto L21;
        if (Internal.equals(this.channel, r6.channel) == false) goto L21;
        if (Internal.equals(this.channel_count, r6.channel_count) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.pos;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.cat_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        RoomTabItem r12 = this.channel;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.channel_count;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.longValue();
        r0.pos = this.pos.intValue();
        r0.cat_id = this.cat_id.intValue();
        r0.channel = this.channel;
        r0.channel_count = this.channel_count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
