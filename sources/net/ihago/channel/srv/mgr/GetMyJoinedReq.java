package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMyJoinedReq extends AndroidMessage<GetMyJoinedReq, Builder> {
    public static final ProtoAdapter<GetMyJoinedReq> ADAPTER = null;
    public static final Parcelable.Creator<GetMyJoinedReq> CREATOR = null;
    public static final Boolean DEFAULT_RETURN_ROLES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean return_roles;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 1)
    public final CInfo selector;

    public static final class Builder extends Message.Builder<GetMyJoinedReq, Builder> {
        public boolean return_roles;
        public CInfo selector;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMyJoinedReq build() {
            return new GetMyJoinedReq(this.selector, Boolean.valueOf(this.return_roles), super.buildUnknownFields());
        }

        public Builder return_roles(Boolean r1) {
            this.return_roles = r1.booleanValue();
            return this;
        }

        public Builder selector(CInfo r1) {
            this.selector = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMyJoinedReq> r0 = ProtoAdapter.newMessageAdapter(GetMyJoinedReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RETURN_ROLES = Boolean.FALSE;
    }

    public GetMyJoinedReq(CInfo r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetMyJoinedReq(CInfo r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.selector = r2;
        this.return_roles = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMyJoinedReq) == true) goto L8;
        return false;
    L8:
        GetMyJoinedReq r6 = (GetMyJoinedReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.selector, r6.selector) == false) goto L15;
        if (Internal.equals(this.return_roles, r6.return_roles) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        CInfo r2 = this.selector;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.return_roles;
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
        r0.selector = this.selector;
        r0.return_roles = this.return_roles.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
