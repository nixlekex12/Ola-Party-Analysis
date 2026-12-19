package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import biz.CInfo;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomItem extends AndroidMessage<RoomItem, Builder> {
    public static final ProtoAdapter<RoomItem> ADAPTER = null;
    public static final Parcelable.Creator<RoomItem> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_ONLINE_CNT = null;
    public static final Integer DEFAULT_SEAT_CNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 4)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long online_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer seat_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 8)
    public final List<Integer> tags;

    @WireField(adapter = "net.ihago.channel.srv.themeroom.ThemeItem#ADAPTER", tag = 2)
    public final ThemeItem theme_item;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<RoomItem, Builder> {
        public String avatar;
        public String cid;
        public CInfo cinfo;
        public long online_cnt;
        public int seat_cnt;
        public List<Integer> tags;
        public ThemeItem theme_item;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
            this.tags = Internal.newMutableList();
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
        public RoomItem build() {
            return new RoomItem(this.cid, this.theme_item, this.avatar, this.cinfo, Long.valueOf(this.online_cnt), Integer.valueOf(this.seat_cnt), this.users, this.tags, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder online_cnt(Long r3) {
            this.online_cnt = r3.longValue();
            return this;
        }

        public Builder seat_cnt(Integer r1) {
            this.seat_cnt = r1.intValue();
            return this;
        }

        public Builder tags(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder theme_item(ThemeItem r1) {
            this.theme_item = r1;
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomItem> r0 = ProtoAdapter.newMessageAdapter(RoomItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLINE_CNT = 0L;
        DEFAULT_SEAT_CNT = 0;
    }

    public RoomItem(String r11, ThemeItem r12, String r13, CInfo r14, Long r15, Integer r16, List<UserInfo> r17, List<Integer> r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public RoomItem(String r2, ThemeItem r3, String r4, CInfo r5, Long r6, Integer r7, List<UserInfo> r8, List<Integer> r9, ByteString r10) {
        super(ADAPTER, r10);
        this.cid = r2;
        this.theme_item = r3;
        this.avatar = r4;
        this.cinfo = r5;
        this.online_cnt = r6;
        this.seat_cnt = r7;
        this.users = Internal.immutableCopyOf("users", r8);
        this.tags = Internal.immutableCopyOf("tags", r9);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomItem) == true) goto L8;
        return false;
    L8:
        RoomItem r6 = (RoomItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L27;
        if (Internal.equals(this.theme_item, r6.theme_item) == false) goto L27;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L27;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L27;
        if (Internal.equals(this.online_cnt, r6.online_cnt) == false) goto L27;
        if (Internal.equals(this.seat_cnt, r6.seat_cnt) == false) goto L27;
        if (this.users.equals(r6.users) == false) goto L27;
        if (this.tags.equals(r6.tags) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ThemeItem r6 = this.theme_item;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        CInfo r12 = this.cinfo;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.online_cnt;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.seat_cnt;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = ((((r17 + r3) * 37) + this.users.hashCode()) * 37) + this.tags.hashCode();
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cid = this.cid;
        r0.theme_item = this.theme_item;
        r0.avatar = this.avatar;
        r0.cinfo = this.cinfo;
        r0.online_cnt = this.online_cnt.longValue();
        r0.seat_cnt = this.seat_cnt.intValue();
        r0.users = Internal.copyOf(this.users);
        r0.tags = Internal.copyOf(this.tags);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
