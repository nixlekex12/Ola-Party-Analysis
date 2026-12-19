package net.ihago.act.api.returnusers;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ActionInfo extends AndroidMessage<ActionInfo, Builder> {
    public static final ProtoAdapter<ActionInfo> ADAPTER = null;
    public static final Parcelable.Creator<ActionInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Integer DEFAULT_COINS = null;
    public static final Integer DEFAULT_DIAMONDS = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_GAME_NAME = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_PICTURE = "";
    public static final Integer DEFAULT_RETURN_DAY = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final String DEFAULT_ROOM_INVITE_NAME = "";
    public static final Long DEFAULT_ROOM_INVITE_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer diamonds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String game_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 30)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String picture;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Integer return_day;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String room_invite_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long room_invite_uid;

    public static final class Builder extends Message.Builder<ActionInfo, Builder> {
        public String avatar;
        public int coins;
        public int diamonds;
        public String game_id;
        public String game_name;
        public String jump_url;
        public String picture;
        public int return_day;
        public String room_id;
        public String room_invite_name;
        public long room_invite_uid;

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
        public ActionInfo build() {
            return new ActionInfo(this.avatar, this.picture, Integer.valueOf(this.coins), Integer.valueOf(this.diamonds), this.game_id, this.game_name, this.room_id, this.room_invite_name, Long.valueOf(this.room_invite_uid), this.jump_url, Integer.valueOf(this.return_day), super.buildUnknownFields());
        }

        public Builder coins(Integer r1) {
            this.coins = r1.intValue();
            return this;
        }

        public Builder diamonds(Integer r1) {
            this.diamonds = r1.intValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder game_name(String r1) {
            this.game_name = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder picture(String r1) {
            this.picture = r1;
            return this;
        }

        public Builder return_day(Integer r1) {
            this.return_day = r1.intValue();
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder room_invite_name(String r1) {
            this.room_invite_name = r1;
            return this;
        }

        public Builder room_invite_uid(Long r3) {
            this.room_invite_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ActionInfo> r0 = ProtoAdapter.newMessageAdapter(ActionInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COINS = 0;
        DEFAULT_DIAMONDS = 0;
        DEFAULT_ROOM_INVITE_UID = 0L;
        DEFAULT_RETURN_DAY = 0;
    }

    public ActionInfo(String r14, String r15, Integer r16, Integer r17, String r18, String r19, String r20, String r21, Long r22, String r23, Integer r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public ActionInfo(String r2, String r3, Integer r4, Integer r5, String r6, String r7, String r8, String r9, Long r10, String r11, Integer r12, ByteString r13) {
        super(ADAPTER, r13);
        this.avatar = r2;
        this.picture = r3;
        this.coins = r4;
        this.diamonds = r5;
        this.game_id = r6;
        this.game_name = r7;
        this.room_id = r8;
        this.room_invite_name = r9;
        this.room_invite_uid = r10;
        this.jump_url = r11;
        this.return_day = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActionInfo) == true) goto L8;
        return false;
    L8:
        ActionInfo r6 = (ActionInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L33;
        if (Internal.equals(this.picture, r6.picture) == false) goto L33;
        if (Internal.equals(this.coins, r6.coins) == false) goto L33;
        if (Internal.equals(this.diamonds, r6.diamonds) == false) goto L33;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L33;
        if (Internal.equals(this.game_name, r6.game_name) == false) goto L33;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L33;
        if (Internal.equals(this.room_invite_name, r6.room_invite_name) == false) goto L33;
        if (Internal.equals(this.room_invite_uid, r6.room_invite_uid) == false) goto L33;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L33;
        if (Internal.equals(this.return_day, r6.return_day) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.avatar;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.picture;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.coins;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.diamonds;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.game_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.game_name;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.room_id;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.room_invite_name;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.room_invite_uid;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.jump_url;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.return_day;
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
        r0.avatar = this.avatar;
        r0.picture = this.picture;
        r0.coins = this.coins.intValue();
        r0.diamonds = this.diamonds.intValue();
        r0.game_id = this.game_id;
        r0.game_name = this.game_name;
        r0.room_id = this.room_id;
        r0.room_invite_name = this.room_invite_name;
        r0.room_invite_uid = this.room_invite_uid.longValue();
        r0.jump_url = this.jump_url;
        r0.return_day = this.return_day.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
