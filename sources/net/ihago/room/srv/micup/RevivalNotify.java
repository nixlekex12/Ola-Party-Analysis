package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RevivalNotify extends AndroidMessage<RevivalNotify, Builder> {
    public static final ProtoAdapter<RevivalNotify> ADAPTER = null;
    public static final Parcelable.Creator<RevivalNotify> CREATOR = null;
    public static final Integer DEFAULT_AGREE = null;
    public static final Boolean DEFAULT_IS_FINISH = null;
    public static final Boolean DEFAULT_IS_SUCCESS = null;
    public static final Integer DEFAULT_TOTAL = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer agree;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_finish;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_success;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer total;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<RevivalNotify, Builder> {
        public int agree;
        public boolean is_finish;
        public boolean is_success;
        public int total;
        public long uid;

        public Builder() {
        }

        public Builder agree(Integer r1) {
            this.agree = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RevivalNotify build() {
            return new RevivalNotify(Long.valueOf(this.uid), Boolean.valueOf(this.is_finish), Boolean.valueOf(this.is_success), Integer.valueOf(this.agree), Integer.valueOf(this.total), super.buildUnknownFields());
        }

        public Builder is_finish(Boolean r1) {
            this.is_finish = r1.booleanValue();
            return this;
        }

        public Builder is_success(Boolean r1) {
            this.is_success = r1.booleanValue();
            return this;
        }

        public Builder total(Integer r1) {
            this.total = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RevivalNotify> r0 = ProtoAdapter.newMessageAdapter(RevivalNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_FINISH = r1;
        DEFAULT_IS_SUCCESS = r1;
        DEFAULT_AGREE = 0;
        DEFAULT_TOTAL = 0;
    }

    public RevivalNotify(Long r8, Boolean r9, Boolean r10, Integer r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public RevivalNotify(Long r2, Boolean r3, Boolean r4, Integer r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.is_finish = r3;
        this.is_success = r4;
        this.agree = r5;
        this.total = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RevivalNotify) == true) goto L8;
        return false;
    L8:
        RevivalNotify r6 = (RevivalNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.is_finish, r6.is_finish) == false) goto L21;
        if (Internal.equals(this.is_success, r6.is_success) == false) goto L21;
        if (Internal.equals(this.agree, r6.agree) == false) goto L21;
        if (Internal.equals(this.total, r6.total) == false) goto L21;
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
        Boolean r6 = this.is_finish;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_success;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.agree;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.total;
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
        r0.is_finish = this.is_finish.booleanValue();
        r0.is_success = this.is_success.booleanValue();
        r0.agree = this.agree.intValue();
        r0.total = this.total.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
