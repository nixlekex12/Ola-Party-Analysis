package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Tab extends AndroidMessage<Tab, Builder> {
    public static final ProtoAdapter<Tab> ADAPTER = null;
    public static final Parcelable.Creator<Tab> CREATOR = null;
    public static final Integer DEFAULT_CAT_ID = null;
    public static final String DEFAULT_COLOR = "";
    public static final String DEFAULT_DEFAULT_COUNTRY_CODE = "";
    public static final String DEFAULT_DEFAULT_ICON = "";
    public static final String DEFAULT_END_COLOR = "";
    public static final Boolean DEFAULT_GLOBAL_TAB = null;
    public static final Boolean DEFAULT_HAS_MORE = null;
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_ID = null;
    public static final Boolean DEFAULT_IS_DEFAULT = null;
    public static final Long DEFAULT_MIN_CHANNEL_COUNT = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_OFFSET = null;
    public static final Integer DEFAULT_POS = null;
    public static final Integer DEFAULT_ROOM_STYLE = null;
    public static final String DEFAULT_TOKEN = "";
    public static final Integer DEFAULT_TOP_TAB_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 21)
    public final List<String> all_country;

    @WireField(adapter = "net.ihago.room.api.rrec.Banner#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<Banner> banners;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer cat_id;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomTabItem> channels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 220)
    public final String default_country_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 222)
    public final String default_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String end_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 223)
    public final List<String> folded_country_code;

    @WireField(adapter = "net.ihago.room.api.rrec.FollowNnoticeModule#ADAPTER", tag = 15)
    public final FollowNnoticeModule follow;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 20)
    public final List<String> game_ids;

    @WireField(adapter = "net.ihago.room.api.rrec.GangupTeamHall#ADAPTER", tag = 225)
    public final GangupTeamHall gangup_team_hall;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 221)
    public final Boolean global_tab;

    @WireField(adapter = "net.ihago.room.api.rrec.V5GlobalTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 300)
    public final List<V5GlobalTabItem> global_tab_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 201)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_default;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long min_channel_count;

    @WireField(adapter = "net.ihago.room.api.rrec.Module#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<Module> modules;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = CrashConfig.DEFAULT_MAX_NO_OF_LINES)
    public final Long offset;

    @WireField(adapter = "net.ihago.room.api.rrec.OtherAppModule#ADAPTER", tag = 16)
    public final OtherAppModule other_app;

    @WireField(adapter = "net.ihago.room.api.rrec.PlaceHolderModule#ADAPTER", tag = 17)
    public final PlaceHolderModule place_holder;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer pos;

    @WireField(adapter = "net.ihago.room.api.rrec.QuickJoinModule#ADAPTER", tag = 14)
    public final QuickJoinModule quick_join;

    @WireField(adapter = "net.ihago.room.api.rrec.RankModule#ADAPTER", tag = 13)
    public final RankModule rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 224)
    public final Integer room_style;

    @WireField(adapter = "net.ihago.room.api.rrec.StoryTabAggregateEntrance#ADAPTER", label = WireField.Label.REPEATED, tag = 240)
    public final List<StoryTabAggregateEntrance> story_arr_entrances;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 202)
    public final String token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Integer top_tab_type;

    @WireField(adapter = "net.ihago.room.api.rrec.WeMeetDiversionModule#ADAPTER", tag = 18)
    public final WeMeetDiversionModule we_meet_diversion;

    public static final class Builder extends Message.Builder<Tab, Builder> {
        public List<String> all_country;
        public List<Banner> banners;
        public int cat_id;
        public List<RoomTabItem> channels;
        public String color;
        public String default_country_code;
        public String default_icon;
        public String end_color;
        public List<String> folded_country_code;
        public FollowNnoticeModule follow;
        public List<String> game_ids;
        public GangupTeamHall gangup_team_hall;
        public boolean global_tab;
        public List<V5GlobalTabItem> global_tab_seconds;
        public boolean has_more;
        public String icon;
        public long id;
        public boolean is_default;
        public long min_channel_count;
        public List<Module> modules;
        public String name;
        public long offset;
        public OtherAppModule other_app;
        public PlaceHolderModule place_holder;
        public int pos;
        public QuickJoinModule quick_join;
        public RankModule rank;
        public int room_style;
        public List<StoryTabAggregateEntrance> story_arr_entrances;
        public String token;
        public int top_tab_type;
        public WeMeetDiversionModule we_meet_diversion;

        public Builder() {
            this.channels = Internal.newMutableList();
            this.modules = Internal.newMutableList();
            this.banners = Internal.newMutableList();
            this.game_ids = Internal.newMutableList();
            this.all_country = Internal.newMutableList();
            this.folded_country_code = Internal.newMutableList();
            this.story_arr_entrances = Internal.newMutableList();
            this.global_tab_seconds = Internal.newMutableList();
        }

        public Builder all_country(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.all_country = r1;
            return this;
        }

        public Builder banners(List<Banner> r1) {
            Internal.checkElementsNotNull(r1);
            this.banners = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Tab build() {
            return new Tab(this, super.buildUnknownFields());
        }

        public Builder cat_id(Integer r1) {
            this.cat_id = r1.intValue();
            return this;
        }

        public Builder channels(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
            return this;
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder default_country_code(String r1) {
            this.default_country_code = r1;
            return this;
        }

        public Builder default_icon(String r1) {
            this.default_icon = r1;
            return this;
        }

        public Builder end_color(String r1) {
            this.end_color = r1;
            return this;
        }

        public Builder folded_country_code(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.folded_country_code = r1;
            return this;
        }

        public Builder follow(FollowNnoticeModule r1) {
            this.follow = r1;
            return this;
        }

        public Builder game_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_ids = r1;
            return this;
        }

        public Builder gangup_team_hall(GangupTeamHall r1) {
            this.gangup_team_hall = r1;
            return this;
        }

        public Builder global_tab(Boolean r1) {
            this.global_tab = r1.booleanValue();
            return this;
        }

        public Builder global_tab_seconds(List<V5GlobalTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.global_tab_seconds = r1;
            return this;
        }

        public Builder has_more(Boolean r1) {
            this.has_more = r1.booleanValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder is_default(Boolean r1) {
            this.is_default = r1.booleanValue();
            return this;
        }

        public Builder min_channel_count(Long r3) {
            this.min_channel_count = r3.longValue();
            return this;
        }

        public Builder modules(List<Module> r1) {
            Internal.checkElementsNotNull(r1);
            this.modules = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder offset(Long r3) {
            this.offset = r3.longValue();
            return this;
        }

        public Builder other_app(OtherAppModule r1) {
            this.other_app = r1;
            return this;
        }

        public Builder place_holder(PlaceHolderModule r1) {
            this.place_holder = r1;
            return this;
        }

        public Builder pos(Integer r1) {
            this.pos = r1.intValue();
            return this;
        }

        public Builder quick_join(QuickJoinModule r1) {
            this.quick_join = r1;
            return this;
        }

        public Builder rank(RankModule r1) {
            this.rank = r1;
            return this;
        }

        public Builder room_style(Integer r1) {
            this.room_style = r1.intValue();
            return this;
        }

        public Builder story_arr_entrances(List<StoryTabAggregateEntrance> r1) {
            Internal.checkElementsNotNull(r1);
            this.story_arr_entrances = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder top_tab_type(Integer r1) {
            this.top_tab_type = r1.intValue();
            return this;
        }

        public Builder we_meet_diversion(WeMeetDiversionModule r1) {
            this.we_meet_diversion = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Tab> r0 = ProtoAdapter.newMessageAdapter(Tab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_POS = 0;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_IS_DEFAULT = r2;
        DEFAULT_MIN_CHANNEL_COUNT = 0L;
        DEFAULT_CAT_ID = 0;
        DEFAULT_TOP_TAB_TYPE = 0;
        DEFAULT_OFFSET = 0L;
        DEFAULT_HAS_MORE = r2;
        DEFAULT_GLOBAL_TAB = r2;
        DEFAULT_ROOM_STYLE = 0;
    }

    public Tab(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = Long.valueOf(r3.id);
        this.name = r3.name;
        this.icon = r3.icon;
        this.pos = Integer.valueOf(r3.pos);
        this.is_default = Boolean.valueOf(r3.is_default);
        this.color = r3.color;
        this.end_color = r3.end_color;
        this.min_channel_count = Long.valueOf(r3.min_channel_count);
        this.cat_id = Integer.valueOf(r3.cat_id);
        this.channels = Internal.immutableCopyOf("channels", r3.channels);
        this.modules = Internal.immutableCopyOf("modules", r3.modules);
        this.banners = Internal.immutableCopyOf("banners", r3.banners);
        this.rank = r3.rank;
        this.quick_join = r3.quick_join;
        this.follow = r3.follow;
        this.other_app = r3.other_app;
        this.place_holder = r3.place_holder;
        this.we_meet_diversion = r3.we_meet_diversion;
        this.game_ids = Internal.immutableCopyOf("game_ids", r3.game_ids);
        this.all_country = Internal.immutableCopyOf("all_country", r3.all_country);
        this.top_tab_type = Integer.valueOf(r3.top_tab_type);
        this.offset = Long.valueOf(r3.offset);
        this.has_more = Boolean.valueOf(r3.has_more);
        this.token = r3.token;
        this.default_country_code = r3.default_country_code;
        this.global_tab = Boolean.valueOf(r3.global_tab);
        this.default_icon = r3.default_icon;
        this.folded_country_code = Internal.immutableCopyOf("folded_country_code", r3.folded_country_code);
        this.room_style = Integer.valueOf(r3.room_style);
        this.gangup_team_hall = r3.gangup_team_hall;
        this.story_arr_entrances = Internal.immutableCopyOf("story_arr_entrances", r3.story_arr_entrances);
        this.global_tab_seconds = Internal.immutableCopyOf("global_tab_seconds", r3.global_tab_seconds);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Tab) == true) goto L8;
        return false;
    L8:
        Tab r6 = (Tab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L75:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L75;
        if (Internal.equals(this.name, r6.name) == false) goto L75;
        if (Internal.equals(this.icon, r6.icon) == false) goto L75;
        if (Internal.equals(this.pos, r6.pos) == false) goto L75;
        if (Internal.equals(this.is_default, r6.is_default) == false) goto L75;
        if (Internal.equals(this.color, r6.color) == false) goto L75;
        if (Internal.equals(this.end_color, r6.end_color) == false) goto L75;
        if (Internal.equals(this.min_channel_count, r6.min_channel_count) == false) goto L75;
        if (Internal.equals(this.cat_id, r6.cat_id) == false) goto L75;
        if (this.channels.equals(r6.channels) == false) goto L75;
        if (this.modules.equals(r6.modules) == false) goto L75;
        if (this.banners.equals(r6.banners) == false) goto L75;
        if (Internal.equals(this.rank, r6.rank) == false) goto L75;
        if (Internal.equals(this.quick_join, r6.quick_join) == false) goto L75;
        if (Internal.equals(this.follow, r6.follow) == false) goto L75;
        if (Internal.equals(this.other_app, r6.other_app) == false) goto L75;
        if (Internal.equals(this.place_holder, r6.place_holder) == false) goto L75;
        if (Internal.equals(this.we_meet_diversion, r6.we_meet_diversion) == false) goto L75;
        if (this.game_ids.equals(r6.game_ids) == false) goto L75;
        if (this.all_country.equals(r6.all_country) == false) goto L75;
        if (Internal.equals(this.top_tab_type, r6.top_tab_type) == false) goto L75;
        if (Internal.equals(this.offset, r6.offset) == false) goto L75;
        if (Internal.equals(this.has_more, r6.has_more) == false) goto L75;
        if (Internal.equals(this.token, r6.token) == false) goto L75;
        if (Internal.equals(this.default_country_code, r6.default_country_code) == false) goto L75;
        if (Internal.equals(this.global_tab, r6.global_tab) == false) goto L75;
        if (Internal.equals(this.default_icon, r6.default_icon) == false) goto L75;
        if (this.folded_country_code.equals(r6.folded_country_code) == false) goto L75;
        if (Internal.equals(this.room_style, r6.room_style) == false) goto L75;
        if (Internal.equals(this.gangup_team_hall, r6.gangup_team_hall) == false) goto L75;
        if (this.story_arr_entrances.equals(r6.story_arr_entrances) == false) goto L75;
        if (this.global_tab_seconds.equals(r6.global_tab_seconds) == false) goto L75;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L101;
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
        String r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.pos;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_default;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.color;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.end_color;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.min_channel_count;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.cat_id;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((((((r26 + r28) * 37) + this.channels.hashCode()) * 37) + this.modules.hashCode()) * 37) + this.banners.hashCode()) * 37;
        RankModule r30 = this.rank;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        QuickJoinModule r33 = this.quick_join;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        FollowNnoticeModule r36 = this.follow;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        OtherAppModule r39 = this.other_app;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        PlaceHolderModule r42 = this.place_holder;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        WeMeetDiversionModule r45 = this.we_meet_diversion;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (((((r44 + r46) * 37) + this.game_ids.hashCode()) * 37) + this.all_country.hashCode()) * 37;
        Integer r48 = this.top_tab_type;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Long r51 = this.offset;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Boolean r54 = this.has_more;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        String r57 = this.token;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        String r60 = this.default_country_code;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Boolean r63 = this.global_tab;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        String r66 = this.default_icon;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (((r65 + r67) * 37) + this.folded_country_code.hashCode()) * 37;
        Integer r69 = this.room_style;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        GangupTeamHall r72 = this.gangup_team_hall;
        if (r72 == null) goto L99;
        r3 = r72.hashCode();
    L99:
        int r73 = ((((r71 + r3) * 37) + this.story_arr_entrances.hashCode()) * 37) + this.global_tab_seconds.hashCode();
        this.hashCode = r73;
        return r73;
    L95:
        r70 = 0;
        goto L96
    L91:
        r67 = 0;
        goto L92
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
    L101:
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
        r0.icon = this.icon;
        r0.pos = this.pos.intValue();
        r0.is_default = this.is_default.booleanValue();
        r0.color = this.color;
        r0.end_color = this.end_color;
        r0.min_channel_count = this.min_channel_count.longValue();
        r0.cat_id = this.cat_id.intValue();
        r0.channels = Internal.copyOf(this.channels);
        r0.modules = Internal.copyOf(this.modules);
        r0.banners = Internal.copyOf(this.banners);
        r0.rank = this.rank;
        r0.quick_join = this.quick_join;
        r0.follow = this.follow;
        r0.other_app = this.other_app;
        r0.place_holder = this.place_holder;
        r0.we_meet_diversion = this.we_meet_diversion;
        r0.game_ids = Internal.copyOf(this.game_ids);
        r0.all_country = Internal.copyOf(this.all_country);
        r0.top_tab_type = this.top_tab_type.intValue();
        r0.offset = this.offset.longValue();
        r0.has_more = this.has_more.booleanValue();
        r0.token = this.token;
        r0.default_country_code = this.default_country_code;
        r0.global_tab = this.global_tab.booleanValue();
        r0.default_icon = this.default_icon;
        r0.folded_country_code = Internal.copyOf(this.folded_country_code);
        r0.room_style = this.room_style.intValue();
        r0.gangup_team_hall = this.gangup_team_hall;
        r0.story_arr_entrances = Internal.copyOf(this.story_arr_entrances);
        r0.global_tab_seconds = Internal.copyOf(this.global_tab_seconds);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
