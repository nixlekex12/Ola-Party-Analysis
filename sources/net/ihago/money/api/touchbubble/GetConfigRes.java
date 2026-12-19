package net.ihago.money.api.touchbubble;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final String DEFAULT_FREE_GIFT_ICON_URL = "";
    public static final Boolean DEFAULT_HAS_FREE_GIFT = null;
    public static final Integer DEFAULT_SEND_BUBBLE_INTERVAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.touchbubble.BubbleInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<BubbleInfo> bubble_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String free_gift_icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean has_free_gift;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer send_bubble_interval;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public List<BubbleInfo> bubble_list;
        public String free_gift_icon_url;
        public boolean has_free_gift;
        public Result result;
        public int send_bubble_interval;

        public Builder() {
            this.bubble_list = Internal.newMutableList();
        }

        public Builder bubble_list(List<BubbleInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.bubble_list = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, this.bubble_list, Integer.valueOf(this.send_bubble_interval), Boolean.valueOf(this.has_free_gift), this.free_gift_icon_url, super.buildUnknownFields());
        }

        public Builder free_gift_icon_url(String r1) {
            this.free_gift_icon_url = r1;
            return this;
        }

        public Builder has_free_gift(Boolean r1) {
            this.has_free_gift = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder send_bubble_interval(Integer r1) {
            this.send_bubble_interval = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEND_BUBBLE_INTERVAL = 0;
        DEFAULT_HAS_FREE_GIFT = Boolean.FALSE;
    }

    public GetConfigRes(Result r8, List<BubbleInfo> r9, Integer r10, Boolean r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, List<BubbleInfo> r3, Integer r4, Boolean r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.bubble_list = Internal.immutableCopyOf("bubble_list", r3);
        this.send_bubble_interval = r4;
        this.has_free_gift = r5;
        this.free_gift_icon_url = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.bubble_list.equals(r6.bubble_list) == false) goto L21;
        if (Internal.equals(this.send_bubble_interval, r6.send_bubble_interval) == false) goto L21;
        if (Internal.equals(this.has_free_gift, r6.has_free_gift) == false) goto L21;
        if (Internal.equals(this.free_gift_icon_url, r6.free_gift_icon_url) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.bubble_list.hashCode()) * 37;
        Integer r6 = this.send_bubble_interval;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.has_free_gift;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.free_gift_icon_url;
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
        r0.result = this.result;
        r0.bubble_list = Internal.copyOf(this.bubble_list);
        r0.send_bubble_interval = this.send_bubble_interval.intValue();
        r0.has_free_gift = this.has_free_gift.booleanValue();
        r0.free_gift_icon_url = this.free_gift_icon_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
