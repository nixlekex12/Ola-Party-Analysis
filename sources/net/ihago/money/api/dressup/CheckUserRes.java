package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CheckUserRes extends AndroidMessage<CheckUserRes, Builder> {
    public static final ProtoAdapter<CheckUserRes> ADAPTER = null;
    public static final Parcelable.Creator<CheckUserRes> CREATOR = null;
    public static final Boolean DEFAULT_EXIST = null;
    public static final Boolean DEFAULT_NEW_ = null;
    public static final Boolean DEFAULT_PAID = null;
    public static final Boolean DEFAULT_WISH_GUIDE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean exist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean new_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean paid;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean wish_guide;

    public static final class Builder extends Message.Builder<CheckUserRes, Builder> {
        public boolean exist;
        public boolean new_;
        public boolean paid;
        public Result result;
        public boolean wish_guide;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckUserRes build() {
            return new CheckUserRes(this.result, Boolean.valueOf(this.paid), Boolean.valueOf(this.new_), Boolean.valueOf(this.wish_guide), Boolean.valueOf(this.exist), super.buildUnknownFields());
        }

        public Builder exist(Boolean r1) {
            this.exist = r1.booleanValue();
            return this;
        }

        public Builder new_(Boolean r1) {
            this.new_ = r1.booleanValue();
            return this;
        }

        public Builder paid(Boolean r1) {
            this.paid = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder wish_guide(Boolean r1) {
            this.wish_guide = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CheckUserRes> r0 = ProtoAdapter.newMessageAdapter(CheckUserRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_PAID = r1;
        DEFAULT_NEW_ = r1;
        DEFAULT_WISH_GUIDE = r1;
        DEFAULT_EXIST = r1;
    }

    public CheckUserRes(Result r8, Boolean r9, Boolean r10, Boolean r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CheckUserRes(Result r2, Boolean r3, Boolean r4, Boolean r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.paid = r3;
        this.new_ = r4;
        this.wish_guide = r5;
        this.exist = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CheckUserRes) == true) goto L8;
        return false;
    L8:
        CheckUserRes r6 = (CheckUserRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.paid, r6.paid) == false) goto L21;
        if (Internal.equals(this.new_, r6.new_) == false) goto L21;
        if (Internal.equals(this.wish_guide, r6.wish_guide) == false) goto L21;
        if (Internal.equals(this.exist, r6.exist) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.paid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.new_;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.wish_guide;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.exist;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.paid = this.paid.booleanValue();
        r0.new_ = this.new_.booleanValue();
        r0.wish_guide = this.wish_guide.booleanValue();
        r0.exist = this.exist.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
