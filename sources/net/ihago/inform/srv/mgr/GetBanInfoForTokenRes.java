package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBanInfoForTokenRes extends AndroidMessage<GetBanInfoForTokenRes, Builder> {
    public static final ProtoAdapter<GetBanInfoForTokenRes> ADAPTER = null;
    public static final Parcelable.Creator<GetBanInfoForTokenRes> CREATOR = null;
    public static final Long DEFAULT_BAN_REASON = null;
    public static final Long DEFAULT_UNSEAL_TIME = null;
    public static final Boolean DEFAULT_USE_TOKEN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long ban_reason;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long unseal_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean use_token;

    public static final class Builder extends Message.Builder<GetBanInfoForTokenRes, Builder> {
        public long ban_reason;
        public Result result;
        public long unseal_time;
        public boolean use_token;

        public Builder() {
        }

        public Builder ban_reason(Long r3) {
            this.ban_reason = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBanInfoForTokenRes build() {
            return new GetBanInfoForTokenRes(this.result, Long.valueOf(this.unseal_time), Long.valueOf(this.ban_reason), Boolean.valueOf(this.use_token), super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder unseal_time(Long r3) {
            this.unseal_time = r3.longValue();
            return this;
        }

        public Builder use_token(Boolean r1) {
            this.use_token = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetBanInfoForTokenRes> r0 = ProtoAdapter.newMessageAdapter(GetBanInfoForTokenRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UNSEAL_TIME = 0L;
        DEFAULT_BAN_REASON = 0L;
        DEFAULT_USE_TOKEN = Boolean.FALSE;
    }

    public GetBanInfoForTokenRes(Result r7, Long r8, Long r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetBanInfoForTokenRes(Result r2, Long r3, Long r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.unseal_time = r3;
        this.ban_reason = r4;
        this.use_token = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBanInfoForTokenRes) == true) goto L8;
        return false;
    L8:
        GetBanInfoForTokenRes r6 = (GetBanInfoForTokenRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.unseal_time, r6.unseal_time) == false) goto L19;
        if (Internal.equals(this.ban_reason, r6.ban_reason) == false) goto L19;
        if (Internal.equals(this.use_token, r6.use_token) == false) goto L19;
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
        Long r6 = this.unseal_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.ban_reason;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.use_token;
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
        r0.unseal_time = this.unseal_time.longValue();
        r0.ban_reason = this.ban_reason.longValue();
        r0.use_token = this.use_token.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
