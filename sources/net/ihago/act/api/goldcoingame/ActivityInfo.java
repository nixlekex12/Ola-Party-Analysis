package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ActivityInfo extends AndroidMessage<ActivityInfo, Builder> {
    public static final ProtoAdapter<ActivityInfo> ADAPTER = null;
    public static final Parcelable.Creator<ActivityInfo> CREATOR = null;
    public static final String DEFAULT_ACTIVITY_NAME = "";
    public static final ActivityType DEFAULT_ACTIVITY_TYPE = null;
    public static final BannerType DEFAULT_BANNER_TYPE = null;
    public static final String DEFAULT_BANNER_URL = "";
    public static final String DEFAULT_BUTTON_TXT = "";
    public static final String DEFAULT_COLOR = "";
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_ICON_COINPAGE = "";
    public static final String DEFAULT_ICON_COIN_BANNER = "";
    public static final Boolean DEFAULT_ICON_COIN_BANNER_IS_SVGA = null;
    public static final String DEFAULT_ICON_URL = "";
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final Long DEFAULT_JOIN_NUM = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_TAG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _activity_type_value;
    private int _banner_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String activity_name;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ActivityType#ADAPTER", tag = 10)
    public final ActivityType activity_type;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BannerType#ADAPTER", tag = 3)
    public final BannerType banner_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String banner_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String button_txt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String icon_coin_banner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean icon_coin_banner_is_svga;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String icon_coinpage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long join_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String tag;

    public static final class Builder extends Message.Builder<ActivityInfo, Builder> {
        private int _activity_type_value;
        private int _banner_type_value;
        public String activity_name;
        public ActivityType activity_type;
        public BannerType banner_type;
        public String banner_url;
        public String button_txt;
        public String color;
        public String game_id;
        public String icon_coin_banner;
        public boolean icon_coin_banner_is_svga;
        public String icon_coinpage;
        public String icon_url;
        public int item_id;
        public long join_num;
        public String jump_url;
        public String tag;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._banner_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._activity_type_value = r1;
            return r1;
        }

        public Builder activity_name(String r1) {
            this.activity_name = r1;
            return this;
        }

        public Builder activity_type(ActivityType r2) {
            this.activity_type = r2;
            if (r2 == ActivityType.UNRECOGNIZED) goto L5;
            this._activity_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder banner_type(BannerType r2) {
            this.banner_type = r2;
            if (r2 == BannerType.UNRECOGNIZED) goto L5;
            this._banner_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder banner_url(String r1) {
            this.banner_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActivityInfo build() {
            return new ActivityInfo(this.game_id, this.activity_name, this.banner_type, this._banner_type_value, this.banner_url, this.jump_url, this.button_txt, Long.valueOf(this.join_num), this.tag, this.color, this.activity_type, this._activity_type_value, Integer.valueOf(this.item_id), this.icon_url, this.icon_coinpage, this.icon_coin_banner, Boolean.valueOf(this.icon_coin_banner_is_svga), super.buildUnknownFields());
        }

        public Builder button_txt(String r1) {
            this.button_txt = r1;
            return this;
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder icon_coin_banner(String r1) {
            this.icon_coin_banner = r1;
            return this;
        }

        public Builder icon_coin_banner_is_svga(Boolean r1) {
            this.icon_coin_banner_is_svga = r1.booleanValue();
            return this;
        }

        public Builder icon_coinpage(String r1) {
            this.icon_coinpage = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder item_id(Integer r1) {
            this.item_id = r1.intValue();
            return this;
        }

        public Builder join_num(Long r3) {
            this.join_num = r3.longValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder tag(String r1) {
            this.tag = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ActivityInfo> r0 = ProtoAdapter.newMessageAdapter(ActivityInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BANNER_TYPE = BannerType.Head;
        DEFAULT_JOIN_NUM = 0L;
        DEFAULT_ACTIVITY_TYPE = ActivityType.H5;
        DEFAULT_ITEM_ID = 0;
        DEFAULT_ICON_COIN_BANNER_IS_SVGA = Boolean.FALSE;
    }

    public ActivityInfo(String r20, String r21, BannerType r22, int r23, String r24, String r25, String r26, Long r27, String r28, String r29, ActivityType r30, int r31, Integer r32, String r33, String r34, String r35, Boolean r36) {
        this(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, ByteString.EMPTY);
    }

    public ActivityInfo(String r4, String r5, BannerType r6, int r7, String r8, String r9, String r10, Long r11, String r12, String r13, ActivityType r14, int r15, Integer r16, String r17, String r18, String r19, Boolean r20, ByteString r21) {
        super(ADAPTER, r21);
        this._banner_type_value = DEFAULT_BANNER_TYPE.getValue();
        DEFAULT_ACTIVITY_TYPE.getValue();
        this.game_id = r4;
        this.activity_name = r5;
        this.banner_type = r6;
        this._banner_type_value = r7;
        this.banner_url = r8;
        this.jump_url = r9;
        this.button_txt = r10;
        this.join_num = r11;
        this.tag = r12;
        this.color = r13;
        this.activity_type = r14;
        this._activity_type_value = r15;
        this.item_id = r16;
        this.icon_url = r17;
        this.icon_coinpage = r18;
        this.icon_coin_banner = r19;
        this.icon_coin_banner_is_svga = r20;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActivityInfo) == true) goto L8;
        return false;
    L8:
        ActivityInfo r6 = (ActivityInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L45;
        if (Internal.equals(this.activity_name, r6.activity_name) == false) goto L45;
        if (Internal.equals(this.banner_type, r6.banner_type) == false) goto L45;
        if (Internal.equals(Integer.valueOf(this._banner_type_value), Integer.valueOf(r6._banner_type_value)) == false) goto L45;
        if (Internal.equals(this.banner_url, r6.banner_url) == false) goto L45;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L45;
        if (Internal.equals(this.button_txt, r6.button_txt) == false) goto L45;
        if (Internal.equals(this.join_num, r6.join_num) == false) goto L45;
        if (Internal.equals(this.tag, r6.tag) == false) goto L45;
        if (Internal.equals(this.color, r6.color) == false) goto L45;
        if (Internal.equals(this.activity_type, r6.activity_type) == false) goto L45;
        if (Internal.equals(Integer.valueOf(this._activity_type_value), Integer.valueOf(r6._activity_type_value)) == false) goto L45;
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L45;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L45;
        if (Internal.equals(this.icon_coinpage, r6.icon_coinpage) == false) goto L45;
        if (Internal.equals(this.icon_coin_banner, r6.icon_coin_banner) == false) goto L45;
        if (Internal.equals(this.icon_coin_banner_is_svga, r6.icon_coin_banner_is_svga) == false) goto L45;
        return true;
    }

    public final int getActivity_typeValue() {
        return this._activity_type_value;
    }

    public final int getBanner_typeValue() {
        return this._banner_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.game_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.activity_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        BannerType r9 = this.banner_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._banner_type_value) * 37;
        String r12 = this.banner_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.jump_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.button_txt;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.join_num;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.tag;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.color;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        ActivityType r30 = this.activity_type;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (((r29 + r31) * 37) + this._activity_type_value) * 37;
        Integer r33 = this.item_id;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.icon_url;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.icon_coinpage;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.icon_coin_banner;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Boolean r45 = this.icon_coin_banner_is_svga;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = r44 + r3;
        this.hashCode = r46;
        return r46;
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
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
    L65:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.game_id = this.game_id;
        r0.activity_name = this.activity_name;
        r0.banner_type = this.banner_type;
        Builder.access$002(r0, this._banner_type_value);
        r0.banner_url = this.banner_url;
        r0.jump_url = this.jump_url;
        r0.button_txt = this.button_txt;
        r0.join_num = this.join_num.longValue();
        r0.tag = this.tag;
        r0.color = this.color;
        r0.activity_type = this.activity_type;
        Builder.access$102(r0, this._activity_type_value);
        r0.item_id = this.item_id.intValue();
        r0.icon_url = this.icon_url;
        r0.icon_coinpage = this.icon_coinpage;
        r0.icon_coin_banner = this.icon_coin_banner;
        r0.icon_coin_banner_is_svga = this.icon_coin_banner_is_svga.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
