package net.ihago.channel.srv.mgr;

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
public final class GetJoinMicConfigRes extends AndroidMessage<GetJoinMicConfigRes, Builder> {
    public static final ProtoAdapter<GetJoinMicConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetJoinMicConfigRes> CREATOR = null;
    public static final Boolean DEFAULT_OPEN = null;
    public static final Long DEFAULT_PRICE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 12)
    public final List<Long> predefine_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long price;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<GetJoinMicConfigRes, Builder> {
        public boolean open;
        public List<Long> predefine_price;
        public long price;
        public Result result;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
            this.predefine_price = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetJoinMicConfigRes build() {
            return new GetJoinMicConfigRes(this.result, Boolean.valueOf(this.open), this.uids, this.predefine_price, Long.valueOf(this.price), super.buildUnknownFields());
        }

        public Builder open(Boolean r1) {
            this.open = r1.booleanValue();
            return this;
        }

        public Builder predefine_price(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.predefine_price = r1;
            return this;
        }

        public Builder price(Long r3) {
            this.price = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetJoinMicConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetJoinMicConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPEN = Boolean.FALSE;
        DEFAULT_PRICE = 0L;
    }

    public GetJoinMicConfigRes(Result r8, Boolean r9, List<Long> r10, List<Long> r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetJoinMicConfigRes(Result r2, Boolean r3, List<Long> r4, List<Long> r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.open = r3;
        this.uids = Internal.immutableCopyOf("uids", r4);
        this.predefine_price = Internal.immutableCopyOf("predefine_price", r5);
        this.price = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetJoinMicConfigRes) == true) goto L8;
        return false;
    L8:
        GetJoinMicConfigRes r6 = (GetJoinMicConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.open, r6.open) == false) goto L21;
        if (this.uids.equals(r6.uids) == false) goto L21;
        if (this.predefine_price.equals(r6.predefine_price) == false) goto L21;
        if (Internal.equals(this.price, r6.price) == false) goto L21;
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
        Boolean r6 = this.open;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.uids.hashCode()) * 37) + this.predefine_price.hashCode()) * 37;
        Long r9 = this.price;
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
        r0.open = this.open.booleanValue();
        r0.uids = Internal.copyOf(this.uids);
        r0.predefine_price = Internal.copyOf(this.predefine_price);
        r0.price = this.price.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
