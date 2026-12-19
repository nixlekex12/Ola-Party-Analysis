package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ReportEventReq extends AndroidMessage<ReportEventReq, Builder> {
    public static final ProtoAdapter<ReportEventReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportEventReq> CREATOR = null;
    public static final Long DEFAULT_EVENT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long event;

    public static final class Builder extends Message.Builder<ReportEventReq, Builder> {
        public long event;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportEventReq build() {
            return new ReportEventReq(Long.valueOf(this.event), super.buildUnknownFields());
        }

        public Builder event(Long r3) {
            this.event = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ReportEventReq> r0 = ProtoAdapter.newMessageAdapter(ReportEventReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EVENT = 0L;
    }

    public ReportEventReq(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public ReportEventReq(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.event = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportEventReq) == true) goto L8;
        return false;
    L8:
        ReportEventReq r6 = (ReportEventReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.event, r6.event) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.event;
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
        r0.event = this.event.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
