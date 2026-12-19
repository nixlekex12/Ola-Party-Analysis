package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BifollowUserInfo extends AndroidMessage<BifollowUserInfo, Builder> {
    public static final ProtoAdapter<BifollowUserInfo> ADAPTER = null;
    public static final Parcelable.Creator<BifollowUserInfo> CREATOR = null;
    public static final Long DEFAULT_GAME_STATUS = null;
    public static final Boolean DEFAULT_IS_ONLINE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long game_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_online;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<BifollowUserInfo, Builder> {
        public long game_status;
        public boolean is_online;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BifollowUserInfo build() {
            return new BifollowUserInfo(Long.valueOf(this.uid), Boolean.valueOf(this.is_online), Long.valueOf(this.game_status), super.buildUnknownFields());
        }

        public Builder game_status(Long r3) {
            this.game_status = r3.longValue();
            return this;
        }

        public Builder is_online(Boolean r1) {
            this.is_online = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BifollowUserInfo> r0 = ProtoAdapter.newMessageAdapter(BifollowUserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_IS_ONLINE = Boolean.FALSE;
        DEFAULT_GAME_STATUS = 0L;
    }

    public BifollowUserInfo(Long r2, Boolean r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BifollowUserInfo(Long r2, Boolean r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.is_online = r3;
        this.game_status = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BifollowUserInfo) == true) goto L8;
        return false;
    L8:
        BifollowUserInfo r6 = (BifollowUserInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.is_online, r6.is_online) == false) goto L17;
        if (Internal.equals(this.game_status, r6.game_status) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_online;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.game_status;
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
        r0.uid = this.uid.longValue();
        r0.is_online = this.is_online.booleanValue();
        r0.game_status = this.game_status.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
