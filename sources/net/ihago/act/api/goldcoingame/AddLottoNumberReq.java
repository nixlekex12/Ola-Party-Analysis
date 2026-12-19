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
public final class AddLottoNumberReq extends AndroidMessage<AddLottoNumberReq, Builder> {
    public static final ProtoAdapter<AddLottoNumberReq> ADAPTER = null;
    public static final Parcelable.Creator<AddLottoNumberReq> CREATOR = null;
    public static final Long DEFAULT_ACTIVITY_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long activity_id;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> nums;

    public static final class Builder extends Message.Builder<AddLottoNumberReq, Builder> {
        public long activity_id;
        public BaseReq base;
        public List<Integer> nums;

        public Builder() {
            this.nums = Internal.newMutableList();
        }

        public Builder activity_id(Long r3) {
            this.activity_id = r3.longValue();
            return this;
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddLottoNumberReq build() {
            return new AddLottoNumberReq(this.base, Long.valueOf(this.activity_id), this.nums, super.buildUnknownFields());
        }

        public Builder nums(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.nums = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AddLottoNumberReq> r0 = ProtoAdapter.newMessageAdapter(AddLottoNumberReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACTIVITY_ID = 0L;
    }

    public AddLottoNumberReq(BaseReq r2, Long r3, List<Integer> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AddLottoNumberReq(BaseReq r2, Long r3, List<Integer> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.base = r2;
        this.activity_id = r3;
        this.nums = Internal.immutableCopyOf("nums", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddLottoNumberReq) == true) goto L8;
        return false;
    L8:
        AddLottoNumberReq r6 = (AddLottoNumberReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L17;
        if (Internal.equals(this.activity_id, r6.activity_id) == false) goto L17;
        if (this.nums.equals(r6.nums) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.activity_id;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.nums.hashCode();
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
        r0.activity_id = this.activity_id.longValue();
        r0.nums = Internal.copyOf(this.nums);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
