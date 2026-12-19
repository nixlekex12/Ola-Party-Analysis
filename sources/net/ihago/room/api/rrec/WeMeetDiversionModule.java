package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WeMeetDiversionModule extends AndroidMessage<WeMeetDiversionModule, Builder> {
    public static final ProtoAdapter<WeMeetDiversionModule> ADAPTER = null;
    public static final Parcelable.Creator<WeMeetDiversionModule> CREATOR = null;
    public static final Long DEFAULT_ID = null;
    public static final Integer DEFAULT_POS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer pos;

    public static final class Builder extends Message.Builder<WeMeetDiversionModule, Builder> {
        public long id;
        public int pos;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WeMeetDiversionModule build() {
            return new WeMeetDiversionModule(Integer.valueOf(this.pos), Long.valueOf(this.id), super.buildUnknownFields());
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder pos(Integer r1) {
            this.pos = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<WeMeetDiversionModule> r0 = ProtoAdapter.newMessageAdapter(WeMeetDiversionModule.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_POS = 0;
        DEFAULT_ID = 0L;
    }

    public WeMeetDiversionModule(Integer r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public WeMeetDiversionModule(Integer r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.pos = r2;
        this.id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WeMeetDiversionModule) == true) goto L8;
        return false;
    L8:
        WeMeetDiversionModule r6 = (WeMeetDiversionModule) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.pos, r6.pos) == false) goto L15;
        if (Internal.equals(this.id, r6.id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.pos;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.id;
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
        r0.pos = this.pos.intValue();
        r0.id = this.id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
