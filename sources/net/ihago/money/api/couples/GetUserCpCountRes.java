package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserCpCountRes extends AndroidMessage<GetUserCpCountRes, Builder> {
    public static final ProtoAdapter<GetUserCpCountRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserCpCountRes> CREATOR = null;
    public static final Long DEFAULT_CP_COUNT = null;
    public static final Boolean DEFAULT_IS_OVER_AGE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long cp_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_over_age;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetUserCpCountRes, Builder> {
        public long cp_count;
        public boolean is_over_age;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserCpCountRes build() {
            return new GetUserCpCountRes(this.result, Long.valueOf(this.cp_count), Boolean.valueOf(this.is_over_age), super.buildUnknownFields());
        }

        public Builder cp_count(Long r3) {
            this.cp_count = r3.longValue();
            return this;
        }

        public Builder is_over_age(Boolean r1) {
            this.is_over_age = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserCpCountRes> r0 = ProtoAdapter.newMessageAdapter(GetUserCpCountRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CP_COUNT = 0L;
        DEFAULT_IS_OVER_AGE = Boolean.FALSE;
    }

    public GetUserCpCountRes(Result r2, Long r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetUserCpCountRes(Result r2, Long r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.cp_count = r3;
        this.is_over_age = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserCpCountRes) == true) goto L8;
        return false;
    L8:
        GetUserCpCountRes r6 = (GetUserCpCountRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.cp_count, r6.cp_count) == false) goto L17;
        if (Internal.equals(this.is_over_age, r6.is_over_age) == false) goto L17;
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
        Long r6 = this.cp_count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_over_age;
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
        r0.cp_count = this.cp_count.longValue();
        r0.is_over_age = this.is_over_age.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
