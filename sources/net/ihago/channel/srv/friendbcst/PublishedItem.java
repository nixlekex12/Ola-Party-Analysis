package net.ihago.channel.srv.friendbcst;

import android.os.Parcelable;
import biz.PluginInfo;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PublishedItem extends AndroidMessage<PublishedItem, Builder> {
    public static final ProtoAdapter<PublishedItem> ADAPTER = null;
    public static final Parcelable.Creator<PublishedItem> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_CONTENT = "";
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final String DEFAULT_PUBLISH_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long create_time;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 5)
    public final PluginInfo plugin_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String publish_id;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 3)
    public final UserInfo uinfo;

    public static final class Builder extends Message.Builder<PublishedItem, Builder> {
        public String cid;
        public String content;
        public long create_time;
        public PluginInfo plugin_info;
        public String publish_id;
        public UserInfo uinfo;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PublishedItem build() {
            return new PublishedItem(this.publish_id, this.content, this.uinfo, this.cid, this.plugin_info, Long.valueOf(this.create_time), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder create_time(Long r3) {
            this.create_time = r3.longValue();
            return this;
        }

        public Builder plugin_info(PluginInfo r1) {
            this.plugin_info = r1;
            return this;
        }

        public Builder publish_id(String r1) {
            this.publish_id = r1;
            return this;
        }

        public Builder uinfo(UserInfo r1) {
            this.uinfo = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PublishedItem> r0 = ProtoAdapter.newMessageAdapter(PublishedItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CREATE_TIME = 0L;
    }

    public PublishedItem(String r9, String r10, UserInfo r11, String r12, PluginInfo r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public PublishedItem(String r2, String r3, UserInfo r4, String r5, PluginInfo r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.publish_id = r2;
        this.content = r3;
        this.uinfo = r4;
        this.cid = r5;
        this.plugin_info = r6;
        this.create_time = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PublishedItem) == true) goto L8;
        return false;
    L8:
        PublishedItem r6 = (PublishedItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.publish_id, r6.publish_id) == false) goto L23;
        if (Internal.equals(this.content, r6.content) == false) goto L23;
        if (Internal.equals(this.uinfo, r6.uinfo) == false) goto L23;
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L23;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.publish_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.content;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        UserInfo r9 = this.uinfo;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        PluginInfo r15 = this.plugin_info;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.create_time;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.publish_id = this.publish_id;
        r0.content = this.content;
        r0.uinfo = this.uinfo;
        r0.cid = this.cid;
        r0.plugin_info = this.plugin_info;
        r0.create_time = this.create_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
