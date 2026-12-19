package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetReportRecordReq extends AndroidMessage<GetReportRecordReq, Builder> {
    public static final ProtoAdapter<GetReportRecordReq> ADAPTER = null;
    public static final Parcelable.Creator<GetReportRecordReq> CREATOR = null;
    public static final Long DEFAULT_REPORTED_UID = null;
    public static final Integer DEFAULT_REPORT_TYPE = null;
    public static final Long DEFAULT_REPORT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer report_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long report_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long reported_uid;

    public static final class Builder extends Message.Builder<GetReportRecordReq, Builder> {
        public int report_type;
        public long report_uid;
        public long reported_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetReportRecordReq build() {
            return new GetReportRecordReq(Long.valueOf(this.report_uid), Long.valueOf(this.reported_uid), Integer.valueOf(this.report_type), super.buildUnknownFields());
        }

        public Builder report_type(Integer r1) {
            this.report_type = r1.intValue();
            return this;
        }

        public Builder report_uid(Long r3) {
            this.report_uid = r3.longValue();
            return this;
        }

        public Builder reported_uid(Long r3) {
            this.reported_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetReportRecordReq> r0 = ProtoAdapter.newMessageAdapter(GetReportRecordReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REPORT_UID = 0L;
        DEFAULT_REPORTED_UID = 0L;
        DEFAULT_REPORT_TYPE = 0;
    }

    public GetReportRecordReq(Long r2, Long r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetReportRecordReq(Long r2, Long r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.report_uid = r2;
        this.reported_uid = r3;
        this.report_type = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetReportRecordReq) == true) goto L8;
        return false;
    L8:
        GetReportRecordReq r6 = (GetReportRecordReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.report_uid, r6.report_uid) == false) goto L17;
        if (Internal.equals(this.reported_uid, r6.reported_uid) == false) goto L17;
        if (Internal.equals(this.report_type, r6.report_type) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.report_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.reported_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.report_type;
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
        r0.report_uid = this.report_uid.longValue();
        r0.reported_uid = this.reported_uid.longValue();
        r0.report_type = this.report_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
