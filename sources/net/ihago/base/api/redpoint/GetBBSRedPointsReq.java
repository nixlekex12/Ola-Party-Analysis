package net.ihago.base.api.redpoint;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetBBSRedPointsReq extends AndroidMessage<GetBBSRedPointsReq, Builder> {
    public static final ProtoAdapter<GetBBSRedPointsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetBBSRedPointsReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long timestamp;

    public static final class Builder extends Message.Builder<GetBBSRedPointsReq, Builder> {
        public String cid;
        public long timestamp;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBBSRedPointsReq build() {
            return new GetBBSRedPointsReq(Long.valueOf(this.timestamp), this.cid, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetBBSRedPointsReq> r0 = ProtoAdapter.newMessageAdapter(GetBBSRedPointsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TIMESTAMP = 0L;
    }

    public GetBBSRedPointsReq(Long r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetBBSRedPointsReq(Long r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.timestamp = r2;
        this.cid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBBSRedPointsReq) == true) goto L8;
        return false;
    L8:
        GetBBSRedPointsReq r6 = (GetBBSRedPointsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L15;
        if (Internal.equals(this.cid, r6.cid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.timestamp;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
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
        r0.timestamp = this.timestamp.longValue();
        r0.cid = this.cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
