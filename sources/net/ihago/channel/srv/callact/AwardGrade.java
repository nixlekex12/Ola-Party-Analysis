package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AwardGrade extends AndroidMessage<AwardGrade, Builder> {
    public static final ProtoAdapter<AwardGrade> ADAPTER = null;
    public static final Parcelable.Creator<AwardGrade> CREATOR = null;
    public static final Integer DEFAULT_GRADE_TYPE = null;
    public static final Long DEFAULT_WINNER_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.AwardGift#ADAPTER", tag = 2)
    public final AwardGift gift;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer grade_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long winner_limit;

    public static final class Builder extends Message.Builder<AwardGrade, Builder> {
        public AwardGift gift;
        public int grade_type;
        public long winner_limit;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AwardGrade build() {
            return new AwardGrade(Integer.valueOf(this.grade_type), this.gift, Long.valueOf(this.winner_limit), super.buildUnknownFields());
        }

        public Builder gift(AwardGift r1) {
            this.gift = r1;
            return this;
        }

        public Builder grade_type(Integer r1) {
            this.grade_type = r1.intValue();
            return this;
        }

        public Builder winner_limit(Long r3) {
            this.winner_limit = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AwardGrade> r0 = ProtoAdapter.newMessageAdapter(AwardGrade.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GRADE_TYPE = 0;
        DEFAULT_WINNER_LIMIT = 0L;
    }

    public AwardGrade(Integer r2, AwardGift r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AwardGrade(Integer r2, AwardGift r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.grade_type = r2;
        this.gift = r3;
        this.winner_limit = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AwardGrade) == true) goto L8;
        return false;
    L8:
        AwardGrade r6 = (AwardGrade) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.grade_type, r6.grade_type) == false) goto L17;
        if (Internal.equals(this.gift, r6.gift) == false) goto L17;
        if (Internal.equals(this.winner_limit, r6.winner_limit) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.grade_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        AwardGift r6 = this.gift;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.winner_limit;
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
        r0.grade_type = this.grade_type.intValue();
        r0.gift = this.gift;
        r0.winner_limit = this.winner_limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
