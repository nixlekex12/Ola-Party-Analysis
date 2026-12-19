package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftPanelBannerInfo extends AndroidMessage<GiftPanelBannerInfo, Builder> {
    public static final ProtoAdapter<GiftPanelBannerInfo> ADAPTER = null;
    public static final Parcelable.Creator<GiftPanelBannerInfo> CREATOR = null;
    public static final String DEFAULT_BG_URL = "";
    public static final Integer DEFAULT_ID = null;
    public static final Boolean DEFAULT_IS_BIG_PAGE = null;
    public static final Integer DEFAULT_LINK_STYLE = null;
    public static final String DEFAULT_LINK_URL = "";
    public static final Integer DEFAULT_PIC_TYPE = null;
    public static final String DEFAULT_PIC_URL = "";
    public static final Integer DEFAULT_REFRESH_MINS = null;
    public static final String DEFAULT_TITLE = "";
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public final Map<String, String> act_extra_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 17)
    public final Boolean is_big_page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer link_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String link_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer pic_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer refresh_mins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    public static final class Builder extends Message.Builder<GiftPanelBannerInfo, Builder> {
        public Map<String, String> act_extra_infos;
        public String bg_url;
        public int id;
        public boolean is_big_page;
        public int link_style;
        public String link_url;
        public int pic_type;
        public String pic_url;
        public int refresh_mins;
        public String title;
        public int type;

        public Builder() {
            this.act_extra_infos = Internal.newMutableMap();
        }

        public Builder act_extra_infos(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.act_extra_infos = r1;
            return this;
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftPanelBannerInfo build() {
            return new GiftPanelBannerInfo(Integer.valueOf(this.type), Integer.valueOf(this.id), this.title, this.pic_url, this.link_url, Integer.valueOf(this.link_style), Integer.valueOf(this.refresh_mins), Integer.valueOf(this.pic_type), Boolean.valueOf(this.is_big_page), this.bg_url, this.act_extra_infos, super.buildUnknownFields());
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder is_big_page(Boolean r1) {
            this.is_big_page = r1.booleanValue();
            return this;
        }

        public Builder link_style(Integer r1) {
            this.link_style = r1.intValue();
            return this;
        }

        public Builder link_url(String r1) {
            this.link_url = r1;
            return this;
        }

        public Builder pic_type(Integer r1) {
            this.pic_type = r1.intValue();
            return this;
        }

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }

        public Builder refresh_mins(Integer r1) {
            this.refresh_mins = r1.intValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiftPanelBannerInfo> r0 = ProtoAdapter.newMessageAdapter(GiftPanelBannerInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_ID = 0;
        DEFAULT_LINK_STYLE = 0;
        DEFAULT_REFRESH_MINS = 0;
        DEFAULT_PIC_TYPE = 0;
        DEFAULT_IS_BIG_PAGE = Boolean.FALSE;
    }

    public GiftPanelBannerInfo(Integer r14, Integer r15, String r16, String r17, String r18, Integer r19, Integer r20, Integer r21, Boolean r22, String r23, Map<String, String> r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public GiftPanelBannerInfo(Integer r2, Integer r3, String r4, String r5, String r6, Integer r7, Integer r8, Integer r9, Boolean r10, String r11, Map<String, String> r12, ByteString r13) {
        super(ADAPTER, r13);
        this.type = r2;
        this.id = r3;
        this.title = r4;
        this.pic_url = r5;
        this.link_url = r6;
        this.link_style = r7;
        this.refresh_mins = r8;
        this.pic_type = r9;
        this.is_big_page = r10;
        this.bg_url = r11;
        this.act_extra_infos = Internal.immutableCopyOf("act_extra_infos", r12);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftPanelBannerInfo) == true) goto L8;
        return false;
    L8:
        GiftPanelBannerInfo r6 = (GiftPanelBannerInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L33;
        if (Internal.equals(this.id, r6.id) == false) goto L33;
        if (Internal.equals(this.title, r6.title) == false) goto L33;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L33;
        if (Internal.equals(this.link_url, r6.link_url) == false) goto L33;
        if (Internal.equals(this.link_style, r6.link_style) == false) goto L33;
        if (Internal.equals(this.refresh_mins, r6.refresh_mins) == false) goto L33;
        if (Internal.equals(this.pic_type, r6.pic_type) == false) goto L33;
        if (Internal.equals(this.is_big_page, r6.is_big_page) == false) goto L33;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L33;
        if (this.act_extra_infos.equals(r6.act_extra_infos) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.title;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.pic_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.link_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.link_style;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.refresh_mins;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.pic_type;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.is_big_page;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.bg_url;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = ((r29 + r3) * 37) + this.act_extra_infos.hashCode();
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
        r0.type = this.type.intValue();
        r0.id = this.id.intValue();
        r0.title = this.title;
        r0.pic_url = this.pic_url;
        r0.link_url = this.link_url;
        r0.link_style = this.link_style.intValue();
        r0.refresh_mins = this.refresh_mins.intValue();
        r0.pic_type = this.pic_type.intValue();
        r0.is_big_page = this.is_big_page.booleanValue();
        r0.bg_url = this.bg_url;
        r0.act_extra_infos = Internal.copyOf(this.act_extra_infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
