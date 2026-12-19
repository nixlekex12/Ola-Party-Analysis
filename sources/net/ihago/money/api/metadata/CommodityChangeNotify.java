package net.ihago.money.api.metadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.money.api.globalmetadata.Commodity;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CommodityChangeNotify extends AndroidMessage<CommodityChangeNotify, Builder> {
    public static final ProtoAdapter<CommodityChangeNotify> ADAPTER = null;
    public static final Parcelable.Creator<CommodityChangeNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    /* JADX INFO: renamed from: commodity, reason: collision with root package name */
    @WireField(adapter = "net.ihago.money.api.globalmetadata.Commodity#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Commodity> f1035commodity;

    public static final class Builder extends Message.Builder<CommodityChangeNotify, Builder> {

        /* JADX INFO: renamed from: commodity, reason: collision with root package name */
        public List<Commodity> f1036commodity;

        public Builder() {
            this.f1036commodity = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CommodityChangeNotify build() {
            return new CommodityChangeNotify(this.f1036commodity, super.buildUnknownFields());
        }

        public Builder commodity(List<Commodity> r1) {
            Internal.checkElementsNotNull(r1);
            this.f1036commodity = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CommodityChangeNotify> r0 = ProtoAdapter.newMessageAdapter(CommodityChangeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CommodityChangeNotify(List<Commodity> r2) {
        this(r2, ByteString.EMPTY);
    }

    public CommodityChangeNotify(List<Commodity> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.f1035commodity = Internal.immutableCopyOf("commodity", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommodityChangeNotify) == true) goto L8;
        return false;
    L8:
        CommodityChangeNotify r6 = (CommodityChangeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.f1035commodity.equals(r6.f1035commodity) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.f1035commodity.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.f1036commodity = Internal.copyOf(this.f1035commodity);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
