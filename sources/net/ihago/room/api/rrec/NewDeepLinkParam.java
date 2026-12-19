package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NewDeepLinkParam extends AndroidMessage<NewDeepLinkParam, Builder> {
    public static final ProtoAdapter<NewDeepLinkParam> ADAPTER = null;
    public static final Parcelable.Creator<NewDeepLinkParam> CREATOR = null;
    public static final Integer DEFAULT_ROOM_TYPE = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer room_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    public static final class Builder extends Message.Builder<NewDeepLinkParam, Builder> {
        public int room_type;
        public int type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NewDeepLinkParam build() {
            return new NewDeepLinkParam(Integer.valueOf(this.type), Integer.valueOf(this.room_type), super.buildUnknownFields());
        }

        public Builder room_type(Integer r1) {
            this.room_type = r1.intValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NewDeepLinkParam> r0 = ProtoAdapter.newMessageAdapter(NewDeepLinkParam.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_ROOM_TYPE = 0;
    }

    public NewDeepLinkParam(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public NewDeepLinkParam(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.type = r2;
        this.room_type = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NewDeepLinkParam) == true) goto L8;
        return false;
    L8:
        NewDeepLinkParam r6 = (NewDeepLinkParam) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L15;
        if (Internal.equals(this.room_type, r6.room_type) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.room_type;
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
        r0.type = this.type.intValue();
        r0.room_type = this.room_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
