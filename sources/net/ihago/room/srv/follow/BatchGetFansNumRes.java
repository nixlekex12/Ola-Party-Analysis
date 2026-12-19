package net.ihago.room.srv.follow;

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
public final class BatchGetFansNumRes extends AndroidMessage<BatchGetFansNumRes, Builder> {
    public static final ProtoAdapter<BatchGetFansNumRes> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetFansNumRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> fans_nums;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<BatchGetFansNumRes, Builder> {
        public List<Long> fans_nums;
        public Result result;

        public Builder() {
            this.fans_nums = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetFansNumRes build() {
            return new BatchGetFansNumRes(this.result, this.fans_nums, super.buildUnknownFields());
        }

        public Builder fans_nums(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.fans_nums = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetFansNumRes> r0 = ProtoAdapter.newMessageAdapter(BatchGetFansNumRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetFansNumRes(Result r2, List<Long> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BatchGetFansNumRes(Result r2, List<Long> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.fans_nums = Internal.immutableCopyOf("fans_nums", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetFansNumRes) == true) goto L8;
        return false;
    L8:
        BatchGetFansNumRes r6 = (BatchGetFansNumRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.fans_nums.equals(r6.fans_nums) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.fans_nums.hashCode();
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
        r0.result = this.result;
        r0.fans_nums = Internal.copyOf(this.fans_nums);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
