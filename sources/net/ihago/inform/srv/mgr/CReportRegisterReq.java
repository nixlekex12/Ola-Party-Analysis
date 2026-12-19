package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CReportRegisterReq extends AndroidMessage<CReportRegisterReq, Builder> {
    public static final ProtoAdapter<CReportRegisterReq> ADAPTER = null;
    public static final Parcelable.Creator<CReportRegisterReq> CREATOR = null;
    public static final Integer DEFAULT_REPORT_T = null;
    public static final String DEFAULT_SNAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer report_t;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String sname;

    public static final class Builder extends Message.Builder<CReportRegisterReq, Builder> {
        public int report_t;
        public String sname;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CReportRegisterReq build() {
            return new CReportRegisterReq(this.sname, Integer.valueOf(this.report_t), super.buildUnknownFields());
        }

        public Builder report_t(Integer r1) {
            this.report_t = r1.intValue();
            return this;
        }

        public Builder sname(String r1) {
            this.sname = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CReportRegisterReq> r0 = ProtoAdapter.newMessageAdapter(CReportRegisterReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REPORT_T = 0;
    }

    public CReportRegisterReq(String r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CReportRegisterReq(String r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.sname = r2;
        this.report_t = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CReportRegisterReq) == true) goto L8;
        return false;
    L8:
        CReportRegisterReq r6 = (CReportRegisterReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.sname, r6.sname) == false) goto L15;
        if (Internal.equals(this.report_t, r6.report_t) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.sname;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.report_t;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sname = this.sname;
        r0.report_t = this.report_t.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
