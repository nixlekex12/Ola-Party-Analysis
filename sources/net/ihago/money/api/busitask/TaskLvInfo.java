package net.ihago.money.api.busitask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TaskLvInfo extends AndroidMessage<TaskLvInfo, Builder> {
    public static final ProtoAdapter<TaskLvInfo> ADAPTER = null;
    public static final Parcelable.Creator<TaskLvInfo> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.busitask.TaskLvMeta#ADAPTER", tag = 1)
    public final TaskLvMeta lv_meta;

    @WireField(adapter = "net.ihago.money.api.busitask.RewardDetail#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<RewardDetail> reward;

    @WireField(adapter = "net.ihago.money.api.busitask.RocketMeta#ADAPTER", tag = 2)
    public final RocketMeta rocket_meta;

    public static final class Builder extends Message.Builder<TaskLvInfo, Builder> {
        public TaskLvMeta lv_meta;
        public List<RewardDetail> reward;
        public RocketMeta rocket_meta;

        public Builder() {
            this.reward = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TaskLvInfo build() {
            return new TaskLvInfo(this.lv_meta, this.rocket_meta, this.reward, super.buildUnknownFields());
        }

        public Builder lv_meta(TaskLvMeta r1) {
            this.lv_meta = r1;
            return this;
        }

        public Builder reward(List<RewardDetail> r1) {
            Internal.checkElementsNotNull(r1);
            this.reward = r1;
            return this;
        }

        public Builder rocket_meta(RocketMeta r1) {
            this.rocket_meta = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TaskLvInfo> r0 = ProtoAdapter.newMessageAdapter(TaskLvInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public TaskLvInfo(TaskLvMeta r2, RocketMeta r3, List<RewardDetail> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public TaskLvInfo(TaskLvMeta r2, RocketMeta r3, List<RewardDetail> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.lv_meta = r2;
        this.rocket_meta = r3;
        this.reward = Internal.immutableCopyOf("reward", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TaskLvInfo) == true) goto L8;
        return false;
    L8:
        TaskLvInfo r6 = (TaskLvInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.lv_meta, r6.lv_meta) == false) goto L17;
        if (Internal.equals(this.rocket_meta, r6.rocket_meta) == false) goto L17;
        if (this.reward.equals(r6.reward) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        TaskLvMeta r2 = this.lv_meta;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        RocketMeta r6 = this.rocket_meta;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.reward.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.lv_meta = this.lv_meta;
        r0.rocket_meta = this.rocket_meta;
        r0.reward = Internal.copyOf(this.reward);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
