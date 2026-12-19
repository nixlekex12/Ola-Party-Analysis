package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAllBadgesByUIDV2Rsp extends AndroidMessage<GetAllBadgesByUIDV2Rsp, Builder> {
    public static final ProtoAdapter<GetAllBadgesByUIDV2Rsp> ADAPTER = null;
    public static final Parcelable.Creator<GetAllBadgesByUIDV2Rsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.fans_club.GetAllBadgesByUIDV2Rsp$Item#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Item> items;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetAllBadgesByUIDV2Rsp, Builder> {
        public List<Item> items;
        public Result result;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAllBadgesByUIDV2Rsp build() {
            return new GetAllBadgesByUIDV2Rsp(this.result, this.items, super.buildUnknownFields());
        }

        public Builder items(List<Item> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    public static final class Item extends AndroidMessage<Item, Builder> {
        public static final ProtoAdapter<Item> ADAPTER = null;
        public static final Parcelable.Creator<Item> CREATOR = null;
        public static final Boolean DEFAULT_IS_ATTACHED = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "net.ihago.money.api.fans_club.Badge#ADAPTER", tag = 1)
        public final Badge badges;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
        public final Boolean is_attached;

        public static final class Builder extends Message.Builder<Item, Builder> {
            public Badge badges;
            public boolean is_attached;

            public Builder() {
            }

            public Builder badges(Badge r1) {
                this.badges = r1;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public Item build() {
                return new Item(this.badges, Boolean.valueOf(this.is_attached), super.buildUnknownFields());
            }

            public Builder is_attached(Boolean r1) {
                this.is_attached = r1.booleanValue();
                return this;
            }
        }

        static {
            ProtoAdapter<Item> r0 = ProtoAdapter.newMessageAdapter(Item.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_IS_ATTACHED = Boolean.FALSE;
        }

        public Item(Badge r2, Boolean r3) {
            this(r2, r3, ByteString.EMPTY);
        }

        public Item(Badge r2, Boolean r3, ByteString r4) {
            super(ADAPTER, r4);
            this.badges = r2;
            this.is_attached = r3;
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
            if (Internal.equals(this.badges, r6.badges) == false) goto L15;
            if (Internal.equals(this.is_attached, r6.is_attached) == false) goto L15;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L13;
            int r1 = unknownFields().hashCode() * 37;
            Badge r2 = this.badges;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Boolean r6 = this.is_attached;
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
            r0.badges = this.badges;
            r0.is_attached = this.is_attached.booleanValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<GetAllBadgesByUIDV2Rsp> r0 = ProtoAdapter.newMessageAdapter(GetAllBadgesByUIDV2Rsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetAllBadgesByUIDV2Rsp(Result r2, List<Item> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetAllBadgesByUIDV2Rsp(Result r2, List<Item> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.items = Internal.immutableCopyOf("items", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAllBadgesByUIDV2Rsp) == true) goto L8;
        return false;
    L8:
        GetAllBadgesByUIDV2Rsp r6 = (GetAllBadgesByUIDV2Rsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.items.equals(r6.items) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.items.hashCode();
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
        r0.result = this.result;
        r0.items = Internal.copyOf(this.items);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
