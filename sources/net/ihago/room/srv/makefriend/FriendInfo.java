package net.ihago.room.srv.makefriend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FriendInfo extends AndroidMessage<FriendInfo, Builder> {
    public static final ProtoAdapter<FriendInfo> ADAPTER = null;
    public static final Parcelable.Creator<FriendInfo> CREATOR = null;
    public static final Long DEFAULT_FROM_UID = null;
    public static final Long DEFAULT_TO_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long from_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long to_uid;

    public static final class Builder extends Message.Builder<FriendInfo, Builder> {
        public long from_uid;
        public long to_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FriendInfo build() {
            return new FriendInfo(Long.valueOf(this.from_uid), Long.valueOf(this.to_uid), super.buildUnknownFields());
        }

        public Builder from_uid(Long r3) {
            this.from_uid = r3.longValue();
            return this;
        }

        public Builder to_uid(Long r3) {
            this.to_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FriendInfo> r0 = ProtoAdapter.newMessageAdapter(FriendInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FROM_UID = 0L;
        DEFAULT_TO_UID = 0L;
    }

    public FriendInfo(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public FriendInfo(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.from_uid = r2;
        this.to_uid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FriendInfo) == true) goto L8;
        return false;
    L8:
        FriendInfo r6 = (FriendInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.from_uid, r6.from_uid) == false) goto L15;
        if (Internal.equals(this.to_uid, r6.to_uid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.from_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.to_uid;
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
        r0.from_uid = this.from_uid.longValue();
        r0.to_uid = this.to_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
