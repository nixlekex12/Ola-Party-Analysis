package net.ihago.ymicro.api.pkgameactivity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GlobalTaskReward extends AndroidMessage<GlobalTaskReward, Builder> {
    public static final ProtoAdapter<GlobalTaskReward> ADAPTER = null;
    public static final Parcelable.Creator<GlobalTaskReward> CREATOR = null;
    public static final Integer DEFAULT_NEED_FINISHED_TASKS = null;
    public static final Integer DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer need_finished_tasks;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 1)
    public final Reward reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer status;

    public static final class Builder extends Message.Builder<GlobalTaskReward, Builder> {
        public int need_finished_tasks;
        public Reward reward;
        public int status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GlobalTaskReward build() {
            return new GlobalTaskReward(this.reward, Integer.valueOf(this.need_finished_tasks), Integer.valueOf(this.status), super.buildUnknownFields());
        }

        public Builder need_finished_tasks(Integer r1) {
            this.need_finished_tasks = r1.intValue();
            return this;
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GlobalTaskReward> r0 = ProtoAdapter.newMessageAdapter(GlobalTaskReward.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEED_FINISHED_TASKS = 0;
        DEFAULT_STATUS = 0;
    }

    public GlobalTaskReward(Reward r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GlobalTaskReward(Reward r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.reward = r2;
        this.need_finished_tasks = r3;
        this.status = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GlobalTaskReward) == true) goto L8;
        return false;
    L8:
        GlobalTaskReward r6 = (GlobalTaskReward) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.reward, r6.reward) == false) goto L17;
        if (Internal.equals(this.need_finished_tasks, r6.need_finished_tasks) == false) goto L17;
        if (Internal.equals(this.status, r6.status) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Reward r2 = this.reward;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.need_finished_tasks;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.status;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.reward = this.reward;
        r0.need_finished_tasks = this.need_finished_tasks.intValue();
        r0.status = this.status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
