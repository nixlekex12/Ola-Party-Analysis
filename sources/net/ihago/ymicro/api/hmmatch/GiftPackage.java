package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftPackage extends AndroidMessage<GiftPackage, Builder> {
    public static final ProtoAdapter<GiftPackage> ADAPTER = null;
    public static final Parcelable.Creator<GiftPackage> CREATOR = null;
    public static final Long DEFAULT_ID = null;
    public static final Long DEFAULT_PRICE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Reward> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long price;

    public static final class Builder extends Message.Builder<GiftPackage, Builder> {
        public long id;
        public List<Reward> items;
        public long price;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftPackage build() {
            return new GiftPackage(Long.valueOf(this.id), Long.valueOf(this.price), this.items, super.buildUnknownFields());
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder items(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder price(Long r3) {
            this.price = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiftPackage> r0 = ProtoAdapter.newMessageAdapter(GiftPackage.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_PRICE = 0L;
    }

    public GiftPackage(Long r2, Long r3, List<Reward> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GiftPackage(Long r2, Long r3, List<Reward> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.id = r2;
        this.price = r3;
        this.items = Internal.immutableCopyOf("items", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftPackage) == true) goto L8;
        return false;
    L8:
        GiftPackage r6 = (GiftPackage) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L17;
        if (Internal.equals(this.price, r6.price) == false) goto L17;
        if (this.items.equals(r6.items) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.price;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.items.hashCode();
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
        r0.id = this.id.longValue();
        r0.price = this.price.longValue();
        r0.items = Internal.copyOf(this.items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
