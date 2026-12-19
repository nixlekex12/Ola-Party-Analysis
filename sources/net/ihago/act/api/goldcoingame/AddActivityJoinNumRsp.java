package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AddActivityJoinNumRsp extends AndroidMessage<AddActivityJoinNumRsp, Builder> {
    public static final ProtoAdapter<AddActivityJoinNumRsp> ADAPTER = null;
    public static final Parcelable.Creator<AddActivityJoinNumRsp> CREATOR = null;
    public static final Long DEFAULT_JOIN_NUM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long join_num;

    public static final class Builder extends Message.Builder<AddActivityJoinNumRsp, Builder> {
        public BaseRsp base;
        public long join_num;

        public Builder() {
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
        public AddActivityJoinNumRsp build() {
            return new AddActivityJoinNumRsp(this.base, Long.valueOf(this.join_num), super.buildUnknownFields());
        }

        public Builder join_num(Long r3) {
            this.join_num = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AddActivityJoinNumRsp> r0 = ProtoAdapter.newMessageAdapter(AddActivityJoinNumRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_JOIN_NUM = 0L;
    }

    public AddActivityJoinNumRsp(BaseRsp r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public AddActivityJoinNumRsp(BaseRsp r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.base = r2;
        this.join_num = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddActivityJoinNumRsp) == true) goto L8;
        return false;
    L8:
        AddActivityJoinNumRsp r6 = (AddActivityJoinNumRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L15;
        if (Internal.equals(this.join_num, r6.join_num) == false) goto L15;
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
        Long r6 = this.join_num;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.join_num = this.join_num.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
