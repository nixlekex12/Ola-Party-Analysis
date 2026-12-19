package ikxd.online;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UserOnlineStatus extends AndroidMessage<UserOnlineStatus, Builder> {
    public static final ProtoAdapter<UserOnlineStatus> ADAPTER = null;
    public static final Parcelable.Creator<UserOnlineStatus> CREATOR = null;
    public static final Boolean DEFAULT_IN_GAME = null;
    public static final Boolean DEFAULT_ONLINE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean in_game;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean online;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<UserOnlineStatus, Builder> {
        public boolean in_game;
        public boolean online;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserOnlineStatus build() {
            return new UserOnlineStatus(Long.valueOf(this.uid), Boolean.valueOf(this.online), Boolean.valueOf(this.in_game), super.buildUnknownFields());
        }

        public Builder in_game(Boolean r1) {
            this.in_game = r1.booleanValue();
            return this;
        }

        public Builder online(Boolean r1) {
            this.online = r1.booleanValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserOnlineStatus> r0 = ProtoAdapter.newMessageAdapter(UserOnlineStatus.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ONLINE = r1;
        DEFAULT_IN_GAME = r1;
    }

    public UserOnlineStatus(Long r2, Boolean r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UserOnlineStatus(Long r2, Boolean r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.uid = r2;
        this.online = r3;
        this.in_game = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserOnlineStatus) == true) goto L8;
        return false;
    L8:
        UserOnlineStatus r6 = (UserOnlineStatus) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L17;
        if (Internal.equals(this.online, r6.online) == false) goto L17;
        if (Internal.equals(this.in_game, r6.in_game) == false) goto L17;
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
        Boolean r6 = this.online;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.in_game;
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
        r0.online = this.online.booleanValue();
        r0.in_game = this.in_game.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
