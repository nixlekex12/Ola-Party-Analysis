package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import moneycom.yy.hiyo.proto.User;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyContribDetail extends AndroidMessage<FamilyContribDetail, Builder> {
    public static final ProtoAdapter<FamilyContribDetail> ADAPTER = null;
    public static final Parcelable.Creator<FamilyContribDetail> CREATOR = null;
    public static final Long DEFAULT_ACTIVITY = null;
    public static final Long DEFAULT_CHARM = null;
    public static final Long DEFAULT_CONTRIBUTION = null;
    public static final Integer DEFAULT_LV = null;
    public static final Integer DEFAULT_RANK = null;
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long activity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long charm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long contribution;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long score;

    @WireField(adapter = "moneycom.yy.hiyo.proto.User#ADAPTER", tag = 2)
    public final User user;

    public static final class Builder extends Message.Builder<FamilyContribDetail, Builder> {
        public long activity;
        public long charm;
        public long contribution;
        public int lv;
        public int rank;
        public long score;
        public User user;

        public Builder() {
        }

        public Builder activity(Long r3) {
            this.activity = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyContribDetail build() {
            return new FamilyContribDetail(Integer.valueOf(this.rank), this.user, Long.valueOf(this.score), Long.valueOf(this.charm), Long.valueOf(this.contribution), Long.valueOf(this.activity), Integer.valueOf(this.lv), super.buildUnknownFields());
        }

        public Builder charm(Long r3) {
            this.charm = r3.longValue();
            return this;
        }

        public Builder contribution(Long r3) {
            this.contribution = r3.longValue();
            return this;
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder rank(Integer r1) {
            this.rank = r1.intValue();
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder user(User r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyContribDetail> r0 = ProtoAdapter.newMessageAdapter(FamilyContribDetail.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK = 0;
        DEFAULT_SCORE = 0L;
        DEFAULT_CHARM = 0L;
        DEFAULT_CONTRIBUTION = 0L;
        DEFAULT_ACTIVITY = 0L;
        DEFAULT_LV = 0;
    }

    public FamilyContribDetail(Integer r10, User r11, Long r12, Long r13, Long r14, Long r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public FamilyContribDetail(Integer r2, User r3, Long r4, Long r5, Long r6, Long r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this.rank = r2;
        this.user = r3;
        this.score = r4;
        this.charm = r5;
        this.contribution = r6;
        this.activity = r7;
        this.lv = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyContribDetail) == true) goto L8;
        return false;
    L8:
        FamilyContribDetail r6 = (FamilyContribDetail) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.rank, r6.rank) == false) goto L25;
        if (Internal.equals(this.user, r6.user) == false) goto L25;
        if (Internal.equals(this.score, r6.score) == false) goto L25;
        if (Internal.equals(this.charm, r6.charm) == false) goto L25;
        if (Internal.equals(this.contribution, r6.contribution) == false) goto L25;
        if (Internal.equals(this.activity, r6.activity) == false) goto L25;
        if (Internal.equals(this.lv, r6.lv) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.rank;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        User r6 = this.user;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.score;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.charm;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.contribution;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.activity;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.lv;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.rank = this.rank.intValue();
        r0.user = this.user;
        r0.score = this.score.longValue();
        r0.charm = this.charm.longValue();
        r0.contribution = this.contribution.longValue();
        r0.activity = this.activity.longValue();
        r0.lv = this.lv.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
