package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReserveReq extends AndroidMessage<ReserveReq, Builder> {
    public static final ProtoAdapter<ReserveReq> ADAPTER = null;
    public static final Parcelable.Creator<ReserveReq> CREATOR = null;
    public static final Long DEFAULT_ID = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long ID;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<ReserveReq, Builder> {
        public long ID;

        public Builder() {
        }

        public Builder ID(Long r3) {
            this.ID = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReserveReq build() {
            return new ReserveReq(Long.valueOf(this.ID), super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ReserveReq> r0 = ProtoAdapter.newMessageAdapter(ReserveReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
    }

    public ReserveReq(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public ReserveReq(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.ID = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReserveReq) == true) goto L8;
        return false;
    L8:
        ReserveReq r6 = (ReserveReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.ID, r6.ID) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.ID;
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
        r0.ID = this.ID.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
