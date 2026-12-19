package net.ihago.base.srv.strategy;

import android.os.Parcelable;
import biz.UserInfo;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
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
    public static final String DEFAULT_CUR_CID = "";
    public static final Float DEFAULT_DISTANCE = null;
    public static final String DEFAULT_DISTANCE_STR = "";
    public static final Long DEFAULT_OFFLINE_AT = null;
    public static final Boolean DEFAULT_ONLINE = null;
    public static final String DEFAULT_REASON = "";
    public static final Float DEFAULT_SCORE = null;
    public static final Long DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.base.srv.strategy.ActInfo#ADAPTER", tag = 60)
    public final ActInfo act;

    @WireField(adapter = "net.ihago.base.srv.strategy.ChannelInfo#ADAPTER", tag = BuildConfig.VERSION_CODE)
    public final ChannelInfo channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String cur_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 4)
    public final Float distance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String distance_str;

    @WireField(adapter = "net.ihago.base.srv.strategy.GameInfo#ADAPTER", tag = 20)
    public final GameInfo game;

    @WireField(adapter = "net.ihago.base.srv.strategy.GroupInfo#ADAPTER", tag = 30)
    public final GroupInfo group;

    @WireField(adapter = "net.ihago.base.srv.strategy.AlbumInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 50)
    public final List<AlbumInfo> medias;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long offline_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean online;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)
    public final Float score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 10)
    public final UserInfo user_info;

    public static final class Builder extends Message.Builder<DiscoverUser, Builder> {
        public ActInfo act;
        public ChannelInfo channel;
        public String cur_cid;
        public float distance;
        public String distance_str;
        public GameInfo game;
        public GroupInfo group;
        public List<AlbumInfo> medias;
        public long offline_at;
        public boolean online;
        public String reason;
        public float score;
        public long type;
        public long uid;
        public UserInfo user_info;

        public Builder() {
            this.medias = Internal.newMutableList();
        }

        public Builder act(ActInfo r1) {
            this.act = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DiscoverUser build() {
            return new DiscoverUser(Long.valueOf(this.uid), Long.valueOf(this.type), this.reason, Float.valueOf(this.distance), Float.valueOf(this.score), Boolean.valueOf(this.online), Long.valueOf(this.offline_at), this.distance_str, this.cur_cid, this.user_info, this.game, this.group, this.channel, this.medias, this.act, super.buildUnknownFields());
        }

        public Builder channel(ChannelInfo r1) {
            this.channel = r1;
            return this;
        }

        public Builder cur_cid(String r1) {
            this.cur_cid = r1;
            return this;
        }

        public Builder distance(Float r1) {
            this.distance = r1.floatValue();
            return this;
        }

        public Builder distance_str(String r1) {
            this.distance_str = r1;
            return this;
        }

        public Builder game(GameInfo r1) {
            this.game = r1;
            return this;
        }

        public Builder group(GroupInfo r1) {
            this.group = r1;
            return this;
        }

        public Builder medias(List<AlbumInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.medias = r1;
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

        public Builder score(Float r1) {
            this.score = r1.floatValue();
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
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
    }

    static {
        ProtoAdapter<DiscoverUser> r0 = ProtoAdapter.newMessageAdapter(DiscoverUser.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_TYPE = 0L;
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_DISTANCE = r1;
        DEFAULT_SCORE = r1;
        DEFAULT_ONLINE = Boolean.FALSE;
        DEFAULT_OFFLINE_AT = 0L;
    }

    public DiscoverUser(Long r18, Long r19, String r20, Float r21, Float r22, Boolean r23, Long r24, String r25, String r26, UserInfo r27, GameInfo r28, GroupInfo r29, ChannelInfo r30, List<AlbumInfo> r31, ActInfo r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public DiscoverUser(Long r4, Long r5, String r6, Float r7, Float r8, Boolean r9, Long r10, String r11, String r12, UserInfo r13, GameInfo r14, GroupInfo r15, ChannelInfo r16, List<AlbumInfo> r17, ActInfo r18, ByteString r19) {
        super(ADAPTER, r19);
        this.uid = r4;
        this.type = r5;
        this.reason = r6;
        this.distance = r7;
        this.score = r8;
        this.online = r9;
        this.offline_at = r10;
        this.distance_str = r11;
        this.cur_cid = r12;
        this.user_info = r13;
        this.game = r14;
        this.group = r15;
        this.channel = r16;
        this.medias = Internal.immutableCopyOf("medias", r17);
        this.act = r18;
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
    L41:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L41;
        if (Internal.equals(this.type, r6.type) == false) goto L41;
        if (Internal.equals(this.reason, r6.reason) == false) goto L41;
        if (Internal.equals(this.distance, r6.distance) == false) goto L41;
        if (Internal.equals(this.score, r6.score) == false) goto L41;
        if (Internal.equals(this.online, r6.online) == false) goto L41;
        if (Internal.equals(this.offline_at, r6.offline_at) == false) goto L41;
        if (Internal.equals(this.distance_str, r6.distance_str) == false) goto L41;
        if (Internal.equals(this.cur_cid, r6.cur_cid) == false) goto L41;
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L41;
        if (Internal.equals(this.game, r6.game) == false) goto L41;
        if (Internal.equals(this.group, r6.group) == false) goto L41;
        if (Internal.equals(this.channel, r6.channel) == false) goto L41;
        if (this.medias.equals(r6.medias) == false) goto L41;
        if (Internal.equals(this.act, r6.act) == false) goto L41;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L61;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.reason;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Float r12 = this.distance;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Float r15 = this.score;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.online;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.offline_at;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.distance_str;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.cur_cid;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        UserInfo r30 = this.user_info;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        GameInfo r33 = this.game;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        GroupInfo r36 = this.group;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        ChannelInfo r39 = this.channel;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (((r38 + r40) * 37) + this.medias.hashCode()) * 37;
        ActInfo r42 = this.act;
        if (r42 == null) goto L59;
        r3 = r42.hashCode();
    L59:
        int r43 = r41 + r3;
        this.hashCode = r43;
        return r43;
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
    L61:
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
        r0.type = this.type.longValue();
        r0.reason = this.reason;
        r0.distance = this.distance.floatValue();
        r0.score = this.score.floatValue();
        r0.online = this.online.booleanValue();
        r0.offline_at = this.offline_at.longValue();
        r0.distance_str = this.distance_str;
        r0.cur_cid = this.cur_cid;
        r0.user_info = this.user_info;
        r0.game = this.game;
        r0.group = this.group;
        r0.channel = this.channel;
        r0.medias = Internal.copyOf(this.medias);
        r0.act = this.act;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
