package net.ihago.act.api.cointaskcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetSpecialTaskInfoReq extends AndroidMessage<GetSpecialTaskInfoReq, Builder> {
    public static final ProtoAdapter<GetSpecialTaskInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetSpecialTaskInfoReq> CREATOR = null;
    public static final ETaskID DEFAULT_TASK_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _task_id_value;

    @WireField(adapter = "net.ihago.act.api.cointaskcenter.ETaskID#ADAPTER", tag = 1)
    public final ETaskID task_id;

    public static final class Builder extends Message.Builder<GetSpecialTaskInfoReq, Builder> {
        private int _task_id_value;
        public ETaskID task_id;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._task_id_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSpecialTaskInfoReq build() {
            return new GetSpecialTaskInfoReq(this.task_id, this._task_id_value, super.buildUnknownFields());
        }

        public Builder task_id(ETaskID r2) {
            this.task_id = r2;
            if (r2 == ETaskID.UNRECOGNIZED) goto L5;
            this._task_id_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<GetSpecialTaskInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetSpecialTaskInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TASK_ID = ETaskID.kTaskMax;
    }

    public GetSpecialTaskInfoReq(ETaskID r2, int r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetSpecialTaskInfoReq(ETaskID r2, int r3, ByteString r4) {
        super(ADAPTER, r4);
        DEFAULT_TASK_ID.getValue();
        this.task_id = r2;
        this._task_id_value = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSpecialTaskInfoReq) == true) goto L8;
        return false;
    L8:
        GetSpecialTaskInfoReq r6 = (GetSpecialTaskInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.task_id, r6.task_id) == false) goto L15;
        if (Internal.equals(Integer.valueOf(this._task_id_value), Integer.valueOf(r6._task_id_value)) == false) goto L15;
        return true;
    }

    public final int getTask_idValue() {
        return this._task_id_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        ETaskID r2 = this.task_id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this._task_id_value;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.task_id = this.task_id;
        Builder.access$002(r0, this._task_id_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
