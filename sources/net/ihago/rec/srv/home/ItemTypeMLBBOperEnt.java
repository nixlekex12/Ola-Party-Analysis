package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemTypeMLBBOperEnt extends AndroidMessage<ItemTypeMLBBOperEnt, Builder> {
    public static final ProtoAdapter<ItemTypeMLBBOperEnt> ADAPTER = null;
    public static final Parcelable.Creator<ItemTypeMLBBOperEnt> CREATOR = null;
    public static final String DEFAULT_BTMTEXT = "";
    public static final String DEFAULT_DESC = "";
    public static final String DEFAULT_GID = "";
    public static final String DEFAULT_ICON = "";
    public static final Long DEFAULT_INNERITEMTYPE = null;
    public static final String DEFAULT_JUMPURL = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> avatars;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String btmText;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long innerItemType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String jumpUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String title;

    public static final class Builder extends Message.Builder<ItemTypeMLBBOperEnt, Builder> {
        public List<String> avatars;
        public String btmText;
        public String desc;
        public String gid;
        public String icon;
        public long innerItemType;
        public String jumpUrl;
        public String title;

        public Builder() {
            this.avatars = Internal.newMutableList();
        }

        public Builder avatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.avatars = r1;
            return this;
        }

        public Builder btmText(String r1) {
            this.btmText = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemTypeMLBBOperEnt build() {
            return new ItemTypeMLBBOperEnt(this.gid, Long.valueOf(this.innerItemType), this.title, this.avatars, this.jumpUrl, this.desc, this.btmText, this.icon, super.buildUnknownFields());
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder innerItemType(Long r3) {
            this.innerItemType = r3.longValue();
            return this;
        }

        public Builder jumpUrl(String r1) {
            this.jumpUrl = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ItemTypeMLBBOperEnt> r0 = ProtoAdapter.newMessageAdapter(ItemTypeMLBBOperEnt.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INNERITEMTYPE = 0L;
    }

    public ItemTypeMLBBOperEnt(String r11, Long r12, String r13, List<String> r14, String r15, String r16, String r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public ItemTypeMLBBOperEnt(String r2, Long r3, String r4, List<String> r5, String r6, String r7, String r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.gid = r2;
        this.innerItemType = r3;
        this.title = r4;
        this.avatars = Internal.immutableCopyOf("avatars", r5);
        this.jumpUrl = r6;
        this.desc = r7;
        this.btmText = r8;
        this.icon = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemTypeMLBBOperEnt) == true) goto L8;
        return false;
    L8:
        ItemTypeMLBBOperEnt r6 = (ItemTypeMLBBOperEnt) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L27;
        if (Internal.equals(this.innerItemType, r6.innerItemType) == false) goto L27;
        if (Internal.equals(this.title, r6.title) == false) goto L27;
        if (this.avatars.equals(r6.avatars) == false) goto L27;
        if (Internal.equals(this.jumpUrl, r6.jumpUrl) == false) goto L27;
        if (Internal.equals(this.desc, r6.desc) == false) goto L27;
        if (Internal.equals(this.btmText, r6.btmText) == false) goto L27;
        if (Internal.equals(this.icon, r6.icon) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.innerItemType;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.title;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.avatars.hashCode()) * 37;
        String r12 = this.jumpUrl;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.desc;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.btmText;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.icon;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.gid = this.gid;
        r0.innerItemType = this.innerItemType.longValue();
        r0.title = this.title;
        r0.avatars = Internal.copyOf(this.avatars);
        r0.jumpUrl = this.jumpUrl;
        r0.desc = this.desc;
        r0.btmText = this.btmText;
        r0.icon = this.icon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
