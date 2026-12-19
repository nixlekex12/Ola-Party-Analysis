package net.ihago.money.api.spinach;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Record extends AndroidMessage<Record, Builder> {
    public static final ProtoAdapter<Record> ADAPTER = null;
    public static final Parcelable.Creator<Record> CREATOR = null;
    public static final Integer DEFAULT_CONF_ID = null;
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_RID = "";
    public static final Long DEFAULT_TIME = null;
    public static final Integer DEFAULT_TOTAL_PRICE = null;
    public static final Long DEFAULT_WINNER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conf_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "net.ihago.money.api.spinach.MemberResult#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<MemberResult> results;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String rid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer total_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long winner;

    public static final class Builder extends Message.Builder<Record, Builder> {
        public int conf_id;
        public long id;
        public List<MemberResult> results;
        public String rid;
        public long time;
        public int total_price;
        public long winner;

        public Builder() {
            this.results = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Record build() {
            return new Record(Long.valueOf(this.id), Integer.valueOf(this.conf_id), Long.valueOf(this.winner), Integer.valueOf(this.total_price), this.results, Long.valueOf(this.time), this.rid, super.buildUnknownFields());
        }

        public Builder conf_id(Integer r1) {
            this.conf_id = r1.intValue();
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder results(List<MemberResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.results = r1;
            return this;
        }

        public Builder rid(String r1) {
            this.rid = r1;
            return this;
        }

        public Builder time(Long r3) {
            this.time = r3.longValue();
            return this;
        }

        public Builder total_price(Integer r1) {
            this.total_price = r1.intValue();
            return this;
        }

        public Builder winner(Long r3) {
            this.winner = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Record> r0 = ProtoAdapter.newMessageAdapter(Record.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_CONF_ID = 0;
        DEFAULT_WINNER = 0L;
        DEFAULT_TOTAL_PRICE = 0;
        DEFAULT_TIME = 0L;
    }

    public Record(Long r10, Integer r11, Long r12, Integer r13, List<MemberResult> r14, Long r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public Record(Long r2, Integer r3, Long r4, Integer r5, List<MemberResult> r6, Long r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.id = r2;
        this.conf_id = r3;
        this.winner = r4;
        this.total_price = r5;
        this.results = Internal.immutableCopyOf("results", r6);
        this.time = r7;
        this.rid = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Record) == true) goto L8;
        return false;
    L8:
        Record r6 = (Record) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L25;
        if (Internal.equals(this.conf_id, r6.conf_id) == false) goto L25;
        if (Internal.equals(this.winner, r6.winner) == false) goto L25;
        if (Internal.equals(this.total_price, r6.total_price) == false) goto L25;
        if (this.results.equals(r6.results) == false) goto L25;
        if (Internal.equals(this.time, r6.time) == false) goto L25;
        if (Internal.equals(this.rid, r6.rid) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.conf_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.winner;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.total_price;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.results.hashCode()) * 37;
        Long r15 = this.time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.rid;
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
        r0.id = this.id.longValue();
        r0.conf_id = this.conf_id.intValue();
        r0.winner = this.winner.longValue();
        r0.total_price = this.total_price.intValue();
        r0.results = Internal.copyOf(this.results);
        r0.time = this.time.longValue();
        r0.rid = this.rid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
