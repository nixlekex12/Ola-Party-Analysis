package net.ihago.money.api.privilegemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomBackgroundGoodsTab extends AndroidMessage<RoomBackgroundGoodsTab, Builder> {
    public static final ProtoAdapter<RoomBackgroundGoodsTab> ADAPTER = null;
    public static final Parcelable.Creator<RoomBackgroundGoodsTab> CREATOR = null;
    public static final String DEFAULT_TAB_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.privilegemall.RoomBackgroundGoods#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<RoomBackgroundGoods> goods;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tab_name;

    public static final class Builder extends Message.Builder<RoomBackgroundGoodsTab, Builder> {
        public List<RoomBackgroundGoods> goods;
        public String tab_name;

        public Builder() {
            this.goods = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomBackgroundGoodsTab build() {
            return new RoomBackgroundGoodsTab(this.tab_name, this.goods, super.buildUnknownFields());
        }

        public Builder goods(List<RoomBackgroundGoods> r1) {
            Internal.checkElementsNotNull(r1);
            this.goods = r1;
            return this;
        }

        public Builder tab_name(String r1) {
            this.tab_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomBackgroundGoodsTab> r0 = ProtoAdapter.newMessageAdapter(RoomBackgroundGoodsTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RoomBackgroundGoodsTab(String r2, List<RoomBackgroundGoods> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RoomBackgroundGoodsTab(String r2, List<RoomBackgroundGoods> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.tab_name = r2;
        this.goods = Internal.immutableCopyOf("goods", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomBackgroundGoodsTab) == true) goto L8;
        return false;
    L8:
        RoomBackgroundGoodsTab r6 = (RoomBackgroundGoodsTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.tab_name, r6.tab_name) == false) goto L15;
        if (this.goods.equals(r6.goods) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.tab_name;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.goods.hashCode();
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
        r0.tab_name = this.tab_name;
        r0.goods = Internal.copyOf(this.goods);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
