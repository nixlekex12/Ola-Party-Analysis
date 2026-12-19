package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class UserMark extends AndroidMessage<UserMark, Builder> {
    public static final ProtoAdapter<UserMark> ADAPTER = null;
    public static final Parcelable.Creator<UserMark> CREATOR = null;
    public static final Integer DEFAULT_CHAT_BUBBLE_ID = null;
    public static final Boolean DEFAULT_FIRST_RECHARGE = null;
    public static final Integer DEFAULT_KTV_POPULARITY_LEVEL = null;
    public static final Long DEFAULT_NCG_LABEL_ID = null;
    public static final Boolean DEFAULT_NCG_WHITE_USER = null;
    public static final Boolean DEFAULT_NEW_COMER = null;
    public static final Integer DEFAULT_NICK_COLOR_ID = null;
    public static final Boolean DEFAULT_PARTY_LABEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.SimpleCardInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<SimpleCardInfo> cards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer chat_bubble_id;

    @WireField(adapter = "biz.FanGroup#ADAPTER", tag = 4)
    public final FanGroup fan_group;

    @WireField(adapter = "biz.FanGroupBadge#ADAPTER", tag = 6)
    public final FanGroupBadge fan_group_badge;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean first_recharge;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer ktv_popularity_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 1)
    public final List<Integer> medal_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long ncg_label_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean ncg_white_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean new_comer;

    @WireField(adapter = "biz.NewUserLabel#ADAPTER", tag = 13)
    public final NewUserLabel new_user_label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer nick_color_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean party_label;

    public static final class Builder extends Message.Builder<UserMark, Builder> {
        public List<SimpleCardInfo> cards;
        public int chat_bubble_id;
        public FanGroup fan_group;
        public FanGroupBadge fan_group_badge;
        public boolean first_recharge;
        public int ktv_popularity_level;
        public List<Integer> medal_id;
        public long ncg_label_id;
        public boolean ncg_white_user;
        public boolean new_comer;
        public NewUserLabel new_user_label;
        public int nick_color_id;
        public boolean party_label;

        public Builder() {
            this.medal_id = Internal.newMutableList();
            this.cards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserMark build() {
            return new UserMark(this.medal_id, Integer.valueOf(this.chat_bubble_id), Integer.valueOf(this.nick_color_id), this.fan_group, Boolean.valueOf(this.new_comer), this.fan_group_badge, this.cards, Boolean.valueOf(this.first_recharge), Boolean.valueOf(this.party_label), Integer.valueOf(this.ktv_popularity_level), Boolean.valueOf(this.ncg_white_user), Long.valueOf(this.ncg_label_id), this.new_user_label, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder cards(List<SimpleCardInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.cards = r1;
            return this;
        }

        public Builder chat_bubble_id(Integer r1) {
            this.chat_bubble_id = r1.intValue();
            return this;
        }

        public Builder fan_group(FanGroup r1) {
            this.fan_group = r1;
            return this;
        }

        public Builder fan_group_badge(FanGroupBadge r1) {
            this.fan_group_badge = r1;
            return this;
        }

        public Builder first_recharge(Boolean r1) {
            this.first_recharge = r1.booleanValue();
            return this;
        }

        public Builder ktv_popularity_level(Integer r1) {
            this.ktv_popularity_level = r1.intValue();
            return this;
        }

        public Builder medal_id(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.medal_id = r1;
            return this;
        }

        public Builder ncg_label_id(Long r3) {
            this.ncg_label_id = r3.longValue();
            return this;
        }

        public Builder ncg_white_user(Boolean r1) {
            this.ncg_white_user = r1.booleanValue();
            return this;
        }

        public Builder new_comer(Boolean r1) {
            this.new_comer = r1.booleanValue();
            return this;
        }

        public Builder new_user_label(NewUserLabel r1) {
            this.new_user_label = r1;
            return this;
        }

        public Builder nick_color_id(Integer r1) {
            this.nick_color_id = r1.intValue();
            return this;
        }

        public Builder party_label(Boolean r1) {
            this.party_label = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserMark> r0 = ProtoAdapter.newMessageAdapter(UserMark.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHAT_BUBBLE_ID = 0;
        DEFAULT_NICK_COLOR_ID = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_NEW_COMER = r1;
        DEFAULT_FIRST_RECHARGE = r1;
        DEFAULT_PARTY_LABEL = r1;
        DEFAULT_KTV_POPULARITY_LEVEL = 0;
        DEFAULT_NCG_WHITE_USER = r1;
        DEFAULT_NCG_LABEL_ID = 0L;
    }

    public UserMark(List<Integer> r16, Integer r17, Integer r18, FanGroup r19, Boolean r20, FanGroupBadge r21, List<SimpleCardInfo> r22, Boolean r23, Boolean r24, Integer r25, Boolean r26, Long r27, NewUserLabel r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public UserMark(List<Integer> r2, Integer r3, Integer r4, FanGroup r5, Boolean r6, FanGroupBadge r7, List<SimpleCardInfo> r8, Boolean r9, Boolean r10, Integer r11, Boolean r12, Long r13, NewUserLabel r14, ByteString r15) {
        super(ADAPTER, r15);
        this.medal_id = Internal.immutableCopyOf("medal_id", r2);
        this.chat_bubble_id = r3;
        this.nick_color_id = r4;
        this.fan_group = r5;
        this.new_comer = r6;
        this.fan_group_badge = r7;
        this.cards = Internal.immutableCopyOf("cards", r8);
        this.first_recharge = r9;
        this.party_label = r10;
        this.ktv_popularity_level = r11;
        this.ncg_white_user = r12;
        this.ncg_label_id = r13;
        this.new_user_label = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserMark) == true) goto L8;
        return false;
    L8:
        UserMark r6 = (UserMark) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (this.medal_id.equals(r6.medal_id) == false) goto L37;
        if (Internal.equals(this.chat_bubble_id, r6.chat_bubble_id) == false) goto L37;
        if (Internal.equals(this.nick_color_id, r6.nick_color_id) == false) goto L37;
        if (Internal.equals(this.fan_group, r6.fan_group) == false) goto L37;
        if (Internal.equals(this.new_comer, r6.new_comer) == false) goto L37;
        if (Internal.equals(this.fan_group_badge, r6.fan_group_badge) == false) goto L37;
        if (this.cards.equals(r6.cards) == false) goto L37;
        if (Internal.equals(this.first_recharge, r6.first_recharge) == false) goto L37;
        if (Internal.equals(this.party_label, r6.party_label) == false) goto L37;
        if (Internal.equals(this.ktv_popularity_level, r6.ktv_popularity_level) == false) goto L37;
        if (Internal.equals(this.ncg_white_user, r6.ncg_white_user) == false) goto L37;
        if (Internal.equals(this.ncg_label_id, r6.ncg_label_id) == false) goto L37;
        if (Internal.equals(this.new_user_label, r6.new_user_label) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = ((unknownFields().hashCode() * 37) + this.medal_id.hashCode()) * 37;
        Integer r2 = this.chat_bubble_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.nick_color_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        FanGroup r9 = this.fan_group;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.new_comer;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        FanGroupBadge r15 = this.fan_group_badge;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.cards.hashCode()) * 37;
        Boolean r18 = this.first_recharge;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.party_label;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.ktv_popularity_level;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.ncg_white_user;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.ncg_label_id;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        NewUserLabel r33 = this.new_user_label;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.medal_id = Internal.copyOf(this.medal_id);
        r0.chat_bubble_id = this.chat_bubble_id.intValue();
        r0.nick_color_id = this.nick_color_id.intValue();
        r0.fan_group = this.fan_group;
        r0.new_comer = this.new_comer.booleanValue();
        r0.fan_group_badge = this.fan_group_badge;
        r0.cards = Internal.copyOf(this.cards);
        r0.first_recharge = this.first_recharge.booleanValue();
        r0.party_label = this.party_label.booleanValue();
        r0.ktv_popularity_level = this.ktv_popularity_level.intValue();
        r0.ncg_white_user = this.ncg_white_user.booleanValue();
        r0.ncg_label_id = this.ncg_label_id.longValue();
        r0.new_user_label = this.new_user_label;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
