package net.ihago.ymicro.srv.adstrategy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetJointOpGameAdStategyReq extends AndroidMessage<GetJointOpGameAdStategyReq, Builder> {
    public static final ProtoAdapter<GetJointOpGameAdStategyReq> ADAPTER = null;
    public static final Parcelable.Creator<GetJointOpGameAdStategyReq> CREATOR = null;
    public static final String DEFAULT_CURRENT_GID = "";
    public static final Long DEFAULT_LOCATION_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String current_gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long location_id;

    public static final class Builder extends Message.Builder<GetJointOpGameAdStategyReq, Builder> {
        public String current_gid;
        public long location_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetJointOpGameAdStategyReq build() {
            return new GetJointOpGameAdStategyReq(this.current_gid, Long.valueOf(this.location_id), super.buildUnknownFields());
        }

        public Builder current_gid(String r1) {
            this.current_gid = r1;
            return this;
        }

        public Builder location_id(Long r3) {
            this.location_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetJointOpGameAdStategyReq> r0 = ProtoAdapter.newMessageAdapter(GetJointOpGameAdStategyReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOCATION_ID = 0L;
    }

    public GetJointOpGameAdStategyReq(String r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetJointOpGameAdStategyReq(String r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.current_gid = r2;
        this.location_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetJointOpGameAdStategyReq) == true) goto L8;
        return false;
    L8:
        GetJointOpGameAdStategyReq r6 = (GetJointOpGameAdStategyReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.current_gid, r6.current_gid) == false) goto L15;
        if (Internal.equals(this.location_id, r6.location_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.current_gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.location_id;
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
        r0.current_gid = this.current_gid;
        r0.location_id = this.location_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
