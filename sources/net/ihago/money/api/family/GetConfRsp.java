package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfRsp extends AndroidMessage<GetConfRsp, Builder> {
    public static final ProtoAdapter<GetConfRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetConfRsp> CREATOR = null;
    public static final Long DEFAULT_INTEGRAL_LIMIT = null;
    public static final Boolean DEFAULT_IS_OPEN = null;
    public static final Integer DEFAULT_LV = null;
    public static final Boolean DEFAULT_NEW_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, Long> daily_integral_stages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 6)
    public final Long integral_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> lucky_bag_count_options;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean new_version;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetConfRsp, Builder> {
        public Map<String, Long> daily_integral_stages;
        public long integral_limit;
        public boolean is_open;
        public List<Long> lucky_bag_count_options;
        public int lv;
        public boolean new_version;
        public Result result;

        public Builder() {
            this.daily_integral_stages = Internal.newMutableMap();
            this.lucky_bag_count_options = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfRsp build() {
            return new GetConfRsp(this.result, Integer.valueOf(this.lv), this.daily_integral_stages, this.lucky_bag_count_options, Boolean.valueOf(this.is_open), Long.valueOf(this.integral_limit), Boolean.valueOf(this.new_version), super.buildUnknownFields());
        }

        public Builder daily_integral_stages(Map<String, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.daily_integral_stages = r1;
            return this;
        }

        public Builder integral_limit(Long r3) {
            this.integral_limit = r3.longValue();
            return this;
        }

        public Builder is_open(Boolean r1) {
            this.is_open = r1.booleanValue();
            return this;
        }

        public Builder lucky_bag_count_options(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.lucky_bag_count_options = r1;
            return this;
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }

        public Builder new_version(Boolean r1) {
            this.new_version = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfRsp> r0 = ProtoAdapter.newMessageAdapter(GetConfRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LV = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_OPEN = r1;
        DEFAULT_INTEGRAL_LIMIT = 0L;
        DEFAULT_NEW_VERSION = r1;
    }

    public GetConfRsp(Result r10, Integer r11, Map<String, Long> r12, List<Long> r13, Boolean r14, Long r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetConfRsp(Result r2, Integer r3, Map<String, Long> r4, List<Long> r5, Boolean r6, Long r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.lv = r3;
        this.daily_integral_stages = Internal.immutableCopyOf("daily_integral_stages", r4);
        this.lucky_bag_count_options = Internal.immutableCopyOf("lucky_bag_count_options", r5);
        this.is_open = r6;
        this.integral_limit = r7;
        this.new_version = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfRsp) == true) goto L8;
        return false;
    L8:
        GetConfRsp r6 = (GetConfRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.lv, r6.lv) == false) goto L25;
        if (this.daily_integral_stages.equals(r6.daily_integral_stages) == false) goto L25;
        if (this.lucky_bag_count_options.equals(r6.lucky_bag_count_options) == false) goto L25;
        if (Internal.equals(this.is_open, r6.is_open) == false) goto L25;
        if (Internal.equals(this.integral_limit, r6.integral_limit) == false) goto L25;
        if (Internal.equals(this.new_version, r6.new_version) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.lv;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.daily_integral_stages.hashCode()) * 37) + this.lucky_bag_count_options.hashCode()) * 37;
        Boolean r9 = this.is_open;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.integral_limit;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.new_version;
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
        r0.result = this.result;
        r0.lv = this.lv.intValue();
        r0.daily_integral_stages = Internal.copyOf(this.daily_integral_stages);
        r0.lucky_bag_count_options = Internal.copyOf(this.lucky_bag_count_options);
        r0.is_open = this.is_open.booleanValue();
        r0.integral_limit = this.integral_limit.longValue();
        r0.new_version = this.new_version.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
