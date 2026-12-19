package net.ihago.money.api.giftpanel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BlindGiftDesc extends AndroidMessage<BlindGiftDesc, Builder> {
    public static final ProtoAdapter<BlindGiftDesc> ADAPTER = null;
    public static final Parcelable.Creator<BlindGiftDesc> CREATOR = null;
    public static final String DEFAULT_BG_URL = "";
    public static final Integer DEFAULT_BG_URL_TYPE = null;
    public static final Long DEFAULT_CUR = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_TIPS = "";
    public static final Integer DEFAULT_TIP_STATUS = null;
    public static final Long DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer bg_url_type;

    @WireField(adapter = "net.ihago.money.api.giftpanel.GiftConf#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<GiftConf> conf;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long cur;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer tip_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tips;

    @WireField(adapter = "net.ihago.money.api.giftpanel.HighlightText#ADAPTER", tag = 7)
    public final HighlightText tips_highlight;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long total;

    public static final class Builder extends Message.Builder<BlindGiftDesc, Builder> {
        public String bg_url;
        public int bg_url_type;
        public List<GiftConf> conf;
        public long cur;
        public String jump_url;
        public int tip_status;
        public String tips;
        public HighlightText tips_highlight;
        public long total;

        public Builder() {
            this.conf = Internal.newMutableList();
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        public Builder bg_url_type(Integer r1) {
            this.bg_url_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BlindGiftDesc build() {
            return new BlindGiftDesc(this.tips, this.conf, this.jump_url, this.bg_url, Integer.valueOf(this.bg_url_type), Integer.valueOf(this.tip_status), this.tips_highlight, Long.valueOf(this.cur), Long.valueOf(this.total), super.buildUnknownFields());
        }

        public Builder conf(List<GiftConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.conf = r1;
            return this;
        }

        public Builder cur(Long r3) {
            this.cur = r3.longValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder tip_status(Integer r1) {
            this.tip_status = r1.intValue();
            return this;
        }

        public Builder tips(String r1) {
            this.tips = r1;
            return this;
        }

        public Builder tips_highlight(HighlightText r1) {
            this.tips_highlight = r1;
            return this;
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BlindGiftDesc> r0 = ProtoAdapter.newMessageAdapter(BlindGiftDesc.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BG_URL_TYPE = 0;
        DEFAULT_TIP_STATUS = 0;
        DEFAULT_CUR = 0L;
        DEFAULT_TOTAL = 0L;
    }

    public BlindGiftDesc(String r12, List<GiftConf> r13, String r14, String r15, Integer r16, Integer r17, HighlightText r18, Long r19, Long r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public BlindGiftDesc(String r2, List<GiftConf> r3, String r4, String r5, Integer r6, Integer r7, HighlightText r8, Long r9, Long r10, ByteString r11) {
        super(ADAPTER, r11);
        this.tips = r2;
        this.conf = Internal.immutableCopyOf("conf", r3);
        this.jump_url = r4;
        this.bg_url = r5;
        this.bg_url_type = r6;
        this.tip_status = r7;
        this.tips_highlight = r8;
        this.cur = r9;
        this.total = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BlindGiftDesc) == true) goto L8;
        return false;
    L8:
        BlindGiftDesc r6 = (BlindGiftDesc) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.tips, r6.tips) == false) goto L29;
        if (this.conf.equals(r6.conf) == false) goto L29;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L29;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L29;
        if (Internal.equals(this.bg_url_type, r6.bg_url_type) == false) goto L29;
        if (Internal.equals(this.tip_status, r6.tip_status) == false) goto L29;
        if (Internal.equals(this.tips_highlight, r6.tips_highlight) == false) goto L29;
        if (Internal.equals(this.cur, r6.cur) == false) goto L29;
        if (Internal.equals(this.total, r6.total) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.tips;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.conf.hashCode()) * 37;
        String r6 = this.jump_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.bg_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.bg_url_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.tip_status;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        HighlightText r18 = this.tips_highlight;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.cur;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.total;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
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
        r0.tips = this.tips;
        r0.conf = Internal.copyOf(this.conf);
        r0.jump_url = this.jump_url;
        r0.bg_url = this.bg_url;
        r0.bg_url_type = this.bg_url_type.intValue();
        r0.tip_status = this.tip_status.intValue();
        r0.tips_highlight = this.tips_highlight;
        r0.cur = this.cur.longValue();
        r0.total = this.total.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
