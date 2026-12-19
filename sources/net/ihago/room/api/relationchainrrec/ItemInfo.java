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
public final class ItemInfo extends AndroidMessage<ItemInfo, Builder> {
    public static final ProtoAdapter<ItemInfo> ADAPTER = null;
    public static final Parcelable.Creator<ItemInfo> CREATOR = null;
    public static final String DEFAULT_ITEM_ID = "";
    public static final Integer DEFAULT_ITEM_TYPE = null;
    public static final Long DEFAULT_ROOM_COUNT = null;
    public static final Integer DEFAULT_STYLE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> cat_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> game_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer item_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long room_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer style_type;

    public static final class Builder extends Message.Builder<ItemInfo, Builder> {
        public List<Integer> cat_ids;
        public List<String> game_ids;
        public String item_id;
        public int item_type;
        public long room_count;
        public int style_type;

        public Builder() {
            this.cat_ids = Internal.newMutableList();
            this.game_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemInfo build() {
            return new ItemInfo(this.item_id, this.cat_ids, Long.valueOf(this.room_count), Integer.valueOf(this.style_type), this.game_ids, Integer.valueOf(this.item_type), super.buildUnknownFields());
        }

        public Builder cat_ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.cat_ids = r1;
            return this;
        }

        public Builder game_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.game_ids = r1;
            return this;
        }

        public Builder item_id(String r1) {
            this.item_id = r1;
            return this;
        }

        public Builder item_type(Integer r1) {
            this.item_type = r1.intValue();
            return this;
        }

        public Builder room_count(Long r3) {
            this.room_count = r3.longValue();
            return this;
        }

        public Builder style_type(Integer r1) {
            this.style_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ItemInfo> r0 = ProtoAdapter.newMessageAdapter(ItemInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ROOM_COUNT = 0L;
        DEFAULT_STYLE_TYPE = 0;
        DEFAULT_ITEM_TYPE = 0;
    }

    public ItemInfo(String r9, List<Integer> r10, Long r11, Integer r12, List<String> r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ItemInfo(String r2, List<Integer> r3, Long r4, Integer r5, List<String> r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.item_id = r2;
        this.cat_ids = Internal.immutableCopyOf("cat_ids", r3);
        this.room_count = r4;
        this.style_type = r5;
        this.game_ids = Internal.immutableCopyOf("game_ids", r6);
        this.item_type = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemInfo) == true) goto L8;
        return false;
    L8:
        ItemInfo r6 = (ItemInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L23;
        if (this.cat_ids.equals(r6.cat_ids) == false) goto L23;
        if (Internal.equals(this.room_count, r6.room_count) == false) goto L23;
        if (Internal.equals(this.style_type, r6.style_type) == false) goto L23;
        if (this.game_ids.equals(r6.game_ids) == false) goto L23;
        if (Internal.equals(this.item_type, r6.item_type) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.item_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.cat_ids.hashCode()) * 37;
        Long r6 = this.room_count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.style_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.game_ids.hashCode()) * 37;
        Integer r12 = this.item_type;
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
        r0.item_id = this.item_id;
        r0.cat_ids = Internal.copyOf(this.cat_ids);
        r0.room_count = this.room_count.longValue();
        r0.style_type = this.style_type.intValue();
        r0.game_ids = Internal.copyOf(this.game_ids);
        r0.item_type = this.item_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
