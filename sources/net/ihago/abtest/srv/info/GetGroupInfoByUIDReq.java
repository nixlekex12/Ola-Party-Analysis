package net.ihago.abtest.srv.info;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetGroupInfoByUIDReq extends AndroidMessage<GetGroupInfoByUIDReq, Builder> {
    public static final ProtoAdapter<GetGroupInfoByUIDReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGroupInfoByUIDReq> CREATOR = null;
    public static final String DEFAULT_APPID = "";
    public static final String DEFAULT_LAYERID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String appid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String layerid;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 3)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<GetGroupInfoByUIDReq, Builder> {
        public String appid;
        public String layerid;
        public UserInfo user;

        public Builder() {
        }

        public Builder appid(String r1) {
            this.appid = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGroupInfoByUIDReq build() {
            return new GetGroupInfoByUIDReq(this.appid, this.layerid, this.user, super.buildUnknownFields());
        }

        public Builder layerid(String r1) {
            this.layerid = r1;
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGroupInfoByUIDReq> r0 = ProtoAdapter.newMessageAdapter(GetGroupInfoByUIDReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGroupInfoByUIDReq(String r2, String r3, UserInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetGroupInfoByUIDReq(String r2, String r3, UserInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.appid = r2;
        this.layerid = r3;
        this.user = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGroupInfoByUIDReq) == true) goto L8;
        return false;
    L8:
        GetGroupInfoByUIDReq r6 = (GetGroupInfoByUIDReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.appid, r6.appid) == false) goto L17;
        if (Internal.equals(this.layerid, r6.layerid) == false) goto L17;
        if (Internal.equals(this.user, r6.user) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.appid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.layerid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        UserInfo r9 = this.user;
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
        r0.appid = this.appid;
        r0.layerid = this.layerid;
        r0.user = this.user;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
