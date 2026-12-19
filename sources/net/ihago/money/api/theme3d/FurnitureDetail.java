package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FurnitureDetail extends AndroidMessage<FurnitureDetail, Builder> {
    public static final ProtoAdapter<FurnitureDetail> ADAPTER = null;
    public static final Parcelable.Creator<FurnitureDetail> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.theme3d.FurnitureData#ADAPTER", tag = 2)
    public final FurnitureData cur_info;

    @WireField(adapter = "net.ihago.money.api.theme3d.FurnitureLvDetail#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FurnitureLvDetail> detail;

    public static final class Builder extends Message.Builder<FurnitureDetail, Builder> {
        public FurnitureData cur_info;
        public List<FurnitureLvDetail> detail;

        public Builder() {
            this.detail = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FurnitureDetail build() {
            return new FurnitureDetail(this.detail, this.cur_info, super.buildUnknownFields());
        }

        public Builder cur_info(FurnitureData r1) {
            this.cur_info = r1;
            return this;
        }

        public Builder detail(List<FurnitureLvDetail> r1) {
            Internal.checkElementsNotNull(r1);
            this.detail = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FurnitureDetail> r0 = ProtoAdapter.newMessageAdapter(FurnitureDetail.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public FurnitureDetail(List<FurnitureLvDetail> r2, FurnitureData r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public FurnitureDetail(List<FurnitureLvDetail> r2, FurnitureData r3, ByteString r4) {
        super(ADAPTER, r4);
        this.detail = Internal.immutableCopyOf("detail", r2);
        this.cur_info = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FurnitureDetail) == true) goto L8;
        return false;
    L8:
        FurnitureDetail r6 = (FurnitureDetail) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.detail.equals(r6.detail) == false) goto L15;
        if (Internal.equals(this.cur_info, r6.cur_info) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.detail.hashCode()) * 37;
        FurnitureData r2 = this.cur_info;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.detail = Internal.copyOf(this.detail);
        r0.cur_info = this.cur_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
