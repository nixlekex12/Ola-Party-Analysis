package net.ihago.room.api.rrec;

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
public final class GetAllTabs4BBSRes extends AndroidMessage<GetAllTabs4BBSRes, Builder> {
    public static final ProtoAdapter<GetAllTabs4BBSRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAllTabs4BBSRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.rrec.GetAllTabs4BBSRes$Item#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<Item> live_tabs;

    @WireField(adapter = "net.ihago.room.api.rrec.GetAllTabs4BBSRes$Item#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Item> party_tabs;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetAllTabs4BBSRes, Builder> {
        public List<Item> live_tabs;
        public List<Item> party_tabs;
        public Result result;

        public Builder() {
            this.party_tabs = Internal.newMutableList();
            this.live_tabs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAllTabs4BBSRes build() {
            return new GetAllTabs4BBSRes(this.result, this.party_tabs, this.live_tabs, super.buildUnknownFields());
        }

        public Builder live_tabs(List<Item> r1) {
            Internal.checkElementsNotNull(r1);
            this.live_tabs = r1;
            return this;
        }

        public Builder party_tabs(List<Item> r1) {
            Internal.checkElementsNotNull(r1);
            this.party_tabs = r1;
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
        public static final Integer DEFAULT_CAT_ID = null;
        public static final Long DEFAULT_ID = null;
        public static final Boolean DEFAULT_IS_DEFAULT = null;
        public static final String DEFAULT_NAME = "";
        public static final Integer DEFAULT_TOP_TAB_TYPE = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
        public final Integer cat_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
        public final Long id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
        public final Boolean is_default;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final String name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
        public final Integer top_tab_type;

        public static final class Builder extends Message.Builder<Item, Builder> {
            public int cat_id;
            public long id;
            public boolean is_default;
            public String name;
            public int top_tab_type;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public Item build() {
                return new Item(Long.valueOf(this.id), this.name, Boolean.valueOf(this.is_default), Integer.valueOf(this.cat_id), Integer.valueOf(this.top_tab_type), super.buildUnknownFields());
            }

            public Builder cat_id(Integer r1) {
                this.cat_id = r1.intValue();
                return this;
            }

            public Builder id(Long r3) {
                this.id = r3.longValue();
                return this;
            }

            public Builder is_default(Boolean r1) {
                this.is_default = r1.booleanValue();
                return this;
            }

            public Builder name(String r1) {
                this.name = r1;
                return this;
            }

            public Builder top_tab_type(Integer r1) {
                this.top_tab_type = r1.intValue();
                return this;
            }
        }

        static {
            ProtoAdapter<Item> r0 = ProtoAdapter.newMessageAdapter(Item.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_ID = 0L;
            DEFAULT_IS_DEFAULT = Boolean.FALSE;
            DEFAULT_CAT_ID = 0;
            DEFAULT_TOP_TAB_TYPE = 0;
        }

        public Item(Long r8, String r9, Boolean r10, Integer r11, Integer r12) {
            this(r8, r9, r10, r11, r12, ByteString.EMPTY);
        }

        public Item(Long r2, String r3, Boolean r4, Integer r5, Integer r6, ByteString r7) {
            super(ADAPTER, r7);
            this.id = r2;
            this.name = r3;
            this.is_default = r4;
            this.cat_id = r5;
            this.top_tab_type = r6;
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
        L21:
            return false;
        L11:
            if (Internal.equals(this.id, r6.id) == false) goto L21;
            if (Internal.equals(this.name, r6.name) == false) goto L21;
            if (Internal.equals(this.is_default, r6.is_default) == false) goto L21;
            if (Internal.equals(this.cat_id, r6.cat_id) == false) goto L21;
            if (Internal.equals(this.top_tab_type, r6.top_tab_type) == false) goto L21;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L25;
            int r1 = unknownFields().hashCode() * 37;
            Long r2 = this.id;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            String r6 = this.name;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Boolean r9 = this.is_default;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (r8 + r10) * 37;
            Integer r12 = this.cat_id;
            if (r12 == null) goto L19;
            int r13 = r12.hashCode();
        L20:
            int r14 = (r11 + r13) * 37;
            Integer r15 = this.top_tab_type;
            if (r15 == null) goto L23;
            r3 = r15.hashCode();
        L23:
            int r16 = r14 + r3;
            this.hashCode = r16;
            return r16;
        L19:
            r13 = 0;
            goto L20
        L15:
            r10 = 0;
            goto L16
        L11:
            r7 = 0;
            goto L12
        L7:
            r4 = 0;
            goto L8
        L25:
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
            r0.name = this.name;
            r0.is_default = this.is_default.booleanValue();
            r0.cat_id = this.cat_id.intValue();
            r0.top_tab_type = this.top_tab_type.intValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<GetAllTabs4BBSRes> r0 = ProtoAdapter.newMessageAdapter(GetAllTabs4BBSRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetAllTabs4BBSRes(Result r2, List<Item> r3, List<Item> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetAllTabs4BBSRes(Result r2, List<Item> r3, List<Item> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.party_tabs = Internal.immutableCopyOf("party_tabs", r3);
        this.live_tabs = Internal.immutableCopyOf("live_tabs", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAllTabs4BBSRes) == true) goto L8;
        return false;
    L8:
        GetAllTabs4BBSRes r6 = (GetAllTabs4BBSRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.party_tabs.equals(r6.party_tabs) == false) goto L17;
        if (this.live_tabs.equals(r6.live_tabs) == false) goto L17;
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
        int r4 = ((((r1 + r3) * 37) + this.party_tabs.hashCode()) * 37) + this.live_tabs.hashCode();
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
        r0.party_tabs = Internal.copyOf(this.party_tabs);
        r0.live_tabs = Internal.copyOf(this.live_tabs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
