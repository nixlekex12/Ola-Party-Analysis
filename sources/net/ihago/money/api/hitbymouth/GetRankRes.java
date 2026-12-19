package net.ihago.money.api.hitbymouth;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRankRes extends AndroidMessage<GetRankRes, Builder> {
    public static final ProtoAdapter<GetRankRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRankRes> CREATOR = null;
    public static final Integer DEFAULT_MY_RANK = null;
    public static final Long DEFAULT_MY_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.hitbymouth.GetRankRes$Item#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Item> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer my_rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long my_score;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetRankRes, Builder> {
        public List<Item> items;
        public int my_rank;
        public long my_score;
        public Page page;
        public Result result;

        public Builder() {
            this.items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRankRes build() {
            return new GetRankRes(this.result, this.page, this.items, Integer.valueOf(this.my_rank), Long.valueOf(this.my_score), super.buildUnknownFields());
        }

        public Builder items(List<Item> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
            return this;
        }

        public Builder my_rank(Integer r1) {
            this.my_rank = r1.intValue();
            return this;
        }

        public Builder my_score(Long r3) {
            this.my_score = r3.longValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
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
        public static final String DEFAULT_ID = "";
        public static final Integer DEFAULT_RANK = null;
        public static final Long DEFAULT_SCORE = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
        public final Integer rank;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
        public final Long score;

        @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 4)
        public final UserInfo user;

        public static final class Builder extends Message.Builder<Item, Builder> {
            public String id;
            public int rank;
            public long score;
            public UserInfo user;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public Item build() {
                return new Item(this.id, Integer.valueOf(this.rank), Long.valueOf(this.score), this.user, super.buildUnknownFields());
            }

            public Builder id(String r1) {
                this.id = r1;
                return this;
            }

            public Builder rank(Integer r1) {
                this.rank = r1.intValue();
                return this;
            }

            public Builder score(Long r3) {
                this.score = r3.longValue();
                return this;
            }

            public Builder user(UserInfo r1) {
                this.user = r1;
                return this;
            }
        }

        static {
            ProtoAdapter<Item> r0 = ProtoAdapter.newMessageAdapter(Item.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_RANK = 0;
            DEFAULT_SCORE = 0L;
        }

        public Item(String r7, Integer r8, Long r9, UserInfo r10) {
            this(r7, r8, r9, r10, ByteString.EMPTY);
        }

        public Item(String r2, Integer r3, Long r4, UserInfo r5, ByteString r6) {
            super(ADAPTER, r6);
            this.id = r2;
            this.rank = r3;
            this.score = r4;
            this.user = r5;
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
        L19:
            return false;
        L11:
            if (Internal.equals(this.id, r6.id) == false) goto L19;
            if (Internal.equals(this.rank, r6.rank) == false) goto L19;
            if (Internal.equals(this.score, r6.score) == false) goto L19;
            if (Internal.equals(this.user, r6.user) == false) goto L19;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L21;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.id;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Integer r6 = this.rank;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Long r9 = this.score;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (r8 + r10) * 37;
            UserInfo r12 = this.user;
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
            r0.id = this.id;
            r0.rank = this.rank.intValue();
            r0.score = this.score.longValue();
            r0.user = this.user;
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<GetRankRes> r0 = ProtoAdapter.newMessageAdapter(GetRankRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MY_RANK = 0;
        DEFAULT_MY_SCORE = 0L;
    }

    public GetRankRes(Result r8, Page r9, List<Item> r10, Integer r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetRankRes(Result r2, Page r3, List<Item> r4, Integer r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.page = r3;
        this.items = Internal.immutableCopyOf("items", r4);
        this.my_rank = r5;
        this.my_score = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRankRes) == true) goto L8;
        return false;
    L8:
        GetRankRes r6 = (GetRankRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (this.items.equals(r6.items) == false) goto L21;
        if (Internal.equals(this.my_rank, r6.my_rank) == false) goto L21;
        if (Internal.equals(this.my_score, r6.my_score) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.items.hashCode()) * 37;
        Integer r9 = this.my_rank;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.my_score;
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
        r0.result = this.result;
        r0.page = this.page;
        r0.items = Internal.copyOf(this.items);
        r0.my_rank = this.my_rank.intValue();
        r0.my_score = this.my_score.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
