package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UpdateBGMReportReq extends AndroidMessage<UpdateBGMReportReq, Builder> {
    public static final ProtoAdapter<UpdateBGMReportReq> ADAPTER = null;
    public static final Parcelable.Creator<UpdateBGMReportReq> CREATOR = null;
    public static final String DEFAULT_PID = "";
    public static final Integer DEFAULT_REPORT_CNT = null;
    public static final Integer DEFAULT_VERIFY_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer report_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer verify_status;

    public static final class Builder extends Message.Builder<UpdateBGMReportReq, Builder> {
        public String pid;
        public int report_cnt;
        public int verify_status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateBGMReportReq build() {
            return new UpdateBGMReportReq(this.pid, Integer.valueOf(this.report_cnt), Integer.valueOf(this.verify_status), super.buildUnknownFields());
        }

        public Builder pid(String r1) {
            this.pid = r1;
            return this;
        }

        public Builder report_cnt(Integer r1) {
            this.report_cnt = r1.intValue();
            return this;
        }

        public Builder verify_status(Integer r1) {
            this.verify_status = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateBGMReportReq> r0 = ProtoAdapter.newMessageAdapter(UpdateBGMReportReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REPORT_CNT = 0;
        DEFAULT_VERIFY_STATUS = 0;
    }

    public UpdateBGMReportReq(String r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UpdateBGMReportReq(String r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.pid = r2;
        this.report_cnt = r3;
        this.verify_status = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateBGMReportReq) == true) goto L8;
        return false;
    L8:
        UpdateBGMReportReq r6 = (UpdateBGMReportReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.pid, r6.pid) == false) goto L17;
        if (Internal.equals(this.report_cnt, r6.report_cnt) == false) goto L17;
        if (Internal.equals(this.verify_status, r6.verify_status) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.report_cnt;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.verify_status;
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
        r0.pid = this.pid;
        r0.report_cnt = this.report_cnt.intValue();
        r0.verify_status = this.verify_status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
