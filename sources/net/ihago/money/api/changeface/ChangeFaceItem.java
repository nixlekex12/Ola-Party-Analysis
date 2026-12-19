package net.ihago.money.api.changeface;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChangeFaceItem extends AndroidMessage<ChangeFaceItem, Builder> {
    public static final ProtoAdapter<ChangeFaceItem> ADAPTER = null;
    public static final Parcelable.Creator<ChangeFaceItem> CREATOR = null;
    public static final Long DEFAULT_EXPIRE_TS = null;
    public static final Long DEFAULT_ID = null;
    public static final Long DEFAULT_RECV_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long expire_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long recv_ts;

    public static final class Builder extends Message.Builder<ChangeFaceItem, Builder> {
        public long expire_ts;
        public long id;
        public long recv_ts;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChangeFaceItem build() {
            return new ChangeFaceItem(Long.valueOf(this.id), Long.valueOf(this.expire_ts), Long.valueOf(this.recv_ts), super.buildUnknownFields());
        }

        public Builder expire_ts(Long r3) {
            this.expire_ts = r3.longValue();
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder recv_ts(Long r3) {
            this.recv_ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChangeFaceItem> r0 = ProtoAdapter.newMessageAdapter(ChangeFaceItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_EXPIRE_TS = 0L;
        DEFAULT_RECV_TS = 0L;
    }

    public ChangeFaceItem(Long r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ChangeFaceItem(Long r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.id = r2;
        this.expire_ts = r3;
        this.recv_ts = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChangeFaceItem) == true) goto L8;
        return false;
    L8:
        ChangeFaceItem r6 = (ChangeFaceItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L17;
        if (Internal.equals(this.expire_ts, r6.expire_ts) == false) goto L17;
        if (Internal.equals(this.recv_ts, r6.recv_ts) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.expire_ts;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.recv_ts;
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
        r0.id = this.id.longValue();
        r0.expire_ts = this.expire_ts.longValue();
        r0.recv_ts = this.recv_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
