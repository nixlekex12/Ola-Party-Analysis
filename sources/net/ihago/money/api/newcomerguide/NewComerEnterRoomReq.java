package net.ihago.money.api.newcomerguide;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NewComerEnterRoomReq extends AndroidMessage<NewComerEnterRoomReq, Builder> {
    public static final ProtoAdapter<NewComerEnterRoomReq> ADAPTER = null;
    public static final Parcelable.Creator<NewComerEnterRoomReq> CREATOR = null;
    public static final Integer DEFAULT_IS_RELOAD = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer is_reload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    public static final class Builder extends Message.Builder<NewComerEnterRoomReq, Builder> {
        public int is_reload;
        public long sequence;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NewComerEnterRoomReq build() {
            return new NewComerEnterRoomReq(Long.valueOf(this.sequence), Integer.valueOf(this.is_reload), super.buildUnknownFields());
        }

        public Builder is_reload(Integer r1) {
            this.is_reload = r1.intValue();
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NewComerEnterRoomReq> r0 = ProtoAdapter.newMessageAdapter(NewComerEnterRoomReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_IS_RELOAD = 0;
    }

    public NewComerEnterRoomReq(Long r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public NewComerEnterRoomReq(Long r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.sequence = r2;
        this.is_reload = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NewComerEnterRoomReq) == true) goto L8;
        return false;
    L8:
        NewComerEnterRoomReq r6 = (NewComerEnterRoomReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L15;
        if (Internal.equals(this.is_reload, r6.is_reload) == false) goto L15;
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
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.is_reload;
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
        r0.is_reload = this.is_reload.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
