package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UpdateReportRecordMemoReq extends AndroidMessage<UpdateReportRecordMemoReq, Builder> {
    public static final ProtoAdapter<UpdateReportRecordMemoReq> ADAPTER = null;
    public static final Parcelable.Creator<UpdateReportRecordMemoReq> CREATOR = null;
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_MEMO = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String memo;

    public static final class Builder extends Message.Builder<UpdateReportRecordMemoReq, Builder> {
        public String id;
        public String memo;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateReportRecordMemoReq build() {
            return new UpdateReportRecordMemoReq(this.id, this.memo, super.buildUnknownFields());
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder memo(String r1) {
            this.memo = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateReportRecordMemoReq> r0 = ProtoAdapter.newMessageAdapter(UpdateReportRecordMemoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UpdateReportRecordMemoReq(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public UpdateReportRecordMemoReq(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = r2;
        this.memo = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateReportRecordMemoReq) == true) goto L8;
        return false;
    L8:
        UpdateReportRecordMemoReq r6 = (UpdateReportRecordMemoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L15;
        if (Internal.equals(this.memo, r6.memo) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.memo;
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
        r0.id = this.id;
        r0.memo = this.memo;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
