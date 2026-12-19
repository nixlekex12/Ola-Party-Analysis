package net.ihago.base.srv.addrlist;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetReccFriendsReq extends AndroidMessage<GetReccFriendsReq, Builder> {
    public static final ProtoAdapter<GetReccFriendsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetReccFriendsReq> CREATOR = null;
    public static final EFriendTypes DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "net.ihago.base.srv.addrlist.EFriendTypes#ADAPTER", tag = 1)
    public final EFriendTypes type;

    public static final class Builder extends Message.Builder<GetReccFriendsReq, Builder> {
        private int _type_value;
        public EFriendTypes type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetReccFriendsReq build() {
            return new GetReccFriendsReq(this.type, this._type_value, super.buildUnknownFields());
        }

        public Builder type(EFriendTypes r2) {
            this.type = r2;
            if (r2 == EFriendTypes.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<GetReccFriendsReq> r0 = ProtoAdapter.newMessageAdapter(GetReccFriendsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = EFriendTypes.kFriendTypeInvalid;
    }

    public GetReccFriendsReq(EFriendTypes r2, int r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetReccFriendsReq(EFriendTypes r2, int r3, ByteString r4) {
        super(ADAPTER, r4);
        DEFAULT_TYPE.getValue();
        this.type = r2;
        this._type_value = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetReccFriendsReq) == true) goto L8;
        return false;
    L8:
        GetReccFriendsReq r6 = (GetReccFriendsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L15;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L15;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        EFriendTypes r2 = this.type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this._type_value;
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
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
