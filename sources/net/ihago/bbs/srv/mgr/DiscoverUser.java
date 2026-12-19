package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class DiscoverUser extends AndroidMessage<DiscoverUser, Builder> {
    public static final ProtoAdapter<DiscoverUser> ADAPTER = null;
    public static final Parcelable.Creator<DiscoverUser> CREATOR = null;
    public static final String DEFAULT_DISTANCE = "";
    public static final Long DEFAULT_GROUP_STYLE = null;
    public static final Long DEFAULT_OFFLINE_AT = null;
    public static final Boolean DEFAULT_ONLINE = null;
    public static final String DEFAULT_REASON = "";
    public static final Long DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.Channel#ADAPTER", tag = 5)
    public final Channel channel;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.ChannelAct#ADAPTER", tag = 11)
    public final ChannelAct channel_act;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String distance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.GameInfo#ADAPTER", tag = 6)
    public final GameInfo game;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long group_style;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.AlbumInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<AlbumInfo> list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long offline_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean online;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long type;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user;

    public static final class Builder extends Message.Builder<DiscoverUser, Builder> {
        public Channel channel;
        public ChannelAct channel_act;
        public String distance;
        public GameInfo game;
        public long group_style;
        public List<AlbumInfo> list;
        public long offline_at;
        public boolean online;
        public String reason;
        public long type;
        public UserInfo user;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DiscoverUser build() {
            return new DiscoverUser(this.user, this.list, this.reason, this.distance, this.channel, this.game, Long.valueOf(this.type), Boolean.valueOf(this.online), Long.valueOf(this.offline_at), Long.valueOf(this.group_style), this.channel_act, super.buildUnknownFields());
        }

        public Builder channel(Channel r1) {
            this.channel = r1;
            return this;
        }

        public Builder channel_act(ChannelAct r1) {
            this.channel_act = r1;
            return this;
        }

        public Builder distance(String r1) {
            this.distance = r1;
            return this;
        }

        public Builder game(GameInfo r1) {
            this.game = r1;
            return this;
        }

        public Builder group_style(Long r3) {
            this.group_style = r3.longValue();
            return this;
        }

        public Builder list(List<AlbumInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder offline_at(Long r3) {
            this.offline_at = r3.longValue();
            return this;
        }

        public Builder online(Boolean r1) {
            this.online = r1.booleanValue();
            return this;
        }

        public Builder reason(String r1) {
            this.reason = r1;
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<DiscoverUser> r0 = ProtoAdapter.newMessageAdapter(DiscoverUser.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0L;
        DEFAULT_ONLINE = Boolean.FALSE;
        DEFAULT_OFFLINE_AT = 0L;
        DEFAULT_GROUP_STYLE = 0L;
    }

    public DiscoverUser(UserInfo r14, List<AlbumInfo> r15, String r16, String r17, Channel r18, GameInfo r19, Long r20, Boolean r21, Long r22, Long r23, ChannelAct r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public DiscoverUser(UserInfo r2, List<AlbumInfo> r3, String r4, String r5, Channel r6, GameInfo r7, Long r8, Boolean r9, Long r10, Long r11, ChannelAct r12, ByteString r13) {
        super(ADAPTER, r13);
        this.user = r2;
        this.list = Internal.immutableCopyOf("list", r3);
        this.reason = r4;
        this.distance = r5;
        this.channel = r6;
        this.game = r7;
        this.type = r8;
        this.online = r9;
        this.offline_at = r10;
        this.group_style = r11;
        this.channel_act = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DiscoverUser) == true) goto L8;
        return false;
    L8:
        DiscoverUser r6 = (DiscoverUser) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L33;
        if (this.list.equals(r6.list) == false) goto L33;
        if (Internal.equals(this.reason, r6.reason) == false) goto L33;
        if (Internal.equals(this.distance, r6.distance) == false) goto L33;
        if (Internal.equals(this.channel, r6.channel) == false) goto L33;
        if (Internal.equals(this.game, r6.game) == false) goto L33;
        if (Internal.equals(this.type, r6.type) == false) goto L33;
        if (Internal.equals(this.online, r6.online) == false) goto L33;
        if (Internal.equals(this.offline_at, r6.offline_at) == false) goto L33;
        if (Internal.equals(this.group_style, r6.group_style) == false) goto L33;
        if (Internal.equals(this.channel_act, r6.channel_act) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.list.hashCode()) * 37;
        String r6 = this.reason;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.distance;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Channel r12 = this.channel;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GameInfo r15 = this.game;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.online;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.offline_at;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.group_style;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        ChannelAct r30 = this.channel_act;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.user = this.user;
        r0.list = Internal.copyOf(this.list);
        r0.reason = this.reason;
        r0.distance = this.distance;
        r0.channel = this.channel;
        r0.game = this.game;
        r0.type = this.type.longValue();
        r0.online = this.online.booleanValue();
        r0.offline_at = this.offline_at.longValue();
        r0.group_style = this.group_style.longValue();
        r0.channel_act = this.channel_act;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
