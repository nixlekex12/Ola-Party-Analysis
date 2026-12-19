package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomDynamicBannerGiftAndBubble extends AndroidMessage<RoomDynamicBannerGiftAndBubble, Builder> {
    public static final ProtoAdapter<RoomDynamicBannerGiftAndBubble> ADAPTER = null;
    public static final Parcelable.Creator<RoomDynamicBannerGiftAndBubble> CREATOR = null;
    public static final Long DEFAULT_GIFT_ID = null;
    public static final Boolean DEFAULT_PACKAGE_FIRST = null;
    public static final String DEFAULT_PIC_URL = "";
    public static final String DEFAULT_TEXT = "";
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long gift_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean package_first;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    public static final class Builder extends Message.Builder<RoomDynamicBannerGiftAndBubble, Builder> {
        public long gift_id;
        public boolean package_first;
        public String pic_url;
        public String text;
        public String url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomDynamicBannerGiftAndBubble build() {
            return new RoomDynamicBannerGiftAndBubble(this.pic_url, this.text, this.url, Long.valueOf(this.gift_id), Boolean.valueOf(this.package_first), super.buildUnknownFields());
        }

        public Builder gift_id(Long r3) {
            this.gift_id = r3.longValue();
            return this;
        }

        public Builder package_first(Boolean r1) {
            this.package_first = r1.booleanValue();
            return this;
        }

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomDynamicBannerGiftAndBubble> r0 = ProtoAdapter.newMessageAdapter(RoomDynamicBannerGiftAndBubble.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIFT_ID = 0L;
        DEFAULT_PACKAGE_FIRST = Boolean.FALSE;
    }

    public RoomDynamicBannerGiftAndBubble(String r8, String r9, String r10, Long r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public RoomDynamicBannerGiftAndBubble(String r2, String r3, String r4, Long r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.pic_url = r2;
        this.text = r3;
        this.url = r4;
        this.gift_id = r5;
        this.package_first = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomDynamicBannerGiftAndBubble) == true) goto L8;
        return false;
    L8:
        RoomDynamicBannerGiftAndBubble r6 = (RoomDynamicBannerGiftAndBubble) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L21;
        if (Internal.equals(this.text, r6.text) == false) goto L21;
        if (Internal.equals(this.url, r6.url) == false) goto L21;
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L21;
        if (Internal.equals(this.package_first, r6.package_first) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pic_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.text;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.gift_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.package_first;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.pic_url = this.pic_url;
        r0.text = this.text;
        r0.url = this.url;
        r0.gift_id = this.gift_id.longValue();
        r0.package_first = this.package_first.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
