package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameMeta extends AndroidMessage<GameMeta, Builder> {
    public static final ProtoAdapter<GameMeta> ADAPTER = null;
    public static final Parcelable.Creator<GameMeta> CREATOR = null;
    public static final String DEFAULT_APP_KEY = "";
    public static final String DEFAULT_GAME_CHANNEL = "";
    public static final Integer DEFAULT_GAME_MODE = null;
    public static final Integer DEFAULT_GAME_TYPE = null;
    public static final String DEFAULT_GAME_URL = "";
    public static final String DEFAULT_GID = "";
    public static final Integer DEFAULT_PLAYER_COUNT = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final String DEFAULT_UNIT = "";
    public static final Boolean DEFAULT_USER_GUIDE = null;
    public static final Integer DEFAULT_VOICE_TYPE = null;
    public static final Integer DEFAULT_WIN_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String app_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String game_channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer game_mode;

    @WireField(adapter = "net.ihago.rec.srv.home.GameServerInfo#ADAPTER", tag = 13)
    public final GameServerInfo game_server_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer game_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String game_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer player_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String unit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean user_guide;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer voice_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer win_type;

    public static final class Builder extends Message.Builder<GameMeta, Builder> {
        public String app_key;
        public String game_channel;
        public int game_mode;
        public GameServerInfo game_server_info;
        public int game_type;
        public String game_url;
        public String gid;
        public int player_count;
        public int status;
        public String unit;
        public boolean user_guide;
        public int voice_type;
        public int win_type;

        public Builder() {
        }

        public Builder app_key(String r1) {
            this.app_key = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameMeta build() {
            return new GameMeta(this.gid, this.game_channel, Integer.valueOf(this.game_mode), this.app_key, this.game_url, Integer.valueOf(this.win_type), this.unit, Integer.valueOf(this.player_count), Integer.valueOf(this.game_type), Integer.valueOf(this.status), Boolean.valueOf(this.user_guide), Integer.valueOf(this.voice_type), this.game_server_info, super.buildUnknownFields());
        }

        public Builder game_channel(String r1) {
            this.game_channel = r1;
            return this;
        }

        public Builder game_mode(Integer r1) {
            this.game_mode = r1.intValue();
            return this;
        }

        public Builder game_server_info(GameServerInfo r1) {
            this.game_server_info = r1;
            return this;
        }

        public Builder game_type(Integer r1) {
            this.game_type = r1.intValue();
            return this;
        }

        public Builder game_url(String r1) {
            this.game_url = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder player_count(Integer r1) {
            this.player_count = r1.intValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder unit(String r1) {
            this.unit = r1;
            return this;
        }

        public Builder user_guide(Boolean r1) {
            this.user_guide = r1.booleanValue();
            return this;
        }

        public Builder voice_type(Integer r1) {
            this.voice_type = r1.intValue();
            return this;
        }

        public Builder win_type(Integer r1) {
            this.win_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GameMeta> r0 = ProtoAdapter.newMessageAdapter(GameMeta.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAME_MODE = 0;
        DEFAULT_WIN_TYPE = 0;
        DEFAULT_PLAYER_COUNT = 0;
        DEFAULT_GAME_TYPE = 0;
        DEFAULT_STATUS = 0;
        DEFAULT_USER_GUIDE = Boolean.FALSE;
        DEFAULT_VOICE_TYPE = 0;
    }

    public GameMeta(String r16, String r17, Integer r18, String r19, String r20, Integer r21, String r22, Integer r23, Integer r24, Integer r25, Boolean r26, Integer r27, GameServerInfo r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public GameMeta(String r2, String r3, Integer r4, String r5, String r6, Integer r7, String r8, Integer r9, Integer r10, Integer r11, Boolean r12, Integer r13, GameServerInfo r14, ByteString r15) {
        super(ADAPTER, r15);
        this.gid = r2;
        this.game_channel = r3;
        this.game_mode = r4;
        this.app_key = r5;
        this.game_url = r6;
        this.win_type = r7;
        this.unit = r8;
        this.player_count = r9;
        this.game_type = r10;
        this.status = r11;
        this.user_guide = r12;
        this.voice_type = r13;
        this.game_server_info = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameMeta) == true) goto L8;
        return false;
    L8:
        GameMeta r6 = (GameMeta) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L37;
        if (Internal.equals(this.game_channel, r6.game_channel) == false) goto L37;
        if (Internal.equals(this.game_mode, r6.game_mode) == false) goto L37;
        if (Internal.equals(this.app_key, r6.app_key) == false) goto L37;
        if (Internal.equals(this.game_url, r6.game_url) == false) goto L37;
        if (Internal.equals(this.win_type, r6.win_type) == false) goto L37;
        if (Internal.equals(this.unit, r6.unit) == false) goto L37;
        if (Internal.equals(this.player_count, r6.player_count) == false) goto L37;
        if (Internal.equals(this.game_type, r6.game_type) == false) goto L37;
        if (Internal.equals(this.status, r6.status) == false) goto L37;
        if (Internal.equals(this.user_guide, r6.user_guide) == false) goto L37;
        if (Internal.equals(this.voice_type, r6.voice_type) == false) goto L37;
        if (Internal.equals(this.game_server_info, r6.game_server_info) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.game_channel;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.game_mode;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.app_key;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.game_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.win_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.unit;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.player_count;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.game_type;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.status;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.user_guide;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.voice_type;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        GameServerInfo r39 = this.game_server_info;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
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
    L57:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.gid = this.gid;
        r0.game_channel = this.game_channel;
        r0.game_mode = this.game_mode.intValue();
        r0.app_key = this.app_key;
        r0.game_url = this.game_url;
        r0.win_type = this.win_type.intValue();
        r0.unit = this.unit;
        r0.player_count = this.player_count.intValue();
        r0.game_type = this.game_type.intValue();
        r0.status = this.status.intValue();
        r0.user_guide = this.user_guide.booleanValue();
        r0.voice_type = this.voice_type.intValue();
        r0.game_server_info = this.game_server_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
