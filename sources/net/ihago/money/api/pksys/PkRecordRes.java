package net.ihago.money.api.pksys;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PkRecordRes extends AndroidMessage<PkRecordRes, Builder> {
    public static final ProtoAdapter<PkRecordRes> ADAPTER = null;
    public static final Parcelable.Creator<PkRecordRes> CREATOR = null;
    public static final Long DEFAULT_CUR_PK = null;
    public static final Float DEFAULT_CUR_RATE = null;
    public static final Long DEFAULT_HISTORY_PK = null;
    public static final Float DEFAULT_HISTORY_RATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long cur_pk;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 13)
    public final Float cur_rate;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long history_pk;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 11)
    public final Float history_rate;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 15)
    public final UserInfo my_info;

    @WireField(adapter = "net.ihago.money.api.pksys.Competitor#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<Competitor> records;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<PkRecordRes, Builder> {
        public long cur_pk;
        public float cur_rate;
        public long history_pk;
        public float history_rate;
        public UserInfo my_info;
        public List<Competitor> records;
        public Result result;

        public Builder() {
            this.records = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PkRecordRes build() {
            return new PkRecordRes(this.result, Long.valueOf(this.history_pk), Float.valueOf(this.history_rate), Long.valueOf(this.cur_pk), Float.valueOf(this.cur_rate), this.records, this.my_info, super.buildUnknownFields());
        }

        public Builder cur_pk(Long r3) {
            this.cur_pk = r3.longValue();
            return this;
        }

        public Builder cur_rate(Float r1) {
            this.cur_rate = r1.floatValue();
            return this;
        }

        public Builder history_pk(Long r3) {
            this.history_pk = r3.longValue();
            return this;
        }

        public Builder history_rate(Float r1) {
            this.history_rate = r1.floatValue();
            return this;
        }

        public Builder my_info(UserInfo r1) {
            this.my_info = r1;
            return this;
        }

        public Builder records(List<Competitor> r1) {
            Internal.checkElementsNotNull(r1);
            this.records = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PkRecordRes> r0 = ProtoAdapter.newMessageAdapter(PkRecordRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HISTORY_PK = 0L;
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_HISTORY_RATE = r1;
        DEFAULT_CUR_PK = 0L;
        DEFAULT_CUR_RATE = r1;
    }

    public PkRecordRes(Result r10, Long r11, Float r12, Long r13, Float r14, List<Competitor> r15, UserInfo r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public PkRecordRes(Result r2, Long r3, Float r4, Long r5, Float r6, List<Competitor> r7, UserInfo r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.history_pk = r3;
        this.history_rate = r4;
        this.cur_pk = r5;
        this.cur_rate = r6;
        this.records = Internal.immutableCopyOf("records", r7);
        this.my_info = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PkRecordRes) == true) goto L8;
        return false;
    L8:
        PkRecordRes r6 = (PkRecordRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.history_pk, r6.history_pk) == false) goto L25;
        if (Internal.equals(this.history_rate, r6.history_rate) == false) goto L25;
        if (Internal.equals(this.cur_pk, r6.cur_pk) == false) goto L25;
        if (Internal.equals(this.cur_rate, r6.cur_rate) == false) goto L25;
        if (this.records.equals(r6.records) == false) goto L25;
        if (Internal.equals(this.my_info, r6.my_info) == false) goto L25;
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
        Long r6 = this.history_pk;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Float r9 = this.history_rate;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.cur_pk;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Float r15 = this.cur_rate;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.records.hashCode()) * 37;
        UserInfo r18 = this.my_info;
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
        r0.history_pk = this.history_pk.longValue();
        r0.history_rate = this.history_rate.floatValue();
        r0.cur_pk = this.cur_pk.longValue();
        r0.cur_rate = this.cur_rate.floatValue();
        r0.records = Internal.copyOf(this.records);
        r0.my_info = this.my_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
