package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetGlobalExchangeLogsReq extends AndroidMessage<GetGlobalExchangeLogsReq, Builder> {
    public static final ProtoAdapter<GetGlobalExchangeLogsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGlobalExchangeLogsReq> CREATOR = null;
    public static final Boolean DEFAULT_IS_LUDO_CHALLENGE_OPEN = null;
    public static final Integer DEFAULT_LIMIT = null;
    public static final Integer DEFAULT_OFFSET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean is_ludo_challenge_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer offset;

    public static final class Builder extends Message.Builder<GetGlobalExchangeLogsReq, Builder> {
        public BaseReq base;
        public boolean is_ludo_challenge_open;
        public int limit;
        public int offset;

        public Builder() {
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGlobalExchangeLogsReq build() {
            return new GetGlobalExchangeLogsReq(this.base, Integer.valueOf(this.limit), Integer.valueOf(this.offset), Boolean.valueOf(this.is_ludo_challenge_open), super.buildUnknownFields());
        }

        public Builder is_ludo_challenge_open(Boolean r1) {
            this.is_ludo_challenge_open = r1.booleanValue();
            return this;
        }

        public Builder limit(Integer r1) {
            this.limit = r1.intValue();
            return this;
        }

        public Builder offset(Integer r1) {
            this.offset = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGlobalExchangeLogsReq> r0 = ProtoAdapter.newMessageAdapter(GetGlobalExchangeLogsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIMIT = 0;
        DEFAULT_OFFSET = 0;
        DEFAULT_IS_LUDO_CHALLENGE_OPEN = Boolean.FALSE;
    }

    public GetGlobalExchangeLogsReq(BaseReq r7, Integer r8, Integer r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetGlobalExchangeLogsReq(BaseReq r2, Integer r3, Integer r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.base = r2;
        this.limit = r3;
        this.offset = r4;
        this.is_ludo_challenge_open = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGlobalExchangeLogsReq) == true) goto L8;
        return false;
    L8:
        GetGlobalExchangeLogsReq r6 = (GetGlobalExchangeLogsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L19;
        if (Internal.equals(this.limit, r6.limit) == false) goto L19;
        if (Internal.equals(this.offset, r6.offset) == false) goto L19;
        if (Internal.equals(this.is_ludo_challenge_open, r6.is_ludo_challenge_open) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.limit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.offset;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_ludo_challenge_open;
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
        r0.base = this.base;
        r0.limit = this.limit.intValue();
        r0.offset = this.offset.intValue();
        r0.is_ludo_challenge_open = this.is_ludo_challenge_open.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
