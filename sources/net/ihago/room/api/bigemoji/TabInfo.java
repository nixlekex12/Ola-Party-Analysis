package net.ihago.room.api.bigemoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TabInfo extends AndroidMessage<TabInfo, Builder> {
    public static final ProtoAdapter<TabInfo> ADAPTER = null;
    public static final Parcelable.Creator<TabInfo> CREATOR = null;
    public static final String DEFAULT_BUY_LINK = "";
    public static final String DEFAULT_ICON_URL = "";
    public static final Boolean DEFAULT_IS_OFFLINE = null;
    public static final Long DEFAULT_RED_POINT_VERSION = null;
    public static final Long DEFAULT_TAB_ID = null;
    public static final Integer DEFAULT_TAB_TYPE = null;
    public static final Integer DEFAULT_THEME_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String buy_link;

    @WireField(adapter = "net.ihago.room.api.bigemoji.EmojiInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<EmojiInfo> emojis;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean is_offline;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long red_point_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer tab_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer theme_id;

    public static final class Builder extends Message.Builder<TabInfo, Builder> {
        public String buy_link;
        public List<EmojiInfo> emojis;
        public String icon_url;
        public boolean is_offline;
        public long red_point_version;
        public long tab_id;
        public int tab_type;
        public int theme_id;

        public Builder() {
            this.emojis = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TabInfo build() {
            return new TabInfo(Long.valueOf(this.tab_id), this.icon_url, Long.valueOf(this.red_point_version), Integer.valueOf(this.tab_type), this.emojis, this.buy_link, Boolean.valueOf(this.is_offline), Integer.valueOf(this.theme_id), super.buildUnknownFields());
        }

        public Builder buy_link(String r1) {
            this.buy_link = r1;
            return this;
        }

        public Builder emojis(List<EmojiInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.emojis = r1;
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder is_offline(Boolean r1) {
            this.is_offline = r1.booleanValue();
            return this;
        }

        public Builder red_point_version(Long r3) {
            this.red_point_version = r3.longValue();
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder tab_type(Integer r1) {
            this.tab_type = r1.intValue();
            return this;
        }

        public Builder theme_id(Integer r1) {
            this.theme_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TabInfo> r0 = ProtoAdapter.newMessageAdapter(TabInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_ID = 0L;
        DEFAULT_RED_POINT_VERSION = 0L;
        DEFAULT_TAB_TYPE = 0;
        DEFAULT_IS_OFFLINE = Boolean.FALSE;
        DEFAULT_THEME_ID = 0;
    }

    public TabInfo(Long r11, String r12, Long r13, Integer r14, List<EmojiInfo> r15, String r16, Boolean r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public TabInfo(Long r2, String r3, Long r4, Integer r5, List<EmojiInfo> r6, String r7, Boolean r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        this.tab_id = r2;
        this.icon_url = r3;
        this.red_point_version = r4;
        this.tab_type = r5;
        this.emojis = Internal.immutableCopyOf("emojis", r6);
        this.buy_link = r7;
        this.is_offline = r8;
        this.theme_id = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TabInfo) == true) goto L8;
        return false;
    L8:
        TabInfo r6 = (TabInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L27;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L27;
        if (Internal.equals(this.red_point_version, r6.red_point_version) == false) goto L27;
        if (Internal.equals(this.tab_type, r6.tab_type) == false) goto L27;
        if (this.emojis.equals(r6.emojis) == false) goto L27;
        if (Internal.equals(this.buy_link, r6.buy_link) == false) goto L27;
        if (Internal.equals(this.is_offline, r6.is_offline) == false) goto L27;
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.tab_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.red_point_version;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.tab_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.emojis.hashCode()) * 37;
        String r15 = this.buy_link;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.is_offline;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.theme_id;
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
        r0.tab_id = this.tab_id.longValue();
        r0.icon_url = this.icon_url;
        r0.red_point_version = this.red_point_version.longValue();
        r0.tab_type = this.tab_type.intValue();
        r0.emojis = Internal.copyOf(this.emojis);
        r0.buy_link = this.buy_link;
        r0.is_offline = this.is_offline.booleanValue();
        r0.theme_id = this.theme_id.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
