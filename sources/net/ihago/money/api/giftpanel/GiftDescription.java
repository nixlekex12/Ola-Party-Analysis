package net.ihago.money.api.giftpanel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftDescription extends AndroidMessage<GiftDescription, Builder> {
    public static final ProtoAdapter<GiftDescription> ADAPTER = null;
    public static final Parcelable.Creator<GiftDescription> CREATOR = null;
    public static final Integer DEFAULT_GIFT_ID = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_LEFT_TEXT = "";
    public static final String DEFAULT_RIGHT_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer gift_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String left_text;

    @WireField(adapter = "net.ihago.money.api.giftpanel.HighlightText#ADAPTER", label = WireField.Label.REPEATED, tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final List<HighlightText> right_highlights;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final Map<String, String> right_pics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String right_text;

    public static final class Builder extends Message.Builder<GiftDescription, Builder> {
        public int gift_id;
        public String jump_url;
        public String left_text;
        public List<HighlightText> right_highlights;
        public Map<String, String> right_pics;
        public String right_text;

        public Builder() {
            this.right_pics = Internal.newMutableMap();
            this.right_highlights = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftDescription build() {
            return new GiftDescription(Integer.valueOf(this.gift_id), this.left_text, this.right_text, this.right_pics, this.right_highlights, this.jump_url, super.buildUnknownFields());
        }

        public Builder gift_id(Integer r1) {
            this.gift_id = r1.intValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder left_text(String r1) {
            this.left_text = r1;
            return this;
        }

        public Builder right_highlights(List<HighlightText> r1) {
            Internal.checkElementsNotNull(r1);
            this.right_highlights = r1;
            return this;
        }

        public Builder right_pics(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.right_pics = r1;
            return this;
        }

        public Builder right_text(String r1) {
            this.right_text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GiftDescription> r0 = ProtoAdapter.newMessageAdapter(GiftDescription.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIFT_ID = 0;
    }

    public GiftDescription(Integer r9, String r10, String r11, Map<String, String> r12, List<HighlightText> r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GiftDescription(Integer r2, String r3, String r4, Map<String, String> r5, List<HighlightText> r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.gift_id = r2;
        this.left_text = r3;
        this.right_text = r4;
        this.right_pics = Internal.immutableCopyOf("right_pics", r5);
        this.right_highlights = Internal.immutableCopyOf("right_highlights", r6);
        this.jump_url = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftDescription) == true) goto L8;
        return false;
    L8:
        GiftDescription r6 = (GiftDescription) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L23;
        if (Internal.equals(this.left_text, r6.left_text) == false) goto L23;
        if (Internal.equals(this.right_text, r6.right_text) == false) goto L23;
        if (this.right_pics.equals(r6.right_pics) == false) goto L23;
        if (this.right_highlights.equals(r6.right_highlights) == false) goto L23;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.gift_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.left_text;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.right_text;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((((r8 + r10) * 37) + this.right_pics.hashCode()) * 37) + this.right_highlights.hashCode()) * 37;
        String r12 = this.jump_url;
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
        r0.gift_id = this.gift_id.intValue();
        r0.left_text = this.left_text;
        r0.right_text = this.right_text;
        r0.right_pics = Internal.copyOf(this.right_pics);
        r0.right_highlights = Internal.copyOf(this.right_highlights);
        r0.jump_url = this.jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
