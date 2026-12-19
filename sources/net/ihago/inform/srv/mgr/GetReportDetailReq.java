package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetReportDetailReq extends AndroidMessage<GetReportDetailReq, Builder> {
    public static final ProtoAdapter<GetReportDetailReq> ADAPTER = null;
    public static final Parcelable.Creator<GetReportDetailReq> CREATOR = null;
    public static final String DEFAULT_SERIAL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String serial;

    public static final class Builder extends Message.Builder<GetReportDetailReq, Builder> {
        public String serial;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetReportDetailReq build() {
            return new GetReportDetailReq(this.serial, super.buildUnknownFields());
        }

        public Builder serial(String r1) {
            this.serial = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetReportDetailReq> r0 = ProtoAdapter.newMessageAdapter(GetReportDetailReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetReportDetailReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetReportDetailReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.serial = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetReportDetailReq) == true) goto L8;
        return false;
    L8:
        GetReportDetailReq r6 = (GetReportDetailReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.serial, r6.serial) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.serial;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.serial = this.serial;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
