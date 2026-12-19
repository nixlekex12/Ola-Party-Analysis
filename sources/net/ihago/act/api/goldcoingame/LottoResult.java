package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class LottoResult extends AndroidMessage<LottoResult, Builder> {
    public static final ProtoAdapter<LottoResult> ADAPTER = null;
    public static final Parcelable.Creator<LottoResult> CREATOR = null;
    public static final Long DEFAULT_ACTIVITY_ID = null;
    public static final Long DEFAULT_ACTIVITY_TIME = null;
    public static final Long DEFAULT_BETTING_ID = null;
    public static final Long DEFAULT_BETTING_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long activity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long activity_time;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.LottoAward#ADAPTER", tag = 6)
    public final LottoAward award;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long betting_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long betting_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 5)
    public final List<Integer> nums;

    public static final class Builder extends Message.Builder<LottoResult, Builder> {
        public long activity_id;
        public long activity_time;
        public LottoAward award;
        public long betting_id;
        public long betting_time;
        public List<Integer> nums;

        public Builder() {
            this.nums = Internal.newMutableList();
        }

        public Builder activity_id(Long r3) {
            this.activity_id = r3.longValue();
            return this;
        }

        public Builder activity_time(Long r3) {
            this.activity_time = r3.longValue();
            return this;
        }

        public Builder award(LottoAward r1) {
            this.award = r1;
            return this;
        }

        public Builder betting_id(Long r3) {
            this.betting_id = r3.longValue();
            return this;
        }

        public Builder betting_time(Long r3) {
            this.betting_time = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LottoResult build() {
            return new LottoResult(Long.valueOf(this.betting_id), Long.valueOf(this.betting_time), Long.valueOf(this.activity_id), Long.valueOf(this.activity_time), this.nums, this.award, super.buildUnknownFields());
        }

        public Builder nums(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.nums = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LottoResult> r0 = ProtoAdapter.newMessageAdapter(LottoResult.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BETTING_ID = 0L;
        DEFAULT_BETTING_TIME = 0L;
        DEFAULT_ACTIVITY_ID = 0L;
        DEFAULT_ACTIVITY_TIME = 0L;
    }

    public LottoResult(Long r9, Long r10, Long r11, Long r12, List<Integer> r13, LottoAward r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public LottoResult(Long r2, Long r3, Long r4, Long r5, List<Integer> r6, LottoAward r7, ByteString r8) {
        super(ADAPTER, r8);
        this.betting_id = r2;
        this.betting_time = r3;
        this.activity_id = r4;
        this.activity_time = r5;
        this.nums = Internal.immutableCopyOf("nums", r6);
        this.award = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LottoResult) == true) goto L8;
        return false;
    L8:
        LottoResult r6 = (LottoResult) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.betting_id, r6.betting_id) == false) goto L23;
        if (Internal.equals(this.betting_time, r6.betting_time) == false) goto L23;
        if (Internal.equals(this.activity_id, r6.activity_id) == false) goto L23;
        if (Internal.equals(this.activity_time, r6.activity_time) == false) goto L23;
        if (this.nums.equals(r6.nums) == false) goto L23;
        if (Internal.equals(this.award, r6.award) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.betting_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.betting_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.activity_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.activity_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.nums.hashCode()) * 37;
        LottoAward r15 = this.award;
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
        r0.betting_id = this.betting_id.longValue();
        r0.betting_time = this.betting_time.longValue();
        r0.activity_id = this.activity_id.longValue();
        r0.activity_time = this.activity_time.longValue();
        r0.nums = Internal.copyOf(this.nums);
        r0.award = this.award;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
