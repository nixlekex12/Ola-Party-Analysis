package net.ihago.ymicro.srv.fmgrowup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyGrowUpInfoReq extends AndroidMessage<GetFamilyGrowUpInfoReq, Builder> {
    public static final ProtoAdapter<GetFamilyGrowUpInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyGrowUpInfoReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    public static final class Builder extends Message.Builder<GetFamilyGrowUpInfoReq, Builder> {
        public String cid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyGrowUpInfoReq build() {
            return new GetFamilyGrowUpInfoReq(this.cid, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyGrowUpInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetFamilyGrowUpInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFamilyGrowUpInfoReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetFamilyGrowUpInfoReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.cid = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyGrowUpInfoReq) == true) goto L8;
        return false;
    L8:
        GetFamilyGrowUpInfoReq r6 = (GetFamilyGrowUpInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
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
        r0.cid = this.cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
