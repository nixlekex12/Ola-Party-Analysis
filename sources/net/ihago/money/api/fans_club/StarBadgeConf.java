package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StarBadgeConf extends AndroidMessage<StarBadgeConf, Builder> {
    public static final ProtoAdapter<StarBadgeConf> ADAPTER = null;
    public static final Parcelable.Creator<StarBadgeConf> CREATOR = null;
    public static final String DEFAULT_BG_IMG_URL = "";
    public static final String DEFAULT_FONT_COLOR = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final Integer DEFAULT_LV = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String bg_img_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String font_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 1)
    public final Integer lv;

    public static final class Builder extends Message.Builder<StarBadgeConf, Builder> {
        public String bg_img_url;
        public String font_color;
        public String icon_url;
        public int lv;

        public Builder() {
        }

        public Builder bg_img_url(String r1) {
            this.bg_img_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StarBadgeConf build() {
            return new StarBadgeConf(Integer.valueOf(this.lv), this.icon_url, this.font_color, this.bg_img_url, super.buildUnknownFields());
        }

        public Builder font_color(String r1) {
            this.font_color = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder lv(Integer r1) {
            this.lv = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<StarBadgeConf> r0 = ProtoAdapter.newMessageAdapter(StarBadgeConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LV = 0;
    }

    public StarBadgeConf(Integer r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public StarBadgeConf(Integer r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.lv = r2;
        this.icon_url = r3;
        this.font_color = r4;
        this.bg_img_url = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StarBadgeConf) == true) goto L8;
        return false;
    L8:
        StarBadgeConf r6 = (StarBadgeConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.lv, r6.lv) == false) goto L19;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L19;
        if (Internal.equals(this.font_color, r6.font_color) == false) goto L19;
        if (Internal.equals(this.bg_img_url, r6.bg_img_url) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.lv;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.font_color;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.bg_img_url;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.lv = this.lv.intValue();
        r0.icon_url = this.icon_url;
        r0.font_color = this.font_color;
        r0.bg_img_url = this.bg_img_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
