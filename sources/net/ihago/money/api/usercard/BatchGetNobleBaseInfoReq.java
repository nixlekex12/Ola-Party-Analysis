package net.ihago.money.api.usercard;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchGetNobleBaseInfoReq extends AndroidMessage<BatchGetNobleBaseInfoReq, Builder> {
    public static final ProtoAdapter<BatchGetNobleBaseInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetNobleBaseInfoReq> CREATOR = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final Boolean DEFAULT_WITH_EXP_CARD = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean with_exp_card;

    public static final class Builder extends Message.Builder<BatchGetNobleBaseInfoReq, Builder> {
        public long sequence;
        public List<Long> uid;
        public boolean with_exp_card;

        public Builder() {
            this.uid = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetNobleBaseInfoReq build() {
            return new BatchGetNobleBaseInfoReq(Long.valueOf(this.sequence), this.uid, Boolean.valueOf(this.with_exp_card), super.buildUnknownFields());
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder uid(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uid = r1;
            return this;
        }

        public Builder with_exp_card(Boolean r1) {
            this.with_exp_card = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetNobleBaseInfoReq> r0 = ProtoAdapter.newMessageAdapter(BatchGetNobleBaseInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_WITH_EXP_CARD = Boolean.FALSE;
    }

    public BatchGetNobleBaseInfoReq(Long r2, List<Long> r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BatchGetNobleBaseInfoReq(Long r2, List<Long> r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.sequence = r2;
        this.uid = Internal.immutableCopyOf("uid", r3);
        this.with_exp_card = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetNobleBaseInfoReq) == true) goto L8;
        return false;
    L8:
        BatchGetNobleBaseInfoReq r6 = (BatchGetNobleBaseInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L17;
        if (this.uid.equals(r6.uid) == false) goto L17;
        if (Internal.equals(this.with_exp_card, r6.with_exp_card) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.uid.hashCode()) * 37;
        Boolean r6 = this.with_exp_card;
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
        r0.sequence = this.sequence.longValue();
        r0.uid = Internal.copyOf(this.uid);
        r0.with_exp_card = this.with_exp_card.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
