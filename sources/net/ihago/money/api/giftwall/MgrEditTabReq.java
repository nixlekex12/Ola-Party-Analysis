package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MgrEditTabReq extends AndroidMessage<MgrEditTabReq, Builder> {
    public static final ProtoAdapter<MgrEditTabReq> ADAPTER = null;
    public static final Parcelable.Creator<MgrEditTabReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.giftwall.MgrTab#ADAPTER", tag = 1)
    public final MgrTab tab;

    public static final class Builder extends Message.Builder<MgrEditTabReq, Builder> {
        public MgrTab tab;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MgrEditTabReq build() {
            return new MgrEditTabReq(this.tab, super.buildUnknownFields());
        }

        public Builder tab(MgrTab r1) {
            this.tab = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MgrEditTabReq> r0 = ProtoAdapter.newMessageAdapter(MgrEditTabReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public MgrEditTabReq(MgrTab r2) {
        this(r2, ByteString.EMPTY);
    }

    public MgrEditTabReq(MgrTab r2, ByteString r3) {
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
        if ((r5 instanceof MgrEditTabReq) == true) goto L8;
        return false;
    L8:
        MgrEditTabReq r6 = (MgrEditTabReq) r5;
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
        MgrTab r2 = this.tab;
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
        r0.tab = this.tab;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
