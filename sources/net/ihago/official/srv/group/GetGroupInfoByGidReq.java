package net.ihago.official.srv.group;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGroupInfoByGidReq extends AndroidMessage<GetGroupInfoByGidReq, Builder> {
    public static final ProtoAdapter<GetGroupInfoByGidReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGroupInfoByGidReq> CREATOR = null;
    public static final String DEFAULT_GROUP_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String group_id;

    public static final class Builder extends Message.Builder<GetGroupInfoByGidReq, Builder> {
        public String group_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGroupInfoByGidReq build() {
            return new GetGroupInfoByGidReq(this.group_id, super.buildUnknownFields());
        }

        public Builder group_id(String r1) {
            this.group_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGroupInfoByGidReq> r0 = ProtoAdapter.newMessageAdapter(GetGroupInfoByGidReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGroupInfoByGidReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetGroupInfoByGidReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.group_id = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGroupInfoByGidReq) == true) goto L8;
        return false;
    L8:
        GetGroupInfoByGidReq r6 = (GetGroupInfoByGidReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.group_id, r6.group_id) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.group_id;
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
        r0.group_id = this.group_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
