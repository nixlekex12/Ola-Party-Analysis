package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ActivityLangInfo extends AndroidMessage<ActivityLangInfo, Builder> {
    public static final ProtoAdapter<ActivityLangInfo> ADAPTER = null;
    public static final Parcelable.Creator<ActivityLangInfo> CREATOR = null;
    public static final String DEFAULT_BANNER_URL = "";
    public static final String DEFAULT_BUTTON_TXT = "";
    public static final String DEFAULT_COLOR = "";
    public static final String DEFAULT_ICON_COINPAGE = "";
    public static final String DEFAULT_ICON_COIN_BANNER1 = "";
    public static final String DEFAULT_ICON_COIN_BANNER2 = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final String DEFAULT_LANG = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_TAG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String banner_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String button_txt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String icon_coin_banner1;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String icon_coin_banner2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String icon_coinpage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String tag;

    public static final class Builder extends Message.Builder<ActivityLangInfo, Builder> {
        public String banner_url;
        public String button_txt;
        public String color;
        public String icon_coin_banner1;
        public String icon_coin_banner2;
        public String icon_coinpage;
        public String icon_url;
        public String lang;
        public String name;
        public String tag;

        public Builder() {
        }

        public Builder banner_url(String r1) {
            this.banner_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActivityLangInfo build() {
            return new ActivityLangInfo(this.lang, this.name, this.banner_url, this.button_txt, this.tag, this.color, this.icon_url, this.icon_coinpage, this.icon_coin_banner1, this.icon_coin_banner2, super.buildUnknownFields());
        }

        public Builder button_txt(String r1) {
            this.button_txt = r1;
            return this;
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder icon_coin_banner1(String r1) {
            this.icon_coin_banner1 = r1;
            return this;
        }

        public Builder icon_coin_banner2(String r1) {
            this.icon_coin_banner2 = r1;
            return this;
        }

        public Builder icon_coinpage(String r1) {
            this.icon_coinpage = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder tag(String r1) {
            this.tag = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ActivityLangInfo> r0 = ProtoAdapter.newMessageAdapter(ActivityLangInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ActivityLangInfo(String r13, String r14, String r15, String r16, String r17, String r18, String r19, String r20, String r21, String r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public ActivityLangInfo(String r2, String r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, ByteString r12) {
        super(ADAPTER, r12);
        this.lang = r2;
        this.name = r3;
        this.banner_url = r4;
        this.button_txt = r5;
        this.tag = r6;
        this.color = r7;
        this.icon_url = r8;
        this.icon_coinpage = r9;
        this.icon_coin_banner1 = r10;
        this.icon_coin_banner2 = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActivityLangInfo) == true) goto L8;
        return false;
    L8:
        ActivityLangInfo r6 = (ActivityLangInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.lang, r6.lang) == false) goto L31;
        if (Internal.equals(this.name, r6.name) == false) goto L31;
        if (Internal.equals(this.banner_url, r6.banner_url) == false) goto L31;
        if (Internal.equals(this.button_txt, r6.button_txt) == false) goto L31;
        if (Internal.equals(this.tag, r6.tag) == false) goto L31;
        if (Internal.equals(this.color, r6.color) == false) goto L31;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L31;
        if (Internal.equals(this.icon_coinpage, r6.icon_coinpage) == false) goto L31;
        if (Internal.equals(this.icon_coin_banner1, r6.icon_coin_banner1) == false) goto L31;
        if (Internal.equals(this.icon_coin_banner2, r6.icon_coin_banner2) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.lang;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.banner_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.button_txt;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.tag;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.color;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.icon_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.icon_coinpage;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.icon_coin_banner1;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.icon_coin_banner2;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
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
        r0.lang = this.lang;
        r0.name = this.name;
        r0.banner_url = this.banner_url;
        r0.button_txt = this.button_txt;
        r0.tag = this.tag;
        r0.color = this.color;
        r0.icon_url = this.icon_url;
        r0.icon_coinpage = this.icon_coinpage;
        r0.icon_coin_banner1 = this.icon_coin_banner1;
        r0.icon_coin_banner2 = this.icon_coin_banner2;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
