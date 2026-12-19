package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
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
public final class GetEndPageRes extends AndroidMessage<GetEndPageRes, Builder> {
    public static final ProtoAdapter<GetEndPageRes> ADAPTER = null;
    public static final Parcelable.Creator<GetEndPageRes> CREATOR = null;
    public static final Integer DEFAULT_AUDIO_ENTER_COUNT = null;
    public static final Integer DEFAULT_AUDIO_FAN_COUNT = null;
    public static final Integer DEFAULT_AUDIO_SHOW_TIME = null;
    public static final Integer DEFAULT_ENTER_COUNT = null;
    public static final Integer DEFAULT_ENTER_COUNT_DELTA = null;
    public static final Integer DEFAULT_EXPOSURE_DELTA = null;
    public static final Integer DEFAULT_FAN_COUNT = null;
    public static final Integer DEFAULT_FAN_COUNT_DELTA = null;
    public static final Boolean DEFAULT_RECOMMEND = null;
    public static final Integer DEFAULT_SHOW_TIME = null;
    public static final Long DEFAULT_START_TIME = null;
    public static final Integer DEFAULT_VIDEO_ENTER_COUNT = null;
    public static final Integer DEFAULT_VIDEO_FAN_COUNT = null;
    public static final Integer DEFAULT_VIDEO_SHOW_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 21)
    public final Integer audio_enter_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Integer audio_fan_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer audio_show_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer enter_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer enter_count_delta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer exposure_delta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer fan_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer fan_count_delta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean recommend;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer show_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 24)
    public final Integer video_enter_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final Integer video_fan_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 23)
    public final Integer video_show_time;

    public static final class Builder extends Message.Builder<GetEndPageRes, Builder> {
        public int audio_enter_count;
        public int audio_fan_count;
        public int audio_show_time;
        public int enter_count;
        public int enter_count_delta;
        public int exposure_delta;
        public int fan_count;
        public int fan_count_delta;
        public boolean recommend;
        public Result result;
        public int show_time;
        public long start_time;
        public int video_enter_count;
        public int video_fan_count;
        public int video_show_time;

        public Builder() {
        }

        public Builder audio_enter_count(Integer r1) {
            this.audio_enter_count = r1.intValue();
            return this;
        }

        public Builder audio_fan_count(Integer r1) {
            this.audio_fan_count = r1.intValue();
            return this;
        }

        public Builder audio_show_time(Integer r1) {
            this.audio_show_time = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEndPageRes build() {
            return new GetEndPageRes(this.result, Integer.valueOf(this.show_time), Integer.valueOf(this.enter_count), Integer.valueOf(this.enter_count_delta), Integer.valueOf(this.fan_count), Integer.valueOf(this.fan_count_delta), Boolean.valueOf(this.recommend), Integer.valueOf(this.exposure_delta), Integer.valueOf(this.audio_show_time), Integer.valueOf(this.audio_enter_count), Integer.valueOf(this.audio_fan_count), Integer.valueOf(this.video_show_time), Integer.valueOf(this.video_enter_count), Integer.valueOf(this.video_fan_count), Long.valueOf(this.start_time), super.buildUnknownFields());
        }

        public Builder enter_count(Integer r1) {
            this.enter_count = r1.intValue();
            return this;
        }

        public Builder enter_count_delta(Integer r1) {
            this.enter_count_delta = r1.intValue();
            return this;
        }

        public Builder exposure_delta(Integer r1) {
            this.exposure_delta = r1.intValue();
            return this;
        }

        public Builder fan_count(Integer r1) {
            this.fan_count = r1.intValue();
            return this;
        }

        public Builder fan_count_delta(Integer r1) {
            this.fan_count_delta = r1.intValue();
            return this;
        }

        public Builder recommend(Boolean r1) {
            this.recommend = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show_time(Integer r1) {
            this.show_time = r1.intValue();
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder video_enter_count(Integer r1) {
            this.video_enter_count = r1.intValue();
            return this;
        }

        public Builder video_fan_count(Integer r1) {
            this.video_fan_count = r1.intValue();
            return this;
        }

        public Builder video_show_time(Integer r1) {
            this.video_show_time = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetEndPageRes> r0 = ProtoAdapter.newMessageAdapter(GetEndPageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOW_TIME = 0;
        DEFAULT_ENTER_COUNT = 0;
        DEFAULT_ENTER_COUNT_DELTA = 0;
        DEFAULT_FAN_COUNT = 0;
        DEFAULT_FAN_COUNT_DELTA = 0;
        DEFAULT_RECOMMEND = Boolean.FALSE;
        DEFAULT_EXPOSURE_DELTA = 0;
        DEFAULT_AUDIO_SHOW_TIME = 0;
        DEFAULT_AUDIO_ENTER_COUNT = 0;
        DEFAULT_AUDIO_FAN_COUNT = 0;
        DEFAULT_VIDEO_SHOW_TIME = 0;
        DEFAULT_VIDEO_ENTER_COUNT = 0;
        DEFAULT_VIDEO_FAN_COUNT = 0;
        DEFAULT_START_TIME = 0L;
    }

    public GetEndPageRes(Result r18, Integer r19, Integer r20, Integer r21, Integer r22, Integer r23, Boolean r24, Integer r25, Integer r26, Integer r27, Integer r28, Integer r29, Integer r30, Integer r31, Long r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public GetEndPageRes(Result r4, Integer r5, Integer r6, Integer r7, Integer r8, Integer r9, Boolean r10, Integer r11, Integer r12, Integer r13, Integer r14, Integer r15, Integer r16, Integer r17, Long r18, ByteString r19) {
        super(ADAPTER, r19);
        this.result = r4;
        this.show_time = r5;
        this.enter_count = r6;
        this.enter_count_delta = r7;
        this.fan_count = r8;
        this.fan_count_delta = r9;
        this.recommend = r10;
        this.exposure_delta = r11;
        this.audio_show_time = r12;
        this.audio_enter_count = r13;
        this.audio_fan_count = r14;
        this.video_show_time = r15;
        this.video_enter_count = r16;
        this.video_fan_count = r17;
        this.start_time = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEndPageRes) == true) goto L8;
        return false;
    L8:
        GetEndPageRes r6 = (GetEndPageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L41;
        if (Internal.equals(this.show_time, r6.show_time) == false) goto L41;
        if (Internal.equals(this.enter_count, r6.enter_count) == false) goto L41;
        if (Internal.equals(this.enter_count_delta, r6.enter_count_delta) == false) goto L41;
        if (Internal.equals(this.fan_count, r6.fan_count) == false) goto L41;
        if (Internal.equals(this.fan_count_delta, r6.fan_count_delta) == false) goto L41;
        if (Internal.equals(this.recommend, r6.recommend) == false) goto L41;
        if (Internal.equals(this.exposure_delta, r6.exposure_delta) == false) goto L41;
        if (Internal.equals(this.audio_show_time, r6.audio_show_time) == false) goto L41;
        if (Internal.equals(this.audio_enter_count, r6.audio_enter_count) == false) goto L41;
        if (Internal.equals(this.audio_fan_count, r6.audio_fan_count) == false) goto L41;
        if (Internal.equals(this.video_show_time, r6.video_show_time) == false) goto L41;
        if (Internal.equals(this.video_enter_count, r6.video_enter_count) == false) goto L41;
        if (Internal.equals(this.video_fan_count, r6.video_fan_count) == false) goto L41;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L41;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.show_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.enter_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.enter_count_delta;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.fan_count;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.fan_count_delta;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.recommend;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.exposure_delta;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.audio_show_time;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.audio_enter_count;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.audio_fan_count;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.video_show_time;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.video_enter_count;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Integer r42 = this.video_fan_count;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.start_time;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = r44 + r3;
        this.hashCode = r46;
        return r46;
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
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
    L65:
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
        r0.show_time = this.show_time.intValue();
        r0.enter_count = this.enter_count.intValue();
        r0.enter_count_delta = this.enter_count_delta.intValue();
        r0.fan_count = this.fan_count.intValue();
        r0.fan_count_delta = this.fan_count_delta.intValue();
        r0.recommend = this.recommend.booleanValue();
        r0.exposure_delta = this.exposure_delta.intValue();
        r0.audio_show_time = this.audio_show_time.intValue();
        r0.audio_enter_count = this.audio_enter_count.intValue();
        r0.audio_fan_count = this.audio_fan_count.intValue();
        r0.video_show_time = this.video_show_time.intValue();
        r0.video_enter_count = this.video_enter_count.intValue();
        r0.video_fan_count = this.video_fan_count.intValue();
        r0.start_time = this.start_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
