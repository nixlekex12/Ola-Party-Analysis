package net.ihago.ymicro.srv.cpadvanced;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CurrFriendSignInfo extends AndroidMessage<CurrFriendSignInfo, Builder> {
    public static final ProtoAdapter<CurrFriendSignInfo> ADAPTER = null;
    public static final Parcelable.Creator<CurrFriendSignInfo> CREATOR = null;
    public static final Boolean DEFAULT_HAS_PERMISSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.srv.cpadvanced.FriendSignMeta#ADAPTER", tag = 1)
    public final FriendSignMeta current_friend_sign;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean has_permission;

    public static final class Builder extends Message.Builder<CurrFriendSignInfo, Builder> {
        public FriendSignMeta current_friend_sign;
        public boolean has_permission;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CurrFriendSignInfo build() {
            return new CurrFriendSignInfo(this.current_friend_sign, Boolean.valueOf(this.has_permission), super.buildUnknownFields());
        }

        public Builder current_friend_sign(FriendSignMeta r1) {
            this.current_friend_sign = r1;
            return this;
        }

        public Builder has_permission(Boolean r1) {
            this.has_permission = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CurrFriendSignInfo> r0 = ProtoAdapter.newMessageAdapter(CurrFriendSignInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS_PERMISSION = Boolean.FALSE;
    }

    public CurrFriendSignInfo(FriendSignMeta r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CurrFriendSignInfo(FriendSignMeta r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.current_friend_sign = r2;
        this.has_permission = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CurrFriendSignInfo) == true) goto L8;
        return false;
    L8:
        CurrFriendSignInfo r6 = (CurrFriendSignInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.current_friend_sign, r6.current_friend_sign) == false) goto L15;
        if (Internal.equals(this.has_permission, r6.has_permission) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        FriendSignMeta r2 = this.current_friend_sign;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.has_permission;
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
        r0.current_friend_sign = this.current_friend_sign;
        r0.has_permission = this.has_permission.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
