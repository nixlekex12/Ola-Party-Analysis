package net.ihago.ymicro.srv.gamemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameProp extends AndroidMessage<GameProp, Builder> {
    public static final ProtoAdapter<GameProp> ADAPTER = null;
    public static final Parcelable.Creator<GameProp> CREATOR = null;
    public static final Integer DEFAULT_CURRENCY_ID = null;
    public static final Long DEFAULT_PRICE = null;
    public static final Integer DEFAULT_PROP_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer currency_id;

    @WireField(adapter = "net.ihago.ymicro.srv.gamemall.PropItem#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<PropItem> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer prop_type;

    public static final class Builder extends Message.Builder<GameProp, Builder> {
        public int currency_id;
        public List<PropItem> items;
        public long price;
        public int prop_type;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameProp build() {
            return new GameProp(Integer.valueOf(this.prop_type), Integer.valueOf(this.currency_id), Long.valueOf(this.price), this.items, super.buildUnknownFields());
        }

        public Builder currency_id(Integer r1) {
            this.currency_id = r1.intValue();
            return this;
        }

        public Builder items(List<PropItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder price(Long r3) {
            this.price = r3.longValue();
            return this;
        }

        public Builder prop_type(Integer r1) {
            this.prop_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GameProp> r0 = ProtoAdapter.newMessageAdapter(GameProp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PROP_TYPE = 0;
        DEFAULT_CURRENCY_ID = 0;
        DEFAULT_PRICE = 0L;
    }

    public GameProp(Integer r7, Integer r8, Long r9, List<PropItem> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GameProp(Integer r2, Integer r3, Long r4, List<PropItem> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.prop_type = r2;
        this.currency_id = r3;
        this.price = r4;
        this.items = Internal.immutableCopyOf("items", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameProp) == true) goto L8;
        return false;
    L8:
        GameProp r6 = (GameProp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.prop_type, r6.prop_type) == false) goto L19;
        if (Internal.equals(this.currency_id, r6.currency_id) == false) goto L19;
        if (Internal.equals(this.price, r6.price) == false) goto L19;
        if (this.items.equals(r6.items) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.prop_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.currency_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.price;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.items.hashCode();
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
        r0.prop_type = this.prop_type.intValue();
        r0.currency_id = this.currency_id.intValue();
        r0.price = this.price.longValue();
        r0.items = Internal.copyOf(this.items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
