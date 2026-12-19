package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FastUnseal extends AndroidMessage<FastUnseal, Builder> {
    public static final ProtoAdapter<FastUnseal> ADAPTER = null;
    public static final Parcelable.Creator<FastUnseal> CREATOR = null;
    public static final Long DEFAULT_CUR_SCORE = null;
    public static final Boolean DEFAULT_OPEN = null;
    public static final Long DEFAULT_UNSEAL_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long cur_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long unseal_score;

    public static final class Builder extends Message.Builder<FastUnseal, Builder> {
        public long cur_score;
        public boolean open;
        public long unseal_score;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FastUnseal build() {
            return new FastUnseal(Boolean.valueOf(this.open), Long.valueOf(this.cur_score), Long.valueOf(this.unseal_score), super.buildUnknownFields());
        }

        public Builder cur_score(Long r3) {
            this.cur_score = r3.longValue();
            return this;
        }

        public Builder open(Boolean r1) {
            this.open = r1.booleanValue();
            return this;
        }

        public Builder unseal_score(Long r3) {
            this.unseal_score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FastUnseal> r0 = ProtoAdapter.newMessageAdapter(FastUnseal.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPEN = Boolean.FALSE;
        DEFAULT_CUR_SCORE = 0L;
        DEFAULT_UNSEAL_SCORE = 0L;
    }

    public FastUnseal(Boolean r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public FastUnseal(Boolean r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.open = r2;
        this.cur_score = r3;
        this.unseal_score = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FastUnseal) == true) goto L8;
        return false;
    L8:
        FastUnseal r6 = (FastUnseal) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.open, r6.open) == false) goto L17;
        if (Internal.equals(this.cur_score, r6.cur_score) == false) goto L17;
        if (Internal.equals(this.unseal_score, r6.unseal_score) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.open;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.cur_score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.unseal_score;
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
        r0.open = this.open.booleanValue();
        r0.cur_score = this.cur_score.longValue();
        r0.unseal_score = this.unseal_score.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
