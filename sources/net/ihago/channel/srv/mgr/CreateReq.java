package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import biz.PluginInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CreateReq extends AndroidMessage<CreateReq, Builder> {
    public static final ProtoAdapter<CreateReq> ADAPTER = null;
    public static final Parcelable.Creator<CreateReq> CREATOR = null;
    public static final Long DEFAULT_CARD_ID = null;
    public static final String DEFAULT_CHANNEL_TEMPLATE_ID = "";
    public static final Long DEFAULT_CHANNEL_TEMPLATE_VERSION = null;
    public static final Integer DEFAULT_ENTRY_POINT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long card_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String channel_template_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long channel_template_version;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 1)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer entry_point;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 12)
    public final PluginInfo plugin_info;

    public static final class Builder extends Message.Builder<CreateReq, Builder> {
        public long card_id;
        public String channel_template_id;
        public long channel_template_version;
        public CInfo cinfo;
        public int entry_point;
        public PluginInfo plugin_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateReq build() {
            return new CreateReq(this.cinfo, Integer.valueOf(this.entry_point), Long.valueOf(this.card_id), this.plugin_info, this.channel_template_id, Long.valueOf(this.channel_template_version), super.buildUnknownFields());
        }

        public Builder card_id(Long r3) {
            this.card_id = r3.longValue();
            return this;
        }

        public Builder channel_template_id(String r1) {
            this.channel_template_id = r1;
            return this;
        }

        public Builder channel_template_version(Long r3) {
            this.channel_template_version = r3.longValue();
            return this;
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder entry_point(Integer r1) {
            this.entry_point = r1.intValue();
            return this;
        }

        public Builder plugin_info(PluginInfo r1) {
            this.plugin_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CreateReq> r0 = ProtoAdapter.newMessageAdapter(CreateReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ENTRY_POINT = 0;
        DEFAULT_CARD_ID = 0L;
        DEFAULT_CHANNEL_TEMPLATE_VERSION = 0L;
    }

    public CreateReq(CInfo r9, Integer r10, Long r11, PluginInfo r12, String r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public CreateReq(CInfo r2, Integer r3, Long r4, PluginInfo r5, String r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cinfo = r2;
        this.entry_point = r3;
        this.card_id = r4;
        this.plugin_info = r5;
        this.channel_template_id = r6;
        this.channel_template_version = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateReq) == true) goto L8;
        return false;
    L8:
        CreateReq r6 = (CreateReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L23;
        if (Internal.equals(this.entry_point, r6.entry_point) == false) goto L23;
        if (Internal.equals(this.card_id, r6.card_id) == false) goto L23;
        if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L23;
        if (Internal.equals(this.channel_template_id, r6.channel_template_id) == false) goto L23;
        if (Internal.equals(this.channel_template_version, r6.channel_template_version) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        CInfo r2 = this.cinfo;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.entry_point;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.card_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        PluginInfo r12 = this.plugin_info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.channel_template_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.channel_template_version;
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
        r0.cinfo = this.cinfo;
        r0.entry_point = this.entry_point.intValue();
        r0.card_id = this.card_id.longValue();
        r0.plugin_info = this.plugin_info;
        r0.channel_template_id = this.channel_template_id;
        r0.channel_template_version = this.channel_template_version.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
