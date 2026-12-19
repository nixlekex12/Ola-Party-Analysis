package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UGCInfo extends AndroidMessage<UGCInfo, Builder> {
    public static final ProtoAdapter<UGCInfo> ADAPTER = null;
    public static final Parcelable.Creator<UGCInfo> CREATOR = null;
    public static final Long DEFAULT_BASE_COMMODITY_ID = null;
    public static final String DEFAULT_COLOR = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long base_commodity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String color;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.UGCResource#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<UGCResource> resources;

    public static final class Builder extends Message.Builder<UGCInfo, Builder> {
        public long base_commodity_id;
        public String color;
        public List<UGCResource> resources;

        public Builder() {
            this.resources = Internal.newMutableList();
        }

        public Builder base_commodity_id(Long r3) {
            this.base_commodity_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UGCInfo build() {
            return new UGCInfo(Long.valueOf(this.base_commodity_id), this.color, this.resources, super.buildUnknownFields());
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder resources(List<UGCResource> r1) {
            Internal.checkElementsNotNull(r1);
            this.resources = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UGCInfo> r0 = ProtoAdapter.newMessageAdapter(UGCInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BASE_COMMODITY_ID = 0L;
    }

    public UGCInfo(Long r2, String r3, List<UGCResource> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public UGCInfo(Long r2, String r3, List<UGCResource> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.base_commodity_id = r2;
        this.color = r3;
        this.resources = Internal.immutableCopyOf("resources", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UGCInfo) == true) goto L8;
        return false;
    L8:
        UGCInfo r6 = (UGCInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.base_commodity_id, r6.base_commodity_id) == false) goto L17;
        if (Internal.equals(this.color, r6.color) == false) goto L17;
        if (this.resources.equals(r6.resources) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.base_commodity_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.color;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.resources.hashCode();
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
        r0.base_commodity_id = this.base_commodity_id.longValue();
        r0.color = this.color;
        r0.resources = Internal.copyOf(this.resources);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
