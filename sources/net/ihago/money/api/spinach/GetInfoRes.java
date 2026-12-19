package net.ihago.money.api.spinach;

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
public final class GetInfoRes extends AndroidMessage<GetInfoRes, Builder> {
    public static final ProtoAdapter<GetInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetInfoRes> CREATOR = null;
    public static final Integer DEFAULT_CONF_ID = null;
    public static final Integer DEFAULT_DAY_MAX_DIAMOND = null;
    public static final Integer DEFAULT_DIAMOND = null;
    public static final Long DEFAULT_RECORD_ID = null;
    public static final Status DEFAULT_STATUS = null;
    public static final Long DEFAULT_STATUS_CHANGED_TIME = null;
    public static final Integer DEFAULT_TODAY_DIAMOND = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _status_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conf_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer day_max_diamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer diamond;

    @WireField(adapter = "net.ihago.money.api.spinach.MemberResult#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<MemberResult> members;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long record_id;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.spinach.Status#ADAPTER", tag = 5)
    public final Status status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long status_changed_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer today_diamond;

    public static final class Builder extends Message.Builder<GetInfoRes, Builder> {
        private int _status_value;
        public int conf_id;
        public int day_max_diamond;
        public int diamond;
        public List<MemberResult> members;
        public long record_id;
        public Result result;
        public Status status;
        public long status_changed_time;
        public int today_diamond;

        public Builder() {
            this.members = Internal.newMutableList();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._status_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetInfoRes build() {
            return new GetInfoRes(this.result, Long.valueOf(this.record_id), Integer.valueOf(this.conf_id), Integer.valueOf(this.diamond), this.status, this._status_value, Long.valueOf(this.status_changed_time), this.members, Integer.valueOf(this.day_max_diamond), Integer.valueOf(this.today_diamond), super.buildUnknownFields());
        }

        public Builder conf_id(Integer r1) {
            this.conf_id = r1.intValue();
            return this;
        }

        public Builder day_max_diamond(Integer r1) {
            this.day_max_diamond = r1.intValue();
            return this;
        }

        public Builder diamond(Integer r1) {
            this.diamond = r1.intValue();
            return this;
        }

        public Builder members(List<MemberResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.members = r1;
            return this;
        }

        public Builder record_id(Long r3) {
            this.record_id = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder status(Status r2) {
            this.status = r2;
            if (r2 == Status.UNRECOGNIZED) goto L5;
            this._status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder status_changed_time(Long r3) {
            this.status_changed_time = r3.longValue();
            return this;
        }

        public Builder today_diamond(Integer r1) {
            this.today_diamond = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RECORD_ID = 0L;
        DEFAULT_CONF_ID = 0;
        DEFAULT_DIAMOND = 0;
        DEFAULT_STATUS = Status.NONE;
        DEFAULT_STATUS_CHANGED_TIME = 0L;
        DEFAULT_DAY_MAX_DIAMOND = 0;
        DEFAULT_TODAY_DIAMOND = 0;
    }

    public GetInfoRes(Result r13, Long r14, Integer r15, Integer r16, Status r17, int r18, Long r19, List<MemberResult> r20, Integer r21, Integer r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public GetInfoRes(Result r2, Long r3, Integer r4, Integer r5, Status r6, int r7, Long r8, List<MemberResult> r9, Integer r10, Integer r11, ByteString r12) {
        super(ADAPTER, r12);
        DEFAULT_STATUS.getValue();
        this.result = r2;
        this.record_id = r3;
        this.conf_id = r4;
        this.diamond = r5;
        this.status = r6;
        this._status_value = r7;
        this.status_changed_time = r8;
        this.members = Internal.immutableCopyOf("members", r9);
        this.day_max_diamond = r10;
        this.today_diamond = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetInfoRes) == true) goto L8;
        return false;
    L8:
        GetInfoRes r6 = (GetInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L31;
        if (Internal.equals(this.record_id, r6.record_id) == false) goto L31;
        if (Internal.equals(this.conf_id, r6.conf_id) == false) goto L31;
        if (Internal.equals(this.diamond, r6.diamond) == false) goto L31;
        if (Internal.equals(this.status, r6.status) == false) goto L31;
        if (Internal.equals(Integer.valueOf(this._status_value), Integer.valueOf(r6._status_value)) == false) goto L31;
        if (Internal.equals(this.status_changed_time, r6.status_changed_time) == false) goto L31;
        if (this.members.equals(r6.members) == false) goto L31;
        if (Internal.equals(this.day_max_diamond, r6.day_max_diamond) == false) goto L31;
        if (Internal.equals(this.today_diamond, r6.today_diamond) == false) goto L31;
        return true;
    }

    public final int getStatusValue() {
        return this._status_value;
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
        Long r6 = this.record_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.conf_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.diamond;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Status r15 = this.status;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this._status_value) * 37;
        Long r18 = this.status_changed_time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.members.hashCode()) * 37;
        Integer r21 = this.day_max_diamond;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.today_diamond;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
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
        r0.record_id = this.record_id.longValue();
        r0.conf_id = this.conf_id.intValue();
        r0.diamond = this.diamond.intValue();
        r0.status = this.status;
        Builder.access$002(r0, this._status_value);
        r0.status_changed_time = this.status_changed_time.longValue();
        r0.members = Internal.copyOf(this.members);
        r0.day_max_diamond = this.day_max_diamond.intValue();
        r0.today_diamond = this.today_diamond.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
