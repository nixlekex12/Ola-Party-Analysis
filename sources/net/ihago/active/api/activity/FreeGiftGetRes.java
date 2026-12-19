package net.ihago.active.api.activity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class FreeGiftGetRes extends AndroidMessage<FreeGiftGetRes, Builder> {
    public static final ProtoAdapter<FreeGiftGetRes> ADAPTER = null;
    public static final Parcelable.Creator<FreeGiftGetRes> CREATOR = null;
    public static final Long DEFAULT_ADD_COUNT = null;
    public static final Long DEFAULT_PROP_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long add_count;

    @WireField(adapter = "net.ihago.active.api.activity.Error#ADAPTER", tag = 1)
    public final Error err;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long prop_id;

    public static final class Builder extends Message.Builder<FreeGiftGetRes, Builder> {
        public long add_count;
        public Error err;
        public long prop_id;

        public Builder() {
        }

        public Builder add_count(Long r3) {
            this.add_count = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FreeGiftGetRes build() {
            return new FreeGiftGetRes(this.err, Long.valueOf(this.prop_id), Long.valueOf(this.add_count), super.buildUnknownFields());
        }

        public Builder err(Error r1) {
            this.err = r1;
            return this;
        }

        public Builder prop_id(Long r3) {
            this.prop_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FreeGiftGetRes> r0 = ProtoAdapter.newMessageAdapter(FreeGiftGetRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PROP_ID = 0L;
        DEFAULT_ADD_COUNT = 0L;
    }

    public FreeGiftGetRes(Error r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public FreeGiftGetRes(Error r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.err = r2;
        this.prop_id = r3;
        this.add_count = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FreeGiftGetRes) == true) goto L8;
        return false;
    L8:
        FreeGiftGetRes r6 = (FreeGiftGetRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.err, r6.err) == false) goto L17;
        if (Internal.equals(this.prop_id, r6.prop_id) == false) goto L17;
        if (Internal.equals(this.add_count, r6.add_count) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Error r2 = this.err;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.prop_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.add_count;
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
        r0.err = this.err;
        r0.prop_id = this.prop_id.longValue();
        r0.add_count = this.add_count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
