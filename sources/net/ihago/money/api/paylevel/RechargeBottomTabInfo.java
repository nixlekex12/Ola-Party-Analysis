package net.ihago.money.api.paylevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RechargeBottomTabInfo extends AndroidMessage<RechargeBottomTabInfo, Builder> {
    public static final ProtoAdapter<RechargeBottomTabInfo> ADAPTER = null;
    public static final Parcelable.Creator<RechargeBottomTabInfo> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.paylevel.ItemInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ItemInfo> menu_infos;

    @WireField(adapter = "net.ihago.money.api.paylevel.TabInfo#ADAPTER", tag = 1)
    public final TabInfo tab_info;

    public static final class Builder extends Message.Builder<RechargeBottomTabInfo, Builder> {
        public List<ItemInfo> menu_infos;
        public TabInfo tab_info;

        public Builder() {
            this.menu_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RechargeBottomTabInfo build() {
            return new RechargeBottomTabInfo(this.tab_info, this.menu_infos, super.buildUnknownFields());
        }

        public Builder menu_infos(List<ItemInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.menu_infos = r1;
            return this;
        }

        public Builder tab_info(TabInfo r1) {
            this.tab_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RechargeBottomTabInfo> r0 = ProtoAdapter.newMessageAdapter(RechargeBottomTabInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RechargeBottomTabInfo(TabInfo r2, List<ItemInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RechargeBottomTabInfo(TabInfo r2, List<ItemInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.tab_info = r2;
        this.menu_infos = Internal.immutableCopyOf("menu_infos", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RechargeBottomTabInfo) == true) goto L8;
        return false;
    L8:
        RechargeBottomTabInfo r6 = (RechargeBottomTabInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.tab_info, r6.tab_info) == false) goto L15;
        if (this.menu_infos.equals(r6.menu_infos) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        TabInfo r2 = this.tab_info;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.menu_infos.hashCode();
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
        r0.tab_info = this.tab_info;
        r0.menu_infos = Internal.copyOf(this.menu_infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
