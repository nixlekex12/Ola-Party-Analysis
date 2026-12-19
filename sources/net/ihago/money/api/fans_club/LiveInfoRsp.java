package net.ihago.money.api.fans_club;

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
public final class LiveInfoRsp extends AndroidMessage<LiveInfoRsp, Builder> {
    public static final ProtoAdapter<LiveInfoRsp> ADAPTER = null;
    public static final Parcelable.Creator<LiveInfoRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.fans_club.LiveInfoRsp$Item#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<Item> new_fans;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<LiveInfoRsp, Builder> {
        public List<Item> new_fans;
        public Page page;
        public Result result;

        public Builder() {
            this.new_fans = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LiveInfoRsp build() {
            return new LiveInfoRsp(this.result, this.page, this.new_fans, super.buildUnknownFields());
        }

        public Builder new_fans(List<Item> r1) {
            Internal.checkElementsNotNull(r1);
            this.new_fans = r1;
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
        public static final Long DEFAULT_JOINED_AT = null;
        public static final String DEFAULT_NAME = "";
        public static final Long DEFAULT_UID = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
        public final String avatar;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
        public final Long joined_at;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
        public final String name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
        public final Long uid;

        public static final class Builder extends Message.Builder<Item, Builder> {
            public String avatar;
            public long joined_at;
            public String name;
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
                return new Item(Long.valueOf(this.uid), this.avatar, this.name, Long.valueOf(this.joined_at), super.buildUnknownFields());
            }

            public Builder joined_at(Long r3) {
                this.joined_at = r3.longValue();
                return this;
            }

            public Builder name(String r1) {
                this.name = r1;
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
            DEFAULT_JOINED_AT = 0L;
        }

        public Item(Long r7, String r8, String r9, Long r10) {
            this(r7, r8, r9, r10, ByteString.EMPTY);
        }

        public Item(Long r2, String r3, String r4, Long r5, ByteString r6) {
            super(ADAPTER, r6);
            this.uid = r2;
            this.avatar = r3;
            this.name = r4;
            this.joined_at = r5;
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
            if (Internal.equals(this.uid, r6.uid) == false) goto L19;
            if (Internal.equals(this.avatar, r6.avatar) == false) goto L19;
            if (Internal.equals(this.name, r6.name) == false) goto L19;
            if (Internal.equals(this.joined_at, r6.joined_at) == false) goto L19;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L21;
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
            String r9 = this.name;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (r8 + r10) * 37;
            Long r12 = this.joined_at;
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
            r0.uid = this.uid.longValue();
            r0.avatar = this.avatar;
            r0.name = this.name;
            r0.joined_at = this.joined_at.longValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<LiveInfoRsp> r0 = ProtoAdapter.newMessageAdapter(LiveInfoRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public LiveInfoRsp(Result r2, Page r3, List<Item> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public LiveInfoRsp(Result r2, Page r3, List<Item> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.page = r3;
        this.new_fans = Internal.immutableCopyOf("new_fans", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LiveInfoRsp) == true) goto L8;
        return false;
    L8:
        LiveInfoRsp r6 = (LiveInfoRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.page, r6.page) == false) goto L17;
        if (this.new_fans.equals(r6.new_fans) == false) goto L17;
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
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.new_fans.hashCode();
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
        r0.page = this.page;
        r0.new_fans = Internal.copyOf(this.new_fans);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
