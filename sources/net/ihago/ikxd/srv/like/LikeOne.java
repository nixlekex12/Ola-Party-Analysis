package net.ihago.ikxd.srv.like;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LikeOne extends AndroidMessage<LikeOne, Builder> {
    public static final ProtoAdapter<LikeOne> ADAPTER = null;
    public static final Parcelable.Creator<LikeOne> CREATOR = null;
    public static final Long DEFAULT_NUM = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long Num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long UID;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<LikeOne, Builder> {
        public long Num;
        public long UID;

        public Builder() {
        }

        public Builder Num(Long r3) {
            this.Num = r3.longValue();
            return this;
        }

        public Builder UID(Long r3) {
            this.UID = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LikeOne build() {
            return new LikeOne(Long.valueOf(this.UID), Long.valueOf(this.Num), super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<LikeOne> r0 = ProtoAdapter.newMessageAdapter(LikeOne.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_NUM = 0L;
    }

    public LikeOne(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public LikeOne(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.UID = r2;
        this.Num = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LikeOne) == true) goto L8;
        return false;
    L8:
        LikeOne r6 = (LikeOne) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.UID, r6.UID) == false) goto L15;
        if (Internal.equals(this.Num, r6.Num) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.UID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.Num;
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
        r0.UID = this.UID.longValue();
        r0.Num = this.Num.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
