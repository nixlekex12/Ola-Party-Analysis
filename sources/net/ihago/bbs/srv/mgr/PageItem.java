package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
import pageitem.Banner;

/* JADX INFO: loaded from: classes10.dex */
public final class PageItem extends AndroidMessage<PageItem, Builder> {
    public static final ProtoAdapter<PageItem> ADAPTER = null;
    public static final Parcelable.Creator<PageItem> CREATOR = null;
    public static final Long DEFAULT_MISC = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "pageitem.Banner#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<Banner> banner;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.ChannelAct#ADAPTER", tag = 35)
    public final ChannelAct channel_act;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.ChannelTab#ADAPTER", tag = 11)
    public final ChannelTab channel_tab;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.CityTab#ADAPTER", tag = 16)
    public final CityTab city_tab;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.DiscoverPeopleTab#ADAPTER", tag = 15)
    public final DiscoverPeopleTab discover_people_tab;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.FollowCard#ADAPTER", tag = 36)
    public final FollowCard follow_card;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.FollowCreateChannel#ADAPTER", tag = 37)
    public final FollowCreateChannel follow_create_channel;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.FollowJoinChannel#ADAPTER", tag = 38)
    public final FollowJoinChannel follow_join_channel;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.GameTab#ADAPTER", tag = 17)
    public final GameTab game_tab;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.GroupInfo#ADAPTER", tag = 20)
    public final GroupInfo group;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.HagoTvTab#ADAPTER", label = WireField.Label.REPEATED, tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final List<HagoTvTab> hago_tv_tabs;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.LiveTab#ADAPTER", tag = 30)
    public final LiveTab live_tab;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long misc;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.NewUserTab#ADAPTER", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final NewUserTab new_user_tab;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", tag = 10)
    public final PostInfo post;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.ReccUserTab#ADAPTER", tag = 18)
    public final ReccUserTab recc_user_tab;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.TagTab#ADAPTER", tag = 12)
    public final TagTab tag_tab;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.WemeetTab#ADAPTER", tag = 14)
    public final WemeetTab wemeet_tab;

    public static final class Builder extends Message.Builder<PageItem, Builder> {
        public List<Banner> banner;
        public ChannelAct channel_act;
        public ChannelTab channel_tab;
        public CityTab city_tab;
        public DiscoverPeopleTab discover_people_tab;
        public FollowCard follow_card;
        public FollowCreateChannel follow_create_channel;
        public FollowJoinChannel follow_join_channel;
        public GameTab game_tab;
        public GroupInfo group;
        public List<HagoTvTab> hago_tv_tabs;
        public LiveTab live_tab;
        public long misc;
        public NewUserTab new_user_tab;
        public PostInfo post;
        public ReccUserTab recc_user_tab;
        public TagTab tag_tab;
        public int type;
        public WemeetTab wemeet_tab;

        public Builder() {
            this.banner = Internal.newMutableList();
            this.hago_tv_tabs = Internal.newMutableList();
        }

        public Builder banner(List<Banner> r1) {
            Internal.checkElementsNotNull(r1);
            this.banner = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PageItem build() {
            return new PageItem(this, super.buildUnknownFields());
        }

        public Builder channel_act(ChannelAct r1) {
            this.channel_act = r1;
            return this;
        }

        public Builder channel_tab(ChannelTab r1) {
            this.channel_tab = r1;
            return this;
        }

        public Builder city_tab(CityTab r1) {
            this.city_tab = r1;
            return this;
        }

        public Builder discover_people_tab(DiscoverPeopleTab r1) {
            this.discover_people_tab = r1;
            return this;
        }

        public Builder follow_card(FollowCard r1) {
            this.follow_card = r1;
            return this;
        }

        public Builder follow_create_channel(FollowCreateChannel r1) {
            this.follow_create_channel = r1;
            return this;
        }

        public Builder follow_join_channel(FollowJoinChannel r1) {
            this.follow_join_channel = r1;
            return this;
        }

        public Builder game_tab(GameTab r1) {
            this.game_tab = r1;
            return this;
        }

        public Builder group(GroupInfo r1) {
            this.group = r1;
            return this;
        }

        public Builder hago_tv_tabs(List<HagoTvTab> r1) {
            Internal.checkElementsNotNull(r1);
            this.hago_tv_tabs = r1;
            return this;
        }

        public Builder live_tab(LiveTab r1) {
            this.live_tab = r1;
            return this;
        }

        public Builder misc(Long r3) {
            this.misc = r3.longValue();
            return this;
        }

        public Builder new_user_tab(NewUserTab r1) {
            this.new_user_tab = r1;
            return this;
        }

        public Builder post(PostInfo r1) {
            this.post = r1;
            return this;
        }

        public Builder recc_user_tab(ReccUserTab r1) {
            this.recc_user_tab = r1;
            return this;
        }

        public Builder tag_tab(TagTab r1) {
            this.tag_tab = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder wemeet_tab(WemeetTab r1) {
            this.wemeet_tab = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PageItem> r0 = ProtoAdapter.newMessageAdapter(PageItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_MISC = 0L;
    }

    public PageItem(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.type = Integer.valueOf(r3.type);
        this.misc = Long.valueOf(r3.misc);
        this.post = r3.post;
        this.channel_tab = r3.channel_tab;
        this.tag_tab = r3.tag_tab;
        this.banner = Internal.immutableCopyOf("banner", r3.banner);
        this.wemeet_tab = r3.wemeet_tab;
        this.discover_people_tab = r3.discover_people_tab;
        this.city_tab = r3.city_tab;
        this.game_tab = r3.game_tab;
        this.recc_user_tab = r3.recc_user_tab;
        this.new_user_tab = r3.new_user_tab;
        this.group = r3.group;
        this.hago_tv_tabs = Internal.immutableCopyOf("hago_tv_tabs", r3.hago_tv_tabs);
        this.live_tab = r3.live_tab;
        this.channel_act = r3.channel_act;
        this.follow_card = r3.follow_card;
        this.follow_create_channel = r3.follow_create_channel;
        this.follow_join_channel = r3.follow_join_channel;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PageItem) == true) goto L8;
        return false;
    L8:
        PageItem r6 = (PageItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L49:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L49;
        if (Internal.equals(this.misc, r6.misc) == false) goto L49;
        if (Internal.equals(this.post, r6.post) == false) goto L49;
        if (Internal.equals(this.channel_tab, r6.channel_tab) == false) goto L49;
        if (Internal.equals(this.tag_tab, r6.tag_tab) == false) goto L49;
        if (this.banner.equals(r6.banner) == false) goto L49;
        if (Internal.equals(this.wemeet_tab, r6.wemeet_tab) == false) goto L49;
        if (Internal.equals(this.discover_people_tab, r6.discover_people_tab) == false) goto L49;
        if (Internal.equals(this.city_tab, r6.city_tab) == false) goto L49;
        if (Internal.equals(this.game_tab, r6.game_tab) == false) goto L49;
        if (Internal.equals(this.recc_user_tab, r6.recc_user_tab) == false) goto L49;
        if (Internal.equals(this.new_user_tab, r6.new_user_tab) == false) goto L49;
        if (Internal.equals(this.group, r6.group) == false) goto L49;
        if (this.hago_tv_tabs.equals(r6.hago_tv_tabs) == false) goto L49;
        if (Internal.equals(this.live_tab, r6.live_tab) == false) goto L49;
        if (Internal.equals(this.channel_act, r6.channel_act) == false) goto L49;
        if (Internal.equals(this.follow_card, r6.follow_card) == false) goto L49;
        if (Internal.equals(this.follow_create_channel, r6.follow_create_channel) == false) goto L49;
        if (Internal.equals(this.follow_join_channel, r6.follow_join_channel) == false) goto L49;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L73;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.misc;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        PostInfo r9 = this.post;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ChannelTab r12 = this.channel_tab;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        TagTab r15 = this.tag_tab;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.banner.hashCode()) * 37;
        WemeetTab r18 = this.wemeet_tab;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        DiscoverPeopleTab r21 = this.discover_people_tab;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        CityTab r24 = this.city_tab;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        GameTab r27 = this.game_tab;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        ReccUserTab r30 = this.recc_user_tab;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        NewUserTab r33 = this.new_user_tab;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        GroupInfo r36 = this.group;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (((r35 + r37) * 37) + this.hago_tv_tabs.hashCode()) * 37;
        LiveTab r39 = this.live_tab;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        ChannelAct r42 = this.channel_act;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        FollowCard r45 = this.follow_card;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        FollowCreateChannel r48 = this.follow_create_channel;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        FollowJoinChannel r51 = this.follow_join_channel;
        if (r51 == null) goto L71;
        r3 = r51.hashCode();
    L71:
        int r52 = r50 + r3;
        this.hashCode = r52;
        return r52;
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
    L73:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type.intValue();
        r0.misc = this.misc.longValue();
        r0.post = this.post;
        r0.channel_tab = this.channel_tab;
        r0.tag_tab = this.tag_tab;
        r0.banner = Internal.copyOf(this.banner);
        r0.wemeet_tab = this.wemeet_tab;
        r0.discover_people_tab = this.discover_people_tab;
        r0.city_tab = this.city_tab;
        r0.game_tab = this.game_tab;
        r0.recc_user_tab = this.recc_user_tab;
        r0.new_user_tab = this.new_user_tab;
        r0.group = this.group;
        r0.hago_tv_tabs = Internal.copyOf(this.hago_tv_tabs);
        r0.live_tab = this.live_tab;
        r0.channel_act = this.channel_act;
        r0.follow_card = this.follow_card;
        r0.follow_create_channel = this.follow_create_channel;
        r0.follow_join_channel = this.follow_join_channel;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
