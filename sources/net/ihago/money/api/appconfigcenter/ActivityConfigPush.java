package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ActivityConfigPush extends AndroidMessage<ActivityConfigPush, Builder> {
    public static final ProtoAdapter<ActivityConfigPush> ADAPTER = null;
    public static final Parcelable.Creator<ActivityConfigPush> CREATOR = null;
    public static final PushUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.BubbleNotify#ADAPTER", tag = 6)
    public final BubbleNotify bubble_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.RoomDynamicBannerGiftAndBubble#ADAPTER", tag = 8)
    public final RoomDynamicBannerGiftAndBubble room_dynamic_banner_gift_and_bubble;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.RoomDynamicBannerGift#ADAPTER", tag = 7)
    public final RoomDynamicBannerGift room_dynamic_gift;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.ActivityBannerNotify#ADAPTER", tag = 4)
    public final ActivityBannerNotify room_dynamic_notify;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.RoomDynamicBannerShake#ADAPTER", tag = 5)
    public final RoomDynamicBannerShake room_dynamic_shake;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.RoomRightBannerNotify#ADAPTER", tag = 3)
    public final RoomRightBannerNotify room_right_notify;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.PushUri#ADAPTER", tag = 2)
    public final PushUri uri;

    public static final class Builder extends Message.Builder<ActivityConfigPush, Builder> {
        private int _uri_value;
        public BubbleNotify bubble_notify;
        public Header header;
        public RoomDynamicBannerGiftAndBubble room_dynamic_banner_gift_and_bubble;
        public RoomDynamicBannerGift room_dynamic_gift;
        public ActivityBannerNotify room_dynamic_notify;
        public RoomDynamicBannerShake room_dynamic_shake;
        public RoomRightBannerNotify room_right_notify;
        public PushUri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder bubble_notify(BubbleNotify r1) {
            this.bubble_notify = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActivityConfigPush build() {
            return new ActivityConfigPush(this.header, this.uri, this._uri_value, this.room_right_notify, this.room_dynamic_notify, this.room_dynamic_shake, this.bubble_notify, this.room_dynamic_gift, this.room_dynamic_banner_gift_and_bubble, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder room_dynamic_banner_gift_and_bubble(RoomDynamicBannerGiftAndBubble r1) {
            this.room_dynamic_banner_gift_and_bubble = r1;
            return this;
        }

        public Builder room_dynamic_gift(RoomDynamicBannerGift r1) {
            this.room_dynamic_gift = r1;
            return this;
        }

        public Builder room_dynamic_notify(ActivityBannerNotify r1) {
            this.room_dynamic_notify = r1;
            return this;
        }

        public Builder room_dynamic_shake(RoomDynamicBannerShake r1) {
            this.room_dynamic_shake = r1;
            return this;
        }

        public Builder room_right_notify(RoomRightBannerNotify r1) {
            this.room_right_notify = r1;
            return this;
        }

        public Builder uri(PushUri r2) {
            this.uri = r2;
            if (r2 == PushUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<ActivityConfigPush> r0 = ProtoAdapter.newMessageAdapter(ActivityConfigPush.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = PushUri.UriNotUse;
    }

    public ActivityConfigPush(Header r12, PushUri r13, int r14, RoomRightBannerNotify r15, ActivityBannerNotify r16, RoomDynamicBannerShake r17, BubbleNotify r18, RoomDynamicBannerGift r19, RoomDynamicBannerGiftAndBubble r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public ActivityConfigPush(Header r2, PushUri r3, int r4, RoomRightBannerNotify r5, ActivityBannerNotify r6, RoomDynamicBannerShake r7, BubbleNotify r8, RoomDynamicBannerGift r9, RoomDynamicBannerGiftAndBubble r10, ByteString r11) {
        super(ADAPTER, r11);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.room_right_notify = r5;
        this.room_dynamic_notify = r6;
        this.room_dynamic_shake = r7;
        this.bubble_notify = r8;
        this.room_dynamic_gift = r9;
        this.room_dynamic_banner_gift_and_bubble = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActivityConfigPush) == true) goto L8;
        return false;
    L8:
        ActivityConfigPush r6 = (ActivityConfigPush) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L29;
        if (Internal.equals(this.uri, r6.uri) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L29;
        if (Internal.equals(this.room_right_notify, r6.room_right_notify) == false) goto L29;
        if (Internal.equals(this.room_dynamic_notify, r6.room_dynamic_notify) == false) goto L29;
        if (Internal.equals(this.room_dynamic_shake, r6.room_dynamic_shake) == false) goto L29;
        if (Internal.equals(this.bubble_notify, r6.bubble_notify) == false) goto L29;
        if (Internal.equals(this.room_dynamic_gift, r6.room_dynamic_gift) == false) goto L29;
        if (Internal.equals(this.room_dynamic_banner_gift_and_bubble, r6.room_dynamic_banner_gift_and_bubble) == false) goto L29;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PushUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        RoomRightBannerNotify r9 = this.room_right_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ActivityBannerNotify r12 = this.room_dynamic_notify;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        RoomDynamicBannerShake r15 = this.room_dynamic_shake;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        BubbleNotify r18 = this.bubble_notify;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        RoomDynamicBannerGift r21 = this.room_dynamic_gift;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        RoomDynamicBannerGiftAndBubble r24 = this.room_dynamic_banner_gift_and_bubble;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.room_right_notify = this.room_right_notify;
        r0.room_dynamic_notify = this.room_dynamic_notify;
        r0.room_dynamic_shake = this.room_dynamic_shake;
        r0.bubble_notify = this.bubble_notify;
        r0.room_dynamic_gift = this.room_dynamic_gift;
        r0.room_dynamic_banner_gift_and_bubble = this.room_dynamic_banner_gift_and_bubble;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
