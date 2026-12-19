package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class CheckUserAccountRsp extends AndroidMessage<CheckUserAccountRsp, Builder> {
    public static final ProtoAdapter<CheckUserAccountRsp> ADAPTER = null;
    public static final Parcelable.Creator<CheckUserAccountRsp> CREATOR = null;
    public static final Boolean DEFAULT_EXIST = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean exist;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<CheckUserAccountRsp, Builder> {
        public boolean exist;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckUserAccountRsp build() {
            return new CheckUserAccountRsp(this.result, Boolean.valueOf(this.exist), super.buildUnknownFields());
        }

        public Builder exist(Boolean r1) {
            this.exist = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CheckUserAccountRsp> r0 = ProtoAdapter.newMessageAdapter(CheckUserAccountRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXIST = Boolean.FALSE;
    }

    public CheckUserAccountRsp(Result r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CheckUserAccountRsp(Result r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.exist = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CheckUserAccountRsp) == true) goto L8;
        return false;
    L8:
        CheckUserAccountRsp r6 = (CheckUserAccountRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.exist, r6.exist) == false) goto L15;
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
        Boolean r6 = this.exist;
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
        r0.exist = this.exist.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
