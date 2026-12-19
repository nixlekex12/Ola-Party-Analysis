package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.PluginInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class HistoryChannel extends AndroidMessage<HistoryChannel, Builder> {
    public static final ProtoAdapter<HistoryChannel> ADAPTER = null;
    public static final Parcelable.Creator<HistoryChannel> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_IS_PRIVATE = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_ONLINES = null;
    public static final Long DEFAULT_OWNER = null;
    public static final Boolean DEFAULT_OWNER_ONLINE = null;
    public static final Integer DEFAULT_TOP_ONLINES = null;
    public static final String DEFAULT_URL = "";
    public static final String DEFAULT_VCID = "";
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean is_private;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long onlines;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean owner_online;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 8)
    public final PluginInfo plugin_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer top_onlines;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String vcid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer version;

    public static final class Builder extends Message.Builder<HistoryChannel, Builder> {
        public String avatar;
        public String cid;
        public boolean is_private;
        public String name;
        public String nick;
        public long onlines;
        public long owner;
        public boolean owner_online;
        public PluginInfo plugin_info;
        public int top_onlines;
        public String url;
        public String vcid;
        public int version;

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
        public HistoryChannel build() {
            return new HistoryChannel(this.cid, Long.valueOf(this.owner), this.url, this.nick, this.name, Boolean.valueOf(this.owner_online), this.plugin_info, Long.valueOf(this.onlines), this.avatar, Integer.valueOf(this.version), Integer.valueOf(this.top_onlines), this.vcid, Boolean.valueOf(this.is_private), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder is_private(Boolean r1) {
            this.is_private = r1.booleanValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder onlines(Long r3) {
            this.onlines = r3.longValue();
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder owner_online(Boolean r1) {
            this.owner_online = r1.booleanValue();
            return this;
        }

        public Builder plugin_info(PluginInfo r1) {
            this.plugin_info = r1;
            return this;
        }

        public Builder top_onlines(Integer r1) {
            this.top_onlines = r1.intValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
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
        ProtoAdapter<HistoryChannel> r0 = ProtoAdapter.newMessageAdapter(HistoryChannel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OWNER = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_OWNER_ONLINE = r1;
        DEFAULT_ONLINES = 0L;
        DEFAULT_VERSION = 0;
        DEFAULT_TOP_ONLINES = 0;
        DEFAULT_IS_PRIVATE = r1;
    }

    public HistoryChannel(String r16, Long r17, String r18, String r19, String r20, Boolean r21, PluginInfo r22, Long r23, String r24, Integer r25, Integer r26, String r27, Boolean r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public HistoryChannel(String r2, Long r3, String r4, String r5, String r6, Boolean r7, PluginInfo r8, Long r9, String r10, Integer r11, Integer r12, String r13, Boolean r14, ByteString r15) {
        super(ADAPTER, r15);
        this.cid = r2;
        this.owner = r3;
        this.url = r4;
        this.nick = r5;
        this.name = r6;
        this.owner_online = r7;
        this.plugin_info = r8;
        this.onlines = r9;
        this.avatar = r10;
        this.version = r11;
        this.top_onlines = r12;
        this.vcid = r13;
        this.is_private = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HistoryChannel) == true) goto L8;
        return false;
    L8:
        HistoryChannel r6 = (HistoryChannel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L37;
        if (Internal.equals(this.owner, r6.owner) == false) goto L37;
        if (Internal.equals(this.url, r6.url) == false) goto L37;
        if (Internal.equals(this.nick, r6.nick) == false) goto L37;
        if (Internal.equals(this.name, r6.name) == false) goto L37;
        if (Internal.equals(this.owner_online, r6.owner_online) == false) goto L37;
        if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L37;
        if (Internal.equals(this.onlines, r6.onlines) == false) goto L37;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L37;
        if (Internal.equals(this.version, r6.version) == false) goto L37;
        if (Internal.equals(this.top_onlines, r6.top_onlines) == false) goto L37;
        if (Internal.equals(this.vcid, r6.vcid) == false) goto L37;
        if (Internal.equals(this.is_private, r6.is_private) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.owner;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.owner_online;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        PluginInfo r21 = this.plugin_info;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.onlines;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.avatar;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.version;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.top_onlines;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.vcid;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.is_private;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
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
    L57:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cid = this.cid;
        r0.owner = this.owner.longValue();
        r0.url = this.url;
        r0.nick = this.nick;
        r0.name = this.name;
        r0.owner_online = this.owner_online.booleanValue();
        r0.plugin_info = this.plugin_info;
        r0.onlines = this.onlines.longValue();
        r0.avatar = this.avatar;
        r0.version = this.version.intValue();
        r0.top_onlines = this.top_onlines.intValue();
        r0.vcid = this.vcid;
        r0.is_private = this.is_private.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
