package net.ihago.money.api.mpl;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserVitalityRupeeRes extends AndroidMessage<GetUserVitalityRupeeRes, Builder> {
    public static final ProtoAdapter<GetUserVitalityRupeeRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserVitalityRupeeRes> CREATOR = null;
    public static final Long DEFAULT_LIMIT_RUPEE = null;
    public static final Long DEFAULT_LIMIT_VITALITY = null;
    public static final Long DEFAULT_RUPEE = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final Long DEFAULT_VITALITY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long limit_rupee;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long limit_vitality;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long rupee;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long vitality;

    public static final class Builder extends Message.Builder<GetUserVitalityRupeeRes, Builder> {
        public long limit_rupee;
        public long limit_vitality;
        public Result result;
        public long rupee;
        public long sequence;
        public long vitality;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserVitalityRupeeRes build() {
            return new GetUserVitalityRupeeRes(this.result, Long.valueOf(this.sequence), Long.valueOf(this.vitality), Long.valueOf(this.rupee), Long.valueOf(this.limit_vitality), Long.valueOf(this.limit_rupee), super.buildUnknownFields());
        }

        public Builder limit_rupee(Long r3) {
            this.limit_rupee = r3.longValue();
            return this;
        }

        public Builder limit_vitality(Long r3) {
            this.limit_vitality = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder rupee(Long r3) {
            this.rupee = r3.longValue();
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder vitality(Long r3) {
            this.vitality = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserVitalityRupeeRes> r0 = ProtoAdapter.newMessageAdapter(GetUserVitalityRupeeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_VITALITY = 0L;
        DEFAULT_RUPEE = 0L;
        DEFAULT_LIMIT_VITALITY = 0L;
        DEFAULT_LIMIT_RUPEE = 0L;
    }

    public GetUserVitalityRupeeRes(Result r9, Long r10, Long r11, Long r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetUserVitalityRupeeRes(Result r2, Long r3, Long r4, Long r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.sequence = r3;
        this.vitality = r4;
        this.rupee = r5;
        this.limit_vitality = r6;
        this.limit_rupee = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserVitalityRupeeRes) == true) goto L8;
        return false;
    L8:
        GetUserVitalityRupeeRes r6 = (GetUserVitalityRupeeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L23;
        if (Internal.equals(this.vitality, r6.vitality) == false) goto L23;
        if (Internal.equals(this.rupee, r6.rupee) == false) goto L23;
        if (Internal.equals(this.limit_vitality, r6.limit_vitality) == false) goto L23;
        if (Internal.equals(this.limit_rupee, r6.limit_rupee) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.vitality;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.rupee;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.limit_vitality;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.limit_rupee;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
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
        r0.sequence = this.sequence.longValue();
        r0.vitality = this.vitality.longValue();
        r0.rupee = this.rupee.longValue();
        r0.limit_vitality = this.limit_vitality.longValue();
        r0.limit_rupee = this.limit_rupee.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
