package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TabCard extends AndroidMessage<TabCard, Builder> {
    public static final ProtoAdapter<TabCard> ADAPTER = null;
    public static final Parcelable.Creator<TabCard> CREATOR = null;
    public static final Long DEFAULT_TAB_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.OpChannelCard#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<OpChannelCard> cards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tab_id;

    public static final class Builder extends Message.Builder<TabCard, Builder> {
        public List<OpChannelCard> cards;
        public long tab_id;

        public Builder() {
            this.cards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TabCard build() {
            return new TabCard(Long.valueOf(this.tab_id), this.cards, super.buildUnknownFields());
        }

        public Builder cards(List<OpChannelCard> r1) {
            Internal.checkElementsNotNull(r1);
            this.cards = r1;
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TabCard> r0 = ProtoAdapter.newMessageAdapter(TabCard.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_ID = 0L;
    }

    public TabCard(Long r2, List<OpChannelCard> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public TabCard(Long r2, List<OpChannelCard> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.tab_id = r2;
        this.cards = Internal.immutableCopyOf("cards", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TabCard) == true) goto L8;
        return false;
    L8:
        TabCard r6 = (TabCard) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L15;
        if (this.cards.equals(r6.cards) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.tab_id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.cards.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tab_id = this.tab_id.longValue();
        r0.cards = Internal.copyOf(this.cards);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
