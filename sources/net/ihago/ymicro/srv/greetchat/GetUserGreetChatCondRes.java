package net.ihago.ymicro.srv.greetchat;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserGreetChatCondRes extends AndroidMessage<GetUserGreetChatCondRes, Builder> {
    public static final ProtoAdapter<GetUserGreetChatCondRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserGreetChatCondRes> CREATOR = null;
    public static final Long DEFAULT_INTERVAL_TO_REFRESH_COND = null;
    public static final Boolean DEFAULT_IS_NEW_REGISTER_USER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long interval_to_refresh_cond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_new_register_user;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetUserGreetChatCondRes, Builder> {
        public long interval_to_refresh_cond;
        public boolean is_new_register_user;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserGreetChatCondRes build() {
            return new GetUserGreetChatCondRes(this.result, Boolean.valueOf(this.is_new_register_user), Long.valueOf(this.interval_to_refresh_cond), super.buildUnknownFields());
        }

        public Builder interval_to_refresh_cond(Long r3) {
            this.interval_to_refresh_cond = r3.longValue();
            return this;
        }

        public Builder is_new_register_user(Boolean r1) {
            this.is_new_register_user = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserGreetChatCondRes> r0 = ProtoAdapter.newMessageAdapter(GetUserGreetChatCondRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_NEW_REGISTER_USER = Boolean.FALSE;
        DEFAULT_INTERVAL_TO_REFRESH_COND = 0L;
    }

    public GetUserGreetChatCondRes(Result r2, Boolean r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetUserGreetChatCondRes(Result r2, Boolean r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.is_new_register_user = r3;
        this.interval_to_refresh_cond = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserGreetChatCondRes) == true) goto L8;
        return false;
    L8:
        GetUserGreetChatCondRes r6 = (GetUserGreetChatCondRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.is_new_register_user, r6.is_new_register_user) == false) goto L17;
        if (Internal.equals(this.interval_to_refresh_cond, r6.interval_to_refresh_cond) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_new_register_user;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.interval_to_refresh_cond;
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
        r0.result = this.result;
        r0.is_new_register_user = this.is_new_register_user.booleanValue();
        r0.interval_to_refresh_cond = this.interval_to_refresh_cond.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
