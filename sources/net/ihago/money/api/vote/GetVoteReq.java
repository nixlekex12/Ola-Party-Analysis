package net.ihago.money.api.vote;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetVoteReq extends AndroidMessage<GetVoteReq, Builder> {
    public static final ProtoAdapter<GetVoteReq> ADAPTER = null;
    public static final Parcelable.Creator<GetVoteReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_SIMPLE = null;
    public static final String DEFAULT_VOTE_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean simple;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String vote_id;

    public static final class Builder extends Message.Builder<GetVoteReq, Builder> {
        public String cid;
        public boolean simple;
        public String vote_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetVoteReq build() {
            return new GetVoteReq(this.cid, this.vote_id, Boolean.valueOf(this.simple), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder simple(Boolean r1) {
            this.simple = r1.booleanValue();
            return this;
        }

        public Builder vote_id(String r1) {
            this.vote_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetVoteReq> r0 = ProtoAdapter.newMessageAdapter(GetVoteReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SIMPLE = Boolean.FALSE;
    }

    public GetVoteReq(String r2, String r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetVoteReq(String r2, String r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.cid = r2;
        this.vote_id = r3;
        this.simple = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetVoteReq) == true) goto L8;
        return false;
    L8:
        GetVoteReq r6 = (GetVoteReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L17;
        if (Internal.equals(this.vote_id, r6.vote_id) == false) goto L17;
        if (Internal.equals(this.simple, r6.simple) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.vote_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.simple;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.vote_id = this.vote_id;
        r0.simple = this.simple.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
