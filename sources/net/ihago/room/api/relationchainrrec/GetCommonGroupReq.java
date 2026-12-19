package net.ihago.room.api.relationchainrrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCommonGroupReq extends AndroidMessage<GetCommonGroupReq, Builder> {
    public static final ProtoAdapter<GetCommonGroupReq> ADAPTER = null;
    public static final Parcelable.Creator<GetCommonGroupReq> CREATOR = null;
    public static final Long DEFAULT_FRIEND_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long friend_uid;

    public static final class Builder extends Message.Builder<GetCommonGroupReq, Builder> {
        public long friend_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCommonGroupReq build() {
            return new GetCommonGroupReq(Long.valueOf(this.friend_uid), super.buildUnknownFields());
        }

        public Builder friend_uid(Long r3) {
            this.friend_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetCommonGroupReq> r0 = ProtoAdapter.newMessageAdapter(GetCommonGroupReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FRIEND_UID = 0L;
    }

    public GetCommonGroupReq(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetCommonGroupReq(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.friend_uid = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCommonGroupReq) == true) goto L8;
        return false;
    L8:
        GetCommonGroupReq r6 = (GetCommonGroupReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.friend_uid, r6.friend_uid) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.friend_uid;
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
        r0.friend_uid = this.friend_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
