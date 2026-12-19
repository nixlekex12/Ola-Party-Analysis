package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import biz.PluginInfo;
import biz.UserInfo;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Channel extends AndroidMessage<Channel, Builder> {
    public static final ProtoAdapter<Channel> ADAPTER = null;
    public static final Parcelable.Creator<Channel> CREATOR = null;
    public static final String DEFAULT_GROUP_AVATAR = "";
    public static final Long DEFAULT_GROUP_MEMBERS = null;
    public static final String DEFAULT_GROUP_NAME = "";
    public static final Boolean DEFAULT_ISRADIO = null;
    public static final String DEFAULT_MIDDLEWARE_INFO = "";
    public static final Long DEFAULT_ONLINES = null;
    public static final String DEFAULT_TID = "";
    public static final Long DEFAULT_TOP_ONLINES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 1)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final String group_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long group_members;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String group_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean isRadio;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.KTVData#ADAPTER", tag = 14)
    public final KTVData ktv_data;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final String middleware_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long onlines;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 21)
    public final PluginInfo plugin_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String tid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long top_onlines;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 30)
    public final UserInfo user;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<Channel, Builder> {
        public CInfo cinfo;
        public String group_avatar;
        public long group_members;
        public String group_name;
        public boolean isRadio;
        public KTVData ktv_data;
        public String middleware_info;
        public long onlines;
        public PluginInfo plugin_info;
        public String tid;
        public long top_onlines;
        public UserInfo user;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Channel build() {
            return new Channel(this.cinfo, Long.valueOf(this.onlines), this.tid, this.users, Long.valueOf(this.top_onlines), this.ktv_data, Boolean.valueOf(this.isRadio), this.plugin_info, Long.valueOf(this.group_members), this.group_name, this.group_avatar, this.middleware_info, this.user, super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder group_avatar(String r1) {
            this.group_avatar = r1;
            return this;
        }

        public Builder group_members(Long r3) {
            this.group_members = r3.longValue();
            return this;
        }

        public Builder group_name(String r1) {
            this.group_name = r1;
            return this;
        }

        public Builder isRadio(Boolean r1) {
            this.isRadio = r1.booleanValue();
            return this;
        }

        public Builder ktv_data(KTVData r1) {
            this.ktv_data = r1;
            return this;
        }

        public Builder middleware_info(String r1) {
            this.middleware_info = r1;
            return this;
        }

        public Builder onlines(Long r3) {
            this.onlines = r3.longValue();
            return this;
        }

        public Builder plugin_info(PluginInfo r1) {
            this.plugin_info = r1;
            return this;
        }

        public Builder tid(String r1) {
            this.tid = r1;
            return this;
        }

        public Builder top_onlines(Long r3) {
            this.top_onlines = r3.longValue();
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Channel> r0 = ProtoAdapter.newMessageAdapter(Channel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLINES = 0L;
        DEFAULT_TOP_ONLINES = 0L;
        DEFAULT_ISRADIO = Boolean.FALSE;
        DEFAULT_GROUP_MEMBERS = 0L;
    }

    public Channel(CInfo r16, Long r17, String r18, List<UserInfo> r19, Long r20, KTVData r21, Boolean r22, PluginInfo r23, Long r24, String r25, String r26, String r27, UserInfo r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public Channel(CInfo r2, Long r3, String r4, List<UserInfo> r5, Long r6, KTVData r7, Boolean r8, PluginInfo r9, Long r10, String r11, String r12, String r13, UserInfo r14, ByteString r15) {
        super(ADAPTER, r15);
        this.cinfo = r2;
        this.onlines = r3;
        this.tid = r4;
        this.users = Internal.immutableCopyOf("users", r5);
        this.top_onlines = r6;
        this.ktv_data = r7;
        this.isRadio = r8;
        this.plugin_info = r9;
        this.group_members = r10;
        this.group_name = r11;
        this.group_avatar = r12;
        this.middleware_info = r13;
        this.user = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Channel) == true) goto L8;
        return false;
    L8:
        Channel r6 = (Channel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L37;
        if (Internal.equals(this.onlines, r6.onlines) == false) goto L37;
        if (Internal.equals(this.tid, r6.tid) == false) goto L37;
        if (this.users.equals(r6.users) == false) goto L37;
        if (Internal.equals(this.top_onlines, r6.top_onlines) == false) goto L37;
        if (Internal.equals(this.ktv_data, r6.ktv_data) == false) goto L37;
        if (Internal.equals(this.isRadio, r6.isRadio) == false) goto L37;
        if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L37;
        if (Internal.equals(this.group_members, r6.group_members) == false) goto L37;
        if (Internal.equals(this.group_name, r6.group_name) == false) goto L37;
        if (Internal.equals(this.group_avatar, r6.group_avatar) == false) goto L37;
        if (Internal.equals(this.middleware_info, r6.middleware_info) == false) goto L37;
        if (Internal.equals(this.user, r6.user) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        CInfo r2 = this.cinfo;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.onlines;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.tid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.users.hashCode()) * 37;
        Long r12 = this.top_onlines;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        KTVData r15 = this.ktv_data;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.isRadio;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        PluginInfo r21 = this.plugin_info;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.group_members;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.group_name;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.group_avatar;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.middleware_info;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        UserInfo r36 = this.user;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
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
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cinfo = this.cinfo;
        r0.onlines = this.onlines.longValue();
        r0.tid = this.tid;
        r0.users = Internal.copyOf(this.users);
        r0.top_onlines = this.top_onlines.longValue();
        r0.ktv_data = this.ktv_data;
        r0.isRadio = this.isRadio.booleanValue();
        r0.plugin_info = this.plugin_info;
        r0.group_members = this.group_members.longValue();
        r0.group_name = this.group_name;
        r0.group_avatar = this.group_avatar;
        r0.middleware_info = this.middleware_info;
        r0.user = this.user;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
