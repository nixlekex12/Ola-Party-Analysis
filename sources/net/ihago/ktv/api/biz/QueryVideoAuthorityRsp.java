package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class QueryVideoAuthorityRsp extends AndroidMessage<QueryVideoAuthorityRsp, Builder> {
    public static final ProtoAdapter<QueryVideoAuthorityRsp> ADAPTER = null;
    public static final Parcelable.Creator<QueryVideoAuthorityRsp> CREATOR = null;
    public static final Boolean DEFAULT_HAS_AUTHORITY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ktv.api.biz.CommonRetInfo#ADAPTER", tag = 1)
    public final CommonRetInfo common_ret;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean has_authority;

    public static final class Builder extends Message.Builder<QueryVideoAuthorityRsp, Builder> {
        public CommonRetInfo common_ret;
        public boolean has_authority;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QueryVideoAuthorityRsp build() {
            return new QueryVideoAuthorityRsp(this.common_ret, Boolean.valueOf(this.has_authority), super.buildUnknownFields());
        }

        public Builder common_ret(CommonRetInfo r1) {
            this.common_ret = r1;
            return this;
        }

        public Builder has_authority(Boolean r1) {
            this.has_authority = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<QueryVideoAuthorityRsp> r0 = ProtoAdapter.newMessageAdapter(QueryVideoAuthorityRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS_AUTHORITY = Boolean.FALSE;
    }

    public QueryVideoAuthorityRsp(CommonRetInfo r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public QueryVideoAuthorityRsp(CommonRetInfo r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.common_ret = r2;
        this.has_authority = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QueryVideoAuthorityRsp) == true) goto L8;
        return false;
    L8:
        QueryVideoAuthorityRsp r6 = (QueryVideoAuthorityRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.common_ret, r6.common_ret) == false) goto L15;
        if (Internal.equals(this.has_authority, r6.has_authority) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        CommonRetInfo r2 = this.common_ret;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.has_authority;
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
        r0.common_ret = this.common_ret;
        r0.has_authority = this.has_authority.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
