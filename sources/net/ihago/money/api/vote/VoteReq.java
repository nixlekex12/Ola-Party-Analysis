package net.ihago.money.api.vote;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class VoteReq extends AndroidMessage<VoteReq, Builder> {
    public static final ProtoAdapter<VoteReq> ADAPTER = null;
    public static final Parcelable.Creator<VoteReq> CREATOR = null;
    public static final Long DEFAULT_DIAMOND = null;
    public static final Long DEFAULT_SEQ = null;
    public static final Integer DEFAULT_STAT_WAY = null;
    public static final String DEFAULT_VOTE_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.vote.DataReport#ADAPTER", tag = 10)
    public final DataReport data_report;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long diamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> option_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long seq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer stat_way;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String vote_id;

    public static final class Builder extends Message.Builder<VoteReq, Builder> {
        public DataReport data_report;
        public long diamond;
        public List<Long> option_ids;
        public long seq;
        public int stat_way;
        public String vote_id;

        public Builder() {
            this.option_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public VoteReq build() {
            return new VoteReq(Long.valueOf(this.seq), this.vote_id, this.option_ids, Long.valueOf(this.diamond), Integer.valueOf(this.stat_way), this.data_report, super.buildUnknownFields());
        }

        public Builder data_report(DataReport r1) {
            this.data_report = r1;
            return this;
        }

        public Builder diamond(Long r3) {
            this.diamond = r3.longValue();
            return this;
        }

        public Builder option_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.option_ids = r1;
            return this;
        }

        public Builder seq(Long r3) {
            this.seq = r3.longValue();
            return this;
        }

        public Builder stat_way(Integer r1) {
            this.stat_way = r1.intValue();
            return this;
        }

        public Builder vote_id(String r1) {
            this.vote_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<VoteReq> r0 = ProtoAdapter.newMessageAdapter(VoteReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQ = 0L;
        DEFAULT_DIAMOND = 0L;
        DEFAULT_STAT_WAY = 0;
    }

    public VoteReq(Long r9, String r10, List<Long> r11, Long r12, Integer r13, DataReport r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public VoteReq(Long r2, String r3, List<Long> r4, Long r5, Integer r6, DataReport r7, ByteString r8) {
        super(ADAPTER, r8);
        this.seq = r2;
        this.vote_id = r3;
        this.option_ids = Internal.immutableCopyOf("option_ids", r4);
        this.diamond = r5;
        this.stat_way = r6;
        this.data_report = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof VoteReq) == true) goto L8;
        return false;
    L8:
        VoteReq r6 = (VoteReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.seq, r6.seq) == false) goto L23;
        if (Internal.equals(this.vote_id, r6.vote_id) == false) goto L23;
        if (this.option_ids.equals(r6.option_ids) == false) goto L23;
        if (Internal.equals(this.diamond, r6.diamond) == false) goto L23;
        if (Internal.equals(this.stat_way, r6.stat_way) == false) goto L23;
        if (Internal.equals(this.data_report, r6.data_report) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.seq;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.vote_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.option_ids.hashCode()) * 37;
        Long r9 = this.diamond;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.stat_way;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        DataReport r15 = this.data_report;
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
        r0.seq = this.seq.longValue();
        r0.vote_id = this.vote_id;
        r0.option_ids = Internal.copyOf(this.option_ids);
        r0.diamond = this.diamond.longValue();
        r0.stat_way = this.stat_way.intValue();
        r0.data_report = this.data_report;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
