package net.ihago.ymicro.api.pkgameactivity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FinishTaskReq extends AndroidMessage<FinishTaskReq, Builder> {
    public static final ProtoAdapter<FinishTaskReq> ADAPTER = null;
    public static final Parcelable.Creator<FinishTaskReq> CREATOR = null;
    public static final Boolean DEFAULT_DOUBLE_REWARD = null;
    public static final Long DEFAULT_FINISH_UID = null;
    public static final Integer DEFAULT_TASK_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean double_reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long finish_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer task_type;

    public static final class Builder extends Message.Builder<FinishTaskReq, Builder> {
        public boolean double_reward;
        public long finish_uid;
        public int task_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FinishTaskReq build() {
            return new FinishTaskReq(Integer.valueOf(this.task_type), Boolean.valueOf(this.double_reward), Long.valueOf(this.finish_uid), super.buildUnknownFields());
        }

        public Builder double_reward(Boolean r1) {
            this.double_reward = r1.booleanValue();
            return this;
        }

        public Builder finish_uid(Long r3) {
            this.finish_uid = r3.longValue();
            return this;
        }

        public Builder task_type(Integer r1) {
            this.task_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FinishTaskReq> r0 = ProtoAdapter.newMessageAdapter(FinishTaskReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TASK_TYPE = 0;
        DEFAULT_DOUBLE_REWARD = Boolean.FALSE;
        DEFAULT_FINISH_UID = 0L;
    }

    public FinishTaskReq(Integer r2, Boolean r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public FinishTaskReq(Integer r2, Boolean r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.task_type = r2;
        this.double_reward = r3;
        this.finish_uid = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FinishTaskReq) == true) goto L8;
        return false;
    L8:
        FinishTaskReq r6 = (FinishTaskReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.task_type, r6.task_type) == false) goto L17;
        if (Internal.equals(this.double_reward, r6.double_reward) == false) goto L17;
        if (Internal.equals(this.finish_uid, r6.finish_uid) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.task_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.double_reward;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.finish_uid;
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
        r0.task_type = this.task_type.intValue();
        r0.double_reward = this.double_reward.booleanValue();
        r0.finish_uid = this.finish_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
