package net.ihago.ymicro.srv.cpadvanced;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SelectAFriendSignReq extends AndroidMessage<SelectAFriendSignReq, Builder> {
    public static final ProtoAdapter<SelectAFriendSignReq> ADAPTER = null;
    public static final Parcelable.Creator<SelectAFriendSignReq> CREATOR = null;
    public static final Integer DEFAULT_FRIEND_SIGN_TYPE = null;
    public static final Boolean DEFAULT_IS_TAKE_OFF = null;
    public static final Long DEFAULT_PEER_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer friend_sign_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean is_take_off;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long peer_uid;

    public static final class Builder extends Message.Builder<SelectAFriendSignReq, Builder> {
        public int friend_sign_type;
        public boolean is_take_off;
        public long peer_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SelectAFriendSignReq build() {
            return new SelectAFriendSignReq(Long.valueOf(this.peer_uid), Integer.valueOf(this.friend_sign_type), Boolean.valueOf(this.is_take_off), super.buildUnknownFields());
        }

        public Builder friend_sign_type(Integer r1) {
            this.friend_sign_type = r1.intValue();
            return this;
        }

        public Builder is_take_off(Boolean r1) {
            this.is_take_off = r1.booleanValue();
            return this;
        }

        public Builder peer_uid(Long r3) {
            this.peer_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SelectAFriendSignReq> r0 = ProtoAdapter.newMessageAdapter(SelectAFriendSignReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PEER_UID = 0L;
        DEFAULT_FRIEND_SIGN_TYPE = 0;
        DEFAULT_IS_TAKE_OFF = Boolean.FALSE;
    }

    public SelectAFriendSignReq(Long r2, Integer r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SelectAFriendSignReq(Long r2, Integer r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.peer_uid = r2;
        this.friend_sign_type = r3;
        this.is_take_off = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SelectAFriendSignReq) == true) goto L8;
        return false;
    L8:
        SelectAFriendSignReq r6 = (SelectAFriendSignReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.peer_uid, r6.peer_uid) == false) goto L17;
        if (Internal.equals(this.friend_sign_type, r6.friend_sign_type) == false) goto L17;
        if (Internal.equals(this.is_take_off, r6.is_take_off) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.peer_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.friend_sign_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_take_off;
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
        r0.peer_uid = this.peer_uid.longValue();
        r0.friend_sign_type = this.friend_sign_type.intValue();
        r0.is_take_off = this.is_take_off.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
