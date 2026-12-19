package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SongChannel extends AndroidMessage<SongChannel, Builder> {
    public static final ProtoAdapter<SongChannel> ADAPTER = null;
    public static final Parcelable.Creator<SongChannel> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_OWNER_AVATAR = "";
    public static final Long DEFAULT_PLAYER = null;
    public static final String DEFAULT_PLAYER_AVATAR = "";
    public static final String DEFAULT_PLAYER_NICK = "";
    public static final Long DEFAULT_PLAYER_NUM = null;
    public static final String DEFAULT_SONG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String owner_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long player;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String player_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String player_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long player_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String song;

    public static final class Builder extends Message.Builder<SongChannel, Builder> {
        public String cid;
        public String owner_avatar;
        public long player;
        public String player_avatar;
        public String player_nick;
        public long player_num;
        public String song;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SongChannel build() {
            return new SongChannel(this.cid, this.owner_avatar, this.song, Long.valueOf(this.player), this.player_nick, this.player_avatar, Long.valueOf(this.player_num), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder owner_avatar(String r1) {
            this.owner_avatar = r1;
            return this;
        }

        public Builder player(Long r3) {
            this.player = r3.longValue();
            return this;
        }

        public Builder player_avatar(String r1) {
            this.player_avatar = r1;
            return this;
        }

        public Builder player_nick(String r1) {
            this.player_nick = r1;
            return this;
        }

        public Builder player_num(Long r3) {
            this.player_num = r3.longValue();
            return this;
        }

        public Builder song(String r1) {
            this.song = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SongChannel> r0 = ProtoAdapter.newMessageAdapter(SongChannel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PLAYER = 0L;
        DEFAULT_PLAYER_NUM = 0L;
    }

    public SongChannel(String r10, String r11, String r12, Long r13, String r14, String r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public SongChannel(String r2, String r3, String r4, Long r5, String r6, String r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.cid = r2;
        this.owner_avatar = r3;
        this.song = r4;
        this.player = r5;
        this.player_nick = r6;
        this.player_avatar = r7;
        this.player_num = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SongChannel) == true) goto L8;
        return false;
    L8:
        SongChannel r6 = (SongChannel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L25;
        if (Internal.equals(this.owner_avatar, r6.owner_avatar) == false) goto L25;
        if (Internal.equals(this.song, r6.song) == false) goto L25;
        if (Internal.equals(this.player, r6.player) == false) goto L25;
        if (Internal.equals(this.player_nick, r6.player_nick) == false) goto L25;
        if (Internal.equals(this.player_avatar, r6.player_avatar) == false) goto L25;
        if (Internal.equals(this.player_num, r6.player_num) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.owner_avatar;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.song;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.player;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.player_nick;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.player_avatar;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.player_num;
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
        r0.cid = this.cid;
        r0.owner_avatar = this.owner_avatar;
        r0.song = this.song;
        r0.player = this.player.longValue();
        r0.player_nick = this.player_nick;
        r0.player_avatar = this.player_avatar;
        r0.player_num = this.player_num.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
