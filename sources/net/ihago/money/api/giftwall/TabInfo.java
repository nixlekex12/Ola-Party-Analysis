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
public final class TabInfo extends AndroidMessage<TabInfo, Builder> {
    public static final ProtoAdapter<TabInfo> ADAPTER = null;
    public static final Parcelable.Creator<TabInfo> CREATOR = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_TAB_ID = null;
    public static final Long DEFAULT_WEIGHT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.giftwall.CardInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<CardInfo> card_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long weight;

    public static final class Builder extends Message.Builder<TabInfo, Builder> {
        public List<CardInfo> card_infos;
        public String name;
        public long tab_id;
        public long weight;

        public Builder() {
            this.card_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TabInfo build() {
            return new TabInfo(Long.valueOf(this.tab_id), this.name, this.card_infos, Long.valueOf(this.weight), super.buildUnknownFields());
        }

        public Builder card_infos(List<CardInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.card_infos = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder weight(Long r3) {
            this.weight = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TabInfo> r0 = ProtoAdapter.newMessageAdapter(TabInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_ID = 0L;
        DEFAULT_WEIGHT = 0L;
    }

    public TabInfo(Long r7, String r8, List<CardInfo> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public TabInfo(Long r2, String r3, List<CardInfo> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.tab_id = r2;
        this.name = r3;
        this.card_infos = Internal.immutableCopyOf("card_infos", r4);
        this.weight = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TabInfo) == true) goto L8;
        return false;
    L8:
        TabInfo r6 = (TabInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L19;
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        if (this.card_infos.equals(r6.card_infos) == false) goto L19;
        if (Internal.equals(this.weight, r6.weight) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.tab_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.card_infos.hashCode()) * 37;
        Long r9 = this.weight;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.name = this.name;
        r0.card_infos = Internal.copyOf(this.card_infos);
        r0.weight = this.weight.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
