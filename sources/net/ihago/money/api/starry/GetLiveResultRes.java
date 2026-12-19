package net.ihago.money.api.starry;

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
public final class GetLiveResultRes extends AndroidMessage<GetLiveResultRes, Builder> {
    public static final ProtoAdapter<GetLiveResultRes> ADAPTER = null;
    public static final Parcelable.Creator<GetLiveResultRes> CREATOR = null;
    public static final Long DEFAULT_ADD_JIN_DOU = null;
    public static final Long DEFAULT_ADD_JIN_DOU_TODAY = null;
    public static final Long DEFAULT_ADD_STARRY_TODAY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long add_jin_dou;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long add_jin_dou_today;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long add_starry_today;

    @WireField(adapter = "net.ihago.money.api.starry.StarryInfo#ADAPTER", tag = 11)
    public final StarryInfo info;

    @WireField(adapter = "net.ihago.money.api.starry.LevelUpRecord#ADAPTER", tag = 16)
    public final LevelUpRecord level_up_record;

    @WireField(adapter = "net.ihago.money.api.starry.NobleTaskData#ADAPTER", tag = 20)
    public final NobleTaskData noble_data;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.starry.TaskResult#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<TaskResult> task_results;

    public static final class Builder extends Message.Builder<GetLiveResultRes, Builder> {
        public long add_jin_dou;
        public long add_jin_dou_today;
        public long add_starry_today;
        public StarryInfo info;
        public LevelUpRecord level_up_record;
        public NobleTaskData noble_data;
        public Result result;
        public List<TaskResult> task_results;

        public Builder() {
            this.task_results = Internal.newMutableList();
        }

        public Builder add_jin_dou(Long r3) {
            this.add_jin_dou = r3.longValue();
            return this;
        }

        public Builder add_jin_dou_today(Long r3) {
            this.add_jin_dou_today = r3.longValue();
            return this;
        }

        public Builder add_starry_today(Long r3) {
            this.add_starry_today = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLiveResultRes build() {
            return new GetLiveResultRes(this.result, this.info, Long.valueOf(this.add_starry_today), this.task_results, Long.valueOf(this.add_jin_dou), Long.valueOf(this.add_jin_dou_today), this.level_up_record, this.noble_data, super.buildUnknownFields());
        }

        public Builder info(StarryInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder level_up_record(LevelUpRecord r1) {
            this.level_up_record = r1;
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

        public Builder task_results(List<TaskResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.task_results = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetLiveResultRes> r0 = ProtoAdapter.newMessageAdapter(GetLiveResultRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ADD_STARRY_TODAY = 0L;
        DEFAULT_ADD_JIN_DOU = 0L;
        DEFAULT_ADD_JIN_DOU_TODAY = 0L;
    }

    public GetLiveResultRes(Result r11, StarryInfo r12, Long r13, List<TaskResult> r14, Long r15, Long r16, LevelUpRecord r17, NobleTaskData r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetLiveResultRes(Result r2, StarryInfo r3, Long r4, List<TaskResult> r5, Long r6, Long r7, LevelUpRecord r8, NobleTaskData r9, ByteString r10) {
        super(ADAPTER, r10);
        this.result = r2;
        this.info = r3;
        this.add_starry_today = r4;
        this.task_results = Internal.immutableCopyOf("task_results", r5);
        this.add_jin_dou = r6;
        this.add_jin_dou_today = r7;
        this.level_up_record = r8;
        this.noble_data = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLiveResultRes) == true) goto L8;
        return false;
    L8:
        GetLiveResultRes r6 = (GetLiveResultRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (Internal.equals(this.info, r6.info) == false) goto L27;
        if (Internal.equals(this.add_starry_today, r6.add_starry_today) == false) goto L27;
        if (this.task_results.equals(r6.task_results) == false) goto L27;
        if (Internal.equals(this.add_jin_dou, r6.add_jin_dou) == false) goto L27;
        if (Internal.equals(this.add_jin_dou_today, r6.add_jin_dou_today) == false) goto L27;
        if (Internal.equals(this.level_up_record, r6.level_up_record) == false) goto L27;
        if (Internal.equals(this.noble_data, r6.noble_data) == false) goto L27;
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
        StarryInfo r6 = this.info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.add_starry_today;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.task_results.hashCode()) * 37;
        Long r12 = this.add_jin_dou;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.add_jin_dou_today;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        LevelUpRecord r18 = this.level_up_record;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        NobleTaskData r21 = this.noble_data;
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
        r0.info = this.info;
        r0.add_starry_today = this.add_starry_today.longValue();
        r0.task_results = Internal.copyOf(this.task_results);
        r0.add_jin_dou = this.add_jin_dou.longValue();
        r0.add_jin_dou_today = this.add_jin_dou_today.longValue();
        r0.level_up_record = this.level_up_record;
        r0.noble_data = this.noble_data;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
