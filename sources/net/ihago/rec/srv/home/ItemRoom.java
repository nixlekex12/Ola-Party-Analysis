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
public final class ItemRoom extends AndroidMessage<ItemRoom, Builder> {
    public static final ProtoAdapter<ItemRoom> ADAPTER = null;
    public static final Parcelable.Creator<ItemRoom> CREATOR = null;
    public static final String DEFAULT_ENTRANCEICONMSG = "";
    public static final String DEFAULT_ENTRANCEICONURL = "";
    public static final String DEFAULT_ID = "";
    public static final Boolean DEFAULT_ISFOLLOW = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_OWNER = null;
    public static final Long DEFAULT_PLAYERNUM = null;
    public static final Long DEFAULT_PLUGINTYPE = null;
    public static final String DEFAULT_TAGID = "";
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 8)
    public final List<String> Avatars;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String EntranceIconMsg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String EntranceIconUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String ID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean IsFollow;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String Name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long Owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long PlayerNum;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long PluginType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String TagID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String URL;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<ItemRoom, Builder> {
        public List<String> Avatars;
        public String EntranceIconMsg;
        public String EntranceIconUrl;
        public String ID;
        public boolean IsFollow;
        public String Name;
        public long Owner;
        public long PlayerNum;
        public long PluginType;
        public String TagID;
        public String URL;

        public Builder() {
            this.Avatars = Internal.newMutableList();
        }

        public Builder Avatars(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.Avatars = r1;
            return this;
        }

        public Builder EntranceIconMsg(String r1) {
            this.EntranceIconMsg = r1;
            return this;
        }

        public Builder EntranceIconUrl(String r1) {
            this.EntranceIconUrl = r1;
            return this;
        }

        public Builder ID(String r1) {
            this.ID = r1;
            return this;
        }

        public Builder IsFollow(Boolean r1) {
            this.IsFollow = r1.booleanValue();
            return this;
        }

        public Builder Name(String r1) {
            this.Name = r1;
            return this;
        }

        public Builder Owner(Long r3) {
            this.Owner = r3.longValue();
            return this;
        }

        public Builder PlayerNum(Long r3) {
            this.PlayerNum = r3.longValue();
            return this;
        }

        public Builder PluginType(Long r3) {
            this.PluginType = r3.longValue();
            return this;
        }

        public Builder TagID(String r1) {
            this.TagID = r1;
            return this;
        }

        public Builder URL(String r1) {
            this.URL = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemRoom build() {
            return new ItemRoom(this.ID, Long.valueOf(this.Owner), this.URL, this.Name, this.TagID, Long.valueOf(this.PlayerNum), Boolean.valueOf(this.IsFollow), this.Avatars, Long.valueOf(this.PluginType), this.EntranceIconMsg, this.EntranceIconUrl, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ItemRoom> r0 = ProtoAdapter.newMessageAdapter(ItemRoom.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OWNER = 0L;
        DEFAULT_PLAYERNUM = 0L;
        DEFAULT_ISFOLLOW = Boolean.FALSE;
        DEFAULT_PLUGINTYPE = 0L;
    }

    public ItemRoom(String r14, Long r15, String r16, String r17, String r18, Long r19, Boolean r20, List<String> r21, Long r22, String r23, String r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public ItemRoom(String r2, Long r3, String r4, String r5, String r6, Long r7, Boolean r8, List<String> r9, Long r10, String r11, String r12, ByteString r13) {
        super(ADAPTER, r13);
        this.ID = r2;
        this.Owner = r3;
        this.URL = r4;
        this.Name = r5;
        this.TagID = r6;
        this.PlayerNum = r7;
        this.IsFollow = r8;
        this.Avatars = Internal.immutableCopyOf("Avatars", r9);
        this.PluginType = r10;
        this.EntranceIconMsg = r11;
        this.EntranceIconUrl = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemRoom) == true) goto L8;
        return false;
    L8:
        ItemRoom r6 = (ItemRoom) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.ID, r6.ID) == false) goto L33;
        if (Internal.equals(this.Owner, r6.Owner) == false) goto L33;
        if (Internal.equals(this.URL, r6.URL) == false) goto L33;
        if (Internal.equals(this.Name, r6.Name) == false) goto L33;
        if (Internal.equals(this.TagID, r6.TagID) == false) goto L33;
        if (Internal.equals(this.PlayerNum, r6.PlayerNum) == false) goto L33;
        if (Internal.equals(this.IsFollow, r6.IsFollow) == false) goto L33;
        if (this.Avatars.equals(r6.Avatars) == false) goto L33;
        if (Internal.equals(this.PluginType, r6.PluginType) == false) goto L33;
        if (Internal.equals(this.EntranceIconMsg, r6.EntranceIconMsg) == false) goto L33;
        if (Internal.equals(this.EntranceIconUrl, r6.EntranceIconUrl) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.ID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.Owner;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.URL;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.Name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.TagID;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.PlayerNum;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.IsFollow;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.Avatars.hashCode()) * 37;
        Long r24 = this.PluginType;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.EntranceIconMsg;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.EntranceIconUrl;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.ID = this.ID;
        r0.Owner = this.Owner.longValue();
        r0.URL = this.URL;
        r0.Name = this.Name;
        r0.TagID = this.TagID;
        r0.PlayerNum = this.PlayerNum.longValue();
        r0.IsFollow = this.IsFollow.booleanValue();
        r0.Avatars = Internal.copyOf(this.Avatars);
        r0.PluginType = this.PluginType.longValue();
        r0.EntranceIconMsg = this.EntranceIconMsg;
        r0.EntranceIconUrl = this.EntranceIconUrl;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
