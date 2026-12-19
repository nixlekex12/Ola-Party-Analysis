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
public final class GetDailyScoreTaskInfoRes extends AndroidMessage<GetDailyScoreTaskInfoRes, Builder> {
    public static final ProtoAdapter<GetDailyScoreTaskInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetDailyScoreTaskInfoRes> CREATOR = null;
    public static final Long DEFAULT_CHANNEL_ACTIVITY = null;
    public static final Long DEFAULT_MIC_ACTIVITY = null;
    public static final Long DEFAULT_MY_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long channel_activity;

    @WireField(adapter = "net.ihago.money.api.family.DailyScoreTaskConf#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<DailyScoreTaskConf> confs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long mic_activity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long my_score;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetDailyScoreTaskInfoRes, Builder> {
        public long channel_activity;
        public List<DailyScoreTaskConf> confs;
        public long mic_activity;
        public long my_score;
        public Result result;

        public Builder() {
            this.confs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetDailyScoreTaskInfoRes build() {
            return new GetDailyScoreTaskInfoRes(this.result, this.confs, Long.valueOf(this.my_score), Long.valueOf(this.mic_activity), Long.valueOf(this.channel_activity), super.buildUnknownFields());
        }

        public Builder channel_activity(Long r3) {
            this.channel_activity = r3.longValue();
            return this;
        }

        public Builder confs(List<DailyScoreTaskConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.confs = r1;
            return this;
        }

        public Builder mic_activity(Long r3) {
            this.mic_activity = r3.longValue();
            return this;
        }

        public Builder my_score(Long r3) {
            this.my_score = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetDailyScoreTaskInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetDailyScoreTaskInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MY_SCORE = 0L;
        DEFAULT_MIC_ACTIVITY = 0L;
        DEFAULT_CHANNEL_ACTIVITY = 0L;
    }

    public GetDailyScoreTaskInfoRes(Result r8, List<DailyScoreTaskConf> r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetDailyScoreTaskInfoRes(Result r2, List<DailyScoreTaskConf> r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.confs = Internal.immutableCopyOf("confs", r3);
        this.my_score = r4;
        this.mic_activity = r5;
        this.channel_activity = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetDailyScoreTaskInfoRes) == true) goto L8;
        return false;
    L8:
        GetDailyScoreTaskInfoRes r6 = (GetDailyScoreTaskInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.confs.equals(r6.confs) == false) goto L21;
        if (Internal.equals(this.my_score, r6.my_score) == false) goto L21;
        if (Internal.equals(this.mic_activity, r6.mic_activity) == false) goto L21;
        if (Internal.equals(this.channel_activity, r6.channel_activity) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.confs.hashCode()) * 37;
        Long r6 = this.my_score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.mic_activity;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.channel_activity;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.confs = Internal.copyOf(this.confs);
        r0.my_score = this.my_score.longValue();
        r0.mic_activity = this.mic_activity.longValue();
        r0.channel_activity = this.channel_activity.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
