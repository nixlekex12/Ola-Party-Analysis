package net.ihago.money.api.usercard;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CardConf extends AndroidMessage<CardConf, Builder> {
    public static final ProtoAdapter<CardConf> ADAPTER = null;
    public static final Parcelable.Creator<CardConf> CREATOR = null;
    public static final String DEFAULT_BG_URL = "";
    public static final String DEFAULT_COLOR = "";
    public static final String DEFAULT_GUEST_JUMP_URL = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final Integer DEFAULT_LEVEL = null;
    public static final String DEFAULT_MP4_URL = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_SUB_TYPE = "";
    public static final String DEFAULT_SVGA_URL = "";
    public static final Integer DEFAULT_TAG_STYLE = null;
    public static final Integer DEFAULT_TRUE_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String guest_jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String mp4_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String sub_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String svga_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer tag_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer true_level;

    public static final class Builder extends Message.Builder<CardConf, Builder> {
        public String bg_url;
        public String color;
        public String guest_jump_url;
        public String icon_url;
        public String jump_url;
        public int level;
        public String mp4_url;
        public String name;
        public String sub_type;
        public String svga_url;
        public int tag_style;
        public int true_level;

        public Builder() {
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
        public CardConf build() {
            return new CardConf(Integer.valueOf(this.level), this.sub_type, Integer.valueOf(this.tag_style), this.icon_url, this.bg_url, this.name, Integer.valueOf(this.true_level), this.svga_url, this.mp4_url, this.color, this.jump_url, this.guest_jump_url, super.buildUnknownFields());
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder guest_jump_url(String r1) {
            this.guest_jump_url = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder level(Integer r1) {
            this.level = r1.intValue();
            return this;
        }

        public Builder mp4_url(String r1) {
            this.mp4_url = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder sub_type(String r1) {
            this.sub_type = r1;
            return this;
        }

        public Builder svga_url(String r1) {
            this.svga_url = r1;
            return this;
        }

        public Builder tag_style(Integer r1) {
            this.tag_style = r1.intValue();
            return this;
        }

        public Builder true_level(Integer r1) {
            this.true_level = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CardConf> r0 = ProtoAdapter.newMessageAdapter(CardConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0;
        DEFAULT_TAG_STYLE = 0;
        DEFAULT_TRUE_LEVEL = 0;
    }

    public CardConf(Integer r15, String r16, Integer r17, String r18, String r19, String r20, Integer r21, String r22, String r23, String r24, String r25, String r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public CardConf(Integer r2, String r3, Integer r4, String r5, String r6, String r7, Integer r8, String r9, String r10, String r11, String r12, String r13, ByteString r14) {
        super(ADAPTER, r14);
        this.level = r2;
        this.sub_type = r3;
        this.tag_style = r4;
        this.icon_url = r5;
        this.bg_url = r6;
        this.name = r7;
        this.true_level = r8;
        this.svga_url = r9;
        this.mp4_url = r10;
        this.color = r11;
        this.jump_url = r12;
        this.guest_jump_url = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CardConf) == true) goto L8;
        return false;
    L8:
        CardConf r6 = (CardConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L35;
        if (Internal.equals(this.sub_type, r6.sub_type) == false) goto L35;
        if (Internal.equals(this.tag_style, r6.tag_style) == false) goto L35;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L35;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L35;
        if (Internal.equals(this.name, r6.name) == false) goto L35;
        if (Internal.equals(this.true_level, r6.true_level) == false) goto L35;
        if (Internal.equals(this.svga_url, r6.svga_url) == false) goto L35;
        if (Internal.equals(this.mp4_url, r6.mp4_url) == false) goto L35;
        if (Internal.equals(this.color, r6.color) == false) goto L35;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L35;
        if (Internal.equals(this.guest_jump_url, r6.guest_jump_url) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.sub_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.tag_style;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.icon_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.bg_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.name;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.true_level;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.svga_url;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.mp4_url;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.color;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.jump_url;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.guest_jump_url;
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
        r0.level = this.level.intValue();
        r0.sub_type = this.sub_type;
        r0.tag_style = this.tag_style.intValue();
        r0.icon_url = this.icon_url;
        r0.bg_url = this.bg_url;
        r0.name = this.name;
        r0.true_level = this.true_level.intValue();
        r0.svga_url = this.svga_url;
        r0.mp4_url = this.mp4_url;
        r0.color = this.color;
        r0.jump_url = this.jump_url;
        r0.guest_jump_url = this.guest_jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
