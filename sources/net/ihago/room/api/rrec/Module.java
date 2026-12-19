package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.channel.srv.friendbcst.PublishedItem;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Module extends AndroidMessage<Module, Builder> {
    public static final ProtoAdapter<Module> ADAPTER = null;
    public static final Parcelable.Creator<Module> CREATOR = null;
    public static final String DEFAULT_BACKGROUND = "";
    public static final Integer DEFAULT_CAT_ID = null;
    public static final Integer DEFAULT_CHANNELNUM = null;
    public static final String DEFAULT_COVER = "";
    public static final String DEFAULT_DESCRIPTION = "";
    public static final String DEFAULT_EXT = "";
    public static final String DEFAULT_EXTRA_DATA = "";
    public static final Boolean DEFAULT_FILTER_COVER_CHANNEL = null;
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_ICON_MSG = "";
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_MAIN_TITLE = "";
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_POS = null;
    public static final Integer DEFAULT_SPECIAL_MODULE_TYPE = null;
    public static final Integer DEFAULT_STYLE = null;
    public static final String DEFAULT_SUB_TITLE = "";
    public static final Boolean DEFAULT_SUPPORT_CUSTOM = null;
    public static final String DEFAULT_TOKEN = "";
    public static final Integer DEFAULT_TOTAL_PLAYER_NUM = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String Description;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer cat_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> channelIcons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer channelNum;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 400)
    public final String extra_data;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean filter_cover_channel;

    @WireField(adapter = "net.ihago.room.api.rrec.GlobalLiveInfo#ADAPTER", tag = 100)
    public final GlobalLiveInfo global_live_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String icon_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 300)
    public final List<String> listen_together_icons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String main_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final List<String> party_master_icons;

    @WireField(adapter = "net.ihago.room.api.rrec.PartyMaster#ADAPTER", label = WireField.Label.REPEATED, tag = 30)
    public final List<PartyMaster> party_masters;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer pos;

    @WireField(adapter = "net.ihago.channel.srv.friendbcst.PublishedItem#ADAPTER", label = WireField.Label.REPEATED, tag = 150)
    public final List<PublishedItem> published_items;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<RoomTabItem> rooms;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 50)
    public final Integer special_module_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean support_custom;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 202)
    public final String token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Integer total_player_num;

    public static final class Builder extends Message.Builder<Module, Builder> {
        public String Description;
        public String background;
        public int cat_id;
        public List<String> channelIcons;
        public int channelNum;
        public String cover;
        public String ext;
        public String extra_data;
        public boolean filter_cover_channel;
        public GlobalLiveInfo global_live_info;
        public String icon;
        public String icon_msg;
        public long id;
        public String jump_url;
        public List<String> listen_together_icons;
        public String main_title;
        public String name;
        public List<String> party_master_icons;
        public List<PartyMaster> party_masters;
        public int pos;
        public List<PublishedItem> published_items;
        public List<RoomTabItem> rooms;
        public int special_module_type;
        public int style;
        public String sub_title;
        public boolean support_custom;
        public String token;
        public int total_player_num;

        public Builder() {
            this.rooms = Internal.newMutableList();
            this.channelIcons = Internal.newMutableList();
            this.party_masters = Internal.newMutableList();
            this.party_master_icons = Internal.newMutableList();
            this.published_items = Internal.newMutableList();
            this.listen_together_icons = Internal.newMutableList();
        }

        public Builder Description(String r1) {
            this.Description = r1;
            return this;
        }

        public Builder background(String r1) {
            this.background = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Module build() {
            return new Module(this, super.buildUnknownFields());
        }

        public Builder cat_id(Integer r1) {
            this.cat_id = r1.intValue();
            return this;
        }

        public Builder channelIcons(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.channelIcons = r1;
            return this;
        }

        public Builder channelNum(Integer r1) {
            this.channelNum = r1.intValue();
            return this;
        }

        public Builder cover(String r1) {
            this.cover = r1;
            return this;
        }

        public Builder ext(String r1) {
            this.ext = r1;
            return this;
        }

        public Builder extra_data(String r1) {
            this.extra_data = r1;
            return this;
        }

        public Builder filter_cover_channel(Boolean r1) {
            this.filter_cover_channel = r1.booleanValue();
            return this;
        }

        public Builder global_live_info(GlobalLiveInfo r1) {
            this.global_live_info = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder icon_msg(String r1) {
            this.icon_msg = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder listen_together_icons(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.listen_together_icons = r1;
            return this;
        }

        public Builder main_title(String r1) {
            this.main_title = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder party_master_icons(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.party_master_icons = r1;
            return this;
        }

        public Builder party_masters(List<PartyMaster> r1) {
            Internal.checkElementsNotNull(r1);
            this.party_masters = r1;
            return this;
        }

        public Builder pos(Integer r1) {
            this.pos = r1.intValue();
            return this;
        }

        public Builder published_items(List<PublishedItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.published_items = r1;
            return this;
        }

        public Builder rooms(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.rooms = r1;
            return this;
        }

        public Builder special_module_type(Integer r1) {
            this.special_module_type = r1.intValue();
            return this;
        }

        public Builder style(Integer r1) {
            this.style = r1.intValue();
            return this;
        }

        public Builder sub_title(String r1) {
            this.sub_title = r1;
            return this;
        }

        public Builder support_custom(Boolean r1) {
            this.support_custom = r1.booleanValue();
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder total_player_num(Integer r1) {
            this.total_player_num = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Module> r0 = ProtoAdapter.newMessageAdapter(Module.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_POS = 0;
        DEFAULT_STYLE = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_SUPPORT_CUSTOM = r1;
        DEFAULT_CAT_ID = 0;
        DEFAULT_CHANNELNUM = 0;
        DEFAULT_FILTER_COVER_CHANNEL = r1;
        DEFAULT_TOTAL_PLAYER_NUM = 0;
        DEFAULT_SPECIAL_MODULE_TYPE = 0;
    }

    public Module(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = Long.valueOf(r3.id);
        this.name = r3.name;
        this.background = r3.background;
        this.icon = r3.icon;
        this.pos = Integer.valueOf(r3.pos);
        this.style = Integer.valueOf(r3.style);
        this.rooms = Internal.immutableCopyOf("rooms", r3.rooms);
        this.support_custom = Boolean.valueOf(r3.support_custom);
        this.cat_id = Integer.valueOf(r3.cat_id);
        this.channelNum = Integer.valueOf(r3.channelNum);
        this.channelIcons = Internal.immutableCopyOf("channelIcons", r3.channelIcons);
        this.Description = r3.Description;
        this.filter_cover_channel = Boolean.valueOf(r3.filter_cover_channel);
        this.cover = r3.cover;
        this.icon_msg = r3.icon_msg;
        this.main_title = r3.main_title;
        this.sub_title = r3.sub_title;
        this.ext = r3.ext;
        this.total_player_num = Integer.valueOf(r3.total_player_num);
        this.jump_url = r3.jump_url;
        this.party_masters = Internal.immutableCopyOf("party_masters", r3.party_masters);
        this.party_master_icons = Internal.immutableCopyOf("party_master_icons", r3.party_master_icons);
        this.special_module_type = Integer.valueOf(r3.special_module_type);
        this.global_live_info = r3.global_live_info;
        this.published_items = Internal.immutableCopyOf("published_items", r3.published_items);
        this.token = r3.token;
        this.listen_together_icons = Internal.immutableCopyOf("listen_together_icons", r3.listen_together_icons);
        this.extra_data = r3.extra_data;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Module) == true) goto L8;
        return false;
    L8:
        Module r6 = (Module) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L67:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L67;
        if (Internal.equals(this.name, r6.name) == false) goto L67;
        if (Internal.equals(this.background, r6.background) == false) goto L67;
        if (Internal.equals(this.icon, r6.icon) == false) goto L67;
        if (Internal.equals(this.pos, r6.pos) == false) goto L67;
        if (Internal.equals(this.style, r6.style) == false) goto L67;
        if (this.rooms.equals(r6.rooms) == false) goto L67;
        if (Internal.equals(this.support_custom, r6.support_custom) == false) goto L67;
        if (Internal.equals(this.cat_id, r6.cat_id) == false) goto L67;
        if (Internal.equals(this.channelNum, r6.channelNum) == false) goto L67;
        if (this.channelIcons.equals(r6.channelIcons) == false) goto L67;
        if (Internal.equals(this.Description, r6.Description) == false) goto L67;
        if (Internal.equals(this.filter_cover_channel, r6.filter_cover_channel) == false) goto L67;
        if (Internal.equals(this.cover, r6.cover) == false) goto L67;
        if (Internal.equals(this.icon_msg, r6.icon_msg) == false) goto L67;
        if (Internal.equals(this.main_title, r6.main_title) == false) goto L67;
        if (Internal.equals(this.sub_title, r6.sub_title) == false) goto L67;
        if (Internal.equals(this.ext, r6.ext) == false) goto L67;
        if (Internal.equals(this.total_player_num, r6.total_player_num) == false) goto L67;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L67;
        if (this.party_masters.equals(r6.party_masters) == false) goto L67;
        if (this.party_master_icons.equals(r6.party_master_icons) == false) goto L67;
        if (Internal.equals(this.special_module_type, r6.special_module_type) == false) goto L67;
        if (Internal.equals(this.global_live_info, r6.global_live_info) == false) goto L67;
        if (this.published_items.equals(r6.published_items) == false) goto L67;
        if (Internal.equals(this.token, r6.token) == false) goto L67;
        if (this.listen_together_icons.equals(r6.listen_together_icons) == false) goto L67;
        if (Internal.equals(this.extra_data, r6.extra_data) == false) goto L67;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L93;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.background;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.pos;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.style;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.rooms.hashCode()) * 37;
        Boolean r21 = this.support_custom;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.cat_id;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.channelNum;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this.channelIcons.hashCode()) * 37;
        String r30 = this.Description;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.filter_cover_channel;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.cover;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.icon_msg;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.main_title;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.sub_title;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.ext;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Integer r51 = this.total_player_num;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        String r54 = this.jump_url;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (((((r53 + r55) * 37) + this.party_masters.hashCode()) * 37) + this.party_master_icons.hashCode()) * 37;
        Integer r57 = this.special_module_type;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        GlobalLiveInfo r60 = this.global_live_info;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (((r59 + r61) * 37) + this.published_items.hashCode()) * 37;
        String r63 = this.token;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (((r62 + r64) * 37) + this.listen_together_icons.hashCode()) * 37;
        String r66 = this.extra_data;
        if (r66 == null) goto L91;
        r3 = r66.hashCode();
    L91:
        int r67 = r65 + r3;
        this.hashCode = r67;
        return r67;
    L87:
        r64 = 0;
        goto L88
    L83:
        r61 = 0;
        goto L84
    L79:
        r58 = 0;
        goto L80
    L75:
        r55 = 0;
        goto L76
    L71:
        r52 = 0;
        goto L72
    L67:
        r49 = 0;
        goto L68
    L63:
        r46 = 0;
        goto L64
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
    L93:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.longValue();
        r0.name = this.name;
        r0.background = this.background;
        r0.icon = this.icon;
        r0.pos = this.pos.intValue();
        r0.style = this.style.intValue();
        r0.rooms = Internal.copyOf(this.rooms);
        r0.support_custom = this.support_custom.booleanValue();
        r0.cat_id = this.cat_id.intValue();
        r0.channelNum = this.channelNum.intValue();
        r0.channelIcons = Internal.copyOf(this.channelIcons);
        r0.Description = this.Description;
        r0.filter_cover_channel = this.filter_cover_channel.booleanValue();
        r0.cover = this.cover;
        r0.icon_msg = this.icon_msg;
        r0.main_title = this.main_title;
        r0.sub_title = this.sub_title;
        r0.ext = this.ext;
        r0.total_player_num = this.total_player_num.intValue();
        r0.jump_url = this.jump_url;
        r0.party_masters = Internal.copyOf(this.party_masters);
        r0.party_master_icons = Internal.copyOf(this.party_master_icons);
        r0.special_module_type = this.special_module_type.intValue();
        r0.global_live_info = this.global_live_info;
        r0.published_items = Internal.copyOf(this.published_items);
        r0.token = this.token;
        r0.listen_together_icons = Internal.copyOf(this.listen_together_icons);
        r0.extra_data = this.extra_data;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
