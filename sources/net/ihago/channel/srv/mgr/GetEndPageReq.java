package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEndPageReq extends AndroidMessage<GetEndPageReq, Builder> {
    public static final ProtoAdapter<GetEndPageReq> ADAPTER = null;
    public static final Parcelable.Creator<GetEndPageReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_SHOWING = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean showing;

    public static final class Builder extends Message.Builder<GetEndPageReq, Builder> {
        public String cid;
        public boolean showing;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEndPageReq build() {
            return new GetEndPageReq(this.cid, Boolean.valueOf(this.showing), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder showing(Boolean r1) {
            this.showing = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetEndPageReq> r0 = ProtoAdapter.newMessageAdapter(GetEndPageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOWING = Boolean.FALSE;
    }

    public GetEndPageReq(String r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetEndPageReq(String r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cid = r2;
        this.showing = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEndPageReq) == true) goto L8;
        return false;
    L8:
        GetEndPageReq r6 = (GetEndPageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L15;
        if (Internal.equals(this.showing, r6.showing) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.showing;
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
        r0.cid = this.cid;
        r0.showing = this.showing.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
