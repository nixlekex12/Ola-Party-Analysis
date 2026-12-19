package net.ihago.channel.srv.carousel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ClientScheduleItem extends AndroidMessage<ClientScheduleItem, Builder> {
    public static final ProtoAdapter<ClientScheduleItem> ADAPTER = null;
    public static final Parcelable.Creator<ClientScheduleItem> CREATOR = null;
    public static final Integer DEFAULT_FLAG = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer flag;

    @WireField(adapter = "net.ihago.channel.srv.carousel.ScheduleItem#ADAPTER", tag = 2)
    public final ScheduleItem item;

    public static final class Builder extends Message.Builder<ClientScheduleItem, Builder> {
        public int flag;
        public ScheduleItem item;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ClientScheduleItem build() {
            return new ClientScheduleItem(Integer.valueOf(this.flag), this.item, super.buildUnknownFields());
        }

        public Builder flag(Integer r1) {
            this.flag = r1.intValue();
            return this;
        }

        public Builder item(ScheduleItem r1) {
            this.item = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ClientScheduleItem> r0 = ProtoAdapter.newMessageAdapter(ClientScheduleItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FLAG = 0;
    }

    public ClientScheduleItem(Integer r2, ScheduleItem r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ClientScheduleItem(Integer r2, ScheduleItem r3, ByteString r4) {
        super(ADAPTER, r4);
        this.flag = r2;
        this.item = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ClientScheduleItem) == true) goto L8;
        return false;
    L8:
        ClientScheduleItem r6 = (ClientScheduleItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.flag, r6.flag) == false) goto L15;
        if (Internal.equals(this.item, r6.item) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.flag;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ScheduleItem r6 = this.item;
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
        r0.flag = this.flag.intValue();
        r0.item = this.item;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
