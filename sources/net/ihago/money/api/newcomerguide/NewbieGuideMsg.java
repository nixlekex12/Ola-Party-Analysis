package net.ihago.money.api.newcomerguide;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NewbieGuideMsg extends AndroidMessage<NewbieGuideMsg, Builder> {
    public static final ProtoAdapter<NewbieGuideMsg> ADAPTER = null;
    public static final Parcelable.Creator<NewbieGuideMsg> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.newcomerguide.GiftPanelBubbleMsg#ADAPTER", tag = 11)
    public final GiftPanelBubbleMsg gift_panel_bubble;

    @WireField(adapter = "net.ihago.money.api.newcomerguide.GiftPanelIconMsg#ADAPTER", tag = 10)
    public final GiftPanelIconMsg gift_panel_icon;

    @WireField(adapter = "net.ihago.money.api.newcomerguide.GiftPanelPopUpMsg#ADAPTER", tag = 12)
    public final GiftPanelPopUpMsg gift_panel_pop_up;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<NewbieGuideMsg, Builder> {
        public GiftPanelBubbleMsg gift_panel_bubble;
        public GiftPanelIconMsg gift_panel_icon;
        public GiftPanelPopUpMsg gift_panel_pop_up;
        public Header header;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NewbieGuideMsg build() {
            return new NewbieGuideMsg(this.header, Integer.valueOf(this.uri), this.gift_panel_icon, this.gift_panel_bubble, this.gift_panel_pop_up, super.buildUnknownFields());
        }

        public Builder gift_panel_bubble(GiftPanelBubbleMsg r1) {
            this.gift_panel_bubble = r1;
            return this;
        }

        public Builder gift_panel_icon(GiftPanelIconMsg r1) {
            this.gift_panel_icon = r1;
            return this;
        }

        public Builder gift_panel_pop_up(GiftPanelPopUpMsg r1) {
            this.gift_panel_pop_up = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NewbieGuideMsg> r0 = ProtoAdapter.newMessageAdapter(NewbieGuideMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public NewbieGuideMsg(Header r8, Integer r9, GiftPanelIconMsg r10, GiftPanelBubbleMsg r11, GiftPanelPopUpMsg r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public NewbieGuideMsg(Header r2, Integer r3, GiftPanelIconMsg r4, GiftPanelBubbleMsg r5, GiftPanelPopUpMsg r6, ByteString r7) {
        super(ADAPTER, r7);
        this.header = r2;
        this.uri = r3;
        this.gift_panel_icon = r4;
        this.gift_panel_bubble = r5;
        this.gift_panel_pop_up = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NewbieGuideMsg) == true) goto L8;
        return false;
    L8:
        NewbieGuideMsg r6 = (NewbieGuideMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L21;
        if (Internal.equals(this.uri, r6.uri) == false) goto L21;
        if (Internal.equals(this.gift_panel_icon, r6.gift_panel_icon) == false) goto L21;
        if (Internal.equals(this.gift_panel_bubble, r6.gift_panel_bubble) == false) goto L21;
        if (Internal.equals(this.gift_panel_pop_up, r6.gift_panel_pop_up) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        GiftPanelIconMsg r9 = this.gift_panel_icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GiftPanelBubbleMsg r12 = this.gift_panel_bubble;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GiftPanelPopUpMsg r15 = this.gift_panel_pop_up;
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
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.gift_panel_icon = this.gift_panel_icon;
        r0.gift_panel_bubble = this.gift_panel_bubble;
        r0.gift_panel_pop_up = this.gift_panel_pop_up;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
