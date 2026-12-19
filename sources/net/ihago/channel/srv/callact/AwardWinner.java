package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AwardWinner extends AndroidMessage<AwardWinner, Builder> {
    public static final ProtoAdapter<AwardWinner> ADAPTER = null;
    public static final Parcelable.Creator<AwardWinner> CREATOR = null;
    public static final Integer DEFAULT_GRADE_TYPE = null;
    public static final Long DEFAULT_RANK = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Long DEFAULT_VALUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer grade_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer status;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long value;

    public static final class Builder extends Message.Builder<AwardWinner, Builder> {
        public int grade_type;
        public long rank;
        public int status;
        public UserInfo user;
        public long value;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AwardWinner build() {
            return new AwardWinner(this.user, Long.valueOf(this.rank), Integer.valueOf(this.grade_type), Long.valueOf(this.value), Integer.valueOf(this.status), super.buildUnknownFields());
        }

        public Builder grade_type(Integer r1) {
            this.grade_type = r1.intValue();
            return this;
        }

        public Builder rank(Long r3) {
            this.rank = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }

        public Builder value(Long r3) {
            this.value = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AwardWinner> r0 = ProtoAdapter.newMessageAdapter(AwardWinner.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK = 0L;
        DEFAULT_GRADE_TYPE = 0;
        DEFAULT_VALUE = 0L;
        DEFAULT_STATUS = 0;
    }

    public AwardWinner(UserInfo r8, Long r9, Integer r10, Long r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public AwardWinner(UserInfo r2, Long r3, Integer r4, Long r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.user = r2;
        this.rank = r3;
        this.grade_type = r4;
        this.value = r5;
        this.status = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AwardWinner) == true) goto L8;
        return false;
    L8:
        AwardWinner r6 = (AwardWinner) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L21;
        if (Internal.equals(this.rank, r6.rank) == false) goto L21;
        if (Internal.equals(this.grade_type, r6.grade_type) == false) goto L21;
        if (Internal.equals(this.value, r6.value) == false) goto L21;
        if (Internal.equals(this.status, r6.status) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.rank;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.grade_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.value;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.status;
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
        r0.user = this.user;
        r0.rank = this.rank.longValue();
        r0.grade_type = this.grade_type.intValue();
        r0.value = this.value.longValue();
        r0.status = this.status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
