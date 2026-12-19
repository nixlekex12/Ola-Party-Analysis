package net.ihago.money.api.family;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCoffersTaskRes extends AndroidMessage<GetCoffersTaskRes, Builder> {
    public static final ProtoAdapter<GetCoffersTaskRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCoffersTaskRes> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final Long DEFAULT_BAG_REQUIRE = null;
    public static final Integer DEFAULT_BAG_STATUS = null;
    public static final Long DEFAULT_BALANCE = null;
    public static final Integer DEFAULT_MEMBER_ROLE = null;
    public static final Long DEFAULT_PEOPLE = null;
    public static final Long DEFAULT_RANK_KEY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long amount;

    @WireField(adapter = "net.ihago.money.api.family.CoffersTask#ADAPTER", label = WireField.Label.REPEATED, tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final List<CoffersTask> amount_tasks;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long bag_require;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer bag_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long balance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer member_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 14)
    public final List<Long> open_bag_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long people;

    @WireField(adapter = "net.ihago.money.api.family.CoffersTask#ADAPTER", label = WireField.Label.REPEATED, tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final List<CoffersTask> people_tasks;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long rank_key;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.family.CoffersTask#ADAPTER", label = WireField.Label.REPEATED, tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final List<CoffersTask> temp_tasks;

    public static final class Builder extends Message.Builder<GetCoffersTaskRes, Builder> {
        public long amount;
        public List<CoffersTask> amount_tasks;
        public long bag_require;
        public int bag_status;
        public long balance;
        public int member_role;
        public List<Long> open_bag_times;
        public long people;
        public List<CoffersTask> people_tasks;
        public long rank_key;
        public Result result;
        public List<CoffersTask> temp_tasks;

        public Builder() {
            this.open_bag_times = Internal.newMutableList();
            this.people_tasks = Internal.newMutableList();
            this.amount_tasks = Internal.newMutableList();
            this.temp_tasks = Internal.newMutableList();
        }

        public Builder amount(Long r3) {
            this.amount = r3.longValue();
            return this;
        }

        public Builder amount_tasks(List<CoffersTask> r1) {
            Internal.checkElementsNotNull(r1);
            this.amount_tasks = r1;
            return this;
        }

        public Builder bag_require(Long r3) {
            this.bag_require = r3.longValue();
            return this;
        }

        public Builder bag_status(Integer r1) {
            this.bag_status = r1.intValue();
            return this;
        }

        public Builder balance(Long r3) {
            this.balance = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCoffersTaskRes build() {
            return new GetCoffersTaskRes(this.result, Long.valueOf(this.balance), Integer.valueOf(this.bag_status), Long.valueOf(this.bag_require), this.open_bag_times, Integer.valueOf(this.member_role), Long.valueOf(this.people), Long.valueOf(this.amount), Long.valueOf(this.rank_key), this.people_tasks, this.amount_tasks, this.temp_tasks, super.buildUnknownFields());
        }

        public Builder member_role(Integer r1) {
            this.member_role = r1.intValue();
            return this;
        }

        public Builder open_bag_times(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.open_bag_times = r1;
            return this;
        }

        public Builder people(Long r3) {
            this.people = r3.longValue();
            return this;
        }

        public Builder people_tasks(List<CoffersTask> r1) {
            Internal.checkElementsNotNull(r1);
            this.people_tasks = r1;
            return this;
        }

        public Builder rank_key(Long r3) {
            this.rank_key = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder temp_tasks(List<CoffersTask> r1) {
            Internal.checkElementsNotNull(r1);
            this.temp_tasks = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCoffersTaskRes> r0 = ProtoAdapter.newMessageAdapter(GetCoffersTaskRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BALANCE = 0L;
        DEFAULT_BAG_STATUS = 0;
        DEFAULT_BAG_REQUIRE = 0L;
        DEFAULT_MEMBER_ROLE = 0;
        DEFAULT_PEOPLE = 0L;
        DEFAULT_AMOUNT = 0L;
        DEFAULT_RANK_KEY = 0L;
    }

    public GetCoffersTaskRes(Result r15, Long r16, Integer r17, Long r18, List<Long> r19, Integer r20, Long r21, Long r22, Long r23, List<CoffersTask> r24, List<CoffersTask> r25, List<CoffersTask> r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public GetCoffersTaskRes(Result r2, Long r3, Integer r4, Long r5, List<Long> r6, Integer r7, Long r8, Long r9, Long r10, List<CoffersTask> r11, List<CoffersTask> r12, List<CoffersTask> r13, ByteString r14) {
        super(ADAPTER, r14);
        this.result = r2;
        this.balance = r3;
        this.bag_status = r4;
        this.bag_require = r5;
        this.open_bag_times = Internal.immutableCopyOf("open_bag_times", r6);
        this.member_role = r7;
        this.people = r8;
        this.amount = r9;
        this.rank_key = r10;
        this.people_tasks = Internal.immutableCopyOf("people_tasks", r11);
        this.amount_tasks = Internal.immutableCopyOf("amount_tasks", r12);
        this.temp_tasks = Internal.immutableCopyOf("temp_tasks", r13);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCoffersTaskRes) == true) goto L8;
        return false;
    L8:
        GetCoffersTaskRes r6 = (GetCoffersTaskRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L35;
        if (Internal.equals(this.balance, r6.balance) == false) goto L35;
        if (Internal.equals(this.bag_status, r6.bag_status) == false) goto L35;
        if (Internal.equals(this.bag_require, r6.bag_require) == false) goto L35;
        if (this.open_bag_times.equals(r6.open_bag_times) == false) goto L35;
        if (Internal.equals(this.member_role, r6.member_role) == false) goto L35;
        if (Internal.equals(this.people, r6.people) == false) goto L35;
        if (Internal.equals(this.amount, r6.amount) == false) goto L35;
        if (Internal.equals(this.rank_key, r6.rank_key) == false) goto L35;
        if (this.people_tasks.equals(r6.people_tasks) == false) goto L35;
        if (this.amount_tasks.equals(r6.amount_tasks) == false) goto L35;
        if (this.temp_tasks.equals(r6.temp_tasks) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.balance;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.bag_status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.bag_require;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.open_bag_times.hashCode()) * 37;
        Integer r15 = this.member_role;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.people;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.amount;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.rank_key;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = ((((((r23 + r3) * 37) + this.people_tasks.hashCode()) * 37) + this.amount_tasks.hashCode()) * 37) + this.temp_tasks.hashCode();
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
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
    L37:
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
        r0.balance = this.balance.longValue();
        r0.bag_status = this.bag_status.intValue();
        r0.bag_require = this.bag_require.longValue();
        r0.open_bag_times = Internal.copyOf(this.open_bag_times);
        r0.member_role = this.member_role.intValue();
        r0.people = this.people.longValue();
        r0.amount = this.amount.longValue();
        r0.rank_key = this.rank_key.longValue();
        r0.people_tasks = Internal.copyOf(this.people_tasks);
        r0.amount_tasks = Internal.copyOf(this.amount_tasks);
        r0.temp_tasks = Internal.copyOf(this.temp_tasks);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
