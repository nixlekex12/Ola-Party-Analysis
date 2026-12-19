package net.ihago.ymicro.srv.cpadvanced;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FriendSignChangeNotify extends AndroidMessage<FriendSignChangeNotify, Builder> {
    public static final ProtoAdapter<FriendSignChangeNotify> ADAPTER = null;
    public static final Parcelable.Creator<FriendSignChangeNotify> CREATOR = null;
    public static final Boolean DEFAULT_IS_WEARING = null;
    public static final Long DEFAULT_PEER_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.srv.cpadvanced.FriendSignMeta#ADAPTER", tag = 3)
    public final FriendSignMeta friend_sign_meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_wearing;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long peer_uid;

    public static final class Builder extends Message.Builder<FriendSignChangeNotify, Builder> {
        public FriendSignMeta friend_sign_meta;
        public boolean is_wearing;
        public long peer_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FriendSignChangeNotify build() {
            return new FriendSignChangeNotify(Long.valueOf(this.peer_uid), this.friend_sign_meta, Boolean.valueOf(this.is_wearing), super.buildUnknownFields());
        }

        public Builder friend_sign_meta(FriendSignMeta r1) {
            this.friend_sign_meta = r1;
            return this;
        }

        public Builder is_wearing(Boolean r1) {
            this.is_wearing = r1.booleanValue();
            return this;
        }

        public Builder peer_uid(Long r3) {
            this.peer_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FriendSignChangeNotify> r0 = ProtoAdapter.newMessageAdapter(FriendSignChangeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PEER_UID = 0L;
        DEFAULT_IS_WEARING = Boolean.FALSE;
    }

    public FriendSignChangeNotify(Long r2, FriendSignMeta r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public FriendSignChangeNotify(Long r2, FriendSignMeta r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.peer_uid = r2;
        this.friend_sign_meta = r3;
        this.is_wearing = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FriendSignChangeNotify) == true) goto L8;
        return false;
    L8:
        FriendSignChangeNotify r6 = (FriendSignChangeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.peer_uid, r6.peer_uid) == false) goto L17;
        if (Internal.equals(this.friend_sign_meta, r6.friend_sign_meta) == false) goto L17;
        if (Internal.equals(this.is_wearing, r6.is_wearing) == false) goto L17;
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
        FriendSignMeta r6 = this.friend_sign_meta;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_wearing;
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
        r0.friend_sign_meta = this.friend_sign_meta;
        r0.is_wearing = this.is_wearing.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
