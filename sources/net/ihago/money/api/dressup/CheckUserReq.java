package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CheckUserReq extends AndroidMessage<CheckUserReq, Builder> {
    public static final ProtoAdapter<CheckUserReq> ADAPTER = null;
    public static final Parcelable.Creator<CheckUserReq> CREATOR = null;
    public static final Boolean DEFAULT_CHECK_EXIST = null;
    public static final Boolean DEFAULT_CHECK_NEW = null;
    public static final Boolean DEFAULT_CHECK_PAID = null;
    public static final Boolean DEFAULT_CHECK_WISH_GUIDE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean check_exist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean check_new;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean check_paid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean check_wish_guide;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<CheckUserReq, Builder> {
        public boolean check_exist;
        public boolean check_new;
        public boolean check_paid;
        public boolean check_wish_guide;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckUserReq build() {
            return new CheckUserReq(Long.valueOf(this.uid), Boolean.valueOf(this.check_paid), Boolean.valueOf(this.check_new), Boolean.valueOf(this.check_wish_guide), Boolean.valueOf(this.check_exist), super.buildUnknownFields());
        }

        public Builder check_exist(Boolean r1) {
            this.check_exist = r1.booleanValue();
            return this;
        }

        public Builder check_new(Boolean r1) {
            this.check_new = r1.booleanValue();
            return this;
        }

        public Builder check_paid(Boolean r1) {
            this.check_paid = r1.booleanValue();
            return this;
        }

        public Builder check_wish_guide(Boolean r1) {
            this.check_wish_guide = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CheckUserReq> r0 = ProtoAdapter.newMessageAdapter(CheckUserReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_CHECK_PAID = r1;
        DEFAULT_CHECK_NEW = r1;
        DEFAULT_CHECK_WISH_GUIDE = r1;
        DEFAULT_CHECK_EXIST = r1;
    }

    public CheckUserReq(Long r8, Boolean r9, Boolean r10, Boolean r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CheckUserReq(Long r2, Boolean r3, Boolean r4, Boolean r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.check_paid = r3;
        this.check_new = r4;
        this.check_wish_guide = r5;
        this.check_exist = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CheckUserReq) == true) goto L8;
        return false;
    L8:
        CheckUserReq r6 = (CheckUserReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.check_paid, r6.check_paid) == false) goto L21;
        if (Internal.equals(this.check_new, r6.check_new) == false) goto L21;
        if (Internal.equals(this.check_wish_guide, r6.check_wish_guide) == false) goto L21;
        if (Internal.equals(this.check_exist, r6.check_exist) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.check_paid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.check_new;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.check_wish_guide;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.check_exist;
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
        r0.uid = this.uid.longValue();
        r0.check_paid = this.check_paid.booleanValue();
        r0.check_new = this.check_new.booleanValue();
        r0.check_wish_guide = this.check_wish_guide.booleanValue();
        r0.check_exist = this.check_exist.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
