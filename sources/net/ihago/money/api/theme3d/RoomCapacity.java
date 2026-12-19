package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomCapacity extends AndroidMessage<RoomCapacity, Builder> {
    public static final ProtoAdapter<RoomCapacity> ADAPTER = null;
    public static final Parcelable.Creator<RoomCapacity> CREATOR = null;
    public static final Long DEFAULT_MAX_USERS = null;
    public static final String DEFAULT_PIC = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long max_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String pic;

    public static final class Builder extends Message.Builder<RoomCapacity, Builder> {
        public long max_users;
        public String pic;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomCapacity build() {
            return new RoomCapacity(Long.valueOf(this.max_users), this.pic, super.buildUnknownFields());
        }

        public Builder max_users(Long r3) {
            this.max_users = r3.longValue();
            return this;
        }

        public Builder pic(String r1) {
            this.pic = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomCapacity> r0 = ProtoAdapter.newMessageAdapter(RoomCapacity.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MAX_USERS = 0L;
    }

    public RoomCapacity(Long r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RoomCapacity(Long r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.max_users = r2;
        this.pic = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomCapacity) == true) goto L8;
        return false;
    L8:
        RoomCapacity r6 = (RoomCapacity) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.max_users, r6.max_users) == false) goto L15;
        if (Internal.equals(this.pic, r6.pic) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.max_users;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.pic;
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
        r0.max_users = this.max_users.longValue();
        r0.pic = this.pic;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
