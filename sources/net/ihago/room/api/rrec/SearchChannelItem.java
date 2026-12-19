package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SearchChannelItem extends AndroidMessage<SearchChannelItem, Builder> {
    public static final ProtoAdapter<SearchChannelItem> ADAPTER = null;
    public static final Parcelable.Creator<SearchChannelItem> CREATOR = null;
    public static final String DEFAULT_COLOR = "";
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_LABEL = "";
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_OWNER = null;
    public static final Integer DEFAULT_PLUGIN_TYPE = null;
    public static final String DEFAULT_URL = "";
    public static final String DEFAULT_VCID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer plugin_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String vcid;

    public static final class Builder extends Message.Builder<SearchChannelItem, Builder> {
        public String color;
        public String id;
        public String label;
        public String name;
        public long owner;
        public int plugin_type;
        public String url;
        public String vcid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SearchChannelItem build() {
            return new SearchChannelItem(this.id, Long.valueOf(this.owner), this.url, this.name, Integer.valueOf(this.plugin_type), this.vcid, this.label, this.color, super.buildUnknownFields());
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder label(String r1) {
            this.label = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder plugin_type(Integer r1) {
            this.plugin_type = r1.intValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder vcid(String r1) {
            this.vcid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SearchChannelItem> r0 = ProtoAdapter.newMessageAdapter(SearchChannelItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OWNER = 0L;
        DEFAULT_PLUGIN_TYPE = 0;
    }

    public SearchChannelItem(String r11, Long r12, String r13, String r14, Integer r15, String r16, String r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public SearchChannelItem(String r2, Long r3, String r4, String r5, Integer r6, String r7, String r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.id = r2;
        this.owner = r3;
        this.url = r4;
        this.name = r5;
        this.plugin_type = r6;
        this.vcid = r7;
        this.label = r8;
        this.color = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SearchChannelItem) == true) goto L8;
        return false;
    L8:
        SearchChannelItem r6 = (SearchChannelItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L27;
        if (Internal.equals(this.owner, r6.owner) == false) goto L27;
        if (Internal.equals(this.url, r6.url) == false) goto L27;
        if (Internal.equals(this.name, r6.name) == false) goto L27;
        if (Internal.equals(this.plugin_type, r6.plugin_type) == false) goto L27;
        if (Internal.equals(this.vcid, r6.vcid) == false) goto L27;
        if (Internal.equals(this.label, r6.label) == false) goto L27;
        if (Internal.equals(this.color, r6.color) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.owner;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.plugin_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.vcid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.label;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.color;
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
        r0.id = this.id;
        r0.owner = this.owner.longValue();
        r0.url = this.url;
        r0.name = this.name;
        r0.plugin_type = this.plugin_type.intValue();
        r0.vcid = this.vcid;
        r0.label = this.label;
        r0.color = this.color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
