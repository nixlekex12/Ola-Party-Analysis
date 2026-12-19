package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CardInfo extends AndroidMessage<CardInfo, Builder> {
    public static final ProtoAdapter<CardInfo> ADAPTER = null;
    public static final Parcelable.Creator<CardInfo> CREATOR = null;
    public static final String DEFAULT_CARD_CORNER = "";
    public static final Long DEFAULT_CARD_DEALLINE = null;
    public static final Long DEFAULT_CARD_ID = null;
    public static final Long DEFAULT_CARD_LITUP_DEALLINE = null;
    public static final Long DEFAULT_CARD_LITUP_NUM = null;
    public static final String DEFAULT_CARD_TXT = "";
    public static final String DEFAULT_CORNER_TXT = "";
    public static final String DEFAULT_CORNER_TXT_COLOR = "";
    public static final String DEFAULT_GIFT_TXT = "";
    public static final String DEFAULT_LITUP_GIFT_FRAME = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_NOLITUP_GIFT_FRAME = "";
    public static final Long DEFAULT_WEIGHT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.giftwall.Resource#ADAPTER", tag = 13)
    public final Resource card_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String card_corner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long card_dealline;

    @WireField(adapter = "net.ihago.money.api.giftwall.Gift#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Gift> card_gifts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long card_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long card_litup_dealline;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long card_litup_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String card_txt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String corner_txt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String corner_txt_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String gift_txt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String litup_gift_frame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String nolitup_gift_frame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long weight;

    public static final class Builder extends Message.Builder<CardInfo, Builder> {
        public Resource card_bg;
        public String card_corner;
        public long card_dealline;
        public List<Gift> card_gifts;
        public long card_id;
        public long card_litup_dealline;
        public long card_litup_num;
        public String card_txt;
        public String corner_txt;
        public String corner_txt_color;
        public String gift_txt;
        public String litup_gift_frame;
        public String name;
        public String nolitup_gift_frame;
        public long weight;

        public Builder() {
            this.card_gifts = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CardInfo build() {
            return new CardInfo(Long.valueOf(this.card_id), this.name, this.card_txt, this.gift_txt, Long.valueOf(this.card_dealline), Long.valueOf(this.card_litup_dealline), Long.valueOf(this.card_litup_num), Long.valueOf(this.weight), this.card_gifts, this.litup_gift_frame, this.nolitup_gift_frame, this.card_bg, this.card_corner, this.corner_txt_color, this.corner_txt, super.buildUnknownFields());
        }

        public Builder card_bg(Resource r1) {
            this.card_bg = r1;
            return this;
        }

        public Builder card_corner(String r1) {
            this.card_corner = r1;
            return this;
        }

        public Builder card_dealline(Long r3) {
            this.card_dealline = r3.longValue();
            return this;
        }

        public Builder card_gifts(List<Gift> r1) {
            Internal.checkElementsNotNull(r1);
            this.card_gifts = r1;
            return this;
        }

        public Builder card_id(Long r3) {
            this.card_id = r3.longValue();
            return this;
        }

        public Builder card_litup_dealline(Long r3) {
            this.card_litup_dealline = r3.longValue();
            return this;
        }

        public Builder card_litup_num(Long r3) {
            this.card_litup_num = r3.longValue();
            return this;
        }

        public Builder card_txt(String r1) {
            this.card_txt = r1;
            return this;
        }

        public Builder corner_txt(String r1) {
            this.corner_txt = r1;
            return this;
        }

        public Builder corner_txt_color(String r1) {
            this.corner_txt_color = r1;
            return this;
        }

        public Builder gift_txt(String r1) {
            this.gift_txt = r1;
            return this;
        }

        public Builder litup_gift_frame(String r1) {
            this.litup_gift_frame = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder nolitup_gift_frame(String r1) {
            this.nolitup_gift_frame = r1;
            return this;
        }

        public Builder weight(Long r3) {
            this.weight = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CardInfo> r0 = ProtoAdapter.newMessageAdapter(CardInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CARD_ID = 0L;
        DEFAULT_CARD_DEALLINE = 0L;
        DEFAULT_CARD_LITUP_DEALLINE = 0L;
        DEFAULT_CARD_LITUP_NUM = 0L;
        DEFAULT_WEIGHT = 0L;
    }

    public CardInfo(Long r18, String r19, String r20, String r21, Long r22, Long r23, Long r24, Long r25, List<Gift> r26, String r27, String r28, Resource r29, String r30, String r31, String r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public CardInfo(Long r4, String r5, String r6, String r7, Long r8, Long r9, Long r10, Long r11, List<Gift> r12, String r13, String r14, Resource r15, String r16, String r17, String r18, ByteString r19) {
        super(ADAPTER, r19);
        this.card_id = r4;
        this.name = r5;
        this.card_txt = r6;
        this.gift_txt = r7;
        this.card_dealline = r8;
        this.card_litup_dealline = r9;
        this.card_litup_num = r10;
        this.weight = r11;
        this.card_gifts = Internal.immutableCopyOf("card_gifts", r12);
        this.litup_gift_frame = r13;
        this.nolitup_gift_frame = r14;
        this.card_bg = r15;
        this.card_corner = r16;
        this.corner_txt_color = r17;
        this.corner_txt = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CardInfo) == true) goto L8;
        return false;
    L8:
        CardInfo r6 = (CardInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.card_id, r6.card_id) == false) goto L41;
        if (Internal.equals(this.name, r6.name) == false) goto L41;
        if (Internal.equals(this.card_txt, r6.card_txt) == false) goto L41;
        if (Internal.equals(this.gift_txt, r6.gift_txt) == false) goto L41;
        if (Internal.equals(this.card_dealline, r6.card_dealline) == false) goto L41;
        if (Internal.equals(this.card_litup_dealline, r6.card_litup_dealline) == false) goto L41;
        if (Internal.equals(this.card_litup_num, r6.card_litup_num) == false) goto L41;
        if (Internal.equals(this.weight, r6.weight) == false) goto L41;
        if (this.card_gifts.equals(r6.card_gifts) == false) goto L41;
        if (Internal.equals(this.litup_gift_frame, r6.litup_gift_frame) == false) goto L41;
        if (Internal.equals(this.nolitup_gift_frame, r6.nolitup_gift_frame) == false) goto L41;
        if (Internal.equals(this.card_bg, r6.card_bg) == false) goto L41;
        if (Internal.equals(this.card_corner, r6.card_corner) == false) goto L41;
        if (Internal.equals(this.corner_txt_color, r6.corner_txt_color) == false) goto L41;
        if (Internal.equals(this.corner_txt, r6.corner_txt) == false) goto L41;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L61;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.card_id;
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
        String r9 = this.card_txt;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.gift_txt;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.card_dealline;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.card_litup_dealline;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.card_litup_num;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.weight;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this.card_gifts.hashCode()) * 37;
        String r27 = this.litup_gift_frame;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.nolitup_gift_frame;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Resource r33 = this.card_bg;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.card_corner;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.corner_txt_color;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.corner_txt;
        if (r42 == null) goto L59;
        r3 = r42.hashCode();
    L59:
        int r43 = r41 + r3;
        this.hashCode = r43;
        return r43;
    L55:
        r40 = 0;
        goto L56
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
    L61:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.card_id = this.card_id.longValue();
        r0.name = this.name;
        r0.card_txt = this.card_txt;
        r0.gift_txt = this.gift_txt;
        r0.card_dealline = this.card_dealline.longValue();
        r0.card_litup_dealline = this.card_litup_dealline.longValue();
        r0.card_litup_num = this.card_litup_num.longValue();
        r0.weight = this.weight.longValue();
        r0.card_gifts = Internal.copyOf(this.card_gifts);
        r0.litup_gift_frame = this.litup_gift_frame;
        r0.nolitup_gift_frame = this.nolitup_gift_frame;
        r0.card_bg = this.card_bg;
        r0.card_corner = this.card_corner;
        r0.corner_txt_color = this.corner_txt_color;
        r0.corner_txt = this.corner_txt;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
