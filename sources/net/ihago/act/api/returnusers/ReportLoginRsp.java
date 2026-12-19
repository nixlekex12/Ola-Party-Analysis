package net.ihago.act.api.returnusers;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ReportLoginRsp extends AndroidMessage<ReportLoginRsp, Builder> {
    public static final ProtoAdapter<ReportLoginRsp> ADAPTER = null;
    public static final Parcelable.Creator<ReportLoginRsp> CREATOR = null;
    public static final ActionType DEFAULT_ACTION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _action_value;

    @WireField(adapter = "net.ihago.act.api.returnusers.ActionType#ADAPTER", tag = 2)
    public final ActionType action;

    @WireField(adapter = "net.ihago.act.api.returnusers.ActionInfo#ADAPTER", tag = 3)
    public final ActionInfo info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<ReportLoginRsp, Builder> {
        private int _action_value;
        public ActionType action;
        public ActionInfo info;
        public Result result;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._action_value = r1;
            return r1;
        }

        public Builder action(ActionType r2) {
            this.action = r2;
            if (r2 == ActionType.UNRECOGNIZED) goto L5;
            this._action_value = r2.getValue();
        L5:
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportLoginRsp build() {
            return new ReportLoginRsp(this.result, this.action, this._action_value, this.info, super.buildUnknownFields());
        }

        public Builder info(ActionInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ReportLoginRsp> r0 = ProtoAdapter.newMessageAdapter(ReportLoginRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACTION = ActionType.kActionTypeNone;
    }

    public ReportLoginRsp(Result r7, ActionType r8, int r9, ActionInfo r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ReportLoginRsp(Result r2, ActionType r3, int r4, ActionInfo r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_ACTION.getValue();
        this.result = r2;
        this.action = r3;
        this._action_value = r4;
        this.info = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportLoginRsp) == true) goto L8;
        return false;
    L8:
        ReportLoginRsp r6 = (ReportLoginRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.action, r6.action) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._action_value), Integer.valueOf(r6._action_value)) == false) goto L19;
        if (Internal.equals(this.info, r6.info) == false) goto L19;
        return true;
    }

    public final int getActionValue() {
        return this._action_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ActionType r6 = this.action;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._action_value) * 37;
        ActionInfo r9 = this.info;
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
        r0.result = this.result;
        r0.action = this.action;
        Builder.access$002(r0, this._action_value);
        r0.info = this.info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
