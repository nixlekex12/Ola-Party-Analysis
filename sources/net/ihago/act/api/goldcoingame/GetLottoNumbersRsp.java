package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetLottoNumbersRsp extends AndroidMessage<GetLottoNumbersRsp, Builder> {
    public static final ProtoAdapter<GetLottoNumbersRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetLottoNumbersRsp> CREATOR = null;
    public static final Integer DEFAULT_REMAIN_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.LottoResult#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<LottoResult> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer remain_times;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.LottoResult#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<LottoResult> result;

    public static final class Builder extends Message.Builder<GetLottoNumbersRsp, Builder> {
        public BaseRsp base;
        public List<LottoResult> items;
        public int remain_times;
        public List<LottoResult> result;

        public Builder() {
            this.result = Internal.newMutableList();
            this.items = Internal.newMutableList();
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLottoNumbersRsp build() {
            return new GetLottoNumbersRsp(this.base, Integer.valueOf(this.remain_times), this.result, this.items, super.buildUnknownFields());
        }

        public Builder items(List<LottoResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder remain_times(Integer r1) {
            this.remain_times = r1.intValue();
            return this;
        }

        public Builder result(List<LottoResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetLottoNumbersRsp> r0 = ProtoAdapter.newMessageAdapter(GetLottoNumbersRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REMAIN_TIMES = 0;
    }

    public GetLottoNumbersRsp(BaseRsp r7, Integer r8, List<LottoResult> r9, List<LottoResult> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetLottoNumbersRsp(BaseRsp r2, Integer r3, List<LottoResult> r4, List<LottoResult> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.base = r2;
        this.remain_times = r3;
        this.result = Internal.immutableCopyOf("result", r4);
        this.items = Internal.immutableCopyOf("items", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLottoNumbersRsp) == true) goto L8;
        return false;
    L8:
        GetLottoNumbersRsp r6 = (GetLottoNumbersRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L19;
        if (Internal.equals(this.remain_times, r6.remain_times) == false) goto L19;
        if (this.result.equals(r6.result) == false) goto L19;
        if (this.items.equals(r6.items) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.remain_times;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.result.hashCode()) * 37) + this.items.hashCode();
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
        r0.base = this.base;
        r0.remain_times = this.remain_times.intValue();
        r0.result = Internal.copyOf(this.result);
        r0.items = Internal.copyOf(this.items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
