package net.ihago.channel.srv.amongus;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportSeatStatusReq extends AndroidMessage<ReportSeatStatusReq, Builder> {
    public static final ProtoAdapter<ReportSeatStatusReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportSeatStatusReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_LAST_STAGE_TS = null;
    public static final SeatReportType DEFAULT_REPORT_TYPE = null;
    public static final Long DEFAULT_SEAT = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final String DEFAULT_SESSION_ID = "";
    public static final Long DEFAULT_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _report_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long last_stage_ts;

    @WireField(adapter = "net.ihago.channel.srv.amongus.SeatReportType#ADAPTER", tag = 12)
    public final SeatReportType report_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String session_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long ts;

    public static final class Builder extends Message.Builder<ReportSeatStatusReq, Builder> {
        private int _report_type_value;
        public String cid;
        public String gid;
        public long last_stage_ts;
        public SeatReportType report_type;
        public long seat;
        public long sequence;
        public String session_id;
        public long ts;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._report_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportSeatStatusReq build() {
            return new ReportSeatStatusReq(Long.valueOf(this.sequence), this.cid, this.report_type, this._report_type_value, Long.valueOf(this.ts), Long.valueOf(this.seat), this.gid, Long.valueOf(this.last_stage_ts), this.session_id, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder last_stage_ts(Long r3) {
            this.last_stage_ts = r3.longValue();
            return this;
        }

        public Builder report_type(SeatReportType r2) {
            this.report_type = r2;
            if (r2 == SeatReportType.UNRECOGNIZED) goto L5;
            this._report_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder seat(Long r3) {
            this.seat = r3.longValue();
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder session_id(String r1) {
            this.session_id = r1;
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ReportSeatStatusReq> r0 = ProtoAdapter.newMessageAdapter(ReportSeatStatusReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_REPORT_TYPE = SeatReportType.REPORT_TYPE_NONE;
        DEFAULT_TS = 0L;
        DEFAULT_SEAT = 0L;
        DEFAULT_LAST_STAGE_TS = 0L;
    }

    public ReportSeatStatusReq(Long r12, String r13, SeatReportType r14, int r15, Long r16, Long r17, String r18, Long r19, String r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public ReportSeatStatusReq(Long r2, String r3, SeatReportType r4, int r5, Long r6, Long r7, String r8, Long r9, String r10, ByteString r11) {
        super(ADAPTER, r11);
        DEFAULT_REPORT_TYPE.getValue();
        this.sequence = r2;
        this.cid = r3;
        this.report_type = r4;
        this._report_type_value = r5;
        this.ts = r6;
        this.seat = r7;
        this.gid = r8;
        this.last_stage_ts = r9;
        this.session_id = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportSeatStatusReq) == true) goto L8;
        return false;
    L8:
        ReportSeatStatusReq r6 = (ReportSeatStatusReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L29;
        if (Internal.equals(this.cid, r6.cid) == false) goto L29;
        if (Internal.equals(this.report_type, r6.report_type) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._report_type_value), Integer.valueOf(r6._report_type_value)) == false) goto L29;
        if (Internal.equals(this.ts, r6.ts) == false) goto L29;
        if (Internal.equals(this.seat, r6.seat) == false) goto L29;
        if (Internal.equals(this.gid, r6.gid) == false) goto L29;
        if (Internal.equals(this.last_stage_ts, r6.last_stage_ts) == false) goto L29;
        if (Internal.equals(this.session_id, r6.session_id) == false) goto L29;
        return true;
    }

    public final int getReport_typeValue() {
        return this._report_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        SeatReportType r9 = this.report_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._report_type_value) * 37;
        Long r12 = this.ts;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.seat;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.gid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.last_stage_ts;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.session_id;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sequence = this.sequence.longValue();
        r0.cid = this.cid;
        r0.report_type = this.report_type;
        Builder.access$002(r0, this._report_type_value);
        r0.ts = this.ts.longValue();
        r0.seat = this.seat.longValue();
        r0.gid = this.gid;
        r0.last_stage_ts = this.last_stage_ts.longValue();
        r0.session_id = this.session_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
