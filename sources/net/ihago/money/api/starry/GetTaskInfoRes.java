package net.ihago.money.api.starry;

import android.os.Parcelable;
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
public final class GetTaskInfoRes extends AndroidMessage<GetTaskInfoRes, Builder> {
    public static final ProtoAdapter<GetTaskInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTaskInfoRes> CREATOR = null;
    public static final Long DEFAULT_ADD_JIN_DOU = null;
    public static final Long DEFAULT_ADD_JIN_DOU_TODAY = null;
    public static final Long DEFAULT_LIVE_BEGIN_TS = null;
    public static final String DEFAULT_ZONE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long add_jin_dou;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long add_jin_dou_today;

    @WireField(adapter = "net.ihago.money.api.starry.TaskStatus#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<TaskStatus> infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long live_begin_ts;

    @WireField(adapter = "net.ihago.money.api.starry.NobleConfInfo#ADAPTER", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final NobleConfInfo noble_conf;

    @WireField(adapter = "net.ihago.money.api.starry.NobleTaskData#ADAPTER", tag = 21)
    public final NobleTaskData noble_data;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String zone;

    public static final class Builder extends Message.Builder<GetTaskInfoRes, Builder> {
        public long add_jin_dou;
        public long add_jin_dou_today;
        public List<TaskStatus> infos;
        public long live_begin_ts;
        public NobleConfInfo noble_conf;
        public NobleTaskData noble_data;
        public Result result;
        public String zone;

        public Builder() {
            this.infos = Internal.newMutableList();
        }

        public Builder add_jin_dou(Long r3) {
            this.add_jin_dou = r3.longValue();
            return this;
        }

        public Builder add_jin_dou_today(Long r3) {
            this.add_jin_dou_today = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTaskInfoRes build() {
            return new GetTaskInfoRes(this.result, this.infos, Long.valueOf(this.add_jin_dou), Long.valueOf(this.add_jin_dou_today), this.zone, Long.valueOf(this.live_begin_ts), this.noble_data, this.noble_conf, super.buildUnknownFields());
        }

        public Builder infos(List<TaskStatus> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }

        public Builder live_begin_ts(Long r3) {
            this.live_begin_ts = r3.longValue();
            return this;
        }

        public Builder noble_conf(NobleConfInfo r1) {
            this.noble_conf = r1;
            return this;
        }

        public Builder noble_data(NobleTaskData r1) {
            this.noble_data = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder zone(String r1) {
            this.zone = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTaskInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetTaskInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ADD_JIN_DOU = 0L;
        DEFAULT_ADD_JIN_DOU_TODAY = 0L;
        DEFAULT_LIVE_BEGIN_TS = 0L;
    }

    public GetTaskInfoRes(Result r11, List<TaskStatus> r12, Long r13, Long r14, String r15, Long r16, NobleTaskData r17, NobleConfInfo r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetTaskInfoRes(Result r2, List<TaskStatus> r3, Long r4, Long r5, String r6, Long r7, NobleTaskData r8, NobleConfInfo r9, ByteString r10) {
        super(ADAPTER, r10);
        this.result = r2;
        this.infos = Internal.immutableCopyOf("infos", r3);
        this.add_jin_dou = r4;
        this.add_jin_dou_today = r5;
        this.zone = r6;
        this.live_begin_ts = r7;
        this.noble_data = r8;
        this.noble_conf = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTaskInfoRes) == true) goto L8;
        return false;
    L8:
        GetTaskInfoRes r6 = (GetTaskInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (this.infos.equals(r6.infos) == false) goto L27;
        if (Internal.equals(this.add_jin_dou, r6.add_jin_dou) == false) goto L27;
        if (Internal.equals(this.add_jin_dou_today, r6.add_jin_dou_today) == false) goto L27;
        if (Internal.equals(this.zone, r6.zone) == false) goto L27;
        if (Internal.equals(this.live_begin_ts, r6.live_begin_ts) == false) goto L27;
        if (Internal.equals(this.noble_data, r6.noble_data) == false) goto L27;
        if (Internal.equals(this.noble_conf, r6.noble_conf) == false) goto L27;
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
        int r5 = (((r1 + r4) * 37) + this.infos.hashCode()) * 37;
        Long r6 = this.add_jin_dou;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.add_jin_dou_today;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.zone;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.live_begin_ts;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        NobleTaskData r18 = this.noble_data;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        NobleConfInfo r21 = this.noble_conf;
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
        r0.infos = Internal.copyOf(this.infos);
        r0.add_jin_dou = this.add_jin_dou.longValue();
        r0.add_jin_dou_today = this.add_jin_dou_today.longValue();
        r0.zone = this.zone;
        r0.live_begin_ts = this.live_begin_ts.longValue();
        r0.noble_data = this.noble_data;
        r0.noble_conf = this.noble_conf;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
