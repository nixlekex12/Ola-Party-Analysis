package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.ChannelMember;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class JoinApplyRes extends AndroidMessage<JoinApplyRes, Builder> {
    public static final ProtoAdapter<JoinApplyRes> ADAPTER = null;
    public static final Parcelable.Creator<JoinApplyRes> CREATOR = null;
    public static final String DEFAULT_APPLY_ID = "";
    public static final Long DEFAULT_CURRENT_JOIN_ACTIVE_DAYS = null;
    public static final Long DEFAULT_CURRENT_JOIN_ACTIVE_TIME = null;
    public static final Long DEFAULT_CURRENT_JOIN_MIC_AVERAGE_TIME = null;
    public static final Long DEFAULT_CURRENT_JOIN_PAY_LEVEL = null;
    public static final Long DEFAULT_FAMILY_FROZE_SETTING = null;
    public static final Integer DEFAULT_LEAVE_FAMILY_FROZE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String apply_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 24)
    public final Long current_join_active_days;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long current_join_active_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final Long current_join_mic_average_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long current_join_pay_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 23)
    public final Long family_froze_setting;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Integer leave_family_froze;

    @WireField(adapter = "biz.ChannelMember#ADAPTER", tag = 11)
    public final ChannelMember member;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<JoinApplyRes, Builder> {
        public String apply_id;
        public long current_join_active_days;
        public long current_join_active_time;
        public long current_join_mic_average_time;
        public long current_join_pay_level;
        public long family_froze_setting;
        public int leave_family_froze;
        public ChannelMember member;
        public Result result;

        public Builder() {
        }

        public Builder apply_id(String r1) {
            this.apply_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public JoinApplyRes build() {
            return new JoinApplyRes(this.result, this.apply_id, this.member, Long.valueOf(this.current_join_pay_level), Long.valueOf(this.current_join_active_time), Integer.valueOf(this.leave_family_froze), Long.valueOf(this.family_froze_setting), Long.valueOf(this.current_join_active_days), Long.valueOf(this.current_join_mic_average_time), super.buildUnknownFields());
        }

        public Builder current_join_active_days(Long r3) {
            this.current_join_active_days = r3.longValue();
            return this;
        }

        public Builder current_join_active_time(Long r3) {
            this.current_join_active_time = r3.longValue();
            return this;
        }

        public Builder current_join_mic_average_time(Long r3) {
            this.current_join_mic_average_time = r3.longValue();
            return this;
        }

        public Builder current_join_pay_level(Long r3) {
            this.current_join_pay_level = r3.longValue();
            return this;
        }

        public Builder family_froze_setting(Long r3) {
            this.family_froze_setting = r3.longValue();
            return this;
        }

        public Builder leave_family_froze(Integer r1) {
            this.leave_family_froze = r1.intValue();
            return this;
        }

        public Builder member(ChannelMember r1) {
            this.member = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<JoinApplyRes> r0 = ProtoAdapter.newMessageAdapter(JoinApplyRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CURRENT_JOIN_PAY_LEVEL = 0L;
        DEFAULT_CURRENT_JOIN_ACTIVE_TIME = 0L;
        DEFAULT_LEAVE_FAMILY_FROZE = 0;
        DEFAULT_FAMILY_FROZE_SETTING = 0L;
        DEFAULT_CURRENT_JOIN_ACTIVE_DAYS = 0L;
        DEFAULT_CURRENT_JOIN_MIC_AVERAGE_TIME = 0L;
    }

    public JoinApplyRes(Result r12, String r13, ChannelMember r14, Long r15, Long r16, Integer r17, Long r18, Long r19, Long r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public JoinApplyRes(Result r2, String r3, ChannelMember r4, Long r5, Long r6, Integer r7, Long r8, Long r9, Long r10, ByteString r11) {
        super(ADAPTER, r11);
        this.result = r2;
        this.apply_id = r3;
        this.member = r4;
        this.current_join_pay_level = r5;
        this.current_join_active_time = r6;
        this.leave_family_froze = r7;
        this.family_froze_setting = r8;
        this.current_join_active_days = r9;
        this.current_join_mic_average_time = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof JoinApplyRes) == true) goto L8;
        return false;
    L8:
        JoinApplyRes r6 = (JoinApplyRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L29;
        if (Internal.equals(this.apply_id, r6.apply_id) == false) goto L29;
        if (Internal.equals(this.member, r6.member) == false) goto L29;
        if (Internal.equals(this.current_join_pay_level, r6.current_join_pay_level) == false) goto L29;
        if (Internal.equals(this.current_join_active_time, r6.current_join_active_time) == false) goto L29;
        if (Internal.equals(this.leave_family_froze, r6.leave_family_froze) == false) goto L29;
        if (Internal.equals(this.family_froze_setting, r6.family_froze_setting) == false) goto L29;
        if (Internal.equals(this.current_join_active_days, r6.current_join_active_days) == false) goto L29;
        if (Internal.equals(this.current_join_mic_average_time, r6.current_join_mic_average_time) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.apply_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ChannelMember r9 = this.member;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.current_join_pay_level;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.current_join_active_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.leave_family_froze;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.family_froze_setting;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.current_join_active_days;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.current_join_mic_average_time;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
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
    L41:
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
        r0.apply_id = this.apply_id;
        r0.member = this.member;
        r0.current_join_pay_level = this.current_join_pay_level.longValue();
        r0.current_join_active_time = this.current_join_active_time.longValue();
        r0.leave_family_froze = this.leave_family_froze.intValue();
        r0.family_froze_setting = this.family_froze_setting.longValue();
        r0.current_join_active_days = this.current_join_active_days.longValue();
        r0.current_join_mic_average_time = this.current_join_mic_average_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
