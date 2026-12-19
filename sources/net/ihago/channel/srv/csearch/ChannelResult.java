package net.ihago.channel.srv.csearch;

import android.os.Parcelable;
import biz.UserInfo;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChannelResult extends AndroidMessage<ChannelResult, Builder> {
    public static final ProtoAdapter<ChannelResult> ADAPTER = null;
    public static final Parcelable.Creator<ChannelResult> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CHANNEL_AVATAR = "";
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_DIST = null;
    public static final Integer DEFAULT_FIRST_TYPE = null;
    public static final Boolean DEFAULT_JOINED = null;
    public static final Boolean DEFAULT_JOIN_APPLY_STATUS = null;
    public static final String DEFAULT_JUMPURL = "";
    public static final String DEFAULT_LITTLEMEDAL = "";
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_ONLINES = null;
    public static final Integer DEFAULT_PARTY_COUNT = null;
    public static final Integer DEFAULT_PLUGIN_TYPE = null;
    public static final Integer DEFAULT_ROLE_COUNT = null;
    public static final Integer DEFAULT_ROLE_LIMIT = null;
    public static final Integer DEFAULT_SECOND_TYPE = null;
    public static final String DEFAULT_TOP_CID = "";
    public static final String DEFAULT_TOP_NAME = "";
    public static final Integer DEFAULT_TOP_ONLINES = null;
    public static final String DEFAULT_VCID = "";
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String JumpURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String LittleMedal;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String channel_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long dist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer first_type;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 24)
    public final List<UserInfo> following_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean join_apply_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean joined;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer onlines;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer party_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 17)
    public final Integer plugin_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer role_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer role_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer second_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String top_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String top_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer top_onlines;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String vcid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer version;

    public static final class Builder extends Message.Builder<ChannelResult, Builder> {
        public String JumpURL;
        public String LittleMedal;
        public String avatar;
        public String channel_avatar;
        public String cid;
        public long dist;
        public int first_type;
        public List<UserInfo> following_users;
        public boolean join_apply_status;
        public boolean joined;
        public String name;
        public int onlines;
        public int party_count;
        public int plugin_type;
        public int role_count;
        public int role_limit;
        public int second_type;
        public String top_cid;
        public String top_name;
        public int top_onlines;
        public String vcid;
        public int version;

        public Builder() {
            this.following_users = Internal.newMutableList();
        }

        public Builder JumpURL(String r1) {
            this.JumpURL = r1;
            return this;
        }

        public Builder LittleMedal(String r1) {
            this.LittleMedal = r1;
            return this;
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
        public ChannelResult build() {
            return new ChannelResult(this, super.buildUnknownFields());
        }

        public Builder channel_avatar(String r1) {
            this.channel_avatar = r1;
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder dist(Long r3) {
            this.dist = r3.longValue();
            return this;
        }

        public Builder first_type(Integer r1) {
            this.first_type = r1.intValue();
            return this;
        }

        public Builder following_users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.following_users = r1;
            return this;
        }

        public Builder join_apply_status(Boolean r1) {
            this.join_apply_status = r1.booleanValue();
            return this;
        }

        public Builder joined(Boolean r1) {
            this.joined = r1.booleanValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder onlines(Integer r1) {
            this.onlines = r1.intValue();
            return this;
        }

        public Builder party_count(Integer r1) {
            this.party_count = r1.intValue();
            return this;
        }

        public Builder plugin_type(Integer r1) {
            this.plugin_type = r1.intValue();
            return this;
        }

        public Builder role_count(Integer r1) {
            this.role_count = r1.intValue();
            return this;
        }

        public Builder role_limit(Integer r1) {
            this.role_limit = r1.intValue();
            return this;
        }

        public Builder second_type(Integer r1) {
            this.second_type = r1.intValue();
            return this;
        }

        public Builder top_cid(String r1) {
            this.top_cid = r1;
            return this;
        }

        public Builder top_name(String r1) {
            this.top_name = r1;
            return this;
        }

        public Builder top_onlines(Integer r1) {
            this.top_onlines = r1.intValue();
            return this;
        }

        public Builder vcid(String r1) {
            this.vcid = r1;
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelResult> r0 = ProtoAdapter.newMessageAdapter(ChannelResult.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLINES = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_JOINED = r1;
        DEFAULT_DIST = 0L;
        DEFAULT_TOP_ONLINES = 0;
        DEFAULT_VERSION = 0;
        DEFAULT_ROLE_COUNT = 0;
        DEFAULT_ROLE_LIMIT = 0;
        DEFAULT_FIRST_TYPE = 0;
        DEFAULT_SECOND_TYPE = 0;
        DEFAULT_PLUGIN_TYPE = 0;
        DEFAULT_PARTY_COUNT = 0;
        DEFAULT_JOIN_APPLY_STATUS = r1;
    }

    public ChannelResult(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.avatar = r3.avatar;
        this.vcid = r3.vcid;
        this.name = r3.name;
        this.onlines = Integer.valueOf(r3.onlines);
        this.joined = Boolean.valueOf(r3.joined);
        this.cid = r3.cid;
        this.dist = Long.valueOf(r3.dist);
        this.top_onlines = Integer.valueOf(r3.top_onlines);
        this.channel_avatar = r3.channel_avatar;
        this.version = Integer.valueOf(r3.version);
        this.role_count = Integer.valueOf(r3.role_count);
        this.role_limit = Integer.valueOf(r3.role_limit);
        this.first_type = Integer.valueOf(r3.first_type);
        this.second_type = Integer.valueOf(r3.second_type);
        this.plugin_type = Integer.valueOf(r3.plugin_type);
        this.top_cid = r3.top_cid;
        this.top_name = r3.top_name;
        this.party_count = Integer.valueOf(r3.party_count);
        this.join_apply_status = Boolean.valueOf(r3.join_apply_status);
        this.LittleMedal = r3.LittleMedal;
        this.JumpURL = r3.JumpURL;
        this.following_users = Internal.immutableCopyOf("following_users", r3.following_users);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelResult) == true) goto L8;
        return false;
    L8:
        ChannelResult r6 = (ChannelResult) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L55:
        return false;
    L11:
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L55;
        if (Internal.equals(this.vcid, r6.vcid) == false) goto L55;
        if (Internal.equals(this.name, r6.name) == false) goto L55;
        if (Internal.equals(this.onlines, r6.onlines) == false) goto L55;
        if (Internal.equals(this.joined, r6.joined) == false) goto L55;
        if (Internal.equals(this.cid, r6.cid) == false) goto L55;
        if (Internal.equals(this.dist, r6.dist) == false) goto L55;
        if (Internal.equals(this.top_onlines, r6.top_onlines) == false) goto L55;
        if (Internal.equals(this.channel_avatar, r6.channel_avatar) == false) goto L55;
        if (Internal.equals(this.version, r6.version) == false) goto L55;
        if (Internal.equals(this.role_count, r6.role_count) == false) goto L55;
        if (Internal.equals(this.role_limit, r6.role_limit) == false) goto L55;
        if (Internal.equals(this.first_type, r6.first_type) == false) goto L55;
        if (Internal.equals(this.second_type, r6.second_type) == false) goto L55;
        if (Internal.equals(this.plugin_type, r6.plugin_type) == false) goto L55;
        if (Internal.equals(this.top_cid, r6.top_cid) == false) goto L55;
        if (Internal.equals(this.top_name, r6.top_name) == false) goto L55;
        if (Internal.equals(this.party_count, r6.party_count) == false) goto L55;
        if (Internal.equals(this.join_apply_status, r6.join_apply_status) == false) goto L55;
        if (Internal.equals(this.LittleMedal, r6.LittleMedal) == false) goto L55;
        if (Internal.equals(this.JumpURL, r6.JumpURL) == false) goto L55;
        if (this.following_users.equals(r6.following_users) == false) goto L55;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L89;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.avatar;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.vcid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.onlines;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.joined;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.cid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.dist;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.top_onlines;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.channel_avatar;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.version;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.role_count;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.role_limit;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.first_type;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Integer r42 = this.second_type;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Integer r45 = this.plugin_type;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.top_cid;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        String r51 = this.top_name;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Integer r54 = this.party_count;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Boolean r57 = this.join_apply_status;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        String r60 = this.LittleMedal;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        String r63 = this.JumpURL;
        if (r63 == null) goto L87;
        r3 = r63.hashCode();
    L87:
        int r64 = ((r62 + r3) * 37) + this.following_users.hashCode();
        this.hashCode = r64;
        return r64;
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
    L89:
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
        r0.vcid = this.vcid;
        r0.name = this.name;
        r0.onlines = this.onlines.intValue();
        r0.joined = this.joined.booleanValue();
        r0.cid = this.cid;
        r0.dist = this.dist.longValue();
        r0.top_onlines = this.top_onlines.intValue();
        r0.channel_avatar = this.channel_avatar;
        r0.version = this.version.intValue();
        r0.role_count = this.role_count.intValue();
        r0.role_limit = this.role_limit.intValue();
        r0.first_type = this.first_type.intValue();
        r0.second_type = this.second_type.intValue();
        r0.plugin_type = this.plugin_type.intValue();
        r0.top_cid = this.top_cid;
        r0.top_name = this.top_name;
        r0.party_count = this.party_count.intValue();
        r0.join_apply_status = this.join_apply_status.booleanValue();
        r0.LittleMedal = this.LittleMedal;
        r0.JumpURL = this.JumpURL;
        r0.following_users = Internal.copyOf(this.following_users);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
