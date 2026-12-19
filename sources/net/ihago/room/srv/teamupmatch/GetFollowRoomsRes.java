package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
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
public final class GetFollowRoomsRes extends AndroidMessage<GetFollowRoomsRes, Builder> {
    public static final ProtoAdapter<GetFollowRoomsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFollowRoomsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.GetFollowRoomsRes$Item#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Item> items;

    @WireField(adapter = "common.Page#ADAPTER", tag = 11)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetFollowRoomsRes, Builder> {
        public List<Item> items;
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
        public GetFollowRoomsRes build() {
            return new GetFollowRoomsRes(this.result, this.items, this.page, super.buildUnknownFields());
        }

        public Builder items(List<Item> r1) {
            Internal.checkElementsNotNull(r1);
            this.items = r1;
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
        public static final String DEFAULT_AVATAR = "";
        public static final String DEFAULT_CID = "";
        public static final String DEFAULT_GID = "";
        public static final String DEFAULT_NAME = "";
        public static final String DEFAULT_NICKNAME = "";
        public static final Long DEFAULT_ONLINE_NUM = null;
        public static final Boolean DEFAULT_ON_SEAT = null;
        public static final Long DEFAULT_UID = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final String avatar;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
        public final String cid;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
        public final String gid;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
        public final String name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
        public final String nickname;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
        public final Boolean on_seat;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
        public final Long online_num;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
        public final Long uid;

        public static final class Builder extends Message.Builder<Item, Builder> {
            public String avatar;
            public String cid;
            public String gid;
            public String name;
            public String nickname;
            public boolean on_seat;
            public long online_num;
            public long uid;

            public Builder() {
            }

            public Builder avatar(String r1) {
                this.avatar = r1;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public Item build() {
                return new Item(Long.valueOf(this.uid), this.avatar, this.nickname, Long.valueOf(this.online_num), Boolean.valueOf(this.on_seat), this.cid, this.name, this.gid, super.buildUnknownFields());
            }

            public Builder cid(String r1) {
                this.cid = r1;
                return this;
            }

            public Builder gid(String r1) {
                this.gid = r1;
                return this;
            }

            public Builder name(String r1) {
                this.name = r1;
                return this;
            }

            public Builder nickname(String r1) {
                this.nickname = r1;
                return this;
            }

            public Builder on_seat(Boolean r1) {
                this.on_seat = r1.booleanValue();
                return this;
            }

            public Builder online_num(Long r3) {
                this.online_num = r3.longValue();
                return this;
            }

            public Builder uid(Long r3) {
                this.uid = r3.longValue();
                return this;
            }
        }

        static {
            ProtoAdapter<Item> r0 = ProtoAdapter.newMessageAdapter(Item.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_UID = 0L;
            DEFAULT_ONLINE_NUM = 0L;
            DEFAULT_ON_SEAT = Boolean.FALSE;
        }

        public Item(Long r11, String r12, String r13, Long r14, Boolean r15, String r16, String r17, String r18) {
            this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
        }

        public Item(Long r2, String r3, String r4, Long r5, Boolean r6, String r7, String r8, String r9, ByteString r10) {
            super(ADAPTER, r10);
            this.uid = r2;
            this.avatar = r3;
            this.nickname = r4;
            this.online_num = r5;
            this.on_seat = r6;
            this.cid = r7;
            this.name = r8;
            this.gid = r9;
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
        L27:
            return false;
        L11:
            if (Internal.equals(this.uid, r6.uid) == false) goto L27;
            if (Internal.equals(this.avatar, r6.avatar) == false) goto L27;
            if (Internal.equals(this.nickname, r6.nickname) == false) goto L27;
            if (Internal.equals(this.online_num, r6.online_num) == false) goto L27;
            if (Internal.equals(this.on_seat, r6.on_seat) == false) goto L27;
            if (Internal.equals(this.cid, r6.cid) == false) goto L27;
            if (Internal.equals(this.name, r6.name) == false) goto L27;
            if (Internal.equals(this.gid, r6.gid) == false) goto L27;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L37;
            int r1 = unknownFields().hashCode() * 37;
            Long r2 = this.uid;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            String r6 = this.avatar;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            String r9 = this.nickname;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (r8 + r10) * 37;
            Long r12 = this.online_num;
            if (r12 == null) goto L19;
            int r13 = r12.hashCode();
        L20:
            int r14 = (r11 + r13) * 37;
            Boolean r15 = this.on_seat;
            if (r15 == null) goto L23;
            int r16 = r15.hashCode();
        L24:
            int r17 = (r14 + r16) * 37;
            String r18 = this.cid;
            if (r18 == null) goto L27;
            int r19 = r18.hashCode();
        L28:
            int r20 = (r17 + r19) * 37;
            String r21 = this.name;
            if (r21 == null) goto L31;
            int r22 = r21.hashCode();
        L32:
            int r23 = (r20 + r22) * 37;
            String r24 = this.gid;
            if (r24 == null) goto L35;
            r3 = r24.hashCode();
        L35:
            int r25 = r23 + r3;
            this.hashCode = r25;
            return r25;
        L31:
            r22 = 0;
            goto L32
        L27:
            r19 = 0;
            goto L28
        L23:
            r16 = 0;
            goto L24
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
        L37:
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.uid = this.uid.longValue();
            r0.avatar = this.avatar;
            r0.nickname = this.nickname;
            r0.online_num = this.online_num.longValue();
            r0.on_seat = this.on_seat.booleanValue();
            r0.cid = this.cid;
            r0.name = this.name;
            r0.gid = this.gid;
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<GetFollowRoomsRes> r0 = ProtoAdapter.newMessageAdapter(GetFollowRoomsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFollowRoomsRes(Result r2, List<Item> r3, Page r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetFollowRoomsRes(Result r2, List<Item> r3, Page r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.items = Internal.immutableCopyOf("items", r3);
        this.page = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFollowRoomsRes) == true) goto L8;
        return false;
    L8:
        GetFollowRoomsRes r6 = (GetFollowRoomsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.items.equals(r6.items) == false) goto L17;
        if (Internal.equals(this.page, r6.page) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.items.hashCode()) * 37;
        Page r6 = this.page;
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
        r0.result = this.result;
        r0.items = Internal.copyOf(this.items);
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
