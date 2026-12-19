package net.ihago.money.api.redpacket;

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
public final class GetSendConfigRes extends AndroidMessage<GetSendConfigRes, Builder> {
    public static final ProtoAdapter<GetSendConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetSendConfigRes> CREATOR = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.redpacket.SendGear#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<SendGear> gears;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    public static final class Builder extends Message.Builder<GetSendConfigRes, Builder> {
        public List<SendGear> gears;
        public Result result;
        public long sequence;

        public Builder() {
            this.gears = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSendConfigRes build() {
            return new GetSendConfigRes(this.result, Long.valueOf(this.sequence), this.gears, super.buildUnknownFields());
        }

        public Builder gears(List<SendGear> r1) {
            Internal.checkElementsNotNull(r1);
            this.gears = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetSendConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetSendConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
    }

    public GetSendConfigRes(Result r2, Long r3, List<SendGear> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetSendConfigRes(Result r2, Long r3, List<SendGear> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.sequence = r3;
        this.gears = Internal.immutableCopyOf("gears", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSendConfigRes) == true) goto L8;
        return false;
    L8:
        GetSendConfigRes r6 = (GetSendConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L17;
        if (this.gears.equals(r6.gears) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.gears.hashCode();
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
        r0.result = this.result;
        r0.sequence = this.sequence.longValue();
        r0.gears = Internal.copyOf(this.gears);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
