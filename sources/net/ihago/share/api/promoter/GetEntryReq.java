package net.ihago.share.api.promoter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntryReq extends AndroidMessage<GetEntryReq, Builder> {
    public static final ProtoAdapter<GetEntryReq> ADAPTER = null;
    public static final Parcelable.Creator<GetEntryReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.share.api.promoter.GetEntryReq$Item#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<Item> list;

    public static final class Builder extends Message.Builder<GetEntryReq, Builder> {
        public List<Item> list;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntryReq build() {
            return new GetEntryReq(this.list, super.buildUnknownFields());
        }

        public Builder list(List<Item> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }
    }

    public static final class Item extends AndroidMessage<Item, Builder> {
        public static final ProtoAdapter<Item> ADAPTER = null;
        public static final Parcelable.Creator<Item> CREATOR = null;
        public static final String DEFAULT_ID = "";
        public static final Long DEFAULT_LAST_RED_TIME = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
        public final Long last_red_time;

        public static final class Builder extends Message.Builder<Item, Builder> {
            public String id;
            public long last_red_time;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public Item build() {
                return new Item(this.id, Long.valueOf(this.last_red_time), super.buildUnknownFields());
            }

            public Builder id(String r1) {
                this.id = r1;
                return this;
            }

            public Builder last_red_time(Long r3) {
                this.last_red_time = r3.longValue();
                return this;
            }
        }

        static {
            ProtoAdapter<Item> r0 = ProtoAdapter.newMessageAdapter(Item.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_LAST_RED_TIME = 0L;
        }

        public Item(String r2, Long r3) {
            this(r2, r3, ByteString.EMPTY);
        }

        public Item(String r2, Long r3, ByteString r4) {
            super(ADAPTER, r4);
            this.id = r2;
            this.last_red_time = r3;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof Item) == true) goto L8;
            return false;
        L8:
            Item r6 = (Item) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L15:
            return false;
        L11:
            if (Internal.equals(this.id, r6.id) == false) goto L15;
            if (Internal.equals(this.last_red_time, r6.last_red_time) == false) goto L15;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L13;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.id;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Long r6 = this.last_red_time;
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
            r0.id = this.id;
            r0.last_red_time = this.last_red_time.longValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<GetEntryReq> r0 = ProtoAdapter.newMessageAdapter(GetEntryReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetEntryReq(List<Item> r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetEntryReq(List<Item> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.list = Internal.immutableCopyOf("list", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntryReq) == true) goto L8;
        return false;
    L8:
        GetEntryReq r6 = (GetEntryReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.list.equals(r6.list) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.list.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.list = Internal.copyOf(this.list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
