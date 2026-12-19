package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CheckUserThemeRightRes extends AndroidMessage<CheckUserThemeRightRes, Builder> {
    public static final ProtoAdapter<CheckUserThemeRightRes> ADAPTER = null;
    public static final Parcelable.Creator<CheckUserThemeRightRes> CREATOR = null;
    public static final Integer DEFAULT_FORBID_REASON = null;
    public static final Boolean DEFAULT_HAS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer forbid_reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean has;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<CheckUserThemeRightRes, Builder> {
        public int forbid_reason;
        public boolean has;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckUserThemeRightRes build() {
            return new CheckUserThemeRightRes(this.result, Boolean.valueOf(this.has), Integer.valueOf(this.forbid_reason), super.buildUnknownFields());
        }

        public Builder forbid_reason(Integer r1) {
            this.forbid_reason = r1.intValue();
            return this;
        }

        public Builder has(Boolean r1) {
            this.has = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CheckUserThemeRightRes> r0 = ProtoAdapter.newMessageAdapter(CheckUserThemeRightRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS = Boolean.FALSE;
        DEFAULT_FORBID_REASON = 0;
    }

    public CheckUserThemeRightRes(Result r2, Boolean r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public CheckUserThemeRightRes(Result r2, Boolean r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.has = r3;
        this.forbid_reason = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CheckUserThemeRightRes) == true) goto L8;
        return false;
    L8:
        CheckUserThemeRightRes r6 = (CheckUserThemeRightRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.has, r6.has) == false) goto L17;
        if (Internal.equals(this.forbid_reason, r6.forbid_reason) == false) goto L17;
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
        Boolean r6 = this.has;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.forbid_reason;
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
        r0.has = this.has.booleanValue();
        r0.forbid_reason = this.forbid_reason.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
