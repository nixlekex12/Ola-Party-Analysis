package net.ihago.ktv.api.search;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemRecord extends AndroidMessage<ItemRecord, Builder> {
    public static final ProtoAdapter<ItemRecord> ADAPTER = null;
    public static final Parcelable.Creator<ItemRecord> CREATOR = null;
    public static final Long DEFAULT_CREATED_ON = null;
    public static final Long DEFAULT_REQUEST_COUNT = null;
    public static final Long DEFAULT_SINGO_ACPID = null;
    public static final Long DEFAULT_UPDATED_ON = null;
    public static final Long DEFAULT_WEIGHT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long created_on;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long request_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long singo_acpid;

    @WireField(adapter = "net.ihago.ktv.api.search.Song#ADAPTER", tag = 1)
    public final Song song;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long updated_on;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long weight;

    public static final class Builder extends Message.Builder<ItemRecord, Builder> {
        public long created_on;
        public long request_count;
        public long singo_acpid;
        public Song song;
        public long updated_on;
        public long weight;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemRecord build() {
            return new ItemRecord(this.song, Long.valueOf(this.created_on), Long.valueOf(this.updated_on), Long.valueOf(this.request_count), Long.valueOf(this.weight), Long.valueOf(this.singo_acpid), super.buildUnknownFields());
        }

        public Builder created_on(Long r3) {
            this.created_on = r3.longValue();
            return this;
        }

        public Builder request_count(Long r3) {
            this.request_count = r3.longValue();
            return this;
        }

        public Builder singo_acpid(Long r3) {
            this.singo_acpid = r3.longValue();
            return this;
        }

        public Builder song(Song r1) {
            this.song = r1;
            return this;
        }

        public Builder updated_on(Long r3) {
            this.updated_on = r3.longValue();
            return this;
        }

        public Builder weight(Long r3) {
            this.weight = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ItemRecord> r0 = ProtoAdapter.newMessageAdapter(ItemRecord.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CREATED_ON = 0L;
        DEFAULT_UPDATED_ON = 0L;
        DEFAULT_REQUEST_COUNT = 0L;
        DEFAULT_WEIGHT = 0L;
        DEFAULT_SINGO_ACPID = 0L;
    }

    public ItemRecord(Song r9, Long r10, Long r11, Long r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ItemRecord(Song r2, Long r3, Long r4, Long r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.song = r2;
        this.created_on = r3;
        this.updated_on = r4;
        this.request_count = r5;
        this.weight = r6;
        this.singo_acpid = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemRecord) == true) goto L8;
        return false;
    L8:
        ItemRecord r6 = (ItemRecord) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.song, r6.song) == false) goto L23;
        if (Internal.equals(this.created_on, r6.created_on) == false) goto L23;
        if (Internal.equals(this.updated_on, r6.updated_on) == false) goto L23;
        if (Internal.equals(this.request_count, r6.request_count) == false) goto L23;
        if (Internal.equals(this.weight, r6.weight) == false) goto L23;
        if (Internal.equals(this.singo_acpid, r6.singo_acpid) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Song r2 = this.song;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.created_on;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.updated_on;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.request_count;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.weight;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.singo_acpid;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.song = this.song;
        r0.created_on = this.created_on.longValue();
        r0.updated_on = this.updated_on.longValue();
        r0.request_count = this.request_count.longValue();
        r0.weight = this.weight.longValue();
        r0.singo_acpid = this.singo_acpid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
