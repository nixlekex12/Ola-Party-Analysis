package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemAdvertising extends AndroidMessage<ItemAdvertising, Builder> {
    public static final ProtoAdapter<ItemAdvertising> ADAPTER = null;
    public static final Parcelable.Creator<ItemAdvertising> CREATOR = null;
    public static final Integer DEFAULT_AD_LOC_ID = null;
    public static final Integer DEFAULT_REPLACE_POS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer ad_loc_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer replace_pos;

    public static final class Builder extends Message.Builder<ItemAdvertising, Builder> {
        public int ad_loc_id;
        public int replace_pos;

        public Builder() {
        }

        public Builder ad_loc_id(Integer r1) {
            this.ad_loc_id = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemAdvertising build() {
            return new ItemAdvertising(Integer.valueOf(this.ad_loc_id), Integer.valueOf(this.replace_pos), super.buildUnknownFields());
        }

        public Builder replace_pos(Integer r1) {
            this.replace_pos = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ItemAdvertising> r0 = ProtoAdapter.newMessageAdapter(ItemAdvertising.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AD_LOC_ID = 0;
        DEFAULT_REPLACE_POS = 0;
    }

    public ItemAdvertising(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ItemAdvertising(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.ad_loc_id = r2;
        this.replace_pos = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemAdvertising) == true) goto L8;
        return false;
    L8:
        ItemAdvertising r6 = (ItemAdvertising) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.ad_loc_id, r6.ad_loc_id) == false) goto L15;
        if (Internal.equals(this.replace_pos, r6.replace_pos) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.ad_loc_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.replace_pos;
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
        r0.ad_loc_id = this.ad_loc_id.intValue();
        r0.replace_pos = this.replace_pos.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
