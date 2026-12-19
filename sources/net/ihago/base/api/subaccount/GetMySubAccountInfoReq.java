package net.ihago.base.api.subaccount;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetMySubAccountInfoReq extends AndroidMessage<GetMySubAccountInfoReq, Builder> {
    public static final ProtoAdapter<GetMySubAccountInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetMySubAccountInfoReq> CREATOR = null;
    public static final String DEFAULT_OWNER_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String owner_id;

    public static final class Builder extends Message.Builder<GetMySubAccountInfoReq, Builder> {
        public String owner_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMySubAccountInfoReq build() {
            return new GetMySubAccountInfoReq(this.owner_id, super.buildUnknownFields());
        }

        public Builder owner_id(String r1) {
            this.owner_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMySubAccountInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetMySubAccountInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMySubAccountInfoReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetMySubAccountInfoReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.owner_id = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMySubAccountInfoReq) == true) goto L8;
        return false;
    L8:
        GetMySubAccountInfoReq r6 = (GetMySubAccountInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.owner_id, r6.owner_id) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.owner_id;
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
        r0.owner_id = this.owner_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
