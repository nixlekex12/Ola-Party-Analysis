package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GoodChRecomReq extends AndroidMessage<GoodChRecomReq, Builder> {
    public static final ProtoAdapter<GoodChRecomReq> ADAPTER = null;
    public static final Parcelable.Creator<GoodChRecomReq> CREATOR = null;
    public static final Boolean DEFAULT_IS_NEW_USER = null;
    public static final Integer DEFAULT_ROOM_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_new_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer room_type;

    public static final class Builder extends Message.Builder<GoodChRecomReq, Builder> {
        public boolean is_new_user;
        public int room_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GoodChRecomReq build() {
            return new GoodChRecomReq(Boolean.valueOf(this.is_new_user), Integer.valueOf(this.room_type), super.buildUnknownFields());
        }

        public Builder is_new_user(Boolean r1) {
            this.is_new_user = r1.booleanValue();
            return this;
        }

        public Builder room_type(Integer r1) {
            this.room_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GoodChRecomReq> r0 = ProtoAdapter.newMessageAdapter(GoodChRecomReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_NEW_USER = Boolean.FALSE;
        DEFAULT_ROOM_TYPE = 0;
    }

    public GoodChRecomReq(Boolean r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GoodChRecomReq(Boolean r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.is_new_user = r2;
        this.room_type = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GoodChRecomReq) == true) goto L8;
        return false;
    L8:
        GoodChRecomReq r6 = (GoodChRecomReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.is_new_user, r6.is_new_user) == false) goto L15;
        if (Internal.equals(this.room_type, r6.room_type) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_new_user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.room_type;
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
        r0.is_new_user = this.is_new_user.booleanValue();
        r0.room_type = this.room_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
