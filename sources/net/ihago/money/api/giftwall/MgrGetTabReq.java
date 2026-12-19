package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MgrGetTabReq extends AndroidMessage<MgrGetTabReq, Builder> {
    public static final ProtoAdapter<MgrGetTabReq> ADAPTER = null;
    public static final Parcelable.Creator<MgrGetTabReq> CREATOR = null;
    public static final Long DEFAULT_TAB = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tab;

    public static final class Builder extends Message.Builder<MgrGetTabReq, Builder> {
        public long tab;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MgrGetTabReq build() {
            return new MgrGetTabReq(Long.valueOf(this.tab), super.buildUnknownFields());
        }

        public Builder tab(Long r3) {
            this.tab = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MgrGetTabReq> r0 = ProtoAdapter.newMessageAdapter(MgrGetTabReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB = 0L;
    }

    public MgrGetTabReq(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public MgrGetTabReq(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.tab = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MgrGetTabReq) == true) goto L8;
        return false;
    L8:
        MgrGetTabReq r6 = (MgrGetTabReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.tab, r6.tab) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.tab;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.tab = this.tab.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
