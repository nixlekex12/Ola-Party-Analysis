package net.ihago.base.api.redpoint;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class RecommendRoomInfo extends AndroidMessage<RecommendRoomInfo, Builder> {
    public static final ProtoAdapter<RecommendRoomInfo> ADAPTER = null;
    public static final Parcelable.Creator<RecommendRoomInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_OWNER = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final String DEFAULT_TOKEN = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String token;

    public static final class Builder extends Message.Builder<RecommendRoomInfo, Builder> {
        public String avatar;
        public String game_id;
        public String nick;
        public long owner;
        public String room_id;
        public String token;

        public Builder() {
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RecommendRoomInfo build() {
            return new RecommendRoomInfo(Long.valueOf(this.owner), this.nick, this.avatar, this.room_id, this.game_id, this.token, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RecommendRoomInfo> r0 = ProtoAdapter.newMessageAdapter(RecommendRoomInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OWNER = 0L;
    }

    public RecommendRoomInfo(Long r9, String r10, String r11, String r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public RecommendRoomInfo(Long r2, String r3, String r4, String r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.owner = r2;
        this.nick = r3;
        this.avatar = r4;
        this.room_id = r5;
        this.game_id = r6;
        this.token = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RecommendRoomInfo) == true) goto L8;
        return false;
    L8:
        RecommendRoomInfo r6 = (RecommendRoomInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.owner, r6.owner) == false) goto L23;
        if (Internal.equals(this.nick, r6.nick) == false) goto L23;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L23;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L23;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L23;
        if (Internal.equals(this.token, r6.token) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.owner;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.room_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.game_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.token;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.owner = this.owner.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.room_id = this.room_id;
        r0.game_id = this.game_id;
        r0.token = this.token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
