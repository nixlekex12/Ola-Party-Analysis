package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StatInfo extends AndroidMessage<StatInfo, Builder> {
    public static final ProtoAdapter<StatInfo> ADAPTER = null;
    public static final Parcelable.Creator<StatInfo> CREATOR = null;
    public static final Long DEFAULT_BEANS = null;
    public static final Long DEFAULT_CHARMS = null;
    public static final Long DEFAULT_OPEN_USERS = null;
    public static final Long DEFAULT_SEND_GIFT_USERS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long beans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long charms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long open_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long send_gift_users;

    public static final class Builder extends Message.Builder<StatInfo, Builder> {
        public long beans;
        public long charms;
        public long open_users;
        public long send_gift_users;

        public Builder() {
        }

        public Builder beans(Long r3) {
            this.beans = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StatInfo build() {
            return new StatInfo(Long.valueOf(this.open_users), Long.valueOf(this.send_gift_users), Long.valueOf(this.beans), Long.valueOf(this.charms), super.buildUnknownFields());
        }

        public Builder charms(Long r3) {
            this.charms = r3.longValue();
            return this;
        }

        public Builder open_users(Long r3) {
            this.open_users = r3.longValue();
            return this;
        }

        public Builder send_gift_users(Long r3) {
            this.send_gift_users = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<StatInfo> r0 = ProtoAdapter.newMessageAdapter(StatInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPEN_USERS = 0L;
        DEFAULT_SEND_GIFT_USERS = 0L;
        DEFAULT_BEANS = 0L;
        DEFAULT_CHARMS = 0L;
    }

    public StatInfo(Long r7, Long r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public StatInfo(Long r2, Long r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.open_users = r2;
        this.send_gift_users = r3;
        this.beans = r4;
        this.charms = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StatInfo) == true) goto L8;
        return false;
    L8:
        StatInfo r6 = (StatInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.open_users, r6.open_users) == false) goto L19;
        if (Internal.equals(this.send_gift_users, r6.send_gift_users) == false) goto L19;
        if (Internal.equals(this.beans, r6.beans) == false) goto L19;
        if (Internal.equals(this.charms, r6.charms) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.open_users;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.send_gift_users;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.beans;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.charms;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.open_users = this.open_users.longValue();
        r0.send_gift_users = this.send_gift_users.longValue();
        r0.beans = this.beans.longValue();
        r0.charms = this.charms.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
