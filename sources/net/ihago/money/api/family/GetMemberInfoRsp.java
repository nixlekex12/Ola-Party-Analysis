package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMemberInfoRsp extends AndroidMessage<GetMemberInfoRsp, Builder> {
    public static final ProtoAdapter<GetMemberInfoRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetMemberInfoRsp> CREATOR = null;
    public static final Boolean DEFAULT_ISPRESENTTODAY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean isPresentToday;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMemberInfoRsp, Builder> {
        public boolean isPresentToday;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMemberInfoRsp build() {
            return new GetMemberInfoRsp(this.result, Boolean.valueOf(this.isPresentToday), super.buildUnknownFields());
        }

        public Builder isPresentToday(Boolean r1) {
            this.isPresentToday = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMemberInfoRsp> r0 = ProtoAdapter.newMessageAdapter(GetMemberInfoRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ISPRESENTTODAY = Boolean.FALSE;
    }

    public GetMemberInfoRsp(Result r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetMemberInfoRsp(Result r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.isPresentToday = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMemberInfoRsp) == true) goto L8;
        return false;
    L8:
        GetMemberInfoRsp r6 = (GetMemberInfoRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.isPresentToday, r6.isPresentToday) == false) goto L15;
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
        Boolean r6 = this.isPresentToday;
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
        r0.isPresentToday = this.isPresentToday.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
