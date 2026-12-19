package net.ihago.money.api.throwthunder;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMicThunderRes extends AndroidMessage<GetMicThunderRes, Builder> {
    public static final ProtoAdapter<GetMicThunderRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMicThunderRes> CREATOR = null;
    public static final Long DEFAULT_READY_INTERVAL = null;
    public static final Integer DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.throwthunder.MicThunderMsg#ADAPTER", tag = 11)
    public final MicThunderMsg mic_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long ready_interval;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer status;

    public static final class Builder extends Message.Builder<GetMicThunderRes, Builder> {
        public MicThunderMsg mic_msg;
        public long ready_interval;
        public Result result;
        public int status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMicThunderRes build() {
            return new GetMicThunderRes(this.result, Integer.valueOf(this.status), this.mic_msg, Long.valueOf(this.ready_interval), super.buildUnknownFields());
        }

        public Builder mic_msg(MicThunderMsg r1) {
            this.mic_msg = r1;
            return this;
        }

        public Builder ready_interval(Long r3) {
            this.ready_interval = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetMicThunderRes> r0 = ProtoAdapter.newMessageAdapter(GetMicThunderRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = 0;
        DEFAULT_READY_INTERVAL = 0L;
    }

    public GetMicThunderRes(Result r7, Integer r8, MicThunderMsg r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetMicThunderRes(Result r2, Integer r3, MicThunderMsg r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.status = r3;
        this.mic_msg = r4;
        this.ready_interval = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMicThunderRes) == true) goto L8;
        return false;
    L8:
        GetMicThunderRes r6 = (GetMicThunderRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.status, r6.status) == false) goto L19;
        if (Internal.equals(this.mic_msg, r6.mic_msg) == false) goto L19;
        if (Internal.equals(this.ready_interval, r6.ready_interval) == false) goto L19;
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
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.status;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        MicThunderMsg r9 = this.mic_msg;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.ready_interval;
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
        r0.status = this.status.intValue();
        r0.mic_msg = this.mic_msg;
        r0.ready_interval = this.ready_interval.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
