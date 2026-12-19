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
public final class IsTodaySignInRes extends AndroidMessage<IsTodaySignInRes, Builder> {
    public static final ProtoAdapter<IsTodaySignInRes> ADAPTER = null;
    public static final Parcelable.Creator<IsTodaySignInRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_SIGN_IN = null;
    public static final Boolean DEFAULT_SIGN_NOT_OPEN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_sign_in;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean sign_not_open;

    public static final class Builder extends Message.Builder<IsTodaySignInRes, Builder> {
        public boolean is_sign_in;
        public Result result;
        public boolean sign_not_open;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IsTodaySignInRes build() {
            return new IsTodaySignInRes(this.result, Boolean.valueOf(this.is_sign_in), Boolean.valueOf(this.sign_not_open), super.buildUnknownFields());
        }

        public Builder is_sign_in(Boolean r1) {
            this.is_sign_in = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sign_not_open(Boolean r1) {
            this.sign_not_open = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<IsTodaySignInRes> r0 = ProtoAdapter.newMessageAdapter(IsTodaySignInRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_SIGN_IN = r1;
        DEFAULT_SIGN_NOT_OPEN = r1;
    }

    public IsTodaySignInRes(Result r2, Boolean r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public IsTodaySignInRes(Result r2, Boolean r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.is_sign_in = r3;
        this.sign_not_open = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IsTodaySignInRes) == true) goto L8;
        return false;
    L8:
        IsTodaySignInRes r6 = (IsTodaySignInRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.is_sign_in, r6.is_sign_in) == false) goto L17;
        if (Internal.equals(this.sign_not_open, r6.sign_not_open) == false) goto L17;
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
        Boolean r6 = this.is_sign_in;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.sign_not_open;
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
        r0.is_sign_in = this.is_sign_in.booleanValue();
        r0.sign_not_open = this.sign_not_open.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
