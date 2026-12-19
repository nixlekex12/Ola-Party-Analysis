package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SuitInfo extends AndroidMessage<SuitInfo, Builder> {
    public static final ProtoAdapter<SuitInfo> ADAPTER = null;
    public static final Parcelable.Creator<SuitInfo> CREATOR = null;
    public static final String DEFAULT_COVER_URL = "";
    public static final String DEFAULT_OPAQUE_COVER_URL = "";
    public static final Long DEFAULT_PRICE = null;
    public static final Long DEFAULT_SUIT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cover_url;

    @WireField(adapter = "net.ihago.money.api.dressup.SuitItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<SuitItem> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String opaque_cover_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long suit_id;

    public static final class Builder extends Message.Builder<SuitInfo, Builder> {
        public String cover_url;
        public List<SuitItem> items;
        public String opaque_cover_url;
        public long price;
        public long suit_id;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SuitInfo build() {
            return new SuitInfo(this.items, this.cover_url, Long.valueOf(this.price), Long.valueOf(this.suit_id), this.opaque_cover_url, super.buildUnknownFields());
        }

        public Builder cover_url(String r1) {
            this.cover_url = r1;
            return this;
        }

        public Builder items(List<SuitItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder opaque_cover_url(String r1) {
            this.opaque_cover_url = r1;
            return this;
        }

        public Builder price(Long r3) {
            this.price = r3.longValue();
            return this;
        }

        public Builder suit_id(Long r3) {
            this.suit_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SuitInfo> r0 = ProtoAdapter.newMessageAdapter(SuitInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PRICE = 0L;
        DEFAULT_SUIT_ID = 0L;
    }

    public SuitInfo(List<SuitItem> r8, String r9, Long r10, Long r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public SuitInfo(List<SuitItem> r2, String r3, Long r4, Long r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.items = Internal.immutableCopyOf("items", r2);
        this.cover_url = r3;
        this.price = r4;
        this.suit_id = r5;
        this.opaque_cover_url = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SuitInfo) == true) goto L8;
        return false;
    L8:
        SuitInfo r6 = (SuitInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (this.items.equals(r6.items) == false) goto L21;
        if (Internal.equals(this.cover_url, r6.cover_url) == false) goto L21;
        if (Internal.equals(this.price, r6.price) == false) goto L21;
        if (Internal.equals(this.suit_id, r6.suit_id) == false) goto L21;
        if (Internal.equals(this.opaque_cover_url, r6.opaque_cover_url) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = ((unknownFields().hashCode() * 37) + this.items.hashCode()) * 37;
        String r2 = this.cover_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.price;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.suit_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.opaque_cover_url;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.cover_url = this.cover_url;
        r0.price = this.price.longValue();
        r0.suit_id = this.suit_id.longValue();
        r0.opaque_cover_url = this.opaque_cover_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
