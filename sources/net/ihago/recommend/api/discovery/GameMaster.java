package net.ihago.recommend.api.discovery;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameMaster extends AndroidMessage<GameMaster, Builder> {
    public static final ProtoAdapter<GameMaster> ADAPTER = null;
    public static final Parcelable.Creator<GameMaster> CREATOR = null;
    public static final String DEFAULT_BACKGROUND_URL = "";
    public static final String DEFAULT_GAME_ICON = "";
    public static final String DEFAULT_GAME_ID = "";
    public static final Integer DEFAULT_GAME_MODE = null;
    public static final String DEFAULT_GAME_NAME = "";
    public static final Long DEFAULT_GAME_TIME = null;
    public static final String DEFAULT_MEDAL_ICON = "";
    public static final Integer DEFAULT_RANK = null;
    public static final Long DEFAULT_UID = null;
    public static final Float DEFAULT_WIN_RATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String background_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String game_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer game_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String game_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long game_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String medal_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 4)
    public final UserInfo user_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 8)
    public final Float win_rate;

    public static final class Builder extends Message.Builder<GameMaster, Builder> {
        public String background_url;
        public String game_icon;
        public String game_id;
        public int game_mode;
        public String game_name;
        public long game_time;
        public String medal_icon;
        public int rank;
        public long uid;
        public UserInfo user_info;
        public float win_rate;

        public Builder() {
        }

        public Builder background_url(String r1) {
            this.background_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameMaster build() {
            return new GameMaster(Long.valueOf(this.uid), Integer.valueOf(this.rank), this.user_info, this.medal_icon, Long.valueOf(this.game_time), Float.valueOf(this.win_rate), this.game_id, Integer.valueOf(this.game_mode), this.game_name, this.game_icon, this.background_url, super.buildUnknownFields());
        }

        public Builder game_icon(String r1) {
            this.game_icon = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder game_mode(Integer r1) {
            this.game_mode = r1.intValue();
            return this;
        }

        public Builder game_name(String r1) {
            this.game_name = r1;
            return this;
        }

        public Builder game_time(Long r3) {
            this.game_time = r3.longValue();
            return this;
        }

        public Builder medal_icon(String r1) {
            this.medal_icon = r1;
            return this;
        }

        public Builder rank(Integer r1) {
            this.rank = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder user_info(UserInfo r1) {
            this.user_info = r1;
            return this;
        }

        public Builder win_rate(Float r1) {
            this.win_rate = r1.floatValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GameMaster> r0 = ProtoAdapter.newMessageAdapter(GameMaster.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_RANK = 0;
        DEFAULT_GAME_TIME = 0L;
        DEFAULT_WIN_RATE = Float.valueOf(0.0f);
        DEFAULT_GAME_MODE = 0;
    }

    public GameMaster(Long r14, Integer r15, UserInfo r16, String r17, Long r18, Float r19, String r20, Integer r21, String r22, String r23, String r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public GameMaster(Long r2, Integer r3, UserInfo r4, String r5, Long r6, Float r7, String r8, Integer r9, String r10, String r11, String r12, ByteString r13) {
        super(ADAPTER, r13);
        this.uid = r2;
        this.rank = r3;
        this.user_info = r4;
        this.medal_icon = r5;
        this.game_time = r6;
        this.win_rate = r7;
        this.game_id = r8;
        this.game_mode = r9;
        this.game_name = r10;
        this.game_icon = r11;
        this.background_url = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameMaster) == true) goto L8;
        return false;
    L8:
        GameMaster r6 = (GameMaster) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L33;
        if (Internal.equals(this.rank, r6.rank) == false) goto L33;
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L33;
        if (Internal.equals(this.medal_icon, r6.medal_icon) == false) goto L33;
        if (Internal.equals(this.game_time, r6.game_time) == false) goto L33;
        if (Internal.equals(this.win_rate, r6.win_rate) == false) goto L33;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L33;
        if (Internal.equals(this.game_mode, r6.game_mode) == false) goto L33;
        if (Internal.equals(this.game_name, r6.game_name) == false) goto L33;
        if (Internal.equals(this.game_icon, r6.game_icon) == false) goto L33;
        if (Internal.equals(this.background_url, r6.background_url) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.rank;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        UserInfo r9 = this.user_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.medal_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.game_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Float r18 = this.win_rate;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.game_id;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.game_mode;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.game_name;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.game_icon;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.background_url;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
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
    L49:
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
        r0.rank = this.rank.intValue();
        r0.user_info = this.user_info;
        r0.medal_icon = this.medal_icon;
        r0.game_time = this.game_time.longValue();
        r0.win_rate = this.win_rate.floatValue();
        r0.game_id = this.game_id;
        r0.game_mode = this.game_mode.intValue();
        r0.game_name = this.game_name;
        r0.game_icon = this.game_icon;
        r0.background_url = this.background_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
