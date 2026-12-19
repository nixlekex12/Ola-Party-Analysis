package net.ihago.ymicro.srv.cpadvanced;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCurrentFriendSignRes extends AndroidMessage<GetCurrentFriendSignRes, Builder> {
    public static final ProtoAdapter<GetCurrentFriendSignRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCurrentFriendSignRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.srv.cpadvanced.CurrFriendSignInfo#ADAPTER", tag = 11)
    public final CurrFriendSignInfo curr_friend_sign;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetCurrentFriendSignRes, Builder> {
        public CurrFriendSignInfo curr_friend_sign;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCurrentFriendSignRes build() {
            return new GetCurrentFriendSignRes(this.result, this.curr_friend_sign, super.buildUnknownFields());
        }

        public Builder curr_friend_sign(CurrFriendSignInfo r1) {
            this.curr_friend_sign = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCurrentFriendSignRes> r0 = ProtoAdapter.newMessageAdapter(GetCurrentFriendSignRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetCurrentFriendSignRes(Result r2, CurrFriendSignInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetCurrentFriendSignRes(Result r2, CurrFriendSignInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.curr_friend_sign = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCurrentFriendSignRes) == true) goto L8;
        return false;
    L8:
        GetCurrentFriendSignRes r6 = (GetCurrentFriendSignRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.curr_friend_sign, r6.curr_friend_sign) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        CurrFriendSignInfo r6 = this.curr_friend_sign;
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
        r0.result = this.result;
        r0.curr_friend_sign = this.curr_friend_sign;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
