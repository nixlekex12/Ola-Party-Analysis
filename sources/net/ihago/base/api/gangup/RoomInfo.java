package net.ihago.base.api.gangup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class RoomInfo extends AndroidMessage<RoomInfo, Builder> {
    public static final ProtoAdapter<RoomInfo> ADAPTER = null;
    public static final Parcelable.Creator<RoomInfo> CREATOR = null;
    public static final Integer DEFAULT_CAT_ID = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_INVITE_TEXT = "";
    public static final String DEFAULT_ROOM_ID = "";
    public static final String DEFAULT_ROOM_NAME = "";
    public static final Long DEFAULT_SHOW_PLAYER_NUM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer cat_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String invite_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String room_name;

    @WireField(adapter = "net.ihago.base.api.gangup.UserInfo#ADAPTER", tag = 10)
    public final UserInfo room_owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long show_player_num;

    public static final class Builder extends Message.Builder<RoomInfo, Builder> {
        public int cat_id;
        public String game_id;
        public String invite_text;
        public String room_id;
        public String room_name;
        public UserInfo room_owner;
        public long show_player_num;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomInfo build() {
            return new RoomInfo(this.room_name, this.room_id, Integer.valueOf(this.cat_id), this.game_id, this.invite_text, Long.valueOf(this.show_player_num), this.room_owner, super.buildUnknownFields());
        }

        public Builder cat_id(Integer r1) {
            this.cat_id = r1.intValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder invite_text(String r1) {
            this.invite_text = r1;
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder room_name(String r1) {
            this.room_name = r1;
            return this;
        }

        public Builder room_owner(UserInfo r1) {
            this.room_owner = r1;
            return this;
        }

        public Builder show_player_num(Long r3) {
            this.show_player_num = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomInfo> r0 = ProtoAdapter.newMessageAdapter(RoomInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CAT_ID = 0;
        DEFAULT_SHOW_PLAYER_NUM = 0L;
    }

    public RoomInfo(String r10, String r11, Integer r12, String r13, String r14, Long r15, UserInfo r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public RoomInfo(String r2, String r3, Integer r4, String r5, String r6, Long r7, UserInfo r8, ByteString r9) {
        super(ADAPTER, r9);
        this.room_name = r2;
        this.room_id = r3;
        this.cat_id = r4;
        this.game_id = r5;
        this.invite_text = r6;
        this.show_player_num = r7;
        this.room_owner = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomInfo) == true) goto L8;
        return false;
    L8:
        RoomInfo r6 = (RoomInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.room_name, r6.room_name) == false) goto L25;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L25;
        if (Internal.equals(this.cat_id, r6.cat_id) == false) goto L25;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L25;
        if (Internal.equals(this.invite_text, r6.invite_text) == false) goto L25;
        if (Internal.equals(this.show_player_num, r6.show_player_num) == false) goto L25;
        if (Internal.equals(this.room_owner, r6.room_owner) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.room_name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.room_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.cat_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.game_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.invite_text;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.show_player_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        UserInfo r21 = this.room_owner;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.room_name = this.room_name;
        r0.room_id = this.room_id;
        r0.cat_id = this.cat_id.intValue();
        r0.game_id = this.game_id;
        r0.invite_text = this.invite_text;
        r0.show_player_num = this.show_player_num.longValue();
        r0.room_owner = this.room_owner;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
