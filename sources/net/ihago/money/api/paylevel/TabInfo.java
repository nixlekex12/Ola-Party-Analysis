package net.ihago.money.api.paylevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TabInfo extends AndroidMessage<TabInfo, Builder> {
    public static final ProtoAdapter<TabInfo> ADAPTER = null;
    public static final Parcelable.Creator<TabInfo> CREATOR = null;
    public static final String DEFAULT_TAB_ICON = "";
    public static final String DEFAULT_TAB_NAME = "";
    public static final Integer DEFAULT_TAB_SEQ = null;
    public static final String DEFAULT_TAB_TAG = "";
    public static final TabType DEFAULT_TAB_TYPE = null;
    public static final String DEFAULT_TAB_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _tab_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String tab_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String tab_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer tab_seq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String tab_tag;

    @WireField(adapter = "net.ihago.money.api.paylevel.TabType#ADAPTER", tag = 6)
    public final TabType tab_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String tab_url;

    public static final class Builder extends Message.Builder<TabInfo, Builder> {
        private int _tab_type_value;
        public String tab_icon;
        public String tab_name;
        public int tab_seq;
        public String tab_tag;
        public TabType tab_type;
        public String tab_url;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._tab_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TabInfo build() {
            return new TabInfo(Integer.valueOf(this.tab_seq), this.tab_name, this.tab_tag, this.tab_icon, this.tab_url, this.tab_type, this._tab_type_value, super.buildUnknownFields());
        }

        public Builder tab_icon(String r1) {
            this.tab_icon = r1;
            return this;
        }

        public Builder tab_name(String r1) {
            this.tab_name = r1;
            return this;
        }

        public Builder tab_seq(Integer r1) {
            this.tab_seq = r1.intValue();
            return this;
        }

        public Builder tab_tag(String r1) {
            this.tab_tag = r1;
            return this;
        }

        public Builder tab_type(TabType r2) {
            this.tab_type = r2;
            if (r2 == TabType.UNRECOGNIZED) goto L5;
            this._tab_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder tab_url(String r1) {
            this.tab_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TabInfo> r0 = ProtoAdapter.newMessageAdapter(TabInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_SEQ = 0;
        DEFAULT_TAB_TYPE = TabType.TabTypeDefault;
    }

    public TabInfo(Integer r10, String r11, String r12, String r13, String r14, TabType r15, int r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public TabInfo(Integer r2, String r3, String r4, String r5, String r6, TabType r7, int r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_TAB_TYPE.getValue();
        this.tab_seq = r2;
        this.tab_name = r3;
        this.tab_tag = r4;
        this.tab_icon = r5;
        this.tab_url = r6;
        this.tab_type = r7;
        this._tab_type_value = r8;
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
    L25:
        return false;
    L11:
        if (Internal.equals(this.tab_seq, r6.tab_seq) == false) goto L25;
        if (Internal.equals(this.tab_name, r6.tab_name) == false) goto L25;
        if (Internal.equals(this.tab_tag, r6.tab_tag) == false) goto L25;
        if (Internal.equals(this.tab_icon, r6.tab_icon) == false) goto L25;
        if (Internal.equals(this.tab_url, r6.tab_url) == false) goto L25;
        if (Internal.equals(this.tab_type, r6.tab_type) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._tab_type_value), Integer.valueOf(r6._tab_type_value)) == false) goto L25;
        return true;
    }

    public final int getTab_typeValue() {
        return this._tab_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.tab_seq;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.tab_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.tab_tag;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.tab_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.tab_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        TabType r18 = this.tab_type;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = ((r17 + r3) * 37) + this._tab_type_value;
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
        r0.tab_seq = this.tab_seq.intValue();
        r0.tab_name = this.tab_name;
        r0.tab_tag = this.tab_tag;
        r0.tab_icon = this.tab_icon;
        r0.tab_url = this.tab_url;
        r0.tab_type = this.tab_type;
        Builder.access$002(r0, this._tab_type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
