package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final Boolean DEFAULT_ACT_AUTHORITY = null;
    public static final Boolean DEFAULT_CAFE_SHOP_AUTHORITY = null;
    public static final Boolean DEFAULT_NEW_FRIEND_AUTHORITY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean act_authority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean cafe_shop_authority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean new_friend_authority;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public boolean act_authority;
        public boolean cafe_shop_authority;
        public boolean new_friend_authority;
        public Result result;

        public Builder() {
        }

        public Builder act_authority(Boolean r1) {
            this.act_authority = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, Boolean.valueOf(this.new_friend_authority), Boolean.valueOf(this.cafe_shop_authority), Boolean.valueOf(this.act_authority), super.buildUnknownFields());
        }

        public Builder cafe_shop_authority(Boolean r1) {
            this.cafe_shop_authority = r1.booleanValue();
            return this;
        }

        public Builder new_friend_authority(Boolean r1) {
            this.new_friend_authority = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_NEW_FRIEND_AUTHORITY = r1;
        DEFAULT_CAFE_SHOP_AUTHORITY = r1;
        DEFAULT_ACT_AUTHORITY = r1;
    }

    public GetConfigRes(Result r7, Boolean r8, Boolean r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, Boolean r3, Boolean r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.new_friend_authority = r3;
        this.cafe_shop_authority = r4;
        this.act_authority = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.new_friend_authority, r6.new_friend_authority) == false) goto L19;
        if (Internal.equals(this.cafe_shop_authority, r6.cafe_shop_authority) == false) goto L19;
        if (Internal.equals(this.act_authority, r6.act_authority) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.new_friend_authority;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.cafe_shop_authority;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.act_authority;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.new_friend_authority = this.new_friend_authority.booleanValue();
        r0.cafe_shop_authority = this.cafe_shop_authority.booleanValue();
        r0.act_authority = this.act_authority.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
