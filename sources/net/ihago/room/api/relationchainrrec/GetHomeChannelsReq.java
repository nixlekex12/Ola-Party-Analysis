package net.ihago.room.api.relationchainrrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetHomeChannelsReq extends AndroidMessage<GetHomeChannelsReq, Builder> {
    public static final ProtoAdapter<GetHomeChannelsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetHomeChannelsReq> CREATOR = null;
    public static final Double DEFAULT_LATITUDE = null;
    public static final Double DEFAULT_LONGITUDE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.relationchainrrec.ItemInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ItemInfo> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 3)
    public final Double latitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public final Double longitude;

    public static final class Builder extends Message.Builder<GetHomeChannelsReq, Builder> {
        public List<ItemInfo> items;
        public double latitude;
        public double longitude;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHomeChannelsReq build() {
            return new GetHomeChannelsReq(this.items, Double.valueOf(this.longitude), Double.valueOf(this.latitude), super.buildUnknownFields());
        }

        public Builder items(List<ItemInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder latitude(Double r3) {
            this.latitude = r3.doubleValue();
            return this;
        }

        public Builder longitude(Double r3) {
            this.longitude = r3.doubleValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetHomeChannelsReq> r0 = ProtoAdapter.newMessageAdapter(GetHomeChannelsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Double r1 = Double.valueOf(0.0d);
        DEFAULT_LONGITUDE = r1;
        DEFAULT_LATITUDE = r1;
    }

    public GetHomeChannelsReq(List<ItemInfo> r2, Double r3, Double r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetHomeChannelsReq(List<ItemInfo> r2, Double r3, Double r4, ByteString r5) {
        super(ADAPTER, r5);
        this.items = Internal.immutableCopyOf("items", r2);
        this.longitude = r3;
        this.latitude = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHomeChannelsReq) == true) goto L8;
        return false;
    L8:
        GetHomeChannelsReq r6 = (GetHomeChannelsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.items.equals(r6.items) == false) goto L17;
        if (Internal.equals(this.longitude, r6.longitude) == false) goto L17;
        if (Internal.equals(this.latitude, r6.latitude) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.items.hashCode()) * 37;
        Double r2 = this.longitude;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Double r6 = this.latitude;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.items = Internal.copyOf(this.items);
        r0.longitude = this.longitude.doubleValue();
        r0.latitude = this.latitude.doubleValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
