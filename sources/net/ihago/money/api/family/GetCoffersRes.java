package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCoffersRes extends AndroidMessage<GetCoffersRes, Builder> {
    public static final ProtoAdapter<GetCoffersRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCoffersRes> CREATOR = null;
    public static final Long DEFAULT_BAG_REQUIRE = null;
    public static final Integer DEFAULT_BAG_STATUS = null;
    public static final Long DEFAULT_BALANCE = null;
    public static final Integer DEFAULT_MEMBER_ROLE = null;
    public static final Long DEFAULT_PEOPLE = null;
    public static final Boolean DEFAULT_SHOW_ENTRANCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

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

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long people;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean show_entrance;

    public static final class Builder extends Message.Builder<GetCoffersRes, Builder> {
        public long bag_require;
        public int bag_status;
        public long balance;
        public int member_role;
        public List<Long> open_bag_times;
        public long people;
        public Result result;
        public boolean show_entrance;

        public Builder() {
            this.open_bag_times = Internal.newMutableList();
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
        public GetCoffersRes build() {
            return new GetCoffersRes(this.result, Boolean.valueOf(this.show_entrance), Long.valueOf(this.balance), Long.valueOf(this.people), Integer.valueOf(this.bag_status), Long.valueOf(this.bag_require), this.open_bag_times, Integer.valueOf(this.member_role), super.buildUnknownFields());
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

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show_entrance(Boolean r1) {
            this.show_entrance = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetCoffersRes> r0 = ProtoAdapter.newMessageAdapter(GetCoffersRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOW_ENTRANCE = Boolean.FALSE;
        DEFAULT_BALANCE = 0L;
        DEFAULT_PEOPLE = 0L;
        DEFAULT_BAG_STATUS = 0;
        DEFAULT_BAG_REQUIRE = 0L;
        DEFAULT_MEMBER_ROLE = 0;
    }

    public GetCoffersRes(Result r11, Boolean r12, Long r13, Long r14, Integer r15, Long r16, List<Long> r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetCoffersRes(Result r2, Boolean r3, Long r4, Long r5, Integer r6, Long r7, List<Long> r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        this.result = r2;
        this.show_entrance = r3;
        this.balance = r4;
        this.people = r5;
        this.bag_status = r6;
        this.bag_require = r7;
        this.open_bag_times = Internal.immutableCopyOf("open_bag_times", r8);
        this.member_role = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCoffersRes) == true) goto L8;
        return false;
    L8:
        GetCoffersRes r6 = (GetCoffersRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (Internal.equals(this.show_entrance, r6.show_entrance) == false) goto L27;
        if (Internal.equals(this.balance, r6.balance) == false) goto L27;
        if (Internal.equals(this.people, r6.people) == false) goto L27;
        if (Internal.equals(this.bag_status, r6.bag_status) == false) goto L27;
        if (Internal.equals(this.bag_require, r6.bag_require) == false) goto L27;
        if (this.open_bag_times.equals(r6.open_bag_times) == false) goto L27;
        if (Internal.equals(this.member_role, r6.member_role) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.show_entrance;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.balance;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.people;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.bag_status;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.bag_require;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.open_bag_times.hashCode()) * 37;
        Integer r21 = this.member_role;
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
        r0.result = this.result;
        r0.show_entrance = this.show_entrance.booleanValue();
        r0.balance = this.balance.longValue();
        r0.people = this.people.longValue();
        r0.bag_status = this.bag_status.intValue();
        r0.bag_require = this.bag_require.longValue();
        r0.open_bag_times = Internal.copyOf(this.open_bag_times);
        r0.member_role = this.member_role.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
