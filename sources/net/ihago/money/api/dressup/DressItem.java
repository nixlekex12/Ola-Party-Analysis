package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DressItem extends AndroidMessage<DressItem, Builder> {
    public static final ProtoAdapter<DressItem> ADAPTER = null;
    public static final Parcelable.Creator<DressItem> CREATOR = null;
    public static final Integer DEFAULT_CATEGORY = null;
    public static final String DEFAULT_COLOR = "";
    public static final Long DEFAULT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    public static final class Builder extends Message.Builder<DressItem, Builder> {
        public int category;
        public String color;
        public long id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DressItem build() {
            return new DressItem(Long.valueOf(this.id), Integer.valueOf(this.category), this.color, super.buildUnknownFields());
        }

        public Builder category(Integer r1) {
            this.category = r1.intValue();
            return this;
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DressItem> r0 = ProtoAdapter.newMessageAdapter(DressItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_CATEGORY = 0;
    }

    public DressItem(Long r2, Integer r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public DressItem(Long r2, Integer r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.id = r2;
        this.category = r3;
        this.color = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DressItem) == true) goto L8;
        return false;
    L8:
        DressItem r6 = (DressItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L17;
        if (Internal.equals(this.category, r6.category) == false) goto L17;
        if (Internal.equals(this.color, r6.color) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.category;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.color;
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
        r0.id = this.id.longValue();
        r0.category = this.category.intValue();
        r0.color = this.color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
