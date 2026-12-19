package net.ihago.money.api.truthordare;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportEndReq extends AndroidMessage<ReportEndReq, Builder> {
    public static final ProtoAdapter<ReportEndReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportEndReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<ReportEndReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportEndReq build() {
            return new ReportEndReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ReportEndReq> r0 = ProtoAdapter.newMessageAdapter(ReportEndReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ReportEndReq() {
        this(ByteString.EMPTY);
    }

    public ReportEndReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof ReportEndReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((ReportEndReq) r2).unknownFields());
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
