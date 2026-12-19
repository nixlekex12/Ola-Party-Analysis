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
public final class WalletBannerInfo extends AndroidMessage<WalletBannerInfo, Builder> {
    public static final ProtoAdapter<WalletBannerInfo> ADAPTER = null;
    public static final Parcelable.Creator<WalletBannerInfo> CREATOR = null;
    public static final Integer DEFAULT_ID = null;
    public static final Integer DEFAULT_LINK_STYLE = null;
    public static final String DEFAULT_LINK_URL = "";
    public static final Integer DEFAULT_PIC_TYPE = null;
    public static final String DEFAULT_PIC_URL = "";
    public static final String DEFAULT_TITLE = "";
    public static final Integer DEFAULT_TYPE = null;
    public static final Float DEFAULT_WINDOW_SCALE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public final Map<String, String> act_extra_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer link_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String link_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer pic_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 14)
    public final Float window_scale;

    public static final class Builder extends Message.Builder<WalletBannerInfo, Builder> {
        public Map<String, String> act_extra_infos;
        public int id;
        public int link_style;
        public String link_url;
        public int pic_type;
        public String pic_url;
        public String title;
        public int type;
        public float window_scale;

        public Builder() {
            this.act_extra_infos = Internal.newMutableMap();
        }

        public Builder act_extra_infos(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.act_extra_infos = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WalletBannerInfo build() {
            return new WalletBannerInfo(Integer.valueOf(this.type), Integer.valueOf(this.id), this.title, this.pic_url, this.link_url, Integer.valueOf(this.link_style), Integer.valueOf(this.pic_type), Float.valueOf(this.window_scale), this.act_extra_infos, super.buildUnknownFields());
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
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

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder window_scale(Float r1) {
            this.window_scale = r1.floatValue();
            return this;
        }
    }

    static {
        ProtoAdapter<WalletBannerInfo> r0 = ProtoAdapter.newMessageAdapter(WalletBannerInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_ID = 0;
        DEFAULT_LINK_STYLE = 0;
        DEFAULT_PIC_TYPE = 0;
        DEFAULT_WINDOW_SCALE = Float.valueOf(0.0f);
    }

    public WalletBannerInfo(Integer r12, Integer r13, String r14, String r15, String r16, Integer r17, Integer r18, Float r19, Map<String, String> r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public WalletBannerInfo(Integer r2, Integer r3, String r4, String r5, String r6, Integer r7, Integer r8, Float r9, Map<String, String> r10, ByteString r11) {
        super(ADAPTER, r11);
        this.type = r2;
        this.id = r3;
        this.title = r4;
        this.pic_url = r5;
        this.link_url = r6;
        this.link_style = r7;
        this.pic_type = r8;
        this.window_scale = r9;
        this.act_extra_infos = Internal.immutableCopyOf("act_extra_infos", r10);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WalletBannerInfo) == true) goto L8;
        return false;
    L8:
        WalletBannerInfo r6 = (WalletBannerInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L29;
        if (Internal.equals(this.id, r6.id) == false) goto L29;
        if (Internal.equals(this.title, r6.title) == false) goto L29;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L29;
        if (Internal.equals(this.link_url, r6.link_url) == false) goto L29;
        if (Internal.equals(this.link_style, r6.link_style) == false) goto L29;
        if (Internal.equals(this.pic_type, r6.pic_type) == false) goto L29;
        if (Internal.equals(this.window_scale, r6.window_scale) == false) goto L29;
        if (this.act_extra_infos.equals(r6.act_extra_infos) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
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
        Integer r21 = this.pic_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Float r24 = this.window_scale;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = ((r23 + r3) * 37) + this.act_extra_infos.hashCode();
        this.hashCode = r25;
        return r25;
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
    L37:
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
        r0.pic_type = this.pic_type.intValue();
        r0.window_scale = this.window_scale.floatValue();
        r0.act_extra_infos = Internal.copyOf(this.act_extra_infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
