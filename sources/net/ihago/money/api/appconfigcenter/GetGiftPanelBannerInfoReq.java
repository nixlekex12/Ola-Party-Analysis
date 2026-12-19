package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGiftPanelBannerInfoReq extends AndroidMessage<GetGiftPanelBannerInfoReq, Builder> {
    public static final ProtoAdapter<GetGiftPanelBannerInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGiftPanelBannerInfoReq> CREATOR = null;
    public static final Integer DEFAULT_CHANNEL_ROLE = null;
    public static final String DEFAULT_PLUGIN_GID = "";
    public static final Integer DEFAULT_PLUGIN_SUB_TYPE = null;
    public static final Integer DEFAULT_PLUGIN_TYPE = null;
    public static final String DEFAULT_ROOM_TAG = "";
    public static final String DEFAULT_ROOM_TAG_ID = "";
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer channel_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String plugin_gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer plugin_sub_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer plugin_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String room_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String room_tag_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    public static final class Builder extends Message.Builder<GetGiftPanelBannerInfoReq, Builder> {
        public int channel_role;
        public String plugin_gid;
        public int plugin_sub_type;
        public int plugin_type;
        public String room_tag;
        public String room_tag_id;
        public long sequence;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGiftPanelBannerInfoReq build() {
            return new GetGiftPanelBannerInfoReq(Long.valueOf(this.sequence), this.room_tag, this.room_tag_id, Integer.valueOf(this.plugin_type), Integer.valueOf(this.plugin_sub_type), this.plugin_gid, Integer.valueOf(this.channel_role), super.buildUnknownFields());
        }

        public Builder channel_role(Integer r1) {
            this.channel_role = r1.intValue();
            return this;
        }

        public Builder plugin_gid(String r1) {
            this.plugin_gid = r1;
            return this;
        }

        public Builder plugin_sub_type(Integer r1) {
            this.plugin_sub_type = r1.intValue();
            return this;
        }

        public Builder plugin_type(Integer r1) {
            this.plugin_type = r1.intValue();
            return this;
        }

        public Builder room_tag(String r1) {
            this.room_tag = r1;
            return this;
        }

        public Builder room_tag_id(String r1) {
            this.room_tag_id = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGiftPanelBannerInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetGiftPanelBannerInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_PLUGIN_TYPE = 0;
        DEFAULT_PLUGIN_SUB_TYPE = 0;
        DEFAULT_CHANNEL_ROLE = 0;
    }

    public GetGiftPanelBannerInfoReq(Long r10, String r11, String r12, Integer r13, Integer r14, String r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetGiftPanelBannerInfoReq(Long r2, String r3, String r4, Integer r5, Integer r6, String r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this.sequence = r2;
        this.room_tag = r3;
        this.room_tag_id = r4;
        this.plugin_type = r5;
        this.plugin_sub_type = r6;
        this.plugin_gid = r7;
        this.channel_role = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGiftPanelBannerInfoReq) == true) goto L8;
        return false;
    L8:
        GetGiftPanelBannerInfoReq r6 = (GetGiftPanelBannerInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L25;
        if (Internal.equals(this.room_tag, r6.room_tag) == false) goto L25;
        if (Internal.equals(this.room_tag_id, r6.room_tag_id) == false) goto L25;
        if (Internal.equals(this.plugin_type, r6.plugin_type) == false) goto L25;
        if (Internal.equals(this.plugin_sub_type, r6.plugin_sub_type) == false) goto L25;
        if (Internal.equals(this.plugin_gid, r6.plugin_gid) == false) goto L25;
        if (Internal.equals(this.channel_role, r6.channel_role) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.room_tag;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.room_tag_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.plugin_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.plugin_sub_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.plugin_gid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.channel_role;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sequence = this.sequence.longValue();
        r0.room_tag = this.room_tag;
        r0.room_tag_id = this.room_tag_id;
        r0.plugin_type = this.plugin_type.intValue();
        r0.plugin_sub_type = this.plugin_sub_type.intValue();
        r0.plugin_gid = this.plugin_gid;
        r0.channel_role = this.channel_role.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
