package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCategoryData extends AndroidMessage<GetCategoryData, Builder> {
    public static final ProtoAdapter<GetCategoryData> ADAPTER = null;
    public static final Parcelable.Creator<GetCategoryData> CREATOR = null;
    public static final ECategory DEFAULT_CAT_ID = null;
    public static final Integer DEFAULT_LIMIT = null;
    public static final Boolean DEFAULT_NEED_ROOM_ITEMS = null;
    public static final Integer DEFAULT_OFFSET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _cat_id_value;

    @WireField(adapter = "net.ihago.room.api.rrec.ECategory#ADAPTER", tag = 1)
    public final ECategory cat_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean need_room_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 7)
    public final List<String> room_ids;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final Map<String, RoomTabItem> room_items;

    public static final class Builder extends Message.Builder<GetCategoryData, Builder> {
        private int _cat_id_value;
        public ECategory cat_id;
        public int limit;
        public boolean need_room_items;
        public int offset;
        public List<String> room_ids;
        public Map<String, RoomTabItem> room_items;

        public Builder() {
            this.room_ids = Internal.newMutableList();
            this.room_items = Internal.newMutableMap();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._cat_id_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCategoryData build() {
            return new GetCategoryData(this.cat_id, this._cat_id_value, Integer.valueOf(this.offset), Integer.valueOf(this.limit), Boolean.valueOf(this.need_room_items), this.room_ids, this.room_items, super.buildUnknownFields());
        }

        public Builder cat_id(ECategory r2) {
            this.cat_id = r2;
            if (r2 == ECategory.UNRECOGNIZED) goto L5;
            this._cat_id_value = r2.getValue();
        L5:
            return this;
        }

        public Builder limit(Integer r1) {
            this.limit = r1.intValue();
            return this;
        }

        public Builder need_room_items(Boolean r1) {
            this.need_room_items = r1.booleanValue();
            return this;
        }

        public Builder offset(Integer r1) {
            this.offset = r1.intValue();
            return this;
        }

        public Builder room_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.room_ids = r1;
            return this;
        }

        public Builder room_items(Map<String, RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.room_items = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCategoryData> r0 = ProtoAdapter.newMessageAdapter(GetCategoryData.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CAT_ID = ECategory.ERecommend;
        DEFAULT_OFFSET = 0;
        DEFAULT_LIMIT = 0;
        DEFAULT_NEED_ROOM_ITEMS = Boolean.FALSE;
    }

    public GetCategoryData(ECategory r10, int r11, Integer r12, Integer r13, Boolean r14, List<String> r15, Map<String, RoomTabItem> r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetCategoryData(ECategory r2, int r3, Integer r4, Integer r5, Boolean r6, List<String> r7, Map<String, RoomTabItem> r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_CAT_ID.getValue();
        this.cat_id = r2;
        this._cat_id_value = r3;
        this.offset = r4;
        this.limit = r5;
        this.need_room_items = r6;
        this.room_ids = Internal.immutableCopyOf("room_ids", r7);
        this.room_items = Internal.immutableCopyOf("room_items", r8);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCategoryData) == true) goto L8;
        return false;
    L8:
        GetCategoryData r6 = (GetCategoryData) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.cat_id, r6.cat_id) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._cat_id_value), Integer.valueOf(r6._cat_id_value)) == false) goto L25;
        if (Internal.equals(this.offset, r6.offset) == false) goto L25;
        if (Internal.equals(this.limit, r6.limit) == false) goto L25;
        if (Internal.equals(this.need_room_items, r6.need_room_items) == false) goto L25;
        if (this.room_ids.equals(r6.room_ids) == false) goto L25;
        if (this.room_items.equals(r6.room_items) == false) goto L25;
        return true;
    }

    public final int getCat_idValue() {
        return this._cat_id_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        ECategory r2 = this.cat_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._cat_id_value) * 37;
        Integer r6 = this.offset;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.limit;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.need_room_items;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((((r11 + r3) * 37) + this.room_ids.hashCode()) * 37) + this.room_items.hashCode();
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
        r0.cat_id = this.cat_id;
        Builder.access$002(r0, this._cat_id_value);
        r0.offset = this.offset.intValue();
        r0.limit = this.limit.intValue();
        r0.need_room_items = this.need_room_items.booleanValue();
        r0.room_ids = Internal.copyOf(this.room_ids);
        r0.room_items = Internal.copyOf(this.room_items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
