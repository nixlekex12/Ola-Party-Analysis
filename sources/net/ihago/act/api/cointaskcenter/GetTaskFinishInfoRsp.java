package net.ihago.act.api.cointaskcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTaskFinishInfoRsp extends AndroidMessage<GetTaskFinishInfoRsp, Builder> {
    public static final ProtoAdapter<GetTaskFinishInfoRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetTaskFinishInfoRsp> CREATOR = null;
    public static final Integer DEFAULT_ALL_TIMES = null;
    public static final Integer DEFAULT_FINISH_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer all_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer finish_times;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetTaskFinishInfoRsp, Builder> {
        public int all_times;
        public int finish_times;
        public Result result;

        public Builder() {
        }

        public Builder all_times(Integer r1) {
            this.all_times = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTaskFinishInfoRsp build() {
            return new GetTaskFinishInfoRsp(this.result, Integer.valueOf(this.all_times), Integer.valueOf(this.finish_times), super.buildUnknownFields());
        }

        public Builder finish_times(Integer r1) {
            this.finish_times = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTaskFinishInfoRsp> r0 = ProtoAdapter.newMessageAdapter(GetTaskFinishInfoRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ALL_TIMES = 0;
        DEFAULT_FINISH_TIMES = 0;
    }

    public GetTaskFinishInfoRsp(Result r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetTaskFinishInfoRsp(Result r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.all_times = r3;
        this.finish_times = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTaskFinishInfoRsp) == true) goto L8;
        return false;
    L8:
        GetTaskFinishInfoRsp r6 = (GetTaskFinishInfoRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.all_times, r6.all_times) == false) goto L17;
        if (Internal.equals(this.finish_times, r6.finish_times) == false) goto L17;
        return true;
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
        Integer r6 = this.all_times;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.finish_times;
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
        r0.all_times = this.all_times.intValue();
        r0.finish_times = this.finish_times.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
