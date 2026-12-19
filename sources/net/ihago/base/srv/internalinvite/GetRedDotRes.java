package net.ihago.base.srv.internalinvite;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetRedDotRes extends AndroidMessage<GetRedDotRes, Builder> {
    public static final ProtoAdapter<GetRedDotRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRedDotRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_RED_DOT = null;
    public static final Long DEFAULT_NOT_USE_CODE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_red_dot;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long not_use_code;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetRedDotRes, Builder> {
        public boolean is_red_dot;
        public long not_use_code;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRedDotRes build() {
            return new GetRedDotRes(this.result, Boolean.valueOf(this.is_red_dot), Long.valueOf(this.not_use_code), super.buildUnknownFields());
        }

        public Builder is_red_dot(Boolean r1) {
            this.is_red_dot = r1.booleanValue();
            return this;
        }

        public Builder not_use_code(Long r3) {
            this.not_use_code = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRedDotRes> r0 = ProtoAdapter.newMessageAdapter(GetRedDotRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_RED_DOT = Boolean.FALSE;
        DEFAULT_NOT_USE_CODE = 0L;
    }

    public GetRedDotRes(Result r2, Boolean r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetRedDotRes(Result r2, Boolean r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.is_red_dot = r3;
        this.not_use_code = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRedDotRes) == true) goto L8;
        return false;
    L8:
        GetRedDotRes r6 = (GetRedDotRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.is_red_dot, r6.is_red_dot) == false) goto L17;
        if (Internal.equals(this.not_use_code, r6.not_use_code) == false) goto L17;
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
        Boolean r6 = this.is_red_dot;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.not_use_code;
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
        r0.is_red_dot = this.is_red_dot.booleanValue();
        r0.not_use_code = this.not_use_code.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
