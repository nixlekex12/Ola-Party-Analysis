package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UserStatus extends AndroidMessage<UserStatus, Builder> {
    public static final ProtoAdapter<UserStatus> ADAPTER = null;
    public static final Parcelable.Creator<UserStatus> CREATOR = null;
    public static final String DEFAULT_DIST = "";
    public static final Long DEFAULT_OFFLINE_AT = null;
    public static final Boolean DEFAULT_ONLINE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String dist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long offline_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean online;

    public static final class Builder extends Message.Builder<UserStatus, Builder> {
        public String dist;
        public long offline_at;
        public boolean online;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserStatus build() {
            return new UserStatus(this.dist, Boolean.valueOf(this.online), Long.valueOf(this.offline_at), super.buildUnknownFields());
        }

        public Builder dist(String r1) {
            this.dist = r1;
            return this;
        }

        public Builder offline_at(Long r3) {
            this.offline_at = r3.longValue();
            return this;
        }

        public Builder online(Boolean r1) {
            this.online = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserStatus> r0 = ProtoAdapter.newMessageAdapter(UserStatus.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLINE = Boolean.FALSE;
        DEFAULT_OFFLINE_AT = 0L;
    }

    public UserStatus(String r2, Boolean r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UserStatus(String r2, Boolean r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.dist = r2;
        this.online = r3;
        this.offline_at = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserStatus) == true) goto L8;
        return false;
    L8:
        UserStatus r6 = (UserStatus) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.dist, r6.dist) == false) goto L17;
        if (Internal.equals(this.online, r6.online) == false) goto L17;
        if (Internal.equals(this.offline_at, r6.offline_at) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.dist;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.online;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.offline_at;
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
        r0.dist = this.dist;
        r0.online = this.online.booleanValue();
        r0.offline_at = this.offline_at.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
